package k4;

import java.util.Arrays;

public final class H extends s0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f19926a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f19927b;

    public H(String str, byte[] bArr) {
        this.f19926a = str;
        this.f19927b = bArr;
    }

    public final boolean equals(Object obj) {
        H h5;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        if (this.f19926a.equals(((H) s0Var).f19926a)) {
            if (s0Var instanceof H) {
                h5 = (H) s0Var;
            } else {
                h5 = (H) s0Var;
            }
            if (Arrays.equals(this.f19927b, h5.f19927b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f19926a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f19927b);
    }

    public final String toString() {
        return "File{filename=" + this.f19926a + ", contents=" + Arrays.toString(this.f19927b) + "}";
    }
}
