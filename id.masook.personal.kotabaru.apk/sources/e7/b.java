package E7;

import I7.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final String f1035a = System.getProperty("line.separator");

    public static final String a(Object obj) {
        if (obj == null) {
            obj = "null";
        }
        return "\t\t" + obj + f1035a;
    }

    public static final String b(Set set) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList(o.L(set));
        Iterator it = set.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            String str = f1035a;
            if (hasNext) {
                Object next = it.next();
                arrayList.add(str + "\t\t" + next);
            } else {
                sb.append(arrayList);
                sb.append(str);
                return sb.toString();
            }
        }
    }
}
