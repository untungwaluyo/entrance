package I8;

import I7.f;
import java.util.RandomAccess;

public final class x extends f implements RandomAccess {

    /* renamed from: a  reason: collision with root package name */
    public final l[] f2922a;

    /* renamed from: b  reason: collision with root package name */
    public final int[] f2923b;

    public x(l[] lVarArr, int[] iArr) {
        this.f2922a = lVarArr;
        this.f2923b = iArr;
    }

    public final int a() {
        return this.f2922a.length;
    }

    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        return super.contains((l) obj);
    }

    public final Object get(int i6) {
        return this.f2922a[i6];
    }

    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof l)) {
            return -1;
        }
        return super.indexOf((l) obj);
    }

    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof l)) {
            return -1;
        }
        return super.lastIndexOf((l) obj);
    }
}
