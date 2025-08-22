package androidx.lifecycle;

import kotlin.jvm.internal.k;

/* renamed from: androidx.lifecycle.l  reason: case insensitive filesystem */
public final class C0313l {
    public static C0315n a(C0316o oVar) {
        k.f(oVar, "state");
        int ordinal = oVar.ordinal();
        if (ordinal == 1) {
            return C0315n.ON_CREATE;
        }
        if (ordinal == 2) {
            return C0315n.ON_START;
        }
        if (ordinal != 3) {
            return null;
        }
        return C0315n.ON_RESUME;
    }
}
