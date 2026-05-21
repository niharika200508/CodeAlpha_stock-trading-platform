import java.util.ArrayList;
import java.util.Scanner;

class Stock {

    String stockName;
    double price;

    Stock(String stockName, double price) {
        this.stockName = stockName;
        this.price = price;
    }
}

class Portfolio {

    ArrayList<Stock> ownedStocks = new ArrayList<>();
    double balance = 10000;

    void buyStock(Stock stock) {

        if (balance >= stock.price) {

            ownedStocks.add(stock);
            balance -= stock.price;

            System.out.println("Bought: " + stock.stockName);

        } else {

            System.out.println("Insufficient Balance!");
        }
    }

    void sellStock(String stockName) {

        for (int i = 0; i < ownedStocks.size(); i++) {

            if (ownedStocks.get(i).stockName.equalsIgnoreCase(stockName)) {

                balance += ownedStocks.get(i).price;

                System.out.println("Sold: " + stockName);

                ownedStocks.remove(i);

                return;
            }
        }

        System.out.println("Stock Not Found!");
    }

    void showPortfolio() {

        System.out.println("\n----- Portfolio -----");

        if (ownedStocks.size() == 0) {

            System.out.println("No Stocks Purchased");

        } else {

            for (Stock s : ownedStocks) {

                System.out.println(
                        s.stockName + " | Price: " + s.price);
            }
        }

        System.out.println("Balance: " + balance);
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> market = new ArrayList<>();

        market.add(new Stock("TCS", 3500));
        market.add(new Stock("Infosys", 1500));
        market.add(new Stock("Wipro", 450));

        Portfolio user = new Portfolio();

        int choice;

        do {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");

            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nAvailable Stocks:");

                    for (int i = 0; i < market.size(); i++) {

                        System.out.println(
                                (i + 1) + ". "
                                        + market.get(i).stockName
                                        + " - Price: "
                                        + market.get(i).price);
                    }

                    break;

                case 2:

                    System.out.print("Enter Stock Number to Buy: ");

                    int buyChoice = sc.nextInt();

                    if (buyChoice > 0 && buyChoice <= market.size()) {

                        user.buyStock(
                                market.get(buyChoice - 1));

                    } else {

                        System.out.println("Invalid Choice!");
                    }

                    break;

                case 3:

                    sc.nextLine();

                    System.out.print("Enter Stock Name to Sell: ");

                    String sellName = sc.nextLine();

                    user.sellStock(sellName);

                    break;

                case 4:

                    user.showPortfolio();

                    break;

                case 5:

                    System.out.println("Thank You!");

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
