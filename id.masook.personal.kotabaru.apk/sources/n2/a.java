package N2;

import J1.C0111a;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

public final class a implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final String f4262a;

    /* renamed from: b  reason: collision with root package name */
    public final ThreadFactory f4263b = Executors.defaultThreadFactory();

    public a(String str) {
        this.f4262a = str;
    }

    public final Thread newThread(Runnable runnable) {
        Thread newThread = this.f4263b.newThread(new C0111a(runnable, 1));
        newThread.setName(this.f4262a);
        return newThread;
    }
}
