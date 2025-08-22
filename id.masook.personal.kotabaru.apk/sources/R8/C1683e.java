package r8;

import I7.m;
import I8.G;
import Y1.e;
import com.facebook.stetho.server.http.HttpHeaders;
import d8.C0857a;
import d8.l;
import d8.s;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.k;
import q8.C1619C;
import q8.C1628L;
import q8.C1654t;
import q8.C1656v;
import x8.C1848d;

/* renamed from: r8.e  reason: case insensitive filesystem */
public abstract class C1683e {

    /* renamed from: a  reason: collision with root package name */
    public static final TimeZone f22887a;

    /* renamed from: b  reason: collision with root package name */
    public static final String f22888b;

    static {
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        k.c(timeZone);
        f22887a = timeZone;
        String T7 = l.T(C1619C.class.getName(), "okhttp3.");
        if (s.v(T7, "Client", false)) {
            T7 = T7.substring(0, T7.length() - 6);
            k.e(T7, "substring(...)");
        }
        f22888b = T7;
    }

    public static final boolean a(C1656v vVar, C1656v vVar2) {
        k.f(vVar, "<this>");
        k.f(vVar2, "other");
        if (!k.a(vVar.f22626d, vVar2.f22626d) || vVar.f22627e != vVar2.f22627e || !k.a(vVar.f22623a, vVar2.f22623a)) {
            return false;
        }
        return true;
    }

    public static final int b(TimeUnit timeUnit) {
        k.f(timeUnit, "unit");
        long millis = timeUnit.toMillis(30);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException("timeout".concat(" too large").toString());
        } else if (millis != 0) {
            return (int) millis;
        } else {
            throw new IllegalArgumentException("timeout".concat(" too small").toString());
        }
    }

    public static final void c(Socket socket) {
        k.f(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e9) {
            throw e9;
        } catch (RuntimeException e10) {
            if (!k.a(e10.getMessage(), "bio == null")) {
                throw e10;
            }
        } catch (Exception unused) {
        }
    }

    public static final boolean d(G g5, TimeUnit timeUnit) {
        k.f(timeUnit, "timeUnit");
        try {
            return h(g5, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static final String e(String str, Object... objArr) {
        k.f(str, "format");
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
    }

    public static final long f(C1628L l5) {
        String a3 = l5.f22483f.a(HttpHeaders.CONTENT_LENGTH);
        if (a3 == null) {
            return -1;
        }
        byte[] bArr = C1681c.f22883a;
        try {
            return Long.parseLong(a3);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static final Charset g(I8.k kVar, Charset charset) {
        Charset charset2;
        k.f(kVar, "<this>");
        k.f(charset, "default");
        int X2 = kVar.X(C1681c.f22884b);
        if (X2 == -1) {
            return charset;
        }
        if (X2 == 0) {
            return C0857a.f15772a;
        }
        if (X2 == 1) {
            return C0857a.f15773b;
        }
        if (X2 == 2) {
            Charset charset3 = C0857a.f15772a;
            charset2 = C0857a.f15775d;
            if (charset2 == null) {
                charset2 = Charset.forName("UTF-32LE");
                k.e(charset2, "forName(...)");
                C0857a.f15775d = charset2;
            }
        } else if (X2 == 3) {
            return C0857a.f15774c;
        } else {
            if (X2 == 4) {
                Charset charset4 = C0857a.f15772a;
                charset2 = C0857a.f15776e;
                if (charset2 == null) {
                    charset2 = Charset.forName("UTF-32BE");
                    k.e(charset2, "forName(...)");
                    C0857a.f15776e = charset2;
                }
            } else {
                throw new AssertionError();
            }
        }
        return charset2;
    }

    /* JADX WARNING: type inference failed for: r12v6, types: [I8.i, java.lang.Object] */
    public static final boolean h(G g5, int i6, TimeUnit timeUnit) {
        long j;
        k.f(timeUnit, "timeUnit");
        long nanoTime = System.nanoTime();
        if (g5.G().e()) {
            j = g5.G().c() - nanoTime;
        } else {
            j = Long.MAX_VALUE;
        }
        g5.G().d(Math.min(j, timeUnit.toNanos((long) i6)) + nanoTime);
        try {
            ? obj = new Object();
            while (g5.h(obj, 8192) != -1) {
                obj.b();
            }
            if (j == Long.MAX_VALUE) {
                g5.G().a();
            } else {
                g5.G().d(nanoTime + j);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (j == Long.MAX_VALUE) {
                g5.G().a();
            } else {
                g5.G().d(nanoTime + j);
            }
            return false;
        } catch (Throwable th) {
            if (j == Long.MAX_VALUE) {
                g5.G().a();
            } else {
                g5.G().d(nanoTime + j);
            }
            throw th;
        }
    }

    public static final C1654t i(List list) {
        e eVar = new e(2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1848d dVar = (C1848d) it.next();
            eVar.c(dVar.f24219a.r(), dVar.f24220b.r());
        }
        return eVar.e();
    }

    public static final String j(C1656v vVar, boolean z9) {
        int i6;
        k.f(vVar, "<this>");
        String str = vVar.f22626d;
        if (l.D(str, ":", false)) {
            str = "[" + str + ']';
        }
        int i9 = vVar.f22627e;
        if (!z9) {
            String str2 = vVar.f22623a;
            k.f(str2, "scheme");
            if (str2.equals("http")) {
                i6 = 80;
            } else if (str2.equals("https")) {
                i6 = 443;
            } else {
                i6 = -1;
            }
            if (i9 == i6) {
                return str;
            }
        }
        return str + ':' + i9;
    }

    public static final List k(List list) {
        k.f(list, "<this>");
        if (list.isEmpty()) {
            return I7.s.f2836a;
        }
        if (list.size() == 1) {
            List singletonList = Collections.singletonList(list.get(0));
            k.e(singletonList, "singletonList(...)");
            return singletonList;
        }
        Object[] array = list.toArray();
        k.e(array, "toArray(...)");
        List unmodifiableList = Collections.unmodifiableList(m.V(array));
        k.e(unmodifiableList, "unmodifiableList(...)");
        return unmodifiableList;
    }

    public static final List l(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return I7.s.f2836a;
        }
        if (objArr.length == 1) {
            List singletonList = Collections.singletonList(objArr[0]);
            k.e(singletonList, "singletonList(...)");
            return singletonList;
        }
        List unmodifiableList = Collections.unmodifiableList(m.V((Object[]) objArr.clone()));
        k.e(unmodifiableList, "unmodifiableList(...)");
        return unmodifiableList;
    }
}
