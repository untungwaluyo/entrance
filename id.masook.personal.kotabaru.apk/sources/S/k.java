package S;

import android.os.Process;

public final class k extends Thread {

    /* renamed from: a  reason: collision with root package name */
    public final int f5256a = 10;

    public k(Runnable runnable) {
        super(runnable, "fonts-androidx");
    }

    public final void run() {
        Process.setThreadPriority(this.f5256a);
        super.run();
    }
}
