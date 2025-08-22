package C7;

import H7.h;
import H7.r;
import L7.d;
import N7.j;
import S0.b;
import V7.p;
import android.hardware.Camera;
import b3.C0334A;
import f8.C0964u;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.k;
import n7.C1467a;
import o7.C1510b;
import o7.c;
import o7.e;
import y7.C1891c;

public final class a extends j implements p {

    /* renamed from: e  reason: collision with root package name */
    public int f591e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ e f592f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(e eVar, d dVar) {
        super(2, dVar);
        this.f592f = eVar;
    }

    public final d d(d dVar, Object obj) {
        k.g(dVar, "completion");
        C0964u uVar = (C0964u) obj;
        return new a(this.f592f, dVar);
    }

    public final Object g(Object obj) {
        M7.a aVar = M7.a.f4149a;
        int i6 = this.f591e;
        if (i6 != 0) {
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            } else if (obj instanceof h) {
                throw ((h) obj).f2049a;
            }
        } else if (!(obj instanceof h)) {
            this.f591e = 1;
            obj = this.f592f.f21349c.e0(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            throw ((h) obj).f2049a;
        }
        C1510b bVar = (C1510b) obj;
        bVar.j.getClass();
        C0334A.h();
        Camera camera = bVar.f21334e;
        if (camera != null) {
            b bVar2 = bVar.f21337h;
            if (bVar2 != null) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                AtomicReference atomicReference = new AtomicReference();
                camera.takePicture((Camera.ShutterCallback) null, (Camera.PictureCallback) null, (Camera.PictureCallback) null, new c(atomicReference, bVar2.f5257a, countDownLatch));
                countDownLatch.await();
                Object obj2 = atomicReference.get();
                k.b(obj2, "photoReference.get()");
                C1891c cVar = (C1891c) obj2;
                try {
                    bVar.c();
                } catch (C1467a unused) {
                }
                return cVar;
            }
            k.m("imageOrientation");
            throw null;
        }
        k.m("camera");
        throw null;
    }

    public final Object invoke(Object obj, Object obj2) {
        return ((a) d((d) obj2, obj)).g(r.f2055a);
    }
}
