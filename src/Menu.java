import java.io.IOException;
import java.text.ParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu {
    boolean isRunning = true;
    Scanner scanner = new Scanner(System.in);

    public void hello() throws ParseException {
        System.out.println("\nHej och välkommen till din alldeles egna ekonomiapplikation!");

        while (isRunning) {
            start();
        }
    }

    public void start() throws ParseException {
        System.out.println("\nVad vill du göra? Välj ett alternativ: \n");
        System.out.println("\t1. Lägga in en transaktion");
        System.out.println("\t2. Se nuvarande kontobalans");
        System.out.println("\t3. Se tidigare transaktioner");
        System.out.println("\t4. Ta bort en transaktion");
        System.out.println("\t5. Avsluta applikationen\n");
        System.out.print("Ditt val: ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                System.out.println("\n~~~~~~ Lägg in en transaktion ~~~~~~");
                System.out.println("Vill du lägga in en inkomst eller en utgift?");
                System.out.println("\t1. Inkomst");
                System.out.println("\t2. Utgift\n");
                System.out.print("Ditt val: ");
                String choice2 = scanner.nextLine();

                switch (choice2) {
                    case "1":
                        Function.newIncome();
                        break;

                    case "2":
                        Function.newExpence();
                        break;

                    default:
                        System.out.println("Felaktigt val!");
                }
                break;

            case "2":
                Function.showBalance();
                break;

            case "3":
                if (Function.getTransactions().isEmpty()) {
                    System.out.println("Det finns inga transaktioner!");
                    break;
                } else {

                    System.out.println("~~~~~~ Tidigare transaktioner ~~~~~~");
                    System.out.println("Vilka transaktioner vill du se?");
                    System.out.println("\t1. Alla transaktioner");
                    System.out.println("\t2. Under en vald dag");
                    System.out.println("\t3. Under en vald vecka");
                    System.out.println("\t4. Under en vald månad");
                    System.out.println("\t5. Under ett valt år\n");
                    System.out.print("Ditt val: ");
                    String choice3 = scanner.nextLine();

                    switch (choice3) {
                        case "1":
                            Function.showTransactions();
                            break;

                        case "2":
                            Function.showTransactionsByDay();
                            break;

                        case "3":
                            Function.showTransactionsByWeek();
                            break;

                        case "4":
                            Function.showTransactionsByMonth();
                            break;

                        case "5":
                            Function.showTransactionsByYear();
                            break;

                        default:
                            System.out.println("Felaktigt val!");
                            break;
                    }

                    break;
                }

            case "4":
                Function.removeTransaction();
                break;

            case "5":
                System.out.println("\nAvslutar\n......\n.....\n....\n...\n..\n.");
                isRunning = false;
                break;

            default:
                System.out.println("Felaktig inmatning! Välj mellan 1-5.");
                break;
        }
    }
}