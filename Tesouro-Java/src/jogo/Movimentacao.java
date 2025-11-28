package jogo;

public class Movimentacao {

    public static boolean mover(Jogador jogador, String comando, Tabuleiro tabuleiro) {
        int x = jogador.getX();
        int y = jogador.getY();
        int novoX = x;
        int novoY = y;
        boolean movimentoValido = false;

        switch (comando.toUpperCase()) {
            case "W": 
                if (x > 0) {
                    novoX = x - 1;
                    movimentoValido = true;
                }
                break;
            case "S": 
                if (x < tabuleiro.getTamanho() - 1) {
                    novoX = x + 1;
                    movimentoValido = true;
                }
                break;
            case "A": 
                if (y > 0) {
                    novoY = y - 1;
                    movimentoValido = true;
                }
                break;
            case "D": 
                if (y < tabuleiro.getTamanho() - 1) {
                    novoY = y + 1;
                    movimentoValido = true;
                }
                break;
            default:  
                System.out.println("❌ Comando inválido. Use W, A, S ou D.");
                return false;
        }
        
        if (!movimentoValido) {
            System.out.println("⚠️  Movimento impossível! Você está na borda do tabuleiro.");
            return false;
        }
        
        // VERIFICAÇÃO CRÍTICA: Não permitir movimento para posição já explorada
        if (tabuleiro.estaRevelado(novoX, novoY)) {
            System.out.println("🚫 Esta posição já foi explorada! Escolha outra direção.");
            return false;
        }
        
        // Se passou por todas as validações, executa o movimento
        jogador.mover(novoX, novoY);
        
        switch (comando.toUpperCase()) {
            case "W": System.out.println("⬆️  Movendo para cima..."); break;
            case "S": System.out.println("⬇️  Movendo para baixo..."); break;
            case "A": System.out.println("⬅️  Movendo para esquerda..."); break;
            case "D": System.out.println("➡️  Movendo para direita..."); break;
        }
        
        return true;
    }
}