package c1;

import android.content.Context;
import androidx.work.WorkerParameters;
import kotlin.jvm.internal.k;

public final class G {

    /* renamed from: a  reason: collision with root package name */
    public static final G f8966a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final Object f8967b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static volatile G f8968c;

    /* renamed from: d  reason: collision with root package name */
    public static final G f8969d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public static final C0430B f8970e = new C0430B(1);

    /* renamed from: f  reason: collision with root package name */
    public static final C0430B f8971f = new C0430B(0);

    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, c1.G] */
    public static G b() {
        G g5;
        synchronized (f8967b) {
            try {
                if (f8968c == null) {
                    f8968c = new Object();
                }
                g5 = f8968c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return g5;
    }

    public static String c(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public w a(Context context, String str, WorkerParameters workerParameters) {
        k.f(context, "appContext");
        k.f(str, "workerClassName");
        k.f(workerParameters, "workerParameters");
        try {
            Class<? extends U> asSubclass = Class.forName(str).asSubclass(w.class);
            k.e(asSubclass, "{\n                Class.…class.java)\n            }");
            try {
                Object newInstance = asSubclass.getDeclaredConstructor(new Class[]{Context.class, WorkerParameters.class}).newInstance(new Object[]{context, workerParameters});
                k.e(newInstance, "{\n                val co…Parameters)\n            }");
                w wVar = (w) newInstance;
                if (!wVar.f9056d) {
                    return wVar;
                }
                throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + str + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
            } catch (Throwable th) {
                throw th;
            }
        } finally {
            G b9 = b();
            int i6 = N.f8999a;
            b9.getClass();
        }
    }
}
