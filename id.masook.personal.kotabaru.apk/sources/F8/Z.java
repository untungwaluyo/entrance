package f8;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class Z extends e0 {

    /* renamed from: c  reason: collision with root package name */
    public final boolean f16222c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Z(X x) {
        super(true);
        C0956l lVar;
        C0956l lVar2;
        boolean z9 = true;
        N(x);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e0.f16240b;
        C0955k kVar = (C0955k) atomicReferenceFieldUpdater.get(this);
        if (kVar instanceof C0956l) {
            lVar = (C0956l) kVar;
        } else {
            lVar = null;
        }
        if (lVar != null) {
            e0 i6 = lVar.i();
            while (true) {
                if (!i6.I()) {
                    C0955k kVar2 = (C0955k) atomicReferenceFieldUpdater.get(i6);
                    if (kVar2 instanceof C0956l) {
                        lVar2 = (C0956l) kVar2;
                    } else {
                        lVar2 = null;
                    }
                    if (lVar2 == null) {
                        break;
                    }
                    i6 = lVar2.i();
                } else {
                    break;
                }
            }
        }
        z9 = false;
        this.f16222c = z9;
    }

    public final boolean I() {
        return this.f16222c;
    }

    public final boolean J() {
        return true;
    }
}
