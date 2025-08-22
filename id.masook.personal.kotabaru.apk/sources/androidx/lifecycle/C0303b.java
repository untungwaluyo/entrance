package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.b  reason: case insensitive filesystem */
public final class C0303b {

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f7614a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f7615b;

    public C0303b(HashMap hashMap) {
        this.f7615b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            C0315n nVar = (C0315n) entry.getValue();
            List list = (List) this.f7614a.get(nVar);
            if (list == null) {
                list = new ArrayList();
                this.f7614a.put(nVar, list);
            }
            list.add((C0304c) entry.getKey());
        }
    }

    public static void a(List list, C0322v vVar, C0315n nVar, C0321u uVar) {
        if (list != null) {
            int size = list.size() - 1;
            while (size >= 0) {
                C0304c cVar = (C0304c) list.get(size);
                cVar.getClass();
                try {
                    int i6 = cVar.f7616a;
                    Method method = cVar.f7617b;
                    if (i6 == 0) {
                        method.invoke(uVar, new Object[0]);
                    } else if (i6 == 1) {
                        method.invoke(uVar, new Object[]{vVar});
                    } else if (i6 == 2) {
                        method.invoke(uVar, new Object[]{vVar, nVar});
                    }
                    size--;
                } catch (InvocationTargetException e9) {
                    throw new RuntimeException("Failed to call observer method", e9.getCause());
                } catch (IllegalAccessException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
    }
}
