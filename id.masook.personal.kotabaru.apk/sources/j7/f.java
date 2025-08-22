package J7;

import V.C0192b;
import android.os.Build;
import android.view.View;
import androidx.core.view.ViewCompat;
import b3.C0334A;
import java.nio.ByteBuffer;
import java.util.ConcurrentModificationException;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    public int f3200a;

    /* renamed from: b  reason: collision with root package name */
    public int f3201b;

    /* renamed from: c  reason: collision with root package name */
    public int f3202c;

    /* renamed from: d  reason: collision with root package name */
    public Object f3203d;

    public f() {
        if (C0334A.f8000u == null) {
            C0334A.f8000u = new C0334A(26);
        }
    }

    public int a(int i6) {
        if (i6 < this.f3202c) {
            return ((ByteBuffer) this.f3203d).getShort(this.f3201b + i6);
        }
        return 0;
    }

    public void b() {
        if (((g) this.f3203d).f3212h != this.f3202c) {
            throw new ConcurrentModificationException();
        }
    }

    public abstract Object c(View view);

    public abstract void d(View view, Object obj);

    public void e() {
        while (true) {
            int i6 = this.f3200a;
            g gVar = (g) this.f3203d;
            if (i6 < gVar.f3210f && gVar.f3207c[i6] < 0) {
                this.f3200a = i6 + 1;
            } else {
                return;
            }
        }
    }

    public void f(View view, Object obj) {
        Object obj2;
        if (Build.VERSION.SDK_INT >= this.f3201b) {
            d(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.f3201b) {
            obj2 = c(view);
        } else {
            obj2 = view.getTag(this.f3200a);
            if (!((Class) this.f3203d).isInstance(obj2)) {
                obj2 = null;
            }
        }
        if (g(obj2, obj)) {
            C0192b g5 = ViewCompat.g(view);
            if (g5 == null) {
                g5 = new C0192b();
            }
            ViewCompat.b0(view, g5);
            view.setTag(this.f3200a, obj);
            ViewCompat.M(view, this.f3202c);
        }
    }

    public abstract boolean g(Object obj, Object obj2);

    public boolean hasNext() {
        if (this.f3200a < ((g) this.f3203d).f3210f) {
            return true;
        }
        return false;
    }

    public void remove() {
        b();
        if (this.f3201b != -1) {
            g gVar = (g) this.f3203d;
            gVar.c();
            gVar.l(this.f3201b);
            this.f3201b = -1;
            this.f3202c = gVar.f3212h;
            return;
        }
        throw new IllegalStateException("Call next() before removing element from the iterator.");
    }
}
