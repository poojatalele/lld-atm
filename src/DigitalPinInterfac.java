import java.util.Scanner;

class DigitalPinInterfac implements PinInputInterface {
    private Scanner scanner = new Scanner(System.in);

    @Override
    public String readPin() {
        System.out.print("Enter PIN: ");
        return scanner.nextLine();
    }

    @Override
    public void displayMessage(String message) {
        System.out.println(message);
    }
}