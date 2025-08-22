package L8;

import java.lang.reflect.Method;
import org.greenrobot.eventbus.ThreadMode;

public final class l {

    /* renamed from: a  reason: collision with root package name */
    public final Method f3864a;

    /* renamed from: b  reason: collision with root package name */
    public final ThreadMode f3865b;

    /* renamed from: c  reason: collision with root package name */
    public final Class f3866c;

    /* renamed from: d  reason: collision with root package name */
    public final int f3867d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f3868e;

    /* renamed from: f  reason: collision with root package name */
    public String f3869f;

    public l(Method method, Class cls, ThreadMode threadMode, int i6, boolean z9) {
        this.f3864a = method;
        this.f3865b = threadMode;
        this.f3866c = cls;
        this.f3867d = i6;
        this.f3868e = z9;
    }

    public final synchronized void a() {
        if (this.f3869f == null) {
            StringBuilder sb = new StringBuilder(64);
            sb.append(this.f3864a.getDeclaringClass().getName());
            sb.append('#');
            sb.append(this.f3864a.getName());
            sb.append('(');
            sb.append(this.f3866c.getName());
            this.f3869f = sb.toString();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        a();
        l lVar = (l) obj;
        lVar.a();
        return this.f3869f.equals(lVar.f3869f);
    }

    public final int hashCode() {
        return this.f3864a.hashCode();
    }
}
