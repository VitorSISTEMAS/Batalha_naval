package classes;

import java.util.Scanner;

public class Batalha{
    private Mapa_jogador j1;
    private Mapa_jogador j2;
    private Scanner ler;
    private boolean contraPc;

    public Batalha(){
        j1 = new Mapa_jogador();
        j2 = new Mapa_jogador();
        ler = new Scanner(System.in);
    }

    public void iniciar_jogo(){
        IO.println("Bem-vindo ao jogo de Batalha Naval!");

        IO.print("Escolha o modo de jogo (1 - Jogador vs PC, 2 - Jogador vs Jogador): ");
        int modo = ler.nextInt();
        this.contraPc = (modo == 1);

        if (contraPc) {
            IO.println("Modo Jogador vs PC selecionado.\n");
            configurando_mapa(j1, "Jogador 1");
            j2.posicionar_navios_aleatoriamente();
        } else {
            IO.println("Modo Jogador vs Jogador selecionado.");
            configurando_mapa(j1, "Jogador 1");
            configurando_mapa(j2, "Jogador 2");
        }

        boolean jogoAtivo = true;
        while (jogoAtivo) {
            IO.println("\nTurno do Jogador 1:");
            j1.exibir_mapa(false);
            j2.exibir_mapa(true);
            j1.atacar(j2);

            if (j2.todos_navios_afundados()) {
                IO.println("Jogador 1 venceu!");
                jogoAtivo = false;
                continue;
            }

            if (contraPc) {
                IO.println("\nTurno do PC:");
                j2.atacar_aleatoriamente(j1);

                if (j1.todos_navios_afundados()) {
                    IO.println("PC venceu!");
                    jogoAtivo = false;
                }
            } else {
                IO.println("\nTurno do Jogador 2:");
                j2.exibir_mapa(false);
                j1.exibir_mapa(true);
                j2.atacar(j1);

                if (j1.todos_navios_afundados()) {
                    IO.println("Jogador 2 venceu!");
                    jogoAtivo = false;
                }
            }
        }
    }

    private void configurando_mapa(Mapa_jogador mapa, String nome){
        IO.println("Configurando mapa para " + nome);
        IO.println("Deseja alocação (1) automática ou (2) manual dos navios?");
        int opcao = ler.nextInt();

        if (opcao == 1){
            mapa.alocacao_automatica();
        }
        else {
            mapa.alocar_barco();
        }
    }

    private void realizar_ataque(Mapa_jogador atacante, Mapa_jogador defensor){
        atacante.atacar(defensor);
    }

    private void ataque_pc(Mapa_jogador atacante, Mapa_jogador defensor){
        atacante.atacar_aleatoriamente(defensor);
    }
}
