package H7;

import V7.a;
import java.io.Serializable;
import kotlin.jvm.internal.k;

public final class j implements d, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public a f2050a;

    /* renamed from: b  reason: collision with root package name */
    public volatile Object f2051b = p.f2054a;

    /* renamed from: c  reason: collision with root package name */
    public final Object f2052c = this;

    public j(a aVar) {
        this.f2050a = aVar;
    }

    public final Object getValue() {
        Object obj;
        Object obj2 = this.f2051b;
        p pVar = p.f2054a;
        if (obj2 != pVar) {
            return obj2;
        }
        synchronized (this.f2052c) {
            obj = this.f2051b;
            if (obj == pVar) {
                a aVar = this.f2050a;
                k.c(aVar);
                obj = aVar.invoke();
                this.f2051b = obj;
                this.f2050a = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.f2051b != p.f2054a) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
