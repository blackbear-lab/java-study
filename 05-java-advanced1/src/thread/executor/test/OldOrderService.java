package thread.executor.test;

import static util.MyLogger.log;
import static util.ThreadUtils.sleep;

public class OldOrderService {
    public void order(String orderNo) {
        InventoryWork inventoryWork = new InventoryWork(orderNo);
        ShippingWork shippingWork = new ShippingWork(orderNo);
        AccountingWork accountingWork = new AccountingWork(orderNo);
        // 작업 요청
        Boolean inventoryResult = inventoryWork.call();
        Boolean shippingResult = shippingWork.call();
        Boolean accountingResult = accountingWork.call();
        // 결과 확인
        if (inventoryResult && shippingResult && accountingResult) {
            log("全ての注文処理が成功しました。");
        } else {
            log("一部作業が失敗しました。");
        }
    }
    static class InventoryWork {
        private final String orderNo;
        public InventoryWork(String orderNo) {
            this.orderNo = orderNo;
        }
        public Boolean call() {
            log("在庫アップデート: " + orderNo);
            sleep(1000);
            return true;
        }
    }
    static class ShippingWork {
        private final String orderNo;
        public ShippingWork(String orderNo) {
            this.orderNo = orderNo;
        }
        public Boolean call() {
            log("配送システムお知らせ: " + orderNo);
            sleep(1000);
            return true;
        }
    }
    static class AccountingWork {
        private final String orderNo;
        public AccountingWork(String orderNo) {
            this.orderNo = orderNo;
        }
        public Boolean call() {
            log("会計システムアップデート: " + orderNo);
            sleep(1000);
            return true;
        }
    }
}
