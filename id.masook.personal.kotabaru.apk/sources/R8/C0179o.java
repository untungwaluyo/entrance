package R8;

import L7.d;
import M7.a;
import kotlin.jvm.internal.k;
import q8.C1642h;

/* renamed from: R8.o  reason: case insensitive filesystem */
public final class C0179o extends C0180p {

    /* renamed from: d  reason: collision with root package name */
    public final C0170f f5193d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f5194e;

    public C0179o(O o5, C1642h hVar, C0175k kVar, C0170f fVar, boolean z9) {
        super(o5, hVar, kVar);
        this.f5193d = fVar;
        this.f5194e = z9;
    }

    public final Object a(C0187x xVar, Object[] objArr) {
        C0168d dVar = (C0168d) this.f5193d.h(xVar);
        d dVar2 = objArr[objArr.length - 1];
        try {
            if (!this.f5194e) {
                return X.b(dVar, dVar2);
            }
            k.d(dVar, "null cannot be cast to non-null type retrofit2.Call<kotlin.Unit?>");
            return X.c(dVar, dVar2);
        } catch (LinkageError | ThreadDeath | VirtualMachineError e9) {
            throw e9;
        } catch (Throwable th) {
            X.r(th, dVar2);
            return a.f4149a;
        }
    }
}
