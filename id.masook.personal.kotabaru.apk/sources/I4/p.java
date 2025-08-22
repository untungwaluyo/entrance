package I4;

import A3.u;
import I2.C0075g;
import K4.c;
import L7.d;
import L7.i;
import N7.j;
import V3.g;
import a.C0252a;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import c1.C0445n;
import c1.r;
import com.google.android.gms.internal.measurement.A1;
import com.google.firebase.messaging.FirebaseMessaging;
import f3.C0924a;
import f3.C0932i;
import f3.C0933j;
import f3.C0939p;
import f8.C0962s;
import f8.C0965v;
import f8.C0966w;
import f8.X;
import io.sentry.C1;
import io.sentry.C1207g0;
import io.sentry.C1220k;
import io.sentry.C1225l1;
import io.sentry.C1228m1;
import io.sentry.C1245q;
import io.sentry.F;
import io.sentry.M1;
import io.sentry.S1;
import io.sentry.V;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.C1161b;
import io.sentry.android.core.C1162c;
import io.sentry.android.core.C1165f;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.hints.a;
import io.sentry.m2;
import io.sentry.protocol.n;
import io.sentry.protocol.t;
import io.sentry.t2;
import io.sentry.u2;
import io.sentry.v2;
import io.sentry.w2;
import io.sentry.y2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import k4.u0;
import org.json.JSONException;
import org.json.JSONObject;
import u2.C1759a;
import v7.C1806a;
import w2.f;
import w2.h;
import x2.b;
import y.C1857i;
import y.C1858j;
import y.C1862n;
import y1.C1868e;

