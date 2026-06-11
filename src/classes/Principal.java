package classes;

public class Principal {
    public static void main(String[] args) {
        // Instancia o controlador principal do jogo
        Batalha jogo = new Batalha();

        jogo.iniciar_jogo();

        IO.println("\nObrigado por jogar Batalha Naval!");
    }
}
