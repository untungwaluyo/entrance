package I7;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.k;

public abstract class q extends p {
    public static void N(List list) {
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    public static void O(List list, Comparator comparator) {
        k.f(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
