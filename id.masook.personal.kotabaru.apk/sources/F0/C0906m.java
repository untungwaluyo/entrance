package f0;

import I8.y;
import V7.a;
import h0.C1019e;
import h0.C1020f;
import h0.C1023i;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.l;

/* renamed from: f0.m  reason: case insensitive filesystem */
public final class C0906m extends l implements a {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f16066h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ M f16067i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0906m(M m4, int i6) {
        super(0);
        this.f16066h = i6;
        this.f16067i = m4;
    }

    public final Object invoke() {
        switch (this.f16066h) {
            case 0:
                return ((C1023i) this.f16067i.j.getValue()).f16861c;
            default:
                C1020f fVar = this.f16067i.f15985a;
                String r7 = ((y) fVar.f16846d.getValue()).f2925a.r();
                synchronized (C1020f.f16842f) {
                    LinkedHashSet linkedHashSet = C1020f.f16841e;
                    if (!linkedHashSet.contains(r7)) {
                        linkedHashSet.add(r7);
                    } else {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + r7 + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                }
                return new C1023i(fVar.f16843a, (y) fVar.f16846d.getValue(), (W) fVar.f16844b.invoke((y) fVar.f16846d.getValue(), fVar.f16843a), new C1019e(fVar, 1));
        }
    }
}
