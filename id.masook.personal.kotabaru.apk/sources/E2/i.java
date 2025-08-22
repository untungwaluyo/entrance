package E2;

import java.util.concurrent.Executor;

public final /* synthetic */ class i implements Executor {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ i f956b = new i(0);

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ i f957c = new i(1);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f958a;

    public /* synthetic */ i(int i6) {
        this.f958a = i6;
    }

    public final void execute(Runnable runnable) {
        switch (this.f958a) {
            case 0:
                runnable.run();
                return;
            default:
                runnable.run();
                return;
        }
    }
}
