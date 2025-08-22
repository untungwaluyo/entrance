package W6;

import a.C0252a;
import c1.K;
import com.bumptech.glide.c;
import d8.k;
import java.io.File;
import q8.C1622F;
import q8.C1624H;
import q8.C1625I;
import q8.C1659y;
import q8.C1660z;

public final class f {
    public static C1624H a(String str) {
        int i6 = C1625I.f22463a;
        k kVar = C1659y.f22632e;
        return c.e(str, C0252a.v("text/plain"));
    }

    public static C1660z b(File file, String str) {
        int i6 = C1625I.f22463a;
        k kVar = C1659y.f22632e;
        return K.h(str, file.getName(), new C1622F(C0252a.v("image/*"), file));
    }
}
