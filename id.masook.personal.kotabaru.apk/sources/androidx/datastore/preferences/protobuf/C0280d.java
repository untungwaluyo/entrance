package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.measurement.Y1;
import com.google.protobuf.C0689n;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: androidx.datastore.preferences.protobuf.d  reason: case insensitive filesystem */
public final class C0280d implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7418a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f7419b;

    /* renamed from: c  reason: collision with root package name */
    public final int f7420c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f7421d;

    public C0280d(Y1 y12) {
        this.f7421d = y12;
        this.f7419b = 0;
        this.f7420c = y12.c();
    }

    public final boolean hasNext() {
        switch (this.f7418a) {
            case 0:
                if (this.f7419b < this.f7420c) {
                    return true;
                }
                return false;
            case 1:
                if (this.f7419b < this.f7420c) {
                    return true;
                }
                return false;
            default:
                if (this.f7419b < this.f7420c) {
                    return true;
                }
                return false;
        }
    }

    public final Object next() {
        switch (this.f7418a) {
            case 0:
                int i6 = this.f7419b;
                if (i6 < this.f7420c) {
                    this.f7419b = i6 + 1;
                    return Byte.valueOf(((C0283g) this.f7421d).h(i6));
                }
                throw new NoSuchElementException();
            case 1:
                int i9 = this.f7419b;
                if (i9 < this.f7420c) {
                    this.f7419b = i9 + 1;
                    return Byte.valueOf(((Y1) this.f7421d).b(i9));
                }
                throw new NoSuchElementException();
            default:
                int i10 = this.f7419b;
                if (i10 < this.f7420c) {
                    this.f7419b = i10 + 1;
                    return Byte.valueOf(((C0689n) this.f7421d).g(i10));
                }
                throw new NoSuchElementException();
        }
    }

    public final void remove() {
        switch (this.f7418a) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public C0280d(C0689n nVar) {
        this.f7421d = nVar;
        this.f7419b = 0;
        this.f7420c = nVar.size();
    }

    public C0280d(C0283g gVar) {
        this.f7421d = gVar;
        this.f7419b = 0;
        this.f7420c = gVar.size();
    }
}
