public class Main {

    public static void main(String[] args) {
        System.out.println("===     Elevador ===\n");
        int andarMaximo = 5;
        System.out.println("Andar máximo configurado automaticamente: " + andarMaximo);
        Elevador elevador = new Elevador(andarMaximo);
        System.out.println("\nExecutando demonstração automática...");

        elevador.mostrarAndar();
        elevador.abrirPorta();
        elevador.fecharPorta();
        elevador.subir();
        elevador.subir();
        elevador.verificarPorta();
        elevador.abrirPorta();
        elevador.descer();
        elevador.fecharPorta();
        elevador.descer();
        elevador.mostrarAndar();

        System.out.println("\nDemonstração de funções.");
    }
}