package apresentacao.comandos;

import apresentacao.command.Command;
import apresentacao.receptores.Televisao;

public class TelevisaoLigadaDesligada implements Command{

    private Televisao televisao;

    public TelevisaoLigadaDesligada(Televisao televisao){
        this.televisao = televisao;
    }

    @Override
    public void execute() {
        this.televisao.ligar();
    }

    @Override
    public void undo() {
        this.televisao.desligar();
    }
    
}
