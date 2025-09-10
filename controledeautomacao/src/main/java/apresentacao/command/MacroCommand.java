package apresentacao.command;

import apresentacao.receptores.Luz;
import apresentacao.receptores.Portao;

public class MacroCommand implements Command{
    private Portao portao;
    private Luz luz;

    public MacroCommand(Portao portao, Luz luz){
        this.portao = portao;
        this.luz = luz;
    }

    @Override
    public void execute() {
        this.portao.abrir();
        this.luz.ligar();
    }
    @Override
    public void undo() {
        this.portao.fechar();
        this.luz.desligar();
    }
}
