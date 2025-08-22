package M4;

import M2.b;
import android.app.Application;
import android.os.Build;
import android.os.Process;
import f0.C0895b;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* renamed from: M4.q  reason: case insensitive filesystem */
public final class C0135q extends l implements V7.l {

    /* renamed from: i  reason: collision with root package name */
    public static final C0135q f4105i = new C0135q(1, 0);
    public static final C0135q j = new C0135q(1, 1);

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f4106h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0135q(int i6, int i9) {
        super(i6);
        this.f4106h = i9;
    }

    public final Object invoke(Object obj) {
        switch (this.f4106h) {
            case 0:
                k.f((C0895b) obj, "ex");
                int i6 = Build.VERSION.SDK_INT;
                if (i6 > 33) {
                    k.e(Process.myProcessName(), "myProcessName()");
                } else if (i6 < 28 || Application.getProcessName() == null) {
                    b.a();
                }
                return new j0.b(true);
            default:
                k.f((C0895b) obj, "ex");
                int i9 = Build.VERSION.SDK_INT;
                if (i9 > 33) {
                    k.e(Process.myProcessName(), "myProcessName()");
                } else if (i9 < 28 || Application.getProcessName() == null) {
                    b.a();
                }
                return new j0.b(true);
        }
    }
}
