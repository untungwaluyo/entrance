package L;

import android.content.res.Resources;
import java.util.Objects;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final Resources f3653a;

    /* renamed from: b  reason: collision with root package name */
    public final Resources.Theme f3654b;

    public j(Resources resources, Resources.Theme theme) {
        this.f3653a = resources;
        this.f3654b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        j jVar = (j) obj;
        if (!this.f3653a.equals(jVar.f3653a) || !Objects.equals(this.f3654b, jVar.f3654b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.f3653a, this.f3654b});
    }
}
