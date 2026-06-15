package view;

import dao.ClienteDAO;
import dao.ConsultaDAO;
import model.Cliente;
import model.Consulta;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TelaConsulta extends JFrame {

    JComboBox<String> cbCliente = new JComboBox<>();
    JTextField txtData = new JTextField();
    JTextField txtHorario = new JTextField();
    JTextField txtObs = new JTextField();
    JTable tabela;
    DefaultTableModel modelo;
    List<Cliente> clientes;

    public TelaConsulta() {
        setTitle("Consultas");
        setSize(600, 520);
        setLayout(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        getContentPane().setBackground(new Color(75, 0, 130));

        JLabel titulo = new JLabel("Agendamento de Consultas");
        titulo.setBounds(150, 10, 300, 35);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);

        JLabel lCli = new JLabel("Cliente:");
        lCli.setBounds(20, 60, 80, 25);
        lCli.setForeground(Color.WHITE);
        lCli.setFont(new Font("Arial", Font.PLAIN, 13));
        cbCliente.setBounds(100, 60, 200, 28);

        JLabel lData = new JLabel("Data:");
        lData.setBounds(20, 100, 80, 25);
        lData.setForeground(Color.WHITE);
        lData.setFont(new Font("Arial", Font.PLAIN, 13));
        txtData.setBounds(100, 100, 200, 28);

        JLabel lHor = new JLabel("Horario:");
        lHor.setBounds(20, 140, 80, 25);
        lHor.setForeground(Color.WHITE);
        lHor.setFont(new Font("Arial", Font.PLAIN, 13));
        txtHorario.setBounds(100, 140, 200, 28);

        JLabel lObs = new JLabel("Obs:");
        lObs.setBounds(20, 180, 80, 25);
        lObs.setForeground(Color.WHITE);
        lObs.setFont(new Font("Arial", Font.PLAIN, 13));
        txtObs.setBounds(100, 180, 200, 28);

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

        modelo = new DefaultTableModel(new String[]{"ID","Cliente","Data","Horario","Obs"}, 0);
        tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBounds(20, 280, 540, 180);

        add(titulo);
        add(lCli); add(cbCliente);
        add(lData); add(txtData);
        add(lHor); add(txtHorario);
        add(lObs); add(txtObs);
        add(btnSalvar); add(btnVoltar); add(scroll);

        btnSalvar.addActionListener(e -> salvar());
        btnVoltar.addActionListener(e -> { new TelaPrincipal(); dispose(); });
        carregarClientes();
        carregarTabela();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void carregarClientes() {
        clientes = new ClienteDAO().listar();
        for (Cliente c : clientes) cbCliente.addItem(c.getNome());
    }

    private void salvar() {
        int i = cbCliente.getSelectedIndex();
        if (i < 0) { JOptionPane.showMessageDialog(this, "Selecione um cliente!"); return; }
        Consulta c = new Consulta(0, clientes.get(i).getId(), txtData.getText(), txtHorario.getText(), txtObs.getText());
        new ConsultaDAO().salvar(c);
        JOptionPane.showMessageDialog(this, "Consulta salva!");
        txtData.setText(""); txtHorario.setText(""); txtObs.setText("");
        carregarTabela();
    }

    private void carregarTabela() {
        modelo.setRowCount(0);
        for (Consulta c : new ConsultaDAO().listar()) {
            String nome = clientes.stream().filter(cl -> cl.getId() == c.getClienteId()).map(Cliente::getNome).findFirst().orElse("?");
            modelo.addRow(new Object[]{c.getId(), nome, c.getDataConsulta(), c.getHorario(), c.getObservacao()});
        }
    }
}
