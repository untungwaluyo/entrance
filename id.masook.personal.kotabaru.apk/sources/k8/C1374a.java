package k8;

import java.lang.reflect.Method;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* renamed from: k8.a  reason: case insensitive filesystem */
public abstract class C1374a {

    /* renamed from: a  reason: collision with root package name */
    public static final Method f20265a;

    static {
        Method method;
        Class<ScheduledThreadPoolExecutor> cls = ScheduledThreadPoolExecutor.class;
        try {
            method = cls.getMethod("setRemoveOnCancelPolicy", new Class[]{Boolean.TYPE});
        } catch (Throwable unused) {
            method = null;
        }
        f20265a = method;
    }
}
