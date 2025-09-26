import java.util.Scanner;

public class CasoEstudio {
    public static void main(String[] args) {
        // ===== BRIDGE PATTERN =====
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("===== PATRÓN BRIDGE ====="); // user interaction remains in Spanish
            System.out.println("Seleccione un televisor: 1. LG  2. Sony  3. Samsung");
            int tvOption = sc.nextInt();

            Television tv = switch (tvOption) {
                case 1 -> new LGTV();
                case 2 -> new SonyTV();
                case 3 -> new SamsungTV();
                default -> {
                    System.out.println("Opción inválida, se usará LG por defecto");
                    yield new LGTV();
                }
            };

            System.out.println("Seleccione un control: 1. Básico  2. Avanzado");
            int controlOption = sc.nextInt();

            RemoteControl control;
            if (controlOption == 1) {
                control = new BasicRemote(tv);
            } else {
                control = new AdvancedRemote(tv);
            }

            // Automatic sequence
            System.out.println("\n--- Simulación con BRIDGE ---"); // user interaction remains in Spanish
            control.turnOn();

            System.out.print("Ingrese número de canal: ");
            int channel = sc.nextInt();
            control.changeChannel(channel);

            control.turnOff();

            // ===== ADAPTER PATTERN =====
            System.out.println("\n===== PATRÓN ADAPTER ====="); // user interaction remains in Spanish
            SonyIncompatible oldSony = new SonyIncompatible();
            UniversalRemote universalRemote = new SonyAdapter(oldSony);

            System.out.println("\n--- Simulación con ADAPTER ---"); // user interaction remains in Spanish
            universalRemote.pressOnButton();

            System.out.print("Ingrese número de canal para Sony incompatible: ");
            int canalAdapter = sc.nextInt();
            universalRemote.pressChannelButton(canalAdapter);

            universalRemote.pressOffButton();
        }

        // ...existing code inside try-with-resources...
    }
}
