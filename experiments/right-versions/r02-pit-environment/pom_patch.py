"""Right versions experiment, r02: give the build the setting the test of TaxOffice reads.

Usage: pom_patch.py surefire|pit-jvm-args <pom.xml>

surefire       Surefire passes mutantenjagd.country=DE to the tests (systemPropertyVariables).
pit-jvm-args   PIT passes the same property to the JVMs it starts (jvmArgs).
"""
import sys

SUREFIRE = (
    "                <artifactId>maven-surefire-plugin</artifactId>\n"
    "                <version>3.5.4</version>\n"
)
SUREFIRE_CONFIGURED = SUREFIRE + (
    "                <configuration>\n"
    "                    <systemPropertyVariables>\n"
    "                        <mutantenjagd.country>DE</mutantenjagd.country>\n"
    "                    </systemPropertyVariables>\n"
    "                </configuration>\n"
)
PIT = (
    "                <artifactId>pitest-maven</artifactId>\n"
    "                <version>${pitest.version}</version>\n"
)
PIT_CONFIGURED = PIT + (
    "                <configuration>\n"
    "                    <jvmArgs>\n"
    "                        <jvmArg>-Dmutantenjagd.country=DE</jvmArg>\n"
    "                    </jvmArgs>\n"
    "                </configuration>\n"
)


def patch(path, old, new):
    with open(path, encoding="utf-8") as handle:
        text = handle.read()
    if text.count(old) != 1:
        sys.exit("%s: expected exactly one occurrence of %r, found %d" % (path, old, text.count(old)))
    with open(path, "w", encoding="utf-8") as handle:
        handle.write(text.replace(old, new))
    print("patched", path)


def main():
    if len(sys.argv) != 3:
        sys.exit(__doc__)
    mode, path = sys.argv[1], sys.argv[2]
    if mode == "surefire":
        patch(path, SUREFIRE, SUREFIRE_CONFIGURED)
    elif mode == "pit-jvm-args":
        patch(path, PIT, PIT_CONFIGURED)
    else:
        sys.exit(__doc__)


if __name__ == "__main__":
    main()
