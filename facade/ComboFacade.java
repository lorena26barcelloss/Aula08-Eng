package facade;

public class ComboFacade {
    private Combo combo;

    public void criarCombo(int codigo) {
        switch (codigo) {
            case 1: // Combo Master - R$ 35,90
                combo = new Combo(
                    new Burger("Big Cheddar", 20.00),
                    new Bebida("Coca-Cola 500ml", 8.90),
                    new Sobremesa("Sundae", 7.00)
                );
                break;
            case 2: // Super Combo - R$ 32,50
                combo = new Combo(
                    new Burger("Mega Bacon", 18.50),
                    new Bebida("Guaraná 500ml", 7.00),
                    new Sobremesa("Torta de Maçã", 7.00)
                );
                break;
            case 3: // Combo Kids - R$ 22,90
                combo = new Combo(
                    new Burger("Mini Burger", 12.90),
                    new Bebida("Suco 300ml", 5.00),
                    new Sobremesa("Sorvete Kids", 5.00)
                );
                break;
            default:
                System.out.println("Código de combo inválido!");
                break;
        }
    }
    
    public void exibirItens() {
        if (combo == null) {
            System.out.println("Nenhum combo criado ainda!");
            return;
        }
        
        System.out.println("\n=== Detalhes do Pedido ===");
        System.out.println("Hamburguer: " + combo.getBurger());
        System.out.println("Bebida: " + combo.getBebida());
        System.out.println("Sobremesa: " + combo.getSobremesa());
        System.out.println("==========================");
    }
    
    public double getPrecoTotal() {
        if (combo == null) {
            return 0.0;
        }
        return combo.getPrecoTotal();
    }
}