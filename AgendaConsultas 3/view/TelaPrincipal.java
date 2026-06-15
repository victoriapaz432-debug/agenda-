package view;

import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    public TelaPrincipal() {
        setTitle("Agenda Consultas");
        setSize(420, 420);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(new Color(25, 0, 50));

        JLabel titulo = new JLabel("Agenda Consultas");
        titulo.setBounds(85, 30, 280, 35);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(new Color(218, 112, 214));

        JLabel sub = new JLabel("O que deseja fazer?");
        sub.setBounds(140, 65, 200, 20);
        sub.setFont(new Font("Arial", Font.PLAIN, 13));
        sub.setForeground(new Color(180, 150, 200));

        JButton btnClientes = criarBotao("Gerenciar Clientes", new Color(100, 0, 180));
        btnClientes.setBounds(60, 110, 290, 55);

        JButton btnConsultas = criarBotao("Agendar Consultas", new Color(100, 0, 180));
        btnConsultas.setBounds(60, 185, 290, 55);

        JButton btnSair = criarBotao("Sair do Sistema", new Color(140, 0, 80));
        btnSair.setBounds(60, 260, 290, 55);

        add(titulo);
        add(sub);
        add(btnClientes);
        add(btnConsultas);
        add(btnSair);

        btnClientes.addActionListener(e -> { new TelaCliente(); dispose(); });
        btnConsultas.addActionListener(e -> { new TelaConsulta(); dispose(); });
        btnSair.addActionListener(e -> System.exit(0));

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JButton criarBotao(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 15));
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return btn;
    }
}
