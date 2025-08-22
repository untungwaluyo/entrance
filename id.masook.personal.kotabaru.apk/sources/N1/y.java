package N1;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import java.io.InputStream;

public final class y implements s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4258a;

    /* renamed from: b  reason: collision with root package name */
    public final Resources f4259b;

    public /* synthetic */ y(Resources resources, int i6) {
        this.f4258a = i6;
        this.f4259b = resources;
    }

    public final r a(x xVar) {
        switch (this.f4258a) {
            case 0:
                return new C0145b(this.f4259b, xVar.b(Uri.class, AssetFileDescriptor.class));
            case 1:
                return new C0145b(this.f4259b, xVar.b(Uri.class, InputStream.class));
            default:
                return new C0145b(this.f4259b, (r) B.f4191b);
        }
    }
}
