public class SamsungTV implements Television {
    @Override
    public void turnOn() { System.out.println("Samsung TV encendida"); }
    @Override
    public void turnOff() { System.out.println("Samsung TV apagada"); }
    @Override
    public void changeChannel(int channel) { System.out.println("Samsung TV cambiando a canal " + channel); }
}
