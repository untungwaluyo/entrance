package I0;

import H7.g;
import K5.e;
import M0.a;
import S0.b;
import T0.c;
import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.gms.internal.measurement.C0540e2;
import d8.s;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.k;
import w.C1807a;
import y1.C1867d;

public final class P extends b {

    /* renamed from: b  reason: collision with root package name */
    public C0044a f2223b;

    /* renamed from: c  reason: collision with root package name */
    public final List f2224c;

    /* renamed from: d  reason: collision with root package name */
    public final C1867d f2225d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public P(C0044a aVar, C1867d dVar) {
        super(23);
        k.f(aVar, "configuration");
        this.f2224c = aVar.f2263e;
        this.f2223b = aVar;
        this.f2225d = dVar;
    }

    public final void g(c cVar) {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0073, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0074, code lost:
        w.C1807a.d(r0, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0077, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h(T0.c r4) {
        /*
            r3 = this;
            y1.d r0 = new y1.d
            java.lang.String r1 = "SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'"
            r2 = 13
            r0.<init>(r1, r2)
            android.database.Cursor r0 = r4.o0(r0)
            boolean r1 = r0.moveToFirst()     // Catch:{ all -> 0x001c }
            r2 = 0
            if (r1 == 0) goto L_0x001e
            int r1 = r0.getInt(r2)     // Catch:{ all -> 0x001c }
            if (r1 != 0) goto L_0x001e
            r2 = 1
            goto L_0x001e
        L_0x001c:
            r4 = move-exception
            goto L_0x0072
        L_0x001e:
            r1 = 0
            w.C1807a.d(r0, r1)
            y1.d r0 = r3.f2225d
            y1.C1867d.r(r4)
            if (r2 != 0) goto L_0x0048
            B2.a r1 = y1.C1867d.C(r4)
            boolean r2 = r1.f395b
            if (r2 == 0) goto L_0x0032
            goto L_0x0048
        L_0x0032:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Pre-packaged database has an invalid schema: "
            r0.<init>(r2)
            java.lang.String r1 = r1.f396c
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.<init>(r0)
            throw r4
        L_0x0048:
            java.lang.String r1 = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"
            r4.K(r1)
            java.lang.String r1 = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')"
            r4.K(r1)
            java.lang.Object r4 = r0.f24375b
            androidx.work.impl.WorkDatabase_Impl r4 = (androidx.work.impl.WorkDatabase_Impl) r4
            r4.getClass()
            java.util.List r4 = r3.f2224c
            if (r4 == 0) goto L_0x0071
            java.util.Iterator r4 = r4.iterator()
        L_0x0061:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L_0x0071
            java.lang.Object r0 = r4.next()
            I0.F r0 = (I0.F) r0
            r0.getClass()
            goto L_0x0061
        L_0x0071:
            return
        L_0x0072:
            throw r4     // Catch:{ all -> 0x0073 }
        L_0x0073:
            r1 = move-exception
            w.C1807a.d(r0, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.P.h(T0.c):void");
    }

    public final void i(c cVar, int i6, int i9) {
        k(cVar, i6, i9);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0064, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0065, code lost:
        w.C1807a.d(r1, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0068, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00c1, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00c2, code lost:
        w.C1807a.d(r0, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00c5, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(T0.c r7) {
        /*
            r6 = this;
            y1.d r0 = new y1.d
            java.lang.String r1 = "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'"
            r2 = 13
            r0.<init>(r1, r2)
            android.database.Cursor r0 = r7.o0(r0)
            boolean r1 = r0.moveToFirst()     // Catch:{ all -> 0x001c }
            r2 = 0
            if (r1 == 0) goto L_0x001f
            int r1 = r0.getInt(r2)     // Catch:{ all -> 0x001c }
            if (r1 == 0) goto L_0x001f
            r1 = 1
            goto L_0x0020
        L_0x001c:
            r7 = move-exception
            goto L_0x00c0
        L_0x001f:
            r1 = 0
        L_0x0020:
            r3 = 0
            w.C1807a.d(r0, r3)
            y1.d r0 = r6.f2225d
            if (r1 == 0) goto L_0x0069
            y1.d r1 = new y1.d
            java.lang.String r4 = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"
            r5 = 13
            r1.<init>(r4, r5)
            android.database.Cursor r1 = r7.o0(r1)
            boolean r4 = r1.moveToFirst()     // Catch:{ all -> 0x0040 }
            if (r4 == 0) goto L_0x0042
            java.lang.String r2 = r1.getString(r2)     // Catch:{ all -> 0x0040 }
            goto L_0x0043
        L_0x0040:
            r7 = move-exception
            goto L_0x0063
        L_0x0042:
            r2 = r3
        L_0x0043:
            w.C1807a.d(r1, r3)
            java.lang.String r1 = "86254750241babac4b8d52996a675549"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x007b
            java.lang.String r1 = "1cbd3130fa23b59692c061c594c16cc0"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x0057
            goto L_0x007b
        L_0x0057:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: 86254750241babac4b8d52996a675549, found: "
            java.lang.String r0 = A1.c.j(r0, r2)
            r7.<init>(r0)
            throw r7
        L_0x0063:
            throw r7     // Catch:{ all -> 0x0064 }
        L_0x0064:
            r0 = move-exception
            w.C1807a.d(r1, r7)
            throw r0
        L_0x0069:
            B2.a r1 = y1.C1867d.C(r7)
            boolean r2 = r1.f395b
            if (r2 == 0) goto L_0x00aa
            java.lang.String r1 = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"
            r7.K(r1)
            java.lang.String r1 = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')"
            r7.K(r1)
        L_0x007b:
            java.lang.Object r0 = r0.f24375b
            androidx.work.impl.WorkDatabase_Impl r0 = (androidx.work.impl.WorkDatabase_Impl) r0
            r0.getClass()
            java.lang.String r1 = "PRAGMA foreign_keys = ON"
            r7.K(r1)
            L0.a r1 = new L0.a
            r1.<init>(r7)
            r0.q(r1)
            java.util.List r0 = r6.f2224c
            if (r0 == 0) goto L_0x00a7
            java.util.Iterator r0 = r0.iterator()
        L_0x0097:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x00a7
            java.lang.Object r1 = r0.next()
            I0.F r1 = (I0.F) r1
            r1.a(r7)
            goto L_0x0097
        L_0x00a7:
            r6.f2223b = r3
            return
        L_0x00aa:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Pre-packaged database has an invalid schema: "
            r0.<init>(r2)
            java.lang.String r1 = r1.f396c
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        L_0x00c0:
            throw r7     // Catch:{ all -> 0x00c1 }
        L_0x00c1:
            r1 = move-exception
            w.C1807a.d(r0, r7)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.P.j(T0.c):void");
    }

    public final void k(c cVar, int i6, int i9) {
        C0044a aVar = this.f2223b;
        C1867d dVar = this.f2225d;
        if (aVar != null) {
            K k2 = aVar.f2262d;
            k2.getClass();
            List<a> k5 = e.k(k2, i6, i9);
            if (k5 != null) {
                C0540e2.l(new L0.a(cVar));
                for (a aVar2 : k5) {
                    aVar2.getClass();
                    aVar2.a(cVar);
                }
                B2.a C2 = C1867d.C(cVar);
                if (C2.f395b) {
                    cVar.K("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    cVar.K("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
                    return;
                }
                throw new IllegalStateException("Migration didn't properly handle: " + C2.f396c);
            }
        }
        C0044a aVar3 = this.f2223b;
        if (aVar3 == null || e.s(aVar3, i6, i9)) {
            throw new IllegalStateException("A migration from " + i6 + " to " + i9 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        if (aVar3.f2276s) {
            Cursor o02 = cVar.o0(new C1867d("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'", 13));
            try {
                J7.c g5 = V3.b.g();
                while (o02.moveToNext()) {
                    String string = o02.getString(0);
                    k.c(string);
                    if (!s.A(string, "sqlite_", false)) {
                        if (!string.equals("android_metadata")) {
                            g5.add(new g(string, Boolean.valueOf(k.a(o02.getString(1), "view"))));
                        }
                    }
                }
                J7.c c9 = V3.b.c(g5);
                C1807a.d(o02, (Throwable) null);
                ListIterator listIterator = c9.listIterator(0);
                while (true) {
                    J7.a aVar4 = (J7.a) listIterator;
                    if (!aVar4.hasNext()) {
                        break;
                    }
                    g gVar = (g) aVar4.next();
                    String str = (String) gVar.f2047a;
                    if (((Boolean) gVar.f2048b).booleanValue()) {
                        cVar.K("DROP VIEW IF EXISTS " + str);
                    } else {
                        cVar.K("DROP TABLE IF EXISTS " + str);
                    }
                }
            } catch (Throwable th) {
                C1807a.d(o02, th);
                throw th;
            }
        } else {
            cVar.K("DROP TABLE IF EXISTS `Dependency`");
            cVar.K("DROP TABLE IF EXISTS `WorkSpec`");
            cVar.K("DROP TABLE IF EXISTS `WorkTag`");
            cVar.K("DROP TABLE IF EXISTS `SystemIdInfo`");
            cVar.K("DROP TABLE IF EXISTS `WorkName`");
            cVar.K("DROP TABLE IF EXISTS `WorkProgress`");
            cVar.K("DROP TABLE IF EXISTS `Preference`");
            ((WorkDatabase_Impl) dVar.f24375b).getClass();
        }
        List<F> list = this.f2224c;
        if (list != null) {
            for (F f9 : list) {
                f9.getClass();
            }
        }
        C1867d.r(cVar);
    }
}
