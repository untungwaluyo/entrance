package e4;

import B4.a;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import k4.C1348l0;
import p2.i;
import s2.C1715c;
import v2.C1793h;
import w2.e;
import w2.f;
import w2.h;
import x2.b;

/* renamed from: e4.a  reason: case insensitive filesystem */
public final /* synthetic */ class C0869a implements a, b, f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f15866a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f15867b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f15868c;

    public /* synthetic */ C0869a(long j, Object obj, Object obj2) {
        this.f15867b = obj;
        this.f15868c = obj2;
        this.f15866a = j;
    }

    public Object E() {
        C1793h hVar = (C1793h) this.f15867b;
        h hVar2 = (h) hVar.f23650c;
        hVar2.getClass();
        hVar2.d(new e(hVar.f23654g.b() + this.f15866a, (i) this.f15868c));
        return null;
    }

    /* JADX INFO: finally extract failed */
    public Object apply(Object obj) {
        boolean z9;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i6 = ((C1715c) this.f15868c).f23205a;
        String num = Integer.toString(i6);
        String str = (String) this.f15867b;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, num});
        try {
            if (rawQuery.getCount() > 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            rawQuery.close();
            long j = this.f15866a;
            if (!z9) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("log_source", str);
                contentValues.put("reason", Integer.valueOf(i6));
                contentValues.put("events_dropped_count", Long.valueOf(j));
                sQLiteDatabase.insert("log_event_dropped", (String) null, contentValues);
            } else {
                sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i6)});
            }
            return null;
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
    }

    public void f(B4.b bVar) {
        C0870b bVar2 = (C0870b) bVar.get();
        bVar2.getClass();
        Log.isLoggable("FirebaseCrashlytics", 2);
        bVar2.f15870a.a(new C0869a((String) this.f15867b, this.f15866a, (C1348l0) this.f15868c));
    }

    public /* synthetic */ C0869a(String str, long j, C1348l0 l0Var) {
        this.f15867b = str;
        this.f15866a = j;
        this.f15868c = l0Var;
    }
}
