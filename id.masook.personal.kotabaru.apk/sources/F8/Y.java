package f8;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.k;

public final class Y extends CancellationException {

    /* renamed from: a  reason: collision with root package name */
    public final transient e0 f16221a;

    public Y(String str, Throwable th, e0 e0Var) {
        super(str);
        this.f16221a = e0Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Y) {
                Y y8 = (Y) obj;
                if (k.a(y8.getMessage(), getMessage())) {
                    Object obj2 = y8.f16221a;
                    if (obj2 == null) {
                        obj2 = h0.f16249b;
                    }
                    Object obj3 = this.f16221a;
                    if (obj3 == null) {
                        obj3 = h0.f16249b;
                    }
                    if (!k.a(obj2, obj3) || !k.a(y8.getCause(), getCause())) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        int i6;
        String message = getMessage();
        k.c(message);
        int hashCode = message.hashCode() * 31;
        Object obj = this.f16221a;
        if (obj == null) {
            obj = h0.f16249b;
        }
        int i9 = 0;
        if (obj != null) {
            i6 = obj.hashCode();
        } else {
            i6 = 0;
        }
        int i10 = (hashCode + i6) * 31;
        Throwable cause = getCause();
        if (cause != null) {
            i9 = cause.hashCode();
        }
        return i10 + i9;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; job=");
        Object obj = this.f16221a;
        if (obj == null) {
            obj = h0.f16249b;
        }
        sb.append(obj);
        return sb.toString();
    }
}
