import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProdutosDAO {
    public void cadastrarProduto(ProdutosDTO produto) throws SQLException {
        String sql = "INSERT INTO produtos (nome, valor, status) VALUES (?, ?, ?)";
        try (Connection conn = new conectaDAO().connectDB();
             PreparedStatement prep = conn.prepareStatement(sql)) {
            prep.setString(1, produto.getNome());
            prep.setInt(2, produto.getValor());
            prep.setString(3, produto.getStatus());
            if (prep.executeUpdate() != 1) {
                throw new SQLException("O produto não foi cadastrado.");
            }
        }
    }

    public ArrayList<ProdutosDTO> listarProdutos() throws SQLException {
        return consultarProdutos(null);
    }

    public ArrayList<ProdutosDTO> listarProdutosVendidos() throws SQLException {
        return consultarProdutos("Vendido");
    }

    private ArrayList<ProdutosDTO> consultarProdutos(String status) throws SQLException {
        String sql = "SELECT id, nome, valor, status FROM produtos"
                + (status == null ? "" : " WHERE status = ?") + " ORDER BY id";
        ArrayList<ProdutosDTO> produtos = new ArrayList<>();
        try (Connection conn = new conectaDAO().connectDB();
             PreparedStatement prep = conn.prepareStatement(sql)) {
            if (status != null) {
                prep.setString(1, status);
            }
            try (ResultSet resultado = prep.executeQuery()) {
                while (resultado.next()) {
                    ProdutosDTO produto = new ProdutosDTO();
                    produto.setId(resultado.getInt("id"));
                    produto.setNome(resultado.getString("nome"));
                    produto.setValor(resultado.getInt("valor"));
                    produto.setStatus(resultado.getString("status"));
                    produtos.add(produto);
                }
            }
        }
        return produtos;
    }

    public boolean venderProduto(int id) throws SQLException {
        String sql = "UPDATE produtos SET status = ? WHERE id = ? AND status = ?";
        try (Connection conn = new conectaDAO().connectDB();
             PreparedStatement prep = conn.prepareStatement(sql)) {
            prep.setString(1, "Vendido");
            prep.setInt(2, id);
            prep.setString(3, "A Venda");
            return prep.executeUpdate() == 1;
        }
    }
}
