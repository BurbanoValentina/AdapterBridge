public class BasicRemote extends RemoteControl {
    public BasicRemote(Television t) { super(t); }
    @Override
    void turnOn() { television.turnOn(); }
    @Override
    void turnOff() { television.turnOff(); }
    @Override
    void changeChannel(int channel) { television.changeChannel(channel); }
}
