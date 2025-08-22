package S3;

import com.google.android.gms.internal.measurement.C0624v2;
import java.io.Serializable;

public final class e implements d, Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final C0624v2 f5278a;

    /* renamed from: b  reason: collision with root package name */
    public volatile transient boolean f5279b;

    /* renamed from: c  reason: collision with root package name */
    public transient Object f5280c;

    public e(C0624v2 v2Var) {
        this.f5278a = v2Var;
    }

    public final Object get() {
        if (!this.f5279b) {
            synchronized (this) {
                try {
                    if (!this.f5279b) {
                        Object obj = this.f5278a.get();
                        this.f5280c = obj;
                        this.f5279b = true;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f5280c;
    }

    public final String toString() {
        Object obj;
        if (this.f5279b) {
            String valueOf = String.valueOf(this.f5280c);
            StringBuilder sb = new StringBuilder(valueOf.length() + 25);
            sb.append("<supplier that returned ");
            sb.append(valueOf);
            sb.append(">");
            obj = sb.toString();
        } else {
            obj = this.f5278a;
        }
        String valueOf2 = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(valueOf2.length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(valueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
