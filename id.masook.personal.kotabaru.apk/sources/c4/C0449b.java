package c4;

import K4.c;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p2.i;
import s2.C1715c;
import v2.C1793h;
import w2.e;
import w2.h;
import x2.b;

/* renamed from: c4.b  reason: case insensitive filesystem */
public final /* synthetic */ class C0449b implements C0455h, b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9074a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f9075b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f9076c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f9077d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f9078e;

    public /* synthetic */ C0449b(C0454g gVar, Object obj, long j, TimeUnit timeUnit, int i6) {
        this.f9074a = i6;
        this.f9075b = gVar;
        this.f9078e = obj;
        this.f9076c = j;
        this.f9077d = timeUnit;
    }

    public Object E() {
        Cursor rawQuery;
        C1793h hVar = (C1793h) this.f9075b;
        h hVar2 = (h) hVar.f23650c;
        hVar2.getClass();
        Iterable iterable = (Iterable) this.f9078e;
        if (iterable.iterator().hasNext()) {
            String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + h.p(iterable);
            SQLiteDatabase b9 = hVar2.b();
            b9.beginTransaction();
            try {
                b9.compileStatement(str).execute();
                rawQuery = b9.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", (String[]) null);
                while (rawQuery.moveToNext()) {
                    hVar2.n((long) rawQuery.getInt(0), C1715c.MAX_RETRIES_REACHED, rawQuery.getString(1));
                }
                rawQuery.close();
                b9.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                b9.setTransactionSuccessful();
                b9.endTransaction();
            } catch (Throwable th) {
                b9.endTransaction();
                throw th;
            }
        }
        hVar2.d(new e(hVar.f23654g.b() + this.f9076c, (i) this.f9077d));
        return null;
    }

    public ScheduledFuture a(c cVar) {
        switch (this.f9074a) {
            case 0:
                C0454g gVar = (C0454g) this.f9075b;
                return gVar.f9097b.schedule(new C0452e(gVar, (Runnable) this.f9078e, cVar, 1), this.f9076c, (TimeUnit) this.f9077d);
            default:
                C0454g gVar2 = (C0454g) this.f9075b;
                return gVar2.f9097b.schedule(new C0453f(gVar2, (Callable) this.f9078e, cVar, 0), this.f9076c, (TimeUnit) this.f9077d);
        }
    }

    public /* synthetic */ C0449b(C1793h hVar, Iterable iterable, i iVar, long j) {
        this.f9074a = 2;
        this.f9075b = hVar;
        this.f9078e = iterable;
        this.f9077d = iVar;
        this.f9076c = j;
    }
}
