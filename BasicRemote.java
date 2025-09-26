public class BasicRemote extends RemoteControl {
    public BasicRemote(Television t) { super(t); }
    @Override
    public void turnOn() { television.turnOn(); }
    @Override
    public void turnOff() { television.turnOff(); }
    @Override
    public void changeChannel(int channel) { television.changeChannel(channel); }
}
