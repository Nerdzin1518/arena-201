package main;

public class Guerreira extends Personagem {
    private int escudo = 3;
    public Guerreira(String nome) {
        super(nome);
    }
    public void defender(){
        escudo -= 1;
        System.out.println(nome+" defende!");
    }
}
