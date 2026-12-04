import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        Produto produto1 = new Produto(1, "Mouse",
                new BigDecimal("80.00"), 20);

        Produto produto2 = new ProdutoEletronico(2, "Notebook",
                new BigDecimal("3500.00"), 10, 12);

        Produto produto3 = new ProdutoPeriferico(3, "Teclado Gamer",
                new BigDecimal("350.00"), 15, "USB");
        try {
            Produto produto4 = new ProdutoEletronico(4, "Smartphone",
                    new BigDecimal("1500.00"), 5, -12);
            produto4.exibirInformacoes();
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }

        try {
            Produto produto5 = new ProdutoPeriferico(5, "HeadSet",
                    new BigDecimal("180.00"), 8, "");
            produto5.exibirInformacoes();

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Produto produto6 = new ProdutoPeriferico(6, "Mouse Gamer",
                    new BigDecimal("120.00"), 10, null);
            produto6.exibirInformacoes();

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            Produto produto7 = new ProdutoPeriferico(7, "WebCam",
                    new BigDecimal("200.00"), 5, "  ");
            produto7.exibirInformacoes();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        produto1.exibirInformacoes();
        produto2.exibirInformacoes();
        produto3.exibirInformacoes();

        System.out.println("O sistema continua funcionando!");
    }

}