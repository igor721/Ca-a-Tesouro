package jogo;

import elementos.*;
import java.util.Scanner;

public class JogoCompleto {
    private Tabuleiro tabuleiro;
    private Jogador jogador;
    private int pontos;
    private int movimentosRestantes;
    private final int MOVIMENTOS_TOTAIS = 10;

    public JogoCompleto(int tamanho) {
        this.tabuleiro = new Tabuleiro(tamanho);
        this.jogador = new Jogador(0, 0);
        this.pontos = 0;
        this.movimentosRestantes = MOVIMENTOS_TOTAIS;
        
        // Configurar posição inicial no tabuleiro
        tabuleiro.setPosicaoJogador(jogador.getX(), jogador.getY());
        
        // Posicionar elementos no tabuleiro
        inicializarElementos();
    }

    private void inicializarElementos() {
        tabuleiro.posicionar(new Tesouro(), 3);
        tabuleiro.posicionar(new Armadilha(), 2);
        // Adicione outros elementos conforme necessário
    }

    public void jogar() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("🎮 JOGO INICIADO! 🎮");
        System.out.println("Controles: W (Cima), S (Baixo), A (Esquerda), D (Direita), Q (Sair)");
        System.out.println("Legenda: 👤 Você | 🟦 Área não explorada | 💰 Tesouro (+3) | 💣 Armadilha (-2) | ⬜ Vazio");
        System.out.println("Movimentos restantes: " + movimentosRestantes + "/" + MOVIMENTOS_TOTAIS);
        
        boolean jogando = true;
        
        while (jogando && movimentosRestantes > 0) {
            // Exibir tabuleiro atual (com elementos ocultos)
            tabuleiro.exibirTabuleiro();
            
            System.out.println("🏆 Pontos: " + pontos);
            System.out.println("📍 Posição atual: (" + jogador.getX() + ", " + jogador.getY() + ")");
            System.out.println("🚶 Movimentos restantes: " + movimentosRestantes + "/" + MOVIMENTOS_TOTAIS);
            System.out.print("➡️  Digite seu movimento (W/A/S/D/Q): ");
            
            String comando = scanner.nextLine().toUpperCase();
            
            if (comando.equals("Q")) {
                jogando = false;
                System.out.println("👋 Obrigado por jogar!");
                continue;
            }
            
            // Salvar posição anterior para comparação
            int xAnterior = jogador.getX();
            int yAnterior = jogador.getY();
            
            // Executar movimento
            boolean movimentoValido = Movimentacao.mover(jogador, comando, tabuleiro);
            
            // Verificar se o jogador realmente se moveu
            if (movimentoValido && (jogador.getX() != xAnterior || jogador.getY() != yAnterior)) {
                // Atualizar posição no tabuleiro
                tabuleiro.setPosicaoJogador(jogador.getX(), jogador.getY());
                
                // Decrementar movimentos
                movimentosRestantes--;
                
                // Processar interação com elemento na nova posição
                processarInteracao();
                
                // Verificar se acabaram os movimentos
                if (movimentosRestantes == 0) {
                    System.out.println("\n⏰ FIM DE JOGO! Você usou todos os " + MOVIMENTOS_TOTAIS + " movimentos!");
                    tabuleiro.exibirTabuleiroCompleto(); // Mostra o tabuleiro completo no final
                    System.out.println("🎊 PONTUAÇÃO FINAL: " + pontos + " pontos!");
                }
            } else if (movimentoValido) {
                System.out.println("❌ Movimento inválido! Você não saiu do lugar.");
            }
            
            System.out.println("\n" + "=".repeat(50) + "\n");
        }
        
        if (movimentosRestantes > 0) {
            System.out.println("👋 Jogo encerrado pelo jogador.");
            tabuleiro.exibirTabuleiroCompleto(); // Mostra o tabuleiro completo
            System.out.println("🎊 PONTUAÇÃO FINAL: " + pontos + " pontos!");
        }
        
        scanner.close();
    }

    private void processarInteracao() {
        if (tabuleiro.posicaoAtualTemElemento()) {
            String elemento = tabuleiro.verificarPosicaoAtual();
            int resultado = tabuleiro.interagirNaPosicaoAtual();
            pontos += resultado;
            
            System.out.println("\n🎯 " + getMensagemInteracao(elemento, resultado));
            System.out.println("📊 Pontos: " + (resultado >= 0 ? "+" + resultado : resultado));
            System.out.println("🏆 Total: " + pontos);
        } else {
            System.out.println("\n⬜ Espaço vazio. Nada aconteceu.");
        }
    }

    private String getMensagemInteracao(String elemento, int resultado) {
        switch (elemento) {
            case "Tesouro":
                return "✨ Você encontrou um tesouro! Brilho e riquezas!";
            case "Armadilha":
                return "💥 Ops! Você caiu em uma armadilha!";
            default:
                return "Você interagiu com: " + elemento;
        }
    }

    public int getPontos() {
        return pontos;
    }

    public int getMovimentosRestantes() {
        return movimentosRestantes;
    }

    public static void main(String[] args) {
        JogoCompleto jogo = new JogoCompleto(6);
        jogo.jogar();
    }
}