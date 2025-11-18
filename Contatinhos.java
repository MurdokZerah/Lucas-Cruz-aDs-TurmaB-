import java.io.*;
import java.util.*;

class Contatinho {
    String nome;
    String email;
    String telefone;
    String categoria;

    public Contatinho(String nome, String email, String telefone, String categoria) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return nome + "#" + email + "#" + telefone + "#" + categoria;
    }
}

class Agenda {
    private List<Contatinho> lista = new ArrayList<>();
    private final int LIMITE = 10;

    public void addContatinho(Contatinho c) {
        for (Contatinho existente : lista) {
            if (existente.nome.equalsIgnoreCase(c.nome)) {
                System.out.println("Já existe um contatinho com esse nome! Operação cancelada.");
                return;
            }
        }

        if (lista.size() < LIMITE) {
            lista.add(c);
            System.out.println("Contatinho adicionado!");
        } else {
            System.out.println("Limite máximo de " + LIMITE + " contatinhos atingido!");
        }
    }

    public void ordenarLista() {
        Collections.sort(lista, Comparator.comparing(c -> c.nome.toLowerCase()));
    }

    public void salvarLista(String nomeArquivo) {
        File arquivo = new File(nomeArquivo);
        if (arquivo.exists()) {
            System.out.println("O arquivo '" + nomeArquivo + "' já existe! Não será sobrescrito.");
            return;
        }

        ordenarLista();
        try (FileWriter fw = new FileWriter(nomeArquivo)) {
            for (Contatinho c : lista) {
                fw.write(c.toString() + "\n");
            }
            System.out.println("Lista salva com sucesso em '" + nomeArquivo + "'");
        } catch (IOException e) {
            System.out.println("Erro ao salvar lista: " + e.getMessage());
        }
    }

    public Contatinho lerContatinho(String nomeBuscado, String nomeArquivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split("#");
                if (partes[0].equalsIgnoreCase(nomeBuscado)) {
                    return new Contatinho(partes[0], partes[1], partes[2], partes[3]);
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo: " + e.getMessage());
        }
        return null;
    }

    public void excluirArquivo(String nomeArquivo, Scanner sc) {
        File arquivo = new File(nomeArquivo);

        if (!arquivo.exists()) {
            System.out.println("O arquivo '" + nomeArquivo + "' não existe!");
            return;
        }

        System.out.print("Tem certeza que deseja excluir '" + nomeArquivo + "'? (s/n): ");
        char confirmar = sc.next().toLowerCase().charAt(0);

        if (confirmar == 's') {
            if (arquivo.delete()) {
                System.out.println("Arquivo excluído com sucesso!");
            } else {
                System.out.println("Não foi possível excluir o arquivo.");
            }
        } else {
            System.out.println("Exclusão cancelada.");
        }
    }
}

public class Contatinhos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Agenda agenda = new Agenda();
        String nomeArquivo = "contatinhos.txt";
        int opcao;

        do {
            System.out.println("===== MENU AGENDA =====");
            System.out.println("1 - Adicionar contatinho");
            System.out.println("2 - Salvar lista em arquivo");
            System.out.println("3 - Buscar contatinho pelo nome");
            System.out.println("4 - Excluir arquivo de contatinhos");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = sc.nextLine();
                    System.out.print("Categoria: ");
                    String categoria = sc.nextLine();
                    agenda.addContatinho(new Contatinho(nome, email, telefone, categoria));
                    break;

                case 2:
                    agenda.salvarLista(nomeArquivo);
                    break;

                case 3:
                    System.out.print("Digite o nome do contatinho que deseja buscar: ");
                    String nomeBusca = sc.nextLine();
                    Contatinho c = agenda.lerContatinho(nomeBusca, nomeArquivo);
                    if (c != null) {
                        System.out.println("\nContatinho encontrado:");
                        System.out.println("Nome: " + c.nome);
                        System.out.println("Email: " + c.email);
                        System.out.println("Telefone: " + c.telefone);
                        System.out.println("Categoria: " + c.categoria);
                    } else {
                        System.out.println("Contatinho não encontrado.");
                    }
                    break;

                case 4:
                    agenda.excluirArquivo(nomeArquivo, sc);
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
            System.out.println();
        } while (opcao != 0);

        sc.close();
    }
}
