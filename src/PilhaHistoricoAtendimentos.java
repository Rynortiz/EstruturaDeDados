import java.util.Stack;

public class PilhaHistoricoAtendimentos {
    Stack<Paciente> pilhaHistorico = new Stack();

    public void adicionarAoHistorico(Paciente p) {
        this.pilhaHistorico.add(p);
    }

    public void verUltimoAtendido() {
        Paciente p = (Paciente)this.pilhaHistorico.peek();
        System.out.println("Último paciente atendido: \n" + p.exibirInfo());
    }

    public void mostrarHistorico() {
        System.out.println("===================================================\n");

        for(int i = this.pilhaHistorico.size() - 1; i >= 0; --i) {
            Paciente p = (Paciente)this.pilhaHistorico.get(i);
            System.out.println(p.exibirInfo());
        }

        System.out.println("===================================================\n");
    }
}