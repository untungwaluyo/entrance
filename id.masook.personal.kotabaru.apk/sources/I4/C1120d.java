package i4;

import I0.C0055l;
import a.C0252a;
import android.util.Log;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.k;

/* renamed from: i4.d  reason: case insensitive filesystem */
public final class C1120d {

    /* renamed from: d  reason: collision with root package name */
    public static final C1119c f17437d = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final C1118b f17438a;

    /* renamed from: b  reason: collision with root package name */
    public final C1118b f17439b;

    /* renamed from: c  reason: collision with root package name */
    public final C1118b f17440c;

    public C1120d(ExecutorService executorService, ExecutorService executorService2) {
        k.f(executorService, "backgroundExecutorService");
        k.f(executorService2, "blockingExecutorService");
        this.f17438a = new C1118b(executorService);
        this.f17439b = new C1118b(executorService);
        C0252a.q((Object) null);
        this.f17440c = new C1118b(executorService2);
    }

    public static final void a() {
        if (!((Boolean) new C0055l(0, f17437d, C1119c.class, "isBackgroundThread", "isBackgroundThread()Z", 0, 8).invoke()).booleanValue()) {
            Thread.currentThread().getName();
            Log.isLoggable("FirebaseCrashlytics", 3);
        }
    }

    public static final void b() {
        if (!((Boolean) new C0055l(0, f17437d, C1119c.class, "isBlockingThread", "isBlockingThread()Z", 0, 9).invoke()).booleanValue()) {
            Thread.currentThread().getName();
            Log.isLoggable("FirebaseCrashlytics", 3);
        }
    }
}
