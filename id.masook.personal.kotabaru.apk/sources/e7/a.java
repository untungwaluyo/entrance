package E7;

import java.util.Comparator;
import kotlin.jvm.internal.k;
import s7.C1729g;

public final class a implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public static final a f1034a = new Object();

    public final int compare(Object obj, Object obj2) {
        C1729g gVar = (C1729g) obj;
        C1729g gVar2 = (C1729g) obj2;
        k.g(gVar, "fpsRange1");
        k.g(gVar2, "fpsRange2");
        int i6 = k.i(gVar.f23248a, gVar2.f23248a);
        if (i6 != 0) {
            return i6;
        }
        return k.i(gVar.f23249b, gVar2.f23249b);
    }
}
