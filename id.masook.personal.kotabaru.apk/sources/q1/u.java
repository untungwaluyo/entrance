package Q1;

import H1.l;
import J1.z;
import K1.a;
import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.b;
import java.security.MessageDigest;

public final class u implements l {

    /* renamed from: b  reason: collision with root package name */
    public final l f4731b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f4732c;

    public u(l lVar, boolean z9) {
        this.f4731b = lVar;
        this.f4732c = z9;
    }

    public final void a(MessageDigest messageDigest) {
        this.f4731b.a(messageDigest);
    }

    public final z b(Context context, z zVar, int i6, int i9) {
        a aVar = b.a(context).f9217a;
        Drawable drawable = (Drawable) zVar.get();
        C0152d a3 = t.a(aVar, drawable, i6, i9);
        if (a3 != null) {
            z b9 = this.f4731b.b(context, a3, i6, i9);
            if (!b9.equals(a3)) {
                return new C0152d(context.getResources(), b9);
            }
            b9.e();
            return zVar;
        } else if (!this.f4732c) {
            return zVar;
        } else {
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            return this.f4731b.equals(((u) obj).f4731b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4731b.hashCode();
    }
}
