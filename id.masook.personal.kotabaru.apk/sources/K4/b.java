package K4;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final String f3540a;

    /* renamed from: b  reason: collision with root package name */
    public final c f3541b;

    public b(Set set, c cVar) {
        this.f3540a = b(set);
        this.f3541b = cVar;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            sb.append(aVar.f3538a);
            sb.append('/');
            sb.append(aVar.f3539b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        c cVar = this.f3541b;
        synchronized (((HashSet) cVar.f3545b)) {
            unmodifiableSet = Collections.unmodifiableSet((HashSet) cVar.f3545b);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.f3540a;
        if (isEmpty) {
            return str;
        }
        return str + ' ' + b(cVar.D());
    }
}
