package f8;

import V7.q;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.k;

/* renamed from: f8.o  reason: case insensitive filesystem */
public final class C0959o {

    /* renamed from: a  reason: collision with root package name */
    public final Object f16257a;

    /* renamed from: b  reason: collision with root package name */
    public final C0949e f16258b;

    /* renamed from: c  reason: collision with root package name */
    public final q f16259c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f16260d;

    /* renamed from: e  reason: collision with root package name */
    public final Throwable f16261e;

    public C0959o(Object obj, C0949e eVar, q qVar, Object obj2, Throwable th) {
        this.f16257a = obj;
        this.f16258b = eVar;
        this.f16259c = qVar;
        this.f16260d = obj2;
        this.f16261e = th;
    }

    public static C0959o a(C0959o oVar, C0949e eVar, CancellationException cancellationException, int i6) {
        Object obj = oVar.f16257a;
        if ((i6 & 2) != 0) {
            eVar = oVar.f16258b;
        }
        C0949e eVar2 = eVar;
        q qVar = oVar.f16259c;
        Object obj2 = oVar.f16260d;
        Throwable th = cancellationException;
        if ((i6 & 16) != 0) {
            th = oVar.f16261e;
        }
        oVar.getClass();
        return new C0959o(obj, eVar2, qVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0959o)) {
            return false;
        }
        C0959o oVar = (C0959o) obj;
        if (k.a(this.f16257a, oVar.f16257a) && k.a(this.f16258b, oVar.f16258b) && k.a(this.f16259c, oVar.f16259c) && k.a(this.f16260d, oVar.f16260d) && k.a(this.f16261e, oVar.f16261e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9;
        int i10;
        int i11;
        int i12 = 0;
        Object obj = this.f16257a;
        if (obj == null) {
            i6 = 0;
        } else {
            i6 = obj.hashCode();
        }
        int i13 = i6 * 31;
        C0949e eVar = this.f16258b;
        if (eVar == null) {
            i9 = 0;
        } else {
            i9 = eVar.hashCode();
        }
        int i14 = (i13 + i9) * 31;
        q qVar = this.f16259c;
        if (qVar == null) {
            i10 = 0;
        } else {
            i10 = qVar.hashCode();
        }
        int i15 = (i14 + i10) * 31;
        Object obj2 = this.f16260d;
        if (obj2 == null) {
            i11 = 0;
        } else {
            i11 = obj2.hashCode();
        }
        int i16 = (i15 + i11) * 31;
        Throwable th = this.f16261e;
        if (th != null) {
            i12 = th.hashCode();
        }
        return i16 + i12;
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f16257a + ", cancelHandler=" + this.f16258b + ", onCancellation=" + this.f16259c + ", idempotentResume=" + this.f16260d + ", cancelCause=" + this.f16261e + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0959o(Object obj, C0949e eVar, q qVar, CancellationException cancellationException, int i6) {
        this(obj, (i6 & 2) != 0 ? null : eVar, (i6 & 4) != 0 ? null : qVar, (Object) null, (Throwable) (i6 & 16) != 0 ? null : cancellationException);
    }
}
