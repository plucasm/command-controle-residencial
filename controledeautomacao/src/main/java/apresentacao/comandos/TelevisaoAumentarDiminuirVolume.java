package apresentacao.comandos;

import apresentacao.command.Command;
import apresentacao.receptores.Televisao;

public class TelevisaoAumentarDiminuirVolume implements Command {

    private Televisao tv;

    public TelevisaoAumentarDiminuirVolume(Televisao tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        this.tv.aumentarVolume();
    }

    @Override
    public void undo() {
        this.tv.diminuirVolume();
    }
}