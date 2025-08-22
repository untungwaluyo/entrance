package U4;

import java.util.Map;

public final class m implements Map.Entry {

    /* renamed from: a  reason: collision with root package name */
    public m f5601a;

    /* renamed from: b  reason: collision with root package name */
    public m f5602b;

    /* renamed from: c  reason: collision with root package name */
    public m f5603c;

    /* renamed from: d  reason: collision with root package name */
    public m f5604d;

    /* renamed from: e  reason: collision with root package name */
    public m f5605e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f5606f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f5607g;

    /* renamed from: h  reason: collision with root package name */
    public Object f5608h;

    /* renamed from: i  reason: collision with root package name */
    public int f5609i;

    public m(boolean z9) {
        this.f5606f = null;
        this.f5607g = z9;
        this.f5605e = this;
        this.f5604d = this;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0031 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 == 0) goto L_0x0032
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r0 = r3.f5606f
            if (r0 != 0) goto L_0x0012
            java.lang.Object r0 = r4.getKey()
            if (r0 != 0) goto L_0x0032
            goto L_0x001c
        L_0x0012:
            java.lang.Object r2 = r4.getKey()
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x0032
        L_0x001c:
            java.lang.Object r0 = r3.f5608h
            if (r0 != 0) goto L_0x0027
            java.lang.Object r4 = r4.getValue()
            if (r4 != 0) goto L_0x0032
            goto L_0x0031
        L_0x0027:
            java.lang.Object r4 = r4.getValue()
            boolean r4 = r0.equals(r4)
            if (r4 == 0) goto L_0x0032
        L_0x0031:
            r1 = 1
        L_0x0032:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: U4.m.equals(java.lang.Object):boolean");
    }

    public final Object getKey() {
        return this.f5606f;
    }

    public final Object getValue() {
        return this.f5608h;
    }

    public final int hashCode() {
        int i6;
        int i9 = 0;
        Object obj = this.f5606f;
        if (obj == null) {
            i6 = 0;
        } else {
            i6 = obj.hashCode();
        }
        Object obj2 = this.f5608h;
        if (obj2 != null) {
            i9 = obj2.hashCode();
        }
        return i9 ^ i6;
    }

    public final Object setValue(Object obj) {
        if (obj != null || this.f5607g) {
            Object obj2 = this.f5608h;
            this.f5608h = obj;
            return obj2;
        }
        throw new NullPointerException("value == null");
    }

    public final String toString() {
        return this.f5606f + "=" + this.f5608h;
    }

    public m(boolean z9, m mVar, Object obj, m mVar2, m mVar3) {
        this.f5601a = mVar;
        this.f5606f = obj;
        this.f5607g = z9;
        this.f5609i = 1;
        this.f5604d = mVar2;
        this.f5605e = mVar3;
        mVar3.f5604d = this;
        mVar2.f5605e = this;
    }
}
