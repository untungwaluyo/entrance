package T0;

import S0.h;
import android.database.sqlite.SQLiteStatement;

public final class j extends i implements h {

    /* renamed from: b  reason: collision with root package name */
    public final SQLiteStatement f5448b;

    public j(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.f5448b = sQLiteStatement;
    }

    public final void E() {
        this.f5448b.execute();
    }

    public final int M() {
        return this.f5448b.executeUpdateDelete();
    }

    public final long j0() {
        return this.f5448b.executeInsert();
    }
}
