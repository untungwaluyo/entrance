package U;

import kotlin.jvm.internal.k;
import z.C1893b;

public class c {

    /* renamed from: a  reason: collision with root package name */
    public final Object[] f5514a;

    /* renamed from: b  reason: collision with root package name */
    public int f5515b;

    public c(int i6) {
        if (i6 > 0) {
            this.f5514a = new Object[i6];
            return;
        }
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    public Object a() {
        int i6 = this.f5515b;
        if (i6 <= 0) {
            return null;
        }
        int i9 = i6 - 1;
        Object[] objArr = this.f5514a;
        Object obj = objArr[i9];
        k.d(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i9] = null;
        this.f5515b--;
        return obj;
    }

    public void b(C1893b bVar) {
        int i6 = this.f5515b;
        Object[] objArr = this.f5514a;
        if (i6 < objArr.length) {
            objArr[i6] = bVar;
            this.f5515b = i6 + 1;
        }
    }

    public boolean c(Object obj) {
        Object[] objArr;
        boolean z9;
        k.f(obj, "instance");
        int i6 = this.f5515b;
        int i9 = 0;
        while (true) {
            objArr = this.f5514a;
            if (i9 >= i6) {
                z9 = false;
                break;
            } else if (objArr[i9] == obj) {
                z9 = true;
                break;
            } else {
                i9++;
            }
        }
        if (!z9) {
            int i10 = this.f5515b;
            if (i10 >= objArr.length) {
                return false;
            }
            objArr[i10] = obj;
            this.f5515b = i10 + 1;
            return true;
        }
        throw new IllegalStateException("Already in the pool!");
    }

    public c() {
        this.f5514a = new Object[256];
    }
}
