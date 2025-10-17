
package view;

import dao.AlunoDAO;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.Aluno;

public class AlunoView extends JFrame implements ActionListener {

    private JTextField txtRa, txtNome, txtEndereco, txtTelefone, txtEmail, txtCurso;
    private JButton btnCadastrar, btnAlterar, btnExcluir, btnConsultar;
    private JTable tabelaAlunos;
    private JScrollPane scrollPane;
    private AlunoDAO dao = new AlunoDAO();

    public AlunoView() {
        super("Gerenciamento de Alunos - UNISA");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 600);
        setLayout(null);

        add(new JLabel("RA:")).setBounds(10, 10, 80, 25);
        txtRa = new JTextField(); txtRa.setBounds(100, 10, 150, 25); add(txtRa);

        add(new JLabel("Nome:")).setBounds(10, 40, 80, 25);
        txtNome = new JTextField(); txtNome.setBounds(100, 40, 200, 25); add(txtNome);

        add(new JLabel("Endereço:")).setBounds(10, 70, 80, 25);
        txtEndereco = new JTextField(); txtEndereco.setBounds(100, 70, 200, 25); add(txtEndereco);

        add(new JLabel("Telefone:")).setBounds(10, 100, 80, 25);
        txtTelefone = new JTextField(); txtTelefone.setBounds(100, 100, 150, 25); add(txtTelefone);

        add(new JLabel("Email:")).setBounds(10, 130, 80, 25);
        txtEmail = new JTextField(); txtEmail.setBounds(100, 130, 200, 25); add(txtEmail);

        add(new JLabel("Curso:")).setBounds(10, 160, 80, 25);
        txtCurso = new JTextField(); txtCurso.setBounds(100, 160, 200, 25); add(txtCurso);

        btnCadastrar = new JButton("Cadastrar"); btnCadastrar.setBounds(10, 200, 120, 25); btnCadastrar.addActionListener(this); add(btnCadastrar);
        btnAlterar = new JButton("Alterar"); btnAlterar.setBounds(140, 200, 100, 25); btnAlterar.addActionListener(this); add(btnAlterar);
        btnExcluir = new JButton("Excluir"); btnExcluir.setBounds(250, 200, 100, 25); btnExcluir.addActionListener(this); add(btnExcluir);
        btnConsultar = new JButton("Atualizar Tabela"); btnConsultar.setBounds(360, 200, 150, 25); btnConsultar.addActionListener(this); add(btnConsultar);

        tabelaAlunos = new JTable(); scrollPane = new JScrollPane(tabelaAlunos); scrollPane.setBounds(10, 250, 760, 300); add(scrollPane);

        setVisible(true);
        carregarTabela();
    }

    private void carregarTabela() {
        List<Aluno> alunos = dao.listarTodos();
        String[] colunas = {"RA", "Nome", "Endereço", "Telefone", "Email", "Curso"};
        DefaultTableModel model = new DefaultTableModel(colunas, 0);

        for (Aluno a : alunos) {
            model.addRow(new Object[]{a.getRa(), a.getNome(), a.getEndereco(), a.getTelefone(), a.getEmail(), a.getCurso()});
        }
        tabelaAlunos.setModel(model);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnCadastrar) {
            Aluno aluno = new Aluno(txtRa.getText(), txtNome.getText(), txtEndereco.getText(), txtTelefone.getText(), txtEmail.getText(), txtCurso.getText());
            dao.cadastrar(aluno);
            carregarTabela();
            JOptionPane.showMessageDialog(this, "Aluno cadastrado!");
        } else if (e.getSource() == btnAlterar) {
            Aluno aluno = new Aluno(txtRa.getText(), txtNome.getText(), txtEndereco.getText(), txtTelefone.getText(), txtEmail.getText(), txtCurso.getText());
            dao.alterar(aluno);
            carregarTabela();
            JOptionPane.showMessageDialog(this, "Aluno alterado!");
        } else if (e.getSource() == btnExcluir) {
            String ra = txtRa.getText();
            dao.excluir(ra);
            carregarTabela();
            JOptionPane.showMessageDialog(this, "Aluno excluído!");
        } else if (e.getSource() == btnConsultar) {
            carregarTabela();
            JOptionPane.showMessageDialog(this, "Tabela atualizada!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AlunoView());
    }
}
