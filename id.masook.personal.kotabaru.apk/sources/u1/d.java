package U1;

import H1.l;
import J1.z;
import Q1.C0152d;
import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.b;
import d2.f;
import java.security.MessageDigest;

public final class d implements l {

    /* renamed from: b  reason: collision with root package name */
    public final l f5540b;

    public d(l lVar) {
        f.c(lVar, "Argument must not be null");
        this.f5540b = lVar;
    }

    public final void a(MessageDigest messageDigest) {
        this.f5540b.a(messageDigest);
    }

    public final z b(Context context, z zVar, int i6, int i9) {
        c cVar = (c) zVar.get();
        C0152d dVar = new C0152d(b.a(context).f9217a, ((g) cVar.f5531a.f5530b).f5558l);
        l lVar = this.f5540b;
        z b9 = lVar.b(context, dVar, i6, i9);
        if (!dVar.equals(b9)) {
            dVar.e();
        }
        ((g) cVar.f5531a.f5530b).c(lVar, (Bitmap) b9.get());
        return zVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f5540b.equals(((d) obj).f5540b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5540b.hashCode();
    }
}
