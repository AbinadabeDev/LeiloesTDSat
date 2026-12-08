import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class vendasVIEW extends JFrame {
    private final DefaultTableModel modelo = new DefaultTableModel(
            new Object[]{"ID", "Nome", "Valor", "Status"}, 0) {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };

    public vendasVIEW() {
        super("Sistema de Leilões - Vendas");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(12, 12));
        JLabel titulo = new JLabel("Produtos vendidos", JLabel.CENTER);
        titulo.setFont(new java.awt.Font("Lucida Fax", java.awt.Font.PLAIN, 18));
        add(titulo, BorderLayout.NORTH);
        add(new JScrollPane(new JTable(modelo)), BorderLayout.CENTER);
        JPanel acoes = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton atualizar = new JButton("Atualizar");
        atualizar.addActionListener(e -> listarVendas());
        JButton voltar = new JButton("Voltar");
        voltar.addActionListener(e -> dispose());
        acoes.add(atualizar);
        acoes.add(voltar);
        add(acoes, BorderLayout.SOUTH);
        setSize(560, 400);
        setLocationRelativeTo(null);
        listarVendas();
    }

    private void listarVendas() {
        try {
            var produtos = new ProdutosDAO().listarProdutosVendidos();
            modelo.setRowCount(0);
            for (ProdutosDTO produto : produtos) {
                modelo.addRow(new Object[]{produto.getId(), produto.getNome(),
                    produto.getValor(), produto.getStatus()});
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Não foi possível consultar as vendas: " + ex.getMessage(),
                    "Erro na consulta", JOptionPane.ERROR_MESSAGE);
        }
    }
}
