package T0;

import L8.h;
import S0.b;
import U0.a;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import kotlin.jvm.internal.k;

public final class g extends SQLiteOpenHelper {

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ int f5432h = 0;

    /* renamed from: a  reason: collision with root package name */
    public final Context f5433a;

    /* renamed from: b  reason: collision with root package name */
    public final h f5434b;

    /* renamed from: c  reason: collision with root package name */
    public final b f5435c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f5436d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5437e;

    /* renamed from: f  reason: collision with root package name */
    public final a f5438f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f5439g;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public g(android.content.Context r8, java.lang.String r9, L8.h r10, S0.b r11, boolean r12) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.k.f(r8, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.k.f(r11, r0)
            T0.d r6 = new T0.d
            r6.<init>(r11, r10)
            r4 = 0
            int r5 = r11.f5257a
            r1 = r7
            r2 = r8
            r3 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r7.f5433a = r8
            r7.f5434b = r10
            r7.f5435c = r11
            r7.f5436d = r12
            U0.a r10 = new U0.a
            if (r9 != 0) goto L_0x0031
            java.util.UUID r9 = java.util.UUID.randomUUID()
            java.lang.String r9 = r9.toString()
            java.lang.String r11 = "toString(...)"
            kotlin.jvm.internal.k.e(r9, r11)
        L_0x0031:
            java.io.File r8 = r8.getCacheDir()
            r11 = 0
            r10.<init>(r9, r8, r11)
            r7.f5438f = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.g.<init>(android.content.Context, java.lang.String, L8.h, S0.b, boolean):void");
    }

    public final S0.a a(boolean z9) {
        boolean z10;
        a aVar = this.f5438f;
        try {
            if (this.f5439g || getDatabaseName() == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            aVar.a(z10);
            this.f5437e = false;
            SQLiteDatabase c9 = c(z9);
            if (this.f5437e) {
                close();
                S0.a a3 = a(z9);
                aVar.b();
                return a3;
            }
            c g5 = O2.a.g(this.f5434b, c9);
            aVar.b();
            return g5;
        } catch (Throwable th) {
            aVar.b();
            throw th;
        }
    }

    public final SQLiteDatabase b(boolean z9) {
        if (z9) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            k.c(writableDatabase);
            return writableDatabase;
        }
        SQLiteDatabase readableDatabase = getReadableDatabase();
        k.c(readableDatabase);
        return readableDatabase;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:12|11|13|14|15|16|17) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x002c */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.database.sqlite.SQLiteDatabase c(boolean r6) {
        /*
            r5 = this;
            java.lang.String r0 = r5.getDatabaseName()
            boolean r1 = r5.f5439g
            android.content.Context r2 = r5.f5433a
            if (r0 == 0) goto L_0x0022
            if (r1 != 0) goto L_0x0022
            java.io.File r1 = r2.getDatabasePath(r0)
            java.io.File r1 = r1.getParentFile()
            if (r1 == 0) goto L_0x0022
            r1.mkdirs()
            boolean r3 = r1.isDirectory()
            if (r3 != 0) goto L_0x0022
            r1.toString()
        L_0x0022:
            android.database.sqlite.SQLiteDatabase r6 = r5.b(r6)     // Catch:{ all -> 0x0027 }
            return r6
        L_0x0027:
            r3 = 500(0x1f4, double:2.47E-321)
            java.lang.Thread.sleep(r3)     // Catch:{ InterruptedException -> 0x002c }
        L_0x002c:
            android.database.sqlite.SQLiteDatabase r6 = r5.b(r6)     // Catch:{ all -> 0x0031 }
            return r6
        L_0x0031:
            r1 = move-exception
            boolean r3 = r1 instanceof T0.e
            if (r3 == 0) goto L_0x005b
            T0.e r1 = (T0.e) r1
            T0.f r3 = r1.f5424a
            int r3 = r3.ordinal()
            java.lang.Throwable r1 = r1.f5425b
            if (r3 == 0) goto L_0x005a
            r4 = 1
            if (r3 == r4) goto L_0x005a
            r4 = 2
            if (r3 == r4) goto L_0x005a
            r4 = 3
            if (r3 == r4) goto L_0x005a
            r4 = 4
            if (r3 != r4) goto L_0x0054
            boolean r3 = r1 instanceof android.database.sqlite.SQLiteException
            if (r3 == 0) goto L_0x0053
            goto L_0x005b
        L_0x0053:
            throw r1
        L_0x0054:
            A1.a r6 = new A1.a
            r6.<init>()
            throw r6
        L_0x005a:
            throw r1
        L_0x005b:
            boolean r3 = r1 instanceof android.database.sqlite.SQLiteException
            if (r3 == 0) goto L_0x0071
            if (r0 == 0) goto L_0x0071
            boolean r3 = r5.f5436d
            if (r3 == 0) goto L_0x0071
            r2.deleteDatabase(r0)
            android.database.sqlite.SQLiteDatabase r6 = r5.b(r6)     // Catch:{ e -> 0x006d }
            return r6
        L_0x006d:
            r6 = move-exception
            java.lang.Throwable r6 = r6.f5425b
            throw r6
        L_0x0071:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.g.c(boolean):android.database.sqlite.SQLiteDatabase");
    }

    public final void close() {
        a aVar = this.f5438f;
        try {
            aVar.a(aVar.f5518a);
            super.close();
            this.f5434b.f3856b = null;
            this.f5439g = false;
        } finally {
            aVar.b();
        }
    }

    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        k.f(sQLiteDatabase, "db");
        boolean z9 = this.f5437e;
        b bVar = this.f5435c;
        if (!z9 && bVar.f5257a != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            bVar.g(O2.a.g(this.f5434b, sQLiteDatabase));
        } catch (Throwable th) {
            throw new e(f.f5426a, th);
        }
    }

    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        k.f(sQLiteDatabase, "sqLiteDatabase");
        try {
            this.f5435c.h(O2.a.g(this.f5434b, sQLiteDatabase));
        } catch (Throwable th) {
            throw new e(f.f5427b, th);
        }
    }

    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i6, int i9) {
        k.f(sQLiteDatabase, "db");
        this.f5437e = true;
        try {
            this.f5435c.i(O2.a.g(this.f5434b, sQLiteDatabase), i6, i9);
        } catch (Throwable th) {
            throw new e(f.f5429d, th);
        }
    }

    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        k.f(sQLiteDatabase, "db");
        if (!this.f5437e) {
            try {
                this.f5435c.j(O2.a.g(this.f5434b, sQLiteDatabase));
            } catch (Throwable th) {
                throw new e(f.f5430e, th);
            }
        }
        this.f5439g = true;
    }

    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i6, int i9) {
        k.f(sQLiteDatabase, "sqLiteDatabase");
        this.f5437e = true;
        try {
            this.f5435c.k(O2.a.g(this.f5434b, sQLiteDatabase), i6, i9);
        } catch (Throwable th) {
            throw new e(f.f5428c, th);
        }
    }
}
