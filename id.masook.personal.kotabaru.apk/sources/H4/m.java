package h4;

import D8.a;
import E1.c;
import I2.C0075g;
import V2.n;
import a.C0252a;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.support.v4.media.session.h;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import b3.B;
import com.facebook.stetho.common.Utf8Charset;
import com.google.android.material.datepicker.C0648c;
import d1.g;
import d4.C0845a;
import e4.C0869a;
import e4.C0870b;
import e4.C0871c;
import f3.C0933j;
import f3.C0934k;
import f3.C0937n;
import f3.C0939p;
import i4.C1117a;
import i4.C1120d;
import j4.C1293c;
import j4.C1294d;
import j4.C1295e;
import j4.l;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import k4.C1322A;
import k4.C1323B;
import k4.C1348l0;
import k4.C1350m0;
import k4.C1352n0;
import k4.C1354o0;
import k4.I;
import k4.J;
import k4.K;
import k4.O0;
import n4.C1443a;
import n4.C1444b;

public final class m {

    /* renamed from: r  reason: collision with root package name */
    public static final h f16962r = new h(1);

    /* renamed from: s  reason: collision with root package name */
    public static final Charset f16963s = Charset.forName(Utf8Charset.NAME);

    /* renamed from: a  reason: collision with root package name */
    public final Context f16964a;

    /* renamed from: b  reason: collision with root package name */
    public final a f16965b;

    /* renamed from: c  reason: collision with root package name */
    public final n f16966c;

    /* renamed from: d  reason: collision with root package name */
    public final C1444b f16967d;

    /* renamed from: e  reason: collision with root package name */
    public final C1120d f16968e;

    /* renamed from: f  reason: collision with root package name */
    public final y f16969f;

    /* renamed from: g  reason: collision with root package name */
    public final C1444b f16970g;

    /* renamed from: h  reason: collision with root package name */
    public final C0648c f16971h;

    /* renamed from: i  reason: collision with root package name */
    public final C1295e f16972i;
    public final C0870b j;

    /* renamed from: k  reason: collision with root package name */
    public final C0845a f16973k;

    /* renamed from: l  reason: collision with root package name */
    public final j f16974l;

    /* renamed from: m  reason: collision with root package name */
    public final C0075g f16975m;

    /* renamed from: n  reason: collision with root package name */
    public t f16976n;

    /* renamed from: o  reason: collision with root package name */
    public final C0933j f16977o = new C0933j();

    /* renamed from: p  reason: collision with root package name */
    public final C0933j f16978p = new C0933j();

    /* renamed from: q  reason: collision with root package name */
    public final C0933j f16979q = new C0933j();

    public m(Context context, y yVar, a aVar, C1444b bVar, n nVar, C0648c cVar, C1444b bVar2, C1295e eVar, C0075g gVar, C0870b bVar3, C0845a aVar2, j jVar, C1120d dVar) {
        new AtomicBoolean(false);
        this.f16964a = context;
        this.f16969f = yVar;
        this.f16965b = aVar;
        this.f16970g = bVar;
        this.f16966c = nVar;
        this.f16971h = cVar;
        this.f16967d = bVar2;
        this.f16972i = eVar;
        this.j = bVar3;
        this.f16973k = aVar2;
        this.f16974l = jVar;
        this.f16975m = gVar;
        this.f16968e = dVar;
    }

