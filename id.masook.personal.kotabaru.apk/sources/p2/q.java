package p2;

import G7.a;
import android.content.Context;
import q2.C1608e;
import r2.C1670b;
import u2.b;
import u2.c;
import v2.C1786a;
import v2.C1788c;
import v2.C1793h;
import v2.C1794i;
import v2.C1795j;
import v2.C1796k;
import w2.d;

public final class q implements C1670b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f22181a;

    /* renamed from: b  reason: collision with root package name */
    public final C1670b f22182b;

    /* renamed from: c  reason: collision with root package name */
    public final a f22183c;

    /* renamed from: d  reason: collision with root package name */
    public final C1670b f22184d;

    public /* synthetic */ q(C1670b bVar, a aVar, C1670b bVar2, int i6) {
        this.f22181a = i6;
        this.f22182b = bVar;
        this.f22183c = aVar;
        this.f22184d = bVar2;
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [java.lang.Object, y2.a] */
    /* JADX WARNING: type inference failed for: r6v0, types: [java.lang.Object, y2.a] */
    public final Object get() {
        switch (this.f22181a) {
            case 0:
                return new p(new Object(), new Object(), (c) ((b) this.f22182b).get(), (C1793h) ((C1794i) this.f22183c).get(), (C1795j) ((C1796k) this.f22184d).get());
            default:
                return new C1788c((Context) ((C1608e) this.f22182b).f22330b, (d) this.f22183c.get(), (C1786a) ((m) this.f22184d).get());
        }
    }
}
