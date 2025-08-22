package H2;

import I2.D;
import V2.g;
import V2.x;
import android.os.Looper;
import b3.C;
import b4.n;
import d4.C0845a;
import java.util.ArrayList;
import n0.C1438h;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public volatile Object f1921a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Object f1922b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f1923c;

    public i(Looper looper, g gVar, String str) {
        this.f1923c = new m(looper);
        this.f1921a = gVar;
        D.d(str);
        this.f1922b = new g(gVar, str);
    }

    public i(g gVar) {
        this.f1923c = x.f5958a;
        this.f1921a = gVar;
        D.d("GetCurrentLocation");
        this.f1922b = new g(gVar, "GetCurrentLocation");
    }

    public i(n nVar) {
        Object obj = new Object();
        C c9 = new C(21);
        this.f1922b = obj;
        this.f1923c = new ArrayList();
        this.f1921a = c9;
        nVar.a(new C0845a(this));
    }

    public i(C1438h hVar) {
        this.f1923c = hVar;
    }
}
