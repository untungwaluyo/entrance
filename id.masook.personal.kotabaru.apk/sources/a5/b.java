package a5;

import S4.i;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

public class b implements Closeable, Flushable {

    /* renamed from: l  reason: collision with root package name */
    public static final Pattern f6711l = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: m  reason: collision with root package name */
    public static final String[] f6712m = new String[128];

    /* renamed from: n  reason: collision with root package name */
    public static final String[] f6713n;

    /* renamed from: a  reason: collision with root package name */
    public final Writer f6714a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f6715b;

    /* renamed from: c  reason: collision with root package name */
    public int f6716c = 0;

    /* renamed from: d  reason: collision with root package name */
    public i f6717d;

    /* renamed from: e  reason: collision with root package name */
    public String f6718e;

    /* renamed from: f  reason: collision with root package name */
    public String f6719f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f6720g;

    /* renamed from: h  reason: collision with root package name */
    public int f6721h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f6722i;
    public String j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f6723k;

    static {
        for (int i6 = 0; i6 <= 31; i6++) {
            f6712m[i6] = String.format("\\u%04x", new Object[]{Integer.valueOf(i6)});
        }
        String[] strArr = f6712m;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f6713n = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public b(Writer writer) {
        int[] iArr = new int[32];
        this.f6715b = iArr;
        if (iArr.length == 0) {
            this.f6715b = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.f6715b;
        int i6 = this.f6716c;
        this.f6716c = i6 + 1;
        iArr2[i6] = 6;
        this.f6721h = 2;
        this.f6723k = true;
        Objects.requireNonNull(writer, "out == null");
        this.f6714a = writer;
        y(i.f5288d);
    }

    public final void b() {
        int x = x();
        if (x != 1) {
            Writer writer = this.f6714a;
            if (x == 2) {
                writer.append(this.f6719f);
                u();
            } else if (x != 4) {
                if (x != 6) {
                    if (x != 7) {
                        throw new IllegalStateException("Nesting problem.");
                    } else if (this.f6721h != 1) {
                        throw new IllegalStateException("JSON must have only one top-level value.");
                    }
                }
                this.f6715b[this.f6716c - 1] = 7;
            } else {
                writer.append(this.f6718e);
                this.f6715b[this.f6716c - 1] = 5;
            }
        } else {
            this.f6715b[this.f6716c - 1] = 2;
            u();
        }
    }

    public void close() {
        this.f6714a.close();
        int i6 = this.f6716c;
        if (i6 > 1 || (i6 == 1 && this.f6715b[i6 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f6716c = 0;
    }

    public void e() {
        v0();
        b();
        int i6 = this.f6716c;
        int[] iArr = this.f6715b;
        if (i6 == iArr.length) {
            this.f6715b = Arrays.copyOf(iArr, i6 * 2);
        }
        int[] iArr2 = this.f6715b;
        int i9 = this.f6716c;
        this.f6716c = i9 + 1;
        iArr2[i9] = 1;
        this.f6714a.write(91);
    }

    public void flush() {
        if (this.f6716c != 0) {
            this.f6714a.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public void n() {
        v0();
        b();
        int i6 = this.f6716c;
        int[] iArr = this.f6715b;
        if (i6 == iArr.length) {
            this.f6715b = Arrays.copyOf(iArr, i6 * 2);
        }
        int[] iArr2 = this.f6715b;
        int i9 = this.f6716c;
        this.f6716c = i9 + 1;
        iArr2[i9] = 3;
        this.f6714a.write(123);
    }

    public final void n0(int i6) {
        if (i6 != 0) {
            this.f6721h = i6;
            return;
        }
        throw null;
    }

    public final void o(int i6, int i9, char c9) {
        int x = x();
        if (x != i9 && x != i6) {
            throw new IllegalStateException("Nesting problem.");
        } else if (this.j == null) {
            this.f6716c--;
            if (x == i9) {
                u();
            }
            this.f6714a.write(c9);
        } else {
            throw new IllegalStateException("Dangling name: " + this.j);
        }
    }

    public void p() {
        o(1, 2, ']');
    }

    public final void p0(String str) {
        String[] strArr;
        String str2;
        if (this.f6722i) {
            strArr = f6713n;
        } else {
            strArr = f6712m;
        }
        Writer writer = this.f6714a;
        writer.write(34);
        int length = str.length();
        int i6 = 0;
        for (int i9 = 0; i9 < length; i9++) {
            char charAt = str.charAt(i9);
            if (charAt < 128) {
                str2 = strArr[charAt];
                if (str2 == null) {
                }
            } else if (charAt == 8232) {
                str2 = "\\u2028";
            } else if (charAt == 8233) {
                str2 = "\\u2029";
            }
            if (i6 < i9) {
                writer.write(str, i6, i9 - i6);
            }
            writer.write(str2);
            i6 = i9 + 1;
        }
        if (i6 < length) {
            writer.write(str, i6, length - i6);
        }
        writer.write(34);
    }

    public void q0(double d9) {
        v0();
        if (this.f6721h == 1 || (!Double.isNaN(d9) && !Double.isInfinite(d9))) {
            b();
            this.f6714a.append(Double.toString(d9));
            return;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d9);
    }

    public void r() {
        o(3, 5, '}');
    }

    public void r0(long j5) {
        v0();
        b();
        this.f6714a.write(Long.toString(j5));
    }

    public void s0(Number number) {
        if (number == null) {
            w();
            return;
        }
        v0();
        String obj = number.toString();
        Class<?> cls = number.getClass();
        if (!(cls == Integer.class || cls == Long.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class)) {
            if (obj.equals("-Infinity") || obj.equals("Infinity") || obj.equals("NaN")) {
                if (this.f6721h != 1) {
                    throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(obj));
                }
            } else if (!(cls == Float.class || cls == Double.class || f6711l.matcher(obj).matches())) {
                throw new IllegalArgumentException("String created by " + cls + " is not a valid JSON number: " + obj);
            }
        }
        b();
        this.f6714a.append(obj);
    }

    public void t(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.j == null) {
            int x = x();
            if (x == 3 || x == 5) {
                this.j = str;
                return;
            }
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        throw new IllegalStateException("Already wrote a name, expecting a value.");
    }

    public void t0(String str) {
        if (str == null) {
            w();
            return;
        }
        v0();
        b();
        p0(str);
    }

    public final void u() {
        if (!this.f6720g) {
            String str = this.f6717d.f5289a;
            Writer writer = this.f6714a;
            writer.write(str);
            int i6 = this.f6716c;
            for (int i9 = 1; i9 < i6; i9++) {
                writer.write(this.f6717d.f5290b);
            }
        }
    }

    public void u0(boolean z9) {
        String str;
        v0();
        b();
        if (z9) {
            str = "true";
        } else {
            str = "false";
        }
        this.f6714a.write(str);
    }

    public final void v0() {
        if (this.j != null) {
            int x = x();
            if (x == 5) {
                this.f6714a.write(this.f6719f);
            } else if (x != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            u();
            this.f6715b[this.f6716c - 1] = 4;
            p0(this.j);
            this.j = null;
        }
    }

    public b w() {
        if (this.j != null) {
            if (this.f6723k) {
                v0();
            } else {
                this.j = null;
                return this;
            }
        }
        b();
        this.f6714a.write("null");
        return this;
    }

    public final int x() {
        int i6 = this.f6716c;
        if (i6 != 0) {
            return this.f6715b[i6 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void y(i iVar) {
        boolean z9;
        Objects.requireNonNull(iVar);
        this.f6717d = iVar;
        this.f6719f = ",";
        if (iVar.f5291c) {
            this.f6718e = ": ";
            if (iVar.f5289a.isEmpty()) {
                this.f6719f = ", ";
            }
        } else {
            this.f6718e = ":";
        }
        if (!this.f6717d.f5289a.isEmpty() || !this.f6717d.f5290b.isEmpty()) {
            z9 = false;
        } else {
            z9 = true;
        }
        this.f6720g = z9;
    }
}
