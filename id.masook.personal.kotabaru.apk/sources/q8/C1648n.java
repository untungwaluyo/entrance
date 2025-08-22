package q8;

import V7.q;
import b3.C0388s;
import h0.C1015a;
import io.sentry.C1261v1;
import kotlin.jvm.internal.k;
import t8.C1745c;
import u8.C1780a;
import u8.r;

/* renamed from: q8.n  reason: case insensitive filesystem */
public final /* synthetic */ class C1648n implements q {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1745c f22574a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f22575b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f22576c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f22577d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f22578e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f22579f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f22580g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ C1015a f22581h;

    public /* synthetic */ C1648n(C1745c cVar, int i6, int i9, int i10, int i11, boolean z9, boolean z10, C1015a aVar) {
        this.f22574a = cVar;
        this.f22575b = i6;
        this.f22576c = i9;
        this.f22577d = i10;
        this.f22578e = i11;
        this.f22579f = z9;
        this.f22580g = z10;
        this.f22581h = aVar;
    }

    public final Object a(Object obj, Object obj2, Object obj3) {
        u8.q qVar = (u8.q) obj;
        C1635a aVar = (C1635a) obj2;
        C1780a aVar2 = (C1780a) obj3;
        k.f(qVar, "pool");
        k.f(aVar, "address");
        k.f(aVar2, "user");
        C1745c cVar = this.f22574a;
        C1015a aVar3 = this.f22581h;
        int i6 = this.f22575b;
        int i9 = this.f22576c;
        int i10 = this.f22577d;
        int i11 = this.f22578e;
        boolean z9 = this.f22579f;
        boolean z10 = this.f22580g;
        return new C0388s(new C1261v1((Object) new r(cVar, qVar, i6, i9, i10, i11, z9, z10, aVar, aVar3, aVar2)), cVar);
    }
}
