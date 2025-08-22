package p2;

import android.util.Base64;
import g6.V;
import java.util.Arrays;
import m2.C1409d;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final String f22165a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f22166b;

    /* renamed from: c  reason: collision with root package name */
    public final C1409d f22167c;

    public i(String str, byte[] bArr, C1409d dVar) {
        this.f22165a = str;
        this.f22166b = bArr;
        this.f22167c = dVar;
    }

    public static V a() {
        V v9 = new V(11, false);
        v9.f16484d = C1409d.f20550a;
        return v9;
    }

    public final i b(C1409d dVar) {
        V a3 = a();
        a3.c0(this.f22165a);
        if (dVar != null) {
            a3.f16484d = dVar;
            a3.f16483c = this.f22166b;
            return a3.K();
        }
        throw new NullPointerException("Null priority");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (!this.f22165a.equals(iVar.f22165a) || !Arrays.equals(this.f22166b, iVar.f22166b) || !this.f22167c.equals(iVar.f22167c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((this.f22165a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f22166b)) * 1000003) ^ this.f22167c.hashCode();
    }

    public final String toString() {
        String str;
        byte[] bArr = this.f22166b;
        if (bArr == null) {
            str = "";
        } else {
            str = Base64.encodeToString(bArr, 2);
        }
        return "TransportContext(" + this.f22165a + ", " + this.f22167c + ", " + str + ")";
    }
}
