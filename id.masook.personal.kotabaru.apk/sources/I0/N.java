package I0;

import android.os.Bundle;
import b3.C0397w;
import b3.R0;
import c.C0426d;
import com.google.android.gms.internal.measurement.L;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import y1.C1867d;
import y1.C1868e;

public final class N implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2215a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2216b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f2217c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f2218d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f2219e;

    public /* synthetic */ N(Object obj, Object obj2, Object obj3, Object obj4, int i6) {
        this.f2215a = i6;
        this.f2216b = obj;
        this.f2217c = obj2;
        this.f2218d = obj3;
        this.f2219e = obj4;
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void a() {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f2216b
            b3.n1 r0 = (b3.C0376n1) r0
            java.lang.Object r1 = r6.f2217c
            java.util.concurrent.atomic.AtomicReference r1 = (java.util.concurrent.atomic.AtomicReference) r1
            java.lang.Object r2 = r6.f2218d
            b3.R1 r2 = (b3.R1) r2
            java.lang.Object r3 = r6.f2219e
            b3.D1 r3 = (b3.D1) r3
            monitor-enter(r1)
            b3.K r4 = r0.f8662e     // Catch:{ RemoteException -> 0x0029 }
            if (r4 != 0) goto L_0x002b
            java.lang.Object r2 = r0.f2148b     // Catch:{ RemoteException -> 0x0029 }
            b3.s0 r2 = (b3.C0389s0) r2     // Catch:{ RemoteException -> 0x0029 }
            b3.Y r2 = r2.f8737f     // Catch:{ RemoteException -> 0x0029 }
            b3.C0389s0.l(r2)     // Catch:{ RemoteException -> 0x0029 }
            b3.W r2 = r2.f8421g     // Catch:{ RemoteException -> 0x0029 }
            java.lang.String r3 = "[sgtm] Failed to get upload batches; not connected to service"
            r2.a(r3)     // Catch:{ RemoteException -> 0x0029 }
            monitor-exit(r1)     // Catch:{ all -> 0x0027 }
            goto L_0x004b
        L_0x0027:
            r0 = move-exception
            goto L_0x004c
        L_0x0029:
            r2 = move-exception
            goto L_0x0037
        L_0x002b:
            b3.f1 r5 = new b3.f1     // Catch:{ RemoteException -> 0x0029 }
            r5.<init>(r0, r1)     // Catch:{ RemoteException -> 0x0029 }
            r4.i(r2, r3, r5)     // Catch:{ RemoteException -> 0x0029 }
            r0.z()     // Catch:{ RemoteException -> 0x0029 }
            goto L_0x004a
        L_0x0037:
            java.lang.Object r0 = r0.f2148b     // Catch:{ all -> 0x0027 }
            b3.s0 r0 = (b3.C0389s0) r0     // Catch:{ all -> 0x0027 }
            b3.Y r0 = r0.f8737f     // Catch:{ all -> 0x0027 }
            b3.C0389s0.l(r0)     // Catch:{ all -> 0x0027 }
            b3.W r0 = r0.f8421g     // Catch:{ all -> 0x0027 }
            java.lang.String r3 = "[sgtm] Failed to get upload batches; remote exception"
            r0.b(r2, r3)     // Catch:{ all -> 0x0027 }
            r1.notifyAll()     // Catch:{ all -> 0x0027 }
        L_0x004a:
            monitor-exit(r1)     // Catch:{ all -> 0x0027 }
        L_0x004b:
            return
        L_0x004c:
            monitor-exit(r1)     // Catch:{ all -> 0x0027 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.N.a():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:92:0x03c1, code lost:
        if (java.lang.System.currentTimeMillis() >= (r5 + r12)) goto L_0x03c3;
     */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r27 = this;
            r1 = r27
            int r0 = r1.f2215a
            switch(r0) {
                case 0: goto L_0x0589;
                case 1: goto L_0x0572;
                case 2: goto L_0x0512;
                case 3: goto L_0x04db;
                case 4: goto L_0x030e;
                case 5: goto L_0x02af;
                case 6: goto L_0x018a;
                case 7: goto L_0x0158;
                case 8: goto L_0x0129;
                case 9: goto L_0x00c3;
                case 10: goto L_0x0073;
                case 11: goto L_0x006f;
                case 12: goto L_0x003e;
                default: goto L_0x0007;
            }
        L_0x0007:
            java.lang.Object r0 = r1.f2216b
            o.d r0 = (o.d) r0
            if (r0 == 0) goto L_0x0024
            java.lang.Object r2 = r1.f2219e
            i.w r2 = (i.C1096w) r2
            java.lang.Object r3 = r2.f17359b
            o.e r3 = (o.e) r3
            r4 = 1
            r3.f21042z = r4
            o.k r0 = r0.f21018b
            r3 = 0
            r0.c(r3)
            java.lang.Object r0 = r2.f17359b
            o.e r0 = (o.e) r0
            r0.f21042z = r3
        L_0x0024:
            java.lang.Object r0 = r1.f2217c
            o.m r0 = (o.m) r0
            boolean r2 = r0.isEnabled()
            if (r2 == 0) goto L_0x003d
            boolean r2 = r0.hasSubMenu()
            if (r2 == 0) goto L_0x003d
            java.lang.Object r2 = r1.f2218d
            o.k r2 = (o.k) r2
            r3 = 4
            r4 = 0
            r2.q(r0, r4, r3)
        L_0x003d:
            return
        L_0x003e:
            java.lang.Object r0 = r1.f2219e
            y1.e r0 = (y1.C1868e) r0
            java.lang.Object r0 = r0.f24377b
            b3.K1 r0 = (b3.K1) r0
            b3.P1 r2 = r0.j0()
            M2.a r3 = r0.e()
            r3.getClass()
            long r6 = java.lang.System.currentTimeMillis()
            java.lang.Object r3 = r1.f2217c
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r1.f2218d
            android.os.Bundle r4 = (android.os.Bundle) r4
            java.lang.String r5 = "auto"
            r8 = 0
            b3.w r2 = r2.P(r3, r4, r5, r6, r8)
            I2.D.g(r2)
            java.lang.Object r3 = r1.f2216b
            java.lang.String r3 = (java.lang.String) r3
            r0.h(r2, r3)
            return
        L_0x006f:
            r27.a()
            return
        L_0x0073:
            java.lang.Object r0 = r1.f2216b
            r2 = r0
            b3.n1 r2 = (b3.C0376n1) r2
            java.lang.Object r0 = r1.f2217c
            r3 = r0
            java.util.concurrent.atomic.AtomicReference r3 = (java.util.concurrent.atomic.AtomicReference) r3
            java.lang.Object r0 = r1.f2218d
            b3.R1 r0 = (b3.R1) r0
            java.lang.Object r4 = r1.f2219e
            android.os.Bundle r4 = (android.os.Bundle) r4
            monitor-enter(r3)
            b3.K r5 = r2.f8662e     // Catch:{ RemoteException -> 0x009e }
            if (r5 != 0) goto L_0x00a0
            java.lang.Object r0 = r2.f2148b     // Catch:{ RemoteException -> 0x009e }
            b3.s0 r0 = (b3.C0389s0) r0     // Catch:{ RemoteException -> 0x009e }
            b3.Y r0 = r0.f8737f     // Catch:{ RemoteException -> 0x009e }
            b3.C0389s0.l(r0)     // Catch:{ RemoteException -> 0x009e }
            b3.W r0 = r0.f8421g     // Catch:{ RemoteException -> 0x009e }
            java.lang.String r4 = "Failed to request trigger URIs; not connected to service"
            r0.a(r4)     // Catch:{ RemoteException -> 0x009e }
            monitor-exit(r3)     // Catch:{ all -> 0x009c }
            goto L_0x00c0
        L_0x009c:
            r0 = move-exception
            goto L_0x00c1
        L_0x009e:
            r0 = move-exception
            goto L_0x00ac
        L_0x00a0:
            b3.e1 r6 = new b3.e1     // Catch:{ RemoteException -> 0x009e }
            r6.<init>(r2, r3)     // Catch:{ RemoteException -> 0x009e }
            r5.D(r0, r4, r6)     // Catch:{ RemoteException -> 0x009e }
            r2.z()     // Catch:{ RemoteException -> 0x009e }
            goto L_0x00bf
        L_0x00ac:
            java.lang.Object r2 = r2.f2148b     // Catch:{ all -> 0x009c }
            b3.s0 r2 = (b3.C0389s0) r2     // Catch:{ all -> 0x009c }
            b3.Y r2 = r2.f8737f     // Catch:{ all -> 0x009c }
            b3.C0389s0.l(r2)     // Catch:{ all -> 0x009c }
            b3.W r2 = r2.f8421g     // Catch:{ all -> 0x009c }
            java.lang.String r4 = "Failed to request trigger URIs; remote exception"
            r2.b(r0, r4)     // Catch:{ all -> 0x009c }
            r3.notifyAll()     // Catch:{ all -> 0x009c }
        L_0x00bf:
            monitor-exit(r3)     // Catch:{ all -> 0x009c }
        L_0x00c0:
            return
        L_0x00c1:
            monitor-exit(r3)     // Catch:{ all -> 0x009c }
            throw r0
        L_0x00c3:
            java.lang.Object r0 = r1.f2218d
            r2 = r0
            com.google.android.gms.internal.measurement.L r2 = (com.google.android.gms.internal.measurement.L) r2
            java.lang.Object r0 = r1.f2219e
            r3 = r0
            b3.n1 r3 = (b3.C0376n1) r3
            r4 = 0
            b3.K r0 = r3.f8662e     // Catch:{ RemoteException -> 0x00ed }
            if (r0 != 0) goto L_0x00ef
            java.lang.Object r0 = r3.f2148b     // Catch:{ RemoteException -> 0x00ed }
            b3.s0 r0 = (b3.C0389s0) r0     // Catch:{ RemoteException -> 0x00ed }
            b3.Y r5 = r0.f8737f     // Catch:{ RemoteException -> 0x00ed }
            b3.C0389s0.l(r5)     // Catch:{ RemoteException -> 0x00ed }
            b3.W r5 = r5.f8421g     // Catch:{ RemoteException -> 0x00ed }
            java.lang.String r6 = "Discarding data. Failed to send event to service to bundle"
            r5.a(r6)     // Catch:{ RemoteException -> 0x00ed }
            b3.P1 r0 = r0.f8740i
            b3.C0389s0.j(r0)
            r0.Y(r2, r4)
            goto L_0x011b
        L_0x00eb:
            r0 = move-exception
            goto L_0x011c
        L_0x00ed:
            r0 = move-exception
            goto L_0x00ff
        L_0x00ef:
            java.lang.Object r5 = r1.f2216b     // Catch:{ RemoteException -> 0x00ed }
            b3.w r5 = (b3.C0397w) r5     // Catch:{ RemoteException -> 0x00ed }
            java.lang.Object r6 = r1.f2217c     // Catch:{ RemoteException -> 0x00ed }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ RemoteException -> 0x00ed }
            byte[] r4 = r0.x(r5, r6)     // Catch:{ RemoteException -> 0x00ed }
            r3.z()     // Catch:{ RemoteException -> 0x00ed }
            goto L_0x010f
        L_0x00ff:
            java.lang.Object r5 = r3.f2148b     // Catch:{ all -> 0x00eb }
            b3.s0 r5 = (b3.C0389s0) r5     // Catch:{ all -> 0x00eb }
            b3.Y r5 = r5.f8737f     // Catch:{ all -> 0x00eb }
            b3.C0389s0.l(r5)     // Catch:{ all -> 0x00eb }
            b3.W r5 = r5.f8421g     // Catch:{ all -> 0x00eb }
            java.lang.String r6 = "Failed to send event to the service to bundle"
            r5.b(r0, r6)     // Catch:{ all -> 0x00eb }
        L_0x010f:
            java.lang.Object r0 = r3.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.P1 r0 = r0.f8740i
            b3.C0389s0.j(r0)
            r0.Y(r2, r4)
        L_0x011b:
            return
        L_0x011c:
            java.lang.Object r3 = r3.f2148b
            b3.s0 r3 = (b3.C0389s0) r3
            b3.P1 r3 = r3.f8740i
            b3.C0389s0.j(r3)
            r3.Y(r2, r4)
            throw r0
        L_0x0129:
            java.lang.Object r0 = r1.f2219e
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r0 = (com.google.android.gms.measurement.internal.AppMeasurementDynamiteService) r0
            b3.s0 r0 = r0.f13758g
            b3.n1 r0 = r0.o()
            r0.m()
            r0.n()
            r2 = 0
            b3.R1 r6 = r0.C(r2)
            androidx.media.g r8 = new androidx.media.g
            java.lang.Object r2 = r1.f2218d
            r5 = r2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r2 = r1.f2216b
            r7 = r2
            com.google.android.gms.internal.measurement.L r7 = (com.google.android.gms.internal.measurement.L) r7
            java.lang.Object r2 = r1.f2217c
            r4 = r2
            java.lang.String r4 = (java.lang.String) r4
            r2 = r8
            r3 = r0
            r2.<init>((b3.C0376n1) r3, (java.lang.String) r4, (java.lang.String) r5, (b3.R1) r6, (com.google.android.gms.internal.measurement.L) r7)
            r0.A(r8)
            return
        L_0x0158:
            java.lang.Object r0 = r1.f2219e
            b3.R0 r0 = (b3.R0) r0
            java.lang.Object r0 = r0.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.n1 r0 = r0.o()
            r0.m()
            r0.n()
            r2 = 0
            b3.R1 r7 = r0.C(r2)
            androidx.media.g r9 = new androidx.media.g
            java.lang.Object r2 = r1.f2216b
            r4 = r2
            java.util.concurrent.atomic.AtomicReference r4 = (java.util.concurrent.atomic.AtomicReference) r4
            java.lang.Object r2 = r1.f2217c
            r5 = r2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r2 = r1.f2218d
            r6 = r2
            java.lang.String r6 = (java.lang.String) r6
            r8 = 2
            r2 = r9
            r3 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r0.A(r9)
            return
        L_0x018a:
            java.lang.Object r0 = r1.f2216b
            b3.y0 r0 = (b3.C0402y0) r0
            b3.K1 r2 = r0.f8814g
            b3.g r0 = r2.d0()
            b3.G r3 = b3.H.f8142W0
            r4 = 0
            boolean r0 = r0.w(r4, r3)
            java.lang.Object r3 = r1.f2217c
            android.os.Bundle r3 = (android.os.Bundle) r3
            boolean r5 = r3.isEmpty()
            java.lang.Object r6 = r1.f2218d
            r15 = r6
            java.lang.String r15 = (java.lang.String) r15
            if (r5 == 0) goto L_0x01d9
            if (r0 == 0) goto L_0x01d9
            b3.o r2 = r2.f8238c
            b3.K1.S(r2)
            r2.m()
            r2.n()
            android.database.sqlite.SQLiteDatabase r0 = r2.d0()     // Catch:{ SQLiteException -> 0x01c6 }
            java.lang.String r3 = "delete from default_event_params where app_id=?"
            java.lang.String[] r4 = new java.lang.String[]{r15}     // Catch:{ SQLiteException -> 0x01c6 }
            r0.execSQL(r3, r4)     // Catch:{ SQLiteException -> 0x01c6 }
            goto L_0x02ae
        L_0x01c6:
            r0 = move-exception
            java.lang.Object r2 = r2.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.Y r2 = r2.f8737f
            b3.C0389s0.l(r2)
            java.lang.String r3 = "Error clearing default event params"
            b3.W r2 = r2.f8421g
            r2.b(r0, r3)
            goto L_0x02ae
        L_0x01d9:
            b3.o r0 = r2.f8238c
            b3.K1.S(r0)
            r0.m()
            r0.n()
            b3.s r14 = new b3.s
            r10 = 0
            r12 = 0
            java.lang.Object r5 = r0.f2148b
            r6 = r5
            b3.s0 r6 = (b3.C0389s0) r6
            java.lang.String r7 = ""
            java.lang.String r9 = "dep"
            r5 = r14
            r8 = r15
            r4 = r14
            r14 = r3
            r5.<init>((b3.C0389s0) r6, (java.lang.String) r7, (java.lang.String) r8, (java.lang.String) r9, (long) r10, (long) r12, (android.os.Bundle) r14)
            b3.K1 r5 = r0.f8030c
            b3.c0 r5 = r5.f8242g
            b3.K1.S(r5)
            com.google.android.gms.internal.measurement.c1 r4 = r5.O(r4)
            byte[] r4 = r4.a()
            java.lang.Object r5 = r0.f2148b
            b3.s0 r5 = (b3.C0389s0) r5
            b3.Y r5 = r5.f8737f
            b3.C0389s0.l(r5)
            int r6 = r4.length
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.String r7 = "Saving default event parameters, appId, data size"
            b3.W r8 = r5.f8428o
            r8.c(r15, r6, r7)
            android.content.ContentValues r6 = new android.content.ContentValues
            r6.<init>()
            java.lang.String r7 = "app_id"
            r6.put(r7, r15)
            java.lang.String r7 = "parameters"
            r6.put(r7, r4)
            android.database.sqlite.SQLiteDatabase r0 = r0.d0()     // Catch:{ SQLiteException -> 0x024e }
            java.lang.String r4 = "default_event_params"
            r7 = 5
            r8 = 0
            long r6 = r0.insertWithOnConflict(r4, r8, r6, r7)     // Catch:{ SQLiteException -> 0x024e }
            r8 = -1
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 != 0) goto L_0x025d
            b3.C0389s0.l(r5)     // Catch:{ SQLiteException -> 0x024e }
            b3.W r0 = r5.f8421g     // Catch:{ SQLiteException -> 0x024e }
            java.lang.String r4 = "Failed to insert default event parameters (got -1). appId"
            b3.X r6 = b3.Y.u(r15)     // Catch:{ SQLiteException -> 0x024e }
            r0.b(r6, r4)     // Catch:{ SQLiteException -> 0x024e }
            goto L_0x025d
        L_0x024e:
            r0 = move-exception
            b3.C0389s0.l(r5)
            b3.X r4 = b3.Y.u(r15)
            java.lang.String r6 = "Error storing default event parameters. appId"
            b3.W r5 = r5.f8421g
            r5.c(r4, r0, r6)
        L_0x025d:
            b3.o r4 = r2.f8238c
            b3.K1.S(r4)
            java.lang.Object r0 = r1.f2219e
            b3.R1 r0 = (b3.R1) r0
            long r5 = r0.f8350D
            java.lang.String r0 = "select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;"
            java.lang.String r7 = java.lang.String.valueOf(r5)     // Catch:{ SQLiteException -> 0x029d }
            java.lang.String[] r7 = new java.lang.String[]{r15, r7}     // Catch:{ SQLiteException -> 0x029d }
            r8 = 0
            long r10 = r4.J(r0, r7, r8)     // Catch:{ SQLiteException -> 0x029d }
            int r0 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r0 <= 0) goto L_0x027d
            goto L_0x02ae
        L_0x027d:
            java.lang.String r0 = "select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;"
            java.lang.String r7 = java.lang.String.valueOf(r5)     // Catch:{ SQLiteException -> 0x029d }
            java.lang.String[] r7 = new java.lang.String[]{r15, r7}     // Catch:{ SQLiteException -> 0x029d }
            long r10 = r4.J(r0, r7, r8)     // Catch:{ SQLiteException -> 0x029d }
            int r0 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r0 <= 0) goto L_0x02ae
            b3.o r0 = r2.f8238c
            b3.K1.S(r0)
            java.lang.Long r2 = java.lang.Long.valueOf(r5)
            r4 = 0
            r0.G(r15, r2, r4, r3)
            goto L_0x02ae
        L_0x029d:
            r0 = move-exception
            java.lang.Object r2 = r4.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.Y r2 = r2.f8737f
            b3.C0389s0.l(r2)
            java.lang.String r3 = "Error checking backfill conditions"
            b3.W r2 = r2.f8421g
            r2.b(r0, r3)
        L_0x02ae:
            return
        L_0x02af:
            java.lang.Object r0 = r1.f2219e
            com.google.android.gms.measurement.internal.AppMeasurementDynamiteService r0 = (com.google.android.gms.measurement.internal.AppMeasurementDynamiteService) r0
            b3.s0 r0 = r0.f13758g
            b3.n1 r0 = r0.o()
            r0.m()
            r0.n()
            java.lang.Object r2 = r0.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.P1 r3 = r2.f8740i
            b3.C0389s0.j(r3)
            F2.f r4 = F2.f.f1144b
            java.lang.Object r3 = r3.f2148b
            b3.s0 r3 = (b3.C0389s0) r3
            android.content.Context r3 = r3.f8732a
            r5 = 12451000(0xbdfcb8, float:1.7447567E-38)
            int r3 = r4.b(r3, r5)
            java.lang.Object r4 = r1.f2216b
            r6 = r4
            com.google.android.gms.internal.measurement.L r6 = (com.google.android.gms.internal.measurement.L) r6
            if (r3 == 0) goto L_0x02f6
            b3.Y r0 = r2.f8737f
            b3.C0389s0.l(r0)
            java.lang.String r3 = "Not bundling data. Service unavailable or out of date"
            b3.W r0 = r0.j
            r0.a(r3)
            b3.P1 r0 = r2.f8740i
            b3.C0389s0.j(r0)
            r2 = 0
            byte[] r2 = new byte[r2]
            r0.Y(r6, r2)
            goto L_0x030d
        L_0x02f6:
            I0.N r9 = new I0.N
            java.lang.Object r2 = r1.f2217c
            r4 = r2
            b3.w r4 = (b3.C0397w) r4
            java.lang.Object r2 = r1.f2218d
            r5 = r2
            java.lang.String r5 = (java.lang.String) r5
            r7 = 9
            r8 = 0
            r2 = r9
            r3 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r0.A(r9)
        L_0x030d:
            return
        L_0x030e:
            java.lang.Object r0 = r1.f2219e
            b3.O r0 = (b3.O) r0
            java.lang.Object r2 = r1.f2216b
            b3.y0 r2 = (b3.C0402y0) r2
            b3.K1 r2 = r2.f8814g
            r2.A()
            b3.p0 r3 = r2.c()
            r3.m()
            r2.k0()
            b3.o r3 = r2.f8238c
            b3.K1.S(r3)
            b3.G r4 = b3.H.f8100B
            r5 = 0
            java.lang.Object r4 = r4.a(r5)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            java.lang.Object r6 = r1.f2218d
            b3.D1 r6 = (b3.D1) r6
            java.lang.Object r7 = r1.f2217c
            java.lang.String r7 = (java.lang.String) r7
            java.util.List r3 = r3.r(r7, r6, r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r3.iterator()
        L_0x034c:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L_0x04b2
            java.lang.Object r6 = r3.next()
            b3.L1 r6 = (b3.L1) r6
            java.lang.String r8 = r6.f8270c
            boolean r8 = r2.s(r7, r8)
            long r9 = r6.f8268a
            if (r8 != 0) goto L_0x0374
            b3.Y r8 = r2.a()
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
            java.lang.String r6 = r6.f8270c
            java.lang.String r10 = "[sgtm] batch skipped due to destination in backoff. appId, rowId, url"
            b3.W r8 = r8.f8428o
            r8.d(r10, r7, r9, r6)
            goto L_0x034c
        L_0x0374:
            int r8 = r6.f8276i
            if (r8 > 0) goto L_0x037b
            r16 = r6
            goto L_0x03c3
        L_0x037b:
            b3.G r11 = b3.H.f8204z
            java.lang.Object r11 = r11.a(r5)
            java.lang.Integer r11 = (java.lang.Integer) r11
            int r11 = r11.intValue()
            long r12 = r6.f8275h
            if (r8 <= r11) goto L_0x038d
            goto L_0x049e
        L_0x038d:
            b3.G r11 = b3.H.x
            java.lang.Object r11 = r11.a(r5)
            java.lang.Long r11 = (java.lang.Long) r11
            long r14 = r11.longValue()
            int r8 = r8 + -1
            r16 = 1
            long r16 = r16 << r8
            long r14 = r14 * r16
            b3.G r8 = b3.H.f8202y
            java.lang.Object r8 = r8.a(r5)
            java.lang.Long r8 = (java.lang.Long) r8
            r16 = r6
            long r5 = r8.longValue()
            long r5 = java.lang.Math.min(r14, r5)
            M2.a r8 = r2.e()
            r8.getClass()
            long r14 = java.lang.System.currentTimeMillis()
            long r5 = r5 + r12
            int r8 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r8 < 0) goto L_0x049e
        L_0x03c3:
            android.os.Bundle r5 = new android.os.Bundle
            r5.<init>()
            r6 = r16
            java.util.HashMap r8 = r6.f8271d
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L_0x03d4:
            boolean r9 = r8.hasNext()
            if (r9 == 0) goto L_0x03f0
            java.lang.Object r9 = r8.next()
            java.util.Map$Entry r9 = (java.util.Map.Entry) r9
            java.lang.Object r10 = r9.getKey()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r9 = r9.getValue()
            java.lang.String r9 = (java.lang.String) r9
            r5.putString(r10, r9)
            goto L_0x03d4
        L_0x03f0:
            b3.C1 r8 = new b3.C1
            com.google.android.gms.internal.measurement.i1 r9 = r6.f8269b
            byte[] r20 = r9.a()
            b3.X0 r9 = r6.f8272e
            java.lang.String r10 = r6.f8270c
            long r12 = r6.f8274g
            long r14 = r6.f8268a
            int r6 = r9.f8417a
            java.lang.String r26 = ""
            r17 = r8
            r18 = r14
            r21 = r10
            r22 = r5
            r23 = r6
            r24 = r12
            r17.<init>(r18, r20, r21, r22, r23, r24, r26)
            com.google.android.gms.internal.measurement.h1 r5 = com.google.android.gms.internal.measurement.C0559i1.w()     // Catch:{ q2 -> 0x0492 }
            byte[] r6 = r8.f8055b     // Catch:{ q2 -> 0x0492 }
            com.google.android.gms.internal.measurement.g2 r5 = b3.C0342c0.Z(r5, r6)     // Catch:{ q2 -> 0x0492 }
            com.google.android.gms.internal.measurement.h1 r5 = (com.google.android.gms.internal.measurement.C0554h1) r5     // Catch:{ q2 -> 0x0492 }
            r6 = 0
        L_0x0420:
            com.google.android.gms.internal.measurement.h2 r9 = r5.f13543b     // Catch:{ q2 -> 0x0492 }
            com.google.android.gms.internal.measurement.i1 r9 = (com.google.android.gms.internal.measurement.C0559i1) r9     // Catch:{ q2 -> 0x0492 }
            int r9 = r9.q()     // Catch:{ q2 -> 0x0492 }
            if (r6 >= r9) goto L_0x0460
            com.google.android.gms.internal.measurement.h2 r9 = r5.f13543b     // Catch:{ q2 -> 0x0492 }
            com.google.android.gms.internal.measurement.i1 r9 = (com.google.android.gms.internal.measurement.C0559i1) r9     // Catch:{ q2 -> 0x0492 }
            com.google.android.gms.internal.measurement.k1 r9 = r9.r(r6)     // Catch:{ q2 -> 0x0492 }
            com.google.android.gms.internal.measurement.g2 r9 = r9.i()     // Catch:{ q2 -> 0x0492 }
            com.google.android.gms.internal.measurement.j1 r9 = (com.google.android.gms.internal.measurement.C0564j1) r9     // Catch:{ q2 -> 0x0492 }
            M2.a r10 = r2.e()     // Catch:{ q2 -> 0x0492 }
            r10.getClass()     // Catch:{ q2 -> 0x0492 }
            long r12 = java.lang.System.currentTimeMillis()     // Catch:{ q2 -> 0x0492 }
            r9.b()     // Catch:{ q2 -> 0x0492 }
            com.google.android.gms.internal.measurement.h2 r10 = r9.f13543b     // Catch:{ q2 -> 0x0492 }
            com.google.android.gms.internal.measurement.k1 r10 = (com.google.android.gms.internal.measurement.C0569k1) r10     // Catch:{ q2 -> 0x0492 }
            r10.f0(r12)     // Catch:{ q2 -> 0x0492 }
            r5.b()     // Catch:{ q2 -> 0x0492 }
            com.google.android.gms.internal.measurement.h2 r10 = r5.f13543b     // Catch:{ q2 -> 0x0492 }
            com.google.android.gms.internal.measurement.i1 r10 = (com.google.android.gms.internal.measurement.C0559i1) r10     // Catch:{ q2 -> 0x0492 }
            com.google.android.gms.internal.measurement.h2 r9 = r9.e()     // Catch:{ q2 -> 0x0492 }
            com.google.android.gms.internal.measurement.k1 r9 = (com.google.android.gms.internal.measurement.C0569k1) r9     // Catch:{ q2 -> 0x0492 }
            r10.y(r6, r9)     // Catch:{ q2 -> 0x0492 }
            int r6 = r6 + 1
            goto L_0x0420
        L_0x0460:
            com.google.android.gms.internal.measurement.h2 r6 = r5.e()     // Catch:{ q2 -> 0x0492 }
            com.google.android.gms.internal.measurement.i1 r6 = (com.google.android.gms.internal.measurement.C0559i1) r6     // Catch:{ q2 -> 0x0492 }
            byte[] r6 = r6.a()     // Catch:{ q2 -> 0x0492 }
            r8.f8055b = r6     // Catch:{ q2 -> 0x0492 }
            b3.Y r6 = r2.a()     // Catch:{ q2 -> 0x0492 }
            java.lang.String r6 = r6.w()     // Catch:{ q2 -> 0x0492 }
            r9 = 2
            boolean r6 = android.util.Log.isLoggable(r6, r9)     // Catch:{ q2 -> 0x0492 }
            if (r6 == 0) goto L_0x048c
            b3.c0 r6 = r2.f8242g     // Catch:{ q2 -> 0x0492 }
            b3.K1.S(r6)     // Catch:{ q2 -> 0x0492 }
            com.google.android.gms.internal.measurement.h2 r5 = r5.e()     // Catch:{ q2 -> 0x0492 }
            com.google.android.gms.internal.measurement.i1 r5 = (com.google.android.gms.internal.measurement.C0559i1) r5     // Catch:{ q2 -> 0x0492 }
            java.lang.String r5 = r6.P(r5)     // Catch:{ q2 -> 0x0492 }
            r8.f8060g = r5     // Catch:{ q2 -> 0x0492 }
        L_0x048c:
            r4.add(r8)
        L_0x048f:
            r5 = 0
            goto L_0x034c
        L_0x0492:
            b3.Y r5 = r2.a()
            java.lang.String r6 = "Failed to parse queued batch. appId"
            b3.W r5 = r5.j
            r5.b(r7, r6)
            goto L_0x048f
        L_0x049e:
            b3.Y r5 = r2.a()
            java.lang.Long r6 = java.lang.Long.valueOf(r9)
            java.lang.Long r8 = java.lang.Long.valueOf(r12)
            java.lang.String r9 = "[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis"
            b3.W r5 = r5.f8428o
            r5.d(r9, r7, r6, r8)
            goto L_0x048f
        L_0x04b2:
            b3.E1 r3 = new b3.E1
            r3.<init>(r4)
            r0.o(r3)     // Catch:{ RemoteException -> 0x04ce }
            b3.Y r0 = r2.a()     // Catch:{ RemoteException -> 0x04ce }
            b3.W r0 = r0.f8428o     // Catch:{ RemoteException -> 0x04ce }
            java.lang.String r3 = "[sgtm] Sending queued upload batches to client. appId, count"
            int r4 = r4.size()     // Catch:{ RemoteException -> 0x04ce }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ RemoteException -> 0x04ce }
            r0.c(r7, r4, r3)     // Catch:{ RemoteException -> 0x04ce }
            goto L_0x04da
        L_0x04ce:
            r0 = move-exception
            b3.Y r2 = r2.a()
            java.lang.String r3 = "[sgtm] Failed to return upload batches for app"
            b3.W r2 = r2.f8421g
            r2.c(r7, r0, r3)
        L_0x04da:
            return
        L_0x04db:
            java.lang.Object r0 = r1.f2216b
            y1.e r0 = (y1.C1868e) r0
            java.lang.Object r0 = r0.f24377b
            android.os.Messenger r0 = (android.os.Messenger) r0
            android.os.IBinder r0 = r0.getBinder()
            java.lang.Object r2 = r1.f2219e
            y1.d r2 = (y1.C1867d) r2
            java.lang.Object r3 = r2.f24375b
            androidx.media.MediaBrowserServiceCompat r3 = (androidx.media.MediaBrowserServiceCompat) r3
            u.e r3 = r3.f7659b
            java.lang.Object r0 = r3.get(r0)
            androidx.media.a r0 = (androidx.media.a) r0
            if (r0 != 0) goto L_0x0501
            java.lang.Object r0 = r1.f2217c
            android.os.Bundle r0 = (android.os.Bundle) r0
            java.util.Objects.toString(r0)
            goto L_0x0511
        L_0x0501:
            java.lang.Object r0 = r2.f24375b
            androidx.media.MediaBrowserServiceCompat r0 = (androidx.media.MediaBrowserServiceCompat) r0
            r0.getClass()
            r0 = -1
            r2 = 0
            java.lang.Object r3 = r1.f2218d
            c.d r3 = (c.C0426d) r3
            r3.b(r0, r2)
        L_0x0511:
            return
        L_0x0512:
            java.lang.Object r0 = r1.f2216b
            y1.e r0 = (y1.C1868e) r0
            java.lang.Object r0 = r0.f24377b
            android.os.Messenger r0 = (android.os.Messenger) r0
            android.os.IBinder r0 = r0.getBinder()
            java.lang.Object r2 = r1.f2219e
            y1.d r2 = (y1.C1867d) r2
            java.lang.Object r3 = r2.f24375b
            androidx.media.MediaBrowserServiceCompat r3 = (androidx.media.MediaBrowserServiceCompat) r3
            u.e r3 = r3.f7659b
            java.lang.Object r0 = r3.get(r0)
            androidx.media.a r0 = (androidx.media.a) r0
            if (r0 != 0) goto L_0x0531
            goto L_0x0571
        L_0x0531:
            java.lang.Object r2 = r2.f24375b
            androidx.media.MediaBrowserServiceCompat r2 = (androidx.media.MediaBrowserServiceCompat) r2
            r2.getClass()
            java.util.HashMap r0 = r0.f7663c
            java.lang.Object r2 = r1.f2217c
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r3 = r1.f2218d
            android.os.IBinder r3 = (android.os.IBinder) r3
            if (r3 != 0) goto L_0x0548
            r0.remove(r2)
            goto L_0x0571
        L_0x0548:
            java.lang.Object r4 = r0.get(r2)
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L_0x0571
            java.util.Iterator r5 = r4.iterator()
        L_0x0554:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x0568
            java.lang.Object r6 = r5.next()
            U.b r6 = (U.b) r6
            java.lang.Object r6 = r6.f5512a
            if (r3 != r6) goto L_0x0554
            r5.remove()
            goto L_0x0554
        L_0x0568:
            int r3 = r4.size()
            if (r3 != 0) goto L_0x0571
            r0.remove(r2)
        L_0x0571:
            return
        L_0x0572:
            java.lang.Object r0 = r1.f2217c
            V.Z r0 = (V.Z) r0
            java.lang.Object r2 = r1.f2218d
            V.S r2 = (V.S) r2
            java.lang.Object r3 = r1.f2216b
            android.view.View r3 = (android.view.View) r3
            V.V.h(r3, r0, r2)
            java.lang.Object r0 = r1.f2219e
            android.animation.ValueAnimator r0 = (android.animation.ValueAnimator) r0
            r0.start()
            return
        L_0x0589:
            java.lang.Object r0 = r1.f2217c
            r2 = r0
            f8.h r2 = (f8.C0952h) r2
            java.lang.Object r0 = r1.f2216b     // Catch:{ all -> 0x05aa }
            L7.i r0 = (L7.i) r0     // Catch:{ all -> 0x05aa }
            L7.e r3 = L7.e.f3821a     // Catch:{ all -> 0x05aa }
            L7.i r0 = r0.r(r3)     // Catch:{ all -> 0x05aa }
            I0.M r3 = new I0.M     // Catch:{ all -> 0x05aa }
            java.lang.Object r4 = r1.f2218d     // Catch:{ all -> 0x05aa }
            id.masook.masookpersonal.data.local.db.MasookDB_Impl r4 = (id.masook.masookpersonal.data.local.db.MasookDB_Impl) r4     // Catch:{ all -> 0x05aa }
            java.lang.Object r5 = r1.f2219e     // Catch:{ all -> 0x05aa }
            I0.O r5 = (I0.O) r5     // Catch:{ all -> 0x05aa }
            r6 = 0
            r3.<init>(r4, r2, r5, r6)     // Catch:{ all -> 0x05aa }
            f8.C0966w.u(r0, r3)     // Catch:{ all -> 0x05aa }
            goto L_0x05ae
        L_0x05aa:
            r0 = move-exception
            r2.n(r0)
        L_0x05ae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.N.run():void");
    }

    public /* synthetic */ N(Object obj, Object obj2, Object obj3, Object obj4, int i6, boolean z9) {
        this.f2215a = i6;
        this.f2219e = obj;
        this.f2216b = obj2;
        this.f2217c = obj3;
        this.f2218d = obj4;
    }

    public N(R0 r02, AtomicReference atomicReference, String str, String str2) {
        this.f2215a = 7;
        this.f2216b = atomicReference;
        this.f2217c = str;
        this.f2218d = str2;
        Objects.requireNonNull(r02);
        this.f2219e = r02;
    }

    public N(AppMeasurementDynamiteService appMeasurementDynamiteService, L l5, C0397w wVar, String str) {
        this.f2215a = 5;
        this.f2216b = l5;
        this.f2217c = wVar;
        this.f2218d = str;
        Objects.requireNonNull(appMeasurementDynamiteService);
        this.f2219e = appMeasurementDynamiteService;
    }

    public N(C1868e eVar, String str, String str2, Bundle bundle) {
        this.f2215a = 12;
        this.f2216b = str;
        this.f2217c = str2;
        this.f2218d = bundle;
        Objects.requireNonNull(eVar);
        this.f2219e = eVar;
    }

    public N(C1867d dVar, C1868e eVar, String str, Bundle bundle, C0426d dVar2) {
        this.f2215a = 3;
        this.f2219e = dVar;
        this.f2216b = eVar;
        this.f2217c = bundle;
        this.f2218d = dVar2;
    }
}
