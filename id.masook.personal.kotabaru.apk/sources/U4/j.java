package U4;

public final class j extends Number {

    /* renamed from: a  reason: collision with root package name */
    public final String f5593a;

    public j(String str) {
        this.f5593a = str;
    }

    public final double doubleValue() {
        return Double.parseDouble(this.f5593a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j) {
            return this.f5593a.equals(((j) obj).f5593a);
        }
        return false;
    }

    public final float floatValue() {
        return Float.parseFloat(this.f5593a);
    }

    public final int hashCode() {
        return this.f5593a.hashCode();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0015, code lost:
        return U4.h.j(r0).intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000c, code lost:
        return (int) java.lang.Long.parseLong(r0);
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:4:0x0007 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int intValue() {
        /*
            r2 = this;
            java.lang.String r0 = r2.f5593a
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x0007 }
            return r0
        L_0x0007:
            long r0 = java.lang.Long.parseLong(r0)     // Catch:{ NumberFormatException -> 0x000d }
            int r1 = (int) r0
            return r1
        L_0x000d:
            java.math.BigDecimal r0 = U4.h.j(r0)
            int r0 = r0.intValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: U4.j.intValue():int");
    }

    public final long longValue() {
        String str = this.f5593a;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return h.j(str).longValue();
        }
    }

    public final String toString() {
        return this.f5593a;
    }
}
