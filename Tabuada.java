import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("===== MENU TABUADA =====");
            System.out.println("1 - Gerar tabuada e salvar em arquivo");
            System.out.println("2 - Ler tabuada de um arquivo");
            System.out.println("3 - Excluir uma tabuada existente");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    gerarTabuada(sc);
                    break;
                case 2:
                    lerTabuada(sc);
                    break;
                case 3:
                    excluirTabuada(sc);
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

    private static void gerarTabuada(Scanner sc) {
        System.out.print("Digite um número para gerar a tabuada: ");
        int num = sc.nextInt();
        String nomeArquivo = "tabuada_" + num + ".txt";
        File arquivo = new File(nomeArquivo);

        if (arquivo.exists()) {
            System.out.println("O arquivo '" + nomeArquivo + "' já existe! Não será criado novamente.");
            return;
        }

        try (FileWriter fw = new FileWriter(arquivo)) {
            for (int i = 1; i <= 10; i++) {
                fw.write(num + " x " + i + " = " + (num * i) + "\n");
            }
            System.out.println("Arquivo '" + nomeArquivo + "' criado com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao criar o arquivo: " + e.getMessage());
        }
    }

    private static void lerTabuada(Scanner sc) {
        System.out.print("Digite o número da tabuada que deseja ler: ");
        int num = sc.nextInt();
        String nomeArquivo = "tabuada_" + num + ".txt";
        File arquivo = new File(nomeArquivo);

        if (!arquivo.exists()) {
            System.out.println("O arquivo '" + nomeArquivo + "' não existe!");
            return;
        }

        try (Scanner leitor = new Scanner(arquivo)) {
            System.out.println("Conteúdo da tabuada:");
            while (leitor.hasNextLine()) {
                System.out.println(leitor.nextLine());
            }
        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo: " + e.getMessage());
        }
    }

    private static void excluirTabuada(Scanner sc) {
        System.out.print("Digite o número da tabuada que deseja excluir: ");
        int num = sc.nextInt();
        String nomeArquivo = "tabuada_" + num + ".txt";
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
