public class SonyAdapter implements UniversalRemote {
    private final SonyIncompatible sonyTV;
    public SonyAdapter(SonyIncompatible sony) { this.sonyTV = sony; }
    @Override
    public void pressOnButton() { sonyTV.powerOn(); }
    @Override
    public void pressOffButton() { sonyTV.powerOff(); }
    @Override
    public void pressChannelButton(int channel) { sonyTV.tuneChannel(channel); }
}
