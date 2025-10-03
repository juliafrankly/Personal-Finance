import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.UUID;

public class FileManagement {
    private static final String FILE_NAME = "Transaktioner.txt";
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public static void saveTransactionsToFile(ArrayList<Function.Transaction> transactions) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Function.Transaction transaction : transactions) {
                String line = transaction.getTyp() + "|" + transaction.getId().toString() + "|" + transaction.getIncome() + "|" + transaction.getComment() + "|" + DATE_FORMAT.format(transaction.getDate());
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Fel vid sparande till fil: " + e.getMessage());
        }
    }

    public static ArrayList<Function.Transaction> loadTransactionsFromFile() {
        ArrayList<Function.Transaction> transactions = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("Ingen tidigare fil hittades. Startar med tom lista.");
            return transactions;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    Function.Transaction transaction = parseTransaction(line);
                    if (transaction != null) {
                        transactions.add(transaction);
                    }
                } catch (Exception e) {
                    System.out.println("Kunde inte läsa transaktion: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Fel vid läsning från fil: " + e.getMessage());
        }
        return transactions;
    }

    private static Function.Transaction parseTransaction(String line) {
        try {
            String[] parts = line.split("\\|");
            if (parts.length != 5) {
                return null;
            }

            String typ = parts[0];
            UUID id = UUID.fromString(parts[1]);
            double sum = Double.parseDouble(parts[2]);
            String comment = parts[3];
            Date date = DATE_FORMAT.parse(parts[4]);

            return new Function.Transaction(typ, id, sum, comment, date);
        } catch (ParseException | IllegalArgumentException e) {
            System.out.println("Kunde inte parsa transaktion: " + e.getMessage());
            return null;
        }
    }
}