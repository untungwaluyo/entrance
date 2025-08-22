package I8;

import d4.C0846b;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.k;

/* renamed from: I8.e  reason: case insensitive filesystem */
public class C0105e extends I {

    /* renamed from: h  reason: collision with root package name */
    public static final ReentrantLock f2881h;

    /* renamed from: i  reason: collision with root package name */
    public static final Condition f2882i;
    public static final long j;

    /* renamed from: k  reason: collision with root package name */
    public static final long f2883k;

    /* renamed from: l  reason: collision with root package name */
    public static C0105e f2884l;

    /* renamed from: e  reason: collision with root package name */
    public int f2885e;

    /* renamed from: f  reason: collision with root package name */
    public C0105e f2886f;

    /* renamed from: g  reason: collision with root package name */
    public long f2887g;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f2881h = reentrantLock;
        Condition newCondition = reentrantLock.newCondition();
        k.e(newCondition, "newCondition(...)");
        f2882i = newCondition;
        long millis = TimeUnit.SECONDS.toMillis(60);
        j = millis;
        f2883k = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void h() {
        long j5 = this.f2868c;
        boolean z9 = this.f2866a;
        if (j5 != 0 || z9) {
            ReentrantLock reentrantLock = f2881h;
            reentrantLock.lock();
            try {
                if (this.f2885e == 0) {
                    this.f2885e = 1;
                    C0846b.c(this, j5, z9);
                    return;
                }
                throw new IllegalStateException("Unbalanced enter/exit");
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final boolean i() {
        ReentrantLock reentrantLock = f2881h;
        reentrantLock.lock();
        try {
            int i6 = this.f2885e;
            boolean z9 = false;
            this.f2885e = 0;
            if (i6 == 1) {
                C0105e eVar = f2884l;
                while (eVar != null) {
                    C0105e eVar2 = eVar.f2886f;
                    if (eVar2 == this) {
                        eVar.f2886f = this.f2886f;
                        this.f2886f = null;
                        return false;
                    }
                    eVar = eVar2;
                }
                throw new IllegalStateException("node was not found in the queue");
            }
            if (i6 == 2) {
                z9 = true;
            }
            reentrantLock.unlock();
            return z9;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void j() {
    }
}
