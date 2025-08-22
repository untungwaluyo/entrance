package m8;

import java.util.concurrent.TimeUnit;
import k8.C1375b;
import k8.v;

public abstract class k {

    /* renamed from: a  reason: collision with root package name */
    public static final String f20648a;

    /* renamed from: b  reason: collision with root package name */
    public static final long f20649b = C1375b.k("kotlinx.coroutines.scheduler.resolution.ns", 100000, 1, Long.MAX_VALUE);

    /* renamed from: c  reason: collision with root package name */
    public static final int f20650c;

    /* renamed from: d  reason: collision with root package name */
    public static final int f20651d = C1375b.l("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 4);

    /* renamed from: e  reason: collision with root package name */
    public static final long f20652e = TimeUnit.SECONDS.toNanos(C1375b.k("kotlinx.coroutines.scheduler.keep.alive.sec", 60, 1, Long.MAX_VALUE));

    /* renamed from: f  reason: collision with root package name */
    public static final g f20653f = g.f20643a;

    static {
        String str;
        int i6 = v.f20310a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f20648a = str;
        int i9 = v.f20310a;
        if (i9 < 2) {
            i9 = 2;
        }
        f20650c = C1375b.l("kotlinx.coroutines.scheduler.core.pool.size", i9, 8);
    }
}
