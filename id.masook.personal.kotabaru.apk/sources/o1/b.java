package O1;

import N1.r;
import N1.s;
import N1.x;
import android.content.Context;
import android.net.Uri;
import java.io.File;

public final class b implements s {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4461a;

    /* renamed from: b  reason: collision with root package name */
    public final Class f4462b;

    public b(Context context, Class cls) {
        this.f4461a = context;
        this.f4462b = cls;
    }

    public final r a(x xVar) {
        Class cls = this.f4462b;
        return new d(this.f4461a, xVar.b(File.class, cls), xVar.b(Uri.class, cls), cls);
    }
}
