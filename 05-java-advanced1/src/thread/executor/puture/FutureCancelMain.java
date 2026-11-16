package thread.executor.puture;

import java.util.concurrent.*;

import static util.MyLogger.log;
import static util.ThreadUtils.sleep;

public class FutureCancelMain {

//    private static boolean mayInterruptIfRunning = true;
    private static boolean mayInterruptIfRunning = false;

    public static void main(String[] args) {
        ExecutorService es = Executors.newFixedThreadPool(1);
        Future<String> future = es.submit(new MyTask());
        log("Future.state: " + future.state());

        //一定時間後取り消し
        sleep(3000);

        // cancel() 呼出
        log("future.cancel(" + mayInterruptIfRunning + ") 呼出");
        boolean cancelResult = future.cancel(mayInterruptIfRunning);
        log("cancel(" + mayInterruptIfRunning + ") result: " + cancelResult);

        //結果確認
        try {
            log("Future result: " + future.get());
        } catch (CancellationException e) {
            log("Futureは既に取り消されました。");
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }
    }

    static class MyTask implements Callable<String> {

        @Override
        public String call() throws Exception {
            try {
                for (int i = 0; i < 10; i++) {
                    log("作業中： " + i);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                log("割り込み発生");
                return "Interrupted";
            }
            return "Completed";
        }
    }

}
