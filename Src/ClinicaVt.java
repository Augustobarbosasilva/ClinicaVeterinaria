import br.com.clinicaveterinaria.AnimalBase;
import br.com.clinicaveterinaria.Cachorro;
import br.com.clinicaveterinaria.Gato;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class ClinicaVt {
    private static final String ARQUIVO = "pacientes.txt";
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        List<AnimalBase> pacientes = carregarDados();
        int opcao = 0;
        System.out.println("=== Sistema da Clínica Veterinária (Com Banco de Dados TXT) ===");
        while (opcao != 6) {
            System.out.println("Escolha uma opção:");
            System.out.println("1 - Cadastrar Cachorro");
            System.out.println("2 - Cadastrar Gato");
            System.out.println("3 - Listar todos os animais");
            System.out.println("4 - Buscar animal pelo nome");
            System.out.println("5 - Remover animal pelo nome");
            System.out.println("6 - Sair");
            System.out.print("Opção: ");
            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Limpa o buffer
            } catch (InputMismatchException e) {
                System.out.println("Erro: Digite apenas números de 1 a 6!");
                scanner.nextLine(); // Descarta a entrada inválida
                continue;
            }
            if (opcao == 1) {
                System.out.println("--- Novo Cachorro ---");
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Raça: ");
                String raca = scanner.nextLine();
                int idade = lerIdadeValida(scanner);
                System.out.print("Porte (Pequeno, Médio, Grande): ");
                String porte = scanner.nextLine();
                pacientes.add(new Cachorro(nome, raca, idade, porte));

                salvarDados(pacientes);
                System.out.println("Cachorro cadastrado e salvo com sucesso!");
            } else if (opcao == 2) {
                System.out.println("--- Novo Gato ---");
                System.out.print("Nome: ");
                String nome = scanner.nextLine();
                System.out.print("Raça: ");
                String raca = scanner.nextLine();
                int idade = lerIdadeValida(scanner);
                System.out.print("Gosta de caixa? (s/n): ");
                boolean gostaDeCaixa = scanner.nextLine().equalsIgnoreCase("s");
                pacientes.add(new Gato(nome, raca, idade, gostaDeCaixa));
                salvarDados(pacientes);
                System.out.println("Gato cadastrado e salvo com sucesso!");
            } else if (opcao == 3) {
                System.out.println("--- Lista de Pacientes Cadastrados ---");
                if (pacientes.isEmpty()) {
                    System.out.println("Nenhum animal cadastrado.");
                } else {
                    for (AnimalBase animal : pacientes) {
                        System.out.println(animal);
                        animal.emitirSom();
System.out.println("-------------------------------------------------");
                    }
                }
            } else if (opcao == 4) {
                System.out.print("Digite o nome do animal para buscar: ");
                String nomeBusca = scanner.nextLine();
                boolean encontrado = false;
                for (AnimalBase animal : pacientes) {
                    if (animal.getNome().equalsIgnoreCase(nomeBusca)) {
                        System.out.println("Paciente encontrado:");
                        System.out.println(animal);
                        animal.emitirSom();
                        encontrado = true;
                    }
                }
                if (!encontrado) {
                    System.out.println("Nenhum animal encontrado com o nome '" + nomeBusca + 
"'.");
                }
            } else if (opcao == 5) {
                System.out.print("Digite o nome do animal para remover: ");
                String nomeRemover = scanner.nextLine();
                boolean removido = pacientes.removeIf(animal -> 


animal.getNome().equalsIgnoreCase(nomeRemover));
                if (removido) {
                    salvarDados(pacientes);
                    System.out.println("Paciente '" + nomeRemover + "' removido com sucesso!");
                } else {
                    System.out.println("Nenhum animal encontrado com o nome '" + nomeRemover + "'.");
                }
            } else if (opcao == 6) {
                System.out.println("Encerrando o sistema. Seus dados estão salvos em " + ARQUIVO + ".");
            } else {
                System.out.println("Opção inválida! Escolha entre 1 e 6.");
            }
        }
        scanner.close();
    }
    // Método auxiliar com try-catch para garantir leitura numérica segura
    private static int lerIdadeValida(Scanner scanner) {
        while (true) {
            try {
                System.out.print("Idade: ");
                int idade = scanner.nextInt();
                scanner.nextLine();
                return idade;
            } catch (InputMismatchException e) {
                System.out.println("Erro: Digite um número inteiro válido para a idade.");
                scanner.nextLine();
            }
        }
    }
    // Grava os objetos no arquivo pacientes.txt separados por ponto e vírgula
    private static void salvarDados(List<AnimalBase> pacientes) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO))) {
            for (AnimalBase animal : pacientes) {
                if (animal instanceof Cachorro) {
                    Cachorro c = (Cachorro) animal;
                    writer.write("CACHORRO;" + c.getNome() + ";" + c.getRaca() + ";" + 
c.getIdade() + ";" + c.getPorte());
                } else if (animal instanceof Gato) {
                    Gato g = (Gato) animal;
                    writer.write("GATO;" + g.getNome() + ";" + g.getRaca() + ";" + 
g.getIdade() + ";" + g.isGostaDeCaixa());
                }
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar os dados no arquivo: " + e.getMessage());
        }
    }
    // Lê o arquivo pacientes.txt ao iniciar e reconstrói os objetos na lista
    private static List<AnimalBase> carregarDados() {
        List<AnimalBase> lista = new ArrayList<>();

        File file = new File(ARQUIVO);
        if (!file.exists()) {
            return lista;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(";");
                if (partes.length == 5) {
                    String tipo = partes[0];
                    String nome = partes[1];
                    String raca = partes[2];
                    int  idade = Integer.parseInt(partes[3]);
                    //int idade= Integer.valueOf(String s);
                    if (tipo.equals("CACHORRO")) {
                        lista.add(new Cachorro(nome, raca,idade,partes[4]));//idade
                    } else if (tipo.equals("GATO")) {
                        boolean gostaDeCaixa = Boolean.parseBoolean(partes[5] );//partes
                        lista.add(new Gato(nome, raca,idade, gostaDeCaixa));//idade
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Erro ao carregar dados anteriores: " + e.getMessage());
        }
        return lista;
    }
}






