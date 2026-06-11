package classes;

import java.util.Random;
import java.util.Scanner;

public class Mapa_jogador {
    private char[][] tabuleiro;
    private final int tam = 10;
    private final char agua = 'A';
    private final char barco = 'B';
    private final char acerto = 'X';
    private final char erro = 'O';
    private final String RESET = "\u001B[0m";
    private final String AZUL = "\u001B[34m";
    private final String VERMELHO = "\u001B[31m";
    private final String CINZA = "\u001B[90m";

    public Mapa_jogador() {
        tabuleiro = new char[tam][tam];

        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                tabuleiro[i][j] = agua;
            }
        }
    }

    public void exibir_mapa(boolean esconder_navios) {
        IO.println();
        IO.print("    ");

        for (int j = 0; j < tam; j++) {
            char letra = (char) ('A' + j);
            IO.print(" " + letra + "  ");
        }

        IO.println();
        imprimir_linha_divisoria();

        for (int i = 0; i < tam; i++) {
            IO.print(i + "  ");

            for (int j = 0; j < tam; j++) {
                IO.print("| " + formatar_celula(tabuleiro[i][j], esconder_navios) + " ");
            }

            IO.println("|");
            imprimir_linha_divisoria();
        }
    }

    private void imprimir_linha_divisoria() {
        IO.print("   ");

        for (int j = 0; j < tam; j++) {
            IO.print("+---");
        }

        IO.println("+");
    }

    private String formatar_celula(char valor, boolean esconder_navios) {
        if (valor == barco && esconder_navios) {
            return AZUL + "~" + RESET;
        }

        if (valor == agua) {
            return AZUL + "~" + RESET;
        }

        if (valor == barco) {
            return CINZA + barco + RESET;
        }

        if (valor == acerto) {
            return VERMELHO + acerto + RESET;
        }

        if (valor == erro) {
            return AZUL + "X" + RESET;
        }

        return String.valueOf(valor);
    }

    public boolean validar_posicao(int linha, int coluna, int tamanho, char orientacao) {
        orientacao = Character.toUpperCase(orientacao);

        if (linha < 0 || linha >= tam || coluna < 0 || coluna >= tam) {
            return false;
        }

        if (orientacao == 'H') {
            if (coluna + tamanho > tam) {
                return false;
            }

            for (int j = coluna; j < coluna + tamanho; j++) {
                if (tabuleiro[linha][j] != agua) {
                    return false;
                }
            }

        } else if (orientacao == 'V') {
            if (linha + tamanho > tam) {
                return false;
            }

            for (int i = linha; i < linha + tamanho; i++) {
                if (tabuleiro[i][coluna] != agua) {
                    return false;
                }
            }

        } else {
            return false;
        }

        return true;
    }

    public void alocar_barco(int linha, int coluna, int tamanho, char orientacao) {
        orientacao = Character.toUpperCase(orientacao);

        if (orientacao == 'H') {
            for (int j = coluna; j < coluna + tamanho; j++) {
                tabuleiro[linha][j] = barco;
            }
        } else if (orientacao == 'V') {
            for (int i = linha; i < linha + tamanho; i++) {
                tabuleiro[i][coluna] = barco;
            }
        }
    }

    public void alocacao_automatica() {
        Random aleatorio = new Random();
        int[] barcos = {4, 3, 3, 2, 2, 2, 1, 1, 1, 1};

        for (int tamanho : barcos) {
            boolean alocado = false;

            while (!alocado) {
                int linha = aleatorio.nextInt(tam);
                int coluna = aleatorio.nextInt(tam);
                char orientacao = aleatorio.nextBoolean() ? 'H' : 'V';

                if (validar_posicao(linha, coluna, tamanho, orientacao)) {
                    alocar_barco(linha, coluna, tamanho, orientacao);
                    alocado = true;
                }
            }
        }
    }

    public void alocacao_manual(Scanner ler, String nomeJogador) {
        int[] barcos = {4, 3, 3, 2, 2, 2, 1, 1, 1, 1};

        IO.println("\n" + nomeJogador + ", posicione seus navios.");

        for (int tamanho : barcos) {
            boolean posicionado = false;

            while (!posicionado) {
                IO.println("\nSeu mapa atual:");
                exibir_mapa(false);

                IO.println("\nPosicionando navio de tamanho " + tamanho);

                IO.print("Linha (0 a 9): ");
                String entradaLinha = ler.next();

                if (!entradaLinha.matches("[0-9]")) {
                    IO.println("Linha inválida. Digite apenas um número de 0 a 9.");
                    continue;
                }

                int linha = Integer.parseInt(entradaLinha);

                IO.print("Coluna (A a J): ");
                char colunaLetra = ler.next().charAt(0);
                int coluna = converter_coluna(colunaLetra);

                IO.print("Orientação H para horizontal ou V para vertical: ");
                char orientacao = ler.next().charAt(0);

                if (validar_posicao(linha, coluna, tamanho, orientacao)) {
                    alocar_barco(linha, coluna, tamanho, orientacao);
                    IO.println("Navio posicionado com sucesso!");
                    posicionado = true;
                } else {
                    IO.println("Posição inválida. O navio saiu do mapa ou bateu em outro navio.");
                }
            }
        }
    }

    public void alocar_barco() {
        Scanner ler = new Scanner(System.in);
        alocacao_manual(ler, "Jogador");
    }

    public int converter_coluna(char colunaLetra) {
        colunaLetra = Character.toUpperCase(colunaLetra);
        return colunaLetra - 'A';
    }

    public boolean validar_ataque(int linha, int coluna) {
        if (linha < 0 || linha >= tam || coluna < 0 || coluna >= tam) {
            return false;
        }

        if (tabuleiro[linha][coluna] == acerto || tabuleiro[linha][coluna] == erro) {
            return false;
        }

        return true;
    }

    public boolean receber_tiro(int linha, int coluna) {
        if (!validar_ataque(linha, coluna)) {
            return false;
        }

        if (tabuleiro[linha][coluna] == barco) {
            tabuleiro[linha][coluna] = acerto;
            return true;
        } else if (tabuleiro[linha][coluna] == agua) {
            tabuleiro[linha][coluna] = erro;
        }

        return false;
    }

    public void atacar(Mapa_jogador inimigo, Scanner ler) {
        boolean ataque_valido = false;

        while (!ataque_valido) {
            IO.println("Digite as coordenadas para atacar.");

            IO.print("Linha (0 a 9): ");
            String entradaLinha = ler.next();

            if (!entradaLinha.matches("[0-9]")) {
                IO.println("Linha inválida. Digite apenas um número de 0 a 9.");
                continue;
            }

            int linha = Integer.parseInt(entradaLinha);

            IO.print("Coluna (A a J): ");
            char colunaLetra = ler.next().charAt(0);
            int coluna = converter_coluna(colunaLetra);

            if (!inimigo.validar_ataque(linha, coluna)) {
                IO.println("Ataque inválido ou posição já atacada. Tente novamente.");
                continue;
            }

            boolean acertou = inimigo.receber_tiro(linha, coluna);

            if (acertou) {
                IO.println("Acertou um navio!");
            } else {
                IO.println("Errou. Água!");
            }

            ataque_valido = true;
        }
    }

    public void atacar(Mapa_jogador inimigo) {
        Scanner ler = new Scanner(System.in);
        atacar(inimigo, ler);
    }

    public void atacar_aleatoriamente(Mapa_jogador inimigo) {
        Random aleatorio = new Random();
        boolean ataque_valido = false;

        while (!ataque_valido) {
            int linha = aleatorio.nextInt(tam);
            int coluna = aleatorio.nextInt(tam);

            if (inimigo.validar_ataque(linha, coluna)) {
                boolean acertou = inimigo.receber_tiro(linha, coluna);
                char colunaLetra = (char) ('A' + coluna);

                IO.println("PC atacou linha " + linha + ", coluna " + colunaLetra);

                if (acertou) {
                    IO.println("PC acertou um navio!");
                } else {
                    IO.println("PC errou. Água!");
                }

                ataque_valido = true;
            }
        }
    }

    public void posicionar_navios() {
        alocacao_automatica();
    }

    public void posicionar_navios_aleatoriamente() {
        alocacao_automatica();
    }

    public boolean todos_navios_afundados() {
        return todos_barcos_destruidos();
    }

    public boolean todos_barcos_destruidos() {
        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                if (tabuleiro[i][j] == barco) {
                    return false;
                }
            }
        }

        return true;
    }
}
