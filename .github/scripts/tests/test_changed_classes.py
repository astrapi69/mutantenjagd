"""Black-box tests of changed-classes.py, each in a git repository made for the test."""
import os
import subprocess
import tempfile
import unittest

from support import run_script

MAIN = "src/main/java/org/example/"
TEST = "src/test/java/org/example/"


class ChangedClassesTest(unittest.TestCase):

    def setUp(self):
        self.directory = tempfile.TemporaryDirectory()
        self.addCleanup(self.directory.cleanup)
        self.repository = self.directory.name
        self.git("init", "--quiet")
        for path in (MAIN + "Price.java", MAIN + "Order.java", MAIN + "package-info.java",
                     MAIN + "deep/Tax.java", TEST + "PriceTest.java", "README.md"):
            self.write(path, "first\n")
        self.commit("first")

    def git(self, *args):
        subprocess.run(["git", "-c", "user.name=test", "-c", "user.email=test@example.org",
                        "-c", "commit.gpgsign=false", *args],
                       cwd=self.repository, check=True, capture_output=True, text=True)

    def write(self, path, text):
        target = os.path.join(self.repository, path)
        os.makedirs(os.path.dirname(target), exist_ok=True)
        with open(target, "w", encoding="utf-8") as handle:
            handle.write(text)

    def commit(self, message):
        self.git("add", ".")
        self.git("commit", "--quiet", "-m", message)

    def changed_classes(self, base):
        done = run_script("changed-classes.py", base, cwd=self.repository)
        self.assertEqual(0, done.returncode, done.stderr)
        return done.stdout

    def test_nothing_changed_prints_an_empty_line(self):
        self.assertEqual("\n", self.changed_classes("HEAD"))

    def test_an_uncommitted_change_of_a_production_class_is_its_class_name_with_a_star(self):
        self.write(MAIN + "Price.java", "second\n")

        self.assertEqual("org.example.Price*\n", self.changed_classes("HEAD"))

    def test_committed_changes_since_the_base_are_listed_sorted_and_comma_separated(self):
        self.write(MAIN + "deep/Tax.java", "second\n")
        self.write(MAIN + "Price.java", "second\n")
        self.write(MAIN + "Order.java", "second\n")
        self.commit("second")

        self.assertEqual("org.example.Order*,org.example.Price*,org.example.deep.Tax*\n",
                         self.changed_classes("HEAD~1"))

    def test_tests_other_files_and_package_info_are_left_out(self):
        self.write(TEST + "PriceTest.java", "second\n")
        self.write(MAIN + "package-info.java", "second\n")
        self.write("README.md", "second\n")
        self.write(MAIN + "notes.txt", "second\n")
        self.git("add", ".")

        self.assertEqual("\n", self.changed_classes("HEAD"))

    def test_an_unknown_base_fails(self):
        done = run_script("changed-classes.py", "no-such-ref", cwd=self.repository)

        self.assertNotEqual(0, done.returncode)
        self.assertEqual("", done.stdout)


if __name__ == "__main__":
    unittest.main()
