package I8;

import J8.c;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import kotlin.jvm.internal.k;
import z4.d;

public final class y implements Comparable {

    /* renamed from: b  reason: collision with root package name */
    public static final String f2924b;

    /* renamed from: a  reason: collision with root package name */
    public final l f2925a;

    static {
        String str = File.separator;
        k.e(str, "separator");
        f2924b = str;
    }

    public y(l lVar) {
        k.f(lVar, "bytes");
        this.f2925a = lVar;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        int a3 = c.a(this);
        l lVar = this.f2925a;
        if (a3 == -1) {
            a3 = 0;
        } else if (a3 < lVar.d() && lVar.i(a3) == 92) {
            a3++;
        }
        int d9 = lVar.d();
        int i6 = a3;
        while (a3 < d9) {
            if (lVar.i(a3) == 47 || lVar.i(a3) == 92) {
                arrayList.add(lVar.o(i6, a3));
                i6 = a3 + 1;
            }
            a3++;
        }
        if (i6 < lVar.d()) {
            arrayList.add(lVar.o(i6, lVar.d()));
        }
        return arrayList;
    }

    public final String b() {
        l lVar = c.f3225a;
        l lVar2 = c.f3225a;
        l lVar3 = this.f2925a;
        int k2 = l.k(lVar3, lVar2);
        if (k2 == -1) {
            k2 = l.k(lVar3, c.f3226b);
        }
        if (k2 != -1) {
            lVar3 = l.p(lVar3, k2 + 1, 0, 2);
        } else if (h() != null && lVar3.d() == 2) {
            lVar3 = l.f2894d;
        }
        return lVar3.r();
    }

    public final y c() {
        l lVar = c.f3228d;
        l lVar2 = this.f2925a;
        if (k.a(lVar2, lVar)) {
            return null;
        }
        l lVar3 = c.f3225a;
        if (k.a(lVar2, lVar3)) {
            return null;
        }
        l lVar4 = c.f3226b;
        if (k.a(lVar2, lVar4)) {
            return null;
        }
        l lVar5 = c.f3229e;
        lVar2.getClass();
        k.f(lVar5, "suffix");
        int d9 = lVar2.d();
        byte[] bArr = lVar5.f2895a;
        if (lVar2.l(d9 - bArr.length, lVar5, bArr.length) && (lVar2.d() == 2 || lVar2.l(lVar2.d() - 3, lVar3, 1) || lVar2.l(lVar2.d() - 3, lVar4, 1))) {
            return null;
        }
        int k2 = l.k(lVar2, lVar3);
        if (k2 == -1) {
            k2 = l.k(lVar2, lVar4);
        }
        if (k2 != 2 || h() == null) {
            if (k2 == 1) {
                k.f(lVar4, "prefix");
                if (lVar2.l(0, lVar4, lVar4.d())) {
                    return null;
                }
            }
            if (k2 != -1 || h() == null) {
                if (k2 == -1) {
                    return new y(lVar);
                }
                if (k2 == 0) {
                    return new y(l.p(lVar2, 0, 1, 1));
                }
                return new y(l.p(lVar2, 0, k2, 1));
            } else if (lVar2.d() == 2) {
                return null;
            } else {
                return new y(l.p(lVar2, 0, 2, 1));
            }
        } else if (lVar2.d() == 3) {
            return null;
        } else {
            return new y(l.p(lVar2, 0, 3, 1));
        }
    }

    public final int compareTo(Object obj) {
        y yVar = (y) obj;
        k.f(yVar, "other");
        return this.f2925a.compareTo(yVar.f2925a);
    }

    /* JADX WARNING: type inference failed for: r1v8, types: [I8.i, java.lang.Object] */
    public final y d(y yVar) {
        y yVar2;
        k.f(yVar, "other");
        int a3 = c.a(this);
        l lVar = this.f2925a;
        y yVar3 = null;
        if (a3 == -1) {
            yVar2 = null;
        } else {
            yVar2 = new y(lVar.o(0, a3));
        }
        int a7 = c.a(yVar);
        l lVar2 = yVar.f2925a;
        if (a7 != -1) {
            yVar3 = new y(lVar2.o(0, a7));
        }
        if (k.a(yVar2, yVar3)) {
            ArrayList a9 = a();
            ArrayList a10 = yVar.a();
            int min = Math.min(a9.size(), a10.size());
            int i6 = 0;
            while (i6 < min && k.a(a9.get(i6), a10.get(i6))) {
                i6++;
            }
            if (i6 == min && lVar.d() == lVar2.d()) {
                return d.g(".", false);
            }
            if (a10.subList(i6, a10.size()).indexOf(c.f3229e) != -1) {
                throw new IllegalArgumentException(("Impossible relative path to resolve: " + this + " and " + yVar).toString());
            } else if (k.a(lVar2, c.f3228d)) {
                return this;
            } else {
                ? obj = new Object();
                l c9 = c.c(yVar);
                if (c9 == null && (c9 = c.c(this)) == null) {
                    c9 = c.f(f2924b);
                }
                int size = a10.size();
                for (int i9 = i6; i9 < size; i9++) {
                    obj.F0(c.f3229e);
                    obj.F0(c9);
                }
                int size2 = a9.size();
                while (i6 < size2) {
                    obj.F0((l) a9.get(i6));
                    obj.F0(c9);
                    i6++;
                }
                return c.d(obj, false);
            }
        } else {
            throw new IllegalArgumentException(("Paths of different roots cannot be relative to each other: " + this + " and " + yVar).toString());
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [I8.i, java.lang.Object] */
    public final y e(String str) {
        k.f(str, "child");
        ? obj = new Object();
        obj.L0(str);
        return c.b(this, c.d(obj, false), false);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y) || !k.a(((y) obj).f2925a, this.f2925a)) {
            return false;
        }
        return true;
    }

    public final File f() {
        return new File(this.f2925a.r());
    }

    public final Path g() {
        Path j = Paths.get(this.f2925a.r(), new String[0]);
        k.e(j, "get(...)");
        return j;
    }

    public final Character h() {
        l lVar = c.f3225a;
        l lVar2 = this.f2925a;
        if (l.g(lVar2, lVar) != -1 || lVar2.d() < 2 || lVar2.i(1) != 58) {
            return null;
        }
        char i6 = (char) lVar2.i(0);
        if (('a' > i6 || i6 >= '{') && ('A' > i6 || i6 >= '[')) {
            return null;
        }
        return Character.valueOf(i6);
    }

    public final int hashCode() {
        return this.f2925a.hashCode();
    }

    public final String toString() {
        return this.f2925a.r();
    }
}
