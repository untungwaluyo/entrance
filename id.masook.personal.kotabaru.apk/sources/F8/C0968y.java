package f8;

import g8.d;
import k8.o;
import k8.v;
import m8.e;

/* renamed from: f8.y  reason: case insensitive filesystem */
public abstract class C0968y {

    /* renamed from: a  reason: collision with root package name */
    public static final C0944A f16291a;

    static {
        String str;
        boolean z9;
        C0967x xVar;
        int i6 = v.f20310a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            z9 = Boolean.parseBoolean(str);
        } else {
            z9 = false;
        }
        if (!z9) {
            xVar = C0967x.j;
        } else {
            e eVar = F.f16199a;
            d dVar = o.f20302a;
            d dVar2 = dVar.f16801e;
            boolean z10 = dVar instanceof C0944A;
            xVar = dVar;
            if (!z10) {
                xVar = C0967x.j;
            }
        }
        f16291a = xVar;
    }
}
