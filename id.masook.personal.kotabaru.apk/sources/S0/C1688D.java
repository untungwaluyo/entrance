package s0;

import java.util.ArrayList;

/* renamed from: s0.D  reason: case insensitive filesystem */
public final class C1688D implements C1687C {

    /* renamed from: a  reason: collision with root package name */
    public final int f22893a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1689E f22894b;

    public C1688D(C1689E e9, int i6) {
        this.f22894b = e9;
        this.f22893a = i6;
    }

    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        C1689E e9 = this.f22894b;
        C1709q qVar = e9.f22929w;
        int i6 = this.f22893a;
        if (qVar == null || i6 >= 0 || !qVar.m().O(-1, 0)) {
            return e9.P(arrayList, arrayList2, i6, 1);
        }
        return false;
    }
}
