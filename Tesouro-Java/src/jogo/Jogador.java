package jogo;

public class Jogador {
    private int x;
    private int y;
    
    public Jogador(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public void mover(int novoX, int novoY) {
        this.x = novoX;
        this.y = novoY;
    }
    
    public int getX() { return x; }
    public int getY() { return y; }
    
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
}