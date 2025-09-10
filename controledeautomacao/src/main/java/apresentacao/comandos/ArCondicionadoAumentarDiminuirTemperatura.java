package apresentacao.comandos;

import apresentacao.command.Command;
import apresentacao.receptores.ArCondicionado;

public class ArCondicionadoAumentarDiminuirTemperatura implements Command {
    private ArCondicionado ar;

    public ArCondicionadoAumentarDiminuirTemperatura(ArCondicionado ar) {
        this.ar = ar;
    }

    @Override
    public void execute() {
        this.ar.aumentarTemperatura();
    }

    @Override
    public void undo() {
        this.ar.diminuirTemperatura();
    }
}
