package I0;

import M0.a;
import android.content.Context;
import android.content.Intent;
import d1.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.d;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;

public final class I {

    /* renamed from: a  reason: collision with root package name */
    public final d f2175a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f2176b;

    /* renamed from: c  reason: collision with root package name */
    public final String f2177c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f2178d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final ArrayList f2179e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    public Executor f2180f;

    /* renamed from: g  reason: collision with root package name */
    public Executor f2181g;

    /* renamed from: h  reason: collision with root package name */
    public o f2182h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f2183i;
    public final J j = J.f2194a;

    /* renamed from: k  reason: collision with root package name */
    public Intent f2184k;

    /* renamed from: l  reason: collision with root package name */
    public long f2185l = -1;

    /* renamed from: m  reason: collision with root package name */
    public TimeUnit f2186m;

    /* renamed from: n  reason: collision with root package name */
    public final K f2187n = new K(0);

    /* renamed from: o  reason: collision with root package name */
    public final LinkedHashSet f2188o = new LinkedHashSet();

    /* renamed from: p  reason: collision with root package name */
    public final LinkedHashSet f2189p = new LinkedHashSet();

    /* renamed from: q  reason: collision with root package name */
    public final ArrayList f2190q = new ArrayList();

    /* renamed from: r  reason: collision with root package name */
    public boolean f2191r = true;

    /* renamed from: s  reason: collision with root package name */
    public boolean f2192s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f2193t = true;

    public I(Context context, Class cls, String str) {
        this.f2175a = u.a(cls);
        this.f2176b = context;
        this.f2177c = str;
    }

