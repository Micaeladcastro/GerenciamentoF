package principal;

import java.util.List;

import java.util.List;
import java.util.Scanner;

import sistemaGerenciamentoFuncionários.Empresa;
import sistemaGerenciamentoFuncionários.Funcionarios;


public class Main {

    public static void main(String[] args) {
        Empresa empresa = new Empresa(); 
        Scanner sc = new Scanner(System.in); 
        int opcao = 0; 

        while (opcao != 5) {
            
            System.out.println("\n--- MENU ---");
            System.out.println("(1) Adicionar Funcionário");
            System.out.println("(2) Buscar Funcionário por Id");
            System.out.println("(3) Buscar Funcionário por CPF");
            System.out.println("(4) Listar todos os funcionários (com filtro)");
            System.out.println("(5) Sair");
            System.out.print("Informe um numero: "); 
            
            // Evita problemas de buffer
            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
               
                System.out.println("\n❌ Erro: Por favor, digite um número de 1 a 5.");
                continue; 
            }

            switch(opcao) {
                case 1: // ADICIONAR
                    System.out.println("\n--- ADICIONAR FUNCIONÁRIO ---");
                    
                    System.out.print("Digite o nome: ");
                    String nome = sc.nextLine();
                    
                    System.out.print("Digite o CPF: ");
                    String cPF = sc.nextLine();
                    
                    System.out.print("Digite o id: ");
                    int id;
                    try {
                        id = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Erro: ID inválido. Tente novamente.");
                        break;
                    }
                    
                    System.out.print("Digite o cargo: ");
                    String cargo = sc.nextLine();
                    
                    System.out.print("Digite o salario: ");
                    double salario;
                     try {
                        salario = Double.parseDouble(sc.nextLine()); 
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Erro: Salário inválido. Tente novamente.");
                        break;
                    }
                    
                    // Cria e tenta adicionar o funcionário
                    Funcionarios novoFuncionario = new Funcionarios(nome, cPF, id, cargo, salario);
                    if(empresa.adicionarFuncionario(novoFuncionario)) {
                        System.out.println("✅ Adicionado com sucesso!");
                    } else {
                        System.out.println("⚠️ Este cadastro já existe no sistema (provavelmente ID ou CPF já cadastrado).");
                    }
                    break;   
                
                case 2: // BUSCAR POR ID, caso nao seja encontrado ele vai apresentar uma mensagem especifica
                    System.out.println("\n--- BUSCAR POR ID ---");
                    System.out.print("Digite o Id do funcionário que você está a procura: ");
                    int idDigita;
                    try {
                        idDigita = Integer.parseInt(sc.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("❌ Erro: ID inválido.");
                        break;
                    }

                    Funcionarios funcionarioEncontradoId = empresa.buscarFuncionarioPorId(idDigita);
                    if(funcionarioEncontradoId != null) {
                        // Exibir os dados do funcionário
                        System.out.println("✅ Funcionário Encontrado: " + funcionarioEncontradoId.getNome() + 
                                           " (ID: " + funcionarioEncontradoId.getId() + ")");
                        // Assume que exibirDados() existe na classe Funcionarios
                        funcionarioEncontradoId.exibirDados(); 
                    } else {
                        System.out.println("❌ Erro! Nenhum funcionário com o ID " + idDigita + " está registrado.");
                    }
                    break;
                
                case 3: // BUSCAR POR CPF
                    System.out.println("\n--- BUSCAR POR CPF ---");
                    // MENSAGEM CORRIGIDA
                    System.out.print("Digite o CPF do funcionário que você está a procura: ");
                    String cPFDigita = sc.nextLine(); 

                    Funcionarios funcionarioEncontradoCpf = empresa.buscarFuncionarioPorCpf(cPFDigita);
                    if(funcionarioEncontradoCpf != null) {
                         // Linha corrigida para exibir os dados do funcionário
                        System.out.println("✅ Funcionário Encontrado: " + funcionarioEncontradoCpf.getNome() + 
                                           " (CPF: " + funcionarioEncontradoCpf.getcpf() + ")");
                        // Assume que exibirDados() tem na classe Funcionarios
                        funcionarioEncontradoCpf.exibirDados(); 
                    } else {
                        System.out.println("❌ Erro! Nenhum funcionário com o CPF " + cPFDigita + " está registrado.");
                    }
                    break;
                
                case 4: // Listar
                    System.out.println("\n--- LISTAR FUNCIONÁRIOS ---");
                    System.out.print("Digite o NOME ou parte do nome para buscar (deixe em branco para listar todos): ");
                    String funcionarioL = sc.nextLine(); 

                    List<Funcionarios> listaFiltrada = empresa.listarFuncionarios(funcionarioL);

                    if (listaFiltrada.isEmpty()) {
                        System.out.println(" Nenhum funcionário encontrado com o filtro: '" + funcionarioL + "'.");
                    } else {
                        System.out.println("\n--- Funcionários encontrados por '" + funcionarioL + "' ---");
                        for (Funcionarios fU: listaFiltrada) {
                            fU.exibirDados(); 
                        }
                    }
                    break;

                case 5: 
                    System.out.println("\n Saindo do sistema. Até mais!");
                    break;
                    
                default:
                    System.out.println("\n❌ Opção inválida! Por favor, escolha um número de 1 a 5.");
                    break;
            } 
            
        } 
        
        
        sc.close(); 
    }
}