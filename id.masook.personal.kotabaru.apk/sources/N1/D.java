package N1;

import H1.h;
import android.net.Uri;
import c2.b;
import com.bumptech.glide.load.data.a;
import com.bumptech.glide.load.data.e;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class D implements r {

    /* renamed from: b  reason: collision with root package name */
    public static final Set f4195b = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"file", "content", "android.resource"})));

    /* renamed from: a  reason: collision with root package name */
    public final Object f4196a;

    public D(C c9) {
        this.f4196a = c9;
    }

    public final boolean a(Object obj) {
        return f4195b.contains(((Uri) obj).getScheme());
    }

    public final q b(Object obj, int i6, int i9, h hVar) {
        e eVar;
        Uri uri = (Uri) obj;
        b bVar = new b(uri);
        C c9 = (C) this.f4196a;
        switch (c9.f4193a) {
            case 0:
                eVar = new a(c9.f4194b, uri, 0);
                break;
            case 1:
                eVar = new a(c9.f4194b, uri, 1);
                break;
            default:
                eVar = new com.bumptech.glide.load.data.b(1, uri, c9.f4194b);
                break;
        }
        return new q(bVar, eVar);
    }
}
