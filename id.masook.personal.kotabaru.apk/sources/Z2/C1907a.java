package z2;

import android.util.SparseArray;
import java.util.HashMap;
import kotlin.jvm.internal.j;
import m2.C1409d;

/* renamed from: z2.a  reason: case insensitive filesystem */
public abstract class C1907a {

    /* renamed from: a  reason: collision with root package name */
    public static final SparseArray f24653a = new SparseArray();

    /* renamed from: b  reason: collision with root package name */
    public static final HashMap f24654b;

    static {
        HashMap hashMap = new HashMap();
        f24654b = hashMap;
        hashMap.put(C1409d.f20550a, 0);
        hashMap.put(C1409d.f20551b, 1);
        hashMap.put(C1409d.f20552c, 2);
        for (C1409d dVar : hashMap.keySet()) {
            f24653a.append(((Integer) f24654b.get(dVar)).intValue(), dVar);
        }
    }

    public static int a(C1409d dVar) {
        Integer num = (Integer) f24654b.get(dVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + dVar);
    }

    public static C1409d b(int i6) {
        C1409d dVar = (C1409d) f24653a.get(i6);
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException(j.e(i6, "Unknown Priority for value "));
    }
}
