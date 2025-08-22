package x7;

import android.hardware.Camera;
import b3.C0367k1;
import kotlin.jvm.internal.k;
import o7.f;
import q4.C1613b;

public final class b implements Camera.PreviewCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C1613b f24195a;

    public b(C1613b bVar) {
        this.f24195a = bVar;
    }

    public final void onPreviewFrame(byte[] bArr, Camera camera) {
        k.b(bArr, "data");
        C1613b bVar = this.f24195a;
        bVar.getClass();
        f.f21359d.execute(new C0367k1(20, bVar, bArr, false));
    }
}
