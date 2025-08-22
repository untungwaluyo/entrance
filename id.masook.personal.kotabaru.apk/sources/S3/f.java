package S3;

import com.google.android.gms.internal.measurement.C0624v2;
import java.util.Objects;

public final class f implements d {

    /* renamed from: a  reason: collision with root package name */
    public volatile C0624v2 f5281a;

    /* renamed from: b  reason: collision with root package name */
    public volatile boolean f5282b;

    /* renamed from: c  reason: collision with root package name */
    public Object f5283c;

    public final Object get() {
        if (!this.f5282b) {
            synchronized (this) {
                try {
                    if (!this.f5282b) {
                        C0624v2 v2Var = this.f5281a;
                        Objects.requireNonNull(v2Var);
                        Object obj = v2Var.get();
                        this.f5283c = obj;
                        this.f5282b = true;
                        this.f5281a = null;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f5283c;
    }

    public final String toString() {
        Object obj = this.f5281a;
        if (obj == null) {
            String valueOf = String.valueOf(this.f5283c);
            StringBuilder sb = new StringBuilder(valueOf.length() + 25);
            sb.append("<supplier that returned ");
            sb.append(valueOf);
            sb.append(">");
            obj = sb.toString();
        }
        String valueOf2 = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(valueOf2.length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(valueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
