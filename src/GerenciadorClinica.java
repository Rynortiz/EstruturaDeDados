import java.util.Scanner;

public class GerenciadorClinica {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FilaDeAtendimento fila = new FilaDeAtendimento();
        PilhaHistoricoAtendimentos pilhaHistorico = new PilhaHistoricoAtendimentos();
        int menu = 0;

        do {
            System.out.println("===================================================\n\n1. Adicionar novo paciente à fila\n\n2. Atender próximo paciente\n\n3. Exibir fila de atendimento\n\n4. Exibir histórico de atendimentos\n\n5. Sair\n\n===================================================");
            System.out.println("Digite o número referente ao que deseja fazer:");

            while(!scanner.hasNextInt()) {
                System.out.println("Entrada inválida! Digite um número.");
                scanner.nextLine();
            }

            menu = scanner.nextInt();
            scanner.nextLine();
            if (menu != 1) {
                if (menu == 2) {
                    System.out.println("===================================================\nAtender próximo paciente\n===================================================");
                    pilhaHistorico.adicionarAoHistorico(fila.atenderPaciente());
                } else if (menu == 3) {
                    fila.mostrarFila();
                } else if (menu == 4) {
                    pilhaHistorico.mostrarHistorico();
                }
            } else {
                System.out.println("===================================================\nAdicionar novo paciente à fila\n===================================================");
                System.out.println("\nInforme a idade do paciente: ");

                while(!scanner.hasNextInt()) {
                    System.out.println("Entrada inválida! Digite um número.");
                    scanner.nextLine();
                }

                int idade = scanner.nextInt();
                scanner.nextLine();
                System.out.println("Informe o nome do paciente");
                String nome = scanner.nextLine();
                System.out.println("Informe os sintomas do paciente");
                String sintoma = scanner.nextLine();
                Paciente paciente = new Paciente(idade, nome, sintoma);
                fila.adicionarPaciente(paciente);
            }
        } while(menu != 5);

    }
}