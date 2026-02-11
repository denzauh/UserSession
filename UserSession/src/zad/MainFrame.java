package zad;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private JMenuItem menuSprzedaz, menuRaporty, menuZarzadzanie;
    private JLabel statusBar;

    public MainFrame() {
        setTitle("System Obsługi Sklepu");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Opcje");
        menuSprzedaz = new JMenuItem("Sprzedaż");
        menuRaporty = new JMenuItem("Raporty");
        menuZarzadzanie = new JMenuItem("Zarządzanie Użytkownikami");

        menu.add(menuSprzedaz);
        menu.add(menuRaporty);
        menu.add(menuZarzadzanie);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        statusBar = new JLabel();
        statusBar.setBorder(BorderFactory.createEtchedBorder());
        add(statusBar, BorderLayout.SOUTH);

        ustawRole();
    }

    private void ustawRole() {
        User user = Session.getUser();
        if (user == null) return;

        statusBar.setText("Zalogowano jako: " + user.getLogin() + " | Rola: " + user.getRola());

        if (user.getRola().equals("ADMIN")) {
            menuSprzedaz.setEnabled(true);
            menuRaporty.setEnabled(true);
            menuZarzadzanie.setVisible(true);
        } else {
            menuSprzedaz.setEnabled(true);
            menuRaporty.setEnabled(false);
            menuZarzadzanie.setVisible(false);
        }
    }

    public static void main(String[] args) {
        LoginDialog loginDialog = new LoginDialog(null);
        loginDialog.setVisible(true);

        if (loginDialog.isSucceeded()) {
            SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
        } else {
            System.exit(0);
        }
    }
}
