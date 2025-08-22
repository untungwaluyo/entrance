package o7;

import android.hardware.Camera;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.k;
import y7.C1891c;

public final class c implements Camera.PictureCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f21340a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f21341b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f21342c;

    public c(AtomicReference atomicReference, int i6, CountDownLatch countDownLatch) {
        this.f21340a = atomicReference;
        this.f21341b = i6;
        this.f21342c = countDownLatch;
    }

    public final void onPictureTaken(byte[] bArr, Camera camera) {
        k.b(bArr, "data");
        this.f21340a.set(new C1891c(bArr, this.f21341b));
        this.f21342c.countDown();
    }
}
