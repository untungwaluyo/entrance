package U4;

import java.util.AbstractSet;
import java.util.Iterator;

public final class l extends AbstractSet {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5599a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n f5600b;

    public /* synthetic */ l(n nVar, int i6) {
        this.f5599a = i6;
        this.f5600b = nVar;
    }

    public final void clear() {
        switch (this.f5599a) {
            case 0:
                this.f5600b.clear();
                return;
            default:
                this.f5600b.clear();
                return;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0034 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean contains(java.lang.Object r5) {
        /*
            r4 = this;
            int r0 = r4.f5599a
            switch(r0) {
                case 0: goto L_0x000c;
                default: goto L_0x0005;
            }
        L_0x0005:
            U4.n r0 = r4.f5600b
            boolean r5 = r0.containsKey(r5)
            return r5
        L_0x000c:
            boolean r0 = r5 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 == 0) goto L_0x0035
            U4.n r0 = r4.f5600b
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r2 = r5.getKey()
            r3 = 0
            if (r2 == 0) goto L_0x0022
            U4.m r0 = r0.a(r2, r1)     // Catch:{ ClassCastException -> 0x0021 }
            goto L_0x0023
        L_0x0021:
        L_0x0022:
            r0 = r3
        L_0x0023:
            if (r0 == 0) goto L_0x0032
            java.lang.Object r2 = r0.f5608h
            java.lang.Object r5 = r5.getValue()
            boolean r5 = java.util.Objects.equals(r2, r5)
            if (r5 == 0) goto L_0x0032
            r3 = r0
        L_0x0032:
            if (r3 == 0) goto L_0x0035
            r1 = 1
        L_0x0035:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: U4.l.contains(java.lang.Object):boolean");
    }

    public final Iterator iterator() {
        switch (this.f5599a) {
            case 0:
                return new k(this.f5600b, 0);
            default:
                return new k(this.f5600b, 1);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean remove(java.lang.Object r6) {
        /*
            r5 = this;
            int r0 = r5.f5599a
            switch(r0) {
                case 0: goto L_0x001b;
                default: goto L_0x0005;
            }
        L_0x0005:
            U4.n r0 = r5.f5600b
            r1 = 0
            r2 = 0
            if (r6 == 0) goto L_0x0011
            U4.m r2 = r0.a(r6, r1)     // Catch:{ ClassCastException -> 0x0010 }
            goto L_0x0011
        L_0x0010:
        L_0x0011:
            r6 = 1
            if (r2 == 0) goto L_0x0017
            r0.c(r2, r6)
        L_0x0017:
            if (r2 == 0) goto L_0x001a
            r1 = 1
        L_0x001a:
            return r1
        L_0x001b:
            boolean r0 = r6 instanceof java.util.Map.Entry
            r1 = 0
            if (r0 != 0) goto L_0x0021
            goto L_0x0049
        L_0x0021:
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            U4.n r0 = r5.f5600b
            java.lang.Object r2 = r6.getKey()
            r3 = 0
            if (r2 == 0) goto L_0x0032
            U4.m r2 = r0.a(r2, r1)     // Catch:{ ClassCastException -> 0x0031 }
            goto L_0x0033
        L_0x0031:
        L_0x0032:
            r2 = r3
        L_0x0033:
            if (r2 == 0) goto L_0x0042
            java.lang.Object r4 = r2.f5608h
            java.lang.Object r6 = r6.getValue()
            boolean r6 = java.util.Objects.equals(r4, r6)
            if (r6 == 0) goto L_0x0042
            r3 = r2
        L_0x0042:
            if (r3 != 0) goto L_0x0045
            goto L_0x0049
        L_0x0045:
            r1 = 1
            r0.c(r3, r1)
        L_0x0049:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: U4.l.remove(java.lang.Object):boolean");
    }

    public final int size() {
        switch (this.f5599a) {
            case 0:
                return this.f5600b.f5614d;
            default:
                return this.f5600b.f5614d;
        }
    }
}
