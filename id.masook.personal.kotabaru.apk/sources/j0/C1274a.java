package j0;

import I7.m;
import S6.e;
import java.util.Map;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

/* renamed from: j0.a  reason: case insensitive filesystem */
public final class C1274a extends l implements V7.l {

    /* renamed from: h  reason: collision with root package name */
    public static final C1274a f19577h = new l(1);

    public final Object invoke(Object obj) {
        String str;
        Map.Entry entry = (Map.Entry) obj;
        k.f(entry, "entry");
        Object value = entry.getValue();
        if (value instanceof byte[]) {
            str = m.j0((byte[]) value, ", ", (e) null, 56);
        } else {
            str = String.valueOf(entry.getValue());
        }
        return "  " + ((f) entry.getKey()).f19585a + " = " + str;
    }
}
