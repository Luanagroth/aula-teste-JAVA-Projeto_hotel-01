import java.util.Scanner;

public class Main {
    private static final int CAPACIDADE_MAXIMA = 10;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Vetor fixo solicitado no enunciado do projeto.
        Reserva[] reservas = new Reserva[CAPACIDADE_MAXIMA];
        int quantidadeReservas = 0;
        int opcao;

        do {
            exibirMenu();
            opcao = lerInteiro(scanner, "Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    quantidadeReservas = cadastrarReserva(scanner, reservas, quantidadeReservas);
                    break;
                case 2:
                    listarReservas(reservas, quantidadeReservas);
                    break;
                case 3:
                    buscarReservaPorNome(scanner, reservas, quantidadeReservas);
                    break;
                case 4:
                    ordenarReservasPorDiasDecrescente(reservas, quantidadeReservas);
                    System.out.println("Reservas ordenadas por numero de dias em ordem decrescente.");
                    listarReservas(reservas, quantidadeReservas);
                    break;
                case 5:
                    System.out.println("Encerrando o sistema.");
                    break;
                default:
                    System.out.println("Opcao invalida. Tente novamente.");
                    break;
            }
        } while (opcao != 5);

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println();
        System.out.println("=== Sistema de Controle de Reservas de Hotel ===");
        System.out.println("1 - Nova reserva");
        System.out.println("2 - Listar reservas");
        System.out.println("3 - Buscar reserva por nome do hospede");
        System.out.println("4 - Ordenar reservas por numero de dias (decrescente)");
        System.out.println("5 - Sair");
    }

    private static int cadastrarReserva(Scanner scanner, Reserva[] reservas, int quantidadeReservas) {
        if (quantidadeReservas >= reservas.length) {
            System.out.println("Capacidade maxima de reservas atingida.");
            return quantidadeReservas;
        }

        System.out.println();
        System.out.println("--- Nova reserva ---");

        String nomeHospede = lerTextoObrigatorio(scanner, "Nome do hospede: ");
        String tipoQuarto = lerTextoObrigatorio(scanner, "Tipo do quarto: ");
        int numeroDias = lerInteiroMinimo(scanner, "Numero de dias de estadia: ", 1);
        double valorDiaria = lerDoubleMinimo(scanner, "Valor da diaria: ", 0.01);

        reservas[quantidadeReservas] = new Reserva(nomeHospede, tipoQuarto, numeroDias, valorDiaria);
        System.out.println("Reserva cadastrada com sucesso.");

        return quantidadeReservas + 1;
    }

    private static void listarReservas(Reserva[] reservas, int quantidadeReservas) {
        System.out.println();
        System.out.println("--- Reservas cadastradas ---");

        if (quantidadeReservas == 0) {
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }

        for (int i = 0; i < quantidadeReservas; i++) {
            System.out.println((i + 1) + ". " + reservas[i]);
        }
    }

    private static void buscarReservaPorNome(Scanner scanner, Reserva[] reservas, int quantidadeReservas) {
        System.out.println();
        System.out.println("--- Busca por nome ---");

        if (quantidadeReservas == 0) {
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }

        String termoBusca = lerTextoObrigatorio(scanner, "Digite parte do nome do hospede: ").toLowerCase();
        boolean encontrou = false;

        for (int i = 0; i < quantidadeReservas; i++) {
            String nomeHospede = reservas[i].getNomeHospede().toLowerCase();

            if (nomeHospede.contains(termoBusca)) {
                System.out.println(reservas[i]);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhuma reserva encontrada para o termo informado.");
        }
    }

    private static void ordenarReservasPorDiasDecrescente(Reserva[] reservas, int quantidadeReservas) {
        // Bubble sort simples para manter o uso de vetores e lacos bem explicito.
        for (int i = 0; i < quantidadeReservas - 1; i++) {
            for (int j = 0; j < quantidadeReservas - 1 - i; j++) {
                if (reservas[j].getNumeroDias() < reservas[j + 1].getNumeroDias()) {
                    Reserva reservaTemporaria = reservas[j];
                    reservas[j] = reservas[j + 1];
                    reservas[j + 1] = reservaTemporaria;
                }
            }
        }
    }

    private static String lerTextoObrigatorio(Scanner scanner, String mensagem) {
        String texto;

        do {
            System.out.print(mensagem);
            texto = scanner.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("Campo obrigatorio. Informe um valor valido.");
            }
        } while (texto.isEmpty());

        return texto;
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException erro) {
                System.out.println("Entrada invalida. Digite um numero inteiro.");
            }
        }
    }

    private static int lerInteiroMinimo(Scanner scanner, String mensagem, int minimo) {
        int valor;

        do {
            valor = lerInteiro(scanner, mensagem);

            if (valor < minimo) {
                System.out.println("Valor invalido. Digite um numero maior ou igual a " + minimo + ".");
            }
        } while (valor < minimo);

        return valor;
    }

    private static double lerDoubleMinimo(Scanner scanner, String mensagem, double minimo) {
        double valor;

        do {
            valor = lerDouble(scanner, mensagem);

            if (valor < minimo) {
                System.out.println("Valor invalido. Digite um numero maior que zero.");
            }
        } while (valor < minimo);

        return valor;
    }

    private static double lerDouble(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().replace(",", ".");

            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException erro) {
                System.out.println("Entrada invalida. Digite um numero decimal.");
            }
        }
    }
}
