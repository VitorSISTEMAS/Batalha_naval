packpage classes;

import.java.util.scanner;
import.java.util.Random;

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
            IO.println("Jogador 1, posicione seus navios:");
            j1.posicionar_navios();
            j2.posicionar_navios_aleatoriamente();
        } else {
            IO.println("Modo Jogador vs Jogador selecionado.");
            IO.println("Jogador 1, posicione seus navios:");
            j1.posicionar_navios();
            IO.println("Jogador 2, posicione seus navios:");
            j2.posicionar_navios();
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

        if (mapa.validar_posicao(l, c, tamanho, o)){
            mapa.alocar_barco(l, c, tamanho, o);
            posicionado = true;
        }
        else {
            IO.println("Posição inválida. Tente novamente.");
        }

        private void realizar_ataque(Mapa_jogador atacante, Mapa_jogador defensor){
            IO.println("Digite as coordenadas para atacar (linha e coluna), lembrando que as colunas são letras de A a J: ");
            int linha = ler.nextInt();
            char coluna = ler.next().charAt(0);

            if (defensor.validar_ataque(linha, coluna)){
                boolean acerto = defensor.registrar_ataque(linha, coluna);
                if (acerto){
                    IO.println("Acertou um navio!");
                }
                else {
                    IO.println("Errou. Água!");
                }
            }
            else {
                IO.println("Coordenadas inválidas. Tente novamente.");
            }
            private void ataque_pc(Mapa_jogador atacante, Mapa_jogador defendor){
                Random aleatoriio = new Random();
                int linha;
                char coluna;
                boolean ataqueValido = false;
                while (!ataqueValido){
                    linha = aleatoriio.nextInt(10);
                    coluna = (char) ('A' + aleatoriio.nextInt(10));

                    if (defendor.validar_ataque(linha, coluna)){
                        boolean acerto = defendor.registrar_ataque(linha, coluna);
                        if (acerto){
                            IO.println("PC acertou um navio!");
                        }
                        else {
                            IO.println("PC errou. Água!");
                        }
                        ataqueValido = true;
                    }
                }
            }

        }
    }

