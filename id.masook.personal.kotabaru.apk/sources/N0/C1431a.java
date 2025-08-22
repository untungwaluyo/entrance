package n0;

import java.util.concurrent.ThreadFactory;

/* renamed from: n0.a  reason: case insensitive filesystem */
public final /* synthetic */ class C1431a implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f20736a;

    public /* synthetic */ C1431a(String str) {
        this.f20736a = str;
    }

    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f20736a);
        thread.setPriority(10);
        return thread;
    }
}
