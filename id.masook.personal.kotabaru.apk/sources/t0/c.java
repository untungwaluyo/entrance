package T0;

import I0.b0;
import S0.a;
import S0.g;
import S0.h;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.text.TextUtils;
import c1.K;
import java.lang.reflect.Method;
import kotlin.jvm.internal.k;

public final class c implements a {

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f5417b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: c  reason: collision with root package name */
    public static final String[] f5418c = new String[0];

    /* renamed from: d  reason: collision with root package name */
    public static final Object f5419d = K.q(new b0(1));

    /* renamed from: e  reason: collision with root package name */
    public static final Object f5420e = K.q(new b0(2));

    /* renamed from: a  reason: collision with root package name */
    public final SQLiteDatabase f5421a;

    public c(SQLiteDatabase sQLiteDatabase) {
        this.f5421a = sQLiteDatabase;
    }

    public final void H() {
        this.f5421a.endTransaction();
    }

    public final void I() {
        this.f5421a.beginTransaction();
    }

    public final void K(String str) {
        k.f(str, "sql");
        this.f5421a.execSQL(str);
    }

    public final h N(String str) {
        k.f(str, "sql");
        SQLiteStatement compileStatement = this.f5421a.compileStatement(str);
        k.e(compileStatement, "compileStatement(...)");
        return new j(compileStatement);
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [H7.d, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v2, types: [H7.d, java.lang.Object] */
    public final void Q() {
        ? r22 = f5420e;
        if (((Method) r22.getValue()) != null) {
            ? r32 = f5419d;
            if (((Method) r32.getValue()) != null) {
                Method method = (Method) r22.getValue();
                k.c(method);
                Method method2 = (Method) r32.getValue();
                k.c(method2);
                Object invoke = method2.invoke(this.f5421a, new Object[0]);
                if (invoke != null) {
                    method.invoke(invoke, new Object[]{0, null, 0, null});
                    return;
                }
                throw new IllegalStateException("Required value was null.");
            }
        }
        I();
    }

    public final boolean T() {
        return this.f5421a.inTransaction();
    }

    public final boolean Y() {
        return this.f5421a.isWriteAheadLoggingEnabled();
    }

    public final void a0(Object[] objArr) {
        this.f5421a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    public final void b0() {
        this.f5421a.setTransactionSuccessful();
    }

    public final void close() {
        this.f5421a.close();
    }

    public final void d0() {
        this.f5421a.beginTransactionNonExclusive();
    }

    public final int g0(ContentValues contentValues, Object[] objArr) {
        long j;
        String str;
        if (contentValues.size() != 0) {
            int size = contentValues.size();
            int length = objArr.length + size;
            Object[] objArr2 = new Object[length];
            StringBuilder sb = new StringBuilder("UPDATE ");
            sb.append(f5417b[3]);
            sb.append("WorkSpec SET ");
            int i6 = 0;
            for (String next : contentValues.keySet()) {
                if (i6 > 0) {
                    str = ",";
                } else {
                    str = "";
                }
                sb.append(str);
                sb.append(next);
                objArr2[i6] = contentValues.get(next);
                sb.append("=?");
                i6++;
            }
            for (int i9 = size; i9 < length; i9++) {
                objArr2[i9] = objArr[i9 - size];
            }
            if (!TextUtils.isEmpty("last_enqueue_time = 0 AND interval_duration <> 0 ")) {
                sb.append(" WHERE last_enqueue_time = 0 AND interval_duration <> 0 ");
            }
            h N9 = N(sb.toString());
            int length2 = objArr2.length;
            int i10 = 0;
            while (i10 < length2) {
                Object obj = objArr2[i10];
                i10++;
                if (obj == null) {
                    N9.i(i10);
                } else if (obj instanceof byte[]) {
                    N9.B((byte[]) obj, i10);
                } else if (obj instanceof Float) {
                    N9.j(i10, (double) ((Number) obj).floatValue());
                } else if (obj instanceof Double) {
                    N9.j(i10, ((Number) obj).doubleValue());
                } else if (obj instanceof Long) {
                    N9.l(i10, ((Number) obj).longValue());
                } else if (obj instanceof Integer) {
                    N9.l(i10, (long) ((Number) obj).intValue());
                } else if (obj instanceof Short) {
                    N9.l(i10, (long) ((Number) obj).shortValue());
                } else if (obj instanceof Byte) {
                    N9.l(i10, (long) ((Number) obj).byteValue());
                } else if (obj instanceof String) {
                    N9.g(i10, (String) obj);
                } else if (obj instanceof Boolean) {
                    if (((Boolean) obj).booleanValue()) {
                        j = 1;
                    } else {
                        j = 0;
                    }
                    N9.l(i10, j);
                } else {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i10 + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
            }
            return ((j) N9).f5448b.executeUpdateDelete();
        }
        throw new IllegalArgumentException("Empty values");
    }

    public final boolean isOpen() {
        return this.f5421a.isOpen();
    }

    public final Cursor o0(g gVar) {
        k.f(gVar, "query");
        Cursor rawQueryWithFactory = this.f5421a.rawQueryWithFactory(new b(new a(gVar)), gVar.e(), f5418c, (String) null);
        k.e(rawQueryWithFactory, "rawQueryWithFactory(...)");
        return rawQueryWithFactory;
    }
}
