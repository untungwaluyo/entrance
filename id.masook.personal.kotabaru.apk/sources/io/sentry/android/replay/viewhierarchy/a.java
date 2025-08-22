package io.sentry.android.replay.viewhierarchy;

import java.lang.reflect.Method;
import kotlin.jvm.internal.l;
import w.C1807a;

public final class a extends l implements V7.a {

    /* renamed from: h  reason: collision with root package name */
    public static final a f18808h = new l(0);

    public final Object invoke() {
        try {
            Method declaredMethod = C1807a.class.getDeclaredMethod("getSemanticsConfiguration", new Class[0]);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }
}
