package I0;

import E1.c;
import H7.g;
import I7.w;
import J7.j;
import L7.d;
import L8.h;
import V7.a;
import android.support.v4.media.session.i;
import f8.C0963t;
import f8.C0965v;
import f8.C0966w;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;

public final class q0 {

    /* renamed from: l  reason: collision with root package name */
    public static final String[] f2382l = {"INSERT", "UPDATE", "DELETE"};

    /* renamed from: a  reason: collision with root package name */
    public final L f2383a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f2384b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f2385c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f2386d;

    /* renamed from: e  reason: collision with root package name */
    public final C0053j f2387e;

    /* renamed from: f  reason: collision with root package name */
    public final LinkedHashMap f2388f = new LinkedHashMap();

    /* renamed from: g  reason: collision with root package name */
    public final String[] f2389g;

    /* renamed from: h  reason: collision with root package name */
    public final c f2390h;

    /* renamed from: i  reason: collision with root package name */
    public final h f2391i;
    public final AtomicBoolean j = new AtomicBoolean(false);

    /* renamed from: k  reason: collision with root package name */
    public a f2392k = new b0(0);

    public q0(L l5, HashMap hashMap, HashMap hashMap2, String[] strArr, boolean z9, C0053j jVar) {
        String str;
        this.f2383a = l5;
        this.f2384b = hashMap;
        this.f2385c = hashMap2;
        this.f2386d = z9;
        this.f2387e = jVar;
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i6 = 0; i6 < length; i6++) {
            String str2 = strArr[i6];
            Locale locale = Locale.ROOT;
            String lowerCase = str2.toLowerCase(locale);
            k.e(lowerCase, "toLowerCase(...)");
            this.f2388f.put(lowerCase, Integer.valueOf(i6));
            String str3 = (String) this.f2384b.get(strArr[i6]);
            if (str3 != null) {
                str = str3.toLowerCase(locale);
                k.e(str, "toLowerCase(...)");
            } else {
                str = null;
            }
            if (str != null) {
                lowerCase = str;
            }
            strArr2[i6] = lowerCase;
        }
        this.f2389g = strArr2;
        for (Map.Entry entry : this.f2384b.entrySet()) {
            Locale locale2 = Locale.ROOT;
            String lowerCase2 = ((String) entry.getValue()).toLowerCase(locale2);
            k.e(lowerCase2, "toLowerCase(...)");
            if (this.f2388f.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                k.e(lowerCase3, "toLowerCase(...)");
                LinkedHashMap linkedHashMap = this.f2388f;
                linkedHashMap.put(lowerCase3, w.F(linkedHashMap, lowerCase2));
            }
        }
        this.f2390h = new c(this.f2389g.length);
        this.f2391i = new h(this.f2389g.length);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object a(I0.q0 r4, I0.B r5, N7.c r6) {
        /*
            r4.getClass()
            boolean r0 = r6 instanceof I0.c0
            if (r0 == 0) goto L_0x0016
            r0 = r6
            I0.c0 r0 = (I0.c0) r0
            int r1 = r0.f2285g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f2285g = r1
            goto L_0x001b
        L_0x0016:
            I0.c0 r0 = new I0.c0
            r0.<init>(r4, r6)
        L_0x001b:
            java.lang.Object r4 = r0.f2283e
            M7.a r6 = M7.a.f4149a
            int r1 = r0.f2285g
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0041
            if (r1 == r3) goto L_0x0039
            if (r1 != r2) goto L_0x0031
            java.lang.Object r5 = r0.f2282d
            java.util.Set r5 = (java.util.Set) r5
            com.bumptech.glide.c.p(r4)
            goto L_0x006d
        L_0x0031:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0039:
            java.lang.Object r5 = r0.f2282d
            I0.B r5 = (I0.B) r5
            com.bumptech.glide.c.p(r4)
            goto L_0x0057
        L_0x0041:
            com.bumptech.glide.c.p(r4)
            H6.k r4 = new H6.k
            r1 = 4
            r4.<init>(r1)
            r0.f2282d = r5
            r0.f2285g = r3
            java.lang.String r1 = "SELECT * FROM room_table_modification_log WHERE invalidated = 1"
            java.lang.Object r4 = r5.d(r1, r4, r0)
            if (r4 != r6) goto L_0x0057
            goto L_0x0070
        L_0x0057:
            java.util.Set r4 = (java.util.Set) r4
            boolean r1 = r4.isEmpty()
            if (r1 != 0) goto L_0x006f
            r0.f2282d = r4
            r0.f2285g = r2
            java.lang.String r1 = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1"
            java.lang.Object r5 = l1.C1393f.h(r5, r1, r0)
            if (r5 != r6) goto L_0x006c
            goto L_0x0070
        L_0x006c:
            r5 = r4
        L_0x006d:
            r6 = r5
            goto L_0x0070
        L_0x006f:
            r6 = r4
        L_0x0070:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.q0.a(I0.q0, I0.B, N7.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0082 A[Catch:{ all -> 0x008d }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object b(I0.q0 r7, N7.c r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof I0.h0
            if (r0 == 0) goto L_0x0016
            r0 = r8
            I0.h0 r0 = (I0.h0) r0
            int r1 = r0.f2312h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f2312h = r1
            goto L_0x001b
        L_0x0016:
            I0.h0 r0 = new I0.h0
            r0.<init>(r7, r8)
        L_0x001b:
            java.lang.Object r8 = r0.f2310f
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f2312h
            r3 = 1
            if (r2 == 0) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            io.sentry.internal.debugmeta.c r7 = r0.f2309e
            I0.q0 r0 = r0.f2308d
            com.bumptech.glide.c.p(r8)     // Catch:{ all -> 0x0030 }
            r2 = r7
            r7 = r0
            goto L_0x0079
        L_0x0030:
            r8 = move-exception
            goto L_0x0094
        L_0x0032:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003a:
            com.bumptech.glide.c.p(r8)
            I0.L r8 = r7.f2383a
            io.sentry.internal.debugmeta.c r2 = r8.f2205g
            boolean r4 = r2.g()
            I7.u r5 = I7.u.f2838a
            if (r4 == 0) goto L_0x0055
            java.util.concurrent.atomic.AtomicBoolean r4 = r7.j     // Catch:{ all -> 0x008d }
            r6 = 0
            boolean r4 = r4.compareAndSet(r3, r6)     // Catch:{ all -> 0x008d }
            if (r4 != 0) goto L_0x0057
        L_0x0052:
            r2.L()
        L_0x0055:
            r1 = r5
            goto L_0x0098
        L_0x0057:
            V7.a r4 = r7.f2392k     // Catch:{ all -> 0x008d }
            java.lang.Object r4 = r4.invoke()     // Catch:{ all -> 0x008d }
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch:{ all -> 0x008d }
            boolean r4 = r4.booleanValue()     // Catch:{ all -> 0x008d }
            if (r4 != 0) goto L_0x0066
            goto L_0x0052
        L_0x0066:
            I0.j0 r4 = new I0.j0     // Catch:{ all -> 0x008d }
            r5 = 0
            r4.<init>(r7, r5)     // Catch:{ all -> 0x008d }
            r0.f2308d = r7     // Catch:{ all -> 0x008d }
            r0.f2309e = r2     // Catch:{ all -> 0x008d }
            r0.f2312h = r3     // Catch:{ all -> 0x008d }
            java.lang.Object r8 = r8.u(r6, r4, r0)     // Catch:{ all -> 0x008d }
            if (r8 != r1) goto L_0x0079
            goto L_0x0098
        L_0x0079:
            r1 = r8
            java.util.Set r1 = (java.util.Set) r1     // Catch:{ all -> 0x008d }
            boolean r8 = r1.isEmpty()     // Catch:{ all -> 0x008d }
            if (r8 != 0) goto L_0x0090
            L8.h r8 = r7.f2391i     // Catch:{ all -> 0x008d }
            r8.y(r1)     // Catch:{ all -> 0x008d }
            I0.j r7 = r7.f2387e     // Catch:{ all -> 0x008d }
            r7.invoke(r1)     // Catch:{ all -> 0x008d }
            goto L_0x0090
        L_0x008d:
            r8 = move-exception
            r7 = r2
            goto L_0x0094
        L_0x0090:
            r2.L()
            goto L_0x0098
        L_0x0094:
            r7.L()
            throw r8
        L_0x0098:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.q0.b(I0.q0, N7.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0083  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object c(I0.q0 r12, I0.a0 r13, int r14, N7.c r15) {
        /*
            r12.getClass()
            boolean r0 = r15 instanceof I0.l0
            if (r0 == 0) goto L_0x0016
            r0 = r15
            I0.l0 r0 = (I0.l0) r0
            int r1 = r0.f2336m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f2336m = r1
            goto L_0x001b
        L_0x0016:
            I0.l0 r0 = new I0.l0
            r0.<init>(r12, r15)
        L_0x001b:
            java.lang.Object r15 = r0.f2334k
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f2336m
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x004e
            if (r2 == r4) goto L_0x0044
            if (r2 != r3) goto L_0x003c
            int r12 = r0.j
            int r13 = r0.f2333i
            int r14 = r0.f2332h
            java.lang.String[] r2 = r0.f2331g
            java.lang.String r5 = r0.f2330f
            I0.B r6 = r0.f2329e
            I0.q0 r7 = r0.f2328d
            com.bumptech.glide.c.p(r15)
            goto L_0x00df
        L_0x003c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x0044:
            int r14 = r0.f2332h
            I0.B r13 = r0.f2329e
            I0.q0 r12 = r0.f2328d
            com.bumptech.glide.c.p(r15)
            goto L_0x0074
        L_0x004e:
            com.bumptech.glide.c.p(r15)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            java.lang.String r2 = "INSERT OR IGNORE INTO room_table_modification_log VALUES("
            r15.<init>(r2)
            r15.append(r14)
            java.lang.String r2 = ", 0)"
            r15.append(r2)
            java.lang.String r15 = r15.toString()
            r0.f2328d = r12
            r0.f2329e = r13
            r0.f2332h = r14
            r0.f2336m = r4
            java.lang.Object r15 = l1.C1393f.h(r13, r15, r0)
            if (r15 != r1) goto L_0x0074
            goto L_0x00e3
        L_0x0074:
            java.lang.String[] r15 = r12.f2389g
            r15 = r15[r14]
            java.lang.String[] r2 = f2382l
            r5 = 0
            r6 = 3
            r7 = r12
            r6 = r13
            r5 = r15
            r12 = 3
            r13 = 0
        L_0x0081:
            if (r13 >= r12) goto L_0x00e1
            r15 = r2[r13]
            boolean r8 = r7.f2386d
            if (r8 == 0) goto L_0x008c
            java.lang.String r8 = "TEMP"
            goto L_0x008e
        L_0x008c:
            java.lang.String r8 = ""
        L_0x008e:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "room_table_modification_trigger_"
            r9.<init>(r10)
            r9.append(r5)
            r10 = 95
            r9.append(r10)
            r9.append(r15)
            java.lang.String r9 = r9.toString()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "CREATE "
            r10.<init>(r11)
            r10.append(r8)
            java.lang.String r8 = " TRIGGER IF NOT EXISTS `"
            r10.append(r8)
            r10.append(r9)
            java.lang.String r8 = "` AFTER "
            r10.append(r8)
            java.lang.String r8 = " ON `"
            java.lang.String r9 = "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = "
            A1.c.p(r10, r15, r8, r5, r9)
            java.lang.String r15 = " AND invalidated = 0; END"
            java.lang.String r15 = A1.c.l(r10, r14, r15)
            r0.f2328d = r7
            r0.f2329e = r6
            r0.f2330f = r5
            r0.f2331g = r2
            r0.f2332h = r14
            r0.f2333i = r13
            r0.j = r12
            r0.f2336m = r3
            java.lang.Object r15 = l1.C1393f.h(r6, r15, r0)
            if (r15 != r1) goto L_0x00df
            goto L_0x00e3
        L_0x00df:
            int r13 = r13 + r4
            goto L_0x0081
        L_0x00e1:
            H7.r r1 = H7.r.f2055a
        L_0x00e3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.q0.c(I0.q0, I0.a0, int, N7.c):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object d(I0.q0 r7, I0.a0 r8, int r9, N7.c r10) {
        /*
            r7.getClass()
            boolean r0 = r10 instanceof I0.m0
            if (r0 == 0) goto L_0x0016
            r0 = r10
            I0.m0 r0 = (I0.m0) r0
            int r1 = r0.f2345k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.f2345k = r1
            goto L_0x001b
        L_0x0016:
            I0.m0 r0 = new I0.m0
            r0.<init>(r7, r10)
        L_0x001b:
            java.lang.Object r10 = r0.f2344i
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f2345k
            r3 = 1
            if (r2 == 0) goto L_0x003e
            if (r2 != r3) goto L_0x0036
            int r7 = r0.f2343h
            int r8 = r0.f2342g
            java.lang.String[] r9 = r0.f2341f
            java.lang.String r2 = r0.f2340e
            I0.B r4 = r0.f2339d
            com.bumptech.glide.c.p(r10)
            r10 = r9
            r9 = r4
            goto L_0x008e
        L_0x0036:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003e:
            com.bumptech.glide.c.p(r10)
            java.lang.String[] r7 = r7.f2389g
            r7 = r7[r9]
            java.lang.String[] r9 = f2382l
            r10 = 0
            r2 = 3
            r2 = r7
            r10 = r9
            r7 = 3
            r9 = r8
            r8 = 0
        L_0x004e:
            if (r8 >= r7) goto L_0x0090
            r4 = r10[r8]
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "room_table_modification_trigger_"
            r5.<init>(r6)
            r5.append(r2)
            r6 = 95
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "DROP TRIGGER IF EXISTS `"
            r5.<init>(r6)
            r5.append(r4)
            r4 = 96
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r0.f2339d = r9
            r0.f2340e = r2
            r0.f2341f = r10
            r0.f2342g = r8
            r0.f2343h = r7
            r0.f2345k = r3
            java.lang.Object r4 = l1.C1393f.h(r9, r4, r0)
            if (r4 != r1) goto L_0x008e
            goto L_0x0092
        L_0x008e:
            int r8 = r8 + r3
            goto L_0x004e
        L_0x0090:
            H7.r r1 = H7.r.f2055a
        L_0x0092:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.q0.d(I0.q0, I0.a0, int, N7.c):java.lang.Object");
    }

    public final void e(C0050g gVar, C0050g gVar2) {
        k.f(gVar, "onRefreshScheduled");
        k.f(gVar2, "onRefreshCompleted");
        if (this.j.compareAndSet(false, true)) {
            gVar.invoke();
            C0966w.q(this.f2383a.i(), new C0963t(), (C0965v) null, new k0(this, gVar2, (d) null), 2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object f(N7.c r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof I0.n0
            if (r0 == 0) goto L_0x0013
            r0 = r7
            I0.n0 r0 = (I0.n0) r0
            int r1 = r0.f2360g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f2360g = r1
            goto L_0x0018
        L_0x0013:
            I0.n0 r0 = new I0.n0
            r0.<init>(r6, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f2358e
            M7.a r1 = M7.a.f4149a
            int r2 = r0.f2360g
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            io.sentry.internal.debugmeta.c r0 = r0.f2357d
            com.bumptech.glide.c.p(r7)     // Catch:{ all -> 0x0029 }
            goto L_0x0053
        L_0x0029:
            r7 = move-exception
            goto L_0x005b
        L_0x002b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0033:
            com.bumptech.glide.c.p(r7)
            I0.L r7 = r6.f2383a
            io.sentry.internal.debugmeta.c r2 = r7.f2205g
            boolean r4 = r2.g()
            if (r4 == 0) goto L_0x005f
            I0.p0 r4 = new I0.p0     // Catch:{ all -> 0x0059 }
            r5 = 0
            r4.<init>(r6, r5)     // Catch:{ all -> 0x0059 }
            r0.f2357d = r2     // Catch:{ all -> 0x0059 }
            r0.f2360g = r3     // Catch:{ all -> 0x0059 }
            r3 = 0
            java.lang.Object r7 = r7.u(r3, r4, r0)     // Catch:{ all -> 0x0059 }
            if (r7 != r1) goto L_0x0052
            return r1
        L_0x0052:
            r0 = r2
        L_0x0053:
            r0.L()
            goto L_0x005f
        L_0x0057:
            r0 = r2
            goto L_0x005b
        L_0x0059:
            r7 = move-exception
            goto L_0x0057
        L_0x005b:
            r0.L()
            throw r7
        L_0x005f:
            H7.r r7 = H7.r.f2055a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.q0.f(N7.c):java.lang.Object");
    }

    public final g g(String[] strArr) {
        j jVar = new j();
        int i6 = 0;
        for (String str : strArr) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            k.e(lowerCase, "toLowerCase(...)");
            Set set = (Set) this.f2385c.get(lowerCase);
            if (set != null) {
                jVar.addAll(set);
            } else {
                jVar.add(str);
            }
        }
        String[] strArr2 = (String[]) i.f(jVar).toArray(new String[0]);
        int length = strArr2.length;
        int[] iArr = new int[length];
        while (i6 < length) {
            String str2 = strArr2[i6];
            LinkedHashMap linkedHashMap = this.f2388f;
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            k.e(lowerCase2, "toLowerCase(...)");
            Integer num = (Integer) linkedHashMap.get(lowerCase2);
            if (num != null) {
                iArr[i6] = num.intValue();
                i6++;
            } else {
                throw new IllegalArgumentException("There is no table with name ".concat(str2));
            }
        }
        return new g(strArr2, iArr);
    }
}
