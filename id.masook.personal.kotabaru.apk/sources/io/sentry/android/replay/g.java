package io.sentry.android.replay;

import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class g extends l implements V7.l {

    /* renamed from: h  reason: collision with root package name */
    public static final g f18733h = new l(1);

    public final Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        k.f(entry, "<name for destructuring parameter 0>");
        return ((String) entry.getKey()) + '=' + ((String) entry.getValue());
    }
}
