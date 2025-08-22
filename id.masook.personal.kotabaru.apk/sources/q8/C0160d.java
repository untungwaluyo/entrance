package Q8;

/* renamed from: Q8.d  reason: case insensitive filesystem */
public final class C0160d extends C0164h {
    public final int d(q qVar, String str, int i6) {
        int i9;
        char charAt;
        int d9 = super.d(qVar, str, i6);
        if (d9 < 0 || d9 == (i9 = this.f4909b + i6)) {
            return d9;
        }
        if (this.f4910c && ((charAt = str.charAt(i6)) == '-' || charAt == '+')) {
            i9++;
        }
        if (d9 > i9) {
            return ~(i9 + 1);
        }
        if (d9 < i9) {
            return ~d9;
        }
        return d9;
    }
}
