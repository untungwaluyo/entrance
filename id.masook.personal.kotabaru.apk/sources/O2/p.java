package o2;

import java.util.Arrays;

public final class p extends C1486B {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f21235a;

    /* renamed from: b  reason: collision with root package name */
    public final byte[] f21236b;

    public p(byte[] bArr, byte[] bArr2) {
        this.f21235a = bArr;
        this.f21236b = bArr2;
    }

    public final boolean equals(Object obj) {
        byte[] bArr;
        byte[] bArr2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1486B)) {
            return false;
        }
        C1486B b9 = (C1486B) obj;
        boolean z9 = b9 instanceof p;
        if (z9) {
            bArr = ((p) b9).f21235a;
        } else {
            bArr = ((p) b9).f21235a;
        }
        if (Arrays.equals(this.f21235a, bArr)) {
            if (z9) {
                bArr2 = ((p) b9).f21236b;
            } else {
                bArr2 = ((p) b9).f21236b;
            }
            if (Arrays.equals(this.f21236b, bArr2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.f21235a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f21236b);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f21235a) + ", encryptedBlob=" + Arrays.toString(this.f21236b) + "}";
    }
}
