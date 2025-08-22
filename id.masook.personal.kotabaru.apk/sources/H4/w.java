package h4;

import android.util.Log;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

public final class w extends c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExecutorService f17019a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f17020b;

    public w(ExecutorService executorService, TimeUnit timeUnit) {
        this.f17019a = executorService;
        this.f17020b = timeUnit;
    }

    public final void a() {
        ExecutorService executorService = this.f17019a;
        try {
            Log.isLoggable("FirebaseCrashlytics", 3);
            executorService.shutdown();
            if (!executorService.awaitTermination(2, this.f17020b)) {
                Log.isLoggable("FirebaseCrashlytics", 3);
                executorService.shutdownNow();
            }
        } catch (InterruptedException unused) {
            Locale locale = Locale.US;
            Log.isLoggable("FirebaseCrashlytics", 3);
            executorService.shutdownNow();
        }
    }
}
