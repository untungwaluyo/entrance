package com.facetec.sdk;

public abstract class re implements ro {

    /* renamed from: b  reason: collision with root package name */
    public static int f12989b;

    /* renamed from: e  reason: collision with root package name */
    public static int f12990e;

    /* renamed from: a  reason: collision with root package name */
    private final ro f12991a;

    public re(ro roVar) {
        if (roVar != null) {
            this.f12991a = roVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public static int b() {
        int i6 = f12989b;
        int i9 = i6 % 5439167;
        f12989b = i6 + 1;
        if (i9 != 0) {
            return f12990e;
        }
        int i10 = (int) Runtime.getRuntime().totalMemory();
        f12990e = i10;
        return i10;
    }

    public void close() {
        this.f12991a.close();
    }

    public void d(qx qxVar, long j) {
        this.f12991a.d(qxVar, j);
    }

    public void flush() {
        this.f12991a.flush();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        sb.append(this.f12991a.toString());
        sb.append(")");
        return sb.toString();
    }

    public final rn d() {
        return this.f12991a.d();
    }
}
