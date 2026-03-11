import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class FlashSaleInventoryManager {

    private ConcurrentHashMap<String, AtomicInteger> stock = new ConcurrentHashMap<>();
    private Map<String, Queue<Integer>> waitingList = new ConcurrentHashMap<>();

    public void addProduct(String productId, int quantity) {
        stock.put(productId, new AtomicInteger(quantity));
        waitingList.put(productId, new LinkedList<>());
    }

    public int checkStock(String productId) {
        return stock.get(productId).get();
    }

    public String purchaseItem(String productId, int userId) {

        AtomicInteger productStock = stock.get(productId);

        if (productStock.get() > 0) {
            productStock.decrementAndGet();
            return "Success";
        }

        waitingList.get(productId).add(userId);
        return "Added to waiting list";
    }
}