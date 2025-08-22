package q8;

import H7.g;
import I7.m;
import I7.s;
import V3.b;
import W7.a;
import Y1.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.w;
import r8.C1681c;

/* renamed from: q8.t  reason: case insensitive filesystem */
public final class C1654t implements Iterable, a {

    /* renamed from: b  reason: collision with root package name */
    public static final C1654t f22613b = new C1654t(new String[0]);

    /* renamed from: a  reason: collision with root package name */
    public final String[] f22614a;

    public C1654t(String[] strArr) {
        k.f(strArr, "namesAndValues");
        this.f22614a = strArr;
    }

    public final String a(String str) {
        k.f(str, "name");
        String[] strArr = this.f22614a;
        k.f(strArr, "namesAndValues");
        int length = strArr.length - 2;
        int u9 = b.u(length, 0, -2);
        if (u9 <= length) {
            while (!str.equalsIgnoreCase(strArr[length])) {
                if (length != u9) {
                    length -= 2;
                }
            }
            return strArr[length + 1];
        }
        return null;
    }

    public final String b(int i6) {
        String str = (String) m.h0(i6 * 2, this.f22614a);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("name[" + i6 + ']');
    }

    public final e c() {
        e eVar = new e(2);
        ArrayList arrayList = eVar.f6456a;
        k.f(arrayList, "<this>");
        String[] strArr = this.f22614a;
        k.f(strArr, "elements");
        arrayList.addAll(m.V(strArr));
        return eVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C1654t) {
            if (Arrays.equals(this.f22614a, ((C1654t) obj).f22614a)) {
                return true;
            }
        }
        return false;
    }

    public final String f(int i6) {
        String str = (String) m.h0((i6 * 2) + 1, this.f22614a);
        if (str != null) {
            return str;
        }
        throw new IndexOutOfBoundsException("value[" + i6 + ']');
    }

    public final List g(String str) {
        k.f(str, "name");
        int size = size();
        List list = null;
        ArrayList arrayList = null;
        for (int i6 = 0; i6 < size; i6++) {
            if (str.equalsIgnoreCase(b(i6))) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(f(i6));
            }
        }
        if (arrayList != null) {
            list = Collections.unmodifiableList(arrayList);
            k.e(list, "unmodifiableList(...)");
        }
        if (list == null) {
            return s.f2836a;
        }
        return list;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f22614a);
    }

    public final Iterator iterator() {
        int size = size();
        g[] gVarArr = new g[size];
        for (int i6 = 0; i6 < size; i6++) {
            gVarArr[i6] = new g(b(i6), f(i6));
        }
        return w.d(gVarArr);
    }

    public final int size() {
        return this.f22614a.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            String b9 = b(i6);
            String f9 = f(i6);
            sb.append(b9);
            sb.append(": ");
            if (C1681c.l(b9)) {
                f9 = "██";
            }
            sb.append(f9);
            sb.append("\n");
        }
        return sb.toString();
    }
}
