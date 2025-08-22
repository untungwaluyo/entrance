package V;

import N.a;
import android.os.Build;
import android.view.DisplayCutout;
import java.util.Objects;

/* renamed from: V.h  reason: case insensitive filesystem */
public final class C0198h {

    /* renamed from: a  reason: collision with root package name */
    public final DisplayCutout f5860a;

    public C0198h(DisplayCutout displayCutout) {
        this.f5860a = displayCutout;
    }

    public int a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.g(this.f5860a);
        }
        return 0;
    }

    public int b() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.h(this.f5860a);
        }
        return 0;
    }

    public int c() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.i(this.f5860a);
        }
        return 0;
    }

    public int d() {
        if (Build.VERSION.SDK_INT >= 28) {
            return a.j(this.f5860a);
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0198h.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f5860a, ((C0198h) obj).f5860a);
    }

    public int hashCode() {
        return this.f5860a.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f5860a + "}";
    }
}
