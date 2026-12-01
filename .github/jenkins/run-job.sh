#!/usr/bin/env bash
# Start one Jenkins job, wait for its end and keep the result, the console and the list
# of archived files. Usage: run-job.sh <job name>
set -uo pipefail

JOB="$1"
BASE="http://localhost:8080"
JAR="$(mktemp)"

crumb_json=$(curl -s -c "$JAR" "$BASE/crumbIssuer/api/json")
crumb=$(printf '%s' "$crumb_json" | python3 -I -c 'import json,sys; d=json.load(sys.stdin); print(d["crumbRequestField"] + ":" + d["crumb"])')

start=$(date +%s)
code=$(curl -s -o /dev/null -w '%{http_code}' -b "$JAR" -H "$crumb" -X POST "$BASE/job/$JOB/build")
echo "$JOB: build requested, HTTP $code"

result=""
for attempt in $(seq 1 120); do
  json=$(curl -s "$BASE/job/$JOB/lastBuild/api/json" || true)
  result=$(printf '%s' "$json" | python3 -I -c 'import json,sys
try:
    d = json.load(sys.stdin)
    print("" if d.get("building") or d.get("result") is None else d["result"])
except Exception:
    print("")')
  [ -n "$result" ] && break
  sleep 5
done

echo "$JOB | result ${result:-TIMEOUT} | seconds $(( $(date +%s) - start ))" | tee -a jenkins-results.txt
curl -s "$BASE/job/$JOB/lastBuild/consoleText" > "jenkins-console-$JOB.txt"
curl -s "$BASE/job/$JOB/lastBuild/api/json?tree=result,duration,artifacts%5BrelativePath%5D" > "jenkins-build-$JOB.json"
python3 -I -c 'import json,sys
d = json.load(open(sys.argv[1]))
paths = [a["relativePath"] for a in d.get("artifacts", [])]
print("%s | archived files %d | %s" % (sys.argv[2], len(paths), ", ".join(sorted(p for p in paths if p.endswith(("index.html", "mutations.xml")))[:4])))' "jenkins-build-$JOB.json" "$JOB" | tee -a jenkins-results.txt
