package T0;

import S0.f;
import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.k;

public class i implements f {

    /* renamed from: a  reason: collision with root package name */
    public final SQLiteProgram f5447a;

    public i(SQLiteProgram sQLiteProgram) {
        k.f(sQLiteProgram, "delegate");
        this.f5447a = sQLiteProgram;
    }

    public final void B(byte[] bArr, int i6) {
        k.f(bArr, "value");
        this.f5447a.bindBlob(i6, bArr);
    }

    public final void close() {
        this.f5447a.close();
    }

    public final void g(int i6, String str) {
        k.f(str, "value");
        this.f5447a.bindString(i6, str);
    }

    public final void i(int i6) {
        this.f5447a.bindNull(i6);
    }

    public final void j(int i6, double d9) {
        this.f5447a.bindDouble(i6, d9);
    }

    public final void l(int i6, long j) {
        this.f5447a.bindLong(i6, j);
    }
}
