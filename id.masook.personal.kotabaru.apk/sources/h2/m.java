package H2;

import I4.w;
import J1.C0111a;
import S2.e;
import android.os.Handler;
import android.os.Looper;
import b3.C0381p0;
import b3.C0389s0;
import b3.R0;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

public final /* synthetic */ class m implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1931a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1932b;

    public /* synthetic */ m(Object obj, int i6) {
        this.f1931a = i6;
        this.f1932b = obj;
    }

    public final void execute(Runnable runnable) {
        switch (this.f1931a) {
            case 0:
                ((e) this.f1932b).post(runnable);
                return;
            case 1:
                ((e) this.f1932b).post(runnable);
                return;
            case 2:
                C0381p0 p0Var = ((C0389s0) ((R0) this.f1932b).f2148b).f8738g;
                C0389s0.l(p0Var);
                p0Var.v(runnable);
                return;
            case 3:
                ((e) this.f1932b).post(runnable);
                return;
            case 4:
                ((Handler) ((w) this.f1932b).f2685d).post(runnable);
                return;
            default:
                ((ExecutorService) this.f1932b).execute(new C0111a(runnable, 3));
                return;
        }
    }

    public m() {
        this.f1931a = 3;
        Handler handler = new Handler(Looper.getMainLooper());
        Looper.getMainLooper();
        this.f1932b = handler;
    }

    public m(Looper looper) {
        this.f1931a = 1;
        this.f1932b = new e(looper, 2);
    }

    public m(R0 r02) {
        this.f1931a = 2;
        Objects.requireNonNull(r02);
        this.f1932b = r02;
    }
}
