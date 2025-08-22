package w1;

import java.util.HashSet;
import p1.h;
import p1.u;
import p1.v;
import r1.c;
import r1.l;
import x1.b;

/* renamed from: w1.g  reason: case insensitive filesystem */
public final class C1815g implements C1810b {

    /* renamed from: a  reason: collision with root package name */
    public final int f23835a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f23836b;

    public C1815g(String str, boolean z9, int i6) {
        this.f23835a = i6;
        this.f23836b = z9;
    }

    public final c a(u uVar, h hVar, b bVar) {
        if (((HashSet) uVar.f22077l.f16763a).contains(v.f22091a)) {
            return new l(this);
        }
        B1.c.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("MergePaths{mode=");
        int i6 = this.f23835a;
        if (i6 == 1) {
            str = "MERGE";
        } else if (i6 == 2) {
            str = "ADD";
        } else if (i6 == 3) {
            str = "SUBTRACT";
        } else if (i6 == 4) {
            str = "INTERSECT";
        } else if (i6 != 5) {
            str = "null";
        } else {
            str = "EXCLUDE_INTERSECTIONS";
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
