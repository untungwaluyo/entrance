package k8;

import I7.l;
import c8.h;
import g8.C1012b;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import kotlin.jvm.internal.k;

/* renamed from: k8.e  reason: case insensitive filesystem */
public abstract class C1378e {

    /* renamed from: a  reason: collision with root package name */
    public static final List f20276a;

    static {
        try {
            Iterator it = Arrays.asList(new C1012b[]{new C1012b()}).iterator();
            k.f(it, "<this>");
            f20276a = h.s(h.q(new l(it, 3)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
