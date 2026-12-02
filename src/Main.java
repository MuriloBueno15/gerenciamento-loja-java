import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        Produto produto1 = new Produto(1, "Notebook",
                new BigDecimal("5000.00"), 10);
        System.out.println("ID: " + produto1.getId());
        System.out.println("Nome: " + produto1.getNome());
        System.out.println("Preço:R$ " + produto1.getPreco());
        System.out.println("Quantidade: " + produto1.getQuantidade());

        try {
            Produto produto2 = new Produto(2, "Mouse", new BigDecimal("80.00"), 10);
            System.out.println("ID: " + produto2.getId());
            System.out.println("Nome: " + produto2.getNome());
            System.out.println("Preço:R$ " + produto2.getPreco());
            System.out.println("Quantidade: " + produto2.getQuantidade());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("Sistema continua funcionando!");
    }
}