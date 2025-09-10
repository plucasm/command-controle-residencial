package apresentacao.receptores;

public class Televisao {
    private int volume = 5;

    public void ligar(){
        System.out.println("TV ligada!\nVolume: " + getVolume());
    }
    
    public void desligar(){
        System.out.println("TV desligada!");
    }

    public void aumentarVolume(){
        volume += 1;

        if(getVolume() >= 100){
            volume = 100;
        }

        System.out.println("Volume: " + getVolume());
    }

    public void diminuirVolume(){
        volume -= 1;

        if(getVolume() <= 0){
            volume = 0;
        }

        System.out.println("Volume: " + getVolume());
    }
    public int getVolume() {return volume;}
    public void setVolume(int volume) {this.volume = volume;}
}
