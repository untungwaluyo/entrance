package u4;

import java.util.Collections;
import java.util.Map;

/* renamed from: u4.c  reason: case insensitive filesystem */
public final class C1764c {

    /* renamed from: a  reason: collision with root package name */
    public final String f23460a;

    /* renamed from: b  reason: collision with root package name */
    public final Map f23461b;

    public C1764c(String str, Map map) {
        this.f23460a = str;
        this.f23461b = map;
    }

    public static C1764c a(String str) {
        return new C1764c(str, Collections.emptyMap());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1764c)) {
            return false;
        }
        C1764c cVar = (C1764c) obj;
        if (!this.f23460a.equals(cVar.f23460a) || !this.f23461b.equals(cVar.f23461b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f23461b.hashCode() + (this.f23460a.hashCode() * 31);
    }

    public final String toString() {
        return "FieldDescriptor{name=" + this.f23460a + ", properties=" + this.f23461b.values() + "}";
    }
}
