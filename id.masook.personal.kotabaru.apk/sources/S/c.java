package S;

import java.util.List;
import java.util.Objects;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public String f5228a;

    /* renamed from: b  reason: collision with root package name */
    public String f5229b;

    /* renamed from: c  reason: collision with root package name */
    public List f5230c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (!Objects.equals(this.f5228a, cVar.f5228a) || !Objects.equals(this.f5229b, cVar.f5229b) || !Objects.equals(this.f5230c, cVar.f5230c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.f5228a, this.f5229b, this.f5230c});
    }
}
