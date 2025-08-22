package u1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: u1.e  reason: case insensitive filesystem */
public final class C1755e {

    /* renamed from: c  reason: collision with root package name */
    public static final C1755e f23441c = new C1755e("COMPOSITION");

    /* renamed from: a  reason: collision with root package name */
    public final List f23442a;

    /* renamed from: b  reason: collision with root package name */
    public C1756f f23443b;

    public C1755e(String... strArr) {
        this.f23442a = Arrays.asList(strArr);
    }

    public final boolean a(int i6, String str) {
        boolean z9;
        boolean z10;
        List list = this.f23442a;
        if (i6 >= list.size()) {
            return false;
        }
        if (i6 == list.size() - 1) {
            z9 = true;
        } else {
            z9 = false;
        }
        String str2 = (String) list.get(i6);
        if (!str2.equals("**")) {
            if (str2.equals(str) || str2.equals("*")) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((z9 || (i6 == list.size() - 2 && ((String) list.get(list.size() - 1)).equals("**"))) && z10) {
                return true;
            }
            return false;
        } else if (z9 || !((String) list.get(i6 + 1)).equals(str)) {
            if (z9) {
                return true;
            }
            int i9 = i6 + 1;
            if (i9 < list.size() - 1) {
                return false;
            }
            return ((String) list.get(i9)).equals(str);
        } else if (i6 == list.size() - 2 || (i6 == list.size() - 3 && ((String) list.get(list.size() - 1)).equals("**"))) {
            return true;
        } else {
            return false;
        }
    }

    public final int b(int i6, String str) {
        if ("__container".equals(str)) {
            return 0;
        }
        List list = this.f23442a;
        if (!((String) list.get(i6)).equals("**")) {
            return 1;
        }
        if (i6 != list.size() - 1 && ((String) list.get(i6 + 1)).equals(str)) {
            return 2;
        }
        return 0;
    }

    public final boolean c(int i6, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f23442a;
        if (i6 >= list.size()) {
            return false;
        }
        if (((String) list.get(i6)).equals(str) || ((String) list.get(i6)).equals("**") || ((String) list.get(i6)).equals("*")) {
            return true;
        }
        return false;
    }

    public final boolean d(int i6, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f23442a;
        if (i6 < list.size() - 1 || ((String) list.get(i6)).equals("**")) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1755e.class != obj.getClass()) {
            return false;
        }
        C1755e eVar = (C1755e) obj;
        if (!this.f23442a.equals(eVar.f23442a)) {
            return false;
        }
        C1756f fVar = this.f23443b;
        C1756f fVar2 = eVar.f23443b;
        if (fVar != null) {
            return fVar.equals(fVar2);
        }
        if (fVar2 == null) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int hashCode = this.f23442a.hashCode() * 31;
        C1756f fVar = this.f23443b;
        if (fVar != null) {
            i6 = fVar.hashCode();
        } else {
            i6 = 0;
        }
        return hashCode + i6;
    }

    public final String toString() {
        boolean z9;
        StringBuilder sb = new StringBuilder("KeyPath{keys=");
        sb.append(this.f23442a);
        sb.append(",resolved=");
        if (this.f23443b != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        sb.append(z9);
        sb.append('}');
        return sb.toString();
    }

    public C1755e(C1755e eVar) {
        this.f23442a = new ArrayList(eVar.f23442a);
        this.f23443b = eVar.f23443b;
    }
}
