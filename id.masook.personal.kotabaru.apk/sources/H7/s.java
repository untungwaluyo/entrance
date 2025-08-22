package H7;

import V7.a;
import java.io.Serializable;
import kotlin.jvm.internal.k;

public final class s implements d, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public a f2056a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2057b;

    public final Object getValue() {
        if (this.f2057b == p.f2054a) {
            a aVar = this.f2056a;
            k.c(aVar);
            this.f2057b = aVar.invoke();
            this.f2056a = null;
        }
        return this.f2057b;
    }

    public final String toString() {
        if (this.f2057b != p.f2054a) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
