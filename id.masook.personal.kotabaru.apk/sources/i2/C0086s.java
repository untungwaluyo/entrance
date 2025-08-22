package I2;

import G2.b;
import java.util.Arrays;

/* renamed from: I2.s  reason: case insensitive filesystem */
public final class C0086s implements b {

    /* renamed from: c  reason: collision with root package name */
    public static final C0086s f2550c = new C0086s((String) null);

    /* renamed from: b  reason: collision with root package name */
    public final String f2551b;

    public /* synthetic */ C0086s(String str) {
        this.f2551b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0086s)) {
            return false;
        }
        return D.j(this.f2551b, ((C0086s) obj).f2551b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2551b});
    }
}
