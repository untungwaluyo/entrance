package c1;

import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import z.e;

/* renamed from: c1.k  reason: case insensitive filesystem */
public final class C0442k extends l implements V7.l {

    /* renamed from: h  reason: collision with root package name */
    public static final C0442k f9034h = new l(1);

    public final Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        k.f(entry, "<name for destructuring parameter 0>");
        Object value = entry.getValue();
        StringBuilder c9 = e.c((String) entry.getKey(), " : ");
        if (value instanceof Object[]) {
            value = Arrays.toString((Object[]) value);
            k.e(value, "toString(this)");
        }
        c9.append(value);
        return c9.toString();
    }
}
