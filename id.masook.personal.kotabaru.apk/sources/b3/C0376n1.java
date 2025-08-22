package b3;

import E2.j;
import H0.C0010h;
import L1.c;
import L2.a;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.SystemClock;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: b3.n1  reason: case insensitive filesystem */
public final class C0376n1 extends J {

    /* renamed from: d  reason: collision with root package name */
    public final C0373m1 f8661d;

    /* renamed from: e  reason: collision with root package name */
    public K f8662e;

    /* renamed from: f  reason: collision with root package name */
    public volatile Boolean f8663f;

    /* renamed from: g  reason: collision with root package name */
    public final C0361i1 f8664g;

    /* renamed from: h  reason: collision with root package name */
    public ScheduledExecutorService f8665h;

    /* renamed from: i  reason: collision with root package name */
    public final C0010h f8666i;
    public final ArrayList j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    public final C0361i1 f8667k;

    public C0376n1(C0389s0 s0Var) {
        super(s0Var);
        this.f8666i = new C0010h(s0Var.f8741k);
        this.f8661d = new C0373m1(this);
        this.f8664g = new C0361i1(this, s0Var, 0);
        this.f8667k = new C0361i1(this, s0Var, 1);
    }

    public final void A(Runnable runnable) {
        m();
        if (D()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.j;
        C0389s0 s0Var = (C0389s0) this.f2148b;
        s0Var.getClass();
        if (((long) arrayList.size()) >= 1000) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            y8.f8421g.a("Discarding data. Max runnable queue size reached");
            return;
        }
        arrayList.add(runnable);
        this.f8667k.b(60000);
        s();
    }

