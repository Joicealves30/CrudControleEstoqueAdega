package adegaConsole;

import adegaController.WineControl;
import adegaModel.Wine;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WineControl wineControl = new WineControl();
        int opcao = 0;

        System.out.println("=== Bem-vindo à Adega CRUD (Versão Console) ===");

        while (opcao != 5) {
            System.out.println("\n1. Cadastrar Vinho");
            System.out.println("2. Listar Vinhos");
            System.out.println("3. Editar Vinho");
            System.out.println("4. Excluir Vinho");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1:
                    Wine novoVinho = new Wine();
                    System.out.print("Nome do vinho: ");
                    novoVinho.setNome(scanner.nextLine());
                    System.out.print("Safra: ");
                    novoVinho.setSafra(scanner.nextLine());
                    System.out.print("Preço: ");
                    novoVinho.setPrecoGarrafa(scanner.nextDouble());
                    System.out.print("Estoque Inicial: ");
                    novoVinho.setEstoqueGarrafas(scanner.nextDouble());
                    
                    System.out.println(wineControl.salvar(novoVinho));
                    break;
                    
                case 2:
                    List<Wine> lista = wineControl.listarVinhos();
                    if (lista.isEmpty()) {
                        System.out.println("Nenhum vinho cadastrado.");
                    } else {
                        System.out.println("\n--- Vinhos em Estoque ---");
                        for (Wine v : lista) {
                            System.out.println(v.toString());
                        }
                    }
                    break;
                    
                case 3:
                    System.out.print("Digite o ID do vinho que deseja editar: ");
                    int idEditar = scanner.nextInt();
                    scanner.nextLine();
                    
                    Wine vinhoEditar = wineControl.buscarVinhoPorId(idEditar);
                    if (vinhoEditar != null) {
                        System.out.print("Novo Nome (" + vinhoEditar.getNome() + "): ");
                        vinhoEditar.setNome(scanner.nextLine());
                        System.out.print("Nova Safra (" + vinhoEditar.getSafra() + "): ");
                        vinhoEditar.setSafra(scanner.nextLine());
                        System.out.print("Novo Preço (" + vinhoEditar.getPrecoGarrafa() + "): ");
                        vinhoEditar.setPrecoGarrafa(scanner.nextDouble());
                        System.out.print("Novo Estoque (" + vinhoEditar.getEstoqueGarrafas() + "): ");
                        vinhoEditar.setEstoqueGarrafas(scanner.nextDouble());
                        
                        System.out.println(wineControl.salvar(vinhoEditar));
                    } else {
                        System.out.println("Vinho não encontrado.");
                    }
                    break;
                    
                case 4:
                    System.out.print("Digite o ID do vinho que deseja excluir: ");
                    int idExcluir = scanner.nextInt();
                    System.out.println(wineControl.excluirVinho(idExcluir));
                    break;
                    
                case 5:
                    System.out.println("Encerrando o sistema...");
                    break;
                    
                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }
}