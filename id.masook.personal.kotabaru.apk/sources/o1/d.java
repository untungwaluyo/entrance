package O1;

import H1.h;
import N1.q;
import N1.r;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import c2.b;
import v7.C1806a;

public final class d implements r {

    /* renamed from: a  reason: collision with root package name */
    public final Context f4473a;

    /* renamed from: b  reason: collision with root package name */
    public final r f4474b;

    /* renamed from: c  reason: collision with root package name */
    public final r f4475c;

    /* renamed from: d  reason: collision with root package name */
    public final Class f4476d;

    public d(Context context, r rVar, r rVar2, Class cls) {
        this.f4473a = context.getApplicationContext();
        this.f4474b = rVar;
        this.f4475c = rVar2;
        this.f4476d = cls;
    }

    public final boolean a(Object obj) {
        Uri uri = (Uri) obj;
        if (Build.VERSION.SDK_INT < 29 || !C1806a.i(uri)) {
            return false;
        }
        return true;
    }

    public final q b(Object obj, int i6, int i9, h hVar) {
        Uri uri = (Uri) obj;
        return new q(new b(uri), new c(this.f4473a, this.f4474b, this.f4475c, uri, i6, i9, hVar, this.f4476d));
    }
}
