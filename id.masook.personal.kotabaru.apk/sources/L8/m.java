package L8;

import H2.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    public static final ConcurrentHashMap f3870a = new ConcurrentHashMap();

    /* renamed from: b  reason: collision with root package name */
    public static final q[] f3871b = new q[4];

    public static ArrayList a(q qVar) {
        ArrayList arrayList = new ArrayList((ArrayList) qVar.f1949b);
        ((ArrayList) qVar.f1949b).clear();
        ((HashMap) qVar.f1950c).clear();
        ((HashMap) qVar.f1951d).clear();
        int i6 = 0;
        ((StringBuilder) qVar.f1952e).setLength(0);
        qVar.f1953f = null;
        qVar.f1948a = false;
        synchronized (f3871b) {
            while (true) {
                if (i6 >= 4) {
                    break;
                }
                try {
                    q[] qVarArr = f3871b;
                    if (qVarArr[i6] == null) {
                        qVarArr[i6] = qVar;
                        break;
                    }
                    i6++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return arrayList;
    }

    public static q b() {
        synchronized (f3871b) {
            int i6 = 0;
            while (i6 < 4) {
                try {
                    q[] qVarArr = f3871b;
                    q qVar = qVarArr[i6];
                    if (qVar != null) {
                        qVarArr[i6] = null;
                        return qVar;
                    }
                    i6++;
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            return new q();
        }
    }
}
