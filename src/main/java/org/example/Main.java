import java.util.*;

public class Main {

    // Money system
    public static HashMap<String, Integer> balances = new HashMap<>();

    // Owners
    public static HashSet<String> owners = new HashSet<>();

    // Server bank
    public static int serverBank = 0;

    // Methods
    public static void addMoney(String player, int amount) {
        balances.put(player, balances.getOrDefault(player, 0) + amount);
    }

    public static void removeMoney(String player, int amount) {
        balances.put(player, balances.getOrDefault(player, 0) - amount);
    }

    public static int getBalance(String player) {
        return balances.getOrDefault(player, 0);
    }

    public static void pay(String from, String to, int amount) {
        if (getBalance(from) >= amount) {
            removeMoney(from, amount);
            addMoney(to, amount);
            System.out.println("Payment successful!");
        } else {
            System.out.println("Not enough money!");
        }
    }

    public static void buy(String player, int price) {
        if (getBalance(player) >= price) {
            removeMoney(player, price);

            int serverCut = price / 2;
            serverBank += serverCut;

            System.out.println("Item bought!");
        } else {
            System.out.println("Not enough money!");
        }
    }

    // MAIN
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String currentPlayer = "darin"; // you
        String otherPlayer = "friend";

        owners.add(currentPlayer);
        balances.put(currentPlayer, 1000);

        System.out.println("Commands:");
        System.out.println("md add/remove/balance/addplayer");
        System.out.println("pay <player> <amount>");
        System.out.println("shop / buy <amount> / s-bank");

        while (true) {
            String input = scanner.nextLine();
            String[] parts = input.split(" ");

            if (parts.length == 0) continue;

            // MAIN COMMAND
            if (parts[0].equalsIgnoreCase("md")) {

                if (!owners.contains(currentPlayer)) {
                    System.out.println("Not owner!");
                    continue;
                }

                if (parts.length < 2) {
                    System.out.println("Usage: md <add/remove/balance/addplayer>");
                    continue;
                }

                // ADD MONEY
                if (parts[1].equalsIgnoreCase("add")) {
                    int amount = Integer.parseInt(parts[2]);
                    addMoney(currentPlayer, amount);
                    System.out.println("Added " + amount);
                }

                // REMOVE MONEY
                else if (parts[1].equalsIgnoreCase("remove")) {
                    int amount = Integer.parseInt(parts[2]);
                    removeMoney(currentPlayer, amount);
                    System.out.println("Removed " + amount);
                }

                // BALANCE
                else if (parts[1].equalsIgnoreCase("balance")) {
                    System.out.println("Balance: " + getBalance(currentPlayer));
                }

                // ADD PLAYER
                else if (parts[1].equalsIgnoreCase("addplayer")) {
                    String newPlayer = parts[2];
                    balances.put(newPlayer, 0);
                    System.out.println("Added player: " + newPlayer);
                }
            }

            // PAY
            else if (parts[0].equalsIgnoreCase("pay")) {
                String target = parts[1];
                int amount = Integer.parseInt(parts[2]);
                pay(currentPlayer, target, amount);
            }

            // SHOP
            else if (parts[0].equalsIgnoreCase("shop")) {
                System.out.println("Shop item = 100");
            }

            // BUY
            else if (parts[0].equalsIgnoreCase("buy")) {
                int price = Integer.parseInt(parts[1]);
                buy(currentPlayer, price);
            }

            // SERVER BANK
            else if (parts[0].equalsIgnoreCase("s-bank")) {
                System.out.println("Server Bank: " + serverBank);
            }

            else {
                System.out.println("Unknown command");
            }
        }
    }
}