package s1;

import C1.b;
import android.graphics.PointF;
import io.sentry.internal.debugmeta.c;
import p1.F;
import u1.C1752b;

public final class p extends c {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ b f23173d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ c f23174e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C1752b f23175f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public p(b bVar, c cVar, C1752b bVar2) {
        super(2);
        this.f23173d = bVar;
        this.f23174e = cVar;
        this.f23175f = bVar2;
    }

    public final Object s(b bVar) {
        Object obj;
        float f9 = bVar.f529a;
        float f10 = bVar.f530b;
        String str = ((C1752b) bVar.f534f).f23420a;
        String str2 = ((C1752b) bVar.f535g).f23420a;
        float f11 = bVar.f531c;
        float f12 = bVar.f532d;
        float f13 = bVar.f533e;
        b bVar2 = this.f23173d;
        bVar2.f529a = f9;
        bVar2.f530b = f10;
        bVar2.f534f = str;
        bVar2.f535g = str2;
        bVar2.f531c = f11;
        bVar2.f532d = f12;
        bVar2.f533e = f13;
        String str3 = (String) ((F) this.f23174e.f18996c);
        if (bVar.f532d == 1.0f) {
            obj = bVar.f535g;
        } else {
            obj = bVar.f534f;
        }
        C1752b bVar3 = (C1752b) obj;
        String str4 = bVar3.f23421b;
        float f14 = bVar3.f23422c;
        int i6 = bVar3.f23423d;
        int i9 = bVar3.f23424e;
        float f15 = bVar3.f23425f;
        float f16 = bVar3.f23426g;
        int i10 = bVar3.f23427h;
        int i11 = bVar3.f23428i;
        float f17 = bVar3.j;
        boolean z9 = bVar3.f23429k;
        PointF pointF = bVar3.f23430l;
        PointF pointF2 = bVar3.f23431m;
        C1752b bVar4 = this.f23175f;
        bVar4.f23420a = str3;
        bVar4.f23421b = str4;
        bVar4.f23422c = f14;
        bVar4.f23423d = i6;
        bVar4.f23424e = i9;
        bVar4.f23425f = f15;
        bVar4.f23426g = f16;
        bVar4.f23427h = i10;
        bVar4.f23428i = i11;
        bVar4.j = f17;
        bVar4.f23429k = z9;
        bVar4.f23430l = pointF;
        bVar4.f23431m = pointF2;
        return bVar4;
    }
}
