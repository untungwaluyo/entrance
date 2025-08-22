package s0;

import I.L;
import I.q;
import U.a;
import android.content.res.Configuration;

public final /* synthetic */ class x implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f23128a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1689E f23129b;

    public /* synthetic */ x(C1689E e9, int i6) {
        this.f23128a = i6;
        this.f23129b = e9;
    }

    public final void a(Object obj) {
        switch (this.f23128a) {
            case 0:
                Configuration configuration = (Configuration) obj;
                C1689E e9 = this.f23129b;
                if (e9.I()) {
                    e9.h(false);
                    return;
                }
                return;
            case 1:
                Integer num = (Integer) obj;
                C1689E e10 = this.f23129b;
                if (e10.I() && num.intValue() == 80) {
                    e10.l(false);
                    return;
                }
                return;
            case 2:
                q qVar = (q) obj;
                C1689E e11 = this.f23129b;
                if (e11.I()) {
                    boolean z9 = qVar.f2116a;
                    e11.m(false);
                    return;
                }
                return;
            default:
                L l5 = (L) obj;
                C1689E e12 = this.f23129b;
                if (e12.I()) {
                    boolean z10 = l5.f2078a;
                    e12.r(false);
                    return;
                }
                return;
        }
    }
}
