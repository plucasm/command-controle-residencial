package apresentacao.command;

public class NoCommand implements Command{

    @Override
    public void execute() {
        System.out.println("Nenhum comando configurado neste slot");
    }

    @Override
    public void undo() {
        System.out.println("Nenhum comando configurado neste slot");
    }

}
