package com.facetec.sdk;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class fw extends gr {

    /* renamed from: a  reason: collision with root package name */
    private static final el f11419a = new el("closed");

    /* renamed from: e  reason: collision with root package name */
    private static final Writer f11420e = new Writer() {

        /* renamed from: b  reason: collision with root package name */
        public static int f11424b;

        /* renamed from: d  reason: collision with root package name */
        public static int f11425d;

        public static int a() {
            int i6 = f11424b;
            int i9 = i6 % 6569466;
            f11424b = i6 + 1;
            if (i9 != 0) {
                return f11425d;
            }
            int i10 = (int) Runtime.getRuntime().totalMemory();
            f11425d = i10;
            return i10;
        }

        public final void close() {
            throw new AssertionError();
        }

        public final void flush() {
            throw new AssertionError();
        }

        public final void write(char[] cArr, int i6, int i9) {
            throw new AssertionError();
        }
    };

    /* renamed from: b  reason: collision with root package name */
    private ej f11421b = ek.f11144b;

    /* renamed from: c  reason: collision with root package name */
    private final List<ej> f11422c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private String f11423d;

    public fw() {
        super(f11420e);
    }

    private void d(ej ejVar) {
        if (this.f11423d != null) {
            if (!ejVar.l() || g()) {
                ((eo) j()).d(this.f11423d, ejVar);
            }
            this.f11423d = null;
        } else if (this.f11422c.isEmpty()) {
            this.f11421b = ejVar;
        } else {
            ej j = j();
            if (j instanceof eh) {
                ((eh) j).d(ejVar);
                return;
            }
            throw new IllegalStateException();
        }
    }

    private ej j() {
        List<ej> list = this.f11422c;
        return list.get(list.size() - 1);
    }

    public final gr a() {
        if (this.f11422c.isEmpty() || this.f11423d != null) {
            throw new IllegalStateException();
        } else if (j() instanceof eh) {
            List<ej> list = this.f11422c;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    public final gr b() {
        if (this.f11422c.isEmpty() || this.f11423d != null) {
            throw new IllegalStateException();
        } else if (j() instanceof eo) {
            List<ej> list = this.f11422c;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    public final ej c() {
        if (this.f11422c.isEmpty()) {
            return this.f11421b;
        }
        StringBuilder sb = new StringBuilder("Expected one JSON element but was ");
        sb.append(this.f11422c);
        throw new IllegalStateException(sb.toString());
    }

    public final void close() {
        if (this.f11422c.isEmpty()) {
            this.f11422c.add(f11419a);
            return;
        }
        throw new IOException("Incomplete document");
    }

    public final gr e() {
        eh ehVar = new eh();
        d((ej) ehVar);
        this.f11422c.add(ehVar);
        return this;
    }

    public final gr f() {
        d((ej) ek.f11144b);
        return this;
    }

    public final void flush() {
    }

    public final gr c(long j) {
        d((ej) new el((Number) Long.valueOf(j)));
        return this;
    }

    public final gr e(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f11422c.isEmpty() || this.f11423d != null) {
            throw new IllegalStateException();
        } else if (j() instanceof eo) {
            this.f11423d = str;
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    public final gr b(String str) {
        if (str == null) {
            return f();
        }
        d((ej) new el(str));
        return this;
    }

    public final gr b(double d9) {
        if (i() || (!Double.isNaN(d9) && !Double.isInfinite(d9))) {
            d((ej) new el((Number) Double.valueOf(d9)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: ".concat(String.valueOf(d9)));
    }

    public final gr e(Boolean bool) {
        if (bool == null) {
            return f();
        }
        d((ej) new el(bool));
        return this;
    }

    public final gr b(Number number) {
        if (number == null) {
            return f();
        }
        if (!i()) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: ".concat(String.valueOf(number)));
            }
        }
        d((ej) new el(number));
        return this;
    }

    public final gr d() {
        eo eoVar = new eo();
        d((ej) eoVar);
        this.f11422c.add(eoVar);
        return this;
    }

    public final gr d(boolean z9) {
        d((ej) new el(Boolean.valueOf(z9)));
        return this;
    }
}
