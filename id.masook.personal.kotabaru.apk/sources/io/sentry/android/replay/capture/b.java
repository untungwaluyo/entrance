package io.sentry.android.replay.capture;

import io.sentry.protocol.t;
import java.util.concurrent.atomic.AtomicReference;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference f18673a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f18674b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ d f18675c;

    public b(d dVar, d dVar2, int i6) {
        switch (i6) {
            case 2:
                this.f18674b = dVar;
                this.f18675c = dVar2;
                this.f18673a = new AtomicReference((Object) null);
                return;
            case 3:
                this.f18674b = dVar;
                this.f18675c = dVar2;
                this.f18673a = new AtomicReference((Object) null);
                return;
            case 4:
                this.f18674b = dVar;
                this.f18675c = dVar2;
                this.f18673a = new AtomicReference((Object) null);
                return;
            case 5:
                this.f18674b = dVar;
                this.f18675c = dVar2;
                this.f18673a = new AtomicReference((Object) null);
                return;
            default:
                this.f18674b = dVar;
                this.f18675c = dVar2;
                this.f18673a = new AtomicReference(-1);
                return;
        }
    }

    public b(t tVar, d dVar, d dVar2) {
        this.f18674b = dVar;
        this.f18675c = dVar2;
        this.f18673a = new AtomicReference(tVar);
    }
}
