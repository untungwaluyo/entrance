package w2;

import G7.a;
import I4.p;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import e4.C0869a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import m2.C1408c;
import p2.i;
import s2.C1715c;
import x2.b;
import x2.c;
import y2.C1869a;
import z2.C1907a;

public final class h implements d, c, c {

    /* renamed from: f  reason: collision with root package name */
    public static final C1408c f23897f = new C1408c("proto");

    /* renamed from: a  reason: collision with root package name */
    public final j f23898a;

    /* renamed from: b  reason: collision with root package name */
    public final C1869a f23899b;

    /* renamed from: c  reason: collision with root package name */
    public final C1869a f23900c;

    /* renamed from: d  reason: collision with root package name */
    public final C1825a f23901d;

    /* renamed from: e  reason: collision with root package name */
    public final a f23902e;

    public h(C1869a aVar, C1869a aVar2, C1825a aVar3, j jVar, a aVar4) {
        this.f23898a = jVar;
        this.f23899b = aVar;
        this.f23900c = aVar2;
        this.f23901d = aVar3;
        this.f23902e = aVar4;
    }

    public static Long c(SQLiteDatabase sQLiteDatabase, i iVar) {
        Long l5;
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(new String[]{iVar.f22165a, String.valueOf(C1907a.a(iVar.f22167c))}));
        byte[] bArr = iVar.f22166b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), (String) null, (String) null, (String) null);
        try {
            if (!query.moveToNext()) {
                l5 = null;
            } else {
                l5 = Long.valueOf(query.getLong(0));
            }
            return l5;
        } finally {
            query.close();
        }
    }

    public static String p(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((b) it.next()).f23890a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object r(Cursor cursor, f fVar) {
        try {
            return fVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase b() {
        j jVar = this.f23898a;
        Objects.requireNonNull(jVar);
        C1869a aVar = this.f23900c;
        long b9 = aVar.b();
        while (true) {
            try {
                return jVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e9) {
                if (aVar.b() < ((long) this.f23901d.f23887c) + b9) {
                    SystemClock.sleep(50);
                } else {
                    throw new RuntimeException("Timed out while trying to open db.", e9);
                }
            }
        }
    }

    public final void close() {
        this.f23898a.close();
    }

    public final Object d(f fVar) {
        SQLiteDatabase b9 = b();
        b9.beginTransaction();
        try {
            Object apply = fVar.apply(b9);
            b9.setTransactionSuccessful();
            return apply;
        } finally {
            b9.endTransaction();
        }
    }

    public final ArrayList e(SQLiteDatabase sQLiteDatabase, i iVar, int i6) {
        ArrayList arrayList = new ArrayList();
        Long c9 = c(sQLiteDatabase, iVar);
        if (c9 == null) {
            return arrayList;
        }
        r(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{c9.toString()}, (String) null, (String) null, (String) null, String.valueOf(i6)), new p(this, arrayList, iVar, 8));
        return arrayList;
    }

    public final void n(long j, C1715c cVar, String str) {
        d(new C0869a(j, (Object) str, (Object) cVar));
    }

    public final Object o(b bVar) {
        SQLiteDatabase b9 = b();
        C1869a aVar = this.f23900c;
        long b10 = aVar.b();
        while (true) {
            try {
                b9.beginTransaction();
                try {
                    Object E9 = bVar.E();
                    b9.setTransactionSuccessful();
                    return E9;
                } finally {
                    b9.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e9) {
                if (aVar.b() < ((long) this.f23901d.f23887c) + b10) {
                    SystemClock.sleep(50);
                } else {
                    throw new RuntimeException("Timed out while trying to acquire the lock.", e9);
                }
            }
        }
    }
}
