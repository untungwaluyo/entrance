package N7;

import L7.d;
import L7.i;
import L7.j;

public abstract class h extends a {
    public h(d dVar) {
        super(dVar);
        if (dVar != null && dVar.getContext() != j.f3822a) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    public final i getContext() {
        return j.f3822a;
    }
}
