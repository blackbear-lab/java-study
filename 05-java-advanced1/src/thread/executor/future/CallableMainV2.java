package thread.executor.future;

import java.util.Random;
import java.util.concurrent.*;

import static util.MyLogger.log;
import static util.ThreadUtils.sleep;

public class CallableMainV2 {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService es = Executors.newFixedThreadPool(1);
        log("submit() 呼出");
        Future<Integer> future = es.submit(new MyCallable());
        log("future即時返却, future = " + future);

        log("future.get() [ブロッキング] メソッド呼出開始 -> mainスレッド WAITING");
        Integer result = future.get();
        log("future.get() [ブロッキング] メソッド呼出完了 -> mainスレッド RUNNABLE");

        log("result value = " + result);
        log("future 完了, future = " + future);
        es.close();
    }

    static class MyCallable implements Callable<Integer> {
        @Override
        public Integer call() throws Exception {
            log("Callable 開始");
            sleep(2000);
            int value = new Random().nextInt(10);
            log("create value = " + value);
            log("Callable 完了");
            return value;
        }
    }

}
