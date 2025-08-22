package io.sentry.vendor.gson.stream;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import java.util.Arrays;

public final class c implements Closeable, Flushable {

    /* renamed from: i  reason: collision with root package name */
    public static final String[] f19508i = new String[128];

    /* renamed from: a  reason: collision with root package name */
    public final Writer f19509a;

    /* renamed from: b  reason: collision with root package name */
    public int[] f19510b;

    /* renamed from: c  reason: collision with root package name */
    public int f19511c = 0;

    /* renamed from: d  reason: collision with root package name */
    public String f19512d;

    /* renamed from: e  reason: collision with root package name */
    public String f19513e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f19514f;

    /* renamed from: g  reason: collision with root package name */
    public String f19515g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f19516h;

    static {
        for (int i6 = 0; i6 <= 31; i6++) {
            f19508i[i6] = String.format("\\u%04x", new Object[]{Integer.valueOf(i6)});
        }
        String[] strArr = f19508i;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public c(Writer writer) {
        int[] iArr = new int[32];
        this.f19510b = iArr;
        if (iArr.length == 0) {
            this.f19510b = Arrays.copyOf(iArr, 0);
        }
        int[] iArr2 = this.f19510b;
        int i6 = this.f19511c;
        this.f19511c = i6 + 1;
        iArr2[i6] = 6;
        this.f19513e = ":";
        this.f19516h = true;
        this.f19509a = writer;
    }

    public final void b() {
        int p5 = p();
        if (p5 != 1) {
            Writer writer = this.f19509a;
            if (p5 == 2) {
                writer.append(',');
                e();
            } else if (p5 != 4) {
                if (p5 != 6) {
                    if (p5 != 7) {
                        throw new IllegalStateException("Nesting problem.");
                    } else if (!this.f19514f) {
                        throw new IllegalStateException("JSON must have only one top-level value.");
                    }
                }
                this.f19510b[this.f19511c - 1] = 7;
            } else {
                writer.append(this.f19513e);
                this.f19510b[this.f19511c - 1] = 5;
            }
        } else {
            this.f19510b[this.f19511c - 1] = 2;
            e();
        }
    }

    public final void c(int i6, int i9, char c9) {
        int p5 = p();
        if (p5 != i9 && p5 != i6) {
            throw new IllegalStateException("Nesting problem.");
        } else if (this.f19515g == null) {
            this.f19511c--;
            if (p5 == i9) {
                e();
            }
            this.f19509a.write(c9);
        } else {
            throw new IllegalStateException("Dangling name: " + this.f19515g);
        }
    }

    public final void close() {
        this.f19509a.close();
        int i6 = this.f19511c;
        if (i6 > 1 || (i6 == 1 && this.f19510b[i6 - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.f19511c = 0;
    }

    public final void e() {
        if (this.f19512d != null) {
            Writer writer = this.f19509a;
            writer.write(10);
            int i6 = this.f19511c;
            for (int i9 = 1; i9 < i6; i9++) {
                writer.write(this.f19512d);
            }
        }
    }

    public final void flush() {
        if (this.f19511c != 0) {
            this.f19509a.flush();
            return;
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void n() {
        if (this.f19515g != null) {
            if (this.f19516h) {
                t();
            } else {
                this.f19515g = null;
                return;
            }
        }
        b();
        this.f19509a.write("null");
    }

    public final int p() {
        int i6 = this.f19511c;
        if (i6 != 0) {
            return this.f19510b[i6 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void r(String str) {
        String str2;
        String[] strArr = f19508i;
        Writer writer = this.f19509a;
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

    public final void t() {
        if (this.f19515g != null) {
            int p5 = p();
            if (p5 == 5) {
                this.f19509a.write(44);
            } else if (p5 != 3) {
                throw new IllegalStateException("Nesting problem.");
            }
            e();
            this.f19510b[this.f19511c - 1] = 4;
            r(this.f19515g);
            this.f19515g = null;
        }
    }
}
