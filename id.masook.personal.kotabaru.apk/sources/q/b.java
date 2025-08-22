package q;

import N.a;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import h4.v;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import v7.C1806a;

public final class b extends C1806a {

    /* renamed from: a  reason: collision with root package name */
    public final Object f22243a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public final ExecutorService f22244b = Executors.newFixedThreadPool(4, new v());

    /* renamed from: c  reason: collision with root package name */
    public volatile Handler f22245c;

    public static Handler q(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.b(looper);
        }
        Class<Handler> cls = Handler.class;
        try {
            return cls.getDeclaredConstructor(new Class[]{Looper.class, Handler.Callback.class, Boolean.TYPE}).newInstance(new Object[]{looper, null, Boolean.TRUE});
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}
