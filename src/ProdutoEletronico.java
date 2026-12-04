import java.math.BigDecimal;

public class ProdutoEletronico extends Produto {
    private int garantiaMeses;

    public ProdutoEletronico(int id, String nome, BigDecimal preco,
                             int quantidade, int garantiaMeses) {
        super(id, nome, preco, quantidade);
        setGarantiaMeses(garantiaMeses);
    }

    public int getGarantiaMeses() {

        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        if (garantiaMeses < 0) {
            throw new IllegalArgumentException("Garantia Inválida");
        }
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Garantia: " + garantiaMeses + " meses");
    }
}

