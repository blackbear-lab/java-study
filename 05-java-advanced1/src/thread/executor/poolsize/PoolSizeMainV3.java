package thread.executor.poolsize;

import thread.executor.RunnableTask;

import java.util.concurrent.*;

import static thread.executor.ExecutorUtils.printState;
import static util.MyLogger.log;
import static util.ThreadUtils.sleep;

public class PoolSizeMainV3 {
    public static void main(String[] args) {
//        ExecutorService es = Executors.newCachedThreadPool();
        ThreadPoolExecutor es = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 3, TimeUnit.SECONDS, new SynchronousQueue<Runnable>());

        log("pool生成");
        printState(es);

        for (int i = 1; i <= 4; i++) {
            String taskName = "task" + 1;
            es.execute(new RunnableTask(taskName));
            printState(es, taskName);
        }

        sleep(3000);
        log("== 作業完了 ==");
        printState(es);

        sleep(3000);
        log("== maximumPoolSize 待機時間超過 ==");
        printState(es);

        es.close();
        log("== shutdown完了 ==");
        printState(es);
    }
}
