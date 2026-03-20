public class Elevador {


    private int andarAtual;
    private int andarMaximo;
    private boolean portaAberta;

    public Elevador(int andarMaximo) {
        this.andarAtual = 0;
        this.andarMaximo = andarMaximo;
        this.portaAberta = false;
        System.out.println("Andares disponíveis: 0 a " + andarMaximo);
    }

    public void subir() {
        if (portaAberta) {
            System.out.println("Feche a porta antes de subir.");
            return;
        }
        if (andarAtual >= andarMaximo) {
            System.out.println("Já está no andar máximo (" + andarMaximo + "). Não é possível subir.");
            return;
        }
        andarAtual++;
        System.out.println("Andar atual: " + andarAtual);
    }

    public void descer() {
        if (portaAberta) {
            System.out.println(" A porta está aberta! Feche a porta antes de descer.");
            return;
        }
        if (andarAtual <= 0) {
            System.out.println("Já está no térreo (andar 0). Não é possível descer.");
            return;
        }
        andarAtual--;
        System.out.println("Andar atual: " + andarAtual);
    }

    public void abrirPorta() {
        if (portaAberta) {
            System.out.println("A porta já está aberta.");
            return;
        }
        portaAberta = true;
        System.out.println("Porta aberta.");
    }

    public void fecharPorta() {
        if (!portaAberta) {
            System.out.println("A porta já está fechada.");
            return;
        }
        portaAberta = false;
        System.out.println("Porta fechada.");
    }

    public void verificarPorta() {
        if (portaAberta) {
            System.out.println("Status da porta: ABERTA");
        } else {
            System.out.println("Status da porta: FECHADA");
        }
    }

    public void mostrarAndar() {
        System.out.println("Andar atual: " + andarAtual);
    }
}