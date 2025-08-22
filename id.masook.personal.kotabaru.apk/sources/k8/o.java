package k8;

import I7.l;
import android.os.Looper;
import c8.h;
import g8.C1011a;
import g8.d;
import g8.e;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import kotlin.jvm.internal.k;

public abstract class o {

    /* renamed from: a  reason: collision with root package name */
    public static final d f20302a;

    static {
        String str;
        int i6 = v.f20310a;
        Object obj = null;
        try {
            str = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null) {
            Boolean.parseBoolean(str);
        }
        try {
            Iterator it = Arrays.asList(new C1011a[]{new Object()}).iterator();
            k.f(it, "<this>");
            Iterator it2 = h.s(h.q(new l(it, 3))).iterator();
            if (it2.hasNext()) {
                obj = it2.next();
                if (it2.hasNext()) {
                    ((C1011a) obj).getClass();
                    do {
                        ((C1011a) it2.next()).getClass();
                    } while (it2.hasNext());
                }
            }
            if (((C1011a) obj) != null) {
                Looper mainLooper = Looper.getMainLooper();
                if (mainLooper != null) {
                    f20302a = new d(e.a(mainLooper), false);
                    return;
                }
                throw new IllegalStateException("The main looper is not available");
            }
            throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
