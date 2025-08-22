package T3;

import Q2.e;
import java.util.Arrays;
import java.util.Objects;
import java.util.Set;

public abstract class f extends a implements Set {

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f5461c = 0;

    /* renamed from: b  reason: collision with root package name */
    public transient d f5462b;

    public static int h(int i6) {
        int max = Math.max(i6, 2);
        boolean z9 = true;
        if (max < 751619276) {
            int highestOneBit = Integer.highestOneBit(max - 1) << 1;
            while (((double) highestOneBit) * 0.7d < ((double) max)) {
                highestOneBit <<= 1;
            }
            return highestOneBit;
        }
        if (max >= 1073741824) {
            z9 = false;
        }
        if (z9) {
            return 1073741824;
        }
        throw new IllegalArgumentException("collection too large");
    }

    public static f i(int i6, Object... objArr) {
        if (i6 == 0) {
            return n.j;
        }
        if (i6 != 1) {
            int h5 = h(i6);
            Object[] objArr2 = new Object[h5];
            int i9 = h5 - 1;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            while (i10 < i6) {
                Object obj = objArr[i10];
                if (obj != null) {
                    int hashCode = obj.hashCode();
                    int z9 = e.z(hashCode);
                    while (true) {
                        int i13 = z9 & i9;
                        Object obj2 = objArr2[i13];
                        if (obj2 == null) {
                            objArr[i12] = obj;
                            objArr2[i13] = obj;
                            i11 += hashCode;
                            i12++;
                            break;
                        } else if (obj2.equals(obj)) {
                            break;
                        } else {
                            z9++;
                        }
                    }
                    i10++;
                } else {
                    StringBuilder sb = new StringBuilder(20);
                    sb.append("at index ");
                    sb.append(i10);
                    throw new NullPointerException(sb.toString());
                }
            }
            Arrays.fill(objArr, i12, i6, (Object) null);
            if (i12 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                return new o(obj3);
            } else if (h(i12) < h5 / 2) {
                return i(i12, objArr);
            } else {
                int length = objArr.length;
                if (i12 < (length >> 1) + (length >> 2)) {
                    objArr = Arrays.copyOf(objArr, i12);
                }
                return new n(i11, i9, i12, objArr, objArr2);
            }
        } else {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new o(obj4);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof f) && (this instanceof n)) {
            f fVar = (f) obj;
            fVar.getClass();
            if ((fVar instanceof n) && hashCode() != obj.hashCode()) {
                return false;
            }
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() != set.size() || !containsAll(set)) {
                    return false;
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public d g() {
        d dVar = this.f5462b;
        if (dVar != null) {
            return dVar;
        }
        d j = j();
        this.f5462b = j;
        return j;
    }

    public int hashCode() {
        int i6;
        int i9 = 0;
        for (Object next : this) {
            if (next != null) {
                i6 = next.hashCode();
            } else {
                i6 = 0;
            }
            i9 = ~(~(i9 + i6));
        }
        return i9;
    }

    public d j() {
        Object[] array = toArray(a.f5450a);
        b bVar = d.f5457b;
        return d.g(array.length, array);
    }
}
