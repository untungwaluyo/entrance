package c4;

import B5.d;
import android.os.StrictMode;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: c4.a  reason: case insensitive filesystem */
public final class C0448a implements ThreadFactory {

    /* renamed from: e  reason: collision with root package name */
    public static final ThreadFactory f9069e = Executors.defaultThreadFactory();

    /* renamed from: a  reason: collision with root package name */
    public final AtomicLong f9070a = new AtomicLong();

    /* renamed from: b  reason: collision with root package name */
    public final String f9071b;

    /* renamed from: c  reason: collision with root package name */
    public final int f9072c;

    /* renamed from: d  reason: collision with root package name */
    public final StrictMode.ThreadPolicy f9073d;

    public C0448a(String str, int i6, StrictMode.ThreadPolicy threadPolicy) {
        this.f9071b = str;
        this.f9072c = i6;
        this.f9073d = threadPolicy;
    }

    public final Thread newThread(Runnable runnable) {
        Thread newThread = f9069e.newThread(new d((Object) this, (Object) runnable, 11));
        Locale locale = Locale.ROOT;
        long andIncrement = this.f9070a.getAndIncrement();
        newThread.setName(this.f9071b + " Thread #" + andIncrement);
        return newThread;
    }
}
