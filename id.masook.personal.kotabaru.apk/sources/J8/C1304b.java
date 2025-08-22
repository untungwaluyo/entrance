package j8;

import H7.r;
import L7.d;
import java.util.Arrays;
import kotlin.jvm.internal.k;

/* renamed from: j8.b  reason: case insensitive filesystem */
public abstract class C1304b {

    /* renamed from: a  reason: collision with root package name */
    public C1306d[] f19733a;

    /* renamed from: b  reason: collision with root package name */
    public int f19734b;

    /* renamed from: c  reason: collision with root package name */
    public int f19735c;

    public final C1306d d() {
        C1306d dVar;
        synchronized (this) {
            try {
                C1306d[] dVarArr = this.f19733a;
                if (dVarArr == null) {
                    dVarArr = f();
                    this.f19733a = dVarArr;
                } else if (this.f19734b >= dVarArr.length) {
                    Object[] copyOf = Arrays.copyOf(dVarArr, dVarArr.length * 2);
                    k.e(copyOf, "copyOf(...)");
                    this.f19733a = (C1306d[]) copyOf;
                    dVarArr = (C1306d[]) copyOf;
                }
                int i6 = this.f19735c;
                do {
                    dVar = dVarArr[i6];
                    if (dVar == null) {
                        dVar = e();
                        dVarArr[i6] = dVar;
                    }
                    i6++;
                    if (i6 >= dVarArr.length) {
                        i6 = 0;
                    }
                } while (!dVar.a(this));
                this.f19735c = i6;
                this.f19734b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    public abstract C1306d e();

    public abstract C1306d[] f();

    public final void g(C1306d dVar) {
        int i6;
        d[] b9;
        synchronized (this) {
            try {
                int i9 = this.f19734b - 1;
                this.f19734b = i9;
                if (i9 == 0) {
                    this.f19735c = 0;
                }
                k.d(dVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                b9 = dVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (d dVar2 : b9) {
            if (dVar2 != null) {
                dVar2.h(r.f2055a);
            }
        }
    }
}
