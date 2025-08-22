package k8;

import H7.i;
import N7.a;
import a.C0252a;
import com.bumptech.glide.c;

public abstract class t {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f20307a = 0;

    static {
        Object obj;
        Object obj2;
        Exception exc = new Exception();
        String simpleName = C0252a.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
        try {
            obj = a.class.getCanonicalName();
        } catch (Throwable th) {
            obj = c.f(th);
        }
        if (i.a(obj) != null) {
            obj = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        String str = (String) obj;
        try {
            obj2 = t.class.getCanonicalName();
        } catch (Throwable th2) {
            obj2 = c.f(th2);
        }
        if (i.a(obj2) != null) {
            obj2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        String str2 = (String) obj2;
    }
}
