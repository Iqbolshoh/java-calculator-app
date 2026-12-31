/**
 * Plain-Java checks of the calculator logic (no test framework needed).
 *
 * <pre>
 * javac -d out src/Calculator.java test/CalculatorTest.java
 * java -cp out CalculatorTest
 * </pre>
 */
public class CalculatorTest {
    /** Each case: the keys pressed (space separated) and the expected display text. */
    private static final String[][] CASES = {
            {"1 2 + 3 =", "15"},
            {"7 / 0 =", Calculator.DIVIDE_BY_ZERO},
            {"7 / 0 = 5", "5"},
            {"7 / 0 = +", Calculator.DIVIDE_BY_ZERO},
            {"5 + - 3 =", "2"},
            {"5 + =", "5 + "},
            {"2 + 3 * 4 =", "20"},
            {"9 / 3 =", "3"},
            {"0 . 1 + 0 . 2 =", "0.3"},
            {"1 / 3 =", "0.3333333333333333"},
            {"1 0 / 4 =", "2.5"},
            {". 5 * 4 =", "2"},
            {"5 . . 5 =", "5.5"},
            {"8 =", "8"},
            {"6 * 7 = + 2 =", "44"},
            {"6 * 7 = 3", "3"},
            {"9 \u00B1 + 4 =", "-5"},
            {"1 2 3 \u2190", "12"},
            {"5 + 3 \u2190", "5 + "},
            {"2 - 5 =", "-3"},
            {"3 . 5 * 2 =", "7"},
            {"0 0 0 7", "7"},
            {"5 / 0 + 2 =", "2"},
            {"1 + 2 + 3 + 4 =", "10"},
            {"9 9 9 9 9 9 9 9 9 9 * 9 9 9 9 9 9 9 9 9 9 =", "9.999999998E+19"},
            {"C", "0"},
            {"4 + 5 C", "0"},
    };

    public static void main(String[] args) {
        int failed = 0;
        for (String[] testCase : CASES) {
            Calculator calculator = new Calculator();
            for (String key : testCase[0].split(" ")) {
                calculator.press(key);
            }
            String actual = calculator.getDisplayText();
            boolean passed = actual.equals(testCase[1]);
            if (!passed) {
                failed++;
            }
            System.out.printf("%s  %-48s -> %s%n", passed ? "PASS" : "FAIL", testCase[0],
                    passed ? actual : actual + "   (expected " + testCase[1] + ")");
        }
        System.out.println(failed == 0
                ? "All " + CASES.length + " checks passed."
                : failed + " of " + CASES.length + " checks FAILED.");
        System.exit(failed == 0 ? 0 : 1);
    }
}
