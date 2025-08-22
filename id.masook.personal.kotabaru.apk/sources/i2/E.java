package I2;

import F2.b;

public final class E extends Exception {

    /* renamed from: a  reason: collision with root package name */
    public final b f2439a;

    public E(b bVar) {
        boolean z9;
        if (bVar.f1132b == 0 || bVar.f1133c == null) {
            z9 = false;
        } else {
            z9 = true;
        }
        D.a("ResolvableConnectionException can only be created with a connection result containing a resolution.", z9);
        this.f2439a = bVar;
    }
}