    public static C0939p a(m mVar) {
        C0939p pVar;
        mVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (File file : C1444b.e(((File) mVar.f16970g.f20837c).listFiles(f16962r))) {
            try {
                long parseLong = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    pVar = C0252a.q((Object) null);
                } catch (ClassNotFoundException unused) {
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    pVar = C0252a.g(new ScheduledThreadPoolExecutor(1), new l(mVar, parseLong));
                }
                arrayList.add(pVar);
            } catch (NumberFormatException unused2) {
                file.getName();
            }
            file.delete();
        }
        return C0252a.C(arrayList);
    }

    /* JADX WARNING: type inference failed for: r10v14, types: [java.lang.Object, k4.C] */
    /* JADX WARNING: type inference failed for: r13v43, types: [java.lang.Object, k4.O] */
    /* JADX WARNING: type inference failed for: r2v2, types: [java.lang.Object, k4.C] */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00e6, code lost:
        r11 = r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00e8, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:?, code lost:
        j4.g.f(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00f1, code lost:
        h4.g.b(r14);
        r15 = java.util.Collections.emptyList();
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:30:0x00ee */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x035c  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x0364  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01a0  */
    /* JADX WARNING: Removed duplicated region for block: B:96:0x0299  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(boolean r30, g6.C1000p r31, boolean r32) {
        /*
            r29 = this;
            r1 = r29
            r2 = r30
            i4.C1120d.a()
            java.util.ArrayList r3 = new java.util.ArrayList
            I2.g r0 = r1.f16975m
            java.lang.Object r0 = r0.f2500b
            n4.a r0 = (n4.C1443a) r0
            java.util.NavigableSet r0 = r0.c()
            r3.<init>(r0)
            int r0 = r3.size()
            r4 = 2
            if (r0 > r2) goto L_0x0023
            java.lang.String r0 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r0, r4)
            return
        L_0x0023:
            java.lang.Object r0 = r3.get(r2)
            r5 = r0
            java.lang.String r5 = (java.lang.String) r5
            r6 = 4
            r8 = 1
            r9 = 3
            r10 = 0
            if (r32 == 0) goto L_0x0382
            p4.a r0 = r31.b()
            J1.j r0 = r0.f22191b
            boolean r0 = r0.f3000b
            if (r0 == 0) goto L_0x0382
            int r0 = android.os.Build.VERSION.SDK_INT
            r12 = 30
            if (r0 < r12) goto L_0x0378
            android.content.Context r0 = r1.f16964a
            java.lang.String r12 = "activity"
            java.lang.Object r0 = r0.getSystemService(r12)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            java.util.List r0 = r0.getHistoricalProcessExitReasons((java.lang.String) null, 0, 0)
            int r12 = r0.size()
            if (r12 == 0) goto L_0x036e
            j4.e r12 = new j4.e
            n4.b r13 = r1.f16970g
            r12.<init>(r13)
            b3.A r14 = j4.C1295e.f19680c
            r12.f19682b = r14
            if (r5 != 0) goto L_0x0062
            goto L_0x006f
        L_0x0062:
            java.lang.String r14 = "userlog"
            java.io.File r13 = r13.b(r5, r14)
            j4.l r14 = new j4.l
            r14.<init>(r13)
            r12.f19682b = r14
        L_0x006f:
            n4.b r13 = r1.f16970g
            i4.d r14 = r1.f16968e
            j4.g r15 = new j4.g
            r15.<init>(r13)
            n4.b r11 = new n4.b
            r11.<init>(r5, r13, r14)
            java.lang.Object r14 = r11.f20838d
            E1.c r14 = (E1.c) r14
            java.lang.Object r14 = r14.f908d
            java.util.concurrent.atomic.AtomicMarkableReference r14 = (java.util.concurrent.atomic.AtomicMarkableReference) r14
            java.lang.Object r14 = r14.getReference()
            j4.d r14 = (j4.C1294d) r14
            java.util.Map r7 = r15.c(r5, r10)
            r14.d(r7)
            java.lang.Object r7 = r11.f20839e
            E1.c r7 = (E1.c) r7
            java.lang.Object r7 = r7.f908d
            java.util.concurrent.atomic.AtomicMarkableReference r7 = (java.util.concurrent.atomic.AtomicMarkableReference) r7
            java.lang.Object r7 = r7.getReference()
            j4.d r7 = (j4.C1294d) r7
            java.util.Map r14 = r15.c(r5, r8)
            r7.d(r14)
            java.lang.Object r7 = r11.f20841g
            java.util.concurrent.atomic.AtomicMarkableReference r7 = (java.util.concurrent.atomic.AtomicMarkableReference) r7
            java.lang.String r14 = r15.d(r5)
            r7.set(r14, r10)
            java.lang.Object r7 = r11.f20840f
            j4.n r7 = (j4.n) r7
            java.lang.String r14 = "rollouts-state"
            java.io.File r13 = r13.b(r5, r14)
            boolean r14 = r13.exists()
            if (r14 == 0) goto L_0x00fd
            long r14 = r13.length()
            r17 = 0
            int r19 = (r14 > r17 ? 1 : (r14 == r17 ? 0 : -1))
            if (r19 != 0) goto L_0x00cd
            goto L_0x00fd
        L_0x00cd:
            java.io.FileInputStream r14 = new java.io.FileInputStream     // Catch:{ Exception -> 0x00ed, all -> 0x00ea }
            r14.<init>(r13)     // Catch:{ Exception -> 0x00ed, all -> 0x00ea }
            java.lang.String r15 = h4.g.i(r14)     // Catch:{ Exception -> 0x00ee }
            java.util.ArrayList r15 = j4.g.b(r15)     // Catch:{ Exception -> 0x00ee }
            r15.toString()     // Catch:{ Exception -> 0x00ee }
            java.lang.String r8 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r8, r9)     // Catch:{ Exception -> 0x00ee }
            h4.g.b(r14)
            goto L_0x0110
        L_0x00e6:
            r11 = r14
            goto L_0x00f9
        L_0x00e8:
            r0 = move-exception
            goto L_0x00e6
        L_0x00ea:
            r0 = move-exception
            r11 = 0
            goto L_0x00f9
        L_0x00ed:
            r14 = 0
        L_0x00ee:
            j4.g.f(r13)     // Catch:{ all -> 0x00e8 }
            h4.g.b(r14)
            java.util.List r15 = java.util.Collections.emptyList()
            goto L_0x0110
        L_0x00f9:
            h4.g.b(r11)
            throw r0
        L_0x00fd:
            boolean r8 = r13.exists()
            if (r8 == 0) goto L_0x010c
            boolean r8 = r13.delete()
            if (r8 == 0) goto L_0x010c
            r13.getAbsolutePath()
        L_0x010c:
            java.util.List r15 = java.util.Collections.emptyList()
        L_0x0110:
            monitor-enter(r7)
            java.util.ArrayList r8 = r7.f19702a     // Catch:{ all -> 0x0129 }
            r8.clear()     // Catch:{ all -> 0x0129 }
            int r8 = r15.size()     // Catch:{ all -> 0x0129 }
            int r13 = r7.f19703b     // Catch:{ all -> 0x0129 }
            if (r8 <= r13) goto L_0x012c
            java.util.List r8 = r15.subList(r10, r13)     // Catch:{ all -> 0x0129 }
            java.util.ArrayList r13 = r7.f19702a     // Catch:{ all -> 0x0129 }
            r13.addAll(r8)     // Catch:{ all -> 0x0129 }
            monitor-exit(r7)
            goto L_0x0132
        L_0x0129:
            r0 = move-exception
            goto L_0x036c
        L_0x012c:
            java.util.ArrayList r8 = r7.f19702a     // Catch:{ all -> 0x0129 }
            r8.addAll(r15)     // Catch:{ all -> 0x0129 }
            monitor-exit(r7)
        L_0x0132:
            I2.g r7 = r1.f16975m
            java.lang.Object r8 = r7.f2500b
            n4.a r8 = (n4.C1443a) r8
            n4.b r13 = r8.f20832b
            java.lang.String r14 = "start-time"
            java.io.File r13 = r13.b(r5, r14)
            long r13 = r13.lastModified()
            java.util.Iterator r0 = r0.iterator()
        L_0x0148:
            boolean r15 = r0.hasNext()
            if (r15 == 0) goto L_0x015e
            java.lang.Object r15 = r0.next()
            android.app.ApplicationExitInfo r15 = V.t0.e(r15)
            long r18 = r15.getTimestamp()
            int r20 = (r18 > r13 ? 1 : (r18 == r13 ? 0 : -1))
            if (r20 >= 0) goto L_0x0160
        L_0x015e:
            r15 = 0
            goto L_0x016a
        L_0x0160:
            int r10 = r15.getReason()
            r9 = 6
            if (r10 == r9) goto L_0x016a
            r9 = 3
            r10 = 0
            goto L_0x0148
        L_0x016a:
            java.lang.String r9 = "FirebaseCrashlytics"
            if (r15 != 0) goto L_0x0176
            android.util.Log.isLoggable(r9, r4)
            r28 = r3
            r14 = 1
            goto L_0x033a
        L_0x0176:
            java.io.InputStream r0 = r15.getTraceInputStream()     // Catch:{ IOException -> 0x0181 }
            if (r0 == 0) goto L_0x0188
            java.lang.String r0 = I2.C0075g.f(r0)     // Catch:{ IOException -> 0x0181 }
            goto L_0x0189
        L_0x0181:
            r0 = move-exception
            r15.toString()
            r0.toString()
        L_0x0188:
            r0 = 0
        L_0x0189:
            k4.C r10 = new k4.C
            r10.<init>()
            int r13 = r15.getImportance()
            r10.f19904d = r13
            byte r13 = r10.j
            r13 = r13 | r6
            byte r13 = (byte) r13
            r10.j = r13
            java.lang.String r13 = r15.getProcessName()
            if (r13 == 0) goto L_0x0364
            r10.f19902b = r13
            int r13 = r15.getReason()
            r10.f19903c = r13
            byte r13 = r10.j
            r13 = r13 | r4
            byte r13 = (byte) r13
            r10.j = r13
            long r13 = r15.getTimestamp()
            r10.f19907g = r13
            byte r13 = r10.j
            r13 = r13 | 32
            byte r13 = (byte) r13
            r10.j = r13
            int r13 = r15.getPid()
            r10.f19901a = r13
            byte r13 = r10.j
            r14 = 1
            r13 = r13 | r14
            byte r13 = (byte) r13
            r10.j = r13
            long r13 = r15.getPss()
            r10.f19905e = r13
            byte r13 = r10.j
            r14 = 8
            r13 = r13 | r14
            byte r13 = (byte) r13
            r10.j = r13
            long r13 = r15.getRss()
            r10.f19906f = r13
            byte r13 = r10.j
            r13 = r13 | 16
            byte r13 = (byte) r13
            r10.j = r13
            r10.f19908h = r0
            k4.D r0 = r10.a()
            java.lang.Object r7 = r7.f2499a
            h4.s r7 = (h4.s) r7
            android.content.Context r10 = r7.f17006a
            android.content.res.Resources r10 = r10.getResources()
            android.content.res.Configuration r10 = r10.getConfiguration()
            int r10 = r10.orientation
            k4.O r13 = new k4.O
            r13.<init>()
            java.lang.String r14 = "anr"
            r13.f19976b = r14
            long r14 = r0.f19916g
            r13.f19975a = r14
            byte r4 = r13.f19981g
            r17 = 1
            r4 = r4 | 1
            byte r4 = (byte) r4
            r13.f19981g = r4
            g6.p r4 = r7.f17010e
            p4.a r4 = r4.b()
            J1.j r4 = r4.f22191b
            boolean r4 = r4.f3001c
            if (r4 == 0) goto L_0x0282
            com.google.android.material.datepicker.c r4 = r7.f17008c
            java.lang.Object r6 = r4.f13945c
            java.util.ArrayList r6 = (java.util.ArrayList) r6
            int r6 = r6.size()
            if (r6 <= 0) goto L_0x0282
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.Object r4 = r4.f13945c
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            java.util.Iterator r4 = r4.iterator()
        L_0x0234:
            boolean r20 = r4.hasNext()
            if (r20 == 0) goto L_0x027b
            java.lang.Object r20 = r4.next()
            r31 = r4
            r4 = r20
            h4.d r4 = (h4.d) r4
            r28 = r3
            java.lang.String r3 = r4.f16937a
            if (r3 == 0) goto L_0x0273
            java.lang.String r2 = r4.f16938b
            if (r2 == 0) goto L_0x026b
            java.lang.String r4 = r4.f16939c
            if (r4 == 0) goto L_0x0263
            k4.E r1 = new k4.E
            r1.<init>(r2, r3, r4)
            r6.add(r1)
            r1 = r29
            r2 = r30
            r4 = r31
            r3 = r28
            goto L_0x0234
        L_0x0263:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null buildId"
            r0.<init>(r1)
            throw r0
        L_0x026b:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null arch"
            r0.<init>(r1)
            throw r0
        L_0x0273:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null libraryName"
            r0.<init>(r1)
            throw r0
        L_0x027b:
            r28 = r3
            java.util.List r1 = java.util.Collections.unmodifiableList(r6)
            goto L_0x0285
        L_0x0282:
            r28 = r3
            r1 = 0
        L_0x0285:
            k4.C r2 = new k4.C
            r2.<init>()
            int r3 = r0.f19913d
            r2.f19904d = r3
            byte r3 = r2.j
            r4 = 4
            r3 = r3 | r4
            byte r3 = (byte) r3
            r2.j = r3
            java.lang.String r4 = r0.f19911b
            if (r4 == 0) goto L_0x035c
            r2.f19902b = r4
            int r4 = r0.f19912c
            r2.f19903c = r4
            r4 = 2
            r3 = r3 | r4
            byte r3 = (byte) r3
            r2.f19907g = r14
            r3 = r3 | 32
            byte r3 = (byte) r3
            int r4 = r0.f19910a
            r2.f19901a = r4
            r4 = 1
            r3 = r3 | r4
            byte r3 = (byte) r3
            long r14 = r0.f19914e
            r2.f19905e = r14
            r4 = 8
            r3 = r3 | r4
            byte r3 = (byte) r3
            long r14 = r0.f19915f
            r2.f19906f = r14
            r3 = r3 | 16
            byte r3 = (byte) r3
            r2.j = r3
            java.lang.String r0 = r0.f19917h
            r2.f19908h = r0
            r2.f19909i = r1
            k4.D r0 = r2.a()
            r1 = 100
            int r2 = r0.f19913d
            if (r2 == r1) goto L_0x02d1
            r1 = 1
            goto L_0x02d2
        L_0x02d1:
            r1 = 0
        L_0x02d2:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            e4.d r2 = e4.C0872d.f15876b
            java.lang.String r3 = "processName"
            java.lang.String r4 = r0.f19911b
            kotlin.jvm.internal.k.f(r4, r3)
            int r3 = r0.f19913d
            int r6 = r0.f19910a
            r14 = 8
            k4.a0 r2 = e4.C0872d.a(r2, r4, r6, r3, r14)
            r3 = 1
            byte r4 = (byte) r3
            k4.V r24 = h4.s.e()
            java.util.List r25 = r7.a()
            if (r25 == 0) goto L_0x0354
            k4.S r3 = new k4.S
            r22 = 0
            r21 = 0
            r20 = r3
            r23 = r0
            r20.<init>(r21, r22, r23, r24, r25)
            r6 = 1
            if (r4 != r6) goto L_0x033c
            k4.Q r0 = new k4.Q
            r23 = 0
            r26 = 0
            r22 = 0
            r20 = r0
            r21 = r3
            r24 = r1
            r25 = r2
            r27 = r10
            r20.<init>(r21, r22, r23, r24, r25, r26, r27)
            r13.f19977c = r0
            k4.c0 r0 = r7.b(r10)
            r13.f19978d = r0
            k4.P r0 = r13.a()
            r1 = 3
            android.util.Log.isLoggable(r9, r1)
            java.util.Map r1 = java.util.Collections.emptyMap()
            k4.P r0 = I2.C0075g.b(r0, r12, r11, r1)
            k4.K0 r0 = I2.C0075g.c(r0, r11)
            r14 = 1
            r8.d(r0, r5, r14)
        L_0x033a:
            r1 = 2
            goto L_0x038b
        L_0x033c:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            if (r4 != 0) goto L_0x0348
            java.lang.String r1 = " uiOrientation"
            r0.append(r1)
        L_0x0348:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Missing required properties:"
            java.lang.String r0 = android.support.v4.media.session.h.q(r0, r2)
            r1.<init>(r0)
            throw r1
        L_0x0354:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null binaries"
            r0.<init>(r1)
            throw r0
        L_0x035c:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null processName"
            r0.<init>(r1)
            throw r0
        L_0x0364:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null processName"
            r0.<init>(r1)
            throw r0
        L_0x036c:
            monitor-exit(r7)     // Catch:{ all -> 0x0129 }
            throw r0
        L_0x036e:
            r28 = r3
            r14 = 1
            java.lang.String r0 = "FirebaseCrashlytics"
            r1 = 2
            android.util.Log.isLoggable(r0, r1)
            goto L_0x038b
        L_0x0378:
            r28 = r3
            r1 = 2
            r14 = 1
            java.lang.String r0 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r0, r1)
            goto L_0x038b
        L_0x0382:
            r28 = r3
            r1 = 2
            r14 = 1
            java.lang.String r0 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r0, r1)
        L_0x038b:
            r2 = r29
            if (r32 == 0) goto L_0x03a5
            e4.b r0 = r2.j
            boolean r0 = r0.c(r5)
            if (r0 == 0) goto L_0x03a5
            java.lang.String r0 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r0, r1)
            e4.b r0 = r2.j
            e4.d r0 = r0.a(r5)
            r0.getClass()
        L_0x03a5:
            if (r30 == 0) goto L_0x03b2
            r3 = r28
            r1 = 0
            java.lang.Object r0 = r3.get(r1)
            r11 = r0
            java.lang.String r11 = (java.lang.String) r11
            goto L_0x03ba
        L_0x03b2:
            r1 = 0
            h4.j r0 = r2.f16974l
            r3 = 0
            r0.b(r3)
            r11 = r3
        L_0x03ba:
            I2.g r0 = r2.f16975m
            long r3 = java.lang.System.currentTimeMillis()
            r5 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 / r5
            java.lang.Object r0 = r0.f2500b
            r5 = r0
            n4.a r5 = (n4.C1443a) r5
            n4.b r6 = r5.f20832b
            java.lang.String r0 = ".com.google.firebase.crashlytics"
            r6.a(r0)
            java.lang.String r0 = ".com.google.firebase.crashlytics-ndk"
            r6.a(r0)
            java.lang.Object r0 = r6.f20835a
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x0415
            java.lang.String r0 = ".com.google.firebase.crashlytics.files.v1"
            r6.a(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r7 = ".com.google.firebase.crashlytics.files.v2"
            r0.<init>(r7)
            java.lang.String r7 = java.io.File.pathSeparator
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            java.lang.Object r7 = r6.f20836b
            java.io.File r7 = (java.io.File) r7
            boolean r8 = r7.exists()
            if (r8 == 0) goto L_0x0415
            io.sentry.s r8 = new io.sentry.s
            r9 = 2
            r8.<init>(r0, r9)
            java.lang.String[] r0 = r7.list(r8)
            if (r0 == 0) goto L_0x0415
            int r7 = r0.length
            r8 = 0
        L_0x040b:
            if (r8 >= r7) goto L_0x0415
            r9 = r0[r8]
            r6.a(r9)
            int r8 = r8 + 1
            goto L_0x040b
        L_0x0415:
            java.util.NavigableSet r0 = r5.c()
            if (r11 == 0) goto L_0x041e
            r0.remove(r11)
        L_0x041e:
            int r7 = r0.size()
            java.lang.String r8 = "FirebaseCrashlytics"
            r9 = 8
            if (r7 > r9) goto L_0x0429
            goto L_0x0449
        L_0x0429:
            int r7 = r0.size()
            if (r7 <= r9) goto L_0x0449
            java.lang.Object r7 = r0.last()
            java.lang.String r7 = (java.lang.String) r7
            r10 = 3
            android.util.Log.isLoggable(r8, r10)
            java.io.File r10 = new java.io.File
            java.lang.Object r11 = r6.f20838d
            java.io.File r11 = (java.io.File) r11
            r10.<init>(r11, r7)
            n4.C1444b.d(r10)
            r0.remove(r7)
            goto L_0x0429
        L_0x0449:
            java.util.Iterator r7 = r0.iterator()
        L_0x044d:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L_0x05cc
            java.lang.Object r0 = r7.next()
            r9 = r0
            java.lang.String r9 = (java.lang.String) r9
            r10 = 2
            android.util.Log.isLoggable(r8, r10)
            h4.h r0 = n4.C1443a.f20830i
            java.io.File r10 = new java.io.File
            java.lang.Object r11 = r6.f20838d
            java.io.File r11 = (java.io.File) r11
            r10.<init>(r11, r9)
            r10.mkdirs()
            java.io.File[] r0 = r10.listFiles(r0)
            java.util.List r0 = n4.C1444b.e(r0)
            boolean r10 = r0.isEmpty()
            if (r10 == 0) goto L_0x0483
            r10 = 2
            android.util.Log.isLoggable(r8, r10)
        L_0x047e:
            r10 = 3
            r16 = 2
            goto L_0x05bc
        L_0x0483:
            java.util.Collections.sort(r0)
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r11 = r0.iterator()
            r12 = 0
        L_0x0490:
            boolean r0 = r11.hasNext()
            l4.c r13 = n4.C1443a.f20828g
            if (r0 == 0) goto L_0x04ef
            java.lang.Object r0 = r11.next()
            r15 = r0
            java.io.File r15 = (java.io.File) r15
            java.lang.String r0 = n4.C1443a.e(r15)     // Catch:{ IOException -> 0x04ea }
            r13.getClass()     // Catch:{ IOException -> 0x04ea }
            android.util.JsonReader r13 = new android.util.JsonReader     // Catch:{ IllegalStateException -> 0x04d6 }
            java.io.StringReader r1 = new java.io.StringReader     // Catch:{ IllegalStateException -> 0x04d6 }
            r1.<init>(r0)     // Catch:{ IllegalStateException -> 0x04d6 }
            r13.<init>(r1)     // Catch:{ IllegalStateException -> 0x04d6 }
            k4.P r0 = l4.c.e(r13)     // Catch:{ all -> 0x04d8 }
            r13.close()     // Catch:{ IllegalStateException -> 0x04d6 }
            r10.add(r0)     // Catch:{ IOException -> 0x04ea }
            if (r12 != 0) goto L_0x04d3
            java.lang.String r0 = r15.getName()     // Catch:{ IOException -> 0x04ea }
            java.lang.String r1 = "event"
            boolean r1 = r0.startsWith(r1)     // Catch:{ IOException -> 0x04ea }
            if (r1 == 0) goto L_0x04d1
            java.lang.String r1 = "_"
            boolean r0 = r0.endsWith(r1)     // Catch:{ IOException -> 0x04ea }
            if (r0 == 0) goto L_0x04d1
            goto L_0x04d3
        L_0x04d1:
            r0 = 0
            goto L_0x04d4
        L_0x04d3:
            r0 = 1
        L_0x04d4:
            r12 = r0
            goto L_0x04ed
        L_0x04d6:
            r0 = move-exception
            goto L_0x04e4
        L_0x04d8:
            r0 = move-exception
            r1 = r0
            r13.close()     // Catch:{ all -> 0x04de }
            goto L_0x04e3
        L_0x04de:
            r0 = move-exception
            r13 = r0
            r1.addSuppressed(r13)     // Catch:{ IllegalStateException -> 0x04d6 }
        L_0x04e3:
            throw r1     // Catch:{ IllegalStateException -> 0x04d6 }
        L_0x04e4:
            java.io.IOException r1 = new java.io.IOException     // Catch:{ IOException -> 0x04ea }
            r1.<init>(r0)     // Catch:{ IOException -> 0x04ea }
            throw r1     // Catch:{ IOException -> 0x04ea }
        L_0x04ea:
            java.util.Objects.toString(r15)
        L_0x04ed:
            r1 = 0
            goto L_0x0490
        L_0x04ef:
            boolean r0 = r10.isEmpty()
            if (r0 == 0) goto L_0x04f6
            goto L_0x047e
        L_0x04f6:
            j4.g r0 = new j4.g
            r0.<init>(r6)
            java.lang.String r0 = r0.d(r9)
            h4.j r1 = r5.f20834d
            java.lang.String r1 = r1.a(r9)
            java.lang.String r11 = "report"
            java.io.File r11 = r6.b(r9, r11)
            java.lang.String r15 = n4.C1443a.e(r11)     // Catch:{ IOException -> 0x05b6 }
            r13.getClass()     // Catch:{ IOException -> 0x05b6 }
            k4.B r13 = l4.c.i(r15)     // Catch:{ IOException -> 0x05b6 }
            k4.A r15 = r13.a()     // Catch:{ IOException -> 0x05b6 }
            k4.J r13 = r13.f19898k     // Catch:{ IOException -> 0x05b6 }
            if (r13 == 0) goto L_0x0546
            k4.I r13 = r13.a()     // Catch:{ IOException -> 0x0543 }
            java.lang.Long r14 = java.lang.Long.valueOf(r3)     // Catch:{ IOException -> 0x0543 }
            r13.f19932e = r14     // Catch:{ IOException -> 0x0543 }
            r13.f19933f = r12     // Catch:{ IOException -> 0x0543 }
            byte r14 = r13.f19939m     // Catch:{ IOException -> 0x0543 }
            r16 = 2
            r14 = r14 | 2
            byte r14 = (byte) r14
            r13.f19939m = r14     // Catch:{ IOException -> 0x05ab }
            if (r0 == 0) goto L_0x053c
            k4.k0 r14 = new k4.k0     // Catch:{ IOException -> 0x05ab }
            r14.<init>(r0)     // Catch:{ IOException -> 0x05ab }
            r13.f19935h = r14     // Catch:{ IOException -> 0x05ab }
        L_0x053c:
            k4.J r0 = r13.a()     // Catch:{ IOException -> 0x05ab }
            r15.j = r0     // Catch:{ IOException -> 0x05ab }
            goto L_0x0548
        L_0x0543:
            r16 = 2
            goto L_0x05ab
        L_0x0546:
            r16 = 2
        L_0x0548:
            k4.B r0 = r15.a()     // Catch:{ IOException -> 0x05ab }
            k4.A r13 = r0.a()     // Catch:{ IOException -> 0x05ab }
            r13.f19884g = r1     // Catch:{ IOException -> 0x05ab }
            k4.J r0 = r0.f19898k     // Catch:{ IOException -> 0x05ab }
            if (r0 == 0) goto L_0x0562
            k4.I r0 = r0.a()     // Catch:{ IOException -> 0x05ab }
            r0.f19930c = r1     // Catch:{ IOException -> 0x05ab }
            k4.J r0 = r0.a()     // Catch:{ IOException -> 0x05ab }
            r13.j = r0     // Catch:{ IOException -> 0x05ab }
        L_0x0562:
            k4.B r0 = r13.a()     // Catch:{ IOException -> 0x05ab }
            k4.J r1 = r0.f19898k     // Catch:{ IOException -> 0x05ab }
            if (r1 == 0) goto L_0x05ad
            k4.A r0 = r0.a()     // Catch:{ IOException -> 0x05ab }
            k4.I r1 = r1.a()     // Catch:{ IOException -> 0x05ab }
            r1.f19937k = r10     // Catch:{ IOException -> 0x05ab }
            k4.J r1 = r1.a()     // Catch:{ IOException -> 0x05ab }
            r0.j = r1     // Catch:{ IOException -> 0x05ab }
            k4.B r0 = r0.a()     // Catch:{ IOException -> 0x05ab }
            k4.J r1 = r0.f19898k     // Catch:{ IOException -> 0x05ab }
            if (r1 != 0) goto L_0x0584
            r10 = 3
            goto L_0x05bc
        L_0x0584:
            r10 = 3
            android.util.Log.isLoggable(r8, r10)     // Catch:{ IOException -> 0x05b9 }
            if (r12 == 0) goto L_0x0596
            java.lang.String r1 = r1.f19941b     // Catch:{ IOException -> 0x05b9 }
            java.io.File r12 = new java.io.File     // Catch:{ IOException -> 0x05b9 }
            java.lang.Object r13 = r6.f20840f     // Catch:{ IOException -> 0x05b9 }
            java.io.File r13 = (java.io.File) r13     // Catch:{ IOException -> 0x05b9 }
            r12.<init>(r13, r1)     // Catch:{ IOException -> 0x05b9 }
            goto L_0x05a1
        L_0x0596:
            java.lang.String r1 = r1.f19941b     // Catch:{ IOException -> 0x05b9 }
            java.io.File r12 = new java.io.File     // Catch:{ IOException -> 0x05b9 }
            java.lang.Object r13 = r6.f20839e     // Catch:{ IOException -> 0x05b9 }
            java.io.File r13 = (java.io.File) r13     // Catch:{ IOException -> 0x05b9 }
            r12.<init>(r13, r1)     // Catch:{ IOException -> 0x05b9 }
        L_0x05a1:
            g6.w r1 = l4.c.f20440a     // Catch:{ IOException -> 0x05b9 }
            java.lang.String r0 = r1.g(r0)     // Catch:{ IOException -> 0x05b9 }
            n4.C1443a.f(r12, r0)     // Catch:{ IOException -> 0x05b9 }
            goto L_0x05bc
        L_0x05ab:
            r10 = 3
            goto L_0x05b9
        L_0x05ad:
            r10 = 3
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ IOException -> 0x05b9 }
            java.lang.String r1 = "Reports without sessions cannot have events added to them."
            r0.<init>(r1)     // Catch:{ IOException -> 0x05b9 }
            throw r0     // Catch:{ IOException -> 0x05b9 }
        L_0x05b6:
            r10 = 3
            r16 = 2
        L_0x05b9:
            java.util.Objects.toString(r11)
        L_0x05bc:
            java.io.File r0 = new java.io.File
            java.lang.Object r1 = r6.f20838d
            java.io.File r1 = (java.io.File) r1
            r0.<init>(r1, r9)
            n4.C1444b.d(r0)
            r1 = 0
            r14 = 1
            goto L_0x044d
        L_0x05cc:
            g6.p r0 = r5.f20833c
            p4.a r0 = r0.b()
            Q2.h r0 = r0.f22190a
            java.util.ArrayList r0 = r5.b()
            int r1 = r0.size()
            r3 = 4
            if (r1 > r3) goto L_0x05e0
            goto L_0x05f8
        L_0x05e0:
            java.util.List r0 = r0.subList(r3, r1)
            java.util.Iterator r0 = r0.iterator()
        L_0x05e8:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x05f8
            java.lang.Object r1 = r0.next()
            java.io.File r1 = (java.io.File) r1
            r1.delete()
            goto L_0x05e8
        L_0x05f8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: h4.m.b(boolean, g6.p, boolean):void");
    }

    /* JADX WARNING: type inference failed for: r11v3, types: [java.lang.Object, k4.A] */
    /* JADX WARNING: type inference failed for: r4v12, types: [k4.I, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v10, types: [k4.i0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v13, types: [k4.M, java.lang.Object] */
    public final void c(String str, Boolean bool) {
        int i6;
        OutputStreamWriter outputStreamWriter;
        Throwable th;
        Integer num;
        String str2 = str;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        Log.isLoggable("FirebaseCrashlytics", 3);
        Locale locale = Locale.US;
        y yVar = this.f16969f;
        C0648c cVar = this.f16971h;
        String str3 = yVar.f17027c;
        String str4 = (String) cVar.f13948f;
        String str5 = yVar.c().f16934a;
        if (((String) cVar.f13946d) != null) {
            i6 = 4;
        } else {
            i6 = 1;
        }
        C1350m0 m0Var = r10;
        C1350m0 m0Var2 = new C1350m0(str3, str4, (String) cVar.f13949g, str5, h.e(i6), (n) cVar.f13950h);
        String str6 = Build.VERSION.RELEASE;
        String str7 = Build.VERSION.CODENAME;
        C1354o0 o0Var = new C1354o0(str6, str7, g.g());
        Context context = this.f16964a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        String str8 = str6;
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        f fVar = f.f16943a;
        String str9 = Build.CPU_ABI;
        boolean isEmpty = TextUtils.isEmpty(str9);
        f fVar2 = f.f16943a;
        if (isEmpty) {
            Log.isLoggable("FirebaseCrashlytics", 2);
        } else {
            f fVar3 = (f) f.f16944b.get(str9.toLowerCase(locale));
            if (fVar3 != null) {
                fVar2 = fVar3;
            }
        }
        int ordinal = fVar2.ordinal();
        String str10 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a3 = g.a(context);
        boolean f9 = g.f();
        int c9 = g.c();
        String str11 = Build.MANUFACTURER;
        String str12 = Build.PRODUCT;
        C1352n0 n0Var = new C1352n0(ordinal, str10, availableProcessors, a3, blockCount, f9, c9, str11, str12);
        C0870b bVar = this.j;
        C1348l0 l0Var = new C1348l0(m0Var, o0Var, n0Var);
        bVar.getClass();
        Log.isLoggable("FirebaseCrashlytics", 2);
        bVar.f15870a.a(new C0869a(str2, currentTimeMillis, l0Var));
        if (bool.booleanValue() && str2 != null) {
            C1444b bVar2 = this.f16967d;
            synchronized (((String) bVar2.f20835a)) {
                bVar2.f20835a = str2;
                ((C1120d) bVar2.f20837c).f17439b.a(new g(bVar2, str2, ((C1294d) ((AtomicMarkableReference) ((c) bVar2.f20838d).f908d).getReference()).a(), ((j4.n) bVar2.f20840f).a()));
            }
        }
        C1295e eVar = this.f16972i;
        ((C1293c) eVar.f19682b).b();
        eVar.f19682b = C1295e.f19680c;
        if (str2 != null) {
            eVar.f19682b = new l(((C1444b) eVar.f19681a).b(str2, "userlog"));
        }
        this.f16974l.b(str2);
        C0075g gVar = this.f16975m;
        s sVar = (s) gVar.f2499a;
        Charset charset = O0.f19982a;
        ? obj = new Object();
        obj.f19878a = "19.4.4";
        C0648c cVar2 = sVar.f17008c;
        String str13 = (String) cVar2.f13943a;
        if (str13 != null) {
            obj.f19879b = str13;
            y yVar2 = sVar.f17007b;
            String str14 = yVar2.c().f16934a;
            if (str14 != null) {
                obj.f19881d = str14;
                obj.f19882e = yVar2.c().f16935b;
                obj.f19883f = yVar2.c().f16936c;
                String str15 = (String) cVar2.f13948f;
                if (str15 != null) {
                    obj.f19885h = str15;
                    String str16 = (String) cVar2.f13949g;
                    if (str16 != null) {
                        obj.f19886i = str16;
                        C0075g gVar2 = gVar;
                        obj.f19880c = 4;
                        obj.f19889m = (byte) (obj.f19889m | 1);
                        ? obj2 = new Object();
                        C1322A a7 = obj;
                        obj2.f19933f = false;
                        obj2.f19931d = currentTimeMillis;
                        obj2.f19939m = (byte) (((byte) (obj2.f19939m | 2)) | 1);
                        if (str2 != null) {
                            obj2.f19929b = str2;
                            String str17 = s.f17005g;
                            if (str17 != null) {
                                obj2.f19928a = str17;
                                String str18 = yVar2.f17027c;
                                if (str18 != null) {
                                    String str19 = yVar2.c().f16934a;
                                    n nVar = (n) cVar2.f13950h;
                                    if (((C0871c) nVar.f5931c) == null) {
                                        nVar.f5931c = new C0871c(nVar);
                                    }
                                    C0871c cVar3 = (C0871c) nVar.f5931c;
                                    String str20 = cVar3.f15873b;
                                    if (cVar3 == null) {
                                        nVar.f5931c = new C0871c(nVar);
                                    }
                                    obj2.f19934g = new K(str18, str15, str16, str19, str20, ((C0871c) nVar.f5931c).f15874c);
                                    ? obj3 = new Object();
                                    obj3.f20114a = 3;
                                    obj3.f20118e = (byte) (obj3.f20118e | 1);
                                    obj3.f20115b = str8;
                                    obj3.f20116c = str7;
                                    obj3.f20117d = g.g();
                                    obj3.f20118e = (byte) (obj3.f20118e | 2);
                                    obj2.f19936i = obj3.a();
                                    StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
                                    int i9 = 7;
                                    if (!TextUtils.isEmpty(str9) && (num = (Integer) s.f17004f.get(str9.toLowerCase(locale))) != null) {
                                        i9 = num.intValue();
                                    }
                                    int availableProcessors2 = Runtime.getRuntime().availableProcessors();
                                    long a9 = g.a(sVar.f17006a);
                                    I i10 = obj2;
                                    long blockCount2 = ((long) statFs2.getBlockCount()) * ((long) statFs2.getBlockSize());
                                    boolean f10 = g.f();
                                    int c10 = g.c();
                                    ? obj4 = new Object();
                                    obj4.f19957a = i9;
                                    obj4.f19958b = str10;
                                    obj4.f19959c = availableProcessors2;
                                    obj4.f19960d = a9;
                                    obj4.f19961e = blockCount2;
                                    obj4.f19962f = f10;
                                    obj4.f19963g = c10;
                                    obj4.j = (byte) (((byte) (((byte) (((byte) (((byte) (2 | ((byte) (obj4.j | 1)))) | 4)) | 8)) | 16)) | 32);
                                    obj4.f19964h = str11;
                                    obj4.f19965i = str12;
                                    i10.j = obj4.a();
                                    i10.f19938l = 3;
                                    i10.f19939m = (byte) (i10.f19939m | 4);
                                    C1322A a10 = a7;
                                    a10.j = i10.a();
                                    C1323B a11 = a10.a();
                                    C1444b bVar3 = ((C1443a) gVar2.f2500b).f20832b;
                                    J j5 = a11.f19898k;
                                    if (j5 == null) {
                                        Log.isLoggable("FirebaseCrashlytics", 3);
                                        return;
                                    }
                                    String str21 = j5.f19941b;
                                    try {
                                        C1443a.f20828g.getClass();
                                        C1443a.f(bVar3.b(str21, "report"), l4.c.f20440a.g(a11));
                                        File b9 = bVar3.b(str21, "start-time");
                                        long j9 = j5.f19943d;
                                        outputStreamWriter = new OutputStreamWriter(new FileOutputStream(b9), C1443a.f20826e);
                                        outputStreamWriter.write("");
                                        b9.setLastModified(j9 * 1000);
                                        outputStreamWriter.close();
                                        return;
                                    } catch (IOException unused) {
                                        Log.isLoggable("FirebaseCrashlytics", 3);
                                        return;
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                } else {
                                    throw new NullPointerException("Null identifier");
                                }
                            } else {
                                throw new NullPointerException("Null generator");
                            }
                        } else {
                            throw new NullPointerException("Null identifier");
                        }
                    } else {
                        throw new NullPointerException("Null displayVersion");
                    }
                } else {
                    throw new NullPointerException("Null buildVersion");
                }
            } else {
                throw new NullPointerException("Null installationUuid");
            }
        } else {
            throw new NullPointerException("Null gmpAppId");
        }
        throw th;
    }

    public final String d() {
        String str;
        InputStream inputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        Context context = this.f16964a;
        int d9 = g.d(context, "com.google.firebase.crashlytics.version_control_info", "string");
        if (d9 == 0) {
            str = null;
        } else {
            str = context.getResources().getString(d9);
        }
        if (str != null) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            return Base64.encodeToString(str.getBytes(f16963s), 0);
        }
        ClassLoader classLoader = m.class.getClassLoader();
        if (classLoader == null) {
            inputStream = null;
        } else {
            inputStream = classLoader.getResourceAsStream("META-INF/version-control-info.textproto");
        }
        if (inputStream != null) {
            try {
                Log.isLoggable("FirebaseCrashlytics", 3);
                byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        String encodeToString = Base64.encodeToString(byteArray, 0);
                        inputStream.close();
                        return encodeToString;
                    }
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            if (inputStream != null) {
                inputStream.close();
            }
            return null;
        }
        throw th;
    }

    public final void e() {
        try {
            String d9 = d();
            if (d9 != null) {
                this.f16967d.f(d9);
            }
        } catch (IllegalArgumentException e9) {
            Context context = this.f16964a;
            if (context == null) {
                return;
            }
            if ((context.getApplicationInfo().flags & 2) != 0) {
                throw e9;
            }
        } catch (IOException unused) {
        }
    }

    public final void f(C0939p pVar) {
        C0939p pVar2;
        C0939p pVar3;
        C1444b bVar = ((C1443a) this.f16975m.f2500b).f20832b;
        boolean isEmpty = C1444b.e(((File) bVar.f20839e).listFiles()).isEmpty();
        C0933j jVar = this.f16977o;
        if (!isEmpty || !C1444b.e(((File) bVar.f20840f).listFiles()).isEmpty() || !C1444b.e(((File) bVar.f20841g).listFiles()).isEmpty()) {
            Log.isLoggable("FirebaseCrashlytics", 2);
            a aVar = this.f16965b;
            if (aVar.n()) {
                Log.isLoggable("FirebaseCrashlytics", 3);
                jVar.c(Boolean.FALSE);
                pVar2 = C0252a.q(Boolean.TRUE);
            } else {
                Log.isLoggable("FirebaseCrashlytics", 3);
                Log.isLoggable("FirebaseCrashlytics", 2);
                jVar.c(Boolean.TRUE);
                synchronized (aVar.f672d) {
                    pVar3 = ((C0933j) aVar.f673e).f16151a;
                }
                B b9 = new B(22);
                pVar3.getClass();
                H2.m mVar = C0934k.f16152a;
                C0939p pVar4 = new C0939p();
                pVar3.f16171b.e(new C0937n(mVar, b9, pVar4));
                pVar3.q();
                Log.isLoggable("FirebaseCrashlytics", 3);
                pVar2 = C1117a.a(pVar4, this.f16978p.f16151a);
            }
            pVar2.k(this.f16968e.f17438a, new n(22, (Object) this, (Object) pVar, false));
            return;
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        jVar.c(Boolean.FALSE);
    }
}
