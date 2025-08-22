package m6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import S5.e;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;

/* renamed from: m6.h  reason: case insensitive filesystem */
public final class C1422h extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f20582e;

    /* renamed from: f  reason: collision with root package name */
    public int f20583f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ j f20584g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f20585h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f20586i;
    public final /* synthetic */ String j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ String f20587k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1422h(j jVar, String str, String str2, String str3, String str4, d dVar) {
        super(2, dVar);
        this.f20584g = jVar;
        this.f20585h = str;
        this.f20586i = str2;
        this.j = str3;
        this.f20587k = str4;
    }

    public final d d(d dVar, Object obj) {
        return new C1422h(this.f20584g, this.f20585h, this.f20586i, this.j, this.f20587k, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f20583f;
        if (i6 == 0) {
            c.p(obj);
            j jVar = this.f20584g;
            F f10 = jVar.f20600k;
            this.f20582e = f10;
            this.f20583f = 1;
            e eVar = jVar.f20592b;
            eVar.getClass();
            m8.e eVar2 = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new S5.c(eVar, this.f20585h, this.f20586i, this.j, this.f20587k, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f20582e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1422h) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
