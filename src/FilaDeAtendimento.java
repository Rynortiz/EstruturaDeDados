import java.util.LinkedList;
import java.util.Queue;

public class FilaDeAtendimento {
    private Queue<Paciente> fila = new LinkedList();

    public void adicionarPaciente(Paciente p) {
        this.fila.add(p);
        System.out.println("===================================================\nPaciente adicionado com sucesso\n===================================================");
    }

    public Paciente atenderPaciente() {
        if (this.estaVazia()) {
            System.out.println("Não é possível atender pois a fila está vazia");
            return null;
        } else {
            Paciente p = (Paciente)this.fila.poll();
            System.out.println("Informações do paciente atendido: " + p.exibirInfo());
            return p;
        }
    }

    public boolean estaVazia() {
        return this.fila.isEmpty();
    }

    public void mostrarFila() {
        if (this.estaVazia()) {
            System.out.println("===================================================\n");
            System.out.println("Não é possível pois a fila está vazia");
        } else {
            System.out.println("===================================================\n");
            System.out.println("Fila de atendimento:\n");

            for(Paciente p : this.fila) {
                System.out.println(p.exibirInfo());
            }

            System.out.println("===================================================\n");
        }

    }
}
