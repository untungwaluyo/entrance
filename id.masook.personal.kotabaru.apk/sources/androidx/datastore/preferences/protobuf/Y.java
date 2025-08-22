package androidx.datastore.preferences.protobuf;

import com.google.android.gms.internal.measurement.K2;
import com.google.android.gms.internal.measurement.L2;
import com.google.protobuf.C0657b1;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

public final class Y implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7402a;

    /* renamed from: b  reason: collision with root package name */
    public int f7403b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f7404c;

    /* renamed from: d  reason: collision with root package name */
    public Iterator f7405d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ AbstractMap f7406e;

    public /* synthetic */ Y(AbstractMap abstractMap, int i6) {
        this.f7402a = i6;
        this.f7406e = abstractMap;
        this.f7403b = -1;
    }

    public Iterator a() {
        switch (this.f7402a) {
            case 0:
                if (this.f7405d == null) {
                    this.f7405d = ((W) this.f7406e).f7395b.entrySet().iterator();
                }
                return this.f7405d;
            default:
                if (this.f7405d == null) {
                    this.f7405d = ((C0657b1) this.f7406e).f14484c.entrySet().iterator();
                }
                return this.f7405d;
        }
    }

    public Iterator b() {
        if (this.f7405d == null) {
            this.f7405d = ((K2) this.f7406e).f13270c.entrySet().iterator();
        }
        return this.f7405d;
    }

    public final boolean hasNext() {
        switch (this.f7402a) {
            case 0:
                int i6 = this.f7403b + 1;
                W w7 = (W) this.f7406e;
                if (i6 < w7.f7394a.size()) {
                    return true;
                }
                if (w7.f7395b.isEmpty() || !a().hasNext()) {
                    return false;
                }
                return true;
            case 1:
                boolean z9 = true;
                int i9 = this.f7403b + 1;
                K2 k2 = (K2) this.f7406e;
                if (i9 >= k2.f13269b) {
                    if (k2.f13270c.isEmpty()) {
                        z9 = false;
                    } else if (!b().hasNext()) {
                        return false;
                    }
                }
                return z9;
            default:
                int i10 = this.f7403b + 1;
                C0657b1 b1Var = (C0657b1) this.f7406e;
                if (i10 < b1Var.f14483b.size()) {
                    return true;
                }
                if (b1Var.f14484c.isEmpty() || !a().hasNext()) {
                    return false;
                }
                return true;
        }
    }

    public final Object next() {
        switch (this.f7402a) {
            case 0:
                this.f7404c = true;
                int i6 = this.f7403b + 1;
                this.f7403b = i6;
                W w7 = (W) this.f7406e;
                if (i6 < w7.f7394a.size()) {
                    return (Map.Entry) w7.f7394a.get(this.f7403b);
                }
                return (Map.Entry) a().next();
            case 1:
                this.f7404c = true;
                int i9 = this.f7403b + 1;
                this.f7403b = i9;
                K2 k2 = (K2) this.f7406e;
                if (i9 < k2.f13269b) {
                    return (L2) k2.f13268a[i9];
                }
                return (Map.Entry) b().next();
            default:
                this.f7404c = true;
                int i10 = this.f7403b + 1;
                this.f7403b = i10;
                C0657b1 b1Var = (C0657b1) this.f7406e;
                if (i10 < b1Var.f14483b.size()) {
                    return (Map.Entry) b1Var.f14483b.get(this.f7403b);
                }
                return (Map.Entry) a().next();
        }
    }

    public final void remove() {
        AbstractMap abstractMap = this.f7406e;
        switch (this.f7402a) {
            case 0:
                if (this.f7404c) {
                    this.f7404c = false;
                    int i6 = W.f7393f;
                    W w7 = (W) abstractMap;
                    w7.b();
                    if (this.f7403b < w7.f7394a.size()) {
                        int i9 = this.f7403b;
                        this.f7403b = i9 - 1;
                        w7.h(i9);
                        return;
                    }
                    a().remove();
                    return;
                }
                throw new IllegalStateException("remove() was called before next()");
            case 1:
                if (this.f7404c) {
                    this.f7404c = false;
                    K2 k2 = (K2) abstractMap;
                    k2.f();
                    int i10 = this.f7403b;
                    if (i10 < k2.f13269b) {
                        this.f7403b = i10 - 1;
                        k2.d(i10);
                        return;
                    }
                    b().remove();
                    return;
                }
                throw new IllegalStateException("remove() was called before next()");
            default:
                if (this.f7404c) {
                    this.f7404c = false;
                    int i11 = C0657b1.f14481g;
                    C0657b1 b1Var = (C0657b1) abstractMap;
                    b1Var.b();
                    if (this.f7403b < b1Var.f14483b.size()) {
                        int i12 = this.f7403b;
                        this.f7403b = i12 - 1;
                        b1Var.g(i12);
                        return;
                    }
                    a().remove();
                    return;
                }
                throw new IllegalStateException("remove() was called before next()");
        }
    }

    public /* synthetic */ Y(K2 k2) {
        this.f7402a = 1;
        Objects.requireNonNull(k2);
        this.f7406e = k2;
        this.f7403b = -1;
    }
}
