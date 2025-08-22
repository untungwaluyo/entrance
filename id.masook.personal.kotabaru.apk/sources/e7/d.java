package e7;

import L7.j;
import V7.a;
import androidx.datastore.preferences.protobuf.i0;
import b8.C0416d;
import f8.C0966w;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.u;
import o7.e;
import y7.C1891c;

public final class d extends h implements a {
    public final String getName() {
        return "takePhoto";
    }

    public final C0416d getOwner() {
        u.f20331a.getClass();
        return new n(i0.class, "fotoapparat_release");
    }

    public final String getSignature() {
        return "takePhoto(Lio/fotoapparat/hardware/Device;)Lio/fotoapparat/result/Photo;";
    }

    public final Object invoke() {
        e eVar = (e) this.receiver;
        k.g(eVar, "receiver$0");
        return (C1891c) C0966w.u(j.f3822a, new C7.a(eVar, (L7.d) null));
    }
}
