package com.facetec.sdk;

public abstract class rf implements rq {

    /* renamed from: a  reason: collision with root package name */
    public static int f12992a;

    /* renamed from: e  reason: collision with root package name */
    public static int f12993e;

    /* renamed from: b  reason: collision with root package name */
    private final rq f12994b;

    public rf(rq rqVar) {
        if (rqVar != null) {
            this.f12994b = rqVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public long a(qx qxVar, long j) {
        return this.f12994b.a(qxVar, j);
    }

    public final rq c() {
        return this.f12994b;
    }

    public void close() {
        this.f12994b.close();
    }

    public final rn d() {
        return this.f12994b.d();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        sb.append(this.f12994b.toString());
        sb.append(")");
        return sb.toString();
    }

    public static int a() {
        int i6 = f12993e;
        int i9 = i6 % 6601841;
        f12993e = i6 + 1;
        if (i9 != 0) {
            return f12992a;
        }
        int activeCount = Thread.activeCount();
        f12992a = activeCount;
        return activeCount;
    }
}
