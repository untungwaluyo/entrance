package com.facetec.sdk;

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

public class gr implements Closeable, Flushable {

    /* renamed from: a  reason: collision with root package name */
    private static final Pattern f11738a = Pattern.compile("-?(?:0|[1-9][0-9]*)(?:\\.[0-9]+)?(?:[eE][-+]?[0-9]+)?");

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f11739b;

    /* renamed from: c  reason: collision with root package name */
    private static final String[] f11740c = new String[128];

    /* renamed from: d  reason: collision with root package name */
    private final Writer f11741d;

    /* renamed from: e  reason: collision with root package name */
    private int[] f11742e = new int[32];

    /* renamed from: f  reason: collision with root package name */
    private boolean f11743f;

    /* renamed from: g  reason: collision with root package name */
    private int f11744g = 0;

    /* renamed from: h  reason: collision with root package name */
    private String f11745h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f11746i;
    private String j;

    /* renamed from: k  reason: collision with root package name */
    private String f11747k;

    /* renamed from: o  reason: collision with root package name */
    private boolean f11748o;

    static {
        for (int i6 = 0; i6 <= 31; i6++) {
            f11740c[i6] = String.format("\\u%04x", new Object[]{Integer.valueOf(i6)});
        }
        String[] strArr = f11740c;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        f11739b = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public gr(Writer writer) {
        b(6);
        this.j = ":";
        this.f11748o = true;
        Objects.requireNonNull(writer, "out == null");
        this.f11741d = writer;
    }

    private void j() {
        if (this.f11747k != null) {
            m();
            a(this.f11747k);
            this.f11747k = null;
        }
    }

    private void k() {
        int c9 = c();
        if (c9 == 1) {
            d(2);
            o();
        } else if (c9 == 2) {
            this.f11741d.append(',');
            o();
        } else if (c9 != 4) {
            if (c9 != 6) {
                if (c9 != 7) {
                    throw new IllegalStateException("Nesting problem.");
                } else if (!this.f11746i) {
                    throw new IllegalStateException("JSON must have only one top-level value.");
                }
            }
            d(7);
        } else {
            this.f11741d.append(this.j);
            d(5);
        }
    }

    private void m() {
        int c9 = c();
        if (c9 == 5) {
            this.f11741d.write(44);
        } else if (c9 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        o();
        d(4);
    }

    private void o() {
        if (this.f11745h != null) {
            this.f11741d.write(10);
            int i6 = this.f11744g;
            for (int i9 = 1; i9 < i6; i9++) {
                this.f11741d.write(this.f11745h);
            }
        }
    }

    public gr a() {
        return e(1, 2, ']');
    }

    public final void b(boolean z9) {
        this.f11748o = z9;
    }

    public final void c(String str) {
        if (str.length() == 0) {
            this.f11745h = null;
            this.j = ":";
            return;
        }
        this.f11745h = str;
        this.j = ": ";
    }

    public void close() {
        this.f11741d.close();
        int i6 = this.f11744g;
        if (i6 > 1 || (i6 == 1 && this.f11742e[i6 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f11744g = 0;
    }

    public gr d() {
        j();
        return d(3, '{');
    }

    public final void e(boolean z9) {
        this.f11746i = z9;
    }

    public gr f() {
        if (this.f11747k != null) {
            if (this.f11748o) {
                j();
            } else {
                this.f11747k = null;
                return this;
            }
        }
        k();
        this.f11741d.write("null");
        return this;
    }

    public void flush() {
        if (this.f11744g != 0) {
            this.f11741d.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final boolean g() {
        return this.f11748o;
    }

    public final boolean h() {
        return this.f11743f;
    }

    public final boolean i() {
        return this.f11746i;
    }

    private void a(String str) {
        String str2;
        String[] strArr = this.f11743f ? f11739b : f11740c;
        this.f11741d.write(34);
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
                this.f11741d.write(str, i6, i9 - i6);
            }
            this.f11741d.write(str2);
            i6 = i9 + 1;
        }
        if (i6 < length) {
            this.f11741d.write(str, i6, length - i6);
        }
        this.f11741d.write(34);
    }

    public gr b() {
        return e(3, 5, '}');
    }

    public gr e() {
        j();
        return d(1, '[');
    }

    private void b(int i6) {
        int i9 = this.f11744g;
        int[] iArr = this.f11742e;
        if (i9 == iArr.length) {
            this.f11742e = Arrays.copyOf(iArr, i9 << 1);
        }
        int[] iArr2 = this.f11742e;
        int i10 = this.f11744g;
        this.f11744g = i10 + 1;
        iArr2[i10] = i6;
    }

    private gr d(int i6, char c9) {
        k();
        b(i6);
        this.f11741d.write(c9);
        return this;
    }

    private gr e(int i6, int i9, char c9) {
        int c10 = c();
        if (c10 != i9 && c10 != i6) {
            throw new IllegalStateException("Nesting problem.");
        } else if (this.f11747k == null) {
            this.f11744g--;
            if (c10 == i9) {
                o();
            }
            this.f11741d.write(c9);
            return this;
        } else {
            StringBuilder sb = new StringBuilder("Dangling name: ");
            sb.append(this.f11747k);
            throw new IllegalStateException(sb.toString());
        }
    }

    private void d(int i6) {
        this.f11742e[this.f11744g - 1] = i6;
    }

    public gr b(String str) {
        if (str == null) {
            return f();
        }
        j();
        k();
        a(str);
        return this;
    }

    public final void c(boolean z9) {
        this.f11743f = z9;
    }

    private int c() {
        int i6 = this.f11744g;
        if (i6 != 0) {
            return this.f11742e[i6 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public gr d(boolean z9) {
        j();
        k();
        this.f11741d.write(z9 ? "true" : "false");
        return this;
    }

    public gr b(double d9) {
        j();
        if (this.f11746i || (!Double.isNaN(d9) && !Double.isInfinite(d9))) {
            k();
            this.f11741d.append(Double.toString(d9));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(String.valueOf(d9)));
    }

    public gr c(long j5) {
        j();
        k();
        this.f11741d.write(Long.toString(j5));
        return this;
    }

    public gr e(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f11747k != null) {
            throw new IllegalStateException();
        } else if (this.f11744g != 0) {
            this.f11747k = str;
            return this;
        } else {
            throw new IllegalStateException("JsonWriter is closed.");
        }
    }

    public gr b(Number number) {
        if (number == null) {
            return f();
        }
        j();
        String obj = number.toString();
        if (!obj.equals("-Infinity") && !obj.equals("Infinity") && !obj.equals("NaN")) {
            Class<?> cls = number.getClass();
            if (!(cls == Integer.class || cls == Long.class || cls == Double.class || cls == Float.class || cls == Byte.class || cls == Short.class || cls == BigDecimal.class || cls == BigInteger.class || cls == AtomicInteger.class || cls == AtomicLong.class || f11738a.matcher(obj).matches())) {
                StringBuilder sb = new StringBuilder("String created by ");
                sb.append(cls);
                sb.append(" is not a valid JSON number: ");
                sb.append(obj);
                throw new IllegalArgumentException(sb.toString());
            }
        } else if (!this.f11746i) {
            throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(obj));
        }
        k();
        this.f11741d.append(obj);
        return this;
    }

    public gr e(Boolean bool) {
        if (bool == null) {
            return f();
        }
        j();
        k();
        this.f11741d.write(bool.booleanValue() ? "true" : "false");
        return this;
    }
}
