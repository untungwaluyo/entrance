package H2;

import G2.b;
import I2.D;
import io.sentry.internal.debugmeta.c;
import java.util.Arrays;

/* renamed from: H2.b  reason: case insensitive filesystem */
public final class C0029b {

    /* renamed from: a  reason: collision with root package name */
    public final int f1892a;

    /* renamed from: b  reason: collision with root package name */
    public final c f1893b;

    /* renamed from: c  reason: collision with root package name */
    public final b f1894c;

    /* renamed from: d  reason: collision with root package name */
    public final String f1895d;

    public C0029b(c cVar, b bVar, String str) {
        this.f1893b = cVar;
        this.f1894c = bVar;
        this.f1895d = str;
        this.f1892a = Arrays.hashCode(new Object[]{cVar, bVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0029b)) {
            return false;
        }
        C0029b bVar = (C0029b) obj;
        if (!D.j(this.f1893b, bVar.f1893b) || !D.j(this.f1894c, bVar.f1894c) || !D.j(this.f1895d, bVar.f1895d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f1892a;
    }
}
