import java.util.*;

// Class to represent Stock
class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class StockTradingSystem {

    // Quick Sort based on stock price
    public static void quickSort(Stock[] stocks, int low, int high) {
        if (low < high) {
            int pi = partition(stocks, low, high);
            quickSort(stocks, low, pi - 1);
            quickSort(stocks, pi + 1, high);
        }
    }

    public static int partition(Stock[] stocks, int low, int high) {
        double pivot = stocks[high].price;
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (stocks[j].price < pivot) {
                i++;
                // swap
                Stock temp = stocks[i];
                stocks[i] = stocks[j];
                stocks[j] = temp;
            }
        }

        // swap pivot
        Stock temp = stocks[i + 1];
        stocks[i + 1] = stocks[high];
        stocks[high] = temp;

        return i + 1;
    }

    // Binary Search based on stock price
    public static int binarySearch(Stock[] stocks, double targetPrice) {
        int left = 0, right = stocks.length - 1;

        while (left <= right) {
            int mid = (left + right) / 2;

            if (stocks[mid].price == targetPrice)
                return mid;
            else if (stocks[mid].price < targetPrice)
                left = mid + 1;
            else
                right = mid - 1;
        }

        return -1; // not found
    }

    // Display stocks
    public static void displayStocks(Stock[] stocks) {
        System.out.println("\nStock List:");
        for (Stock s : stocks) {
            System.out.println(s.name + " - ₹" + s.price);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Sample stock data
        Stock[] stocks = {
            new Stock("TCS", 3500),
            new Stock("Infosys", 1500),
            new Stock("Reliance", 2800),
            new Stock("HDFC", 1700),
            new Stock("Wipro", 450)
        };

        // Display before sorting
        System.out.println("Before Sorting:");
        displayStocks(stocks);

        // Sort stocks using Quick Sort
        quickSort(stocks, 0, stocks.length - 1);

        // Display after sorting
        System.out.println("\nAfter Sorting (by Price):");
        displayStocks(stocks);

        // Search stock by price
        System.out.print("\nEnter stock price to search: ");
        double target = sc.nextDouble();

        int result = binarySearch(stocks, target);

        if (result != -1) {
            System.out.println("Stock Found: " + stocks[result].name + 
                               " - ₹" + stocks[result].price);
        } else {
            System.out.println("Stock not found.");
        }

        sc.close();
    }
}