package thread.executor.test;

import java.util.List;
import java.util.concurrent.*;

import static util.MyLogger.log;
import static util.ThreadUtils.sleep;

public class NewOrderService {

    private final ExecutorService es = Executors.newFixedThreadPool(10);

    public void order(String orderNo) throws ExecutionException, InterruptedException {
            InventoryWork inventoryWork = new InventoryWork(orderNo);
            ShippingWork shippingWork = new ShippingWork(orderNo);
            AccountingWork accountingWork = new AccountingWork(orderNo);

            // 作業要請
            Future<Boolean> inventoryFuture = es.submit(inventoryWork);
            Future<Boolean> shippingRFuture = es.submit(shippingWork);
            Future<Boolean> accountingFuture = es.submit(accountingWork);

            // 作業完了待機
            Boolean inventoryResult = inventoryFuture.get();
            Boolean shippingResult = shippingRFuture.get();
            Boolean accountingResult = accountingFuture.get();

            // 結果確認
            if (inventoryResult && shippingResult && accountingResult) {
                log("全ての注文処理が成功しました。");
            } else {
                log("一部作業が失敗しました。");
            }

    }

    static class InventoryWork implements Callable<Boolean> {

        private final String orderNo;

        public InventoryWork(String orderNo) {
            this.orderNo = orderNo;
        }

        @Override
        public Boolean call() {
            log("在庫アップデート: " + orderNo);
            sleep(1000);
            return true;
        }
    }

    static class ShippingWork implements Callable<Boolean> {

        private final String orderNo;

        public ShippingWork(String orderNo) {
            this.orderNo = orderNo;
        }

        @Override
        public Boolean call() {
            log("配送システムお知らせ: " + orderNo);
            sleep(1000);
            return true;
        }
    }

    static class AccountingWork implements Callable<Boolean> {

        private final String orderNo;

        public AccountingWork(String orderNo) {
            this.orderNo = orderNo;
        }

        @Override
        public Boolean call() {
            log("会計システムアップデート: " + orderNo);
            sleep(1000);
            return true;
        }
    }
}
