package J1;

import android.os.Process;
import android.util.Log;
import v7.C1806a;

/* renamed from: J1.a  reason: case insensitive filesystem */
public final class C0111a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2965a;

    /* renamed from: b  reason: collision with root package name */
    public final Runnable f2966b;

    public /* synthetic */ C0111a(Runnable runnable, int i6) {
        this.f2965a = i6;
        this.f2966b = runnable;
    }

    public final void run() {
        switch (this.f2965a) {
            case 0:
                Process.setThreadPriority(10);
                this.f2966b.run();
                return;
            case 1:
                Process.setThreadPriority(0);
                this.f2966b.run();
                return;
            case 2:
                this.f2966b.run();
                return;
            default:
                try {
                    this.f2966b.run();
                    return;
                } catch (Exception unused) {
                    Log.isLoggable(C1806a.h("Executor"), 6);
                    return;
                }
        }
    }

    public String toString() {
        switch (this.f2965a) {
            case 2:
                return this.f2966b.toString();
            default:
                return super.toString();
        }
    }
}
