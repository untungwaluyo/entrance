package w0;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.k;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f23803a = new LinkedHashMap();

    public final boolean equals(Object obj) {
        if (!(obj instanceof b) || !k.a(this.f23803a, ((b) obj).f23803a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f23803a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.f23803a + ')';
    }
}
