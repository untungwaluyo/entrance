package B1;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class d implements ThreadFactory {

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicInteger f340d = new AtomicInteger(1);

    /* renamed from: a  reason: collision with root package name */
    public final ThreadGroup f341a;

    /* renamed from: b  reason: collision with root package name */
    public final AtomicInteger f342b = new AtomicInteger(1);

    /* renamed from: c  reason: collision with root package name */
    public final String f343c;

    public d() {
        ThreadGroup threadGroup;
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager == null) {
            threadGroup = Thread.currentThread().getThreadGroup();
        } else {
            threadGroup = securityManager.getThreadGroup();
        }
        this.f341a = threadGroup;
        this.f343c = "lottie-" + f340d.getAndIncrement() + "-thread-";
    }

    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f341a, runnable, this.f343c + this.f342b.getAndIncrement(), 0);
        thread.setDaemon(false);
        thread.setPriority(10);
        return thread;
    }
}
