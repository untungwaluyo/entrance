package N1;

import H1.h;
import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public final class E implements r {

    /* renamed from: b  reason: collision with root package name */
    public static final Set f4197b = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"http", "https"})));

    /* renamed from: a  reason: collision with root package name */
    public final r f4198a;

    public E(r rVar) {
        this.f4198a = rVar;
    }

    public final boolean a(Object obj) {
        return f4197b.contains(((Uri) obj).getScheme());
    }

    public final q b(Object obj, int i6, int i9, h hVar) {
        return this.f4198a.b(new h(((Uri) obj).toString(), i.f4222a), i6, i9, hVar);
    }
}
