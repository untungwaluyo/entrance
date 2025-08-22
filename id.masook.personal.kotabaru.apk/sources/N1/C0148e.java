package N1;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import java.io.InputStream;

/* renamed from: N1.e  reason: case insensitive filesystem */
public final class C0148e implements s {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4207a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f4208b;

    public /* synthetic */ C0148e(Context context, int i6) {
        this.f4207a = i6;
        this.f4208b = context;
    }

    public final r a(x xVar) {
        switch (this.f4207a) {
            case 0:
                return new C0145b(this.f4208b, this);
            case 1:
                return new C0145b(this.f4208b, this);
            case 2:
                return new C0145b(this.f4208b, this);
            case 3:
                return new n(this.f4208b, 0);
            case 4:
                return new C0145b(this.f4208b, xVar.b(Integer.class, AssetFileDescriptor.class));
            case 5:
                return new C0145b(this.f4208b, xVar.b(Integer.class, InputStream.class));
            case 6:
                return new n(this.f4208b, 1);
            default:
                return new n(this.f4208b, 2);
        }
    }
}
