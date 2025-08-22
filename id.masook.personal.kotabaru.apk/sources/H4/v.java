package h4;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public final class v implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17017a;

    /* renamed from: b  reason: collision with root package name */
    public final Number f17018b;

    public v() {
        this.f17017a = 1;
        this.f17018b = new AtomicInteger(0);
    }

    public final Thread newThread(Runnable runnable) {
        switch (this.f17017a) {
            case 0:
                Thread newThread = Executors.defaultThreadFactory().newThread(new u(runnable));
                newThread.setName("awaitEvenIfOnMainThread task continuation executor" + ((AtomicLong) this.f17018b).getAndIncrement());
                return newThread;
            default:
                Thread thread = new Thread(runnable);
                thread.setName("arch_disk_io_" + ((AtomicInteger) this.f17018b).getAndIncrement());
                return thread;
        }
    }

    public v(AtomicLong atomicLong) {
        this.f17017a = 0;
        this.f17018b = atomicLong;
    }
}
