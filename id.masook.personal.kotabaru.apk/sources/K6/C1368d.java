package k6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;

/* renamed from: k6.d  reason: case insensitive filesystem */
public final class C1368d extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f20240e;

    /* renamed from: f  reason: collision with root package name */
    public int f20241f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ C1370f f20242g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f20243h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f20244i;
    public final /* synthetic */ String j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ String f20245k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C1368d(C1370f fVar, String str, String str2, String str3, String str4, d dVar) {
        super(2, dVar);
        this.f20242g = fVar;
        this.f20243h = str;
        this.f20244i = str2;
        this.j = str3;
        this.f20245k = str4;
    }

    public final d d(d dVar, Object obj) {
        return new C1368d(this.f20242g, this.f20243h, this.f20244i, this.j, this.f20245k, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f20241f;
        if (i6 == 0) {
            c.p(obj);
            C1370f fVar = this.f20242g;
            F f10 = fVar.f20254f;
            this.f20240e = f10;
            this.f20241f = 1;
            P5.c cVar = fVar.f20250b;
            cVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new P5.a(cVar, this.f20243h, this.f20244i, this.j, this.f20245k, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f20240e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((C1368d) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
