import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class BankAccount {
    Double Balance;

    public BankAccount(Double bal) { Balance = bal; }

    public Double getBalance() { return Balance; }

    public void addBalance(Double bal) { Balance += bal; }

    public void subBalance(Double bal) { Balance -= bal; }
}

public class Main {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000.00);
        System.out.println("Created bank account with a balance of $" + account.getBalance());

        // Creating GUI
        JFrame fr = new JFrame("BankApp");
        fr.setSize(600,400);
        fr.setVisible(true);

        // Creating holder for the balance
        JPanel balHolder = new JPanel();
        balHolder.setBounds(150,50,300,50);
        balHolder.setBackground(Color.darkGray);
        balHolder.setBorder(BorderFactory.createLineBorder(Color.white));
        fr.add(balHolder);

        // Creating text to display balance
        JLabel bal = new JLabel();
        bal.setHorizontalAlignment(SwingConstants.CENTER);
        bal.setText("Balance: " + account.getBalance());
        bal.setForeground(Color.white);
        balHolder.add(bal);

        // Withdraw/Deposit Buttons
        JButton wd = new JButton("Withdraw");
        wd.setBounds(200,175,200,40);
        wd.setBackground(Color.white);
        fr.add(wd);
        JButton dep = new JButton("Deposit");
        dep.setBounds(200,225,200,40);
        dep.setBackground(Color.white);
        fr.add(dep);

        // Field to set amount to withdraw/deposit
        TextField text = new TextField();
        text.setBounds(175,135,250,25);
        fr.add(text);

        // Setting Background
        JPanel pan = new JPanel();
        pan.setBackground(new Color(20, 20, 20));
        fr.add(pan);

        // Functionality for the buttons
        // Withdrawing money from the account
        wd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Double money = Double.parseDouble(text.getText());
                account.subBalance(money);
                bal.setText("Balance: " + account.getBalance());
                System.out.println("Withdrew $" + money + " from the bank account.");
            }
        });
        // Depositing money into the account
        dep.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Double money = Double.parseDouble(text.getText());
                account.addBalance(money);
                bal.setText("Balance: " + account.getBalance());
                System.out.println("Despoited $" + money + " from the bank account.");
            }
        });
    }
}