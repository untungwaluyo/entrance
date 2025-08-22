package io.sentry;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: io.sentry.f  reason: case insensitive filesystem */
public final class C1202f implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public int f18949a;

    /* renamed from: b  reason: collision with root package name */
    public int f18950b = -1;

    /* renamed from: c  reason: collision with root package name */
    public boolean f18951c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C1206g f18952d;

    public C1202f(C1206g gVar) {
        this.f18952d = gVar;
        this.f18949a = gVar.f18954b;
        this.f18951c = gVar.f18956d;
    }

    public final boolean hasNext() {
        if (this.f18951c || this.f18949a != this.f18952d.f18955c) {
            return true;
        }
        return false;
    }

    public final Object next() {
        if (hasNext()) {
            int i6 = 0;
            this.f18951c = false;
            int i9 = this.f18949a;
            this.f18950b = i9;
            C1206g gVar = this.f18952d;
            int i10 = i9 + 1;
            if (i10 < gVar.f18957e) {
                i6 = i10;
            }
            this.f18949a = i6;
            return gVar.f18953a[i9];
        }
        throw new NoSuchElementException();
    }

    public final void remove() {
        int i6;
        int i9 = this.f18950b;
        if (i9 != -1) {
            C1206g gVar = this.f18952d;
            int i10 = gVar.f18954b;
            if (i9 == i10) {
                gVar.remove();
                this.f18950b = -1;
                return;
            }
            int i11 = i9 + 1;
            int i12 = gVar.f18957e;
            if (i10 >= i9 || i11 >= (i6 = gVar.f18955c)) {
                while (i11 != gVar.f18955c) {
                    if (i11 >= i12) {
                        Object[] objArr = gVar.f18953a;
                        objArr[i11 - 1] = objArr[0];
                    } else {
                        Object[] objArr2 = gVar.f18953a;
                        int i13 = i11 - 1;
                        if (i13 < 0) {
                            i13 = i12 - 1;
                        }
                        objArr2[i13] = objArr2[i11];
                        i11++;
                        if (i11 < i12) {
                        }
                    }
                    i11 = 0;
                }
            } else {
                Object[] objArr3 = gVar.f18953a;
                System.arraycopy(objArr3, i11, objArr3, i9, i6 - i11);
            }
            this.f18950b = -1;
            int i14 = gVar.f18955c - 1;
            if (i14 < 0) {
                i14 = i12 - 1;
            }
            gVar.f18955c = i14;
            gVar.f18953a[i14] = null;
            gVar.f18956d = false;
            int i15 = this.f18949a - 1;
            if (i15 < 0) {
                i15 = i12 - 1;
            }
            this.f18949a = i15;
            return;
        }
        throw new IllegalStateException();
    }
}
