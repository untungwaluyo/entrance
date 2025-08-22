package H7;

import kotlin.jvm.internal.k;

public final class c implements Comparable {

    /* renamed from: b  reason: collision with root package name */
    public static final c f2044b = new c();

    /* renamed from: a  reason: collision with root package name */
    public final int f2045a = 131584;

    public final int compareTo(Object obj) {
        c cVar = (c) obj;
        k.f(cVar, "other");
        return this.f2045a - cVar.f2045a;
    }

    public final boolean equals(Object obj) {
        c cVar;
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            cVar = (c) obj;
        } else {
            cVar = null;
        }
        if (cVar != null && this.f2045a == cVar.f2045a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2045a;
    }

    public final String toString() {
        return "2.2.0";
    }
}
