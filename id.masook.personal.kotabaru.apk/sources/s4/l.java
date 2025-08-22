package S4;

import a5.C0263a;
import a5.b;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

public final class l extends B {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5293a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ B f5294b;

    public /* synthetic */ l(B b9, int i6) {
        this.f5293a = i6;
        this.f5294b = b9;
    }

    public final Object b(C0263a aVar) {
        switch (this.f5293a) {
            case 0:
                return new AtomicLong(((Number) this.f5294b.b(aVar)).longValue());
            default:
                ArrayList arrayList = new ArrayList();
                aVar.b();
                while (aVar.x()) {
                    arrayList.add(Long.valueOf(((Number) this.f5294b.b(aVar)).longValue()));
                }
                aVar.r();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i6 = 0; i6 < size; i6++) {
                    atomicLongArray.set(i6, ((Long) arrayList.get(i6)).longValue());
                }
                return atomicLongArray;
        }
    }

    public final void c(b bVar, Object obj) {
        switch (this.f5293a) {
            case 0:
                this.f5294b.c(bVar, Long.valueOf(((AtomicLong) obj).get()));
                return;
            default:
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                bVar.e();
                int length = atomicLongArray.length();
                for (int i6 = 0; i6 < length; i6++) {
                    this.f5294b.c(bVar, Long.valueOf(atomicLongArray.get(i6)));
                }
                bVar.p();
                return;
        }
    }
}
