package r8;

import I7.c;
import I8.B;
import I8.l;
import I8.x;
import I8.y;
import com.google.android.gms.internal.measurement.A1;
import io.sentry.hints.i;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;
import s8.f;

/* renamed from: r8.c  reason: case insensitive filesystem */
public abstract class C1681c {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f22883a = new byte[0];

    /* renamed from: b  reason: collision with root package name */
    public static final x f22884b = A1.t(i.t("efbbbf"), i.t("feff"), i.t("fffe0000"), i.t("fffe"), i.t("0000feff"));

    static {
        l lVar = l.f2894d;
    }

    public static final void a(long j, long j5, long j9) {
        if ((j5 | j9) < 0 || j5 > j || j - j5 < j9) {
            throw new ArrayIndexOutOfBoundsException("length=" + j + ", offset=" + j5 + ", count=" + j5);
        }
    }

    public static final void b(Closeable closeable) {
        k.f(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e9) {
            throw e9;
        } catch (Exception unused) {
        }
    }

    public static final void c(f fVar, y yVar) {
        k.f(fVar, "<this>");
        try {
            Iterator it = ((ArrayList) fVar.r(yVar)).iterator();
            IOException iOException = null;
            while (it.hasNext()) {
                y yVar2 = (y) it.next();
                try {
                    if (fVar.e(yVar2).f470c) {
                        c(fVar, yVar2);
                    }
                    fVar.c(yVar2);
                } catch (IOException e9) {
                    if (iOException == null) {
                        iOException = e9;
                    }
                }
            }
            if (iOException != null) {
                throw iOException;
            }
        } catch (FileNotFoundException unused) {
        }
    }

    public static final void d(f fVar, y yVar) {
        k.f(fVar, "<this>");
        k.f(yVar, "path");
        try {
            fVar.c(yVar);
        } catch (FileNotFoundException unused) {
        }
    }

    public static final int e(int i6, int i9, String str, String str2) {
        k.f(str, "<this>");
        while (i6 < i9) {
            if (d8.l.E(str2, str.charAt(i6))) {
                return i6;
            }
            i6++;
        }
        return i9;
    }

    public static final int f(String str, int i6, int i9, char c9) {
        k.f(str, "<this>");
        while (i6 < i9) {
            if (str.charAt(i6) == c9) {
                return i6;
            }
            i6++;
        }
        return i9;
    }

    public static final boolean g(Comparator comparator, String[] strArr, String[] strArr2) {
        k.f(strArr, "<this>");
        if (!(strArr.length == 0 || strArr2 == null || strArr2.length == 0)) {
            for (String str : strArr) {
                c d9 = w.d(strArr2);
                while (d9.hasNext()) {
                    if (comparator.compare(str, (String) d9.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final int h(String str) {
        int length = str.length();
        for (int i6 = 0; i6 < length; i6++) {
            char charAt = str.charAt(i6);
            if (k.i(charAt, 31) <= 0 || k.i(charAt, 127) >= 0) {
                return i6;
            }
        }
        return -1;
    }

    public static final int i(String str, int i6, int i9) {
        k.f(str, "<this>");
        while (i6 < i9) {
            char charAt = str.charAt(i6);
            if (charAt != 9 && charAt != 10 && charAt != 12 && charAt != 13 && charAt != ' ') {
                return i6;
            }
            i6++;
        }
        return i9;
    }

    public static final int j(String str, int i6, int i9) {
        k.f(str, "<this>");
        int i10 = i9 - 1;
        if (i6 <= i10) {
            while (true) {
                char charAt = str.charAt(i10);
                if (charAt == 9 || charAt == 10 || charAt == 12 || charAt == 13 || charAt == ' ') {
                    if (i10 == i6) {
                        break;
                    }
                    i10--;
                } else {
                    return i10 + 1;
                }
            }
        }
        return i6;
    }

    public static final String[] k(Comparator comparator, String[] strArr, String[] strArr2) {
        k.f(strArr, "<this>");
        k.f(strArr2, "other");
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                } else if (comparator.compare(str, strArr2[i6]) == 0) {
                    arrayList.add(str);
                    break;
                } else {
                    i6++;
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean l(String str) {
        k.f(str, "name");
        if (str.equalsIgnoreCase("Authorization") || str.equalsIgnoreCase("Cookie") || str.equalsIgnoreCase("Proxy-Authorization") || str.equalsIgnoreCase("Set-Cookie")) {
            return true;
        }
        return false;
    }

    public static final int m(char c9) {
        if ('0' <= c9 && c9 < ':') {
            return c9 - '0';
        }
        if ('a' <= c9 && c9 < 'g') {
            return c9 - 'W';
        }
        if ('A' > c9 || c9 >= 'G') {
            return -1;
        }
        return c9 - '7';
    }

    public static final int n(B b9) {
        k.f(b9, "<this>");
        return (b9.e() & 255) | ((b9.e() & 255) << 16) | ((b9.e() & 255) << 8);
    }

    public static final int o(int i6, String str) {
        if (str == null) {
            return i6;
        }
        try {
            long parseLong = Long.parseLong(str);
            if (parseLong > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (parseLong < 0) {
                return 0;
            }
            return (int) parseLong;
        } catch (NumberFormatException unused) {
            return i6;
        }
    }

    public static final String p(String str, int i6, int i9) {
        int i10 = i(str, i6, i9);
        String substring = str.substring(i10, j(str, i10, i9));
        k.e(substring, "substring(...)");
        return substring;
    }
}