    public final void B() {
        m();
        C0389s0 s0Var = (C0389s0) this.f2148b;
        Y y8 = s0Var.f8737f;
        C0389s0.l(y8);
        ArrayList arrayList = this.j;
        y8.f8428o.b(Integer.valueOf(arrayList.size()), "Processing queued up service tasks");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e9) {
                Y y9 = s0Var.f8737f;
                C0389s0.l(y9);
                y9.f8421g.b(e9, "Task exception while flushing queue");
            }
        }
        arrayList.clear();
        this.f8667k.c();
    }

    public final R1 C(boolean z9) {
        long j5;
        Pair pair;
        C0389s0 s0Var = (C0389s0) this.f2148b;
        s0Var.getClass();
        P q5 = s0Var.q();
        String str = null;
        if (z9) {
            Y y8 = s0Var.f8737f;
            C0389s0.l(y8);
            C0389s0 s0Var2 = (C0389s0) y8.f2148b;
            C0357h0 h0Var = s0Var2.f8736e;
            C0389s0.j(h0Var);
            if (h0Var.f8586f != null) {
                C0357h0 h0Var2 = s0Var2.f8736e;
                C0389s0.j(h0Var2);
                c cVar = h0Var2.f8586f;
                C0357h0 h0Var3 = (C0357h0) cVar.f3692e;
                h0Var3.m();
                h0Var3.m();
                long j9 = ((C0357h0) cVar.f3692e).q().getLong((String) cVar.f3689b, 0);
                if (j9 == 0) {
                    cVar.e();
                    j5 = 0;
                } else {
                    ((C0389s0) h0Var3.f2148b).f8741k.getClass();
                    j5 = Math.abs(j9 - System.currentTimeMillis());
                }
                long j10 = cVar.f3688a;
                if (j5 >= j10) {
                    if (j5 > j10 + j10) {
                        cVar.e();
                    } else {
                        String string = h0Var3.q().getString((String) cVar.f3691d, (String) null);
                        long j11 = h0Var3.q().getLong((String) cVar.f3690c, 0);
                        cVar.e();
                        if (string == null || j11 <= 0) {
                            pair = C0357h0.f8583A;
                        } else {
                            pair = new Pair(string, Long.valueOf(j11));
                        }
                        if (!(pair == null || pair == C0357h0.f8583A)) {
                            String valueOf = String.valueOf(pair.second);
                            String str2 = (String) pair.first;
                            StringBuilder sb = new StringBuilder(valueOf.length() + 1 + String.valueOf(str2).length());
                            sb.append(valueOf);
                            sb.append(":");
                            sb.append(str2);
                            str = sb.toString();
                        }
                    }
                }
                pair = null;
                String valueOf2 = String.valueOf(pair.second);
                String str22 = (String) pair.first;
                StringBuilder sb2 = new StringBuilder(valueOf2.length() + 1 + String.valueOf(str22).length());
                sb2.append(valueOf2);
                sb2.append(":");
                sb2.append(str22);
                str = sb2.toString();
            }
        }
        return q5.q(str);
    }

    public final boolean D() {
        m();
        n();
        if (this.f8662e != null) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v70, resolved type: java.lang.String[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v33, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v40, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v41, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v45, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v46, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v47, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v48, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v49, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v50, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v51, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v52, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v53, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v54, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v55, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v56, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v57, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v58, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v59, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v60, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v61, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v62, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v63, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v64, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v65, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v66, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v67, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v68, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v69, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v70, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v71, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v73, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v74, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v75, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v76, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v77, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v78, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v79, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v80, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v81, resolved type: java.lang.String} */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:155|156|157|158) */
    /* JADX WARNING: Can't wrap try/catch for region: R(4:171|172|173|174) */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0194, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:132:0x01de, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:?, code lost:
        b3.C0389s0.l(r7);
        r7.f8421g.a("Failed to load event from local database");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:?, code lost:
        r4.recycle();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:?, code lost:
        b3.C0389s0.l(r7);
        r7.f8421g.a("Failed to load user property from local database");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:?, code lost:
        r4.recycle();
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:172:?, code lost:
        b3.C0389s0.l(r7);
        r7.f8421g.a("Failed to load conditional user property from local database");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:?, code lost:
        r9.recycle();
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:0x0296, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:197:?, code lost:
        b3.C0389s0.l(r7);
        r7.f8421g.a("Failed to load default event parameters from local database");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:198:0x02a6, code lost:
        r24 = r24;
        r24 = r24;
        r24 = r24;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:?, code lost:
        r9.recycle();
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0077, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x007a, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007b, code lost:
        r34 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x0346, code lost:
        r15 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x007d, code lost:
        r35 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x0372, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:243:0x0380, code lost:
        r27 = r9;
        r23 = r12;
        r24 = r13;
        r25 = r14;
        r12 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:245:0x038c, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x039d, code lost:
        r35 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x007f, code lost:
        r27 = r9;
        r23 = r12;
        r24 = r13;
        r25 = r14;
        r12 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:253:0x03a4, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:0x03a5, code lost:
        r35 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:255:0x03a8, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:256:0x03a9, code lost:
        r35 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x008c, code lost:
        r34 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:264:0x03c8, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:266:0x03ca, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:271:0x03d2, code lost:
        r1 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x008e, code lost:
        r35 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:281:0x03f2, code lost:
        if (r5.inTransaction() != false) goto L_0x03f4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:282:0x03f4, code lost:
        r5.endTransaction();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:285:0x0406, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:294:0x0425, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0090, code lost:
        r27 = r9;
        r23 = r12;
        r24 = r13;
        r25 = r14;
        r12 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x044f, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:306:0x046c, code lost:
        r15.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:308:0x0471, code lost:
        r5.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x009d, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x009e, code lost:
        r34 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00e1, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00e3, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0144, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0147, code lost:
        r0 = e;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:137:0x01e6 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:155:0x021d */
    /* JADX WARNING: Missing exception handler attribute for start block: B:171:0x0257 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:196:0x029c */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0077 A[Catch:{ SQLiteFullException -> 0x009d, SQLiteDatabaseLockedException -> 0x008c, SQLiteException -> 0x007a, all -> 0x0077 }, ExcHandler: all (th java.lang.Throwable), Splitter:B:17:0x0070] */
    /* JADX WARNING: Removed duplicated region for block: B:250:? A[ExcHandler: SQLiteDatabaseLockedException (unused android.database.sqlite.SQLiteDatabaseLockedException), PHI: r34 
      PHI: (r34v20 b3.s0) = (r34v25 b3.s0), (r34v25 b3.s0), (r34v25 b3.s0), (r34v25 b3.s0), (r34v25 b3.s0), (r34v26 b3.s0), (r34v26 b3.s0) binds: [B:63:0x0116, B:65:0x011a, B:66:?, B:67:0x011c, B:68:?, B:53:0x00f7, B:54:?] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC, Splitter:B:53:0x00f7] */
    /* JADX WARNING: Removed duplicated region for block: B:262:0x03c4 A[SYNTHETIC, Splitter:B:262:0x03c4] */
    /* JADX WARNING: Removed duplicated region for block: B:279:0x03ee A[SYNTHETIC, Splitter:B:279:0x03ee] */
    /* JADX WARNING: Removed duplicated region for block: B:285:0x0406  */
    /* JADX WARNING: Removed duplicated region for block: B:294:0x0425  */
    /* JADX WARNING: Removed duplicated region for block: B:302:0x044f  */
    /* JADX WARNING: Removed duplicated region for block: B:306:0x046c  */
    /* JADX WARNING: Removed duplicated region for block: B:308:0x0471  */
    /* JADX WARNING: Removed duplicated region for block: B:313:0x0495  */
    /* JADX WARNING: Removed duplicated region for block: B:314:0x04a2  */
    /* JADX WARNING: Removed duplicated region for block: B:316:0x04a9  */
    /* JADX WARNING: Removed duplicated region for block: B:319:0x04bc  */
    /* JADX WARNING: Removed duplicated region for block: B:322:0x04d3  */
    /* JADX WARNING: Removed duplicated region for block: B:330:0x0574  */
    /* JADX WARNING: Removed duplicated region for block: B:363:0x05f9  */
    /* JADX WARNING: Removed duplicated region for block: B:365:0x061b  */
    /* JADX WARNING: Removed duplicated region for block: B:390:0x03cc A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:393:0x0455 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:394:0x0455 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:396:0x0455 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void E(b3.K r62, J2.a r63, b3.R1 r64) {
        /*
            r61 = this;
            r1 = r62
            r2 = r63
            r61.m()
            r61.n()
            r61.y()
            r3 = r61
            java.lang.Object r0 = r3.f2148b
            r4 = r0
            b3.s0 r4 = (b3.C0389s0) r4
            r4.getClass()
            r6 = 100
            r7 = r64
            r0 = 100
            r8 = 0
        L_0x001e:
            r9 = 1001(0x3e9, float:1.403E-42)
            if (r8 >= r9) goto L_0x068c
            if (r0 != r6) goto L_0x068c
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            b3.S r10 = r4.n()
            java.lang.String r11 = "Error reading entries from local database"
            java.lang.String r12 = "entry"
            java.lang.String r13 = "type"
            java.lang.String r14 = "rowid"
            r10.m()
            boolean r0 = r10.f8378e
            r16 = 0
            if (r0 == 0) goto L_0x004a
            r34 = r4
            r35 = r7
            r20 = r8
        L_0x0044:
            r27 = r9
            r4 = 0
        L_0x0047:
            r6 = 0
            goto L_0x0493
        L_0x004a:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.Object r0 = r10.f2148b
            r15 = r0
            b3.s0 r15 = (b3.C0389s0) r15
            android.content.Context r0 = r15.f8732a
            java.lang.String r5 = "google_app_measurement_local.db"
            java.io.File r0 = r0.getDatabasePath(r5)
            boolean r0 = r0.exists()
            if (r0 == 0) goto L_0x048a
            r5 = 5
            r20 = r8
            r3 = 0
            r8 = 5
        L_0x0067:
            if (r3 >= r5) goto L_0x0475
            android.database.sqlite.SQLiteDatabase r5 = r10.s()     // Catch:{ SQLiteFullException -> 0x042e, SQLiteDatabaseLockedException -> 0x040c, SQLiteException -> 0x03da, all -> 0x03d7 }
            if (r5 != 0) goto L_0x00af
            r1 = 1
            r10.f8378e = r1     // Catch:{ SQLiteFullException -> 0x009d, SQLiteDatabaseLockedException -> 0x008c, SQLiteException -> 0x007a, all -> 0x0077 }
            r34 = r4
            r35 = r7
            goto L_0x0044
        L_0x0077:
            r0 = move-exception
            goto L_0x03cd
        L_0x007a:
            r0 = move-exception
            r34 = r4
        L_0x007d:
            r35 = r7
        L_0x007f:
            r27 = r9
            r23 = r12
            r24 = r13
            r25 = r14
            r2 = 5
            r4 = 0
            r12 = r3
            goto L_0x03d0
        L_0x008c:
            r34 = r4
        L_0x008e:
            r35 = r7
        L_0x0090:
            r27 = r9
            r23 = r12
            r24 = r13
            r25 = r14
            r2 = 5
            r4 = 0
            r12 = r3
            goto L_0x03d2
        L_0x009d:
            r0 = move-exception
            r34 = r4
        L_0x00a0:
            r35 = r7
        L_0x00a2:
            r27 = r9
            r23 = r12
            r24 = r13
            r25 = r14
            r2 = 5
            r4 = 0
            r12 = r3
            goto L_0x03d4
        L_0x00af:
            r5.beginTransaction()     // Catch:{ SQLiteFullException -> 0x009d, SQLiteDatabaseLockedException -> 0x008c, SQLiteException -> 0x007a, all -> 0x0077 }
            java.lang.String r0 = "3"
            java.lang.String r23 = "messages"
            java.lang.String[] r24 = new java.lang.String[]{r14}     // Catch:{ all -> 0x03b1 }
            java.lang.String r25 = "type=?"
            java.lang.String[] r26 = new java.lang.String[]{r0}     // Catch:{ all -> 0x03b1 }
            java.lang.String r29 = "rowid desc"
            java.lang.String r30 = "1"
            r27 = 0
            r28 = 0
            r22 = r5
            android.database.Cursor r1 = r22.query(r23, r24, r25, r26, r27, r28, r29, r30)     // Catch:{ all -> 0x03b1 }
            boolean r0 = r1.moveToFirst()     // Catch:{ all -> 0x03ac }
            r32 = -1
            if (r0 == 0) goto L_0x00f5
            r34 = r4
            r4 = 0
            long r22 = r1.getLong(r4)     // Catch:{ all -> 0x00e5 }
            r1.close()     // Catch:{ SQLiteFullException -> 0x00e3, SQLiteDatabaseLockedException -> 0x008e, SQLiteException -> 0x00e1, all -> 0x0077 }
            goto L_0x00fc
        L_0x00e1:
            r0 = move-exception
            goto L_0x007d
        L_0x00e3:
            r0 = move-exception
            goto L_0x00a0
        L_0x00e5:
            r0 = move-exception
        L_0x00e6:
            r35 = r7
            r27 = r9
            r23 = r12
            r24 = r13
            r25 = r14
            r2 = 5
            r4 = 0
            r12 = r3
            goto L_0x03c2
        L_0x00f5:
            r34 = r4
            r1.close()     // Catch:{ SQLiteFullException -> 0x03a0, SQLiteDatabaseLockedException -> 0x039d, SQLiteException -> 0x0399, all -> 0x0077 }
            r22 = r32
        L_0x00fc:
            int r0 = (r22 > r32 ? 1 : (r22 == r32 ? 0 : -1))
            if (r0 == 0) goto L_0x0112
            java.lang.String r0 = "rowid<?"
            r1 = 1
            java.lang.String[] r4 = new java.lang.String[r1]     // Catch:{ SQLiteFullException -> 0x00e3, SQLiteDatabaseLockedException -> 0x008e, SQLiteException -> 0x00e1, all -> 0x0077 }
            java.lang.String r1 = java.lang.String.valueOf(r22)     // Catch:{ SQLiteFullException -> 0x00e3, SQLiteDatabaseLockedException -> 0x008e, SQLiteException -> 0x00e1, all -> 0x0077 }
            r19 = 0
            r4[r19] = r1     // Catch:{ SQLiteFullException -> 0x00e3, SQLiteDatabaseLockedException -> 0x008e, SQLiteException -> 0x00e1, all -> 0x0077 }
            r25 = r0
            r26 = r4
            goto L_0x0116
        L_0x0112:
            r25 = 0
            r26 = 0
        L_0x0116:
            java.lang.String[] r0 = new java.lang.String[]{r14, r13, r12}     // Catch:{ SQLiteFullException -> 0x03a0, SQLiteDatabaseLockedException -> 0x039d, SQLiteException -> 0x0399, all -> 0x0077 }
            b3.g r1 = r15.f8735d     // Catch:{ SQLiteFullException -> 0x03a8, SQLiteDatabaseLockedException -> 0x039d, SQLiteException -> 0x03a4, all -> 0x0077 }
            b3.G r4 = b3.H.f8159d1     // Catch:{ SQLiteFullException -> 0x03a0, SQLiteDatabaseLockedException -> 0x039d, SQLiteException -> 0x0399, all -> 0x0077 }
            r35 = r7
            r7 = 0
            boolean r1 = r1.w(r7, r4)     // Catch:{ SQLiteFullException -> 0x038c, SQLiteDatabaseLockedException -> 0x0380, SQLiteException -> 0x0372, all -> 0x0077 }
            r7 = 2
            if (r1 == 0) goto L_0x014a
            r1 = 5
            java.lang.String[] r0 = new java.lang.String[r1]     // Catch:{ SQLiteFullException -> 0x0147, SQLiteDatabaseLockedException -> 0x0090, SQLiteException -> 0x0144, all -> 0x0077 }
            r19 = 0
            r0[r19] = r14     // Catch:{ SQLiteFullException -> 0x0147, SQLiteDatabaseLockedException -> 0x0090, SQLiteException -> 0x0144, all -> 0x0077 }
            r21 = 1
            r0[r21] = r13     // Catch:{ SQLiteFullException -> 0x0147, SQLiteDatabaseLockedException -> 0x0090, SQLiteException -> 0x0144, all -> 0x0077 }
            r0[r7] = r12     // Catch:{ SQLiteFullException -> 0x0147, SQLiteDatabaseLockedException -> 0x0090, SQLiteException -> 0x0144, all -> 0x0077 }
            java.lang.String r21 = "app_version"
            r22 = 3
            r0[r22] = r21     // Catch:{ SQLiteFullException -> 0x0147, SQLiteDatabaseLockedException -> 0x0090, SQLiteException -> 0x0144, all -> 0x0077 }
            java.lang.String r21 = "app_version_int"
            r22 = 4
            r0[r22] = r21     // Catch:{ SQLiteFullException -> 0x0147, SQLiteDatabaseLockedException -> 0x0090, SQLiteException -> 0x0144, all -> 0x0077 }
        L_0x0141:
            r24 = r0
            goto L_0x014c
        L_0x0144:
            r0 = move-exception
            goto L_0x007f
        L_0x0147:
            r0 = move-exception
            goto L_0x00a2
        L_0x014a:
            r1 = 5
            goto L_0x0141
        L_0x014c:
            java.lang.String r23 = "messages"
            java.lang.String r29 = "rowid asc"
            r18 = 100
            java.lang.String r30 = java.lang.Integer.toString(r18)     // Catch:{ SQLiteFullException -> 0x038c, SQLiteDatabaseLockedException -> 0x0380, SQLiteException -> 0x0372, all -> 0x0077 }
            r27 = 0
            r28 = 0
            r22 = r5
            android.database.Cursor r1 = r22.query(r23, r24, r25, r26, r27, r28, r29, r30)     // Catch:{ SQLiteFullException -> 0x038c, SQLiteDatabaseLockedException -> 0x0380, SQLiteException -> 0x0372, all -> 0x0077 }
        L_0x0160:
            boolean r0 = r1.moveToNext()     // Catch:{ SQLiteFullException -> 0x0364, SQLiteDatabaseLockedException -> 0x0357, SQLiteException -> 0x0349 }
            b3.Y r7 = r15.f8737f
            if (r0 == 0) goto L_0x030e
            r23 = r12
            r12 = 0
            long r32 = r1.getLong(r12)     // Catch:{ SQLiteFullException -> 0x0307, SQLiteDatabaseLockedException -> 0x0301, SQLiteException -> 0x02fa }
            r12 = 1
            int r0 = r1.getInt(r12)     // Catch:{ SQLiteFullException -> 0x0307, SQLiteDatabaseLockedException -> 0x0301, SQLiteException -> 0x02fa }
            r24 = r13
            r12 = 2
            byte[] r13 = r1.getBlob(r12)     // Catch:{ SQLiteFullException -> 0x02f2, SQLiteDatabaseLockedException -> 0x02e3, SQLiteException -> 0x02ea }
            b3.g r12 = r15.f8735d     // Catch:{ SQLiteFullException -> 0x02f2, SQLiteDatabaseLockedException -> 0x02e3, SQLiteException -> 0x02ea }
            r25 = r14
            r14 = 0
            boolean r12 = r12.w(r14, r4)     // Catch:{ SQLiteFullException -> 0x01a4, SQLiteDatabaseLockedException -> 0x019e, SQLiteException -> 0x0197 }
            if (r12 == 0) goto L_0x01ab
            r12 = 3
            java.lang.String r14 = r1.getString(r12)     // Catch:{ SQLiteFullException -> 0x01a4, SQLiteDatabaseLockedException -> 0x019e, SQLiteException -> 0x0197 }
            r12 = 4
            long r26 = r1.getLong(r12)     // Catch:{ SQLiteFullException -> 0x01a4, SQLiteDatabaseLockedException -> 0x019e, SQLiteException -> 0x0197 }
            r12 = r3
            r2 = r26
            goto L_0x01af
        L_0x0194:
            r0 = move-exception
            goto L_0x0346
        L_0x0197:
            r0 = move-exception
            r12 = r3
        L_0x0199:
            r27 = r9
        L_0x019b:
            r4 = 0
            goto L_0x0354
        L_0x019e:
            r12 = r3
        L_0x019f:
            r27 = r9
        L_0x01a1:
            r4 = 0
            goto L_0x0361
        L_0x01a4:
            r0 = move-exception
            r12 = r3
        L_0x01a6:
            r27 = r9
        L_0x01a8:
            r4 = 0
            goto L_0x036f
        L_0x01ab:
            r12 = r3
            r2 = r16
            r14 = 0
        L_0x01af:
            if (r0 != 0) goto L_0x01fc
            r26 = r4
            android.os.Parcel r4 = android.os.Parcel.obtain()     // Catch:{ SQLiteFullException -> 0x01fa, SQLiteDatabaseLockedException -> 0x019f, SQLiteException -> 0x01f8 }
            int r0 = r13.length     // Catch:{ b -> 0x01e4, all -> 0x01e0 }
            r27 = r9
            r9 = 0
            r4.unmarshall(r13, r9, r0)     // Catch:{ b -> 0x01e6 }
            r4.setDataPosition(r9)     // Catch:{ b -> 0x01e6 }
            android.os.Parcelable$Creator<b3.w> r0 = b3.C0397w.CREATOR     // Catch:{ b -> 0x01e6 }
            java.lang.Object r0 = r0.createFromParcel(r4)     // Catch:{ b -> 0x01e6 }
            b3.w r0 = (b3.C0397w) r0     // Catch:{ b -> 0x01e6 }
            r4.recycle()     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            if (r0 == 0) goto L_0x01d6
            b3.Q r4 = new b3.Q     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            r4.<init>(r0, r14, r2)     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            r6.add(r4)     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
        L_0x01d6:
            r2 = 3
            r4 = 0
            goto L_0x02d3
        L_0x01da:
            r0 = move-exception
            goto L_0x019b
        L_0x01dc:
            r0 = move-exception
            goto L_0x01a8
        L_0x01de:
            r0 = move-exception
            goto L_0x01f4
        L_0x01e0:
            r0 = move-exception
            r27 = r9
            goto L_0x01f4
        L_0x01e4:
            r27 = r9
        L_0x01e6:
            b3.C0389s0.l(r7)     // Catch:{ all -> 0x01de }
            b3.W r0 = r7.f8421g     // Catch:{ all -> 0x01de }
            java.lang.String r2 = "Failed to load event from local database"
            r0.a(r2)     // Catch:{ all -> 0x01de }
            r4.recycle()     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            goto L_0x01d6
        L_0x01f4:
            r4.recycle()     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            throw r0     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
        L_0x01f8:
            r0 = move-exception
            goto L_0x0199
        L_0x01fa:
            r0 = move-exception
            goto L_0x01a6
        L_0x01fc:
            r26 = r4
            r27 = r9
            r4 = 1
            if (r0 != r4) goto L_0x023a
            android.os.Parcel r4 = android.os.Parcel.obtain()     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            int r0 = r13.length     // Catch:{ b -> 0x021d }
            r9 = 0
            r4.unmarshall(r13, r9, r0)     // Catch:{ b -> 0x021d }
            r4.setDataPosition(r9)     // Catch:{ b -> 0x021d }
            android.os.Parcelable$Creator<b3.M1> r0 = b3.M1.CREATOR     // Catch:{ b -> 0x021d }
            java.lang.Object r0 = r0.createFromParcel(r4)     // Catch:{ b -> 0x021d }
            b3.M1 r0 = (b3.M1) r0     // Catch:{ b -> 0x021d }
            r4.recycle()     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            goto L_0x022b
        L_0x021b:
            r0 = move-exception
            goto L_0x0236
        L_0x021d:
            b3.C0389s0.l(r7)     // Catch:{ all -> 0x021b }
            b3.W r0 = r7.f8421g     // Catch:{ all -> 0x021b }
            java.lang.String r7 = "Failed to load user property from local database"
            r0.a(r7)     // Catch:{ all -> 0x021b }
            r4.recycle()     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            r0 = 0
        L_0x022b:
            if (r0 == 0) goto L_0x01d6
            b3.Q r4 = new b3.Q     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            r4.<init>(r0, r14, r2)     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            r6.add(r4)     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            goto L_0x01d6
        L_0x0236:
            r4.recycle()     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            throw r0     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
        L_0x023a:
            r4 = 2
            if (r0 != r4) goto L_0x0275
            android.os.Parcel r9 = android.os.Parcel.obtain()     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            int r0 = r13.length     // Catch:{ b -> 0x0257 }
            r4 = 0
            r9.unmarshall(r13, r4, r0)     // Catch:{ b -> 0x0257 }
            r9.setDataPosition(r4)     // Catch:{ b -> 0x0257 }
            android.os.Parcelable$Creator<b3.e> r0 = b3.C0347e.CREATOR     // Catch:{ b -> 0x0257 }
            java.lang.Object r0 = r0.createFromParcel(r9)     // Catch:{ b -> 0x0257 }
            b3.e r0 = (b3.C0347e) r0     // Catch:{ b -> 0x0257 }
            r9.recycle()     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            goto L_0x0265
        L_0x0255:
            r0 = move-exception
            goto L_0x0271
        L_0x0257:
            b3.C0389s0.l(r7)     // Catch:{ all -> 0x0255 }
            b3.W r0 = r7.f8421g     // Catch:{ all -> 0x0255 }
            java.lang.String r4 = "Failed to load conditional user property from local database"
            r0.a(r4)     // Catch:{ all -> 0x0255 }
            r9.recycle()     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            r0 = 0
        L_0x0265:
            if (r0 == 0) goto L_0x01d6
            b3.Q r4 = new b3.Q     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            r4.<init>(r0, r14, r2)     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            r6.add(r4)     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            goto L_0x01d6
        L_0x0271:
            r9.recycle()     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            throw r0     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
        L_0x0275:
            r4 = 4
            if (r0 != r4) goto L_0x02ba
            android.os.Parcel r9 = android.os.Parcel.obtain()     // Catch:{ SQLiteFullException -> 0x01dc, SQLiteDatabaseLockedException -> 0x01a1, SQLiteException -> 0x01da }
            int r0 = r13.length     // Catch:{ b -> 0x029b, all -> 0x0298 }
            r4 = 0
            r9.unmarshall(r13, r4, r0)     // Catch:{ b -> 0x029c }
            r9.setDataPosition(r4)     // Catch:{ b -> 0x029c }
            android.os.Parcelable$Creator<b3.v> r0 = b3.C0395v.CREATOR     // Catch:{ b -> 0x029c }
            java.lang.Object r0 = r0.createFromParcel(r9)     // Catch:{ b -> 0x029c }
            b3.v r0 = (b3.C0395v) r0     // Catch:{ b -> 0x029c }
            r9.recycle()     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            goto L_0x02aa
        L_0x0290:
            r0 = move-exception
            goto L_0x0354
        L_0x0293:
            r0 = move-exception
            goto L_0x036f
        L_0x0296:
            r0 = move-exception
            goto L_0x02b6
        L_0x0298:
            r0 = move-exception
            r4 = 0
            goto L_0x02b6
        L_0x029b:
            r4 = 0
        L_0x029c:
            b3.C0389s0.l(r7)     // Catch:{ all -> 0x0296 }
            b3.W r0 = r7.f8421g     // Catch:{ all -> 0x0296 }
            java.lang.String r7 = "Failed to load default event parameters from local database"
            r0.a(r7)     // Catch:{ all -> 0x0296 }
            r9.recycle()     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            r0 = 0
        L_0x02aa:
            if (r0 == 0) goto L_0x02b4
            b3.Q r7 = new b3.Q     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            r7.<init>(r0, r14, r2)     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            r6.add(r7)     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
        L_0x02b4:
            r2 = 3
            goto L_0x02d3
        L_0x02b6:
            r9.recycle()     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            throw r0     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
        L_0x02ba:
            r2 = 3
            r4 = 0
            if (r0 != r2) goto L_0x02c9
            b3.C0389s0.l(r7)     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            b3.W r0 = r7.f8428o     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            java.lang.String r3 = "Skipping app launch break"
            r0.a(r3)     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            goto L_0x02d3
        L_0x02c9:
            b3.C0389s0.l(r7)     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            b3.W r0 = r7.f8421g     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            java.lang.String r3 = "Unknown record type in local database"
            r0.a(r3)     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
        L_0x02d3:
            r2 = r63
            r3 = r12
            r12 = r23
            r13 = r24
            r14 = r25
            r4 = r26
            r9 = r27
            r7 = 2
            goto L_0x0160
        L_0x02e3:
            r12 = r3
            r27 = r9
        L_0x02e6:
            r25 = r14
            goto L_0x01a1
        L_0x02ea:
            r0 = move-exception
            r12 = r3
            r27 = r9
        L_0x02ee:
            r25 = r14
            goto L_0x019b
        L_0x02f2:
            r0 = move-exception
            r12 = r3
            r27 = r9
        L_0x02f6:
            r25 = r14
            goto L_0x01a8
        L_0x02fa:
            r0 = move-exception
            r12 = r3
            r27 = r9
            r24 = r13
            goto L_0x02ee
        L_0x0301:
            r12 = r3
            r27 = r9
            r24 = r13
            goto L_0x02e6
        L_0x0307:
            r0 = move-exception
            r12 = r3
            r27 = r9
            r24 = r13
            goto L_0x02f6
        L_0x030e:
            r27 = r9
            r23 = r12
            r24 = r13
            r25 = r14
            r4 = 0
            r12 = r3
            java.lang.String r0 = "messages"
            java.lang.String r2 = "rowid <= ?"
            java.lang.String r3 = java.lang.Long.toString(r32)     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            int r0 = r5.delete(r0, r2, r3)     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            int r2 = r6.size()     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            if (r0 >= r2) goto L_0x0338
            b3.C0389s0.l(r7)     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            b3.W r0 = r7.f8421g     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            java.lang.String r2 = "Fewer entries removed from local database than expected"
            r0.a(r2)     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
        L_0x0338:
            r5.setTransactionSuccessful()     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            r5.endTransaction()     // Catch:{ SQLiteFullException -> 0x0293, SQLiteDatabaseLockedException -> 0x0361, SQLiteException -> 0x0290 }
            r1.close()
            r5.close()
            goto L_0x0493
        L_0x0346:
            r15 = r1
            goto L_0x046a
        L_0x0349:
            r0 = move-exception
            r27 = r9
            r23 = r12
            r24 = r13
            r25 = r14
            r4 = 0
            r12 = r3
        L_0x0354:
            r2 = 5
            goto L_0x03ec
        L_0x0357:
            r27 = r9
            r23 = r12
            r24 = r13
            r25 = r14
            r4 = 0
            r12 = r3
        L_0x0361:
            r2 = 5
            goto L_0x041d
        L_0x0364:
            r0 = move-exception
            r27 = r9
            r23 = r12
            r24 = r13
            r25 = r14
            r4 = 0
            r12 = r3
        L_0x036f:
            r2 = 5
            goto L_0x0440
        L_0x0372:
            r0 = move-exception
        L_0x0373:
            r27 = r9
            r23 = r12
            r24 = r13
            r25 = r14
            r4 = 0
            r12 = r3
            r2 = 5
            goto L_0x03d0
        L_0x0380:
            r27 = r9
            r23 = r12
            r24 = r13
            r25 = r14
            r4 = 0
            r12 = r3
            r2 = 5
            goto L_0x03d2
        L_0x038c:
            r0 = move-exception
        L_0x038d:
            r27 = r9
            r23 = r12
            r24 = r13
            r25 = r14
            r4 = 0
            r12 = r3
            r2 = 5
            goto L_0x03d4
        L_0x0399:
            r0 = move-exception
            r35 = r7
            goto L_0x0373
        L_0x039d:
            r35 = r7
            goto L_0x0380
        L_0x03a0:
            r0 = move-exception
            r35 = r7
            goto L_0x038d
        L_0x03a4:
            r0 = move-exception
            r35 = r7
            goto L_0x0373
        L_0x03a8:
            r0 = move-exception
            r35 = r7
            goto L_0x038d
        L_0x03ac:
            r0 = move-exception
            r34 = r4
            goto L_0x00e6
        L_0x03b1:
            r0 = move-exception
            r34 = r4
            r35 = r7
            r27 = r9
            r23 = r12
            r24 = r13
            r25 = r14
            r2 = 5
            r4 = 0
            r12 = r3
            r1 = 0
        L_0x03c2:
            if (r1 == 0) goto L_0x03cc
            r1.close()     // Catch:{ SQLiteFullException -> 0x03ca, SQLiteDatabaseLockedException -> 0x03d2, SQLiteException -> 0x03c8, all -> 0x0077 }
            goto L_0x03cc
        L_0x03c8:
            r0 = move-exception
            goto L_0x03d0
        L_0x03ca:
            r0 = move-exception
            goto L_0x03d4
        L_0x03cc:
            throw r0     // Catch:{ SQLiteFullException -> 0x03ca, SQLiteDatabaseLockedException -> 0x03d2, SQLiteException -> 0x03c8, all -> 0x0077 }
        L_0x03cd:
            r15 = 0
            goto L_0x046a
        L_0x03d0:
            r1 = 0
            goto L_0x03ec
        L_0x03d2:
            r1 = 0
            goto L_0x041d
        L_0x03d4:
            r1 = 0
            goto L_0x0440
        L_0x03d7:
            r0 = move-exception
            r5 = 0
            goto L_0x03cd
        L_0x03da:
            r0 = move-exception
            r34 = r4
            r35 = r7
            r27 = r9
            r23 = r12
            r24 = r13
            r25 = r14
            r2 = 5
            r4 = 0
            r12 = r3
            r1 = 0
            r5 = 0
        L_0x03ec:
            if (r5 == 0) goto L_0x03f7
            boolean r3 = r5.inTransaction()     // Catch:{ all -> 0x0194 }
            if (r3 == 0) goto L_0x03f7
            r5.endTransaction()     // Catch:{ all -> 0x0194 }
        L_0x03f7:
            b3.Y r3 = r15.f8737f     // Catch:{ all -> 0x0194 }
            b3.C0389s0.l(r3)     // Catch:{ all -> 0x0194 }
            b3.W r3 = r3.f8421g     // Catch:{ all -> 0x0194 }
            r3.b(r0, r11)     // Catch:{ all -> 0x0194 }
            r3 = 1
            r10.f8378e = r3     // Catch:{ all -> 0x0194 }
            if (r1 == 0) goto L_0x0409
            r1.close()
        L_0x0409:
            if (r5 == 0) goto L_0x0455
            goto L_0x042a
        L_0x040c:
            r34 = r4
            r35 = r7
            r27 = r9
            r23 = r12
            r24 = r13
            r25 = r14
            r2 = 5
            r4 = 0
            r12 = r3
            r1 = 0
            r5 = 0
        L_0x041d:
            long r13 = (long) r8
            android.os.SystemClock.sleep(r13)     // Catch:{ all -> 0x0194 }
            int r8 = r8 + 20
            if (r1 == 0) goto L_0x0428
            r1.close()
        L_0x0428:
            if (r5 == 0) goto L_0x0455
        L_0x042a:
            r5.close()
            goto L_0x0455
        L_0x042e:
            r0 = move-exception
            r34 = r4
            r35 = r7
            r27 = r9
            r23 = r12
            r24 = r13
            r25 = r14
            r2 = 5
            r4 = 0
            r12 = r3
            r1 = 0
            r5 = 0
        L_0x0440:
            b3.Y r3 = r15.f8737f     // Catch:{ all -> 0x0194 }
            b3.C0389s0.l(r3)     // Catch:{ all -> 0x0194 }
            b3.W r3 = r3.f8421g     // Catch:{ all -> 0x0194 }
            r3.b(r0, r11)     // Catch:{ all -> 0x0194 }
            r3 = 1
            r10.f8378e = r3     // Catch:{ all -> 0x0194 }
            if (r1 == 0) goto L_0x0452
            r1.close()
        L_0x0452:
            if (r5 == 0) goto L_0x0455
            goto L_0x042a
        L_0x0455:
            int r3 = r12 + 1
            r1 = r62
            r2 = r63
            r12 = r23
            r13 = r24
            r14 = r25
            r9 = r27
            r4 = r34
            r7 = r35
            r5 = 5
            goto L_0x0067
        L_0x046a:
            if (r15 == 0) goto L_0x046f
            r15.close()
        L_0x046f:
            if (r5 == 0) goto L_0x0474
            r5.close()
        L_0x0474:
            throw r0
        L_0x0475:
            r34 = r4
            r35 = r7
            r27 = r9
            r4 = 0
            b3.Y r0 = r15.f8737f
            b3.C0389s0.l(r0)
            java.lang.String r1 = "Failed to read events from database in reasonable time"
            b3.W r0 = r0.j
            r0.a(r1)
            goto L_0x0047
        L_0x048a:
            r34 = r4
            r35 = r7
            r20 = r8
            r27 = r9
            r4 = 0
        L_0x0493:
            if (r6 == 0) goto L_0x04a2
            r1 = r27
            r1.addAll(r6)
            int r0 = r6.size()
            r3 = r63
            r2 = r0
            goto L_0x04a7
        L_0x04a2:
            r1 = r27
            r3 = r63
            r2 = 0
        L_0x04a7:
            if (r3 == 0) goto L_0x04bc
            r5 = 100
            r6 = r35
            if (r2 >= r5) goto L_0x04c0
            java.lang.String r0 = r6.f8354c
            b3.Q r7 = new b3.Q
            long r8 = r6.j
            r7.<init>(r3, r0, r8)
            r1.add(r7)
            goto L_0x04c0
        L_0x04bc:
            r6 = r35
            r5 = 100
        L_0x04c0:
            b3.G r0 = b3.H.f8129P0
            r7 = r34
            b3.g r8 = r7.f8735d
            r9 = 0
            boolean r10 = r8.w(r9, r0)
            int r11 = r1.size()
            r0 = r6
            r6 = 0
        L_0x04d1:
            if (r6 >= r11) goto L_0x067d
            java.lang.Object r12 = r1.get(r6)
            b3.Q r12 = (b3.Q) r12
            J2.a r13 = r12.f8322a
            b3.G r14 = b3.H.f8159d1
            boolean r15 = r8.w(r9, r14)
            if (r15 == 0) goto L_0x056d
            java.lang.String r9 = r12.f8323b
            boolean r15 = android.text.TextUtils.isEmpty(r9)
            if (r15 != 0) goto L_0x056d
            java.lang.String r15 = r0.f8352a
            r22 = r15
            b3.R1 r15 = new b3.R1
            r21 = r15
            long r4 = r0.f8350D
            r58 = r4
            int r4 = r0.f8351E
            r60 = r4
            java.lang.String r4 = r0.f8353b
            r23 = r4
            long r4 = r12.f8324c
            r25 = r4
            java.lang.String r4 = r0.f8355d
            r27 = r4
            long r4 = r0.f8356e
            r28 = r4
            long r4 = r0.f8357f
            r30 = r4
            java.lang.String r4 = r0.f8358g
            r32 = r4
            boolean r4 = r0.f8359h
            r33 = r4
            boolean r4 = r0.f8360i
            r34 = r4
            java.lang.String r4 = r0.f8361k
            r35 = r4
            long r4 = r0.f8362l
            r36 = r4
            int r4 = r0.f8363m
            r38 = r4
            boolean r4 = r0.f8364n
            r39 = r4
            boolean r4 = r0.f8365o
            r40 = r4
            java.lang.Boolean r4 = r0.f8366p
            r41 = r4
            long r4 = r0.f8367q
            r42 = r4
            java.util.List r4 = r0.f8368r
            r44 = r4
            java.lang.String r4 = r0.f8369s
            r45 = r4
            java.lang.String r4 = r0.f8370t
            r46 = r4
            java.lang.String r4 = r0.f8371u
            r47 = r4
            boolean r4 = r0.f8372v
            r48 = r4
            long r4 = r0.f8373w
            r49 = r4
            int r4 = r0.x
            r51 = r4
            java.lang.String r4 = r0.f8374y
            r52 = r4
            int r4 = r0.f8375z
            r53 = r4
            long r4 = r0.f8347A
            r54 = r4
            java.lang.String r4 = r0.f8348B
            r56 = r4
            java.lang.String r0 = r0.f8349C
            r57 = r0
            r24 = r9
            r21.<init>((java.lang.String) r22, (java.lang.String) r23, (java.lang.String) r24, (long) r25, (java.lang.String) r27, (long) r28, (long) r30, (java.lang.String) r32, (boolean) r33, (boolean) r34, (java.lang.String) r35, (long) r36, (int) r38, (boolean) r39, (boolean) r40, (java.lang.Boolean) r41, (long) r42, (java.util.List) r44, (java.lang.String) r45, (java.lang.String) r46, (java.lang.String) r47, (boolean) r48, (long) r49, (int) r51, (java.lang.String) r52, (int) r53, (long) r54, (java.lang.String) r56, (java.lang.String) r57, (long) r58, (int) r60)
            goto L_0x056e
        L_0x056d:
            r15 = r0
        L_0x056e:
            boolean r0 = r13 instanceof b3.C0397w
            b3.Y r4 = r7.f8737f
            if (r0 == 0) goto L_0x061b
            android.content.Context r5 = r7.f8732a
            M2.a r9 = r7.f8741k
            if (r10 == 0) goto L_0x059d
            r9.getClass()     // Catch:{ RemoteException -> 0x0595 }
            long r21 = java.lang.System.currentTimeMillis()     // Catch:{ RemoteException -> 0x0595 }
            r9.getClass()     // Catch:{ RemoteException -> 0x058d }
            long r23 = android.os.SystemClock.elapsedRealtime()     // Catch:{ RemoteException -> 0x058d }
            r28 = r21
            r30 = r23
            goto L_0x05a1
        L_0x058d:
            r0 = move-exception
            r12 = r62
            r30 = r16
            r24 = r21
            goto L_0x05e5
        L_0x0595:
            r0 = move-exception
            r12 = r62
            r24 = r16
            r30 = r24
            goto L_0x05e5
        L_0x059d:
            r28 = r16
            r30 = r28
        L_0x05a1:
            b3.w r13 = (b3.C0397w) r13     // Catch:{ RemoteException -> 0x05e0 }
            r12 = r62
            r12.M(r13, r15)     // Catch:{ RemoteException -> 0x05de }
            if (r10 == 0) goto L_0x05db
            b3.C0389s0.l(r4)     // Catch:{ RemoteException -> 0x05de }
            b3.W r0 = r4.f8428o     // Catch:{ RemoteException -> 0x05de }
            java.lang.String r13 = "Logging telemetry for logEvent from database"
            r0.a(r13)     // Catch:{ RemoteException -> 0x05de }
            C.c r0 = C.c.f461e     // Catch:{ RemoteException -> 0x05de }
            if (r0 != 0) goto L_0x05bf
            C.c r0 = new C.c     // Catch:{ RemoteException -> 0x05de }
            r0.<init>((android.content.Context) r5, (b3.C0389s0) r7)     // Catch:{ RemoteException -> 0x05de }
            C.c.f461e = r0     // Catch:{ RemoteException -> 0x05de }
        L_0x05bf:
            C.c r21 = C.c.f461e     // Catch:{ RemoteException -> 0x05de }
            r9.getClass()     // Catch:{ RemoteException -> 0x05de }
            long r26 = java.lang.System.currentTimeMillis()     // Catch:{ RemoteException -> 0x05de }
            r9.getClass()     // Catch:{ RemoteException -> 0x05de }
            long r13 = android.os.SystemClock.elapsedRealtime()     // Catch:{ RemoteException -> 0x05de }
            long r13 = r13 - r30
            int r0 = (int) r13     // Catch:{ RemoteException -> 0x05de }
            r22 = 0
            r23 = r0
            r24 = r28
            r21.G(r22, r23, r24, r26)     // Catch:{ RemoteException -> 0x05de }
        L_0x05db:
            r5 = 0
            goto L_0x0674
        L_0x05de:
            r0 = move-exception
            goto L_0x05e3
        L_0x05e0:
            r0 = move-exception
            r12 = r62
        L_0x05e3:
            r24 = r28
        L_0x05e5:
            b3.C0389s0.l(r4)
            java.lang.String r13 = "Failed to send event to the service"
            b3.W r4 = r4.f8421g
            r4.b(r0, r13)
            if (r10 == 0) goto L_0x05db
            int r0 = (r24 > r16 ? 1 : (r24 == r16 ? 0 : -1))
            if (r0 == 0) goto L_0x05db
            C.c r0 = C.c.f461e
            if (r0 != 0) goto L_0x0600
            C.c r0 = new C.c
            r0.<init>((android.content.Context) r5, (b3.C0389s0) r7)
            C.c.f461e = r0
        L_0x0600:
            C.c r21 = C.c.f461e
            r9.getClass()
            long r26 = java.lang.System.currentTimeMillis()
            r9.getClass()
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r4 = r4 - r30
            int r0 = (int) r4
            r22 = 13
            r23 = r0
            r21.G(r22, r23, r24, r26)
            goto L_0x05db
        L_0x061b:
            r12 = r62
            boolean r0 = r13 instanceof b3.M1
            if (r0 == 0) goto L_0x0633
            b3.M1 r13 = (b3.M1) r13     // Catch:{ RemoteException -> 0x0627 }
            r12.L(r13, r15)     // Catch:{ RemoteException -> 0x0627 }
            goto L_0x05db
        L_0x0627:
            r0 = move-exception
            b3.C0389s0.l(r4)
            java.lang.String r5 = "Failed to send user property to the service"
            b3.W r4 = r4.f8421g
            r4.b(r0, r5)
            goto L_0x05db
        L_0x0633:
            boolean r0 = r13 instanceof b3.C0347e
            if (r0 == 0) goto L_0x0649
            b3.e r13 = (b3.C0347e) r13     // Catch:{ RemoteException -> 0x063d }
            r12.F(r13, r15)     // Catch:{ RemoteException -> 0x063d }
            goto L_0x05db
        L_0x063d:
            r0 = move-exception
            b3.C0389s0.l(r4)
            java.lang.String r5 = "Failed to send conditional user property to the service"
            b3.W r4 = r4.f8421g
            r4.b(r0, r5)
            goto L_0x05db
        L_0x0649:
            r5 = 0
            boolean r0 = r8.w(r5, r14)
            if (r0 == 0) goto L_0x066a
            boolean r0 = r13 instanceof b3.C0395v
            if (r0 == 0) goto L_0x066a
            b3.v r13 = (b3.C0395v) r13     // Catch:{ RemoteException -> 0x065e }
            android.os.Bundle r0 = r13.f()     // Catch:{ RemoteException -> 0x065e }
            r12.k(r0, r15)     // Catch:{ RemoteException -> 0x065e }
            goto L_0x0674
        L_0x065e:
            r0 = move-exception
            b3.C0389s0.l(r4)
            java.lang.String r9 = "Failed to send default event parameters to the service"
            b3.W r4 = r4.f8421g
            r4.b(r0, r9)
            goto L_0x0674
        L_0x066a:
            b3.C0389s0.l(r4)
            java.lang.String r0 = "Discarding data. Unrecognized parcel type."
            b3.W r4 = r4.f8421g
            r4.a(r0)
        L_0x0674:
            int r6 = r6 + 1
            r9 = r5
            r0 = r15
            r4 = 0
            r5 = 100
            goto L_0x04d1
        L_0x067d:
            r12 = r62
            int r8 = r20 + 1
            r4 = r7
            r1 = r12
            r6 = 100
            r7 = r0
            r0 = r2
            r2 = r3
            r3 = r61
            goto L_0x001e
        L_0x068c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0376n1.E(b3.K, J2.a, b3.R1):void");
    }

    public final void F(C0347e eVar) {
        boolean z9;
        m();
        n();
        C0389s0 s0Var = (C0389s0) this.f2148b;
        s0Var.getClass();
        S n5 = s0Var.n();
        C0389s0 s0Var2 = (C0389s0) n5.f2148b;
        C0389s0.j(s0Var2.f8740i);
        byte[] R4 = P1.R(eVar);
        if (R4.length > 131072) {
            Y y8 = s0Var2.f8737f;
            C0389s0.l(y8);
            y8.f8422h.a("Conditional user property too long for local database. Sending directly to service");
            z9 = false;
        } else {
            z9 = n5.t(R4, 2);
        }
        A(new C0355g1(this, C(true), z9, new C0347e(eVar)));
    }

    public final boolean p() {
        return false;
    }

    public final void q(AtomicReference atomicReference) {
        m();
        n();
        A(new j(this, atomicReference, C(false)));
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0056  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r(android.os.Bundle r8) {
        /*
            r7 = this;
            r7.m()
            r7.n()
            b3.v r4 = new b3.v
            r4.<init>(r8)
            r7.y()
            java.lang.Object r0 = r7.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.g r1 = r0.f8735d
            r2 = 0
            b3.G r3 = b3.H.f8159d1
            boolean r1 = r1.w(r2, r3)
            r2 = 0
            if (r1 == 0) goto L_0x0059
            b3.S r0 = r0.n()
            java.lang.Object r1 = r0.f2148b
            b3.s0 r1 = (b3.C0389s0) r1
            b3.P1 r3 = r1.f8740i
            b3.C0389s0.j(r3)
            byte[] r3 = b3.P1.R(r4)
            b3.Y r1 = r1.f8737f
            if (r3 != 0) goto L_0x003f
            b3.C0389s0.l(r1)
            java.lang.String r0 = "Null default event parameters; not writing to database"
            b3.W r1 = r1.f8422h
            r1.a(r0)
        L_0x003d:
            r0 = 0
            goto L_0x0054
        L_0x003f:
            int r5 = r3.length
            r6 = 131072(0x20000, float:1.83671E-40)
            if (r5 <= r6) goto L_0x004f
            b3.C0389s0.l(r1)
            java.lang.String r0 = "Default event parameters too long for local database. Sending directly to service"
            b3.W r1 = r1.f8422h
            r1.a(r0)
            goto L_0x003d
        L_0x004f:
            r1 = 4
            boolean r0 = r0.t(r3, r1)
        L_0x0054:
            if (r0 == 0) goto L_0x0059
            r0 = 1
            r3 = 1
            goto L_0x005a
        L_0x0059:
            r3 = 0
        L_0x005a:
            b3.R1 r2 = r7.C(r2)
            E2.k r6 = new E2.k
            r0 = r6
            r1 = r7
            r5 = r8
            r0.<init>((b3.C0376n1) r1, (b3.R1) r2, (boolean) r3, (b3.C0395v) r4, (android.os.Bundle) r5)
            r7.A(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0376n1.r(android.os.Bundle):void");
    }

    public final void s() {
        m();
        n();
        if (!D()) {
            if (!t()) {
                C0389s0 s0Var = (C0389s0) this.f2148b;
                if (!s0Var.f8735d.p()) {
                    List<ResolveInfo> queryIntentServices = s0Var.f8732a.getPackageManager().queryIntentServices(new Intent().setClassName(s0Var.f8732a, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
                    if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                        Y y8 = s0Var.f8737f;
                        C0389s0.l(y8);
                        y8.f8421g.a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
                        return;
                    }
                    Intent intent = new Intent("com.google.android.gms.measurement.START");
                    intent.setComponent(new ComponentName(s0Var.f8732a, "com.google.android.gms.measurement.AppMeasurementService"));
                    C0373m1 m1Var = this.f8661d;
                    C0376n1 n1Var = m1Var.f8654c;
                    n1Var.m();
                    Context context = ((C0389s0) n1Var.f2148b).f8732a;
                    a b9 = a.b();
                    synchronized (m1Var) {
                        try {
                            if (m1Var.f8652a) {
                                Y y9 = ((C0389s0) m1Var.f8654c.f2148b).f8737f;
                                C0389s0.l(y9);
                                y9.f8428o.a("Connection attempt already in progress");
                                return;
                            }
                            C0376n1 n1Var2 = m1Var.f8654c;
                            Y y10 = ((C0389s0) n1Var2.f2148b).f8737f;
                            C0389s0.l(y10);
                            y10.f8428o.a("Using local app measurement service");
                            m1Var.f8652a = true;
                            b9.a(context, intent, n1Var2.f8661d, 129);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } else {
                this.f8661d.a();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0111  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean t() {
        /*
            r8 = this;
            r8.m()
            r8.n()
            java.lang.Boolean r0 = r8.f8663f
            if (r0 != 0) goto L_0x0130
            r8.m()
            r8.n()
            java.lang.Object r0 = r8.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.h0 r1 = r0.f8736e
            b3.C0389s0.j(r1)
            r1.m()
            android.content.SharedPreferences r2 = r1.q()
            java.lang.String r3 = "use_service"
            boolean r2 = r2.contains(r3)
            r4 = 0
            if (r2 != 0) goto L_0x002b
            r1 = 0
            goto L_0x0037
        L_0x002b:
            android.content.SharedPreferences r1 = r1.q()
            boolean r1 = r1.getBoolean(r3, r4)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
        L_0x0037:
            r2 = 1
            if (r1 == 0) goto L_0x0042
            boolean r5 = r1.booleanValue()
            if (r5 == 0) goto L_0x0042
            goto L_0x012a
        L_0x0042:
            java.lang.Object r5 = r8.f2148b
            b3.s0 r5 = (b3.C0389s0) r5
            b3.P r5 = r5.q()
            r5.n()
            int r5 = r5.f8309n
            if (r5 != r2) goto L_0x0054
        L_0x0051:
            r4 = 1
            goto L_0x00fa
        L_0x0054:
            b3.Y r5 = r0.f8737f
            b3.C0389s0.l(r5)
            b3.W r5 = r5.f8428o
            java.lang.String r6 = "Checking service availability"
            r5.a(r6)
            b3.P1 r5 = r0.f8740i
            b3.C0389s0.j(r5)
            F2.f r6 = F2.f.f1144b
            java.lang.Object r5 = r5.f2148b
            b3.s0 r5 = (b3.C0389s0) r5
            android.content.Context r5 = r5.f8732a
            r7 = 12451000(0xbdfcb8, float:1.7447567E-38)
            int r5 = r6.b(r5, r7)
            if (r5 == 0) goto L_0x00ec
            if (r5 == r2) goto L_0x00df
            r6 = 2
            if (r5 == r6) goto L_0x00bf
            r1 = 3
            if (r5 == r1) goto L_0x00b2
            r1 = 9
            if (r5 == r1) goto L_0x00a5
            r1 = 18
            if (r5 == r1) goto L_0x0098
            b3.Y r1 = r0.f8737f
            b3.C0389s0.l(r1)
            b3.W r1 = r1.j
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            java.lang.String r5 = "Unexpected service status"
            r1.b(r2, r5)
        L_0x0096:
            r2 = 0
            goto L_0x00fa
        L_0x0098:
            b3.Y r1 = r0.f8737f
            b3.C0389s0.l(r1)
            b3.W r1 = r1.j
            java.lang.String r4 = "Service updating"
            r1.a(r4)
            goto L_0x0051
        L_0x00a5:
            b3.Y r1 = r0.f8737f
            b3.C0389s0.l(r1)
            b3.W r1 = r1.j
            java.lang.String r2 = "Service invalid"
            r1.a(r2)
            goto L_0x0096
        L_0x00b2:
            b3.Y r1 = r0.f8737f
            b3.C0389s0.l(r1)
            b3.W r1 = r1.j
            java.lang.String r2 = "Service disabled"
            r1.a(r2)
            goto L_0x0096
        L_0x00bf:
            b3.Y r5 = r0.f8737f
            b3.C0389s0.l(r5)
            b3.W r5 = r5.f8427n
            java.lang.String r6 = "Service container out of date"
            r5.a(r6)
            b3.P1 r5 = r0.f8740i
            b3.C0389s0.j(r5)
            int r5 = r5.T()
            r6 = 17443(0x4423, float:2.4443E-41)
            if (r5 >= r6) goto L_0x00d9
            goto L_0x00fa
        L_0x00d9:
            if (r1 != 0) goto L_0x00dc
            goto L_0x00dd
        L_0x00dc:
            r2 = 0
        L_0x00dd:
            r4 = r2
            goto L_0x0096
        L_0x00df:
            b3.Y r1 = r0.f8737f
            b3.C0389s0.l(r1)
            b3.W r1 = r1.f8428o
            java.lang.String r5 = "Service missing"
            r1.a(r5)
            goto L_0x00fa
        L_0x00ec:
            b3.Y r1 = r0.f8737f
            b3.C0389s0.l(r1)
            b3.W r1 = r1.f8428o
            java.lang.String r4 = "Service available"
            r1.a(r4)
            goto L_0x0051
        L_0x00fa:
            if (r4 != 0) goto L_0x0111
            b3.g r1 = r0.f8735d
            boolean r1 = r1.p()
            if (r1 == 0) goto L_0x0111
            b3.Y r0 = r0.f8737f
            b3.C0389s0.l(r0)
            b3.W r0 = r0.f8421g
            java.lang.String r1 = "No way to upload. Consider using the full version of Analytics"
            r0.a(r1)
            goto L_0x0129
        L_0x0111:
            if (r2 == 0) goto L_0x0129
            b3.h0 r0 = r0.f8736e
            b3.C0389s0.j(r0)
            r0.m()
            android.content.SharedPreferences r0 = r0.q()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            r0.putBoolean(r3, r4)
            r0.apply()
        L_0x0129:
            r2 = r4
        L_0x012a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r8.f8663f = r0
        L_0x0130:
            java.lang.Boolean r0 = r8.f8663f
            boolean r0 = r0.booleanValue()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b3.C0376n1.t():boolean");
    }

    public final void u() {
        m();
        n();
        C0373m1 m1Var = this.f8661d;
        if (m1Var.f8653b != null && (m1Var.f8653b.a() || m1Var.f8653b.g())) {
            m1Var.f8653b.k();
        }
        m1Var.f8653b = null;
        try {
            a.b().c(((C0389s0) this.f2148b).f8732a, m1Var);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f8662e = null;
    }

    public final boolean v() {
        m();
        n();
        if (!t()) {
            return true;
        }
        P1 p12 = ((C0389s0) this.f2148b).f8740i;
        C0389s0.j(p12);
        if (p12.T() >= ((Integer) H.f8119K0.a((Object) null)).intValue()) {
            return true;
        }
        return false;
    }

    public final boolean w() {
        m();
        n();
        if (!t()) {
            return true;
        }
        P1 p12 = ((C0389s0) this.f2148b).f8740i;
        C0389s0.j(p12);
        if (p12.T() >= 241200) {
            return true;
        }
        return false;
    }

    public final void x(ComponentName componentName) {
        m();
        if (this.f8662e != null) {
            this.f8662e = null;
            Y y8 = ((C0389s0) this.f2148b).f8737f;
            C0389s0.l(y8);
            y8.f8428o.b(componentName, "Disconnected from device MeasurementService");
            m();
            s();
        }
    }

    public final void y() {
        ((C0389s0) this.f2148b).getClass();
    }

    public final void z() {
        m();
        C0010h hVar = this.f8666i;
        ((M2.a) hVar.f1666c).getClass();
        hVar.f1665b = SystemClock.elapsedRealtime();
        ((C0389s0) this.f2148b).getClass();
        this.f8664g.b(((Long) H.f8147Z.a((Object) null)).longValue());
    }
}
