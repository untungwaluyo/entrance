package v2;

import I4.C0093g;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import p2.i;
import w2.h;
import x2.b;

/* renamed from: v2.g  reason: case insensitive filesystem */
public final /* synthetic */ class C1792g implements b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f23645a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C1793h f23646b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ i f23647c;

    public /* synthetic */ C1792g(C1793h hVar, i iVar, int i6) {
        this.f23645a = i6;
        this.f23646b = hVar;
        this.f23647c = iVar;
    }

    public final Object E() {
        Boolean bool;
        Cursor rawQuery;
        switch (this.f23645a) {
            case 0:
                i iVar = this.f23647c;
                h hVar = (h) this.f23646b.f23650c;
                SQLiteDatabase b9 = hVar.b();
                b9.beginTransaction();
                try {
                    Long c9 = h.c(b9, iVar);
                    if (c9 == null) {
                        bool = Boolean.FALSE;
                    } else {
                        rawQuery = hVar.b().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{c9.toString()});
                        Boolean valueOf = Boolean.valueOf(rawQuery.moveToNext());
                        rawQuery.close();
                        bool = valueOf;
                    }
                    b9.setTransactionSuccessful();
                    b9.endTransaction();
                    return bool;
                } catch (Throwable th) {
                    b9.endTransaction();
                    throw th;
                }
            default:
                h hVar2 = (h) this.f23646b.f23650c;
                hVar2.getClass();
                return (Iterable) hVar2.d(new C0093g((Object) hVar2, (Object) this.f23647c, 19));
        }
    }
}
