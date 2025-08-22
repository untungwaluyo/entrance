package e7;

import B7.b;
import H7.r;
import V7.a;
import androidx.datastore.preferences.protobuf.i0;
import b8.C0420h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import n7.C1467a;
import o7.e;

/* renamed from: e7.b  reason: case insensitive filesystem */
public final class C0878b extends l implements a {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f15889h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ e f15890i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0878b(e eVar, int i6) {
        super(0);
        this.f15889h = i6;
        this.f15890i = eVar;
    }

    public final Object invoke() {
        switch (this.f15889h) {
            case 0:
                e eVar = this.f15890i;
                e eVar2 = eVar.f15897b;
                C0420h hVar = e.f15894f[0];
                q7.e eVar3 = (q7.e) eVar.f15898c.getValue();
                k.g(eVar2, "receiver$0");
                k.g(eVar3, "orientationSensor");
                b bVar = eVar.f15896a;
                k.g(bVar, "mainThreadErrorCallback");
                if (!eVar2.f21349c.P()) {
                    try {
                        i0.y(eVar2, eVar3);
                        eVar3.f22375a = new b(eVar2, 0);
                        eVar3.f22377c.enable();
                    } catch (C1467a e9) {
                        bVar.invoke(e9);
                    }
                    return r.f2055a;
                }
                throw new IllegalStateException("Camera has already started!");
            default:
                e eVar4 = this.f15890i;
                e eVar5 = eVar4.f15897b;
                C0420h hVar2 = e.f15894f[0];
                q7.e eVar6 = (q7.e) eVar4.f15898c.getValue();
                k.g(eVar5, "receiver$0");
                k.g(eVar6, "orientationSensor");
                eVar6.f22377c.disable();
                O2.a.k(eVar5, eVar5.c());
                return r.f2055a;
        }
    }
}
