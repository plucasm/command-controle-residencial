package apresentacao;

import java.util.Arrays;

import apresentacao.comandos.ArCondicionadoAumentarDiminuirTemperatura;
import apresentacao.comandos.ArCondicionadoLigadoDesligado;
import apresentacao.comandos.LuzLigadaDesligada;
import apresentacao.comandos.PortaoAbertoFechado;
import apresentacao.comandos.TelevisaoAumentarDiminuirVolume;
import apresentacao.comandos.TelevisaoLigadaDesligada;
import apresentacao.command.MacroCommand;
import apresentacao.receptores.ArCondicionado;
import apresentacao.receptores.Luz;
import apresentacao.receptores.Portao;
import apresentacao.receptores.Televisao;

public class Main {
    public static void main(String[] args) {
        ControleRemoto controle = new ControleRemoto();
        Luz luzes = new Luz();
        Televisao tv = new Televisao();
        Portao portao = new Portao();
        ArCondicionado ar = new ArCondicionado();
        MacroCommand macroCommand = new MacroCommand(portao, luzes);

        controle.configurarSlot(0, macroCommand);
        controle.configurarSlot(1, new LuzLigadaDesligada(luzes));
        controle.configurarSlot(2, new TelevisaoLigadaDesligada(tv));
        controle.configurarSlot(3, new TelevisaoAumentarDiminuirVolume(tv));
        controle.configurarSlot(4, new PortaoAbertoFechado(portao));
        controle.configurarSlot(5, new ArCondicionadoLigadoDesligado(ar));
        controle.configurarSlot(6, new ArCondicionadoAumentarDiminuirTemperatura(ar));

        controle.botaoOn(0);
        controle.botaoOff(4);
        controle.botaoOff(3);
        controle.botaoOn(6);
        controle.botaoOn(6);
    }
}
