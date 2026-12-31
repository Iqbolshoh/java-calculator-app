import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.math.MathContext;

/**
 * A simple Swing calculator with a live expression display.
 *
 * <p>Arithmetic uses {@link BigDecimal}, so decimal sums such as {@code 0.1 + 0.2}
 * give {@code 0.3} instead of floating-point noise. Operations are evaluated left to
 * right as they are chained: {@code 2 + 3 * 4 = 20}.</p>
 */
public class Calculator implements ActionListener {
    static final String DIVIDE_BY_ZERO = "Cannot divide by zero";
    private static final int MAX_DIGITS = 16;
    private static final MathContext PRECISION = MathContext.DECIMAL64;

    private final JTextField display = new JTextField("0");

    /** Left-hand operand of the pending operation. */
    private BigDecimal accumulator;
    /** Pending operator ("+", "-", "*", "/"), empty when there is none. */
    private String operator = "";
    /** Number being typed; empty while waiting for the next operand. */
    private String entry = "0";
    /** True right after "=", so the next digit starts a new calculation. */
    private boolean showingResult;
    /** True after a division by zero, until a digit or "C" is pressed. */
    private boolean error;

    /** Builds the calculator panel: the display on top and the button grid below. */
    public JPanel createPanel() {
        JPanel root = new JPanel(new BorderLayout(0, 8));
        root.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        display.setEditable(false);
        display.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setPreferredSize(new Dimension(284, 56));
        root.add(display, BorderLayout.NORTH);

        JPanel keys = new JPanel(new GridBagLayout());
        String[][] rows = {
                {"C", "\u2190", "\u00B1", "/"},
                {"7", "8", "9", "*"},
                {"4", "5", "6", "-"},
                {"1", "2", "3", "+"},
                {"0", ".", "="},
        };
        GridBagConstraints c = new GridBagConstraints();
        c.fill = GridBagConstraints.BOTH;
        c.weightx = c.weighty = 1;
        c.insets = new Insets(3, 3, 3, 3);
        for (int y = 0; y < rows.length; y++) {
            int x = 0;
            for (String text : rows[y]) {
                JButton button = new JButton(text);
                button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
                button.setFocusable(false);
                button.addActionListener(this);
                c.gridx = x;
                c.gridy = y;
                c.gridwidth = text.equals("0") ? 2 : 1; // the wide zero key
                keys.add(button, c);
                x += c.gridwidth;
            }
        }
        root.add(keys, BorderLayout.CENTER);
        return root;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        press(e.getActionCommand());
    }

    /** Handles one key press and refreshes the display. */
    public void press(String key) {
        if (key.matches("[0-9]")) {
            typeDigit(key);
        } else if (key.equals(".")) {
            typeDecimalPoint();
        } else if (key.equals("C")) {
            clear();
        } else if (key.equals("\u2190")) {
            backspace();
        } else if (key.equals("\u00B1")) {
            toggleSign();
        } else if (key.equals("=")) {
            calculate();
        } else if (key.length() == 1 && "+-*/".contains(key)) {
            chooseOperator(key);
        }
        refreshDisplay();
    }

    public String getDisplayText() {
        return display.getText();
    }

    private void typeDigit(String digit) {
        if (error || showingResult) {
            clear();
        }
        if (entry.replace("-", "").replace(".", "").length() >= MAX_DIGITS) {
            return;
        }
        if (entry.equals("0")) {
            entry = digit;
        } else if (entry.equals("-0")) {
            entry = "-" + digit;
        } else {
            entry += digit;
        }
    }

    private void typeDecimalPoint() {
        if (error || showingResult) {
            clear();
        }
        if (entry.isEmpty() || entry.equals("-")) {
            entry += "0";
        }
        if (!entry.contains(".")) {
            entry += ".";
        }
    }

    private void backspace() {
        if (error || showingResult || entry.isEmpty()) {
            return;
        }
        entry = entry.substring(0, entry.length() - 1);
        if (entry.isEmpty() || entry.equals("-")) {
            entry = operator.isEmpty() ? "0" : "";
        }
    }

    private void toggleSign() {
        if (error || entry.isEmpty()) {
            return;
        }
        showingResult = false; // a negated result becomes a new entry
        entry = entry.startsWith("-") ? entry.substring(1) : "-" + entry;
    }

    private void chooseOperator(String op) {
        if (error) {
            return;
        }
        if (entry.isEmpty()) {
            operator = op; // a second operator key replaces the first one
            return;
        }
        BigDecimal value = parse(entry);
        if (operator.isEmpty()) {
            accumulator = value;
        } else {
            accumulator = evaluate(accumulator, value, operator);
            if (accumulator == null) {
                showError();
                return;
            }
        }
        operator = op;
        entry = "";
        showingResult = false;
    }

    private void calculate() {
        if (error || operator.isEmpty() || entry.isEmpty()) {
            return; // nothing to calculate yet, e.g. "5 + ="
        }
        BigDecimal value = evaluate(accumulator, parse(entry), operator);
        if (value == null) {
            showError();
            return;
        }
        accumulator = null;
        operator = "";
        entry = format(value);
        showingResult = true;
    }

    private void clear() {
        accumulator = null;
        operator = "";
        entry = "0";
        showingResult = false;
        error = false;
    }

    private void showError() {
        clear();
        error = true;
    }

    private void refreshDisplay() {
        if (error) {
            display.setText(DIVIDE_BY_ZERO);
        } else if (operator.isEmpty()) {
            display.setText(entry);
        } else {
            display.setText(format(accumulator) + " " + operator + " " + entry);
        }
        fitDisplayFont();
    }

    /** Shrinks the display font so long expressions and messages stay fully visible. */
    private void fitDisplayFont() {
        int width = (display.getWidth() > 0 ? display.getWidth() : display.getPreferredSize().width) - 16;
        int size = 24;
        Font font = display.getFont().deriveFont((float) size);
        while (size > 10 && display.getFontMetrics(font).stringWidth(display.getText()) > width) {
            font = font.deriveFont((float) --size);
        }
        display.setFont(font);
    }

    private static BigDecimal parse(String number) {
        String digits = number.endsWith(".") ? number + "0" : number;
        return digits.equals("-") ? BigDecimal.ZERO : new BigDecimal(digits);
    }

    /** Applies the operator; returns null on division by zero. */
    static BigDecimal evaluate(BigDecimal left, BigDecimal right, String operator) {
        return switch (operator) {
            case "+" -> left.add(right, PRECISION);
            case "-" -> left.subtract(right, PRECISION);
            case "*" -> left.multiply(right, PRECISION);
            case "/" -> right.signum() == 0 ? null : left.divide(right, PRECISION);
            default -> right;
        };
    }

    /** Formats a number without trailing zeros: 12 instead of 12.0. */
    static String format(BigDecimal value) {
        BigDecimal clean = value.round(PRECISION).stripTrailingZeros();
        if (clean.signum() == 0) {
            return "0";
        }
        String plain = clean.toPlainString();
        return plain.replace("-", "").replace(".", "").length() > MAX_DIGITS ? clean.toString() : plain;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Calculator");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(new Calculator().createPanel());
            frame.setSize(300, 440);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
