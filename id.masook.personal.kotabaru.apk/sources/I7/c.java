package I7;

import W7.a;
import android.view.View;
import android.view.ViewGroup;
import c8.b;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.k;

public class c implements Iterator, a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2817a;

    /* renamed from: b  reason: collision with root package name */
    public int f2818b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f2819c;

    public /* synthetic */ c(Object obj, int i6) {
        this.f2817a = i6;
        this.f2819c = obj;
    }

    public final boolean hasNext() {
        Iterator it;
        switch (this.f2817a) {
            case 0:
                if (this.f2818b < ((f) this.f2819c).a()) {
                    return true;
                }
                return false;
            case 1:
                if (this.f2818b < ((ViewGroup) this.f2819c).getChildCount()) {
                    return true;
                }
                return false;
            case 2:
                break;
            default:
                if (this.f2818b < ((Object[]) this.f2819c).length) {
                    return true;
                }
                return false;
        }
        while (true) {
            int i6 = this.f2818b;
            it = (Iterator) this.f2819c;
            if (i6 > 0 && it.hasNext()) {
                it.next();
                this.f2818b--;
            }
        }
        return it.hasNext();
    }

    public final Object next() {
        Iterator it;
        switch (this.f2817a) {
            case 0:
                if (hasNext()) {
                    int i6 = this.f2818b;
                    this.f2818b = i6 + 1;
                    return ((f) this.f2819c).get(i6);
                }
                throw new NoSuchElementException();
            case 1:
                int i9 = this.f2818b;
                this.f2818b = i9 + 1;
                View childAt = ((ViewGroup) this.f2819c).getChildAt(i9);
                if (childAt != null) {
                    return childAt;
                }
                throw new IndexOutOfBoundsException();
            case 2:
                break;
            default:
                try {
                    int i10 = this.f2818b;
                    this.f2818b = i10 + 1;
                    return ((Object[]) this.f2819c)[i10];
                } catch (ArrayIndexOutOfBoundsException e9) {
                    this.f2818b--;
                    throw new NoSuchElementException(e9.getMessage());
                }
        }
        while (true) {
            int i11 = this.f2818b;
            it = (Iterator) this.f2819c;
            if (i11 > 0 && it.hasNext()) {
                it.next();
                this.f2818b--;
            }
        }
        return it.next();
    }

    public final void remove() {
        switch (this.f2817a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                int i6 = this.f2818b - 1;
                this.f2818b = i6;
                ((ViewGroup) this.f2819c).removeViewAt(i6);
                return;
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public c(Object[] objArr) {
        this.f2817a = 3;
        k.f(objArr, "array");
        this.f2819c = objArr;
    }

    public c(b bVar) {
        this.f2817a = 2;
        this.f2819c = bVar.f9182a.iterator();
        this.f2818b = bVar.f9183b;
    }
}