public final /* synthetic */ class p implements C0932i, C1858j, C0924a, C1225l1, y2, C1228m1, b, f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2663a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2664b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f2665c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f2666d;

    public /* synthetic */ p(i iVar, C0965v vVar, V7.p pVar) {
        this.f2663a = 1;
        this.f2664b = iVar;
        this.f2665c = vVar;
        this.f2666d = (j) pVar;
    }

    public Object E() {
        C1759a aVar = (C1759a) this.f2664b;
        h hVar = (h) aVar.f23453d;
        hVar.getClass();
        p2.i iVar = (p2.i) this.f2665c;
        p2.h hVar2 = (p2.h) this.f2666d;
        if (Log.isLoggable(C1806a.h("SQLiteEventStore"), 3)) {
            new StringBuilder("Storing event with priority=").append(iVar.f22167c);
        }
        ((Long) hVar.d(new p(hVar, hVar2, iVar, 7))).getClass();
        aVar.f23450a.a(iVar, 1, false);
        return null;
    }

    public void a(v2 v2Var) {
        boolean z9;
        u2 u2Var;
        String str;
        ConcurrentHashMap concurrentHashMap;
        boolean z10 = false;
        C1 c12 = (C1) this.f2664b;
        if (v2Var != null) {
            c12.getClass();
            M1 m12 = (M1) this.f2665c;
            if (m12.c() != null) {
                z9 = true;
            } else {
                z9 = false;
            }
            String str2 = null;
            if (z9) {
                u2Var = u2.Crashed;
            } else {
                u2Var = null;
            }
            if (u2.Crashed == u2Var || m12.d()) {
                z10 = true;
            }
            n nVar = m12.f17966d;
            if (nVar == null || (concurrentHashMap = nVar.f19220f) == null || !concurrentHashMap.containsKey("user-agent")) {
                str = null;
            } else {
                str = (String) m12.f17966d.f19220f.get("user-agent");
            }
            Object m4 = A1.m((F) this.f2666d);
            if (m4 instanceof a) {
                str2 = ((a) m4).e();
                u2Var = u2.Abnormal;
            }
            if (v2Var.c(u2Var, str, z10, str2) && v2Var.f19483g != u2.Ok) {
                v2Var.b(u0.f());
                return;
            }
            return;
        }
        ((m2) c12.f18017b).getLogger().h(S1.INFO, "Session is null on scope.withSession", new Object[0]);
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: type inference failed for: r6v10, types: [java.lang.Object, g6.a] */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x007a A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0072  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object apply(java.lang.Object r26) {
        /*
            r25 = this;
            r1 = r25
            java.lang.String r2 = "bytes"
            java.lang.String r3 = "PRAGMA page_size"
            java.lang.String r4 = "PRAGMA page_count"
            r6 = 5
            r7 = 4
            r8 = 3
            s2.c r9 = s2.C1715c.CACHE_FULL
            r10 = 2
            java.lang.Object r11 = r1.f2666d
            r12 = 0
            java.lang.Object r13 = r1.f2665c
            java.lang.Object r14 = r1.f2664b
            r15 = 1
            int r0 = r1.f2663a
            switch(r0) {
                case 7: goto L_0x02a5;
                case 8: goto L_0x014f;
                default: goto L_0x001b;
            }
        L_0x001b:
            r0 = r26
            android.database.Cursor r0 = (android.database.Cursor) r0
            w2.h r14 = (w2.h) r14
            r14.getClass()
        L_0x0024:
            boolean r2 = r0.moveToNext()
            r5 = r13
            java.util.HashMap r5 = (java.util.HashMap) r5
            if (r2 == 0) goto L_0x008e
            java.lang.String r2 = r0.getString(r12)
            int r12 = r0.getInt(r15)
            s2.c r16 = s2.C1715c.REASON_UNKNOWN
            if (r12 != 0) goto L_0x003d
        L_0x0039:
            r12 = r9
            r6 = r16
            goto L_0x0068
        L_0x003d:
            if (r12 != r15) goto L_0x0042
            s2.c r16 = s2.C1715c.MESSAGE_TOO_OLD
            goto L_0x0039
        L_0x0042:
            if (r12 != r10) goto L_0x0047
            r6 = r9
            r12 = r6
            goto L_0x0068
        L_0x0047:
            if (r12 != r8) goto L_0x004c
            s2.c r16 = s2.C1715c.PAYLOAD_TOO_BIG
            goto L_0x0039
        L_0x004c:
            if (r12 != r7) goto L_0x0051
            s2.c r16 = s2.C1715c.MAX_RETRIES_REACHED
            goto L_0x0039
        L_0x0051:
            if (r12 != r6) goto L_0x0056
            s2.c r16 = s2.C1715c.INVALID_PAYLOD
            goto L_0x0039
        L_0x0056:
            r6 = 6
            if (r12 != r6) goto L_0x005c
            s2.c r16 = s2.C1715c.SERVER_ERROR
            goto L_0x0039
        L_0x005c:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r12)
            java.lang.String r12 = "SQLiteEventStore"
            java.lang.String r7 = "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN"
            v7.C1806a.d(r6, r12, r7)
            goto L_0x0039
        L_0x0068:
            long r8 = r0.getLong(r10)
            boolean r16 = r5.containsKey(r2)
            if (r16 != 0) goto L_0x007a
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r5.put(r2, r7)
        L_0x007a:
            java.lang.Object r2 = r5.get(r2)
            java.util.List r2 = (java.util.List) r2
            s2.d r5 = new s2.d
            r5.<init>(r8, r6)
            r2.add(r5)
            r9 = r12
            r6 = 5
            r7 = 4
            r8 = 3
            r12 = 0
            goto L_0x0024
        L_0x008e:
            java.util.Set r0 = r5.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0096:
            boolean r2 = r0.hasNext()
            r5 = r11
            q4.b r5 = (q4.C1613b) r5
            if (r2 == 0) goto L_0x00c9
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            int r6 = s2.C1717e.f23208c
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.Object r6 = r2.getKey()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            s2.e r7 = new s2.e
            java.util.List r2 = java.util.Collections.unmodifiableList(r2)
            r7.<init>(r6, r2)
            java.lang.Object r2 = r5.f22363c
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            r2.add(r7)
            goto L_0x0096
        L_0x00c9:
            y2.a r0 = r14.f23899b
            long r6 = r0.b()
            android.database.sqlite.SQLiteDatabase r2 = r14.b()
            r2.beginTransaction()
            r0 = 0
            java.lang.String[] r8 = new java.lang.String[r0]     // Catch:{ all -> 0x0144 }
            java.lang.String r9 = "SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1"
            android.database.Cursor r8 = r2.rawQuery(r9, r8)     // Catch:{ all -> 0x0144 }
            r8.moveToNext()     // Catch:{ all -> 0x0146 }
            long r9 = r8.getLong(r0)     // Catch:{ all -> 0x0146 }
            s2.g r0 = new s2.g     // Catch:{ all -> 0x0146 }
            r0.<init>(r9, r6)     // Catch:{ all -> 0x0146 }
            r8.close()     // Catch:{ all -> 0x0144 }
            r2.setTransactionSuccessful()     // Catch:{ all -> 0x0144 }
            r2.endTransaction()
            r5.f22362b = r0
            android.database.sqlite.SQLiteDatabase r0 = r14.b()
            android.database.sqlite.SQLiteStatement r0 = r0.compileStatement(r4)
            long r6 = r0.simpleQueryForLong()
            android.database.sqlite.SQLiteDatabase r0 = r14.b()
            android.database.sqlite.SQLiteStatement r0 = r0.compileStatement(r3)
            long r2 = r0.simpleQueryForLong()
            long r2 = r2 * r6
            w2.a r0 = w2.C1825a.f23884f
            s2.f r4 = new s2.f
            long r6 = r0.f23885a
            r4.<init>(r2, r6)
            s2.b r0 = new s2.b
            r0.<init>(r4)
            r5.f22364d = r0
            G7.a r0 = r14.f23902e
            java.lang.Object r0 = r0.get()
            java.lang.String r0 = (java.lang.String) r0
            r5.f22361a = r0
            s2.a r0 = new s2.a
            java.lang.Object r2 = r5.f22362b
            s2.g r2 = (s2.g) r2
            java.lang.Object r3 = r5.f22363c
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.util.List r3 = java.util.Collections.unmodifiableList(r3)
            java.lang.Object r4 = r5.f22364d
            s2.b r4 = (s2.C1714b) r4
            java.lang.Object r5 = r5.f22361a
            java.lang.String r5 = (java.lang.String) r5
            r0.<init>(r2, r3, r4, r5)
            return r0
        L_0x0144:
            r0 = move-exception
            goto L_0x014b
        L_0x0146:
            r0 = move-exception
            r8.close()     // Catch:{ all -> 0x0144 }
            throw r0     // Catch:{ all -> 0x0144 }
        L_0x014b:
            r2.endTransaction()
            throw r0
        L_0x014f:
            r0 = r26
            android.database.Cursor r0 = (android.database.Cursor) r0
            w2.h r14 = (w2.h) r14
            r14.getClass()
        L_0x0158:
            boolean r3 = r0.moveToNext()
            if (r3 == 0) goto L_0x02a3
            r3 = 0
            long r4 = r0.getLong(r3)
            r3 = 7
            int r3 = r0.getInt(r3)
            if (r3 == 0) goto L_0x016c
            r3 = 1
            goto L_0x016d
        L_0x016c:
            r3 = 0
        L_0x016d:
            g6.a r6 = new g6.a
            r6.<init>()
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            r6.f16521i = r7
            java.lang.String r7 = r0.getString(r15)
            if (r7 == 0) goto L_0x029b
            r6.f16517e = r7
            long r7 = r0.getLong(r10)
            java.lang.Long r7 = java.lang.Long.valueOf(r7)
            r6.f16519g = r7
            r7 = 3
            long r8 = r0.getLong(r7)
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            r6.f16520h = r8
            if (r3 == 0) goto L_0x01b9
            p2.k r3 = new p2.k
            r8 = 4
            java.lang.String r9 = r0.getString(r8)
            if (r9 != 0) goto L_0x01a5
            m2.c r8 = w2.h.f23897f
        L_0x01a3:
            r9 = 5
            goto L_0x01ab
        L_0x01a5:
            m2.c r8 = new m2.c
            r8.<init>(r9)
            goto L_0x01a3
        L_0x01ab:
            byte[] r12 = r0.getBlob(r9)
            r3.<init>(r8, r12)
            r6.f16514b = r3
            r19 = r14
        L_0x01b6:
            r1 = 6
            goto L_0x0230
        L_0x01b9:
            r9 = 5
            p2.k r3 = new p2.k
            r8 = 4
            java.lang.String r12 = r0.getString(r8)
            if (r12 != 0) goto L_0x01c6
            m2.c r12 = w2.h.f23897f
            goto L_0x01cc
        L_0x01c6:
            m2.c r7 = new m2.c
            r7.<init>(r12)
            r12 = r7
        L_0x01cc:
            android.database.sqlite.SQLiteDatabase r17 = r14.b()
            java.lang.String[] r19 = new java.lang.String[]{r2}
            java.lang.String r7 = java.lang.String.valueOf(r4)
            java.lang.String[] r21 = new java.lang.String[]{r7}
            r23 = 0
            java.lang.String r24 = "sequence_num"
            java.lang.String r18 = "event_payloads"
            java.lang.String r20 = "event_id = ?"
            r22 = 0
            android.database.Cursor r7 = r17.query(r18, r19, r20, r21, r22, r23, r24)
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch:{ all -> 0x0296 }
            r8.<init>()     // Catch:{ all -> 0x0296 }
            r9 = 0
        L_0x01f0:
            boolean r17 = r7.moveToNext()     // Catch:{ all -> 0x0296 }
            if (r17 == 0) goto L_0x0203
            r10 = 0
            byte[] r15 = r7.getBlob(r10)     // Catch:{ all -> 0x0296 }
            r8.add(r15)     // Catch:{ all -> 0x0296 }
            int r10 = r15.length     // Catch:{ all -> 0x0296 }
            int r9 = r9 + r10
            r10 = 2
            r15 = 1
            goto L_0x01f0
        L_0x0203:
            byte[] r9 = new byte[r9]     // Catch:{ all -> 0x0296 }
            r10 = 0
            r15 = 0
        L_0x0207:
            int r1 = r8.size()     // Catch:{ all -> 0x0296 }
            if (r10 >= r1) goto L_0x0225
            java.lang.Object r1 = r8.get(r10)     // Catch:{ all -> 0x0296 }
            byte[] r1 = (byte[]) r1     // Catch:{ all -> 0x0296 }
            r26 = r8
            int r8 = r1.length     // Catch:{ all -> 0x0296 }
            r19 = r14
            r14 = 0
            java.lang.System.arraycopy(r1, r14, r9, r15, r8)     // Catch:{ all -> 0x0296 }
            int r1 = r1.length     // Catch:{ all -> 0x0296 }
            int r15 = r15 + r1
            r1 = 1
            int r10 = r10 + r1
            r8 = r26
            r14 = r19
            goto L_0x0207
        L_0x0225:
            r19 = r14
            r7.close()
            r3.<init>(r12, r9)
            r6.f16514b = r3
            goto L_0x01b6
        L_0x0230:
            boolean r3 = r0.isNull(r1)
            if (r3 != 0) goto L_0x0240
            int r3 = r0.getInt(r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r6.f16518f = r3
        L_0x0240:
            r3 = 8
            boolean r7 = r0.isNull(r3)
            if (r7 != 0) goto L_0x0252
            int r3 = r0.getInt(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r6.j = r3
        L_0x0252:
            r3 = 9
            boolean r7 = r0.isNull(r3)
            if (r7 != 0) goto L_0x0260
            java.lang.String r3 = r0.getString(r3)
            r6.f16513a = r3
        L_0x0260:
            r3 = 10
            boolean r7 = r0.isNull(r3)
            if (r7 != 0) goto L_0x026e
            byte[] r3 = r0.getBlob(r3)
            r6.f16515c = r3
        L_0x026e:
            r3 = 11
            boolean r7 = r0.isNull(r3)
            if (r7 != 0) goto L_0x027c
            byte[] r3 = r0.getBlob(r3)
            r6.f16516d = r3
        L_0x027c:
            p2.h r3 = r6.b()
            w2.b r6 = new w2.b
            r7 = r11
            p2.i r7 = (p2.i) r7
            r6.<init>(r4, r7, r3)
            r3 = r13
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            r3.add(r6)
            r1 = r25
            r14 = r19
            r10 = 2
            r15 = 1
            goto L_0x0158
        L_0x0296:
            r0 = move-exception
            r7.close()
            throw r0
        L_0x029b:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null transportName"
            r0.<init>(r1)
            throw r0
        L_0x02a3:
            r0 = 0
            return r0
        L_0x02a5:
            r12 = r9
            r0 = r26
            android.database.sqlite.SQLiteDatabase r0 = (android.database.sqlite.SQLiteDatabase) r0
            w2.h r14 = (w2.h) r14
            android.database.sqlite.SQLiteDatabase r1 = r14.b()
            android.database.sqlite.SQLiteStatement r1 = r1.compileStatement(r4)
            long r4 = r1.simpleQueryForLong()
            android.database.sqlite.SQLiteDatabase r1 = r14.b()
            android.database.sqlite.SQLiteStatement r1 = r1.compileStatement(r3)
            long r6 = r1.simpleQueryForLong()
            long r6 = r6 * r4
            w2.a r1 = r14.f23901d
            long r3 = r1.f23885a
            p2.h r13 = (p2.h) r13
            java.lang.String r5 = r13.f22156a
            int r8 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r8 < 0) goto L_0x02df
            r0 = 1
            r14.n(r0, r12, r5)
            r0 = -1
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            goto L_0x0433
        L_0x02df:
            p2.i r11 = (p2.i) r11
            java.lang.Long r3 = w2.h.c(r0, r11)
            if (r3 == 0) goto L_0x02ec
            long r3 = r3.longValue()
            goto L_0x0325
        L_0x02ec:
            android.content.ContentValues r3 = new android.content.ContentValues
            r3.<init>()
            java.lang.String r4 = "backend_name"
            java.lang.String r6 = r11.f22165a
            r3.put(r4, r6)
            m2.d r4 = r11.f22167c
            int r4 = z2.C1907a.a(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r6 = "priority"
            r3.put(r6, r4)
            r4 = 0
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)
            java.lang.String r7 = "next_request_ms"
            r3.put(r7, r6)
            byte[] r6 = r11.f22166b
            if (r6 == 0) goto L_0x031e
            java.lang.String r6 = android.util.Base64.encodeToString(r6, r4)
            java.lang.String r4 = "extras"
            r3.put(r4, r6)
        L_0x031e:
            java.lang.String r4 = "transport_contexts"
            r6 = 0
            long r3 = r0.insert(r4, r6, r3)
        L_0x0325:
            p2.k r6 = r13.f22158c
            byte[] r7 = r6.f22169b
            int r8 = r7.length
            int r1 = r1.f23889e
            if (r8 > r1) goto L_0x0330
            r8 = 1
            goto L_0x0331
        L_0x0330:
            r8 = 0
        L_0x0331:
            android.content.ContentValues r9 = new android.content.ContentValues
            r9.<init>()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.String r4 = "context_id"
            r9.put(r4, r3)
            java.lang.String r3 = "transport_name"
            r9.put(r3, r5)
            long r3 = r13.f22159d
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.String r4 = "timestamp_ms"
            r9.put(r4, r3)
            long r3 = r13.f22160e
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            java.lang.String r4 = "uptime_ms"
            r9.put(r4, r3)
            m2.c r3 = r6.f22168a
            java.lang.String r3 = r3.f20549a
            java.lang.String r4 = "payload_encoding"
            r9.put(r4, r3)
            java.lang.String r3 = "code"
            java.lang.Integer r4 = r13.f22157b
            r9.put(r3, r4)
            r3 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            java.lang.String r5 = "num_attempts"
            r9.put(r5, r4)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r8)
            java.lang.String r5 = "inline"
            r9.put(r5, r4)
            if (r8 == 0) goto L_0x0381
            r3 = r7
            goto L_0x0383
        L_0x0381:
            byte[] r3 = new byte[r3]
        L_0x0383:
            java.lang.String r4 = "payload"
            r9.put(r4, r3)
            java.lang.String r3 = "product_id"
            java.lang.Integer r4 = r13.f22162g
            r9.put(r3, r4)
            java.lang.String r3 = "pseudonymous_id"
            java.lang.String r4 = r13.f22163h
            r9.put(r3, r4)
            java.lang.String r3 = "experiment_ids_clear_blob"
            byte[] r4 = r13.f22164i
            r9.put(r3, r4)
            java.lang.String r3 = "experiment_ids_encrypted_blob"
            byte[] r4 = r13.j
            r9.put(r3, r4)
            java.lang.String r3 = "events"
            r4 = 0
            long r5 = r0.insert(r3, r4, r9)
            java.lang.String r3 = "event_id"
            if (r8 != 0) goto L_0x03ec
            int r4 = r7.length
            double r8 = (double) r4
            double r10 = (double) r1
            double r8 = r8 / r10
            double r8 = java.lang.Math.ceil(r8)
            int r4 = (int) r8
            r8 = 1
        L_0x03b9:
            if (r8 > r4) goto L_0x03ec
            r9 = 1
            int r10 = r8 + -1
            int r10 = r10 * r1
            int r9 = r8 * r1
            int r11 = r7.length
            int r9 = java.lang.Math.min(r9, r11)
            byte[] r9 = java.util.Arrays.copyOfRange(r7, r10, r9)
            android.content.ContentValues r10 = new android.content.ContentValues
            r10.<init>()
            java.lang.Long r11 = java.lang.Long.valueOf(r5)
            r10.put(r3, r11)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r8)
            java.lang.String r12 = "sequence_num"
            r10.put(r12, r11)
            r10.put(r2, r9)
            java.lang.String r9 = "event_payloads"
            r11 = 0
            r0.insert(r9, r11, r10)
            r9 = 1
            int r8 = r8 + r9
            goto L_0x03b9
        L_0x03ec:
            java.util.HashMap r1 = r13.f22161f
            java.util.Map r1 = java.util.Collections.unmodifiableMap(r1)
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L_0x03fa:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x042f
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            android.content.ContentValues r4 = new android.content.ContentValues
            r4.<init>()
            java.lang.Long r7 = java.lang.Long.valueOf(r5)
            r4.put(r3, r7)
            java.lang.Object r7 = r2.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r8 = "name"
            r4.put(r8, r7)
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r7 = "value"
            r4.put(r7, r2)
            java.lang.String r2 = "event_metadata"
            r7 = 0
            r0.insert(r2, r7, r4)
            goto L_0x03fa
        L_0x042f:
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
        L_0x0433:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.p.apply(java.lang.Object):java.lang.Object");
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [N7.j, V7.p] */
    public Object b(C1857i iVar) {
        C0962s sVar = C0962s.f16272b;
        i iVar2 = (i) this.f2664b;
        u uVar = new u((Object) (X) iVar2.u(sVar), 16);
        C0445n nVar = C0445n.f9039a;
        C1862n nVar2 = iVar.f24359c;
        if (nVar2 != null) {
            nVar2.b(uVar, nVar);
        }
        return C0966w.q(C0966w.b(iVar2), (i) null, (C0965v) this.f2665c, new r((j) this.f2666d, iVar, (d) null), 1);
    }

    public void d(C1207g0 g0Var) {
        io.sentry.android.core.internal.gestures.f fVar = (io.sentry.android.core.internal.gestures.f) this.f2664b;
        C1207g0 g0Var2 = (C1207g0) this.f2666d;
        if (g0Var == null) {
            fVar.getClass();
            ((V) this.f2665c).s(g0Var2);
            return;
        }
        fVar.f18469c.getLogger().h(S1.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", g0Var2.getName());
    }

    public void e(w2 w2Var) {
        t2 t2Var = (t2) this.f2664b;
        y2 y2Var = (y2) this.f2665c;
        if (y2Var != null) {
            y2Var.e(w2Var);
        }
        C1165f fVar = t2Var.f19413r.j;
        if (fVar != null) {
            ActivityLifecycleIntegration activityLifecycleIntegration = fVar.f18426a;
            activityLifecycleIntegration.getClass();
            Activity activity = (Activity) ((WeakReference) fVar.f18427b).get();
            if (activity != null) {
                t tVar = t2Var.f19397a;
                C0075g gVar = activityLifecycleIntegration.f18234q;
                C1245q a3 = ((io.sentry.util.a) gVar.f2504f).a();
                try {
                    if (gVar.o()) {
                        C1162c cVar = null;
                        gVar.p(new C1161b(gVar, activity, 1), (String) null);
                        C1162c cVar2 = (C1162c) ((WeakHashMap) gVar.f2502d).remove(activity);
                        if (cVar2 != null) {
                            C1162c e9 = gVar.e();
                            if (e9 != null) {
                                cVar = new C1162c(e9.f18411a - cVar2.f18411a, e9.f18412b - cVar2.f18412b, e9.f18413c - cVar2.f18413c);
                            }
                        }
                        if (cVar != null) {
                            int i6 = cVar.f18411a;
                            int i9 = cVar.f18413c;
                            int i10 = cVar.f18412b;
                            if (!(i6 == 0 && i10 == 0 && i9 == 0)) {
                                io.sentry.protocol.j jVar = new io.sentry.protocol.j("none", Integer.valueOf(i6));
                                io.sentry.protocol.j jVar2 = new io.sentry.protocol.j("none", Integer.valueOf(i10));
                                io.sentry.protocol.j jVar3 = new io.sentry.protocol.j("none", Integer.valueOf(i9));
                                HashMap hashMap = new HashMap();
                                hashMap.put("frames_total", jVar);
                                hashMap.put("frames_slow", jVar2);
                                hashMap.put("frames_frozen", jVar3);
                                ((ConcurrentHashMap) gVar.f2501c).put(tVar, hashMap);
                            }
                        }
                    }
                    a3.close();
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            } else {
                SentryAndroidOptions sentryAndroidOptions = activityLifecycleIntegration.f18222d;
                if (sentryAndroidOptions != null) {
                    sentryAndroidOptions.getLogger().h(S1.WARNING, "Unable to track activity frames as the Activity %s has been destroyed.", (String) fVar.f18428c);
                }
            }
        }
        C1220k kVar = t2Var.f19412q;
        if (kVar != null) {
            ((AtomicReference) this.f2666d).set(kVar.e(t2Var));
            return;
        }
        return;
        throw th;
    }

    public C0939p o(Object obj) {
        String str;
        String str2;
        FirebaseMessaging firebaseMessaging = (FirebaseMessaging) this.f2664b;
        String str3 = (String) this.f2665c;
        x xVar = (x) this.f2666d;
        String str4 = (String) obj;
        L8.h c9 = FirebaseMessaging.c(firebaseMessaging.f14329b);
        g gVar = firebaseMessaging.f14328a;
        gVar.a();
        if ("[DEFAULT]".equals(gVar.f5978b)) {
            str = "";
        } else {
            str = gVar.d();
        }
        String a3 = firebaseMessaging.f14335h.a();
        synchronized (c9) {
            long currentTimeMillis = System.currentTimeMillis();
            int i6 = x.f2688e;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("token", str4);
                jSONObject.put("appVersion", a3);
                jSONObject.put("timestamp", currentTimeMillis);
                str2 = jSONObject.toString();
            } catch (JSONException e9) {
                e9.toString();
                str2 = null;
            }
            if (str2 != null) {
                SharedPreferences.Editor edit = ((SharedPreferences) c9.f3856b).edit();
                edit.putString(str + "|T|" + str3 + "|*", str2);
                edit.commit();
            }
        }
        if (xVar == null || !str4.equals(xVar.f2689a)) {
            g gVar2 = firebaseMessaging.f14328a;
            gVar2.a();
            if ("[DEFAULT]".equals(gVar2.f5978b)) {
                if (Log.isLoggable("FirebaseMessaging", 3)) {
                    gVar2.a();
                }
                Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                intent.putExtra("token", str4);
                new k(firebaseMessaging.f14329b).b(intent);
            }
        }
        return C0252a.q(str4);
    }

    public Object p(C0939p pVar) {
        boolean j = pVar.j();
        C0933j jVar = (C0933j) this.f2664b;
        if (j) {
            jVar.c(pVar.h());
        } else if (pVar.g() != null) {
            jVar.b(pVar.g());
        } else if (((AtomicBoolean) this.f2665c).getAndSet(true)) {
            ((C0939p) ((C1868e) ((c) this.f2666d).f3545b).f24377b).o((Object) null);
        }
        return C0252a.q((Object) null);
    }

    public /* synthetic */ p(Object obj, Object obj2, Object obj3, int i6) {
        this.f2663a = i6;
        this.f2664b = obj;
        this.f2665c = obj2;
        this.f2666d = obj3;
    }
}
