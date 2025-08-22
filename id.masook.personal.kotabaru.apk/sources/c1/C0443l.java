package c1;

import I7.m;
import I7.n;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.jvm.internal.k;

/* renamed from: c1.l  reason: case insensitive filesystem */
public final class C0443l {

    /* renamed from: b  reason: collision with root package name */
    public static final C0441j f9035b;

    /* renamed from: c  reason: collision with root package name */
    public static final C0443l f9036c;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f9037a;

    /* JADX WARNING: type inference failed for: r0v0, types: [c1.j, java.lang.Object] */
    static {
        ? obj = new Object();
        f9035b = obj;
        C0443l lVar = new C0443l(new LinkedHashMap());
        obj.toByteArrayInternalV1(lVar);
        f9036c = lVar;
    }

    public C0443l(C0443l lVar) {
        k.f(lVar, "other");
        this.f9037a = new HashMap(lVar.f9037a);
    }

    public static final C0443l fromByteArray(byte[] bArr) {
        return f9035b.fromByteArray(bArr);
    }

    public static final byte[] toByteArrayInternalV1(C0443l lVar) {
        return f9035b.toByteArrayInternalV1(lVar);
    }

    public final boolean a(String str) {
        Object obj = this.f9037a.get(str);
        if (obj != null) {
            if (String.class.isAssignableFrom(obj.getClass())) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        boolean z9;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (C0443l.class.equals(obj.getClass())) {
                HashMap hashMap = this.f9037a;
                Set<String> keySet = hashMap.keySet();
                HashMap hashMap2 = ((C0443l) obj).f9037a;
                if (!k.a(keySet, hashMap2.keySet())) {
                    return false;
                }
                for (String str : keySet) {
                    Object obj2 = hashMap.get(str);
                    Object obj3 = hashMap2.get(str);
                    if (obj2 != null && obj3 != null) {
                        if (obj2 instanceof Object[]) {
                            Object[] objArr = (Object[]) obj2;
                            if (obj3 instanceof Object[]) {
                                z9 = m.W(objArr, (Object[]) obj3);
                                continue;
                            }
                        }
                        z9 = obj2.equals(obj3);
                        continue;
                    } else if (obj2 == obj3) {
                        z9 = true;
                        continue;
                    } else {
                        z9 = false;
                        continue;
                    }
                    if (!z9) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i6;
        int i9 = 0;
        for (Map.Entry entry : this.f9037a.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Object[]) {
                i6 = Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value);
            } else {
                i6 = entry.hashCode();
            }
            i9 += i6;
        }
        return i9 * 31;
    }

    public final String toString() {
        String str = "Data {" + n.b0(this.f9037a.entrySet(), (String) null, (String) null, (String) null, C0442k.f9034h, 31) + "}";
        k.e(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }

    public C0443l(LinkedHashMap linkedHashMap) {
        k.f(linkedHashMap, "values");
        this.f9037a = new HashMap(linkedHashMap);
    }
}
