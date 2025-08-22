package p2;

import java.util.Arrays;
import m2.C1408c;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    public final C1408c f22168a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f22169b;

    public k(C1408c cVar, byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        } else if (bArr != null) {
            this.f22168a = cVar;
            this.f22169b = bArr;
        } else {
            throw new NullPointerException("bytes is null");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (!this.f22168a.equals(kVar.f22168a)) {
            return false;
        }
        return Arrays.equals(this.f22169b, kVar.f22169b);
    }

    public final int hashCode() {
        return ((this.f22168a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f22169b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f22168a + ", bytes=[...]}";
    }
}
