package V4;

import a5.C0263a;
import a5.b;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerArray;

public class B extends S4.B {
    public final Object b(C0263a aVar) {
        ArrayList arrayList = new ArrayList();
        aVar.b();
        while (aVar.x()) {
            try {
                arrayList.add(Integer.valueOf(aVar.r0()));
            } catch (NumberFormatException e9) {
                throw new RuntimeException(e9);
            }
        }
        aVar.r();
        int size = arrayList.size();
        AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
        for (int i6 = 0; i6 < size; i6++) {
            atomicIntegerArray.set(i6, ((Integer) arrayList.get(i6)).intValue());
        }
        return atomicIntegerArray;
    }

    public final void c(b bVar, Object obj) {
        AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
        bVar.e();
        int length = atomicIntegerArray.length();
        for (int i6 = 0; i6 < length; i6++) {
            bVar.r0((long) atomicIntegerArray.get(i6));
        }
        bVar.p();
    }
}
