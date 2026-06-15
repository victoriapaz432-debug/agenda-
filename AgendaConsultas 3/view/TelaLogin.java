package view;

import dao.LoginDAO;
import javax.swing.*;
import java.awt.*;

public class TelaLogin extends JFrame {

    JTextField txtUser = new JTextField();
    JPasswordField txtPass = new JPasswordField();
    JButton btn = new JButton("Entrar");

    public TelaLogin() {
        setTitle("Agenda Consultas");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(75, 0, 130));

        JLabel titulo = new JLabel("Agenda Consultas");
        titulo.setBounds(100, 30, 250, 35);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);

        JLabel lUser = new JLabel("Usuario:");
        lUser.setBounds(80, 90, 100, 25);
        lUser.setForeground(Color.WHITE);
        lUser.setFont(new Font("Arial", Font.PLAIN, 14));

        JLabel lPass = new JLabel("Senha:");
        lPass.setBounds(80, 135, 100, 25);
        lPass.setForeground(Color.WHITE);
        lPass.setFont(new Font("Arial", Font.PLAIN, 14));

        txtUser.setBounds(160, 90, 160, 28);
        txtPass.setBounds(160, 135, 160, 28);

        btn.setBounds(120, 190, 150, 35);
        btn.setBackground(new Color(148, 0, 211));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);

        add(titulo);
        add(lUser); add(txtUser);
        add(lPass); add(txtPass);
        add(btn);

        btn.addActionListener(e -> login());
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void login() {
        LoginDAO dao = new LoginDAO();
        boolean ok = dao.autenticar(txtUser.getText(), String.valueOf(txtPass.getPassword()));
        if (ok) { new TelaPrincipal(); dispose(); }
        else { JOptionPane.showMessageDialog(this, "Usuario ou senha incorretos!"); }
    }
}
