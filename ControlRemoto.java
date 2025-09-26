public abstract class RemoteControl {
    protected Television television;
    public RemoteControl(Television t) { this.television = t; }
    abstract void turnOn();
    abstract void turnOff();
    abstract void changeChannel(int channel);
}
