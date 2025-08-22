package b4;

import B4.b;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class m implements b {

    /* renamed from: a  reason: collision with root package name */
    public volatile Set f8878a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Set f8879b;

    public final synchronized void a() {
        try {
            for (b bVar : this.f8878a) {
                this.f8879b.add(bVar.get());
            }
            this.f8878a = null;
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public final Object get() {
        if (this.f8879b == null) {
            synchronized (this) {
                try {
                    if (this.f8879b == null) {
                        this.f8879b = Collections.newSetFromMap(new ConcurrentHashMap());
                        a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableSet(this.f8879b);
    }
}
