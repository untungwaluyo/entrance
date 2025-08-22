package org.joda.time.tz;

import java.util.HashMap;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public HashMap f21634a;

    /* renamed from: b  reason: collision with root package name */
    public HashMap f21635b;

    public static HashMap a() {
        return new HashMap(7);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.util.Map} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.util.HashMap} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.util.HashMap} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.util.HashMap} */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00c7, code lost:
        return null;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String[] b(java.util.Locale r10, java.lang.String r11, java.lang.String r12) {
        /*
            r9 = this;
            monitor-enter(r9)
            r0 = 0
            if (r10 == 0) goto L_0x00c6
            if (r11 == 0) goto L_0x00c6
            java.util.HashMap r1 = r9.f21634a     // Catch:{ all -> 0x001b }
            java.lang.Object r1 = r1.get(r10)     // Catch:{ all -> 0x001b }
            java.util.Map r1 = (java.util.Map) r1     // Catch:{ all -> 0x001b }
            if (r1 != 0) goto L_0x001e
            java.util.HashMap r1 = r9.f21634a     // Catch:{ all -> 0x001b }
            java.util.HashMap r2 = a()     // Catch:{ all -> 0x001b }
            r1.put(r10, r2)     // Catch:{ all -> 0x001b }
            r1 = r2
            goto L_0x001e
        L_0x001b:
            r10 = move-exception
            goto L_0x00c4
        L_0x001e:
            java.lang.Object r2 = r1.get(r11)     // Catch:{ all -> 0x001b }
            java.util.Map r2 = (java.util.Map) r2     // Catch:{ all -> 0x001b }
            if (r2 != 0) goto L_0x00bc
            java.util.HashMap r2 = a()     // Catch:{ all -> 0x001b }
            r1.put(r11, r2)     // Catch:{ all -> 0x001b }
            java.util.Locale r1 = java.util.Locale.ENGLISH     // Catch:{ all -> 0x001b }
            java.text.DateFormatSymbols r1 = N8.c.a(r1)     // Catch:{ all -> 0x001b }
            java.lang.String[][] r1 = r1.getZoneStrings()     // Catch:{ all -> 0x001b }
            int r3 = r1.length     // Catch:{ all -> 0x001b }
            r4 = 0
            r5 = 0
        L_0x003a:
            r6 = 5
            if (r5 >= r3) goto L_0x0050
            r7 = r1[r5]     // Catch:{ all -> 0x001b }
            if (r7 == 0) goto L_0x004d
            int r8 = r7.length     // Catch:{ all -> 0x001b }
            if (r8 < r6) goto L_0x004d
            r8 = r7[r4]     // Catch:{ all -> 0x001b }
            boolean r8 = r11.equals(r8)     // Catch:{ all -> 0x001b }
            if (r8 == 0) goto L_0x004d
            goto L_0x0051
        L_0x004d:
            int r5 = r5 + 1
            goto L_0x003a
        L_0x0050:
            r7 = r0
        L_0x0051:
            java.text.DateFormatSymbols r10 = N8.c.a(r10)     // Catch:{ all -> 0x001b }
            java.lang.String[][] r10 = r10.getZoneStrings()     // Catch:{ all -> 0x001b }
            int r1 = r10.length     // Catch:{ all -> 0x001b }
            r3 = 0
        L_0x005b:
            if (r3 >= r1) goto L_0x0071
            r5 = r10[r3]     // Catch:{ all -> 0x001b }
            if (r5 == 0) goto L_0x006e
            int r8 = r5.length     // Catch:{ all -> 0x001b }
            if (r8 < r6) goto L_0x006e
            r8 = r5[r4]     // Catch:{ all -> 0x001b }
            boolean r8 = r11.equals(r8)     // Catch:{ all -> 0x001b }
            if (r8 == 0) goto L_0x006e
            r0 = r5
            goto L_0x0071
        L_0x006e:
            int r3 = r3 + 1
            goto L_0x005b
        L_0x0071:
            if (r7 == 0) goto L_0x00bc
            if (r0 == 0) goto L_0x00bc
            r10 = 2
            r11 = r7[r10]     // Catch:{ all -> 0x001b }
            r1 = r0[r10]     // Catch:{ all -> 0x001b }
            r3 = 1
            r3 = r0[r3]     // Catch:{ all -> 0x001b }
            java.lang.String[] r1 = new java.lang.String[]{r1, r3}     // Catch:{ all -> 0x001b }
            r2.put(r11, r1)     // Catch:{ all -> 0x001b }
            r10 = r7[r10]     // Catch:{ all -> 0x001b }
            r11 = 4
            r1 = r7[r11]     // Catch:{ all -> 0x001b }
            boolean r10 = r10.equals(r1)     // Catch:{ all -> 0x001b }
            r1 = 3
            if (r10 == 0) goto L_0x00af
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ all -> 0x001b }
            r10.<init>()     // Catch:{ all -> 0x001b }
            r3 = r7[r11]     // Catch:{ all -> 0x001b }
            r10.append(r3)     // Catch:{ all -> 0x001b }
            java.lang.String r3 = "-Summer"
            r10.append(r3)     // Catch:{ all -> 0x001b }
            java.lang.String r10 = r10.toString()     // Catch:{ all -> 0x001b }
            r11 = r0[r11]     // Catch:{ all -> 0x001b }
            r0 = r0[r1]     // Catch:{ all -> 0x001b }
            java.lang.String[] r11 = new java.lang.String[]{r11, r0}     // Catch:{ all -> 0x001b }
            r2.put(r10, r11)     // Catch:{ all -> 0x001b }
            goto L_0x00bc
        L_0x00af:
            r10 = r7[r11]     // Catch:{ all -> 0x001b }
            r11 = r0[r11]     // Catch:{ all -> 0x001b }
            r0 = r0[r1]     // Catch:{ all -> 0x001b }
            java.lang.String[] r11 = new java.lang.String[]{r11, r0}     // Catch:{ all -> 0x001b }
            r2.put(r10, r11)     // Catch:{ all -> 0x001b }
        L_0x00bc:
            java.lang.Object r10 = r2.get(r12)     // Catch:{ all -> 0x001b }
            java.lang.String[] r10 = (java.lang.String[]) r10     // Catch:{ all -> 0x001b }
            monitor-exit(r9)
            return r10
        L_0x00c4:
            monitor-exit(r9)     // Catch:{ all -> 0x001b }
            throw r10
        L_0x00c6:
            monitor-exit(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.tz.e.b(java.util.Locale, java.lang.String, java.lang.String):java.lang.String[]");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.util.Map} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.util.HashMap} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.util.HashMap} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.util.HashMap} */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00ae, code lost:
        return null;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized java.lang.String[] c(java.util.Locale r10, java.lang.String r11, java.lang.String r12, boolean r13) {
        /*
            r9 = this;
            monitor-enter(r9)
            r12 = 0
            if (r10 == 0) goto L_0x00ad
            if (r11 == 0) goto L_0x00ad
            java.lang.String r0 = "Etc/"
            boolean r0 = r11.startsWith(r0)     // Catch:{ all -> 0x0014 }
            r1 = 4
            if (r0 == 0) goto L_0x0017
            java.lang.String r11 = r11.substring(r1)     // Catch:{ all -> 0x0014 }
            goto L_0x0017
        L_0x0014:
            r10 = move-exception
            goto L_0x00ab
        L_0x0017:
            java.util.HashMap r0 = r9.f21635b     // Catch:{ all -> 0x0014 }
            java.lang.Object r0 = r0.get(r10)     // Catch:{ all -> 0x0014 }
            java.util.Map r0 = (java.util.Map) r0     // Catch:{ all -> 0x0014 }
            if (r0 != 0) goto L_0x002b
            java.util.HashMap r0 = r9.f21635b     // Catch:{ all -> 0x0014 }
            java.util.HashMap r2 = a()     // Catch:{ all -> 0x0014 }
            r0.put(r10, r2)     // Catch:{ all -> 0x0014 }
            r0 = r2
        L_0x002b:
            java.lang.Object r2 = r0.get(r11)     // Catch:{ all -> 0x0014 }
            java.util.Map r2 = (java.util.Map) r2     // Catch:{ all -> 0x0014 }
            if (r2 != 0) goto L_0x009f
            java.util.HashMap r2 = a()     // Catch:{ all -> 0x0014 }
            r0.put(r11, r2)     // Catch:{ all -> 0x0014 }
            java.util.Locale r0 = java.util.Locale.ENGLISH     // Catch:{ all -> 0x0014 }
            java.text.DateFormatSymbols r0 = N8.c.a(r0)     // Catch:{ all -> 0x0014 }
            java.lang.String[][] r0 = r0.getZoneStrings()     // Catch:{ all -> 0x0014 }
            int r3 = r0.length     // Catch:{ all -> 0x0014 }
            r4 = 0
            r5 = 0
        L_0x0047:
            r6 = 5
            if (r5 >= r3) goto L_0x005d
            r7 = r0[r5]     // Catch:{ all -> 0x0014 }
            if (r7 == 0) goto L_0x005a
            int r8 = r7.length     // Catch:{ all -> 0x0014 }
            if (r8 < r6) goto L_0x005a
            r8 = r7[r4]     // Catch:{ all -> 0x0014 }
            boolean r8 = r11.equals(r8)     // Catch:{ all -> 0x0014 }
            if (r8 == 0) goto L_0x005a
            goto L_0x005e
        L_0x005a:
            int r5 = r5 + 1
            goto L_0x0047
        L_0x005d:
            r7 = r12
        L_0x005e:
            java.text.DateFormatSymbols r10 = N8.c.a(r10)     // Catch:{ all -> 0x0014 }
            java.lang.String[][] r10 = r10.getZoneStrings()     // Catch:{ all -> 0x0014 }
            int r0 = r10.length     // Catch:{ all -> 0x0014 }
            r3 = 0
        L_0x0068:
            if (r3 >= r0) goto L_0x007e
            r5 = r10[r3]     // Catch:{ all -> 0x0014 }
            if (r5 == 0) goto L_0x007b
            int r8 = r5.length     // Catch:{ all -> 0x0014 }
            if (r8 < r6) goto L_0x007b
            r8 = r5[r4]     // Catch:{ all -> 0x0014 }
            boolean r8 = r11.equals(r8)     // Catch:{ all -> 0x0014 }
            if (r8 == 0) goto L_0x007b
            r12 = r5
            goto L_0x007e
        L_0x007b:
            int r3 = r3 + 1
            goto L_0x0068
        L_0x007e:
            if (r7 == 0) goto L_0x009f
            if (r12 == 0) goto L_0x009f
            java.lang.Boolean r10 = java.lang.Boolean.TRUE     // Catch:{ all -> 0x0014 }
            r11 = 2
            r11 = r12[r11]     // Catch:{ all -> 0x0014 }
            r0 = 1
            r0 = r12[r0]     // Catch:{ all -> 0x0014 }
            java.lang.String[] r11 = new java.lang.String[]{r11, r0}     // Catch:{ all -> 0x0014 }
            r2.put(r10, r11)     // Catch:{ all -> 0x0014 }
            java.lang.Boolean r10 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0014 }
            r11 = r12[r1]     // Catch:{ all -> 0x0014 }
            r0 = 3
            r12 = r12[r0]     // Catch:{ all -> 0x0014 }
            java.lang.String[] r11 = new java.lang.String[]{r11, r12}     // Catch:{ all -> 0x0014 }
            r2.put(r10, r11)     // Catch:{ all -> 0x0014 }
        L_0x009f:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r13)     // Catch:{ all -> 0x0014 }
            java.lang.Object r10 = r2.get(r10)     // Catch:{ all -> 0x0014 }
            java.lang.String[] r10 = (java.lang.String[]) r10     // Catch:{ all -> 0x0014 }
            monitor-exit(r9)
            return r10
        L_0x00ab:
            monitor-exit(r9)     // Catch:{ all -> 0x0014 }
            throw r10
        L_0x00ad:
            monitor-exit(r9)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: org.joda.time.tz.e.c(java.util.Locale, java.lang.String, java.lang.String, boolean):java.lang.String[]");
    }
}
