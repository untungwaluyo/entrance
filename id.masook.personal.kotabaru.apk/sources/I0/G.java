package I0;

import H0.J;
import H7.g;
import I7.n;
import I7.s;
import K0.C0116b;
import K0.h;
import R0.b;
import S0.a;
import S0.c;
import S0.d;
import S0.e;
import android.content.Context;
import android.support.v4.media.session.i;
import com.google.android.gms.internal.measurement.A1;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.k;
import y1.C1867d;

public final class G {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2166a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f2167b;

    /* renamed from: c  reason: collision with root package name */
    public final C0044a f2168c;

    /* renamed from: d  reason: collision with root package name */
    public final J f2169d;

    /* renamed from: e  reason: collision with root package name */
    public final List f2170e;

    /* renamed from: f  reason: collision with root package name */
    public final C0116b f2171f;

    /* renamed from: g  reason: collision with root package name */
    public a f2172g;

    public G(C0044a aVar, J j) {
        h hVar;
        int i6;
        this.f2168c = aVar;
        this.f2169d = j;
        List list = aVar.f2263e;
        this.f2170e = list == null ? s.f2836a : list;
        boolean z9 = true;
        J j5 = aVar.f2265g;
        String str = aVar.f2260b;
        b bVar = aVar.f2277t;
        if (bVar == null) {
            d dVar = aVar.f2261c;
            if (dVar != null) {
                Context context = aVar.f2259a;
                k.f(context, "context");
                this.f2171f = new L0.b(new C1867d(dVar.j(new c(context, str, new E(this, j.f1570a), false, false))));
            } else {
                throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
            }
        } else {
            if (str == null) {
                hVar = new h(new io.sentry.internal.debugmeta.c(this, bVar));
            } else {
                io.sentry.internal.debugmeta.c cVar = new io.sentry.internal.debugmeta.c(this, bVar);
                int ordinal = j5.ordinal();
                if (ordinal == 1) {
                    i6 = 1;
                } else if (ordinal == 2) {
                    i6 = 4;
                } else {
                    throw new IllegalStateException(("Can't get max number of reader for journal mode '" + j5 + '\'').toString());
                }
                int ordinal2 = j5.ordinal();
                if (ordinal2 == 1 || ordinal2 == 2) {
                    hVar = new h(cVar, str, i6);
                } else {
                    throw new IllegalStateException(("Can't get max number of writers for journal mode '" + j5 + '\'').toString());
                }
            }
            this.f2171f = hVar;
        }
        z9 = j5 != J.f2196c ? false : z9;
        e c9 = c();
        if (c9 != null) {
            c9.setWriteAheadLoggingEnabled(z9);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0089, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x008a, code lost:
        android.support.v4.media.session.i.i(r1, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x008d, code lost:
        throw r5;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void a(I0.G r4, R0.a r5) {
        /*
            java.lang.String r0 = "PRAGMA user_version = "
            I0.a r1 = r4.f2168c
            I0.J r1 = r1.f2265g
            I0.J r2 = I0.J.f2196c
            if (r1 != r2) goto L_0x0010
            java.lang.String r1 = "PRAGMA journal_mode = WAL"
            com.google.android.gms.internal.measurement.A1.h(r5, r1)
            goto L_0x0015
        L_0x0010:
            java.lang.String r1 = "PRAGMA journal_mode = TRUNCATE"
            com.google.android.gms.internal.measurement.A1.h(r5, r1)
        L_0x0015:
            I0.a r1 = r4.f2168c
            I0.J r1 = r1.f2265g
            if (r1 != r2) goto L_0x0021
            java.lang.String r1 = "PRAGMA synchronous = NORMAL"
            com.google.android.gms.internal.measurement.A1.h(r5, r1)
            goto L_0x0026
        L_0x0021:
            java.lang.String r1 = "PRAGMA synchronous = FULL"
            com.google.android.gms.internal.measurement.A1.h(r5, r1)
        L_0x0026:
            b(r5)
            java.lang.String r1 = "PRAGMA user_version"
            R0.c r1 = r5.C(r1)
            r1.e0()     // Catch:{ all -> 0x0087 }
            r2 = 0
            long r2 = r1.getLong(r2)     // Catch:{ all -> 0x0087 }
            int r3 = (int) r2
            r2 = 0
            android.support.v4.media.session.i.i(r1, r2)
            H0.J r1 = r4.f2169d
            int r2 = r1.f1570a
            if (r3 == r2) goto L_0x0083
            java.lang.String r2 = "BEGIN EXCLUSIVE TRANSACTION"
            com.google.android.gms.internal.measurement.A1.h(r5, r2)
            int r1 = r1.f1570a
            if (r3 != 0) goto L_0x0051
            r4.d(r5)     // Catch:{ all -> 0x004f }
            goto L_0x0054
        L_0x004f:
            r0 = move-exception
            goto L_0x0066
        L_0x0051:
            r4.e(r5, r3, r1)     // Catch:{ all -> 0x004f }
        L_0x0054:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x004f }
            r2.<init>(r0)     // Catch:{ all -> 0x004f }
            r2.append(r1)     // Catch:{ all -> 0x004f }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x004f }
            com.google.android.gms.internal.measurement.A1.h(r5, r0)     // Catch:{ all -> 0x004f }
            H7.r r0 = H7.r.f2055a     // Catch:{ all -> 0x004f }
            goto L_0x006a
        L_0x0066:
            H7.h r0 = com.bumptech.glide.c.f(r0)
        L_0x006a:
            boolean r1 = r0 instanceof H7.h
            if (r1 != 0) goto L_0x0076
            r1 = r0
            H7.r r1 = (H7.r) r1
            java.lang.String r1 = "END TRANSACTION"
            com.google.android.gms.internal.measurement.A1.h(r5, r1)
        L_0x0076:
            java.lang.Throwable r0 = H7.i.a(r0)
            if (r0 != 0) goto L_0x007d
            goto L_0x0083
        L_0x007d:
            java.lang.String r4 = "ROLLBACK TRANSACTION"
            com.google.android.gms.internal.measurement.A1.h(r5, r4)
            throw r0
        L_0x0083:
            r4.f(r5)
            return
        L_0x0087:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x0089 }
        L_0x0089:
            r5 = move-exception
            android.support.v4.media.session.i.i(r1, r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.G.a(I0.G, R0.a):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0021, code lost:
        android.support.v4.media.session.i.i(r0, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0024, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0020, code lost:
        r1 = move-exception;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(R0.a r5) {
        /*
            java.lang.String r0 = "PRAGMA busy_timeout"
            R0.c r0 = r5.C(r0)
            r0.e0()     // Catch:{ all -> 0x001e }
            r1 = 0
            long r1 = r0.getLong(r1)     // Catch:{ all -> 0x001e }
            r3 = 0
            android.support.v4.media.session.i.i(r0, r3)
            r3 = 3000(0xbb8, double:1.482E-320)
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L_0x001d
            java.lang.String r0 = "PRAGMA busy_timeout = 3000"
            com.google.android.gms.internal.measurement.A1.h(r5, r0)
        L_0x001d:
            return
        L_0x001e:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x0020 }
        L_0x0020:
            r1 = move-exception
            android.support.v4.media.session.i.i(r0, r5)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.G.b(R0.a):void");
    }

    public final e c() {
        L0.b bVar;
        C1867d dVar;
        C0116b bVar2 = this.f2171f;
        if (bVar2 instanceof L0.b) {
            bVar = (L0.b) bVar2;
        } else {
            bVar = null;
        }
        if (bVar == null || (dVar = bVar.f3669a) == null) {
            return null;
        }
        return (e) dVar.f24375b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0097, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0098, code lost:
        android.support.v4.media.session.i.i(r0, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x009b, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d(R0.a r8) {
        /*
            r7 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.k.f(r8, r0)
            java.lang.String r0 = "SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'"
            R0.c r0 = r8.C(r0)
            boolean r1 = r0.e0()     // Catch:{ all -> 0x001e }
            r2 = 0
            if (r1 == 0) goto L_0x0021
            long r3 = r0.getLong(r2)     // Catch:{ all -> 0x001e }
            r5 = 0
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L_0x0021
            r2 = 1
            goto L_0x0021
        L_0x001e:
            r8 = move-exception
            goto L_0x0096
        L_0x0021:
            r1 = 0
            android.support.v4.media.session.i.i(r0, r1)
            H0.J r0 = r7.f2169d
            r0.a(r8)
            if (r2 != 0) goto L_0x004f
            B2.a r1 = r0.w(r8)
            boolean r2 = r1.f395b
            if (r2 == 0) goto L_0x0035
            goto L_0x004f
        L_0x0035:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Pre-packaged database has an invalid schema: "
            r0.<init>(r2)
            java.lang.String r1 = r1.f396c
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        L_0x004f:
            java.lang.String r1 = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"
            com.google.android.gms.internal.measurement.A1.h(r8, r1)
            java.lang.Object r1 = r0.f1571b
            java.lang.String r1 = (java.lang.String) r1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '"
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = "')"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            com.google.android.gms.internal.measurement.A1.h(r8, r1)
            r0.s(r8)
            java.util.List r0 = r7.f2170e
            java.util.Iterator r0 = r0.iterator()
        L_0x0077:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0095
            java.lang.Object r1 = r0.next()
            I0.F r1 = (I0.F) r1
            r1.getClass()
            boolean r1 = r8 instanceof L0.a
            if (r1 == 0) goto L_0x0077
            r1 = r8
            L0.a r1 = (L0.a) r1
            java.lang.String r2 = "db"
            S0.a r1 = r1.f3668a
            kotlin.jvm.internal.k.f(r1, r2)
            goto L_0x0077
        L_0x0095:
            return
        L_0x0096:
            throw r8     // Catch:{ all -> 0x0097 }
        L_0x0097:
            r1 = move-exception
            android.support.v4.media.session.i.i(r0, r8)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.G.d(R0.a):void");
    }

    public final void e(R0.a aVar, int i6, int i9) {
        k.f(aVar, "connection");
        C0044a aVar2 = this.f2168c;
        List<M0.a> k2 = K5.e.k(aVar2.f2262d, i6, i9);
        J j = this.f2169d;
        if (k2 != null) {
            j.v(aVar);
            for (M0.a aVar3 : k2) {
                aVar3.getClass();
                if (aVar instanceof L0.a) {
                    aVar3.a(((L0.a) aVar).f3668a);
                } else {
                    throw new Error("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
                }
            }
            B2.a w7 = j.w(aVar);
            if (w7.f395b) {
                j.u(aVar);
                A1.h(aVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                A1.h(aVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) j.f1571b) + "')");
                return;
            }
            throw new IllegalStateException(("Migration didn't properly handle: " + w7.f396c).toString());
        } else if (!K5.e.s(aVar2, i6, i9)) {
            if (aVar2.f2276s) {
                R0.c C2 = aVar.C("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
                try {
                    J7.c g5 = V3.b.g();
                    while (C2.e0()) {
                        String m4 = C2.m(0);
                        if (!d8.s.A(m4, "sqlite_", false)) {
                            if (!m4.equals("android_metadata")) {
                                g5.add(new g(m4, Boolean.valueOf(k.a(C2.m(1), "view"))));
                            }
                        }
                    }
                    J7.c c9 = V3.b.c(g5);
                    i.i(C2, (Throwable) null);
                    ListIterator listIterator = c9.listIterator(0);
                    while (true) {
                        J7.a aVar4 = (J7.a) listIterator;
                        if (!aVar4.hasNext()) {
                            break;
                        }
                        g gVar = (g) aVar4.next();
                        String str = (String) gVar.f2047a;
                        if (((Boolean) gVar.f2048b).booleanValue()) {
                            A1.h(aVar, "DROP VIEW IF EXISTS " + str);
                        } else {
                            A1.h(aVar, "DROP TABLE IF EXISTS " + str);
                        }
                    }
                } catch (Throwable th) {
                    i.i(C2, th);
                    throw th;
                }
            } else {
                j.c(aVar);
            }
            for (F f9 : this.f2170e) {
                f9.getClass();
                if (aVar instanceof L0.a) {
                    k.f(((L0.a) aVar).f3668a, "db");
                }
            }
            j.a(aVar);
        } else {
            throw new IllegalStateException(("A migration from " + i6 + " to " + i9 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x007f, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0080, code lost:
        android.support.v4.media.session.i.i(r0, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0083, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0115, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0116, code lost:
        android.support.v4.media.session.i.i(r1, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0119, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f(R0.a r10) {
        /*
            r9 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.k.f(r10, r0)
            java.lang.String r0 = "Pre-packaged database has an invalid schema: "
            java.lang.String r1 = "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'"
            R0.c r1 = r10.C(r1)
            boolean r2 = r1.e0()     // Catch:{ all -> 0x0021 }
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0024
            long r5 = r1.getLong(r4)     // Catch:{ all -> 0x0021 }
            r7 = 0
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 == 0) goto L_0x0024
            r2 = 1
            goto L_0x0025
        L_0x0021:
            r10 = move-exception
            goto L_0x0114
        L_0x0024:
            r2 = 0
        L_0x0025:
            r5 = 0
            android.support.v4.media.session.i.i(r1, r5)
            H0.J r1 = r9.f2169d
            if (r2 == 0) goto L_0x0084
            java.lang.String r0 = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"
            R0.c r0 = r10.C(r0)
            boolean r2 = r0.e0()     // Catch:{ all -> 0x003e }
            if (r2 == 0) goto L_0x0040
            java.lang.String r2 = r0.m(r4)     // Catch:{ all -> 0x003e }
            goto L_0x0041
        L_0x003e:
            r10 = move-exception
            goto L_0x007e
        L_0x0040:
            r2 = r5
        L_0x0041:
            android.support.v4.media.session.i.i(r0, r5)
            java.lang.Object r0 = r1.f1571b
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x00e6
            java.lang.Object r0 = r1.f1572c
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L_0x005a
            goto L_0x00e6
        L_0x005a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: "
            r0.<init>(r3)
            java.lang.Object r1 = r1.f1571b
            java.lang.String r1 = (java.lang.String) r1
            r0.append(r1)
            java.lang.String r1 = ", found: "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r10.<init>(r0)
            throw r10
        L_0x007e:
            throw r10     // Catch:{ all -> 0x007f }
        L_0x007f:
            r1 = move-exception
            android.support.v4.media.session.i.i(r0, r10)
            throw r1
        L_0x0084:
            java.lang.String r2 = "BEGIN EXCLUSIVE TRANSACTION"
            com.google.android.gms.internal.measurement.A1.h(r10, r2)
            B2.a r2 = r1.w(r10)     // Catch:{ all -> 0x00b6 }
            boolean r4 = r2.f395b     // Catch:{ all -> 0x00b6 }
            if (r4 == 0) goto L_0x00b8
            r1.u(r10)     // Catch:{ all -> 0x00b6 }
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"
            com.google.android.gms.internal.measurement.A1.h(r10, r0)     // Catch:{ all -> 0x00b6 }
            java.lang.Object r0 = r1.f1571b     // Catch:{ all -> 0x00b6 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ all -> 0x00b6 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b6 }
            java.lang.String r4 = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '"
            r2.<init>(r4)     // Catch:{ all -> 0x00b6 }
            r2.append(r0)     // Catch:{ all -> 0x00b6 }
            java.lang.String r0 = "')"
            r2.append(r0)     // Catch:{ all -> 0x00b6 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x00b6 }
            com.google.android.gms.internal.measurement.A1.h(r10, r0)     // Catch:{ all -> 0x00b6 }
            H7.r r0 = H7.r.f2055a     // Catch:{ all -> 0x00b6 }
            goto L_0x00d4
        L_0x00b6:
            r0 = move-exception
            goto L_0x00d0
        L_0x00b8:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch:{ all -> 0x00b6 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x00b6 }
            r5.<init>(r0)     // Catch:{ all -> 0x00b6 }
            java.lang.String r0 = r2.f396c     // Catch:{ all -> 0x00b6 }
            r5.append(r0)     // Catch:{ all -> 0x00b6 }
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x00b6 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x00b6 }
            r4.<init>(r0)     // Catch:{ all -> 0x00b6 }
            throw r4     // Catch:{ all -> 0x00b6 }
        L_0x00d0:
            H7.h r0 = com.bumptech.glide.c.f(r0)
        L_0x00d4:
            boolean r2 = r0 instanceof H7.h
            if (r2 != 0) goto L_0x00e0
            r2 = r0
            H7.r r2 = (H7.r) r2
            java.lang.String r2 = "END TRANSACTION"
            com.google.android.gms.internal.measurement.A1.h(r10, r2)
        L_0x00e0:
            java.lang.Throwable r0 = H7.i.a(r0)
            if (r0 != 0) goto L_0x010e
        L_0x00e6:
            r1.t(r10)
            java.util.List r0 = r9.f2170e
            java.util.Iterator r0 = r0.iterator()
        L_0x00ef:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x010b
            java.lang.Object r1 = r0.next()
            I0.F r1 = (I0.F) r1
            r1.getClass()
            boolean r2 = r10 instanceof L0.a
            if (r2 == 0) goto L_0x00ef
            r2 = r10
            L0.a r2 = (L0.a) r2
            S0.a r2 = r2.f3668a
            r1.a(r2)
            goto L_0x00ef
        L_0x010b:
            r9.f2166a = r3
            return
        L_0x010e:
            java.lang.String r1 = "ROLLBACK TRANSACTION"
            com.google.android.gms.internal.measurement.A1.h(r10, r1)
            throw r0
        L_0x0114:
            throw r10     // Catch:{ all -> 0x0115 }
        L_0x0115:
            r0 = move-exception
            android.support.v4.media.session.i.i(r1, r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.G.f(R0.a):void");
    }

    public G(C0044a aVar, H h5) {
        C0044a aVar2 = aVar;
        this.f2168c = aVar2;
        this.f2169d = new J(-1, "", "");
        List list = s.f2836a;
        List list2 = aVar2.f2263e;
        this.f2170e = list2 == null ? list : list2;
        ArrayList f02 = n.f0(new F(new G6.c(this, 4)), list2 != null ? list2 : list);
        Context context = aVar2.f2259a;
        Context context2 = context;
        k.f(context, "context");
        K k2 = aVar2.f2262d;
        k.f(k2, "migrationContainer");
        J j = aVar2.f2265g;
        Executor executor = aVar2.f2266h;
        Executor executor2 = executor;
        k.f(executor, "queryExecutor");
        Executor executor3 = aVar2.f2267i;
        Executor executor4 = executor3;
        k.f(executor3, "transactionExecutor");
        List list3 = aVar2.f2274q;
        List list4 = list3;
        k.f(list3, "typeConverters");
        List list5 = aVar2.f2275r;
        k.f(list5, "autoMigrationSpecs");
        this.f2171f = new L0.b(new C1867d((e) h5.invoke(new C0044a(context2, aVar2.f2260b, aVar2.f2261c, k2, f02, aVar2.f2264f, j, executor2, executor4, aVar2.j, aVar2.f2268k, aVar2.f2269l, aVar2.f2270m, aVar2.f2271n, aVar2.f2272o, aVar2.f2273p, list4, list5, aVar2.f2276s, aVar2.f2277t, aVar2.f2278u))));
        boolean z9 = j == J.f2196c;
        e c9 = c();
        if (c9 != null) {
            c9.setWriteAheadLoggingEnabled(z9);
        }
    }
}
