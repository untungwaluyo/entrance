package I0;

import T0.c;
import V7.a;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import java.lang.reflect.Method;

public final /* synthetic */ class b0 implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2280a;

    public /* synthetic */ b0(int i6) {
        this.f2280a = i6;
    }

    /* JADX WARNING: type inference failed for: r3v2, types: [H7.d, java.lang.Object] */
    public final Object invoke() {
        Class<?> returnType;
        switch (this.f2280a) {
            case 0:
                return Boolean.TRUE;
            case 1:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", new Class[0]);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            default:
                try {
                    Method method = (Method) c.f5419d.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", new Class[]{cls, SQLiteTransactionListener.class, cls, CancellationSignal.class});
                } catch (Throwable unused2) {
                    return null;
                }
        }
    }
}
