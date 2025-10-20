package facade;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("╔════════════════════════════════╗");
        System.out.println("║   LANCHONETE FAST-FOOD        ║");
        System.out.println("╚════════════════════════════════╝");
        System.out.println("\n=== MENU DE COMBOS ===");
        System.out.println("1 - Combo Master    (R$ 35,90)");
        System.out.println("2 - Super Combo     (R$ 32,50)");
        System.out.println("3 - Combo Kids      (R$ 22,90)");
        System.out.println("4 - Montar meu combo personalizado");
        System.out.println("0 - Sair");
        
        boolean continuar = true;
        ComboFacade facade = new ComboFacade();
        
        while (continuar) {
            System.out.print("\nSua escolha: ");
            int escolha = scanner.nextInt();
            
            if (escolha == 0) {
                System.out.println("Obrigado pela preferência!");
                continuar = false;
            } else if (escolha >= 1 && escolha <= 3) {
                facade.criarCombo(escolha);
                facade.exibirItens();
                System.out.printf("\nTotal a pagar: R$ %.2f\n", 
                                facade.getPrecoTotal());
            } else {
                System.out.println("Opção inválida!");
            }
        }
        
        scanner.close();
    }
}

class ComboFacade {
    private java.util.List<String> itens = new java.util.ArrayList<>();
    private double precoTotal = 0.0;

    public void criarCombo(int opcao) {
        itens.clear();
        precoTotal = 0.0;
        switch (opcao) {
            case 1:
                itens.add("Hambúrguer Master");
                itens.add("Batata Grande");
                itens.add("Refrigerante 600ml");
                precoTotal = 35.90;
                break;
            case 2:
                itens.add("Super Hambúrguer");
                itens.add("Batata Média");
                itens.add("Refrigerante 600ml");
                precoTotal = 32.50;
                break;
            case 3:
                itens.add("Hambúrguer Kids");
                itens.add("Batata Pequena");
                itens.add("Suco");
                precoTotal = 22.90;
                break;
            default:
                itens.add("Combo inválido");
                precoTotal = 0.0;
                break;
        }
    }

    public void exibirItens() {
        System.out.println("\nItens do combo:");
        for (String item : itens) {
            System.out.println("- " + item);
        }
    }

    public double getPrecoTotal() {
        return precoTotal;
    }
}