package apresentacao.comandos;

import apresentacao.command.Command;
import apresentacao.receptores.Luz;

public class LuzLigadaDesligada implements Command{
    
    private Luz luz;

    public LuzLigadaDesligada(Luz luz){
        this.luz = luz;
    }

    @Override
    public void execute() {
        this.luz.ligar();
    }

    @Override
    public void undo() {
        this.luz.desligar();
    }

    
}
