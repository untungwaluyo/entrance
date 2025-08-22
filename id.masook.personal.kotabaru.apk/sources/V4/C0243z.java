package V4;

import S4.B;
import S4.C;
import S4.n;
import S4.q;
import S4.s;
import U4.h;
import Z4.a;
import a5.C0263a;
import a5.b;
import h6.C1059n;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.k;

/* renamed from: V4.z  reason: case insensitive filesystem */
public final class C0243z extends C0241x {

    /* renamed from: a  reason: collision with root package name */
    public final C1059n f6091a;

    /* renamed from: b  reason: collision with root package name */
    public final n f6092b;

    /* renamed from: c  reason: collision with root package name */
    public final a f6093c;

    /* renamed from: d  reason: collision with root package name */
    public final C f6094d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f6095e;

    /* renamed from: f  reason: collision with root package name */
    public volatile B f6096f;

    public C0243z(C1059n nVar, n nVar2, a aVar, C c9, boolean z9) {
        this.f6091a = nVar;
        this.f6092b = nVar2;
        this.f6093c = aVar;
        this.f6094d = c9;
        this.f6095e = z9;
    }

    public final Object b(C0263a aVar) {
        String a3;
        C1059n nVar = this.f6091a;
        if (nVar == null) {
            return e().b(aVar);
        }
        q i6 = h.i(aVar);
        Integer num = null;
        if (this.f6095e) {
            i6.getClass();
            if (i6 instanceof s) {
                return null;
            }
        }
        Type type = this.f6093c.f6648b;
        nVar.getClass();
        if (!(i6 == null || (a3 = i6.a()) == null)) {
            num = Integer.valueOf(a3.length());
        }
        k.c(num);
        int intValue = num.intValue();
        SimpleDateFormat simpleDateFormat = nVar.f17137a;
        if (intValue > 10) {
            simpleDateFormat.applyPattern("yyyy-MM-dd HH:mm:ss");
        } else {
            simpleDateFormat.applyPattern("yyyy-MM-dd");
        }
        Date parse = simpleDateFormat.parse(i6.a());
        k.e(parse, "parse(...)");
        return parse;
    }

    public final void c(b bVar, Object obj) {
        e().c(bVar, obj);
    }

    public final B d() {
        return e();
    }

    public final B e() {
        B b9 = this.f6096f;
        if (b9 != null) {
            return b9;
        }
        B d9 = this.f6092b.d(this.f6094d, this.f6093c);
        this.f6096f = d9;
        return d9;
    }
}
