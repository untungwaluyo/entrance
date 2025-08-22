package N1;

import d2.j;
import java.util.ArrayDeque;

public final class o extends j {
    public final void c(Object obj, Object obj2) {
        p pVar = (p) obj;
        pVar.getClass();
        ArrayDeque arrayDeque = p.f4234b;
        synchronized (arrayDeque) {
            arrayDeque.offer(pVar);
        }
    }
}
