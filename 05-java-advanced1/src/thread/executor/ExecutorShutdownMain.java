package thread.executor;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static thread.executor.ExecutorUtils.*;
import static util.MyLogger.log;

public class ExecutorShutdownMain {

    public static void main(String[] args) {
        ExecutorService es = Executors.newFixedThreadPool(2);
        es.execute(new RunnableTask("taskA"));
        es.execute(new RunnableTask("taskB"));
        es.execute(new RunnableTask("taskC"));
        es.execute(new RunnableTask("longTask", 100_000));

        printState(es);

        log("== shutdown開始 ==");
        ShutdownAndAwaitTermination(es);
        log("== shutdown完了 ==");
        printState(es);

    }

    private static void ShutdownAndAwaitTermination(ExecutorService es) {
        es.shutdown();  // non-blocking, 新しい作業を受付しない。処理中か、キューに大気中の作業は処理する。その後スレッドを終了する。
        try {
            // 待機中の作業を全部完了するまで10秒待つ
            if (!es.awaitTermination(10, TimeUnit.SECONDS)) {
                log("サービス終了失敗　-> 強制終了開始");
                es.shutdownNow();
                //  作業が取り消されるまで待機する。
                if (!es.awaitTermination(10, TimeUnit.SECONDS)) {
                    log("サービスが終了されていません。");
                }
            }
        } catch (InterruptedException e) {
            // awaitTermination()で待機中のスレッドが割込みされる。
            es.shutdownNow();
        }
    }
}
