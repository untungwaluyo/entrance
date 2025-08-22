package L8;

import java.util.ArrayList;

public final class i {

    /* renamed from: d  reason: collision with root package name */
    public static final ArrayList f3857d = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public Object f3858a;

    /* renamed from: b  reason: collision with root package name */
    public n f3859b;

    /* renamed from: c  reason: collision with root package name */
    public i f3860c;

    /* JADX WARNING: type inference failed for: r0v1, types: [L8.i, java.lang.Object] */
    public static i a(n nVar, Object obj) {
        ArrayList arrayList = f3857d;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                if (size > 0) {
                    i iVar = (i) arrayList.remove(size - 1);
                    iVar.f3858a = obj;
                    iVar.f3859b = nVar;
                    iVar.f3860c = null;
                    return iVar;
                }
                ? obj2 = new Object();
                obj2.f3858a = obj;
                obj2.f3859b = nVar;
                return obj2;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }
}
