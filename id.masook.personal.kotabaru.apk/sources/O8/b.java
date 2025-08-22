package O8;

import Q8.s;
import java.io.IOException;

public abstract class b implements Comparable {
    public abstract long a();

    public final int compareTo(Object obj) {
        int i6 = (a() > ((b) obj).a() ? 1 : (a() == ((b) obj).a() ? 0 : -1));
        if (i6 < 0) {
            return -1;
        }
        if (i6 > 0) {
            return 1;
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof b) && a() == ((b) obj).a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long a3 = a();
        return (int) (a3 ^ (a3 >>> 32));
    }

    public final String toString() {
        boolean z9;
        int i6;
        long a3 = a();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("PT");
        if (a3 < 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        int i9 = s.f4945b;
        int i10 = (int) a3;
        if (((long) i10) == a3) {
            try {
                s.b(stringBuffer, i10);
            } catch (IOException unused) {
            }
        } else {
            stringBuffer.append(Long.toString(a3));
        }
        while (true) {
            int length = stringBuffer.length();
            if (z9) {
                i6 = 7;
            } else {
                i6 = 6;
            }
            int i11 = 3;
            if (length >= i6) {
                break;
            }
            if (!z9) {
                i11 = 2;
            }
            stringBuffer.insert(i11, "0");
        }
        if ((a3 / 1000) * 1000 == a3) {
            stringBuffer.setLength(stringBuffer.length() - 3);
        } else {
            stringBuffer.insert(stringBuffer.length() - 3, ".");
        }
        stringBuffer.append('S');
        return stringBuffer.toString();
    }
}
