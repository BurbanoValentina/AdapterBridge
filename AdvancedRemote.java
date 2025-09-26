public class AdvancedRemote extends RemoteControl {
    public AdvancedRemote(Television t) { super(t); }
    @Override
    public void turnOn() { 
        television.turnOn(); 
        System.out.println("Encendido con funciones inteligentes"); 
    }
    @Override
    public void turnOff() { 
        television.turnOff(); 
        System.out.println("Apagado con temporizador"); 
    }
    @Override
    public void changeChannel(int channel) { 
        television.changeChannel(channel); 
        System.out.println("Mostrando guía del canal " + channel); 
    }
}
