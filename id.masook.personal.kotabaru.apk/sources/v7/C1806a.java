package v7;

import I7.n;
import K0.B;
import L7.d;
import L7.j;
import R0.c;
import V7.l;
import V7.p;
import a8.C0271a;
import android.net.Uri;
import android.os.Build;
import android.support.v4.media.session.h;
import android.util.Log;
import d8.s;
import f8.C0966w;
import io.sentry.A1;
import io.sentry.C1190c;
import io.sentry.ILogger;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.k;
import l1.C1393f;

/* renamed from: v7.a  reason: case insensitive filesystem */
public abstract class C1806a {
    public static void a(int i6) {
        if (2 > i6 || i6 >= 37) {
            StringBuilder r7 = h.r(i6, "radix ", " was not in valid range ");
            r7.append(new C0271a(2, 36, 1));
            throw new IllegalArgumentException(r7.toString());
        }
    }

    public static final int b(c cVar, String str) {
        k.f(cVar, "<this>");
        int c9 = c(cVar, str);
        if (c9 >= 0) {
            return c9;
        }
        int c10 = c(cVar, "`" + str + '`');
        if (c10 >= 0) {
            return c10;
        }
        int i6 = -1;
        if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
            int columnCount = cVar.getColumnCount();
            String concat = ".".concat(str);
            String str2 = "." + str + '`';
            int i9 = 0;
            while (true) {
                if (i9 >= columnCount) {
                    break;
                }
                String columnName = cVar.getColumnName(i9);
                if (columnName.length() < str.length() + 2 || (!s.v(columnName, concat, false) && (columnName.charAt(0) != '`' || !s.v(columnName, str2, false)))) {
                    i9++;
                }
            }
            i6 = i9;
        }
        return i6;
    }

    public static final int c(c cVar, String str) {
        k.f(cVar, "<this>");
        k.f(str, "name");
        int columnCount = cVar.getColumnCount();
        for (int i6 = 0; i6 < columnCount; i6++) {
            if (str.equals(cVar.getColumnName(i6))) {
                return i6;
            }
        }
        return -1;
    }

    public static void d(Object obj, String str, String str2) {
        if (Log.isLoggable(h(str), 3)) {
            String.format(str2, new Object[]{obj});
        }
    }

    public static C1190c e(C1190c cVar, Boolean bool, Double d9, Double d10) {
        if (cVar == null) {
            cVar = new C1190c();
        }
        if (cVar.f18850d == null) {
            Double d11 = cVar.f18849c;
            if (d11 != null) {
                d9 = d11;
            }
            Double b9 = C1393f.b(bool, d10, d9);
            if (cVar.f18851e) {
                cVar.f18850d = b9;
            }
        }
        return cVar;
    }

    public static final boolean f(char c9, char c10, boolean z9) {
        if (c9 == c10) {
            return true;
        }
        if (!z9) {
            return false;
        }
        char upperCase = Character.toUpperCase(c9);
        char upperCase2 = Character.toUpperCase(c10);
        if (upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)) {
            return true;
        }
        return false;
    }

    public static final int g(c cVar, String str) {
        k.f(cVar, "stmt");
        int b9 = b(cVar, str);
        if (b9 >= 0) {
            return b9;
        }
        int columnCount = cVar.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i6 = 0; i6 < columnCount; i6++) {
            arrayList.add(cVar.getColumnName(i6));
        }
        String b02 = n.b0(arrayList, (String) null, (String) null, (String) null, (l) null, 63);
        throw new IllegalArgumentException("Column '" + str + "' does not exist. Available columns: [" + b02 + ']');
    }

    public static String h(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return "TRuntime.".concat(str);
        }
        String concat = "TRuntime.".concat(str);
        if (concat.length() > 23) {
            return concat.substring(0, 23);
        }
        return concat;
    }

    public static boolean i(Uri uri) {
        if (uri == null || !"content".equals(uri.getScheme()) || !"media".equals(uri.getAuthority())) {
            return false;
        }
        return true;
    }

    public static final boolean j(char c9) {
        if (Character.isWhitespace(c9) || Character.isSpaceChar(c9)) {
            return true;
        }
        return false;
    }

    public static final byte[] k(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        byte[] bArr = new byte[8192];
        int read = inputStream.read(bArr);
        while (read >= 0) {
            byteArrayOutputStream.write(bArr, 0, read);
            read = inputStream.read(bArr);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        k.e(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static final Object l(p pVar) {
        Thread.interrupted();
        return C0966w.u(j.f3822a, new B(pVar, (d) null));
    }

    public static void m(A1 a12, V2.n nVar, ILogger iLogger) {
        if (a12.f17963a != null) {
            nVar.p("event_id");
            nVar.E(iLogger, a12.f17963a);
        }
        nVar.p("contexts");
        nVar.E(iLogger, a12.f17964b);
        if (a12.f17965c != null) {
            nVar.p("sdk");
            nVar.E(iLogger, a12.f17965c);
        }
        if (a12.f17966d != null) {
            nVar.p("request");
            nVar.E(iLogger, a12.f17966d);
        }
        AbstractMap abstractMap = a12.f17967e;
        if (abstractMap != null && !abstractMap.isEmpty()) {
            nVar.p("tags");
            nVar.E(iLogger, a12.f17967e);
        }
        if (a12.f17968f != null) {
            nVar.p("release");
            nVar.H(a12.f17968f);
        }
        if (a12.f17969g != null) {
            nVar.p("environment");
            nVar.H(a12.f17969g);
        }
        if (a12.f17970h != null) {
            nVar.p("platform");
            nVar.H(a12.f17970h);
        }
        if (a12.f17971i != null) {
            nVar.p("user");
            nVar.E(iLogger, a12.f17971i);
        }
        if (a12.f17972k != null) {
            nVar.p("server_name");
            nVar.H(a12.f17972k);
        }
        if (a12.f17973l != null) {
            nVar.p("dist");
            nVar.H(a12.f17973l);
        }
        List list = a12.f17974m;
        if (list != null && !list.isEmpty()) {
            nVar.p("breadcrumbs");
            nVar.E(iLogger, a12.f17974m);
        }
        if (a12.f17975n != null) {
            nVar.p("debug_meta");
            nVar.E(iLogger, a12.f17975n);
        }
        AbstractMap abstractMap2 = a12.f17976o;
        if (abstractMap2 != null && !abstractMap2.isEmpty()) {
            nVar.p("extra");
            nVar.E(iLogger, a12.f17976o);
        }
    }

    public static int o(int i6) {
        int[] iArr = {1, 2, 3};
        int i9 = 0;
        while (i9 < 3) {
            int i10 = iArr[i9];
            int i11 = i10 - 1;
            if (i10 == 0) {
                throw null;
            } else if (i11 == i6) {
                return i10;
            } else {
                i9++;
            }
        }
        return 1;
    }

    public static String p(String str, Object... objArr) {
        int length;
        int length2;
        int indexOf;
        String str2;
        int i6 = 0;
        int i9 = 0;
        while (true) {
            length = objArr.length;
            if (i9 >= length) {
                break;
            }
            Object obj = objArr[i9];
            if (obj == null) {
                str2 = "null";
            } else {
                try {
                    str2 = obj.toString();
                } catch (Exception e9) {
                    String name = obj.getClass().getName();
                    String hexString = Integer.toHexString(System.identityHashCode(obj));
                    StringBuilder sb = new StringBuilder(name.length() + 1 + String.valueOf(hexString).length());
                    sb.append(name);
                    sb.append("@");
                    sb.append(hexString);
                    String sb2 = sb.toString();
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(sb2), e9);
                    String name2 = e9.getClass().getName();
                    StringBuilder sb3 = new StringBuilder(name2.length() + sb2.length() + 8 + 1);
                    sb3.append("<");
                    sb3.append(sb2);
                    sb3.append(" threw ");
                    sb3.append(name2);
                    sb3.append(">");
                    str2 = sb3.toString();
                }
            }
            objArr[i9] = str2;
            i9++;
        }
        StringBuilder sb4 = new StringBuilder(str.length() + (length * 16));
        int i10 = 0;
        while (true) {
            length2 = objArr.length;
            if (i6 >= length2 || (indexOf = str.indexOf("%s", i10)) == -1) {
                sb4.append(str, i10, str.length());
            } else {
                sb4.append(str, i10, indexOf);
                sb4.append(objArr[i6]);
                int i11 = i6 + 1;
                i10 = indexOf + 2;
                i6 = i11;
            }
        }
        sb4.append(str, i10, str.length());
        if (i6 < length2) {
            sb4.append(" [");
            sb4.append(objArr[i6]);
            for (int i12 = i6 + 1; i12 < objArr.length; i12++) {
                sb4.append(", ");
                sb4.append(objArr[i12]);
            }
            sb4.append(']');
        }
        return sb4.toString();
    }

    public abstract void n(byte[] bArr, int i6, int i9);
}
