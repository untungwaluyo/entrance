package b4;

import A1.c;
import Q2.e;
import kotlin.jvm.internal.j;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final p f8869a;

    /* renamed from: b  reason: collision with root package name */
    public final int f8870b;

    /* renamed from: c  reason: collision with root package name */
    public final int f8871c;

    public h(int i6, int i9, Class cls) {
        this(p.a(cls), i6, i9);
    }

    public static h a(p pVar) {
        return new h(pVar, 1, 0);
    }

    public static h b(Class cls) {
        return new h(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f8869a.equals(hVar.f8869a) && this.f8870b == hVar.f8870b && this.f8871c == hVar.f8871c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f8869a.hashCode() ^ 1000003) * 1000003) ^ this.f8870b) * 1000003) ^ this.f8871c;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f8869a);
        sb.append(", type=");
        int i6 = this.f8870b;
        if (i6 == 1) {
            str = "required";
        } else if (i6 == 0) {
            str = "optional";
        } else {
            str = "set";
        }
        sb.append(str);
        sb.append(", injection=");
        int i9 = this.f8871c;
        if (i9 == 0) {
            str2 = "direct";
        } else if (i9 == 1) {
            str2 = "provider";
        } else if (i9 == 2) {
            str2 = "deferred";
        } else {
            throw new AssertionError(j.e(i9, "Unsupported injection: "));
        }
        return c.n(sb, str2, "}");
    }

    public h(p pVar, int i6, int i9) {
        e.d(pVar, "Null dependency anInterface.");
        this.f8869a = pVar;
        this.f8870b = i6;
        this.f8871c = i9;
    }
}
