package jogo;

import elementos.*;
import java.util.Random;

public class Tabuleiro {
    private final int tamanho;
    private final ElementoTabuleiro[][] matriz;
    private final boolean[][] revelado; // Controla quais células foram reveladas
    private int jogadorX;
    private int jogadorY;

    public Tabuleiro(int tamanho) {
        this.tamanho = tamanho;
        this.matriz = new ElementoTabuleiro[tamanho][tamanho];
        this.revelado = new boolean[tamanho][tamanho];
        this.jogadorX = 0;
        this.jogadorY = 0;
        preencherVazio();
    }

    private void preencherVazio() {
        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                matriz[i][j] = new Vazio();
                revelado[i][j] = false; // Inicialmente tudo oculto
            }
        }
        // A posição inicial do jogador começa revelada
        revelado[jogadorX][jogadorY] = true;
    }

    public void posicionar(ElementoTabuleiro elemento, int quantidade) {
        Random rand = new Random();
        int colocados = 0;

        while (colocados < quantidade) {
            int i = rand.nextInt(tamanho);
            int j = rand.nextInt(tamanho);

            if (matriz[i][j] instanceof Vazio) {
                matriz[i][j] = elemento;
                colocados++;
            }
        }
    }

    public ElementoTabuleiro getElemento(int x, int y) {
        if (x >= 0 && x < tamanho && y >= 0 && y < tamanho) {
            return matriz[x][y];
        }
        return null;
    }

    public int getTamanho() {
        return tamanho;
    }

    // Métodos para controle do jogador
    public void setPosicaoJogador(int x, int y) {
        if (x >= 0 && x < tamanho && y >= 0 && y < tamanho) {
            this.jogadorX = x;
            this.jogadorY = y;
            // Revela a nova posição do jogador
            revelado[x][y] = true;
        }
    }

    public int getJogadorX() {
        return jogadorX;
    }

    public int getJogadorY() {
        return jogadorY;
    }

    // Método principal para exibir o tabuleiro com elementos ocultos
    public void exibirTabuleiro() {
        System.out.println("\n" + "=".repeat(tamanho * 3) + " TABULEIRO " + "=".repeat(tamanho * 3));
        
        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                // Verifica se esta é a posição do jogador
                if (i == jogadorX && j == jogadorY) {
                    System.out.print("👤 ");
                } else if (revelado[i][j]) {
                    // Mostra o elemento apenas se a célula foi revelada
                    System.out.print(matriz[i][j].simbolo() + " ");
                } else {
                    // Célula não revelada - mostra como "oculta"
                    System.out.print("🟦 ");
                }
            }
            System.out.println();
        }
        System.out.println("=".repeat(tamanho * 6 + 11) + "\n");
    }

    // Método para revelar uma célula específica
    public void revelarCelula(int x, int y) {
        if (x >= 0 && x < tamanho && y >= 0 && y < tamanho) {
            revelado[x][y] = true;
        }
    }

    // Método para verificar se uma célula está revelada
    public boolean estaRevelado(int x, int y) {
        return revelado[x][y];
    }

    // Método para mover o jogador com validação
    public boolean moverJogador(int novoX, int novoY) {
        if (novoX >= 0 && novoX < tamanho && novoY >= 0 && novoY < tamanho) {
            jogadorX = novoX;
            jogadorY = novoY;
            revelado[novoX][novoY] = true; // Revela a nova posição
            return true;
        }
        return false;
    }

    // Método para interagir com a célula atual do jogador
    public int interagirNaPosicaoAtual() {
        ElementoTabuleiro elemento = matriz[jogadorX][jogadorY];
        int resultado = elemento.interagir();
        
        // Se não for vazio, substituir por vazio após interação
        if (!(elemento instanceof Vazio)) {
            matriz[jogadorX][jogadorY] = new Vazio();
        }
        
        return resultado;
    }

    // Método para verificar o que há na posição atual sem interagir
    public String verificarPosicaoAtual() {
        return matriz[jogadorX][jogadorY].getClass().getSimpleName();
    }

    // Método para verificar se a posição contém elemento interativo
    public boolean posicaoAtualTemElemento() {
        return !(matriz[jogadorX][jogadorY] instanceof Vazio);
    }

    // Método para exibir tabuleiro completo (apenas para debug)
    public void exibirTabuleiroCompleto() {
        System.out.println("\n" + "═".repeat(tamanho * 3) + " TABULEIRO COMPLETO " + "═".repeat(tamanho * 3));
        
        for (int i = 0; i < tamanho; i++) {
            for (int j = 0; j < tamanho; j++) {
                if (i == jogadorX && j == jogadorY) {
                    System.out.print("👤 ");
                } else {
                    System.out.print(matriz[i][j].simbolo() + " ");
                }
            }
            System.out.println();
        }
        System.out.println("═".repeat(tamanho * 6 + 20) + "\n");
    }
}