import java.math.BigDecimal;

public class ProdutoPeriferico extends Produto {
    private String tipoConexao;

    public ProdutoPeriferico(int id, String nome,
                             BigDecimal preco, int quantidade, String tipoConexao) {
        super(id, nome, preco, quantidade);
        setTipoConexao(tipoConexao);
    }

    public String getTipoConexao() {
        return tipoConexao;
    }

    public void setTipoConexao(String tipoConexao) {
        if (tipoConexao == null || tipoConexao.isBlank()) {
            throw new IllegalArgumentException("Tipo de conexão inválido!");
        }
        this.tipoConexao = tipoConexao;
    }
    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Tipo de conexão: " + tipoConexao);
    }
}
