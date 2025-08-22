package androidx.lifecycle;

import android.support.v4.media.session.h;
import android.support.v4.media.session.i;
import com.google.android.gms.internal.measurement.A1;
import kotlin.jvm.internal.d;
import s0.C1692H;
import w0.c;
import y0.C1863a;

public class P implements Z {

    /* renamed from: b  reason: collision with root package name */
    public static P f7578b;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f7579a;

    public /* synthetic */ P(int i6) {
        this.f7579a = i6;
    }

    public X a(Class cls) {
        switch (this.f7579a) {
            case 0:
                throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
            case 1:
                return i.n(cls);
            case 2:
                return new C1692H(true);
            default:
                return new C1863a();
        }
    }

    public final X b(d dVar, c cVar) {
        switch (this.f7579a) {
            case 0:
                return new T();
            case 1:
                return c(A1.k(dVar), cVar);
            case 2:
                return h.a(this, dVar, cVar);
            default:
                return h.a(this, dVar, cVar);
        }
    }

    public X c(Class cls, c cVar) {
        switch (this.f7579a) {
            case 0:
                a(cls);
                throw null;
            case 1:
                return a(cls);
            case 2:
                return a(cls);
            default:
                return a(cls);
        }
    }
}
