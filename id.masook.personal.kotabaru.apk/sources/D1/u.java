package d1;

import c1.G;
import c1.I;
import g6.C0994j;
import java.util.concurrent.Callable;
import l1.q;

public final /* synthetic */ class u implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15644a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ E f15645b;

    public /* synthetic */ u(E e9, int i6) {
        this.f15644a = i6;
        this.f15645b = e9;
    }

    public final Object call() {
        boolean z9;
        I i6 = I.f8974a;
        E e9 = this.f15645b;
        switch (this.f15644a) {
            case 0:
                q qVar = e9.f15565a;
                if (qVar.f20385b != i6) {
                    int i9 = F.f15577a;
                    G.b().getClass();
                    return Boolean.TRUE;
                }
                if (qVar.d() || (qVar.f20385b == i6 && qVar.f20393k > 0)) {
                    e9.f15570f.getClass();
                    if (System.currentTimeMillis() < qVar.a()) {
                        G b9 = G.b();
                        int i10 = F.f15577a;
                        b9.getClass();
                        return Boolean.TRUE;
                    }
                }
                return Boolean.FALSE;
            default:
                String str = e9.f15567c;
                if (((C0994j) e9.f15573i).getState(str) == i6) {
                    I i11 = I.f8975b;
                    C0994j jVar = (C0994j) e9.f15573i;
                    jVar.setState(i11, str);
                    jVar.incrementWorkSpecRunAttemptCount(str);
                    jVar.setStopReason(str, -256);
                    z9 = true;
                } else {
                    z9 = false;
                }
                return Boolean.valueOf(z9);
        }
    }
}
