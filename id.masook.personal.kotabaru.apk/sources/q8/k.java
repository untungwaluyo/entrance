package Q8;

import N8.a;
import O8.d;
import java.util.Locale;
import org.joda.time.DateTimeZone;

public final class k implements x, v {

    /* renamed from: a  reason: collision with root package name */
    public final int f4916a;

    public k(int i6) {
        this.f4916a = i6;
    }

    public final void b(Appendable appendable, long j, a aVar, int i6, DateTimeZone dateTimeZone, Locale locale) {
        long j5 = j - ((long) i6);
        String str = "";
        if (dateTimeZone != null) {
            int i9 = this.f4916a;
            if (i9 == 0) {
                str = dateTimeZone.i(j5, locale);
            } else if (i9 == 1) {
                str = dateTimeZone.o(j5, locale);
            }
        }
        appendable.append(str);
    }

    public final int c() {
        if (this.f4916a == 1) {
            return 4;
        }
        return 20;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: java.util.Map} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int d(Q8.q r8, java.lang.String r9, int r10) {
        /*
            r7 = this;
            java.util.concurrent.atomic.AtomicReference r0 = N8.c.f4379a
            java.lang.Object r1 = r0.get()
            java.util.Map r1 = (java.util.Map) r1
            r2 = 0
            if (r1 != 0) goto L_0x006a
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            org.joda.time.DateTimeZone r3 = org.joda.time.DateTimeZone.f21387a
            java.lang.String r4 = "UT"
            r1.put(r4, r3)
            java.lang.String r4 = "UTC"
            r1.put(r4, r3)
            java.lang.String r4 = "GMT"
            r1.put(r4, r3)
            java.lang.String r3 = "EST"
            java.lang.String r4 = "America/New_York"
            N8.c.b(r1, r3, r4)
            java.lang.String r3 = "EDT"
            N8.c.b(r1, r3, r4)
            java.lang.String r3 = "CST"
            java.lang.String r4 = "America/Chicago"
            N8.c.b(r1, r3, r4)
            java.lang.String r3 = "CDT"
            N8.c.b(r1, r3, r4)
            java.lang.String r3 = "MST"
            java.lang.String r4 = "America/Denver"
            N8.c.b(r1, r3, r4)
            java.lang.String r3 = "MDT"
            N8.c.b(r1, r3, r4)
            java.lang.String r3 = "PST"
            java.lang.String r4 = "America/Los_Angeles"
            N8.c.b(r1, r3, r4)
            java.lang.String r3 = "PDT"
            N8.c.b(r1, r3, r4)
            java.util.Map r3 = java.util.Collections.unmodifiableMap(r1)
        L_0x0055:
            boolean r1 = r0.compareAndSet(r2, r3)
            if (r1 == 0) goto L_0x005d
            r1 = r3
            goto L_0x006a
        L_0x005d:
            java.lang.Object r1 = r0.get()
            if (r1 == 0) goto L_0x0055
            java.lang.Object r0 = r0.get()
            r1 = r0
            java.util.Map r1 = (java.util.Map) r1
        L_0x006a:
            java.util.Set r0 = r1.keySet()
            java.util.Iterator r0 = r0.iterator()
            r3 = r2
        L_0x0073:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x0093
            java.lang.Object r4 = r0.next()
            java.lang.String r4 = (java.lang.String) r4
            boolean r5 = I2.C0083o.o(r10, r9, r4)
            if (r5 == 0) goto L_0x0073
            if (r3 == 0) goto L_0x0091
            int r5 = r4.length()
            int r6 = r3.length()
            if (r5 <= r6) goto L_0x0073
        L_0x0091:
            r3 = r4
            goto L_0x0073
        L_0x0093:
            if (r3 == 0) goto L_0x00a5
            java.lang.Object r9 = r1.get(r3)
            org.joda.time.DateTimeZone r9 = (org.joda.time.DateTimeZone) r9
            r8.f4942i = r2
            r8.f4937d = r9
            int r8 = r3.length()
            int r8 = r8 + r10
            return r8
        L_0x00a5:
            int r8 = ~r10
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Q8.k.d(Q8.q, java.lang.String, int):int");
    }

    public final int e() {
        if (this.f4916a == 1) {
            return 4;
        }
        return 20;
    }

    public final void a(StringBuilder sb, d dVar, Locale locale) {
    }
}
