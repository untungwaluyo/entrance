package org.joda.time;

public class IllegalInstantException extends IllegalArgumentException {
    private static final long serialVersionUID = 2858712538216L;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public IllegalInstantException(long r3, java.lang.String r5) {
        /*
            r2 = this;
            java.lang.String r0 = "yyyy-MM-dd'T'HH:mm:ss.SSS"
            Q8.a r0 = org.joda.time.format.a.a(r0)
            org.joda.time.Instant r1 = new org.joda.time.Instant
            r1.<init>(r3)
            java.lang.String r3 = r0.c(r1)
            if (r5 == 0) goto L_0x001a
            java.lang.String r4 = " ("
            java.lang.String r0 = ")"
            java.lang.String r4 = A1.c.k(r4, r5, r0)
            goto L_0x001c
        L_0x001a:
            java.lang.String r4 = ""
        L_0x001c:
            java.lang.String r5 = "Illegal instant due to time zone offset transition (daylight savings time 'gap'): "
            java.lang.String r3 = A1.c.k(r5, r3, r4)
            r2.<init>(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.IllegalInstantException.<init>(long, java.lang.String):void");
    }
}
