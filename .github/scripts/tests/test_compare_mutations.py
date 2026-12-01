"""Black-box tests of compare-mutations.py."""
import unittest

from support import fixture, run_script


class CompareMutationsTest(unittest.TestCase):

    def test_same_report_twice_is_equal_and_exits_with_0(self):
        done = run_script("compare-mutations.py", fixture("all-detected.xml"), fixture("all-detected.xml"))

        self.assertEqual(0, done.returncode, done.stderr)
        self.assertIn("all-detected.xml: 15 mutants, {'KILLED': 15}", done.stdout)
        self.assertTrue(done.stdout.endswith("both reports hold the same mutants with the same status\n"))

    def test_a_mutant_with_another_status_is_named_and_exits_with_1(self):
        done = run_script("compare-mutations.py", fixture("all-detected.xml"), fixture("test-weakened.xml"))

        self.assertEqual(1, done.returncode)
        self.assertIn("test-weakened.xml: 15 mutants, {'KILLED': 14, 'SURVIVED': 1}", done.stdout)
        self.assertIn("different status: io.github.astrapi69.mutantenjagd.PriceCalculator | total | 6 | "
                      "MathMutator | Replaced integer multiplication with division\n", done.stdout)
        self.assertEqual(1, done.stdout.count("different status: "))
        self.assertNotIn("only in the", done.stdout)
        self.assertNotIn("both reports hold the same mutants", done.stdout)

    def test_mutants_of_only_one_report_are_named_for_either_side(self):
        added = "PriceCalculator | totalWithShipping | 10 | MathMutator | Replaced integer addition with subtraction\n"

        first_has_more = run_script("compare-mutations.py", fixture("new-tested-code.xml"),
                                    fixture("all-detected.xml"))
        second_has_more = run_script("compare-mutations.py", fixture("all-detected.xml"),
                                     fixture("new-tested-code.xml"))

        self.assertEqual(1, first_has_more.returncode)
        self.assertEqual(3, first_has_more.stdout.count("only in the first: "))
        self.assertNotIn("only in the second: ", first_has_more.stdout)
        self.assertIn("only in the first: io.github.astrapi69.mutantenjagd." + added, first_has_more.stdout)
        self.assertEqual(1, second_has_more.returncode)
        self.assertEqual(3, second_has_more.stdout.count("only in the second: "))
        self.assertNotIn("only in the first: ", second_has_more.stdout)
        self.assertIn("only in the second: io.github.astrapi69.mutantenjagd." + added, second_has_more.stdout)

    def test_a_report_that_does_not_exist_fails(self):
        done = run_script("compare-mutations.py", fixture("all-detected.xml"), fixture("no-such-report.xml"))

        self.assertNotEqual(0, done.returncode)
        self.assertNotIn("both reports hold the same mutants", done.stdout)


if __name__ == "__main__":
    unittest.main()
