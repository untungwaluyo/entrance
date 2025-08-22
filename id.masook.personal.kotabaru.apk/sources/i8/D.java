package I8;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.k;

public abstract class D {

    /* renamed from: a  reason: collision with root package name */
    public static final C f2860a = new C(new byte[0], 0, 0, false);

    /* renamed from: b  reason: collision with root package name */
    public static final int f2861b;

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicReference[] f2862c;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f2861b = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i6 = 0; i6 < highestOneBit; i6++) {
            atomicReferenceArr[i6] = new AtomicReference();
        }
        f2862c = atomicReferenceArr;
    }

    public static final void a(C c9) {
        int i6;
        k.f(c9, "segment");
        if (c9.f2858f != null || c9.f2859g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        } else if (!c9.f2856d) {
            AtomicReference atomicReference = f2862c[(int) (Thread.currentThread().getId() & (((long) f2861b) - 1))];
            C c10 = f2860a;
            C c11 = (C) atomicReference.getAndSet(c10);
            if (c11 != c10) {
                if (c11 != null) {
                    i6 = c11.f2855c;
                } else {
                    i6 = 0;
                }
                if (i6 >= 65536) {
                    atomicReference.set(c11);
                    return;
                }
                c9.f2858f = c11;
                c9.f2854b = 0;
                c9.f2855c = i6 + 8192;
                atomicReference.set(c9);
            }
        }
    }

    public static final C b() {
        AtomicReference atomicReference = f2862c[(int) (Thread.currentThread().getId() & (((long) f2861b) - 1))];
        C c9 = f2860a;
        C c10 = (C) atomicReference.getAndSet(c9);
        if (c10 == c9) {
            return new C();
        }
        if (c10 == null) {
            atomicReference.set((Object) null);
            return new C();
        }
        atomicReference.set(c10.f2858f);
        c10.f2858f = null;
        c10.f2855c = 0;
        return c10;
    }
}
