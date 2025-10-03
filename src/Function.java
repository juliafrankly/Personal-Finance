import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class Function {
    public static class Transaction {
        public static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
        private String typ;
        private UUID id;
        private double sum;
        private String comment;
        private Date date;

        // Constructor for new transactions
        public Transaction(String typ, double sum, String comment, Date date) {
            this.typ = typ;
            this.id = UUID.randomUUID();
            this.sum = sum;
            this.comment = comment;
            this.date = date;
        }
        // Constructor for transactions loaded from file
            public Transaction(String typ, UUID id, double sum, String comment, Date date) {
            this.typ = typ;
            this.id = id;
            this.sum = sum;
            this.comment = comment;
            this.date = date;
        }

        @Override
        public String toString() {
            return this.typ + " | " +
                    "Summa: " + this.sum + " kr | " +
                    "Kommentar: " + this.comment + " | " +
                    "Datum: " + DATE_FORMAT.format(this.date) + " | " +
                    "ID: " + this.id;
        }

        public String getTyp() {return typ;}
        public UUID getId() {return id;}
        public double getIncome() {return sum;}
        public Date getDate() {return date;}
        public String getComment() {return comment;}
    }

    public static ArrayList<Transaction> Transactions = new ArrayList<>();

    private static Date parseAndValidateDate(String dateString) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        dateFormat.setLenient(false);

        Date date = dateFormat.parse(dateString);

        SimpleDateFormat maxDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date maxDate = maxDateFormat.parse("2025-10-03");

        if (date.after(maxDate)) {
            throw new IllegalArgumentException("Datumet kan inte vara i framtiden! Senaste tillåtna datum är 2025-10-03");
        }

        return date;
    }

    public static void newIncome() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n~~~~~~ Ny inkomst ~~~~~~");
        String typ = "Inkomst";
        double sum;
        while (true) {
            System.out.print("Ange belopp för inkomst: ");
            sum = scanner.nextDouble();
            scanner.nextLine();
            if (sum < 0) {
                System.out.println("Beloppet kan inte vara negativ");
            } else {
                break;
            }
        }
        String comment;
        while (true) {
            System.out.println("Ange en kommentar kopplad till din inkomst: ");
            comment = scanner.nextLine();
            if (comment.isBlank()) {
                System.out.println("Kommentaren kan inte vara tom");
            } else {
                break;
            }
        }
        Date date;
        while (true) {
            System.out.println("Ange ett datum då inkomsten ska vara registrerad: (format: yyyy-MM-dd)");
            String dateString = scanner.nextLine();
            try {
                date = parseAndValidateDate(dateString);
                break;
            } catch (ParseException e) {
                System.out.println("Felaktigt inmatat datum, försök igen");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        Transaction income = new Transaction(typ, sum, comment, date);
        Transactions.add(income);
        FileManagement.saveTransactionsToFile(Transactions);
        System.out.println("Din inkomst har lagts till!\n");
    }

    public static void newExpence() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n~~~~~~ Ny utgift ~~~~~~");
        String typ = "Utgift";
        double sum;
        while (true) {
            System.out.print("Ange belopp för utgiften: ");
            sum = scanner.nextDouble();
            scanner.nextLine();
            if (sum < 0) {
                System.out.println("Beloppet kan inte vara negativ");
            } else {
                break;
            }
        }
        String comment;
        while (true) {
            System.out.println("Ange en kommentar kopplad till din utgift: ");
            comment = scanner.nextLine();
            if (comment.isBlank()) {
                System.out.println("Kommentaren kan inte vara tom");
            } else {
                break;
            }
        }
        Date date;
        while (true) {
            System.out.println("Ange ett datum då utgiften ska vara registrerad: (format: yyyy-MM-dd)");
            String dateString = scanner.nextLine();
            try {
                date = parseAndValidateDate(dateString);
                break;
            } catch (ParseException e) {
                System.out.println("Felaktigt inmatat datum, försök igen");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

        Transaction expence = new Transaction(typ, sum, comment, date);
        Transactions.add(expence);
        FileManagement.saveTransactionsToFile(Transactions);
        System.out.println("Din utgift har lagts till!\n");
    }

    public static void showTransactions() {
        if (Transactions.isEmpty()) {
            System.out.println("Inga transaktioner registrerade än.");
            return;
        }

        System.out.println("\n~~~~~~ Alla transaktioner ~~~~~~");
        for (Transaction t : Transactions) {
            System.out.println(t);
        }
    }

    public static void showTransactionsByDay() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ange datum (format: yyyy-MM-dd): ");
        String dateString = scanner.nextLine();

        try {
            Date searchDate = Transaction.DATE_FORMAT.parse(dateString);
            List<Transaction> filtered = new ArrayList<>();

            for (Transaction t : Transactions) {
                if (Transaction.DATE_FORMAT.format(t.getDate()).equals(dateString)) {
                    filtered.add(t);
                }
            }

            showFilteredTransactions(filtered, "dag: " + dateString);
        } catch (ParseException e) {
            System.out.println("Felaktigt datumformat!");
        }
    }

    public static void showTransactionsByWeek() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ange år och veckonummer enligt format: yyyy-VV, t.ex. 2024-15): ");
        String weekInput = scanner.nextLine();

        try {
            String[] split = weekInput.split("-");
            int year = Integer.parseInt(split[0]);
            int week = Integer.parseInt(split[1]);

            Calendar cal = Calendar.getInstance();
            cal.setFirstDayOfWeek(Calendar.MONDAY);
            cal.setMinimalDaysInFirstWeek(4);
            cal.set(Calendar.YEAR, year);
            cal.set(Calendar.WEEK_OF_YEAR, week);
            cal.set(Calendar.DAY_OF_WEEK, Calendar.MONDAY);
            cal.set(Calendar.HOUR_OF_DAY, 0);
            cal.set(Calendar.MINUTE, 0);
            cal.set(Calendar.SECOND, 0);
            cal.set(Calendar.MILLISECOND, 0);

            Date startDate = cal.getTime();

            cal.add(Calendar.DAY_OF_MONTH, 7);
            Date endDate = cal.getTime();

            List<Transaction> filtered = new ArrayList<>();

            for (Transaction t : Transactions) {
                Date tDatum = t.getDate();
                if (!tDatum.before(startDate) && tDatum.before(endDate)) {
                    filtered.add(t);
                }
            }

            String period = "vecka " + week + ", " + year + " (" +
                    Transaction.DATE_FORMAT.format(startDate) + " - " +
                    Transaction.DATE_FORMAT.format(new Date(endDate.getTime() - 86400000)) + ")";
            showFilteredTransactions(filtered, period);
        } catch (Exception e) {
            System.out.println("Felaktigt format! Använd format: yyyy-VV (t.ex. 2025-15)");
        }
    }

    public static void showTransactionsByMonth() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ange månad och år (format: yyyy-MM): ");
        String monthInput = scanner.nextLine();

        List<Transaction> filtered = new ArrayList<>();

        for (Transaction t : Transactions) {
            String tDate = Transaction.DATE_FORMAT.format(t.getDate());
            if (tDate.startsWith(monthInput)) {
                filtered.add(t);
            }
        }

        showFilteredTransactions(filtered, "månad: " + monthInput);
    }

    public static void showTransactionsByYear() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ange år (format: yyyy): ");
        String yearInput = scanner.nextLine();

        List<Transaction> filtered = new ArrayList<>();

        for (Transaction t : Transactions) {
            String tDate = Transaction.DATE_FORMAT.format(t.getDate());
            if (tDate.startsWith(yearInput)) {
                filtered.add(t);
            }
        }

        showFilteredTransactions(filtered, "år: " + yearInput);
    }

    private static void showFilteredTransactions(List<Transaction> filtered, String period) {
        if (filtered.isEmpty()) {
            System.out.println("\nInga transaktioner hittades för " + period);
            return;
        }

        System.out.println("\n~~~~~~ Transaktioner för " + period + " ~~~~~~");
        double totalIncome = 0;
        double totalExpence = 0;

        for (Transaction t : filtered) {
            System.out.println(t);
            if (t.getTyp().equals("Inkomst")) {
                totalIncome += t.getIncome();
            } else {
                totalExpence += t.getIncome();
            }
        }

        System.out.println("\n~~~~~~ Sammanfattning ~~~~~~");
        System.out.printf("Total inkomst: %.2f kr\n", totalIncome);
        System.out.printf("Total utgift: %.2f kr\n", totalExpence);
        System.out.printf("Netto: %.2f kr\n", (totalIncome - totalExpence));
    }

    public static double countBalance() {
        double balance = 0;
        for (Transaction t : Transactions) {
            if (t.getTyp().equals("Inkomst")) {
                balance += t.getIncome();
            } else if (t.getTyp().equals("Utgift")) {
                balance -= t.getIncome();
            }
        }
        return balance;
    }

    public static void showBalance() {
        double balance = countBalance();
        System.out.println("\n~~~~~~ Aktuell Balans ~~~~~~");
        System.out.printf("Balans: %.2f kr\n", balance);
    }

    public static void removeTransaction() {
        if (Transactions.isEmpty()) {
            System.out.println("Det finns inga transaktioner att ta bort!");
            return;
        }

        showTransactions();

        Scanner scanner = new Scanner(System.in);
        System.out.print("\nAnge ID för transaktionen du vill ta bort: ");
        String idInput = scanner.nextLine().trim();

        try {
            UUID id = UUID.fromString(idInput);

            Transaction toRemove = null;
            for (Transaction t : Transactions) {
                if (t.getId().equals(id)) {
                    toRemove = t;
                    break;
                }
            }

            if (toRemove != null) {
                System.out.println("\nDu är på väg att ta bort:");
                System.out.println("ID: " + toRemove.getId() + " | " + toRemove);
                System.out.print("Är du säker? (ja/nej): ");
                String confirmation = scanner.nextLine().trim().toLowerCase();

                if (confirmation.equals("ja") || confirmation.equals("j")) {
                    Transactions.remove(toRemove);
                    FileManagement.saveTransactionsToFile(Transactions);
                    System.out.println("Transaktionen har tagits bort!");
                } else {
                    System.out.println("Avbryter borttagning...");
                }
            } else {
                System.out.println("Ingen transaktion hittades med det ID:t.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Felaktigt ID-format! Vänligen kopiera det exakta ID:t.");
        }
    }

    public static List<Transaction> getTransactions() {
        return Transactions;
    }

    public static boolean isListEmpty() {
        return Transactions.isEmpty();
    }
}