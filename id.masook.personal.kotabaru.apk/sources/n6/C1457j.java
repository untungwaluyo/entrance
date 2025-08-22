package n6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import W5.l;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;

/* renamed from: n6.j  reason: case insensitive filesystem */
public final class C1457j extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f20891e;

    /* renamed from: f  reason: collision with root package name */
    public int f20892f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C1465r f20893g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f20894h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f20895i;
    public final /* synthetic */ String j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1457j(C1465r rVar, String str, String str2, String str3, d dVar) {
        super(2, dVar);
        this.f20893g = rVar;
        this.f20894h = str;
        this.f20895i = str2;
        this.j = str3;
    }

    public final d d(d dVar, Object obj) {
        return new C1457j(this.f20893g, this.f20894h, this.f20895i, this.j, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f20892f;
        if (i6 == 0) {
            c.p(obj);
            C1465r rVar = this.f20893g;
            F f10 = rVar.f20924d;
            this.f20891e = f10;
            this.f20892f = 1;
            l lVar = rVar.f20922b;
            lVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new W5.e(lVar, this.f20894h, this.f20895i, this.j, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f20891e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1457j) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
