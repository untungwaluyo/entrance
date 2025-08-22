package i8;

import f8.C0952h;
import f8.H;
import kotlin.jvm.internal.k;

/* renamed from: i8.z  reason: case insensitive filesystem */
public final class C1155z implements H {

    /* renamed from: a  reason: collision with root package name */
    public final C1123B f17564a;

    /* renamed from: b  reason: collision with root package name */
    public final long f17565b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f17566c;

    /* renamed from: d  reason: collision with root package name */
    public final C0952h f17567d;

    public C1155z(C1123B b9, long j, Object obj, C0952h hVar) {
        this.f17564a = b9;
        this.f17565b = j;
        this.f17566c = obj;
        this.f17567d = hVar;
    }

    public final void dispose() {
        C1123B b9 = this.f17564a;
        synchronized (b9) {
            if (this.f17565b >= b9.n()) {
                Object[] objArr = b9.f17459e;
                k.c(objArr);
                long j = this.f17565b;
                if (objArr[((int) j) & (objArr.length - 1)] == this) {
                    C1124C.b(objArr, j, C1124C.f17464a);
                    b9.i();
                }
            }
        }
    }
}
