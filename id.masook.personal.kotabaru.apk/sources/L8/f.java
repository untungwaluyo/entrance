package L8;

import K5.h;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

public final class f extends Handler {

    /* renamed from: a  reason: collision with root package name */
    public final h f3851a = new h(10, false);

    /* renamed from: b  reason: collision with root package name */
    public final int f3852b = 10;

    /* renamed from: c  reason: collision with root package name */
    public final d f3853c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3854d;

    public f(d dVar, Looper looper) {
        super(looper);
        this.f3853c = dVar;
    }

    public final void a(n nVar, Object obj) {
        i a3 = i.a(nVar, obj);
        synchronized (this) {
            try {
                this.f3851a.v(a3);
                if (!this.f3854d) {
                    this.f3854d = true;
                    if (!sendMessage(obtainMessage())) {
                        throw new RuntimeException("Could not send handler message");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void handleMessage(Message message) {
        try {
            long uptimeMillis = SystemClock.uptimeMillis();
            do {
                i C2 = this.f3851a.C();
                if (C2 == null) {
                    synchronized (this) {
                        C2 = this.f3851a.C();
                        if (C2 == null) {
                            this.f3854d = false;
                            return;
                        }
                    }
                }
                this.f3853c.c(C2);
            } while (SystemClock.uptimeMillis() - uptimeMillis < ((long) this.f3852b));
            if (sendMessage(obtainMessage())) {
                this.f3854d = true;
                return;
            }
            throw new RuntimeException("Could not send handler message");
        } catch (Throwable th) {
            this.f3854d = false;
            throw th;
        }
    }
}
