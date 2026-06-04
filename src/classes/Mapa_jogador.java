package classes;

import java.util.Random;

public class Mapa_jogador {
    private char[][] tabuleiro;
    private final int tam = 10;
    private final char agua = 'A';
    private final char barco = 'B';
    private final char acerto = 'X';
    private final char erro = 'O';

    public Mapa_jogador() {
        tabuleiro = new char[tam][tam];
        for (int i = 0; i < tam; i++) {
            for (int j = 0; j < tam; j++) {
                tabuleiro[i][j] = agua;
            }
        }
    }

    public void exibir_mapa(boolean esconder_navios) {
        IO.println("  ");
        for (int j = 0; j < tam; j++) {
            char letra = (char) ('A' + j);
            IO.print(letra + " ");
        }
        IO.println();
        for (int i = 0; i < tam; i++) {
            IO.print(i + " ");
            for (int j = 0; j < tam; j++) {
                if (esconder_navios && tabuleiro[i][j] == barco) {
                    IO.print(agua + " ");
                } else {
                    IO.print(tabuleiro[i][j] + " ");
                }
            }
            IO.println();
        }
    }

    public boolean validar_posicao(int linha, int coluna, int tamanho, char orientacao){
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

    public void alocacao_automatica(){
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

    public boolean receber_tiro(int linha, int coluna) {
        if (tabuleiro[linha][coluna] == barco) {
            tabuleiro[linha][coluna] = acerto;
            return true;
        } else if (tabuleiro[linha][coluna] == agua) {
            tabuleiro[linha][coluna] = erro;
        }
        return false;
    }

    public boolean todos_barcos_destruidos(){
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