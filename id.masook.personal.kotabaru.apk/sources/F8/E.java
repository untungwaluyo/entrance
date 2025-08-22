package f8;

import L7.j;
import java.util.concurrent.Executor;
import k8.C1375b;

public final class E implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final r f16198a;

    public E(r rVar) {
        this.f16198a = rVar;
    }

    public final void execute(Runnable runnable) {
        j jVar = j.f3822a;
        r rVar = this.f16198a;
        if (C1375b.j(rVar, jVar)) {
            C1375b.i(rVar, jVar, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.f16198a.toString();
    }
}
