package q2;

import G7.a;
import android.content.Context;
import r2.C1670b;
import w2.C1825a;
import w2.h;
import w2.j;

/* renamed from: q2.g  reason: case insensitive filesystem */
public final class C1610g implements C1670b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f22334a;

    /* renamed from: b  reason: collision with root package name */
    public final C1670b f22335b;

    /* renamed from: c  reason: collision with root package name */
    public final a f22336c;

    public /* synthetic */ C1610g(C1670b bVar, a aVar, int i6) {
        this.f22334a = i6;
        this.f22335b = bVar;
        this.f22336c = aVar;
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, y2.a] */
    /* JADX WARNING: type inference failed for: r3v0, types: [java.lang.Object, y2.a] */
    public final Object get() {
        switch (this.f22334a) {
            case 0:
                return new C1609f((Context) ((C1608e) this.f22335b).f22330b, (C1607d) ((C1608e) this.f22336c).get());
            default:
                return new h(new Object(), new Object(), C1825a.f23884f, (j) ((C1608e) this.f22335b).get(), this.f22336c);
        }
    }
}
