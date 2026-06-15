package view;

import dao.ClienteDAO;
import model.Cliente;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaCliente extends JFrame {

    JTextField txtNome = new JTextField();
    JTextField txtCpf = new JTextField();
    JTextField txtTelefone = new JTextField();
    JTextField txtEmail = new JTextField();
    JTable tabela;
    DefaultTableModel modelo;

    public TelaCliente() {
        setTitle("Clientes");
        setSize(600, 520);
        setLayout(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(75, 0, 130));

        JLabel titulo = new JLabel("Cadastro de Clientes");
        titulo.setBounds(170, 10, 250, 35);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);

        JLabel lNome = new JLabel("Nome:");
        lNome.setBounds(20, 60, 80, 25);
        lNome.setForeground(Color.WHITE);
        lNome.setFont(new Font("Arial", Font.PLAIN, 13));
        txtNome.setBounds(100, 60, 200, 28);

        JLabel lCpf = new JLabel("CPF:");
        lCpf.setBounds(20, 100, 80, 25);
        lCpf.setForeground(Color.WHITE);
        lCpf.setFont(new Font("Arial", Font.PLAIN, 13));
        txtCpf.setBounds(100, 100, 200, 28);

        JLabel lTel = new JLabel("Telefone:");
        lTel.setBounds(20, 140, 80, 25);
        lTel.setForeground(Color.WHITE);
        lTel.setFont(new Font("Arial", Font.PLAIN, 13));
        txtTelefone.setBounds(100, 140, 200, 28);

        JLabel lEmail = new JLabel("Email:");
        lEmail.setBounds(20, 180, 80, 25);
        lEmail.setForeground(Color.WHITE);
        lEmail.setFont(new Font("Arial", Font.PLAIN, 13));
        txtEmail.setBounds(100, 180, 200, 28);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(100, 225, 120, 35);
        btnSalvar.setBackground(new Color(148, 0, 211));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setFont(new Font("Arial", Font.BOLD, 13));
        btnSalvar.setBorderPainted(false);
        btnSalvar.setFocusPainted(false);

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.setBounds(240, 225, 120, 35);
        btnVoltar.setBackground(new Color(180, 0, 100));
        btnVoltar.setForeground(Color.WHITE);
        btnVoltar.setFont(new Font("Arial", Font.BOLD, 13));
        btnVoltar.setBorderPainted(false);
        btnVoltar.setFocusPainted(false);

        modelo = new DefaultTableModel(new String[]{"ID","Nome","CPF","Telefone","Email"}, 0);
        tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBounds(20, 280, 540, 180);

        add(titulo);
        add(lNome); add(txtNome);
        add(lCpf); add(txtCpf);
        add(lTel); add(txtTelefone);
        add(lEmail); add(txtEmail);
        add(btnSalvar); add(btnVoltar); add(scroll);

        btnSalvar.addActionListener(e -> salvar());
        btnVoltar.addActionListener(e -> { new TelaPrincipal(); dispose(); });
        carregarTabela();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void salvar() {
        Cliente c = new Cliente(0, txtNome.getText(), txtCpf.getText(), txtTelefone.getText(), txtEmail.getText());
        new ClienteDAO().salvar(c);
        JOptionPane.showMessageDialog(this, "Cliente salvo!");
        txtNome.setText(""); txtCpf.setText(""); txtTelefone.setText(""); txtEmail.setText("");
        carregarTabela();
    }

    private void carregarTabela() {
        modelo.setRowCount(0);
        for (Cliente c : new ClienteDAO().listar()) {
            modelo.addRow(new Object[]{c.getId(), c.getNome(), c.getCpf(), c.getTelefone(), c.getEmail()});
        }
    }
}
