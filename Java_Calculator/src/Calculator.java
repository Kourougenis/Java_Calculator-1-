import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Use CalculatorEngine for computation and validation
import java.text.DecimalFormat;

public class Calculator implements ActionListener{


    JFrame frame;
    JTextField textfield;
    JButton[] numberButtons = new JButton[10];

    JButton[] functionButtons = new JButton[16];


    JButton addButton,subButton,mulButton,divButton;
    JButton decButton, equButton, delButton, clrButton, negButton;


    JButton cosButton, sinButton, tanButton, logButton, piButton, sqrtButton, powButton;

    JPanel panel;
    Font myFont = new Font("Ink Free",Font.BOLD,20);
    double num1=0,num2=0,result=0;
    char operator;
    DecimalFormat displayFormat = new DecimalFormat("0.###############");

    Calculator(){

        frame = new JFrame("Scientific Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(450, 600);
        frame.setLayout(null);

        // txtfield ry8miseis
        textfield = new JTextField();
        textfield.setBounds(20, 20, 395, 50);
        textfield.setFont(myFont);
        textfield.setEditable(false);

        // arxikopoihsh
        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");
        decButton = new JButton(".");
        equButton = new JButton("=");
        delButton = new JButton("Del");
        clrButton = new JButton("Clr");
        negButton = new JButton("(-)");
        cosButton = new JButton("cos");
        sinButton = new JButton("sin");
        tanButton = new JButton("tan");
        logButton = new JButton("log");
        piButton = new JButton("pi");
        sqrtButton = new JButton("sqrt");
        powButton = new JButton("^");

        //16 functionButtons
        functionButtons[0] = addButton;
        functionButtons[1] = subButton;
        functionButtons[2] = mulButton;
        functionButtons[3] = divButton;
        functionButtons[4] = decButton;
        functionButtons[5] = equButton;
        functionButtons[6] = delButton;
        functionButtons[7] = clrButton;
        functionButtons[8] = negButton;
        functionButtons[9] = cosButton;
        functionButtons[10] = sinButton;
        functionButtons[11] = tanButton;
        functionButtons[12] = logButton;
        functionButtons[13] = piButton;
        functionButtons[14] = sqrtButton;
        functionButtons[15] = powButton;


        //loop functionButtons
        Color purpleColor = new Color(128, 0, 128); // deep purple
        for(int i =0;i<16;i++) {
            functionButtons[i].addActionListener(this);
            functionButtons[i].setFont(myFont);
            functionButtons[i].setFocusable(false);
            functionButtons[i].setBackground(purpleColor);
            functionButtons[i].setForeground(Color.WHITE);
        }

        // loop numberButtons
        for(int i =0;i<10;i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].addActionListener(this);
            numberButtons[i].setFont(myFont);
            numberButtons[i].setFocusable(false);
        }


        panel = new JPanel();
        panel.setBounds(20, 80, 395, 400);
        panel.setLayout(new GridLayout(5,5,10,10));
        panel.setBackground(Color.LIGHT_GRAY);


        //sin, cos, tan, log, π
        panel.add(sinButton);
        panel.add(cosButton);
        panel.add(tanButton);
        panel.add(logButton);
        panel.add(piButton);

        // sqrt, ^, Del, Clr, /
        panel.add(sqrtButton);
        panel.add(powButton);
        panel.add(delButton);
        panel.add(clrButton);
        panel.add(divButton);

        // 7, 8, 9, *
        panel.add(numberButtons[7]);
        panel.add(numberButtons[8]);
        panel.add(numberButtons[9]);
        panel.add(mulButton);
        panel.add(negButton);
        //  4, 5, 6, -
        panel.add(numberButtons[4]);
        panel.add(numberButtons[5]);
        panel.add(numberButtons[6]);
        panel.add(subButton);
        panel.add(addButton);
        //  1, 2, 3, ., =
        panel.add(numberButtons[0]);
        panel.add(numberButtons[1]);
        panel.add(numberButtons[2]);
        panel.add(numberButtons[3]);
        panel.add(decButton);
        //panel.add(equButton);


        frame.add(panel);
        frame.add(textfield);
        // delButton, clrButton, negButton, cosButton efygan apo do
        equButton.setBounds(20, 490, 395, 50);
        frame.add(equButton);
        frame.setVisible(true);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        for(int i=0;i<10;i++) {
            if(e.getSource() == numberButtons[i]) {
                textfield.setText(textfield.getText().concat(String.valueOf(i)));
            }
        }



        if(e.getSource() == piButton) {
            textfield.setText(String.valueOf(Math.PI));
        }

        // scientific single-argument functions (cos, sin, tan, log, sqrt)
        if(e.getSource() == cosButton || e.getSource() == sinButton || e.getSource() == tanButton || e.getSource() == logButton || e.getSource() == sqrtButton) {
            String command = e.getActionCommand();
            try {
                double input = CalculatorEngine.parse(textfield.getText());
                double out;
                switch (command) {
                    case "cos": out = CalculatorEngine.cos(input); break;
                    case "sin": out = CalculatorEngine.sin(input); break;
                    case "tan": out = CalculatorEngine.tan(input); break;
                    case "log": out = CalculatorEngine.log10(input); break;
                    case "sqrt": out = CalculatorEngine.sqrt(input); break;
                    default: throw new CalculationException("Unknown function: " + command);
                }
                textfield.setText(displayFormat.format(out));
            } catch (CalculationException ex) {
                textfield.setText("Error: " + ex.getMessage());
            }
        }

        // binary operators
        if(e.getSource()==decButton) {
            // prevent multiple decimals in current entry
            String t = textfield.getText();
            if (!t.contains(".")) {
                if (t.isEmpty()) textfield.setText("0."); else textfield.setText(t.concat("."));
            }
        }
        if(e.getSource()==addButton) {
            try {
                num1 = CalculatorEngine.parse(textfield.getText());
                operator ='+';
                textfield.setText("");
            } catch (CalculationException ex) {
                textfield.setText("Error: " + ex.getMessage());
            }
        }
        if(e.getSource()==subButton) {
            try {
                num1 = CalculatorEngine.parse(textfield.getText());
                operator ='-';
                textfield.setText("");
            } catch (CalculationException ex) {
                textfield.setText("Error: " + ex.getMessage());
            }
        }
        if(e.getSource()==mulButton) {
            try {
                num1 = CalculatorEngine.parse(textfield.getText());
                operator ='*';
                textfield.setText("");
            } catch (CalculationException ex) {
                textfield.setText("Error: " + ex.getMessage());
            }
        }
        if(e.getSource()==divButton) {
            try {
                num1 = CalculatorEngine.parse(textfield.getText());
                operator ='/';
                textfield.setText("");
            } catch (CalculationException ex) {
                textfield.setText("Error: " + ex.getMessage());
            }
        }
         // dynamh
        if(e.getSource()==powButton) {
            try {
                num1 = CalculatorEngine.parse(textfield.getText());
                operator = '^';
                textfield.setText("");
            } catch (CalculationException ex) {
                textfield.setText("Error: " + ex.getMessage());
            }
        }

        // =
        if(e.getSource()==equButton) {
            try {
                num2 = CalculatorEngine.parse(textfield.getText());
                switch(operator) {
                    case '+': result = CalculatorEngine.add(num1, num2); break;
                    case '-': result = CalculatorEngine.subtract(num1, num2); break;
                    case '*': result = CalculatorEngine.multiply(num1, num2); break;
                    case '/': result = CalculatorEngine.divide(num1, num2); break;
                    case '^': result = CalculatorEngine.pow(num1, num2); break;
                    default:
                        // no operator chosen, just echo the number
                        result = num2;
                }
                textfield.setText(displayFormat.format(result));
                num1 = result;
            } catch (CalculationException ex) {
                textfield.setText("Error: " + ex.getMessage());
            }
        }

        // clear del neg
        if(e.getSource()==clrButton) {
            textfield.setText("");
            num1 = 0;
            num2 = 0;
            operator = ' ';
        }
        if(e.getSource()==delButton) {
            String string = textfield.getText();
            if (string.length() > 0) {
                textfield.setText(string.substring(0, string.length() - 1));
            }
        }
        if(e.getSource()==negButton) {
            try {
                double temp = CalculatorEngine.parse(textfield.getText());
                temp = CalculatorEngine.negate(temp);
                textfield.setText(displayFormat.format(temp));
            } catch (CalculationException ex) {
                textfield.setText("Error: " + ex.getMessage());
            }
        }
    }

}


