package io.sentry.android.replay;

import c1.K;
import io.sentry.C1204f1;
import java.util.HashSet;

public final class b implements C1204f1 {

    /* renamed from: b  reason: collision with root package name */
    public static final Object f18666b = K.q(C1185a.f18654i);

    /* renamed from: c  reason: collision with root package name */
    public static final HashSet f18667c;

    /* renamed from: a  reason: collision with root package name */
    public String f18668a;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("status_code");
        hashSet.add("method");
        hashSet.add("response_content_length");
        hashSet.add("request_content_length");
        hashSet.add("http.response_content_length");
        hashSet.add("http.request_content_length");
        f18667c = hashSet;
    }

    /* JADX WARNING: type inference failed for: r3v5, types: [H7.d, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:130:0x033b  */
    /* JADX WARNING: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0217 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0218  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final io.sentry.rrweb.b l(io.sentry.C1198e r11) {
        /*
            r10 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.String r1 = r11.f18934g
            java.lang.String r2 = "http"
            boolean r1 = kotlin.jvm.internal.k.a(r1, r2)
            r2 = 4652007308841189376(0x408f400000000000, double:1000.0)
            java.lang.String r4 = "breadcrumb.data"
            r5 = 0
            if (r1 == 0) goto L_0x0168
            java.util.concurrent.ConcurrentHashMap r0 = r11.f18933f
            java.lang.String r1 = "url"
            java.lang.Object r0 = r0.get(r1)
            boolean r6 = r0 instanceof java.lang.String
            if (r6 == 0) goto L_0x0026
            java.lang.String r0 = (java.lang.String) r0
            goto L_0x0027
        L_0x0026:
            r0 = r5
        L_0x0027:
            if (r0 == 0) goto L_0x0167
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0031
            goto L_0x0167
        L_0x0031:
            java.util.concurrent.ConcurrentHashMap r0 = r11.f18933f
            java.lang.String r6 = "data"
            kotlin.jvm.internal.k.e(r0, r6)
            java.lang.String r7 = "http.start_timestamp"
            boolean r0 = r0.containsKey(r7)
            if (r0 == 0) goto L_0x0167
            java.util.concurrent.ConcurrentHashMap r0 = r11.f18933f
            kotlin.jvm.internal.k.e(r0, r6)
            java.lang.String r6 = "http.end_timestamp"
            boolean r0 = r0.containsKey(r6)
            if (r0 == 0) goto L_0x0167
            java.util.concurrent.ConcurrentHashMap r0 = r11.f18933f
            java.lang.Object r0 = r0.get(r7)
            java.util.concurrent.ConcurrentHashMap r5 = r11.f18933f
            java.lang.Object r5 = r5.get(r6)
            io.sentry.rrweb.l r6 = new io.sentry.rrweb.l
            r6.<init>()
            java.util.Date r7 = r11.a()
            long r7 = r7.getTime()
            r6.f19331b = r7
            java.lang.String r7 = "resource.http"
            r6.f19356d = r7
            java.util.concurrent.ConcurrentHashMap r7 = r11.f18933f
            java.lang.Object r1 = r7.get(r1)
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.String"
            kotlin.jvm.internal.k.d(r1, r7)
            java.lang.String r1 = (java.lang.String) r1
            r6.f19357e = r1
            boolean r1 = r0 instanceof java.lang.Double
            java.lang.String r7 = "null cannot be cast to non-null type kotlin.Long"
            if (r1 == 0) goto L_0x0089
            java.lang.Number r0 = (java.lang.Number) r0
            double r0 = r0.doubleValue()
        L_0x0087:
            double r0 = r0 / r2
            goto L_0x0094
        L_0x0089:
            kotlin.jvm.internal.k.d(r0, r7)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            double r0 = (double) r0
            goto L_0x0087
        L_0x0094:
            r6.f19358f = r0
            boolean r0 = r5 instanceof java.lang.Double
            if (r0 == 0) goto L_0x00a2
            java.lang.Number r5 = (java.lang.Number) r5
            double r0 = r5.doubleValue()
        L_0x00a0:
            double r0 = r0 / r2
            goto L_0x00ad
        L_0x00a2:
            kotlin.jvm.internal.k.d(r5, r7)
            java.lang.Long r5 = (java.lang.Long) r5
            long r0 = r5.longValue()
            double r0 = (double) r0
            goto L_0x00a0
        L_0x00ad:
            r6.f19359g = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.util.concurrent.ConcurrentHashMap r11 = r11.f18933f
            kotlin.jvm.internal.k.e(r11, r4)
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
        L_0x00c1:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L_0x015f
            java.lang.Object r1 = r11.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            java.util.HashSet r3 = f18667c
            boolean r3 = r3.contains(r2)
            if (r3 == 0) goto L_0x00c1
            java.lang.String r3 = "key"
            kotlin.jvm.internal.k.e(r2, r3)
            java.lang.String r3 = "body_size"
            java.lang.String r4 = "content_length"
            java.lang.String r2 = d8.s.y(r2, r4, r3)
            java.lang.String r3 = "."
            java.lang.String r2 = d8.l.a0(r2, r3)
            java.lang.Object r3 = f18666b
            java.lang.Object r3 = r3.getValue()
            d8.k r3 = (d8.k) r3
            r3.getClass()
            d8.h r3 = r3.a(r2)
            if (r3 != 0) goto L_0x0108
            java.lang.String r2 = r2.toString()
            goto L_0x015a
        L_0x0108:
            int r4 = r2.length()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>(r4)
            r7 = 0
        L_0x0112:
            a8.c r8 = r3.b()
            int r8 = r8.f6748a
            r5.append(r2, r7, r8)
            java.util.regex.Matcher r7 = r3.f15795a
            java.lang.String r7 = r7.group()
            java.lang.String r8 = "group(...)"
            kotlin.jvm.internal.k.e(r7, r8)
            char r7 = d8.l.O(r7)
            java.lang.String r7 = java.lang.String.valueOf(r7)
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toUpperCase(r8)
            java.lang.String r8 = "toUpperCase(...)"
            kotlin.jvm.internal.k.e(r7, r8)
            r5.append(r7)
            a8.c r7 = r3.b()
            int r7 = r7.f6749b
            int r7 = r7 + 1
            d8.h r3 = r3.c()
            if (r7 >= r4) goto L_0x014c
            if (r3 != 0) goto L_0x0112
        L_0x014c:
            if (r7 >= r4) goto L_0x0151
            r5.append(r2, r7, r4)
        L_0x0151:
            java.lang.String r2 = r5.toString()
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.k.e(r2, r3)
        L_0x015a:
            r0.put(r2, r1)
            goto L_0x00c1
        L_0x015f:
            java.util.concurrent.ConcurrentHashMap r11 = new java.util.concurrent.ConcurrentHashMap
            r11.<init>(r0)
            r6.f19360h = r11
            r5 = r6
        L_0x0167:
            return r5
        L_0x0168:
            java.lang.String r1 = r11.f18932e
            java.lang.String r6 = "navigation"
            boolean r1 = kotlin.jvm.internal.k.a(r1, r6)
            java.lang.String r7 = "state"
            if (r1 == 0) goto L_0x0196
            java.lang.String r1 = r11.f18934g
            java.lang.String r8 = "app.lifecycle"
            boolean r1 = kotlin.jvm.internal.k.a(r1, r8)
            if (r1 == 0) goto L_0x0196
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "app."
            r1.<init>(r4)
            java.util.concurrent.ConcurrentHashMap r4 = r11.f18933f
            java.lang.Object r4 = r4.get(r7)
            r1.append(r4)
            java.lang.String r6 = r1.toString()
        L_0x0192:
            r1 = r5
            r7 = r1
            goto L_0x0332
        L_0x0196:
            java.lang.String r1 = r11.f18932e
            boolean r1 = kotlin.jvm.internal.k.a(r1, r6)
            if (r1 == 0) goto L_0x01cb
            java.lang.String r1 = r11.f18934g
            java.lang.String r8 = "device.orientation"
            boolean r1 = kotlin.jvm.internal.k.a(r1, r8)
            if (r1 == 0) goto L_0x01cb
            java.lang.String r6 = r11.f18934g
            kotlin.jvm.internal.k.c(r6)
            java.util.concurrent.ConcurrentHashMap r1 = r11.f18933f
            java.lang.String r4 = "position"
            java.lang.Object r1 = r1.get(r4)
            java.lang.String r7 = "landscape"
            boolean r7 = kotlin.jvm.internal.k.a(r1, r7)
            if (r7 != 0) goto L_0x01c7
            java.lang.String r7 = "portrait"
            boolean r7 = kotlin.jvm.internal.k.a(r1, r7)
            if (r7 == 0) goto L_0x01c6
            goto L_0x01c7
        L_0x01c6:
            return r5
        L_0x01c7:
            r0.put(r4, r1)
            goto L_0x0192
        L_0x01cb:
            java.lang.String r1 = r11.f18932e
            boolean r1 = kotlin.jvm.internal.k.a(r1, r6)
            if (r1 == 0) goto L_0x021d
            java.util.concurrent.ConcurrentHashMap r1 = r11.f18933f
            java.lang.Object r1 = r1.get(r7)
            java.lang.String r7 = "resumed"
            boolean r1 = kotlin.jvm.internal.k.a(r1, r7)
            java.lang.String r7 = "to"
            if (r1 == 0) goto L_0x01fe
            java.util.concurrent.ConcurrentHashMap r1 = r11.f18933f
            java.lang.String r4 = "screen"
            java.lang.Object r1 = r1.get(r4)
            boolean r4 = r1 instanceof java.lang.String
            if (r4 == 0) goto L_0x01f2
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x01f3
        L_0x01f2:
            r1 = r5
        L_0x01f3:
            if (r1 == 0) goto L_0x01fc
            r4 = 46
            java.lang.String r1 = d8.l.b0(r4, r1, r1)
            goto L_0x0215
        L_0x01fc:
            r1 = r5
            goto L_0x0215
        L_0x01fe:
            java.util.concurrent.ConcurrentHashMap r1 = r11.f18933f
            kotlin.jvm.internal.k.e(r1, r4)
            boolean r1 = r1.containsKey(r7)
            if (r1 == 0) goto L_0x01fc
            java.util.concurrent.ConcurrentHashMap r1 = r11.f18933f
            java.lang.Object r1 = r1.get(r7)
            boolean r4 = r1 instanceof java.lang.String
            if (r4 == 0) goto L_0x01fc
            java.lang.String r1 = (java.lang.String) r1
        L_0x0215:
            if (r1 != 0) goto L_0x0218
            return r5
        L_0x0218:
            r0.put(r7, r1)
            goto L_0x0192
        L_0x021d:
            java.lang.String r1 = r11.f18934g
            java.lang.String r6 = "ui.click"
            boolean r1 = kotlin.jvm.internal.k.a(r1, r6)
            if (r1 == 0) goto L_0x025b
            java.util.concurrent.ConcurrentHashMap r1 = r11.f18933f
            java.lang.String r6 = "view.id"
            java.lang.Object r1 = r1.get(r6)
            if (r1 != 0) goto L_0x0243
            java.util.concurrent.ConcurrentHashMap r1 = r11.f18933f
            java.lang.String r6 = "view.tag"
            java.lang.Object r1 = r1.get(r6)
            if (r1 != 0) goto L_0x0243
            java.util.concurrent.ConcurrentHashMap r1 = r11.f18933f
            java.lang.String r6 = "view.class"
            java.lang.Object r1 = r1.get(r6)
        L_0x0243:
            boolean r6 = r1 instanceof java.lang.String
            if (r6 == 0) goto L_0x024a
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x024b
        L_0x024a:
            r1 = r5
        L_0x024b:
            if (r1 != 0) goto L_0x024e
            return r5
        L_0x024e:
            java.util.concurrent.ConcurrentHashMap r6 = r11.f18933f
            kotlin.jvm.internal.k.e(r6, r4)
            r0.putAll(r6)
            java.lang.String r6 = "ui.tap"
            r7 = r5
            goto L_0x0332
        L_0x025b:
            java.lang.String r1 = r11.f18932e
            java.lang.String r6 = "system"
            boolean r1 = kotlin.jvm.internal.k.a(r1, r6)
            java.lang.String r6 = "action"
            if (r1 == 0) goto L_0x02cf
            java.lang.String r1 = r11.f18934g
            java.lang.String r8 = "network.event"
            boolean r1 = kotlin.jvm.internal.k.a(r1, r8)
            if (r1 == 0) goto L_0x02cf
            java.util.concurrent.ConcurrentHashMap r1 = r11.f18933f
            java.lang.Object r1 = r1.get(r6)
            java.lang.String r6 = "NETWORK_LOST"
            boolean r1 = kotlin.jvm.internal.k.a(r1, r6)
            if (r1 == 0) goto L_0x0282
            java.lang.String r1 = "offline"
            goto L_0x02ac
        L_0x0282:
            java.util.concurrent.ConcurrentHashMap r1 = r11.f18933f
            kotlin.jvm.internal.k.e(r1, r4)
            java.lang.String r4 = "network_type"
            boolean r1 = r1.containsKey(r4)
            if (r1 == 0) goto L_0x02ce
            java.util.concurrent.ConcurrentHashMap r1 = r11.f18933f
            java.lang.Object r1 = r1.get(r4)
            boolean r6 = r1 instanceof java.lang.String
            if (r6 == 0) goto L_0x029c
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x029d
        L_0x029c:
            r1 = r5
        L_0x029d:
            if (r1 == 0) goto L_0x02ce
            int r1 = r1.length()
            if (r1 != 0) goto L_0x02a6
            goto L_0x02ce
        L_0x02a6:
            java.util.concurrent.ConcurrentHashMap r1 = r11.f18933f
            java.lang.Object r1 = r1.get(r4)
        L_0x02ac:
            r0.put(r7, r1)
            java.lang.String r1 = r10.f18668a
            java.lang.Object r4 = r0.get(r7)
            boolean r1 = kotlin.jvm.internal.k.a(r1, r4)
            if (r1 == 0) goto L_0x02bc
            return r5
        L_0x02bc:
            java.lang.Object r1 = r0.get(r7)
            boolean r4 = r1 instanceof java.lang.String
            if (r4 == 0) goto L_0x02c7
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x02c8
        L_0x02c7:
            r1 = r5
        L_0x02c8:
            r10.f18668a = r1
            java.lang.String r6 = "device.connectivity"
            goto L_0x0192
        L_0x02ce:
            return r5
        L_0x02cf:
            java.util.concurrent.ConcurrentHashMap r1 = r11.f18933f
            java.lang.Object r1 = r1.get(r6)
            java.lang.String r6 = "BATTERY_CHANGED"
            boolean r1 = kotlin.jvm.internal.k.a(r1, r6)
            if (r1 == 0) goto L_0x0324
            java.util.concurrent.ConcurrentHashMap r1 = r11.f18933f
            kotlin.jvm.internal.k.e(r1, r4)
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x02ef:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L_0x031d
            java.lang.Object r6 = r1.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r7 = r6.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r8 = "level"
            boolean r8 = kotlin.jvm.internal.k.a(r7, r8)
            if (r8 != 0) goto L_0x0311
            java.lang.String r8 = "charging"
            boolean r7 = kotlin.jvm.internal.k.a(r7, r8)
            if (r7 == 0) goto L_0x02ef
        L_0x0311:
            java.lang.Object r7 = r6.getKey()
            java.lang.Object r6 = r6.getValue()
            r4.put(r7, r6)
            goto L_0x02ef
        L_0x031d:
            r0.putAll(r4)
            java.lang.String r6 = "device.battery"
            goto L_0x0192
        L_0x0324:
            java.lang.String r6 = r11.f18934g
            java.lang.String r1 = r11.f18931d
            io.sentry.S1 r7 = r11.f18936i
            java.util.concurrent.ConcurrentHashMap r8 = r11.f18933f
            kotlin.jvm.internal.k.e(r8, r4)
            r0.putAll(r8)
        L_0x0332:
            if (r6 == 0) goto L_0x0367
            int r4 = r6.length()
            if (r4 != 0) goto L_0x033b
            goto L_0x0367
        L_0x033b:
            io.sentry.rrweb.a r5 = new io.sentry.rrweb.a
            r5.<init>()
            java.util.Date r4 = r11.a()
            long r8 = r4.getTime()
            r5.f19331b = r8
            java.util.Date r11 = r11.a()
            long r8 = r11.getTime()
            double r8 = (double) r8
            double r8 = r8 / r2
            r5.f19322d = r8
            java.lang.String r11 = "default"
            r5.f19323e = r11
            r5.f19324f = r6
            r5.f19325g = r1
            r5.f19326h = r7
            java.util.concurrent.ConcurrentHashMap r11 = new java.util.concurrent.ConcurrentHashMap
            r11.<init>(r0)
            r5.f19327i = r11
        L_0x0367:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.replay.b.l(io.sentry.e):io.sentry.rrweb.b");
    }
}
