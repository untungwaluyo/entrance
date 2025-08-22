package P3;

import f3.C0933j;

public abstract class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final C0933j f4552a;

    public k() {
        this.f4552a = null;
    }

    public abstract void a();

    public final void run() {
        try {
            a();
        } catch (Exception e9) {
            C0933j jVar = this.f4552a;
            if (jVar != null) {
                jVar.b(e9);
            }
        }
    }

    public k(C0933j jVar) {
        this.f4552a = jVar;
    }
}
