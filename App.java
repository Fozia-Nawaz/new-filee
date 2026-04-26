package your_project_name; // Make sure this matches your actual project name folder!

import yahoofinance.YahooFinance;
import yahoofinance.Stock;
import java.math.BigDecimal;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Date;
import java.io.IOException;

public class App {

    // Internal class to store our stock data "packets"
    static class StockData {
        BigDecimal price;
        Date timestamp;

        StockData(BigDecimal price, Date timestamp) {
            this.price = price;
            this.timestamp = timestamp;
        }

        @Override
        public String toString() {
            return String.format("[%s] DJI Value: $%s", timestamp, price);
        }
    }

    public static void main(String[] args) {
        // We use a Queue to store the stock value and timestamp as requested
        Queue<StockData> stockQueue = new LinkedList<>();
        
        // The ticker for Dow Jones Industrial Average on Yahoo Finance
        String symbol = "^DJI";

        System.out.println("Starting Dow Jones Stock Monitor (Interval: 5s)...");

        // Loop to query every 5 seconds
        while (true) {
            try {
                // 1. Query the stock price
                Stock dji = YahooFinance.get(symbol);
                BigDecimal price = dji.getQuote().getPrice();
                Date now = new Date();

                // 2. Create a record and store it in the queue
                StockData data = new StockData(price, now);
                stockQueue.add(data);

                // 3. Print the latest entry (optional, but helps you see it working)
                System.out.println("Queued: " + data.toString());
                System.out.println("Total items in Queue: " + stockQueue.size());

                // 4. Wait for 5 seconds (5000 milliseconds)
                Thread.sleep(5000);

            } catch (IOException e) {
                System.err.println("Error fetching stock data: " + e.getMessage());
            } catch (InterruptedException e) {
                System.err.println("Application interrupted.");
                break;
            }
        }
    }
}