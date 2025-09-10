package apresentacao.comandos;

import apresentacao.command.Command;
import apresentacao.receptores.Portao;

public class PortaoAbertoFechado implements Command{

    private Portao portao;

    public PortaoAbertoFechado(Portao portao){
        this.portao = portao;
    }

    @Override
    public void execute() {
        this.portao.abrir();
    }

    @Override
    public void undo() {
        this.portao.fechar();
    }
    
}
