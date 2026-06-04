package classes;

public class Principal {
    static void main() {
        Mapa_jogador mapa = new Mapa_jogador();
        boolean esconder_barcos;
        mapa.exibir_mapa(esconder_barcos = false);
    }
}
