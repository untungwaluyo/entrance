package p1;

import java.util.Arrays;

public final class z {

    /* renamed from: a  reason: collision with root package name */
    public final h f22134a;

    /* renamed from: b  reason: collision with root package name */
    public final Throwable f22135b;

    public z(h hVar) {
        this.f22134a = hVar;
        this.f22135b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        h hVar = this.f22134a;
        if (hVar != null && hVar.equals(zVar.f22134a)) {
            return true;
        }
        Throwable th = this.f22135b;
        if (th == null || zVar.f22135b == null) {
            return false;
        }
        return th.toString().equals(th.toString());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f22134a, this.f22135b});
    }

    public z(Throwable th) {
        this.f22135b = th;
        this.f22134a = null;
    }
}
