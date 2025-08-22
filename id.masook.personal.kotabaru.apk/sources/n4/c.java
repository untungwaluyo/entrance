package N4;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f4282a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final Map f4283b = Collections.synchronizedMap(new LinkedHashMap());

    public static a a(d dVar) {
        Map map = f4283b;
        k.e(map, "dependencies");
        Object obj = map.get(dVar);
        if (obj != null) {
            return (a) obj;
        }
        throw new IllegalStateException("Cannot get dependency " + dVar + ". Dependencies should be added at class load time.");
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: N4.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: n8.d} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(N7.c r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof N4.b
            if (r0 == 0) goto L_0x0013
            r0 = r11
            N4.b r0 = (N4.b) r0
            int r1 = r0.f4281l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f4281l = r1
            goto L_0x0018
        L_0x0013:
            N4.b r0 = new N4.b
            r0.<init>(r10, r11)
        L_0x0018:
            java.lang.Object r11 = r0.j
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f4281l
            r3 = 1
            if (r2 == 0) goto L_0x003b
            if (r2 != r3) goto L_0x0033
            java.lang.Object r2 = r0.f4279i
            java.util.Map r4 = r0.f4278h
            n8.a r5 = r0.f4277g
            N4.d r6 = r0.f4276f
            java.util.Iterator r7 = r0.f4275e
            java.util.Map r8 = r0.f4274d
            com.bumptech.glide.c.p(r11)
            goto L_0x0091
        L_0x0033:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x003b:
            com.bumptech.glide.c.p(r11)
            java.util.Map r11 = f4283b
            java.lang.String r2 = "dependencies"
            kotlin.jvm.internal.k.e(r11, r2)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            int r4 = r11.size()
            int r4 = I7.w.H(r4)
            r2.<init>(r4)
            java.util.Set r11 = r11.entrySet()
            java.util.Iterator r11 = r11.iterator()
            r7 = r11
            r4 = r2
        L_0x005c:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto L_0x00c5
            java.lang.Object r11 = r7.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r2 = r11.getKey()
            java.lang.Object r5 = r11.getKey()
            r6 = r5
            N4.d r6 = (N4.d) r6
            java.lang.Object r11 = r11.getValue()
            N4.a r11 = (N4.a) r11
            n8.d r5 = r11.f4272a
            r0.f4274d = r4
            r0.f4275e = r7
            r0.f4276f = r6
            r0.f4277g = r5
            r0.f4278h = r4
            r0.f4279i = r2
            r0.f4281l = r3
            java.lang.Object r11 = r5.b(r0)
            if (r11 != r1) goto L_0x0090
            return r1
        L_0x0090:
            r8 = r4
        L_0x0091:
            r11 = 0
            java.lang.String r9 = "subscriberName"
            kotlin.jvm.internal.k.f(r6, r9)     // Catch:{ all -> 0x00c0 }
            N4.a r9 = a(r6)     // Catch:{ all -> 0x00c0 }
            h4.j r9 = r9.f4273b     // Catch:{ all -> 0x00c0 }
            if (r9 == 0) goto L_0x00a7
            r5.a(r11)
            r4.put(r2, r9)
            r4 = r8
            goto L_0x005c
        L_0x00a7:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00c0 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00c0 }
            java.lang.String r2 = "Subscriber "
            r1.<init>(r2)     // Catch:{ all -> 0x00c0 }
            r1.append(r6)     // Catch:{ all -> 0x00c0 }
            java.lang.String r2 = " has not been registered."
            r1.append(r2)     // Catch:{ all -> 0x00c0 }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00c0 }
            r0.<init>(r1)     // Catch:{ all -> 0x00c0 }
            throw r0     // Catch:{ all -> 0x00c0 }
        L_0x00c0:
            r0 = move-exception
            r5.a(r11)
            throw r0
        L_0x00c5:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: N4.c.b(N7.c):java.lang.Object");
    }
}
