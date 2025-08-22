package J1;

import S.k;
import java.util.concurrent.ThreadFactory;

/* renamed from: J1.b  reason: case insensitive filesystem */
public final class C0112b implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2967a;

    public /* synthetic */ C0112b(int i6) {
        this.f2967a = i6;
    }

    public final Thread newThread(Runnable runnable) {
        switch (this.f2967a) {
            case 0:
                return new Thread(new C0111a(runnable, 0), "glide-active-resources");
            default:
                return new k(runnable);
        }
    }
}
