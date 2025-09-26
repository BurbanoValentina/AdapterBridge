public class SonyTV implements Television {
    @Override
    public void turnOn() { System.out.println("Sony TV encendida"); }
    @Override
    public void turnOff() { System.out.println("Sony TV apagada"); }
    @Override
    public void changeChannel(int channel) { System.out.println("Sony TV cambiando a canal " + channel); }
}
