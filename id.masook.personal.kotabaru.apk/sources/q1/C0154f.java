package Q1;

import C.c;
import H1.h;
import H1.j;
import J1.z;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;

/* renamed from: Q1.f  reason: case insensitive filesystem */
public final class C0154f implements j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4700a;

    /* renamed from: b  reason: collision with root package name */
    public final r f4701b;

    public /* synthetic */ C0154f(r rVar, int i6) {
        this.f4700a = i6;
        this.f4701b = rVar;
    }

    public final z a(Object obj, int i6, int i9, h hVar) {
        switch (this.f4700a) {
            case 0:
                r rVar = this.f4701b;
                return rVar.a(new c((ByteBuffer) obj, rVar.f4728d, rVar.f4727c), i6, i9, hVar, r.f4723k);
            default:
                r rVar2 = this.f4701b;
                return rVar2.a(new c((ParcelFileDescriptor) obj, rVar2.f4728d, rVar2.f4727c), i6, i9, hVar, r.f4723k);
        }
    }

    public final boolean b(Object obj, h hVar) {
        switch (this.f4700a) {
            case 0:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                this.f4701b.getClass();
                return true;
            default:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                String str = Build.MANUFACTURER;
                if ((("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) && parcelFileDescriptor.getStatSize() > 536870912) || "robolectric".equals(Build.FINGERPRINT)) {
                    return false;
                }
                return true;
        }
    }
}
