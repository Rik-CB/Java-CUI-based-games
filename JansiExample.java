import org.fusesource.jansi.AnsiConsole;

public class JansiExample {
    public static void main(String[] args) {
        AnsiConsole.systemInstall(); // Install the Jansi console
        System.out.println("\u001B[31mThis text is red!\u001B[0m");
        System.out.println("\u001B[32mThis text is green!\u001B[0m");
        System.out.println("\u001B[33mThis text is yellow!\u001B[0m");
        System.out.println("\u001B[34mThis text is blue!\u001B[0m");
        AnsiConsole.systemUninstall(); // Uninstall the Jansi console
    }
}
