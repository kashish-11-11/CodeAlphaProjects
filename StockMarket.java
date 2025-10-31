import java.util.*; 
public class StockMarket {
static Map<String, Double> stockPrices = new HashMap<>();
static Map<String, Integer> portfolio = new HashMap<>();

static void buyStock(Scanner scanner) {
    System.out.print("Enter stock symbol: ");
    String symbol = scanner.next().toUpperCase();

    if (!stockPrices.containsKey(symbol)) {
        System.out.println("Stock not found.");
        return;
    }

    System.out.print("Enter quantity: ");
    int qty = scanner.nextInt();
    portfolio.put(symbol, portfolio.getOrDefault(symbol, 0) + qty);
    System.out.println("Bought " + qty + " shares of " + symbol);
}

static void sellStock(Scanner scanner) {
    System.out.print("Enter stock symbol: ");
    String symbol = scanner.next().toUpperCase();

    if (!portfolio.containsKey(symbol)) {
        System.out.println("You don't own this stock.");
        return;
    }

    System.out.print("Enter quantity: ");
    int qty = scanner.nextInt();
    int owned = portfolio.get(symbol);

    if (qty > owned) {
        System.out.println("Not enough shares.");
        return;
    }

    portfolio.put(symbol, owned - qty);
    System.out.println("Sold " + qty + " shares of " + symbol);
}

static void viewPortfolio() {
    double total = 0.0;
    System.out.println("\nYour Portfolio:");

    for (String symbol : portfolio.keySet()) {
        int qty = portfolio.get(symbol);
        double price = stockPrices.get(symbol);
        double value = qty * price;
        total += value;
        System.out.println(symbol + ": " + qty + " shares @ $" + price + " = $" + value);
    }

    System.out.println("Total Value: $" + total);
}

        public static void main(String[] args) {
            stockPrices.put("AAPL", 180.0);
            stockPrices.put("GOOG", 2800.0);
            stockPrices.put("TSLA", 750.0);
    
            Scanner scanner = new Scanner(System.in);
    
            while (true) {
                System.out.println("\n1. Buy Stock\n2. Sell Stock\n3. View Portfolio\n4. Exit");
                System.out.print("Enter choice: ");
                int choice = scanner.nextInt();
    
                if (choice == 1) {
                    buyStock(scanner);
                } else if (choice == 2) {
                    sellStock(scanner);
                } else if (choice == 3) {
                    viewPortfolio();
                } else {
                    break;
                }
            }
    
            scanner.close();
        }
    
       
      
}

