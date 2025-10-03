import java.text.ParseException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws ParseException {
        ArrayList<Function.Transaction> loadedTransactions = FileManagement.loadTransactionsFromFile();
        Function.Transactions.addAll(loadedTransactions);

        Menu menu = new Menu();
        menu.hello();
    }
}