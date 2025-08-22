package H0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: H0.e  reason: case insensitive filesystem */
public final class C0007e implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1640a;

    /* renamed from: b  reason: collision with root package name */
    public final Handler f1641b;

    public C0007e(Handler handler) {
        this.f1640a = 2;
        this.f1641b = handler;
    }

    public final void execute(Runnable runnable) {
        switch (this.f1640a) {
            case 0:
                this.f1641b.post(runnable);
                return;
            case 1:
                this.f1641b.post(runnable);
                return;
            default:
                runnable.getClass();
                Handler handler = this.f1641b;
                if (!handler.post(runnable)) {
                    throw new RejectedExecutionException(handler + " is shutting down");
                }
                return;
        }
    }

    public C0007e(int i6) {
        this.f1640a = i6;
        switch (i6) {
            case 1:
                this.f1641b = new Handler(Looper.getMainLooper());
                return;
            default:
                this.f1641b = new Handler(Looper.getMainLooper());
                return;
        }
    }
}
