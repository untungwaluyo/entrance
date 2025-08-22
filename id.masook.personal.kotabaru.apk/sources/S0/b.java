package S0;

import T0.c;
import android.database.sqlite.SQLiteDatabase;
import java.io.File;
import kotlin.jvm.internal.k;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public final int f5257a;

    public /* synthetic */ b(int i6) {
        this.f5257a = i6;
    }

    public static void a(String str) {
        int i6;
        boolean z9;
        if (!str.equalsIgnoreCase(":memory:")) {
            int length = str.length() - 1;
            int i9 = 0;
            boolean z10 = false;
            while (i9 <= length) {
                if (!z10) {
                    i6 = i9;
                } else {
                    i6 = length;
                }
                if (k.i(str.charAt(i6), 32) <= 0) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (!z10) {
                    if (!z9) {
                        z10 = true;
                    } else {
                        i9++;
                    }
                } else if (!z9) {
                    break;
                } else {
                    length--;
                }
            }
            if (str.subSequence(i9, length + 1).toString().length() != 0) {
                try {
                    SQLiteDatabase.deleteDatabase(new File(str));
                } catch (Exception unused) {
                }
            }
        }
    }

    public abstract int b();

    public abstract int c();

    public abstract int d();

    public abstract int e();

    public abstract int f();

    public abstract void h(c cVar);

    public abstract void i(c cVar, int i6, int i9);

    public abstract void j(c cVar);

    public abstract void k(c cVar, int i6, int i9);

    public void g(c cVar) {
    }
}
