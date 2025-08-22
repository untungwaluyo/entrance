package w2;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import m2.C1409d;
import p2.i;
import z2.C1907a;

public final /* synthetic */ class e implements f {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f23893a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i f23894b;

    public /* synthetic */ e(long j, i iVar) {
        this.f23893a = j;
        this.f23894b = iVar;
    }

    public final Object apply(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.f23893a));
        i iVar = this.f23894b;
        String str = iVar.f22165a;
        C1409d dVar = iVar.f22167c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(C1907a.a(dVar))}) < 1) {
            contentValues.put("backend_name", iVar.f22165a);
            contentValues.put("priority", Integer.valueOf(C1907a.a(dVar)));
            sQLiteDatabase.insert("transport_contexts", (String) null, contentValues);
        }
        return null;
    }
}
