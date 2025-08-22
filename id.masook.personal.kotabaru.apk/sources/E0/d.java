package E0;

import java.util.concurrent.Executor;
import q.a;

public final /* synthetic */ class d implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f899a;

    public /* synthetic */ d(int i6) {
        this.f899a = i6;
    }

    public final void execute(Runnable runnable) {
        switch (this.f899a) {
            case 0:
                runnable.run();
                return;
            default:
                a.q().f22242a.f22244b.execute(runnable);
                return;
        }
    }
}
