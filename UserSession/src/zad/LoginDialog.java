package zad;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class LoginDialog extends JDialog {

    private JTextField loginField;
    private JPasswordField hasloField;
    private boolean succeeded;

    private Map<String, User> users = new HashMap<>();

    public LoginDialog(Frame parent) {
        super(parent, "Logowanie", true);

        users.put("admin", new User("admin", "admin123", "ADMIN"));
        users.put("user", new User("user", "user123", "USER"));

        JPanel panel = new JPanel(new GridLayout(3, 2));
        panel.add(new JLabel("Login:"));
        loginField = new JTextField();
        panel.add(loginField);
        panel.add(new JLabel("Hasło:"));
        hasloField = new JPasswordField();
        panel.add(hasloField);

        JButton loginButton = new JButton("Zaloguj");
        JButton cancelButton = new JButton("Anuluj");

        panel.add(loginButton);
        panel.add(cancelButton);

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String login = loginField.getText();
                String haslo = new String(hasloField.getPassword());

                if (users.containsKey(login) && users.get(login).getHaslo().equals(haslo)) {
                    Session.login(users.get(login));
                    succeeded = true;
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(LoginDialog.this,
                            "Niepoprawny login lub hasło",
                            "Błąd",
                            JOptionPane.ERROR_MESSAGE);
                    loginField.setText("");
                    hasloField.setText("");
                    succeeded = false;
                }
            }
        });

        cancelButton.addActionListener(e -> dispose());

        getContentPane().add(panel, BorderLayout.CENTER);
        pack();
        setLocationRelativeTo(parent);
    }
    public boolean isSucceeded() { return succeeded; }
}
