package apresentacao;

import apresentacao.command.Command;
import apresentacao.command.NoCommand;

public class ControleRemoto {
    
    private Command[] slots;

    public ControleRemoto(){
        this.slots = new Command[7];
        for(int i = 0; i < this.slots.length; i++){
            this.slots[i] = new NoCommand();
        }
    }

    public Command[] getSlot() {
        return slots;
    }

    public void setSlot(Command command, int slotNumber) {
        this.slots[slotNumber] = command;
    }

    public void configurarSlot(int slotNumber, Command comando) {
        if(slotNumber < 0 || slotNumber >= slots.length){
            throw new IllegalArgumentException("Slot inválido: " + slotNumber);
        }

        slots[slotNumber] = comando;
       
    }

    public void botaoOn(int slotNumber) {
        if (slotNumber < slots.length) {
            slots[slotNumber].execute(); 
        }
    }

    public void botaoOff(int slotNumber) {
        if (slotNumber < slots.length) {
            slots[slotNumber].undo(); 
        }
    }

    
}
