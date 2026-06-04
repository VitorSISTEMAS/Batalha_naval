package classes;

public class Batalha {
    private Mapa_jogador j1;
    private Mapa_jogador j2;
    private boolean vez_jogador;

    public Batalha(Mapa_jogador jogador1, Mapa_jogador jogador2) {
        this.j1 = jogador1;
        this.j2 = jogador2;
        this.vez_jogador = true;
    }

    public void inciar(){
        IO.println("A batalha começou");

    }
}

