package h4;

import C0.a;
import android.os.Looper;
import f3.C0939p;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;

public abstract class z {

    /* renamed from: a  reason: collision with root package name */
    public static final ExecutorService f17031a;

    static {
        ExecutorService unconfigurableExecutorService = Executors.unconfigurableExecutorService(new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new v(new AtomicLong(1)), new ThreadPoolExecutor.DiscardPolicy()));
        Runtime.getRuntime().addShutdownHook(new Thread(new w(unconfigurableExecutorService, TimeUnit.SECONDS), "Crashlytics Shutdown Hook for awaitEvenIfOnMainThread task continuation executor"));
        f17031a = unconfigurableExecutorService;
    }

    public static void a(C0939p pVar) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        pVar.e(f17031a, new a(countDownLatch, 16));
        if (Looper.getMainLooper() == Looper.myLooper()) {
            countDownLatch.await(3000, TimeUnit.MILLISECONDS);
        } else {
            countDownLatch.await(4000, TimeUnit.MILLISECONDS);
        }
        if (pVar.j()) {
            pVar.h();
        } else if (pVar.f16173d) {
            throw new CancellationException("Task is already canceled");
        } else if (pVar.i()) {
            throw new IllegalStateException(pVar.g());
        } else {
            throw new TimeoutException();
        }
    }
}
