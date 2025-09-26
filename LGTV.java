public class LGTV implements Television {
    @Override
    public void turnOn() { System.out.println("LG TV encendida"); }
    @Override
    public void turnOff() { System.out.println("LG TV apagada"); }
    @Override
    public void changeChannel(int channel) { System.out.println("LG TV cambiando a canal " + channel); }
}
