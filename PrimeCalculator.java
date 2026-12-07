
import java.awt.*;
import java.awt.event.*;
import java.math.BigInteger;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;

public class PrimeCalculator extends Frame implements ActionListener
{
    Label title, range, to, primeLabel;
    Label operationLabel, resultLabel;

    TextField startText, endText, resultText;

    TextArea primeArea;

    Choice operationChoice;

    Button findButton, calculateButton, clearButton;

    BigInteger[] primeNumbers;

    PrimeCalculator()
    {
        setTitle("Prime Number Statistical Calculator");
        setSize(900, 700);
        setLayout(null);
        setBackground(new Color(230, 240, 250));

        // Heading
        title = new Label("PRIME NUMBER STATISTICAL CALCULATOR");
        title.setFont(new Font("Serif", Font.BOLD, 24));
        title.setAlignment(Label.CENTER);
        title.setBounds(50, 40, 800, 40);
        add(title);

        // Range input
        range = new Label("RANGE :");
        range.setFont(new Font("Arial", Font.BOLD, 20));
        range.setBounds(150, 125, 100, 35);
        add(range);

        startText = new TextField();
        startText.setFont(new Font("Arial", Font.BOLD, 20));
        startText.setBounds(260, 120, 150, 45);
        add(startText);

        to = new Label("TO :");
        to.setFont(new Font("Arial", Font.BOLD, 20));
        to.setBounds(440, 125, 60, 35);
        add(to);

        endText = new TextField();
        endText.setFont(new Font("Arial", Font.BOLD, 20));
        endText.setBounds(510, 120, 150, 45);
        add(endText);

        // Find prime numbers button
        findButton = new Button("FIND PRIME NUMBERS");
        findButton.setFont(new Font("Arial", Font.BOLD, 16));
        findButton.setBounds(330, 190, 230, 45);
        add(findButton);
        findButton.addActionListener(this);

        // Prime numbers display
        primeLabel = new Label("PRIME NUMBERS :");
        primeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        primeLabel.setBounds(150, 270, 250, 30);
        add(primeLabel);

        primeArea = new TextArea();
        primeArea.setFont(new Font("Arial", Font.PLAIN, 18));
        primeArea.setBounds(150, 305, 600, 80);
        primeArea.setEditable(false);
        add(primeArea);

        // Operation selection
        operationLabel = new Label("CHOOSE OPERATION :");
        operationLabel.setFont(new Font("Arial", Font.BOLD, 18));
        operationLabel.setBounds(150, 420, 250, 35);
        add(operationLabel);

        operationChoice = new Choice();
        operationChoice.add("Addition (+)");
        operationChoice.add("Multiplication (*)");
        operationChoice.add("Mean (Average)");
        operationChoice.setFont(new Font("Arial", Font.PLAIN, 16));
        operationChoice.setBounds(410, 420, 220, 35);
        operationChoice.setEnabled(false);
        add(operationChoice);

        // Calculate button
        calculateButton = new Button("CALCULATE RESULT");
        calculateButton.setFont(new Font("Arial", Font.BOLD, 16));
        calculateButton.setBounds(330, 480, 230, 45);
        calculateButton.setEnabled(false);
        add(calculateButton);
        calculateButton.addActionListener(this);

        // Result label
        resultLabel = new Label("FINAL RESULT :");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 20));
        resultLabel.setBounds(200, 570, 170, 40);
        add(resultLabel);

        resultText = new TextField();
        resultText.setFont(new Font("Arial", Font.BOLD, 20));
        resultText.setBounds(370, 565, 350, 50);
        resultText.setEditable(false);
        add(resultText);

        // Clear button
        clearButton = new Button("CLEAR");
        clearButton.setFont(new Font("Arial", Font.BOLD, 16));
        clearButton.setBounds(390, 630, 120, 35);
        add(clearButton);
        clearButton.addActionListener(this);

        // Close window
        addWindowListener(new WindowAdapter()
        {
            public void windowClosing(WindowEvent e)
            {
                dispose();
            }
        });

        setVisible(true);
    }

    // Optimized prime checking
    boolean isPrime(int n)
    {
        if (n < 2)
            return false;

        for (int i = 2; i <= n / i; i++)
        {
            if (n % i == 0)
                return false;
        }

        return true;
    }

    // Find prime numbers in the given range
    void findPrimes()
    {
        try
        {
            String startValue = startText.getText().trim();
            String endValue = endText.getText().trim();

            if (startValue.isEmpty() || endValue.isEmpty())
            {
                showError("Please enter both starting and ending numbers.");
                return;
            }

            int start = Integer.parseInt(startValue);
            int end = Integer.parseInt(endValue);

            if (start > end)
            {
                showError("Starting number must not exceed ending number.");
                return;
            }

            if ((long) end - start > 100000)
            {
                showError("Please enter a range of at most 100001 numbers.");
                return;
            }

            ArrayList<BigInteger> list = new ArrayList<>();
            StringBuilder display = new StringBuilder();

            // Check every number, including 1
            for (int n = start; ; n++)
            {
                if (isPrime(n))
                {
                    list.add(BigInteger.valueOf(n));

                    if (display.length() > 0)
                        display.append(", ");

                    display.append(n);
                }

                if (n == end)
                    break;
            }

            primeNumbers = list.toArray(new BigInteger[0]);

            // Handle ranges with no prime numbers
            if (list.isEmpty())
            {
                primeArea.setText("No prime numbers found.");
                resultText.setText("No result");

                operationChoice.setEnabled(false);
                calculateButton.setEnabled(false);

                return;
            }

            // Display prime numbers
            primeArea.setText(display.toString());

            operationChoice.select(0);
            operationChoice.setEnabled(true);
            calculateButton.setEnabled(true);

            resultText.setText("Choose an operation");
        }
        catch (NumberFormatException ex)
        {
            showError("Please enter valid whole numbers only.");
        }
    }

    // Perform selected mathematical operation
    void performOperation()
    {
        if (primeNumbers == null || primeNumbers.length == 0)
            return;

        int selected = operationChoice.getSelectedIndex();

        BigInteger result;

        switch (selected)
        {
            case 0:
                // Addition
                result = BigInteger.ZERO;

                for (BigInteger n : primeNumbers)
                    result = result.add(n);

                resultText.setText(result.toString());
                break;

            case 1:
                // Multiplication
                result = BigInteger.ONE;

                for (BigInteger n : primeNumbers)
                    result = result.multiply(n);

                resultText.setText(result.toString());
                break;

            case 2:
                // Mean (Average)
                BigInteger sum = BigInteger.ZERO;

                for (BigInteger n : primeNumbers)
                    sum = sum.add(n);

                BigDecimal mean = new BigDecimal(sum).divide(
                    BigDecimal.valueOf(primeNumbers.length),
                    MathContext.DECIMAL128
                );

                resultText.setText(
                    mean.stripTrailingZeros().toPlainString()
                );
                break;
        }
    }

    // Display error message
    void showError(String message)
    {
        Dialog dialog = new Dialog(this, "Input Error", true);
        dialog.setLayout(new FlowLayout());

        dialog.add(new Label(message));

        Button ok = new Button("OK");
        ok.addActionListener(e -> dialog.dispose());

        dialog.add(ok);

        dialog.setSize(430, 120);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    // Handle button actions
    public void actionPerformed(ActionEvent e)
    {
        if (e.getSource() == findButton)
        {
            findPrimes();
        }
        else if (e.getSource() == calculateButton)
        {
            performOperation();
        }
        else if (e.getSource() == clearButton)
        {
            startText.setText("");
            endText.setText("");
            primeArea.setText("");
            resultText.setText("");

            operationChoice.select(0);
            operationChoice.setEnabled(false);
            calculateButton.setEnabled(false);

            primeNumbers = null;
        }
    }

    public static void main(String args[])
    {
        EventQueue.invokeLater(() ->
        {
            new PrimeCalculator();
        });
    }
}
