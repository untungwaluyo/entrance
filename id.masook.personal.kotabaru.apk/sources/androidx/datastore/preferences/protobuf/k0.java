package androidx.datastore.preferences.protobuf;

public abstract class k0 {

    /* renamed from: a  reason: collision with root package name */
    public static final i0 f7462a;

    static {
        i0 i0Var;
        if (!h0.f7442e || !h0.f7441d || C0279c.a()) {
            i0Var = new i0(0);
        } else {
            i0Var = new i0(1);
        }
        f7462a = i0Var;
    }

    public static int a(String str) {
        int length = str.length();
        int i6 = 0;
        int i9 = 0;
        while (i9 < length && str.charAt(i9) < 128) {
            i9++;
        }
        int i10 = length;
        while (true) {
            if (i9 >= length) {
                break;
            }
            char charAt = str.charAt(i9);
            if (charAt < 2048) {
                i10 += (127 - charAt) >>> 31;
                i9++;
            } else {
                int length2 = str.length();
                while (i9 < length2) {
                    char charAt2 = str.charAt(i9);
                    if (charAt2 < 2048) {
                        i6 += (127 - charAt2) >>> 31;
                    } else {
                        i6 += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(str, i9) >= 65536) {
                                i9++;
                            } else {
                                throw new j0(i9, length2);
                            }
                        }
                    }
                    i9++;
                }
                i10 += i6;
            }
        }
        if (i10 >= length) {
            return i10;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i10) + 4294967296L));
    }
}
