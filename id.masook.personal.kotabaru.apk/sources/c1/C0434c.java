package c1;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.k;
import z.e;

/* renamed from: c1.c  reason: case insensitive filesystem */
public final class C0434c implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicInteger f9014a = new AtomicInteger(0);

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f9015b;

    public C0434c(boolean z9) {
        this.f9015b = z9;
    }

    public final Thread newThread(Runnable runnable) {
        String str;
        k.f(runnable, "runnable");
        if (this.f9015b) {
            str = "WM.task-";
        } else {
            str = "androidx.work-";
        }
        StringBuilder b9 = e.b(str);
        b9.append(this.f9014a.incrementAndGet());
        return new Thread(runnable, b9.toString());
    }
}
