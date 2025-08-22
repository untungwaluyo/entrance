package V2;

import d2.m;
import java.util.concurrent.Executor;

public final /* synthetic */ class d implements Executor {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ d f5905b = new d(0);

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ d f5906c = new d(1);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5907a;

    public /* synthetic */ d(int i6) {
        this.f5907a = i6;
    }

    public final void execute(Runnable runnable) {
        switch (this.f5907a) {
            case 0:
                runnable.run();
                return;
            case 1:
                runnable.run();
                return;
            case 2:
                m.f().post(runnable);
                return;
            case 3:
                runnable.run();
                return;
            case 4:
                runnable.run();
                return;
            default:
                new Thread(runnable).start();
                return;
        }
    }
}
