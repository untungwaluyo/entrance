package E2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import b3.C0347e;
import b3.C0357h0;
import b3.C0376n1;
import b3.C0389s0;
import b3.C0397w;
import b3.C0402y0;
import b3.D0;
import b3.K;
import b3.M1;
import b3.R0;
import b3.R1;
import b3.Y;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f959a;

    /* renamed from: b  reason: collision with root package name */
    public Object f960b;

    /* renamed from: c  reason: collision with root package name */
    public Object f961c;

    /* renamed from: d  reason: collision with root package name */
    public Object f962d;

    public /* synthetic */ j() {
        this.f959a = 1;
    }

    private final void a() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2 = (AtomicReference) this.f960b;
        synchronized (atomicReference2) {
            try {
                C0376n1 n1Var = (C0376n1) this.f962d;
                C0389s0 s0Var = (C0389s0) n1Var.f2148b;
                C0357h0 h0Var = s0Var.f8736e;
                C0389s0.j(h0Var);
                if (!h0Var.t().i(D0.ANALYTICS_STORAGE)) {
                    Y y8 = s0Var.f8737f;
                    C0389s0.l(y8);
                    y8.f8425l.a("Analytics storage consent denied; will not get app instance id");
                    R0 r02 = ((C0389s0) n1Var.f2148b).f8743m;
                    C0389s0.k(r02);
                    r02.f8332h.set((Object) null);
                    C0357h0 h0Var2 = s0Var.f8736e;
                    C0389s0.j(h0Var2);
                    h0Var2.f8588h.s((String) null);
                    atomicReference2.set((Object) null);
                    atomicReference2.notify();
                    return;
                }
                K k2 = n1Var.f8662e;
                if (k2 == null) {
                    Y y9 = s0Var.f8737f;
                    C0389s0.l(y9);
                    y9.f8421g.a("Failed to get app instance id");
                    atomicReference2.notify();
                    return;
                }
                atomicReference2.set(k2.A((R1) this.f961c));
                String str = (String) atomicReference2.get();
                if (str != null) {
                    R0 r03 = ((C0389s0) n1Var.f2148b).f8743m;
                    C0389s0.k(r03);
                    r03.f8332h.set(str);
                    C0357h0 h0Var3 = s0Var.f8736e;
                    C0389s0.j(h0Var3);
                    h0Var3.f8588h.s(str);
                }
                n1Var.z();
                atomicReference = (AtomicReference) this.f960b;
                atomicReference.notify();
            } catch (RemoteException e9) {
                try {
                    Y y10 = ((C0389s0) ((C0376n1) this.f962d).f2148b).f8737f;
                    C0389s0.l(y10);
                    y10.f8421g.b(e9, "Failed to get app instance id");
                    atomicReference = (AtomicReference) this.f960b;
                } catch (Throwable th) {
                    ((AtomicReference) this.f960b).notify();
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:115:0x0401  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x02db  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x02e1  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x02f2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r30 = this;
            r1 = r30
            r2 = 3
            r0 = 2
            r3 = 0
            r4 = 1
            r5 = 0
            int r6 = r1.f959a
            switch(r6) {
                case 0: goto L_0x05bd;
                case 1: goto L_0x05a0;
                case 2: goto L_0x057d;
                case 3: goto L_0x043f;
                case 4: goto L_0x0428;
                case 5: goto L_0x0405;
                case 6: goto L_0x01e2;
                case 7: goto L_0x01de;
                case 8: goto L_0x013c;
                case 9: goto L_0x0100;
                case 10: goto L_0x00e3;
                case 11: goto L_0x0098;
                case 12: goto L_0x0086;
                case 13: goto L_0x002e;
                default: goto L_0x000c;
            }
        L_0x000c:
            java.lang.Object r0 = r1.f960b
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r2 = r1.f961c
            s0.P r2 = (s0.P) r2
            boolean r3 = r0.contains(r2)
            if (r3 == 0) goto L_0x002d
            r0.remove(r2)
            java.lang.Object r0 = r1.f962d
            s0.h r0 = (s0.C1700h) r0
            r0.getClass()
            s0.q r0 = r2.f22983c
            android.view.View r0 = r0.f23076G
            int r2 = r2.f22981a
            kotlin.jvm.internal.j.a(r0, r2)
        L_0x002d:
            return
        L_0x002e:
            java.lang.Object r0 = r1.f962d
            o4.c r0 = (o4.c) r0
            java.lang.Object r3 = r1.f960b
            h4.a r3 = (h4.C1045a) r3
            java.lang.Object r6 = r1.f961c
            f3.j r6 = (f3.C0933j) r6
            r0.b(r3, r6)
            V2.n r6 = r0.f21307i
            java.lang.Object r6 = r6.f5931c
            java.util.concurrent.atomic.AtomicInteger r6 = (java.util.concurrent.atomic.AtomicInteger) r6
            r6.set(r5)
            double r6 = r0.f21299a
            r8 = 4678479150791524352(0x40ed4c0000000000, double:60000.0)
            double r8 = r8 / r6
            int r6 = r0.a()
            double r6 = (double) r6
            double r10 = r0.f21300b
            double r6 = java.lang.Math.pow(r10, r6)
            double r6 = r6 * r8
            r8 = 4704985352480227328(0x414b774000000000, double:3600000.0)
            double r6 = java.lang.Math.min(r8, r6)
            java.util.Locale r0 = java.util.Locale.US
            r8 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r8 = r6 / r8
            java.lang.Double r8 = java.lang.Double.valueOf(r8)
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r4[r5] = r8
            java.lang.String r5 = "%.2f"
            java.lang.String.format(r0, r5, r4)
            java.lang.String r0 = r3.f16932b
            java.lang.String r0 = "FirebaseCrashlytics"
            android.util.Log.isLoggable(r0, r2)
            long r2 = (long) r6
            java.lang.Thread.sleep(r2)     // Catch:{ InterruptedException -> 0x0085 }
        L_0x0085:
            return
        L_0x0086:
            java.lang.Object r0 = r1.f962d
            i.f r0 = (i.C1079f) r0
            androidx.appcompat.app.AlertController$RecycleListView r0 = r0.f17299e
            java.lang.Object r2 = r1.f960b
            android.view.View r2 = (android.view.View) r2
            java.lang.Object r3 = r1.f961c
            android.view.View r3 = (android.view.View) r3
            i.C1079f.a(r0, r2, r3)
            return
        L_0x0098:
            java.lang.Object r0 = r1.f962d
            r2 = r0
            android.content.BroadcastReceiver$PendingResult r2 = (android.content.BroadcastReceiver.PendingResult) r2
            java.lang.Object r0 = r1.f960b
            android.content.Context r0 = (android.content.Context) r0
            java.lang.Object r3 = r1.f961c
            android.content.Intent r3 = (android.content.Intent) r3
            java.lang.String r4 = "KEY_BATTERY_NOT_LOW_PROXY_ENABLED"
            boolean r4 = r3.getBooleanExtra(r4, r5)     // Catch:{ all -> 0x00de }
            java.lang.String r6 = "KEY_BATTERY_CHARGING_PROXY_ENABLED"
            boolean r6 = r3.getBooleanExtra(r6, r5)     // Catch:{ all -> 0x00de }
            java.lang.String r7 = "KEY_STORAGE_NOT_LOW_PROXY_ENABLED"
            boolean r7 = r3.getBooleanExtra(r7, r5)     // Catch:{ all -> 0x00de }
            java.lang.String r8 = "KEY_NETWORK_STATE_PROXY_ENABLED"
            boolean r3 = r3.getBooleanExtra(r8, r5)     // Catch:{ all -> 0x00de }
            c1.G r5 = c1.G.b()     // Catch:{ all -> 0x00de }
            int r8 = androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver.f7963a     // Catch:{ all -> 0x00de }
            r5.getClass()     // Catch:{ all -> 0x00de }
            java.lang.Class<androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy> r5 = androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy.class
            m1.h.a(r0, r5, r4)     // Catch:{ all -> 0x00de }
            java.lang.Class<androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy> r4 = androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy.class
            m1.h.a(r0, r4, r6)     // Catch:{ all -> 0x00de }
            java.lang.Class<androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy> r4 = androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy.class
            m1.h.a(r0, r4, r7)     // Catch:{ all -> 0x00de }
            java.lang.Class<androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy> r4 = androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy.class
            m1.h.a(r0, r4, r3)     // Catch:{ all -> 0x00de }
            r2.finish()
            return
        L_0x00de:
            r0 = move-exception
            r2.finish()
            throw r0
        L_0x00e3:
            java.lang.Object r0 = r1.f960b
            L8.h r0 = (L8.h) r0
            java.lang.Object r2 = r1.f961c
            b3.Y r2 = (b3.Y) r2
            java.lang.String r3 = "AppMeasurementJobService processed last upload request."
            b3.W r2 = r2.f8428o
            r2.a(r3)
            java.lang.Object r0 = r0.f3856b
            android.app.Service r0 = (android.app.Service) r0
            b3.q1 r0 = (b3.C0385q1) r0
            java.lang.Object r2 = r1.f962d
            android.app.job.JobParameters r2 = (android.app.job.JobParameters) r2
            r0.c(r2)
            return
        L_0x0100:
            java.lang.Object r0 = r1.f961c
            b3.R1 r0 = (b3.R1) r0
            java.lang.Object r2 = r1.f962d
            b3.d r2 = (b3.C0344d) r2
            java.lang.Object r3 = r1.f960b
            b3.n1 r3 = (b3.C0376n1) r3
            b3.K r4 = r3.f8662e
            java.lang.Object r5 = r3.f2148b
            b3.s0 r5 = (b3.C0389s0) r5
            if (r4 != 0) goto L_0x0121
            b3.Y r0 = r5.f8737f
            b3.C0389s0.l(r0)
            java.lang.String r2 = "[sgtm] Discarding data. Failed to update batch upload status."
            b3.W r0 = r0.f8421g
            r0.a(r2)
            goto L_0x013b
        L_0x0121:
            r4.q(r0, r2)     // Catch:{ RemoteException -> 0x0128 }
            r3.z()     // Catch:{ RemoteException -> 0x0128 }
            goto L_0x013b
        L_0x0128:
            r0 = move-exception
            b3.Y r3 = r5.f8737f
            b3.C0389s0.l(r3)
            long r4 = r2.f8486a
            java.lang.Long r2 = java.lang.Long.valueOf(r4)
            b3.W r3 = r3.f8421g
            java.lang.String r4 = "[sgtm] Failed to update batch upload status, rowId, exception"
            r3.c(r2, r0, r4)
        L_0x013b:
            return
        L_0x013c:
            java.lang.String r2 = "Failed to get app instance id"
            java.lang.Object r0 = r1.f961c
            r4 = r0
            com.google.android.gms.internal.measurement.L r4 = (com.google.android.gms.internal.measurement.L) r4
            java.lang.Object r0 = r1.f962d
            r5 = r0
            b3.n1 r5 = (b3.C0376n1) r5
            java.lang.Object r0 = r5.f2148b     // Catch:{ RemoteException -> 0x0184 }
            b3.s0 r0 = (b3.C0389s0) r0     // Catch:{ RemoteException -> 0x0184 }
            b3.h0 r6 = r0.f8736e     // Catch:{ RemoteException -> 0x0184 }
            b3.C0389s0.j(r6)     // Catch:{ RemoteException -> 0x0184 }
            b3.E0 r6 = r6.t()     // Catch:{ RemoteException -> 0x0184 }
            b3.D0 r7 = b3.D0.ANALYTICS_STORAGE     // Catch:{ RemoteException -> 0x0184 }
            boolean r6 = r6.i(r7)     // Catch:{ RemoteException -> 0x0184 }
            java.lang.Object r7 = r5.f2148b
            b3.s0 r7 = (b3.C0389s0) r7
            b3.h0 r8 = r0.f8736e
            b3.Y r9 = r0.f8737f
            if (r6 != 0) goto L_0x0186
            b3.C0389s0.l(r9)     // Catch:{ RemoteException -> 0x0184 }
            b3.W r6 = r9.f8425l     // Catch:{ RemoteException -> 0x0184 }
            java.lang.String r9 = "Analytics storage consent denied; will not get app instance id"
            r6.a(r9)     // Catch:{ RemoteException -> 0x0184 }
            b3.R0 r6 = r7.f8743m     // Catch:{ RemoteException -> 0x0184 }
            b3.C0389s0.k(r6)     // Catch:{ RemoteException -> 0x0184 }
            java.util.concurrent.atomic.AtomicReference r6 = r6.f8332h     // Catch:{ RemoteException -> 0x0184 }
            r6.set(r3)     // Catch:{ RemoteException -> 0x0184 }
            b3.C0389s0.j(r8)     // Catch:{ RemoteException -> 0x0184 }
            E1.c r6 = r8.f8588h     // Catch:{ RemoteException -> 0x0184 }
            r6.s(r3)     // Catch:{ RemoteException -> 0x0184 }
            goto L_0x0192
        L_0x0182:
            r0 = move-exception
            goto L_0x01d1
        L_0x0184:
            r0 = move-exception
            goto L_0x01bb
        L_0x0186:
            b3.K r6 = r5.f8662e     // Catch:{ RemoteException -> 0x0184 }
            if (r6 != 0) goto L_0x019b
            b3.C0389s0.l(r9)     // Catch:{ RemoteException -> 0x0184 }
            b3.W r6 = r9.f8421g     // Catch:{ RemoteException -> 0x0184 }
            r6.a(r2)     // Catch:{ RemoteException -> 0x0184 }
        L_0x0192:
            b3.P1 r0 = r0.f8740i
        L_0x0194:
            b3.C0389s0.j(r0)
            r0.V(r3, r4)
            goto L_0x01d0
        L_0x019b:
            java.lang.Object r0 = r1.f960b     // Catch:{ RemoteException -> 0x0184 }
            b3.R1 r0 = (b3.R1) r0     // Catch:{ RemoteException -> 0x0184 }
            java.lang.String r3 = r6.A(r0)     // Catch:{ RemoteException -> 0x0184 }
            if (r3 == 0) goto L_0x01b7
            b3.R0 r0 = r7.f8743m     // Catch:{ RemoteException -> 0x0184 }
            b3.C0389s0.k(r0)     // Catch:{ RemoteException -> 0x0184 }
            java.util.concurrent.atomic.AtomicReference r0 = r0.f8332h     // Catch:{ RemoteException -> 0x0184 }
            r0.set(r3)     // Catch:{ RemoteException -> 0x0184 }
            b3.C0389s0.j(r8)     // Catch:{ RemoteException -> 0x0184 }
            E1.c r0 = r8.f8588h     // Catch:{ RemoteException -> 0x0184 }
            r0.s(r3)     // Catch:{ RemoteException -> 0x0184 }
        L_0x01b7:
            r5.z()     // Catch:{ RemoteException -> 0x0184 }
            goto L_0x01c9
        L_0x01bb:
            java.lang.Object r6 = r5.f2148b     // Catch:{ all -> 0x0182 }
            b3.s0 r6 = (b3.C0389s0) r6     // Catch:{ all -> 0x0182 }
            b3.Y r6 = r6.f8737f     // Catch:{ all -> 0x0182 }
            b3.C0389s0.l(r6)     // Catch:{ all -> 0x0182 }
            b3.W r6 = r6.f8421g     // Catch:{ all -> 0x0182 }
            r6.b(r0, r2)     // Catch:{ all -> 0x0182 }
        L_0x01c9:
            java.lang.Object r0 = r5.f2148b
            b3.s0 r0 = (b3.C0389s0) r0
            b3.P1 r0 = r0.f8740i
            goto L_0x0194
        L_0x01d0:
            return
        L_0x01d1:
            java.lang.Object r2 = r5.f2148b
            b3.s0 r2 = (b3.C0389s0) r2
            b3.P1 r2 = r2.f8740i
            b3.C0389s0.j(r2)
            r2.V(r3, r4)
            throw r0
        L_0x01de:
            r30.a()
            return
        L_0x01e2:
            java.lang.Object r5 = r1.f960b
            b3.y0 r5 = (b3.C0402y0) r5
            b3.K1 r5 = r5.f8814g
            r5.A()
            java.lang.Object r6 = r1.f961c
            b3.R1 r6 = (b3.R1) r6
            java.lang.String r6 = r6.f8352a
            I2.D.g(r6)
            b3.p0 r7 = r5.c()
            r7.m()
            r5.k0()
            b3.o r7 = r5.f8238c
            b3.K1.S(r7)
            java.lang.Object r8 = r1.f962d
            r15 = r8
            b3.d r15 = (b3.C0344d) r15
            long r13 = r15.f8486a
            r7.m()
            r7.n()
            r12 = 4
            android.database.sqlite.SQLiteDatabase r16 = r7.d0()     // Catch:{ SQLiteException -> 0x02ba, all -> 0x02b8 }
            java.lang.String r17 = "upload_queue"
            java.lang.String r18 = "rowId"
            java.lang.String r19 = "app_id"
            java.lang.String r20 = "measurement_batch"
            java.lang.String r21 = "upload_uri"
            java.lang.String r22 = "upload_headers"
            java.lang.String r23 = "upload_type"
            java.lang.String r24 = "retry_count"
            java.lang.String r25 = "creation_timestamp"
            java.lang.String r26 = "associated_row_id"
            java.lang.String r27 = "last_upload_timestamp"
            java.lang.String[] r18 = new java.lang.String[]{r18, r19, r20, r21, r22, r23, r24, r25, r26, r27}     // Catch:{ SQLiteException -> 0x02ba, all -> 0x02b8 }
            java.lang.String r19 = "rowId=?"
            java.lang.String r8 = java.lang.String.valueOf(r13)     // Catch:{ SQLiteException -> 0x02ba, all -> 0x02b8 }
            java.lang.String[] r20 = new java.lang.String[]{r8}     // Catch:{ SQLiteException -> 0x02ba, all -> 0x02b8 }
            java.lang.String r24 = "1"
            r22 = 0
            r23 = 0
            r21 = 0
            android.database.Cursor r10 = r16.query(r17, r18, r19, r20, r21, r22, r23, r24)     // Catch:{ SQLiteException -> 0x02ba, all -> 0x02b8 }
            boolean r8 = r10.moveToFirst()     // Catch:{ SQLiteException -> 0x02a8, all -> 0x02a4 }
            if (r8 != 0) goto L_0x0252
            r28 = r13
            r3 = r15
            r27 = 4
            goto L_0x02d9
        L_0x0252:
            java.lang.String r9 = r10.getString(r4)     // Catch:{ SQLiteException -> 0x02a8, all -> 0x02a4 }
            I2.D.g(r9)     // Catch:{ SQLiteException -> 0x02a8, all -> 0x02a4 }
            byte[] r0 = r10.getBlob(r0)     // Catch:{ SQLiteException -> 0x02a8, all -> 0x02a4 }
            java.lang.String r16 = r10.getString(r2)     // Catch:{ SQLiteException -> 0x02a8, all -> 0x02a4 }
            java.lang.String r17 = r10.getString(r12)     // Catch:{ SQLiteException -> 0x02a8, all -> 0x02a4 }
            r8 = 5
            int r18 = r10.getInt(r8)     // Catch:{ SQLiteException -> 0x02a8, all -> 0x02a4 }
            r8 = 6
            int r19 = r10.getInt(r8)     // Catch:{ SQLiteException -> 0x02a8, all -> 0x02a4 }
            r8 = 7
            long r20 = r10.getLong(r8)     // Catch:{ SQLiteException -> 0x02a8, all -> 0x02a4 }
            r8 = 8
            long r22 = r10.getLong(r8)     // Catch:{ SQLiteException -> 0x02a8, all -> 0x02a4 }
            r8 = 9
            long r24 = r10.getLong(r8)     // Catch:{ SQLiteException -> 0x02a8, all -> 0x02a4 }
            r8 = r7
            r26 = r10
            r10 = r13
            r27 = 4
            r12 = r0
            r28 = r13
            r13 = r16
            r14 = r17
            r3 = r15
            r15 = r18
            r16 = r19
            r17 = r20
            r19 = r22
            r21 = r24
            b3.L1 r0 = r8.P(r9, r10, r12, r13, r14, r15, r16, r17, r19, r21)     // Catch:{ SQLiteException -> 0x02a2, all -> 0x02a0 }
            r26.close()
            goto L_0x02df
        L_0x02a0:
            r0 = move-exception
            goto L_0x02b1
        L_0x02a2:
            r0 = move-exception
            goto L_0x02b5
        L_0x02a4:
            r0 = move-exception
            r26 = r10
            goto L_0x02b1
        L_0x02a8:
            r0 = move-exception
            r26 = r10
            r28 = r13
            r3 = r15
            r27 = 4
            goto L_0x02b5
        L_0x02b1:
            r3 = r26
            goto L_0x03ff
        L_0x02b5:
            r10 = r26
            goto L_0x02c5
        L_0x02b8:
            r0 = move-exception
            goto L_0x02c1
        L_0x02ba:
            r0 = move-exception
            r28 = r13
            r3 = r15
            r27 = 4
            goto L_0x02c4
        L_0x02c1:
            r3 = 0
            goto L_0x03ff
        L_0x02c4:
            r10 = 0
        L_0x02c5:
            java.lang.Object r7 = r7.f2148b     // Catch:{ all -> 0x03fd }
            b3.s0 r7 = (b3.C0389s0) r7     // Catch:{ all -> 0x03fd }
            b3.Y r7 = r7.f8737f     // Catch:{ all -> 0x03fd }
            b3.C0389s0.l(r7)     // Catch:{ all -> 0x03fd }
            b3.W r7 = r7.f8421g     // Catch:{ all -> 0x03fd }
            java.lang.String r8 = "Error to querying MeasurementBatch from upload_queue. rowId"
            java.lang.Long r9 = java.lang.Long.valueOf(r28)     // Catch:{ all -> 0x03fd }
            r7.c(r9, r0, r8)     // Catch:{ all -> 0x03fd }
        L_0x02d9:
            if (r10 == 0) goto L_0x02de
            r10.close()
        L_0x02de:
            r0 = 0
        L_0x02df:
            if (r0 != 0) goto L_0x02f2
            b3.Y r0 = r5.a()
            java.lang.Long r2 = java.lang.Long.valueOf(r28)
            java.lang.String r3 = "[sgtm] Queued batch doesn't exist. appId, rowId"
            b3.W r0 = r0.j
            r0.c(r6, r2, r3)
            goto L_0x03fc
        L_0x02f2:
            java.util.HashMap r7 = r5.f8230E
            java.lang.String r0 = r0.f8270c
            int r8 = r3.f8487b
            if (r8 != r4) goto L_0x03a5
            boolean r2 = r7.containsKey(r0)
            if (r2 == 0) goto L_0x0303
            r7.remove(r0)
        L_0x0303:
            b3.o r0 = r5.f8238c
            b3.K1.S(r0)
            java.lang.Long r2 = java.lang.Long.valueOf(r28)
            r0.t(r2)
            b3.Y r0 = r5.a()
            java.lang.String r7 = "[sgtm] queued batch deleted after successful client upload. appId, rowId"
            b3.W r0 = r0.f8428o
            r0.c(r6, r2, r7)
            r7 = 0
            long r2 = r3.f8488c
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 <= 0) goto L_0x03fc
            b3.o r0 = r5.f8238c
            b3.K1.S(r0)
            r0.m()
            r0.n()
            java.lang.Long r7 = java.lang.Long.valueOf(r2)
            android.content.ContentValues r8 = new android.content.ContentValues
            r8.<init>()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r9 = "upload_type"
            r8.put(r9, r4)
            java.lang.Object r4 = r0.f2148b
            b3.s0 r4 = (b3.C0389s0) r4
            M2.a r9 = r4.f8741k
            b3.Y r4 = r4.f8737f
            r9.getClass()
            long r9 = java.lang.System.currentTimeMillis()
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
            java.lang.String r10 = "creation_timestamp"
            r8.put(r10, r9)
            android.database.sqlite.SQLiteDatabase r0 = r0.d0()     // Catch:{ SQLiteException -> 0x0381 }
            java.lang.String r9 = "upload_queue"
            java.lang.String r10 = "rowid=? AND app_id=? AND upload_type=?"
            java.lang.String r11 = java.lang.String.valueOf(r2)     // Catch:{ SQLiteException -> 0x0381 }
            java.lang.String r12 = java.lang.String.valueOf(r27)     // Catch:{ SQLiteException -> 0x0381 }
            java.lang.String[] r11 = new java.lang.String[]{r11, r6, r12}     // Catch:{ SQLiteException -> 0x0381 }
            int r0 = r0.update(r9, r8, r10, r11)     // Catch:{ SQLiteException -> 0x0381 }
            long r8 = (long) r0     // Catch:{ SQLiteException -> 0x0381 }
            r10 = 1
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 == 0) goto L_0x0383
            b3.C0389s0.l(r4)     // Catch:{ SQLiteException -> 0x0381 }
            b3.W r0 = r4.j     // Catch:{ SQLiteException -> 0x0381 }
            java.lang.String r8 = "Google Signal pending batch not updated. appId, rowId"
            r0.c(r6, r7, r8)     // Catch:{ SQLiteException -> 0x0381 }
            goto L_0x0383
        L_0x0381:
            r0 = move-exception
            goto L_0x0396
        L_0x0383:
            b3.Y r0 = r5.a()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r3 = "[sgtm] queued Google Signal batch updated. appId, signalRowId"
            b3.W r0 = r0.f8428o
            r0.c(r6, r2, r3)
            r5.t(r6)
            goto L_0x03fc
        L_0x0396:
            b3.C0389s0.l(r4)
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.String r3 = "Failed to update google Signal pending batch. appid, rowId"
            b3.W r4 = r4.f8421g
            r4.d(r3, r6, r2, r0)
            throw r0
        L_0x03a5:
            if (r8 != r2) goto L_0x03e3
            java.lang.Object r2 = r7.get(r0)
            b3.J1 r2 = (b3.J1) r2
            if (r2 != 0) goto L_0x03b8
            b3.J1 r2 = new b3.J1
            r2.<init>(r5)
            r7.put(r0, r2)
            goto L_0x03c3
        L_0x03b8:
            int r7 = r2.f8220b
            int r7 = r7 + r4
            r2.f8220b = r7
            long r7 = r2.a()
            r2.f8221c = r7
        L_0x03c3:
            M2.a r4 = r5.e()
            r4.getClass()
            long r7 = java.lang.System.currentTimeMillis()
            long r9 = r2.f8221c
            long r9 = r9 - r7
            b3.Y r2 = r5.a()
            r7 = 1000(0x3e8, double:4.94E-321)
            long r9 = r9 / r7
            java.lang.Long r4 = java.lang.Long.valueOf(r9)
            java.lang.String r7 = "[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds"
            b3.W r2 = r2.f8428o
            r2.d(r7, r6, r0, r4)
        L_0x03e3:
            b3.o r0 = r5.f8238c
            b3.K1.S(r0)
            long r2 = r3.f8486a
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            r0.y(r2)
            b3.Y r0 = r5.a()
            java.lang.String r3 = "[sgtm] increased batch retry count after failed client upload. appId, rowId"
            b3.W r0 = r0.f8428o
            r0.c(r6, r2, r3)
        L_0x03fc:
            return
        L_0x03fd:
            r0 = move-exception
            r3 = r10
        L_0x03ff:
            if (r3 == 0) goto L_0x0404
            r3.close()
        L_0x0404:
            throw r0
        L_0x0405:
            java.lang.Object r0 = r1.f962d
            b3.y0 r0 = (b3.C0402y0) r0
            b3.K1 r2 = r0.f8814g
            r2.A()
            java.lang.Object r2 = r1.f960b
            b3.M1 r2 = (b3.M1) r2
            java.lang.Object r3 = r2.a()
            java.lang.Object r4 = r1.f961c
            b3.R1 r4 = (b3.R1) r4
            b3.K1 r0 = r0.f8814g
            if (r3 != 0) goto L_0x0424
            java.lang.String r2 = r2.f8281b
            r0.V(r2, r4)
            goto L_0x0427
        L_0x0424:
            r0.U(r2, r4)
        L_0x0427:
            return
        L_0x0428:
            java.lang.Object r0 = r1.f962d
            b3.y0 r0 = (b3.C0402y0) r0
            b3.K1 r2 = r0.f8814g
            r2.A()
            java.lang.Object r2 = r1.f960b
            b3.w r2 = (b3.C0397w) r2
            java.lang.Object r3 = r1.f961c
            java.lang.String r3 = (java.lang.String) r3
            b3.K1 r0 = r0.f8814g
            r0.h(r2, r3)
            return
        L_0x043f:
            java.lang.Object r0 = r1.f962d
            b3.y0 r0 = (b3.C0402y0) r0
            r0.getClass()
            java.lang.Object r2 = r1.f960b
            b3.w r2 = (b3.C0397w) r2
            java.lang.String r3 = r2.f8794a
            java.lang.String r5 = "_cmp"
            boolean r3 = r5.equals(r3)
            b3.K1 r0 = r0.f8814g
            if (r3 == 0) goto L_0x0495
            b3.v r7 = r2.f8795b
            if (r7 == 0) goto L_0x0495
            android.os.Bundle r3 = r7.f8782a
            int r5 = r3.size()
            if (r5 != 0) goto L_0x0463
            goto L_0x0495
        L_0x0463:
            java.lang.String r5 = "_cis"
            java.lang.String r3 = r3.getString(r5)
            java.lang.String r5 = "referrer broadcast"
            boolean r5 = r5.equals(r3)
            if (r5 != 0) goto L_0x0479
            java.lang.String r5 = "referrer API"
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L_0x0495
        L_0x0479:
            b3.Y r3 = r0.a()
            java.lang.String r5 = r2.toString()
            java.lang.String r6 = "Event has been filtered "
            b3.W r3 = r3.f8426m
            r3.b(r5, r6)
            b3.w r3 = new b3.w
            java.lang.String r8 = r2.f8796c
            long r9 = r2.f8797d
            java.lang.String r6 = "_cmpx"
            r5 = r3
            r5.<init>(r6, r7, r8, r9)
            r2 = r3
        L_0x0495:
            java.lang.String r3 = r2.f8794a
            b3.l0 r5 = r0.f8236a
            b3.c0 r6 = r0.f8242g
            b3.K1.S(r5)
            java.lang.Object r7 = r1.f961c
            b3.R1 r7 = (b3.R1) r7
            java.lang.String r8 = r7.f8352a
            boolean r9 = android.text.TextUtils.isEmpty(r8)
            if (r9 == 0) goto L_0x04ac
            r5 = 0
            goto L_0x04b4
        L_0x04ac:
            b3.j0 r5 = r5.f8640k
            java.lang.Object r5 = r5.g(r8)
            com.google.android.gms.internal.measurement.D r5 = (com.google.android.gms.internal.measurement.D) r5
        L_0x04b4:
            if (r5 == 0) goto L_0x0569
            C.c r8 = r5.f13215c     // Catch:{ P -> 0x054a }
            b3.K1.S(r6)     // Catch:{ P -> 0x054a }
            b3.v r9 = r2.f8795b     // Catch:{ P -> 0x054a }
            android.os.Bundle r9 = r9.f()     // Catch:{ P -> 0x054a }
            java.util.HashMap r4 = b3.C0342c0.c0(r9, r4)     // Catch:{ P -> 0x054a }
            java.lang.String[] r9 = b3.F0.f8079c     // Catch:{ P -> 0x054a }
            java.lang.String[] r10 = b3.F0.f8077a     // Catch:{ P -> 0x054a }
            java.lang.String r9 = b3.F0.g(r3, r9, r10)     // Catch:{ P -> 0x054a }
            if (r9 == 0) goto L_0x04d0
            goto L_0x04d1
        L_0x04d0:
            r9 = r3
        L_0x04d1:
            com.google.android.gms.internal.measurement.b r10 = new com.google.android.gms.internal.measurement.b     // Catch:{ P -> 0x054a }
            long r11 = r2.f8797d     // Catch:{ P -> 0x054a }
            r10.<init>(r9, r11, r4)     // Catch:{ P -> 0x054a }
            boolean r4 = r5.a(r10)     // Catch:{ P -> 0x054a }
            if (r4 != 0) goto L_0x04e0
            goto L_0x0557
        L_0x04e0:
            java.lang.Object r4 = r8.f465d
            com.google.android.gms.internal.measurement.b r4 = (com.google.android.gms.internal.measurement.C0522b) r4
            java.lang.Object r5 = r8.f464c
            com.google.android.gms.internal.measurement.b r5 = (com.google.android.gms.internal.measurement.C0522b) r5
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x050b
            b3.Y r2 = r0.a()
            java.lang.String r4 = "EES edited event"
            b3.W r2 = r2.f8428o
            r2.b(r3, r4)
            b3.K1.S(r6)
            java.lang.Object r2 = r8.f465d
            com.google.android.gms.internal.measurement.b r2 = (com.google.android.gms.internal.measurement.C0522b) r2
            b3.w r2 = b3.C0342c0.q(r2)
            r0.A()
            r0.j(r2, r7)
            goto L_0x0511
        L_0x050b:
            r0.A()
            r0.j(r2, r7)
        L_0x0511:
            java.lang.Object r2 = r8.f463b
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x057c
            java.lang.Object r2 = r8.f463b
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x0523:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x057c
            java.lang.Object r3 = r2.next()
            com.google.android.gms.internal.measurement.b r3 = (com.google.android.gms.internal.measurement.C0522b) r3
            b3.Y r4 = r0.a()
            java.lang.String r5 = r3.f13417a
            java.lang.String r8 = "EES logging created event"
            b3.W r4 = r4.f8428o
            r4.b(r5, r8)
            b3.K1.S(r6)
            b3.w r3 = b3.C0342c0.q(r3)
            r0.A()
            r0.j(r3, r7)
            goto L_0x0523
        L_0x054a:
            b3.Y r4 = r0.a()
            java.lang.String r5 = r7.f8353b
            java.lang.String r6 = "EES error. appId, eventName"
            b3.W r4 = r4.f8421g
            r4.c(r5, r3, r6)
        L_0x0557:
            b3.Y r4 = r0.a()
            java.lang.String r5 = "EES was not applied to event"
            b3.W r4 = r4.f8428o
            r4.b(r3, r5)
            r0.A()
            r0.j(r2, r7)
            goto L_0x057c
        L_0x0569:
            b3.Y r3 = r0.a()
            b3.W r3 = r3.f8428o
            java.lang.String r4 = r7.f8352a
            java.lang.String r5 = "EES not loaded for"
            r3.b(r4, r5)
            r0.A()
            r0.j(r2, r7)
        L_0x057c:
            return
        L_0x057d:
            java.lang.Object r0 = r1.f962d
            b3.y0 r0 = (b3.C0402y0) r0
            b3.K1 r2 = r0.f8814g
            r2.A()
            java.lang.Object r2 = r1.f960b
            b3.e r2 = (b3.C0347e) r2
            b3.M1 r3 = r2.f8540c
            java.lang.Object r3 = r3.a()
            java.lang.Object r4 = r1.f961c
            b3.R1 r4 = (b3.R1) r4
            b3.K1 r0 = r0.f8814g
            if (r3 != 0) goto L_0x059c
            r0.Y(r2, r4)
            goto L_0x059f
        L_0x059c:
            r0.X(r2, r4)
        L_0x059f:
            return
        L_0x05a0:
            java.lang.Object r0 = r1.f960b     // Catch:{ Exception -> 0x05a9 }
            S.f r0 = (S.f) r0     // Catch:{ Exception -> 0x05a9 }
            java.lang.Object r3 = r0.call()     // Catch:{ Exception -> 0x05a9 }
            goto L_0x05aa
        L_0x05a9:
            r3 = 0
        L_0x05aa:
            U3.a r0 = new U3.a
            java.lang.Object r2 = r1.f961c
            S.g r2 = (S.g) r2
            r4 = 17
            r0.<init>((java.lang.Object) r2, (java.lang.Object) r3, (int) r4)
            java.lang.Object r2 = r1.f962d
            android.os.Handler r2 = (android.os.Handler) r2
            r2.post(r0)
            return
        L_0x05bd:
            java.lang.Object r2 = r1.f961c
            E2.a r2 = (E2.a) r2
            java.lang.String r3 = "google.message_id"
            android.content.Intent r6 = r2.f937a
            java.lang.String r3 = r6.getStringExtra(r3)
            if (r3 != 0) goto L_0x05d1
            java.lang.String r3 = "message_id"
            java.lang.String r3 = r6.getStringExtra(r3)
        L_0x05d1:
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L_0x05dd
            r3 = 0
            f3.p r2 = a.C0252a.q(r3)
            goto L_0x0632
        L_0x05dd:
            r3 = 0
            android.os.Bundle r6 = new android.os.Bundle
            r6.<init>()
            java.lang.String r7 = "google.message_id"
            android.content.Intent r8 = r2.f937a
            java.lang.String r7 = r8.getStringExtra(r7)
            if (r7 != 0) goto L_0x05f3
            java.lang.String r7 = "message_id"
            java.lang.String r7 = r8.getStringExtra(r7)
        L_0x05f3:
            java.lang.String r8 = "google.message_id"
            r6.putString(r8, r7)
            android.content.Intent r2 = r2.f937a
            java.lang.String r7 = "google.product_id"
            boolean r8 = r2.hasExtra(r7)
            if (r8 == 0) goto L_0x060a
            int r2 = r2.getIntExtra(r7, r5)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
        L_0x060a:
            if (r3 == 0) goto L_0x0615
            java.lang.String r2 = "google.product_id"
            int r3 = r3.intValue()
            r6.putInt(r2, r3)
        L_0x0615:
            java.lang.String r2 = "supports_message_handled"
            r6.putBoolean(r2, r4)
            java.lang.Object r2 = r1.f960b
            android.content.Context r2 = (android.content.Context) r2
            E2.q r2 = E2.q.d(r2)
            E2.o r3 = new E2.o
            monitor-enter(r2)
            int r7 = r2.f985a     // Catch:{ all -> 0x0641 }
            int r4 = r4 + r7
            r2.f985a = r4     // Catch:{ all -> 0x0641 }
            monitor-exit(r2)
            r3.<init>(r7, r0, r6, r5)
            f3.p r2 = r2.e(r3)
        L_0x0632:
            E2.i r3 = E2.i.f956b
            L8.h r4 = new L8.h
            java.lang.Object r5 = r1.f962d
            java.util.concurrent.CountDownLatch r5 = (java.util.concurrent.CountDownLatch) r5
            r4.<init>((java.lang.Object) r5, (int) r0)
            r2.b(r3, r4)
            return
        L_0x0641:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0641 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: E2.j.run():void");
    }

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, int i6) {
        this.f959a = i6;
        this.f960b = obj;
        this.f961c = obj2;
        this.f962d = obj3;
    }

    public /* synthetic */ j(Object obj, Object obj2, Object obj3, int i6, boolean z9) {
        this.f959a = i6;
        this.f960b = obj2;
        this.f961c = obj3;
        this.f962d = obj;
    }

    public j(C0402y0 y0Var, C0347e eVar, R1 r12) {
        this.f959a = 2;
        this.f960b = eVar;
        this.f961c = r12;
        Objects.requireNonNull(y0Var);
        this.f962d = y0Var;
    }

    public j(C0402y0 y0Var, C0397w wVar, R1 r12) {
        this.f959a = 3;
        this.f960b = wVar;
        this.f961c = r12;
        Objects.requireNonNull(y0Var);
        this.f962d = y0Var;
    }

    public j(C0402y0 y0Var, C0397w wVar, String str) {
        this.f959a = 4;
        this.f960b = wVar;
        this.f961c = str;
        Objects.requireNonNull(y0Var);
        this.f962d = y0Var;
    }

    public j(C0402y0 y0Var, M1 m12, R1 r12) {
        this.f959a = 5;
        this.f960b = m12;
        this.f961c = r12;
        Objects.requireNonNull(y0Var);
        this.f962d = y0Var;
    }

    public j(C0376n1 n1Var, AtomicReference atomicReference, R1 r12) {
        this.f959a = 7;
        this.f960b = atomicReference;
        this.f961c = r12;
        Objects.requireNonNull(n1Var);
        this.f962d = n1Var;
    }

    public j(BroadcastReceiver.PendingResult pendingResult, Context context, Intent intent) {
        this.f959a = 11;
        this.f961c = intent;
        this.f960b = context;
        this.f962d = pendingResult;
    }
}
