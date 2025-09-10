package apresentacao.comandos;

import apresentacao.command.Command;
import apresentacao.receptores.ArCondicionado;

public class ArCondicionadoLigadoDesligado implements Command{

    private ArCondicionado ar;

    public ArCondicionadoLigadoDesligado(ArCondicionado ar){
        this.ar = ar;
    }

    @Override
    public void execute() {
        this.ar.ligar();
    }

    @Override
    public void undo() {
        this.ar.desligar();
    }
    
}
