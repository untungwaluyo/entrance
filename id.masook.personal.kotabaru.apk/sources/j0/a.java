package J0;

import F3.e;
import io.sentry.internal.debugmeta.c;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;

public final class a {

    /* renamed from: c  reason: collision with root package name */
    public static final e f2935c = new e(6);

    /* renamed from: d  reason: collision with root package name */
    public static final LinkedHashMap f2936d = new LinkedHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantLock f2937a;

    /* renamed from: b  reason: collision with root package name */
    public final c f2938b;

    public a(String str, boolean z9) {
        ReentrantLock reentrantLock;
        c cVar;
        synchronized (f2935c) {
            try {
                LinkedHashMap linkedHashMap = f2936d;
                Object obj = linkedHashMap.get(str);
                if (obj == null) {
                    obj = new ReentrantLock();
                    linkedHashMap.put(str, obj);
                }
                reentrantLock = (ReentrantLock) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f2937a = reentrantLock;
        if (z9) {
            cVar = new c(str);
        } else {
            cVar = null;
        }
        this.f2938b = cVar;
    }
}
