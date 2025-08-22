package x8;

import java.io.IOException;

public final class D extends IOException {

    /* renamed from: a  reason: collision with root package name */
    public final C1846b f24202a;

    public D(C1846b bVar) {
        super("stream was reset: " + bVar);
        this.f24202a = bVar;
    }
}