    public final void a(a... aVarArr) {
        for (a aVar : aVarArr) {
            LinkedHashSet linkedHashSet = this.f2189p;
            linkedHashSet.add(Integer.valueOf(aVar.f3901a));
            linkedHashSet.add(Integer.valueOf(aVar.f3902b));
        }
        a[] aVarArr2 = (a[]) Arrays.copyOf(aVarArr, aVarArr.length);
        K k2 = this.f2187n;
        k2.getClass();
        k.f(aVarArr2, "migrations");
        for (a a3 : aVarArr2) {
            k2.a(a3);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0276, code lost:
        throw new java.lang.IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final I0.L b() {
        /*
            r29 = this;
            r1 = r29
            java.util.concurrent.Executor r0 = r1.f2180f
            if (r0 != 0) goto L_0x0011
            java.util.concurrent.Executor r2 = r1.f2181g
            if (r2 != 0) goto L_0x0011
            E0.d r0 = q.a.f22241c
            r1.f2181g = r0
            r1.f2180f = r0
            goto L_0x0020
        L_0x0011:
            if (r0 == 0) goto L_0x001a
            java.util.concurrent.Executor r2 = r1.f2181g
            if (r2 != 0) goto L_0x001a
            r1.f2181g = r0
            goto L_0x0020
        L_0x001a:
            if (r0 != 0) goto L_0x0020
            java.util.concurrent.Executor r0 = r1.f2181g
            r1.f2180f = r0
        L_0x0020:
            java.util.LinkedHashSet r0 = r1.f2189p
            java.util.LinkedHashSet r15 = r1.f2188o
            java.lang.String r2 = "migrationStartAndEndVersions"
            kotlin.jvm.internal.k.f(r0, r2)
            java.lang.String r2 = "migrationsNotRequiredFrom"
            kotlin.jvm.internal.k.f(r15, r2)
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L_0x0063
            java.util.Iterator r0 = r0.iterator()
        L_0x0038:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0063
            java.lang.Object r2 = r0.next()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            boolean r3 = r15.contains(r3)
            if (r3 != 0) goto L_0x0053
            goto L_0x0038
        L_0x0053:
            java.lang.String r0 = "Inconsistency detected. A Migration was supplied to addMigration() that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(). Start version is: "
            java.lang.String r0 = kotlin.jvm.internal.j.e(r2, r0)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
        L_0x0063:
            d1.o r0 = r1.f2182h
            if (r0 != 0) goto L_0x006e
            F3.e r0 = new F3.e
            r2 = 13
            r0.<init>((int) r2)
        L_0x006e:
            long r2 = r1.f2185l
            r4 = 0
            r11 = 0
            int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r6 <= 0) goto L_0x0079
            r4 = 1
            goto L_0x007a
        L_0x0079:
            r4 = 0
        L_0x007a:
            java.lang.String r9 = "Required value was null."
            if (r4 == 0) goto L_0x00a2
            java.lang.String r4 = r1.f2177c
            if (r4 == 0) goto L_0x009a
            N0.b r4 = new N0.b
            java.util.concurrent.TimeUnit r5 = r1.f2186m
            if (r5 == 0) goto L_0x0094
            r4.<init>(r2, r5)
            K5.h r2 = new K5.h
            r3 = 11
            r2.<init>((java.lang.Object) r0, (java.lang.Object) r4, (int) r3)
            r5 = r2
            goto L_0x00a3
        L_0x0094:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r9)
            throw r0
        L_0x009a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Cannot create auto-closing database for an in-memory database."
            r0.<init>(r2)
            throw r0
        L_0x00a2:
            r5 = r0
        L_0x00a3:
            I0.a r0 = new I0.a
            java.util.ArrayList r7 = r1.f2178d
            boolean r8 = r1.f2183i
            I0.J r2 = r1.j
            r2.getClass()
            android.content.Context r3 = r1.f2176b
            java.lang.String r6 = "context"
            kotlin.jvm.internal.k.f(r3, r6)
            I0.J r4 = I0.J.f2194a
            r24 = 0
            if (r2 == r4) goto L_0x00be
        L_0x00bb:
            r25 = r2
            goto L_0x00db
        L_0x00be:
            java.lang.String r2 = "activity"
            java.lang.Object r2 = r3.getSystemService(r2)
            boolean r4 = r2 instanceof android.app.ActivityManager
            if (r4 == 0) goto L_0x00cb
            android.app.ActivityManager r2 = (android.app.ActivityManager) r2
            goto L_0x00cd
        L_0x00cb:
            r2 = r24
        L_0x00cd:
            if (r2 == 0) goto L_0x00d8
            boolean r2 = r2.isLowRamDevice()
            if (r2 != 0) goto L_0x00d8
            I0.J r2 = I0.J.f2196c
            goto L_0x00bb
        L_0x00d8:
            I0.J r2 = I0.J.f2195b
            goto L_0x00bb
        L_0x00db:
            java.util.concurrent.Executor r2 = r1.f2180f
            if (r2 == 0) goto L_0x05cc
            java.util.concurrent.Executor r4 = r1.f2181g
            if (r4 == 0) goto L_0x05c5
            android.content.Intent r12 = r1.f2184k
            boolean r13 = r1.f2191r
            boolean r14 = r1.f2192s
            java.util.ArrayList r10 = r1.f2179e
            r19 = r10
            java.util.ArrayList r10 = r1.f2190q
            r20 = r10
            r17 = 0
            r18 = 0
            java.lang.String r10 = r1.f2177c
            r26 = r4
            r4 = r10
            I0.K r10 = r1.f2187n
            r27 = r6
            r6 = r10
            r16 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r10 = r2
            r2 = r0
            r28 = r9
            r9 = r25
            r11 = r26
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            boolean r2 = r1.f2193t
            r0.f2279v = r2
            kotlin.jvm.internal.d r2 = r1.f2175a
            java.lang.Class r2 = com.google.android.gms.internal.measurement.A1.k(r2)
            java.lang.Package r3 = r2.getPackage()
            if (r3 == 0) goto L_0x0128
            java.lang.String r3 = r3.getName()
            if (r3 != 0) goto L_0x012a
        L_0x0128:
            java.lang.String r3 = ""
        L_0x012a:
            java.lang.String r4 = r2.getCanonicalName()
            kotlin.jvm.internal.k.c(r4)
            int r5 = r3.length()
            if (r5 != 0) goto L_0x0139
            r6 = 1
            goto L_0x0148
        L_0x0139:
            int r5 = r3.length()
            r6 = 1
            int r5 = r5 + r6
            java.lang.String r4 = r4.substring(r5)
            java.lang.String r5 = "substring(...)"
            kotlin.jvm.internal.k.e(r4, r5)
        L_0x0148:
            r5 = 46
            r7 = 95
            java.lang.String r4 = r4.replace(r5, r7)
            java.lang.String r7 = "replace(...)"
            kotlin.jvm.internal.k.e(r4, r7)
            java.lang.String r7 = "_Impl"
            java.lang.String r4 = r4.concat(r7)
            int r7 = r3.length()     // Catch:{ ClassNotFoundException -> 0x056e, IllegalAccessException -> 0x056c, InstantiationException -> 0x056a }
            if (r7 != 0) goto L_0x0163
            r3 = r4
            goto L_0x0175
        L_0x0163:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ ClassNotFoundException -> 0x056e, IllegalAccessException -> 0x056c, InstantiationException -> 0x056a }
            r7.<init>()     // Catch:{ ClassNotFoundException -> 0x056e, IllegalAccessException -> 0x056c, InstantiationException -> 0x056a }
            r7.append(r3)     // Catch:{ ClassNotFoundException -> 0x056e, IllegalAccessException -> 0x056c, InstantiationException -> 0x056a }
            r7.append(r5)     // Catch:{ ClassNotFoundException -> 0x056e, IllegalAccessException -> 0x056c, InstantiationException -> 0x056a }
            r7.append(r4)     // Catch:{ ClassNotFoundException -> 0x056e, IllegalAccessException -> 0x056c, InstantiationException -> 0x056a }
            java.lang.String r3 = r7.toString()     // Catch:{ ClassNotFoundException -> 0x056e, IllegalAccessException -> 0x056c, InstantiationException -> 0x056a }
        L_0x0175:
            java.lang.ClassLoader r5 = r2.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x056e, IllegalAccessException -> 0x056c, InstantiationException -> 0x056a }
            java.lang.Class r3 = java.lang.Class.forName(r3, r6, r5)     // Catch:{ ClassNotFoundException -> 0x056e, IllegalAccessException -> 0x056c, InstantiationException -> 0x056a }
            java.lang.String r5 = "null cannot be cast to non-null type java.lang.Class<T of androidx.room.util.KClassUtil.findAndInstantiateDatabaseImpl>"
            kotlin.jvm.internal.k.d(r3, r5)     // Catch:{ ClassNotFoundException -> 0x056e, IllegalAccessException -> 0x056c, InstantiationException -> 0x056a }
            r5 = 0
            java.lang.Class[] r7 = new java.lang.Class[r5]     // Catch:{ ClassNotFoundException -> 0x056e, IllegalAccessException -> 0x056c, InstantiationException -> 0x056a }
            java.lang.reflect.Constructor r3 = r3.getDeclaredConstructor(r7)     // Catch:{ ClassNotFoundException -> 0x056e, IllegalAccessException -> 0x056c, InstantiationException -> 0x056a }
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ ClassNotFoundException -> 0x056e, IllegalAccessException -> 0x056c, InstantiationException -> 0x056a }
            java.lang.Object r2 = r3.newInstance(r7)     // Catch:{ ClassNotFoundException -> 0x056e, IllegalAccessException -> 0x056c, InstantiationException -> 0x056a }
            I0.L r2 = (I0.L) r2
            r2.getClass()
            boolean r3 = r0.f2279v
            r2.f2209l = r3
            H0.J r3 = r2.e()     // Catch:{ f -> 0x01a2 }
            java.lang.String r4 = "null cannot be cast to non-null type androidx.room.RoomOpenDelegate"
            kotlin.jvm.internal.k.d(r3, r4)     // Catch:{ f -> 0x01a2 }
            goto L_0x01a5
        L_0x01a2:
            r3 = r24
        L_0x01a5:
            if (r3 != 0) goto L_0x01b3
            I0.G r3 = new I0.G
            I0.H r4 = new I0.H
            r7 = 1
            r4.<init>(r2, r7)
            r3.<init>((I0.C0044a) r0, (I0.H) r4)
            goto L_0x01b9
        L_0x01b3:
            I0.G r4 = new I0.G
            r4.<init>((I0.C0044a) r0, (H0.J) r3)
            r3 = r4
        L_0x01b9:
            r2.f2203e = r3
            I0.n r3 = r2.d()
            r2.f2204f = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.util.Set r4 = r2.l()
            java.util.ArrayList r7 = new java.util.ArrayList
            int r8 = I7.o.L(r4)
            r7.<init>(r8)
            java.util.Iterator r4 = r4.iterator()
        L_0x01d7:
            boolean r8 = r4.hasNext()
            java.lang.String r9 = "<this>"
            if (r8 == 0) goto L_0x01f0
            java.lang.Object r8 = r4.next()
            java.lang.Class r8 = (java.lang.Class) r8
            kotlin.jvm.internal.k.f(r8, r9)
            kotlin.jvm.internal.d r8 = kotlin.jvm.internal.u.a(r8)
            r7.add(r8)
            goto L_0x01d7
        L_0x01f0:
            java.util.Set r4 = I7.n.s0(r7)
            java.util.List r7 = r0.f2275r
            int r8 = r7.size()
            boolean[] r10 = new boolean[r8]
            java.util.Iterator r4 = r4.iterator()
        L_0x0200:
            boolean r11 = r4.hasNext()
            r12 = -1
            if (r11 == 0) goto L_0x025b
            java.lang.Object r11 = r4.next()
            b8.c r11 = (b8.C0415c) r11
            int r13 = r7.size()
            int r13 = r13 + r12
            if (r13 < 0) goto L_0x022d
        L_0x0214:
            int r14 = r13 + -1
            java.lang.Object r15 = r7.get(r13)
            r5 = r11
            kotlin.jvm.internal.d r5 = (kotlin.jvm.internal.d) r5
            boolean r5 = r5.e(r15)
            if (r5 == 0) goto L_0x0227
            r10[r13] = r6
            r12 = r13
            goto L_0x022d
        L_0x0227:
            if (r14 >= 0) goto L_0x022a
            goto L_0x022d
        L_0x022a:
            r13 = r14
            r5 = 0
            goto L_0x0214
        L_0x022d:
            if (r12 < 0) goto L_0x0238
            java.lang.Object r5 = r7.get(r12)
            r3.put(r11, r5)
            r5 = 0
            goto L_0x0200
        L_0x0238:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "A required auto migration spec ("
            r0.<init>(r2)
            kotlin.jvm.internal.d r11 = (kotlin.jvm.internal.d) r11
            java.lang.String r2 = r11.c()
            r0.append(r2)
            java.lang.String r2 = ") is missing in the database configuration."
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
        L_0x025b:
            int r4 = r7.size()
            int r4 = r4 + r12
            if (r4 < 0) goto L_0x0277
        L_0x0262:
            int r5 = r4 + -1
            if (r4 >= r8) goto L_0x026f
            boolean r4 = r10[r4]
            if (r4 == 0) goto L_0x026f
            if (r5 >= 0) goto L_0x026d
            goto L_0x0277
        L_0x026d:
            r4 = r5
            goto L_0x0262
        L_0x026f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder."
            r0.<init>(r2)
            throw r0
        L_0x0277:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            int r5 = r3.size()
            int r5 = I7.w.H(r5)
            r4.<init>(r5)
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L_0x028c:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x02aa
            java.lang.Object r5 = r3.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r7 = r5.getKey()
            b8.c r7 = (b8.C0415c) r7
            java.lang.Class r7 = com.google.android.gms.internal.measurement.A1.k(r7)
            java.lang.Object r5 = r5.getValue()
            r4.put(r7, r5)
            goto L_0x028c
        L_0x02aa:
            java.util.List r3 = r2.h(r4)
            java.util.Iterator r3 = r3.iterator()
        L_0x02b2:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x02ee
            java.lang.Object r4 = r3.next()
            M0.a r4 = (M0.a) r4
            int r5 = r4.f3901a
            I0.K r7 = r0.f2262d
            java.util.LinkedHashMap r8 = r7.f2198a
            java.lang.Integer r10 = java.lang.Integer.valueOf(r5)
            boolean r10 = r8.containsKey(r10)
            if (r10 == 0) goto L_0x02e7
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object r5 = r8.get(r5)
            java.util.Map r5 = (java.util.Map) r5
            if (r5 != 0) goto L_0x02dc
            I7.t r5 = I7.t.f2837a
        L_0x02dc:
            int r8 = r4.f3902b
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            boolean r11 = r5.containsKey(r8)
            goto L_0x02e8
        L_0x02e7:
            r11 = 0
        L_0x02e8:
            if (r11 != 0) goto L_0x02b2
            r7.a(r4)
            goto L_0x02b2
        L_0x02ee:
            java.util.Map r3 = r2.m()
            java.util.Set r3 = r3.entrySet()
            int r4 = I7.o.L(r3)
            int r4 = I7.w.H(r4)
            r5 = 16
            if (r4 >= r5) goto L_0x0304
            r4 = 16
        L_0x0304:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>(r4)
            java.util.Iterator r3 = r3.iterator()
        L_0x030d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0354
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r7 = r4.getKey()
            java.lang.Class r7 = (java.lang.Class) r7
            java.lang.Object r4 = r4.getValue()
            java.util.List r4 = (java.util.List) r4
            kotlin.jvm.internal.k.f(r7, r9)
            kotlin.jvm.internal.d r7 = kotlin.jvm.internal.u.a(r7)
            java.util.ArrayList r8 = new java.util.ArrayList
            int r10 = I7.o.L(r4)
            r8.<init>(r10)
            java.util.Iterator r4 = r4.iterator()
        L_0x0339:
            boolean r10 = r4.hasNext()
            if (r10 == 0) goto L_0x0350
            java.lang.Object r10 = r4.next()
            java.lang.Class r10 = (java.lang.Class) r10
            kotlin.jvm.internal.k.f(r10, r9)
            kotlin.jvm.internal.d r10 = kotlin.jvm.internal.u.a(r10)
            r8.add(r10)
            goto L_0x0339
        L_0x0350:
            r5.put(r7, r8)
            goto L_0x030d
        L_0x0354:
            java.util.List r3 = r0.f2274q
            int r4 = r3.size()
            boolean[] r4 = new boolean[r4]
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L_0x0364:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x03f2
            java.lang.Object r7 = r5.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r8 = r7.getKey()
            b8.c r8 = (b8.C0415c) r8
            java.lang.Object r7 = r7.getValue()
            java.util.List r7 = (java.util.List) r7
            java.util.Iterator r7 = r7.iterator()
        L_0x0380:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L_0x0364
            java.lang.Object r9 = r7.next()
            b8.c r9 = (b8.C0415c) r9
            int r10 = r3.size()
            int r10 = r10 + r12
            if (r10 < 0) goto L_0x03aa
        L_0x0393:
            int r11 = r10 + -1
            java.lang.Object r13 = r3.get(r10)
            r14 = r9
            kotlin.jvm.internal.d r14 = (kotlin.jvm.internal.d) r14
            boolean r13 = r14.e(r13)
            if (r13 == 0) goto L_0x03a5
            r4[r10] = r6
            goto L_0x03ab
        L_0x03a5:
            if (r11 >= 0) goto L_0x03a8
            goto L_0x03aa
        L_0x03a8:
            r10 = r11
            goto L_0x0393
        L_0x03aa:
            r10 = -1
        L_0x03ab:
            if (r10 < 0) goto L_0x03c1
            java.lang.Object r10 = r3.get(r10)
            java.lang.String r11 = "kclass"
            kotlin.jvm.internal.k.f(r9, r11)
            java.lang.String r11 = "converter"
            kotlin.jvm.internal.k.f(r10, r11)
            java.util.LinkedHashMap r11 = r2.f2208k
            r11.put(r9, r10)
            goto L_0x0380
        L_0x03c1:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "A required type converter ("
            r0.<init>(r2)
            kotlin.jvm.internal.d r9 = (kotlin.jvm.internal.d) r9
            java.lang.String r2 = r9.c()
            r0.append(r2)
            java.lang.String r2 = ") for "
            r0.append(r2)
            kotlin.jvm.internal.d r8 = (kotlin.jvm.internal.d) r8
            java.lang.String r2 = r8.c()
            r0.append(r2)
            java.lang.String r2 = " is missing in the database configuration."
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r2.<init>(r0)
            throw r2
        L_0x03f2:
            int r5 = r3.size()
            int r5 = r5 + r12
            if (r5 < 0) goto L_0x0421
        L_0x03f9:
            int r7 = r5 + -1
            boolean r8 = r4[r5]
            if (r8 == 0) goto L_0x0404
            if (r7 >= 0) goto L_0x0402
            goto L_0x0421
        L_0x0402:
            r5 = r7
            goto L_0x03f9
        L_0x0404:
            java.lang.Object r0 = r3.get(r5)
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Unexpected type converter "
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder."
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2.<init>(r0)
            throw r2
        L_0x0421:
            java.lang.String r3 = "coroutineScope"
            L7.i r4 = r0.f2278u
            if (r4 == 0) goto L_0x0491
            L7.e r5 = L7.e.f3821a
            L7.g r5 = r4.u(r5)
            java.lang.String r7 = "null cannot be cast to non-null type kotlinx.coroutines.CoroutineDispatcher"
            kotlin.jvm.internal.k.d(r5, r7)
            f8.r r5 = (f8.r) r5
            boolean r7 = r5 instanceof f8.P
            if (r7 == 0) goto L_0x043c
            r7 = r5
            f8.P r7 = (f8.P) r7
            goto L_0x043e
        L_0x043c:
            r7 = r24
        L_0x043e:
            if (r7 == 0) goto L_0x0446
            java.util.concurrent.Executor r7 = r7.q0()
            if (r7 != 0) goto L_0x044b
        L_0x0446:
            f8.E r7 = new f8.E
            r7.<init>(r5)
        L_0x044b:
            r2.f2201c = r7
            I0.Y r8 = new I0.Y
            r8.<init>((java.util.concurrent.Executor) r7)
            r2.f2202d = r8
            f8.s r7 = f8.C0962s.f16272b
            L7.g r7 = r4.u(r7)
            f8.X r7 = (f8.X) r7
            f8.l0 r8 = new f8.l0
            r8.<init>(r7)
            L7.i r4 = r4.o(r8)
            k8.d r4 = f8.C0966w.b(r4)
            r2.f2199a = r4
            boolean r4 = r2.n()
            if (r4 == 0) goto L_0x0484
            k8.d r4 = r2.f2199a
            if (r4 == 0) goto L_0x0480
            f8.r r5 = r5.p0(r6)
            L7.i r4 = r4.f20275a
            L7.i r4 = r4.o(r5)
            goto L_0x048a
        L_0x0480:
            kotlin.jvm.internal.k.m(r3)
            throw r24
        L_0x0484:
            k8.d r4 = r2.f2199a
            if (r4 == 0) goto L_0x048d
            L7.i r4 = r4.f20275a
        L_0x048a:
            r2.f2200b = r4
            goto L_0x04c4
        L_0x048d:
            kotlin.jvm.internal.k.m(r3)
            throw r24
        L_0x0491:
            java.util.concurrent.Executor r4 = r0.f2266h
            r2.f2201c = r4
            I0.Y r4 = new I0.Y
            java.util.concurrent.Executor r5 = r0.f2267i
            r4.<init>((java.util.concurrent.Executor) r5)
            r2.f2202d = r4
            java.util.concurrent.Executor r4 = r2.f2201c
            if (r4 == 0) goto L_0x0564
            f8.r r4 = f8.C0966w.j(r4)
            f8.l0 r5 = f8.C0966w.d()
            L7.i r4 = Q2.e.w(r4, r5)
            k8.d r4 = f8.C0966w.b(r4)
            r2.f2199a = r4
            I0.Y r5 = r2.f2202d
            if (r5 == 0) goto L_0x055e
            f8.r r5 = f8.C0966w.j(r5)
            L7.i r4 = r4.f20275a
            L7.i r4 = r4.o(r5)
            r2.f2200b = r4
        L_0x04c4:
            boolean r4 = r0.f2264f
            r2.f2206h = r4
            I0.G r4 = r2.f2203e
            java.lang.String r5 = "connectionManager"
            if (r4 == 0) goto L_0x055a
            S0.e r4 = r4.c()
            if (r4 != 0) goto L_0x04d7
        L_0x04d4:
            r4 = r24
            goto L_0x04e7
        L_0x04d7:
            boolean r6 = r4 instanceof N0.i
            if (r6 == 0) goto L_0x04dc
            goto L_0x04e7
        L_0x04dc:
            boolean r6 = r4 instanceof I0.C0045b
            if (r6 == 0) goto L_0x04d4
            I0.b r4 = (I0.C0045b) r4
            S0.e r4 = r4.b()
            goto L_0x04d7
        L_0x04e7:
            N0.i r4 = (N0.i) r4
            I0.G r4 = r2.f2203e
            if (r4 == 0) goto L_0x0556
            S0.e r4 = r4.c()
            if (r4 != 0) goto L_0x04f6
        L_0x04f3:
            r4 = r24
            goto L_0x0506
        L_0x04f6:
            boolean r5 = r4 instanceof N0.h
            if (r5 == 0) goto L_0x04fb
            goto L_0x0506
        L_0x04fb:
            boolean r5 = r4 instanceof I0.C0045b
            if (r5 == 0) goto L_0x04f3
            I0.b r4 = (I0.C0045b) r4
            S0.e r4 = r4.b()
            goto L_0x04f6
        L_0x0506:
            N0.h r4 = (N0.h) r4
            if (r4 == 0) goto L_0x0530
            N0.b r4 = r4.f4187b
            r2.f2207i = r4
            k8.d r5 = r2.f2199a
            if (r5 == 0) goto L_0x052c
            r4.f4166b = r5
            I0.n r8 = r2.j()
            r8.f2351f = r4
            I0.l r3 = new I0.l
            java.lang.Class<I0.n> r9 = I0.C0057n.class
            java.lang.String r10 = "onAutoCloseCallback"
            r7 = 0
            java.lang.String r11 = "onAutoCloseCallback()V"
            r12 = 0
            r13 = 0
            r6 = r3
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            r4.f4167c = r3
            goto L_0x0530
        L_0x052c:
            kotlin.jvm.internal.k.m(r3)
            throw r24
        L_0x0530:
            android.content.Intent r3 = r0.j
            if (r3 == 0) goto L_0x0555
            java.lang.String r4 = r0.f2260b
            if (r4 == 0) goto L_0x054d
            I0.n r5 = r2.j()
            android.content.Context r0 = r0.f2259a
            r6 = r27
            kotlin.jvm.internal.k.f(r0, r6)
            r5.j = r3
            I0.v r3 = new I0.v
            r3.<init>(r0, r4, r5)
            r5.f2355k = r3
            goto L_0x0555
        L_0x054d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r2 = r28
            r0.<init>(r2)
            throw r0
        L_0x0555:
            return r2
        L_0x0556:
            kotlin.jvm.internal.k.m(r5)
            throw r24
        L_0x055a:
            kotlin.jvm.internal.k.m(r5)
            throw r24
        L_0x055e:
            java.lang.String r0 = "internalTransactionExecutor"
            kotlin.jvm.internal.k.m(r0)
            throw r24
        L_0x0564:
            java.lang.String r0 = "internalQueryExecutor"
            kotlin.jvm.internal.k.m(r0)
            throw r24
        L_0x056a:
            r0 = move-exception
            goto L_0x0570
        L_0x056c:
            r0 = move-exception
            goto L_0x0588
        L_0x056e:
            r0 = move-exception
            goto L_0x05a0
        L_0x0570:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Failed to create an instance of "
            r4.<init>(r5)
            java.lang.String r2 = r2.getCanonicalName()
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.<init>(r2, r0)
            throw r3
        L_0x0588:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Cannot access the constructor "
            r4.<init>(r5)
            java.lang.String r2 = r2.getCanonicalName()
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.<init>(r2, r0)
            throw r3
        L_0x05a0:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Cannot find implementation for "
            r5.<init>(r6)
            java.lang.String r2 = r2.getCanonicalName()
            r5.append(r2)
            java.lang.String r2 = ". "
            r5.append(r2)
            r5.append(r4)
            java.lang.String r2 = " does not exist. Is Room annotation processor correctly configured?"
            r5.append(r2)
            java.lang.String r2 = r5.toString()
            r3.<init>(r2, r0)
            throw r3
        L_0x05c5:
            r2 = r9
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r2)
            throw r0
        L_0x05cc:
            r2 = r9
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.I.b():I0.L");
    }

    public I setAutoCloseTimeout(long j5, TimeUnit timeUnit) {
        k.f(timeUnit, "autoCloseTimeUnit");
        if (j5 >= 0) {
            this.f2185l = j5;
            this.f2186m = timeUnit;
            return this;
        }
        throw new IllegalArgumentException("autoCloseTimeout must be >= 0");
    }

    public final I setInMemoryTrackingMode(boolean z9) {
        this.f2193t = z9;
        return this;
    }

    public I setMultiInstanceInvalidationServiceIntent(Intent intent) {
        k.f(intent, "invalidationServiceIntent");
        if (this.f2177c == null) {
            intent = null;
        }
        this.f2184k = intent;
        return this;
    }
}
