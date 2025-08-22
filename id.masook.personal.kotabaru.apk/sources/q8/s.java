package Q8;

import A1.c;
import android.support.v4.media.session.h;

public abstract class s {

    /* renamed from: a  reason: collision with root package name */
    public static final double f4944a = Math.log(10.0d);

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ int f4945b = 0;

    public static void a(Appendable appendable, int i6, int i9) {
        int i10;
        if (i6 < 0) {
            appendable.append('-');
            if (i6 != Integer.MIN_VALUE) {
                i6 = -i6;
            } else {
                while (i9 > 10) {
                    appendable.append('0');
                    i9--;
                }
                appendable.append("2147483648");
                return;
            }
        }
        if (i6 < 10) {
            while (i9 > 1) {
                appendable.append('0');
                i9--;
            }
            appendable.append((char) (i6 + 48));
        } else if (i6 < 100) {
            while (i9 > 2) {
                appendable.append('0');
                i9--;
            }
            int i11 = ((i6 + 1) * 13421772) >> 27;
            appendable.append((char) (i11 + 48));
            appendable.append((char) (((i6 - (i11 << 3)) - (i11 << 1)) + 48));
        } else {
            if (i6 < 1000) {
                i10 = 3;
            } else if (i6 < 10000) {
                i10 = 4;
            } else {
                i10 = ((int) (Math.log((double) i6) / f4944a)) + 1;
            }
            while (i9 > i10) {
                appendable.append('0');
                i9--;
            }
            appendable.append(Integer.toString(i6));
        }
    }

    public static void b(Appendable appendable, int i6) {
        if (i6 < 0) {
            appendable.append('-');
            if (i6 != Integer.MIN_VALUE) {
                i6 = -i6;
            } else {
                appendable.append("2147483648");
                return;
            }
        }
        if (i6 < 10) {
            appendable.append((char) (i6 + 48));
        } else if (i6 < 100) {
            int i9 = ((i6 + 1) * 13421772) >> 27;
            appendable.append((char) (i9 + 48));
            appendable.append((char) (((i6 - (i9 << 3)) - (i9 << 1)) + 48));
        } else {
            appendable.append(Integer.toString(i6));
        }
    }

    public static String c(int i6, String str) {
        String str2;
        int i9 = i6 + 32;
        if (str.length() <= i6 + 35) {
            str2 = str;
        } else {
            str2 = str.substring(0, i9).concat("...");
        }
        if (i6 <= 0) {
            return "Invalid format: \"" + str2 + '\"';
        } else if (i6 >= str.length()) {
            return c.k("Invalid format: \"", str2, "\" is too short");
        } else {
            StringBuilder s3 = h.s("Invalid format: \"", str2, "\" is malformed at \"");
            s3.append(str2.substring(i6));
            s3.append('\"');
            return s3.toString();
        }
    }

    public static int d(int i6, String str) {
        int charAt = str.charAt(i6) - '0';
        return (str.charAt(i6 + 1) + ((charAt << 3) + (charAt << 1))) - 48;
    }
}
