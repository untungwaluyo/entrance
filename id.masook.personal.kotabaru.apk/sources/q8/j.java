package Q8;

import N8.a;
import N8.b;
import O8.d;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;

public final class j implements x, v {

    /* renamed from: c  reason: collision with root package name */
    public static final ConcurrentHashMap f4913c = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final DateTimeFieldType f4914a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f4915b;

    public j(DateTimeFieldType dateTimeFieldType, boolean z9) {
        this.f4914a = dateTimeFieldType;
        this.f4915b = z9;
    }

    public final void a(StringBuilder sb, d dVar, Locale locale) {
        String str;
        try {
            DateTimeFieldType dateTimeFieldType = this.f4914a;
            if (dVar.j(dateTimeFieldType)) {
                b b9 = dateTimeFieldType.b(dVar.c());
                if (this.f4915b) {
                    str = b9.f(dVar, locale);
                } else {
                    str = b9.i(dVar, locale);
                }
            } else {
                str = "�";
            }
            sb.append(str);
        } catch (RuntimeException unused) {
            sb.append(65533);
        }
    }

    public final void b(Appendable appendable, long j, a aVar, int i6, DateTimeZone dateTimeZone, Locale locale) {
        String str;
        try {
            b b9 = this.f4914a.b(aVar);
            if (this.f4915b) {
                str = b9.e(j, locale);
            } else {
                str = b9.h(j, locale);
            }
            appendable.append(str);
        } catch (RuntimeException unused) {
            appendable.append(65533);
        }
    }

    public final int c() {
        if (this.f4915b) {
            return 6;
        }
        return 20;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: java.util.concurrent.ConcurrentHashMap} */
    /* JADX WARNING: type inference failed for: r10v0, types: [org.joda.time.base.BaseDateTime, org.joda.time.MutableDateTime] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int d(Q8.q r17, java.lang.String r18, int r19) {
        /*
            r16 = this;
            r0 = r17
            r1 = r19
            java.util.concurrent.ConcurrentHashMap r4 = f4913c
            java.util.Locale r5 = r0.f4935b
            java.lang.Object r6 = r4.get(r5)
            java.util.Map r6 = (java.util.Map) r6
            if (r6 != 0) goto L_0x0018
            java.util.concurrent.ConcurrentHashMap r6 = new java.util.concurrent.ConcurrentHashMap
            r6.<init>()
            r4.put(r5, r6)
        L_0x0018:
            r4 = r16
            org.joda.time.DateTimeFieldType r7 = r4.f4914a
            java.lang.Object r8 = r6.get(r7)
            java.lang.Object[] r8 = (java.lang.Object[]) r8
            if (r8 != 0) goto L_0x012c
            java.util.concurrent.ConcurrentHashMap r8 = new java.util.concurrent.ConcurrentHashMap
            r9 = 32
            r8.<init>(r9)
            org.joda.time.MutableDateTime r10 = new org.joda.time.MutableDateTime
            org.joda.time.DateTimeZone r11 = org.joda.time.DateTimeZone.f21387a
            r12 = 0
            r10.<init>((long) r12, (org.joda.time.DateTimeZone) r11)
            N8.a r11 = r10.a()
            N8.b r11 = r7.b(r11)
            boolean r12 = r11.B()
            if (r12 == 0) goto L_0x0113
            org.joda.time.MutableDateTime$Property r12 = new org.joda.time.MutableDateTime$Property
            r12.<init>(r10, r11)
            N8.b r10 = r12.b()
            int r10 = r10.t()
            N8.b r11 = r12.b()
            int r11 = r11.o()
            int r13 = r11 - r10
            if (r13 <= r9) goto L_0x005d
            int r0 = ~r1
            return r0
        L_0x005d:
            N8.b r9 = r12.b()
            int r9 = r9.n(r5)
        L_0x0065:
            if (r10 > r11) goto L_0x00db
            r12.d(r10)
            N8.b r13 = r12.b()
            long r14 = r12.c()
            java.lang.String r13 = r13.e(r14, r5)
            java.lang.Boolean r14 = java.lang.Boolean.TRUE
            r8.put(r13, r14)
            N8.b r13 = r12.b()
            long r2 = r12.c()
            java.lang.String r2 = r13.e(r2, r5)
            java.lang.String r2 = r2.toLowerCase(r5)
            r8.put(r2, r14)
            N8.b r2 = r12.b()
            long r3 = r12.c()
            java.lang.String r2 = r2.e(r3, r5)
            java.lang.String r2 = r2.toUpperCase(r5)
            r8.put(r2, r14)
            N8.b r2 = r12.b()
            long r3 = r12.c()
            java.lang.String r2 = r2.h(r3, r5)
            r8.put(r2, r14)
            N8.b r2 = r12.b()
            long r3 = r12.c()
            java.lang.String r2 = r2.h(r3, r5)
            java.lang.String r2 = r2.toLowerCase(r5)
            r8.put(r2, r14)
            N8.b r2 = r12.b()
            long r3 = r12.c()
            java.lang.String r2 = r2.h(r3, r5)
            java.lang.String r2 = r2.toUpperCase(r5)
            r8.put(r2, r14)
            r2 = 1
            int r10 = r10 + r2
            r4 = r16
            goto L_0x0065
        L_0x00db:
            java.lang.String r2 = "en"
            java.lang.String r3 = r5.getLanguage()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0102
            org.joda.time.DateTimeFieldType r2 = org.joda.time.DateTimeFieldType.f21364a
            if (r7 != r2) goto L_0x0102
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            java.lang.String r3 = "BCE"
            r8.put(r3, r2)
            java.lang.String r3 = "bce"
            r8.put(r3, r2)
            java.lang.String r3 = "CE"
            r8.put(r3, r2)
            java.lang.String r3 = "ce"
            r8.put(r3, r2)
            r9 = 3
        L_0x0102:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)
            r3 = 2
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r4 = 0
            r3[r4] = r8
            r4 = 1
            r3[r4] = r2
            r6.put(r7, r3)
            goto L_0x013c
        L_0x0113:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Field '"
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r2 = "' is not supported"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x012c:
            r2 = 0
            r3 = r8[r2]
            r2 = r3
            java.util.Map r2 = (java.util.Map) r2
            r3 = 1
            r3 = r8[r3]
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r9 = r3.intValue()
            r8 = r2
        L_0x013c:
            int r2 = r18.length()
            int r3 = r1 + r9
            int r2 = java.lang.Math.min(r2, r3)
        L_0x0146:
            if (r2 <= r1) goto L_0x0170
            r3 = r18
            java.lang.CharSequence r4 = r3.subSequence(r1, r2)
            java.lang.String r4 = r4.toString()
            boolean r6 = r8.containsKey(r4)
            if (r6 == 0) goto L_0x016c
            Q8.o r1 = r17.c()
            N8.a r0 = r0.f4934a
            N8.b r0 = r7.b(r0)
            r1.f4925a = r0
            r6 = 0
            r1.f4926b = r6
            r1.f4927c = r4
            r1.f4928d = r5
            return r2
        L_0x016c:
            r6 = 0
            int r2 = r2 + -1
            goto L_0x0146
        L_0x0170:
            int r0 = ~r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Q8.j.d(Q8.q, java.lang.String, int):int");
    }

    public final int e() {
        return c();
    }
}
