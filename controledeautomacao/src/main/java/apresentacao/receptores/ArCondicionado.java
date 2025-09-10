package apresentacao.receptores;

public class ArCondicionado {
    private int temperatura = 18;

    public void ligar(){
        System.out.printf("Ar condicionado ligado\nTemperatura: %d graus", getTemperatura());
    }

    public void desligar(){
        System.out.printf("Ar condicionado desligado!");
    }

    public void aumentarTemperatura(){
        if(getTemperatura() == 36){
            setTemperatura(36);
            System.out.println("Temperatura já está no máximo: " + getTemperatura());
            return;
        }
        setTemperatura(temperatura + 1);
        System.out.println("Temperatura: "+ getTemperatura());
    }

    public void diminuirTemperatura(){
        if(getTemperatura() == 10){
            setTemperatura(10);
            throw new Error("Temperatura já está no mínimo: " + getTemperatura());
        }
        setTemperatura(temperatura - 1);
        System.out.println("Temperatura: "+ getTemperatura());
    }

    public int getTemperatura() {return temperatura;}
    public void setTemperatura(int temperatura) {this.temperatura = temperatura;}
}
