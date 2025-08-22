package b4;

import V3.b;
import c4.C0458k;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import y4.C1882a;
import y4.C1883b;
import y4.C1884c;

public final class j implements C1884c, C1883b {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f8872a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public ArrayDeque f8873b = new ArrayDeque();

    /* renamed from: c  reason: collision with root package name */
    public final C0458k f8874c;

    public j() {
        C0458k kVar = C0458k.f9105a;
        this.f8874c = kVar;
    }

    public final synchronized void a(Executor executor, C1882a aVar) {
        Class<b> cls = b.class;
        synchronized (this) {
            try {
                executor.getClass();
                if (!this.f8872a.containsKey(cls)) {
                    this.f8872a.put(cls, new ConcurrentHashMap());
                }
                ((ConcurrentHashMap) this.f8872a.get(cls)).put(aVar, executor);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }
}
