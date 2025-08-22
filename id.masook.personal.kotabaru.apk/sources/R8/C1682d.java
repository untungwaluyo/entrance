package r8;

import java.util.concurrent.ThreadFactory;

/* renamed from: r8.d  reason: case insensitive filesystem */
public final /* synthetic */ class C1682d implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f22885a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f22886b;

    public /* synthetic */ C1682d(String str, boolean z9) {
        this.f22885a = str;
        this.f22886b = z9;
    }

    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f22885a);
        thread.setDaemon(this.f22886b);
        return thread;
    }
}
