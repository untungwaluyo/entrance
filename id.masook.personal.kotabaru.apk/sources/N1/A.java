package N1;

import G1.c;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;

public final class A implements s {

    /* renamed from: b  reason: collision with root package name */
    public static final A f4189b = new A(0);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4190a;

    public /* synthetic */ A(int i6) {
        this.f4190a = i6;
    }

    public final r a(x xVar) {
        switch (this.f4190a) {
            case 0:
                return B.f4191b;
            case 1:
                return new c(new C0146c(0), 1);
            case 2:
                return new c(new C0146c(1), 1);
            case 3:
                return new B(1);
            case 4:
                return new z(xVar.b(Uri.class, AssetFileDescriptor.class), 0);
            case 5:
                return new z(xVar.b(Uri.class, ParcelFileDescriptor.class), 0);
            case 6:
                return new z(xVar.b(Uri.class, InputStream.class), 0);
            default:
                return new E(xVar.b(h.class, InputStream.class));
        }
    }
}
