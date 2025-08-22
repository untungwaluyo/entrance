package K8;

import O3.b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public final class a implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public LinkedList f3610a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList f3611b;

    public final boolean a(String str) {
        e eVar;
        ArrayList arrayList = this.f3611b;
        String r7 = b.r(str);
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                eVar = null;
                break;
            }
            eVar = (e) it.next();
            if (!r7.equals(eVar.f3615a)) {
                if (r7.equals(eVar.f3616b)) {
                    break;
                }
            } else {
                break;
            }
        }
        return arrayList.contains(eVar);
    }
}
