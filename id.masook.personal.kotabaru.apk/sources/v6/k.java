package v6;

import H7.r;
import L7.d;
import M7.a;
import N7.j;
import U5.g;
import V7.p;
import androidx.lifecycle.F;
import com.bumptech.glide.c;
import f8.C0964u;
import f8.C0966w;
import m8.e;
import q8.C1660z;

public final class k extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public F f23723e;

    /* renamed from: f  reason: collision with root package name */
    public int f23724f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ o f23725g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ String f23726h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ String f23727i;
    public final /* synthetic */ String j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ String f23728k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ String f23729l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ C1660z f23730m;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(o oVar, String str, String str2, String str3, String str4, String str5, C1660z zVar, d dVar) {
        super(2, dVar);
        this.f23725g = oVar;
        this.f23726h = str;
        this.f23727i = str2;
        this.j = str3;
        this.f23728k = str4;
        this.f23729l = str5;
        this.f23730m = zVar;
    }

    public final d d(d dVar, Object obj) {
        return new k(this.f23725g, this.f23726h, this.f23727i, this.j, this.f23728k, this.f23729l, this.f23730m, dVar);
    }

    public final Object g(Object obj) {
        F f9;
        a aVar = a.f4149a;
        int i6 = this.f23724f;
        if (i6 == 0) {
            c.p(obj);
            o oVar = this.f23725g;
            F f10 = oVar.f23771l;
            this.f23723e = f10;
            this.f23724f = 1;
            U5.k kVar = oVar.f23762b;
            kVar.getClass();
            e eVar = f8.F.f16199a;
            obj = C0966w.z(m8.d.f20640c, new g(kVar, this.f23726h, this.f23727i, this.j, this.f23728k, this.f23729l, this.f23730m, (d) null), this);
            if (obj == aVar) {
                return aVar;
            }
            f9 = f10;
        } else if (i6 == 1) {
            f9 = this.f23723e;
            c.p(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f9.h(obj);
        return r.f2055a;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((k) d((d) obj2, (C0964u) obj)).g(r.f2055a);
    }
}
