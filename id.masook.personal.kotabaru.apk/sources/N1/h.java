package N1;

import H1.e;
import android.net.Uri;
import android.text.TextUtils;
import d2.f;
import java.net.URL;
import java.security.MessageDigest;

public final class h implements e {

    /* renamed from: b  reason: collision with root package name */
    public final l f4215b;

    /* renamed from: c  reason: collision with root package name */
    public final URL f4216c;

    /* renamed from: d  reason: collision with root package name */
    public final String f4217d;

    /* renamed from: e  reason: collision with root package name */
    public String f4218e;

    /* renamed from: f  reason: collision with root package name */
    public URL f4219f;

    /* renamed from: g  reason: collision with root package name */
    public volatile byte[] f4220g;

    /* renamed from: h  reason: collision with root package name */
    public int f4221h;

    public h(URL url) {
        l lVar = i.f4222a;
        f.c(url, "Argument must not be null");
        this.f4216c = url;
        this.f4217d = null;
        f.c(lVar, "Argument must not be null");
        this.f4215b = lVar;
    }

    public final void a(MessageDigest messageDigest) {
        if (this.f4220g == null) {
            this.f4220g = c().getBytes(e.f1874a);
        }
        messageDigest.update(this.f4220g);
    }

    public final String c() {
        String str = this.f4217d;
        if (str != null) {
            return str;
        }
        URL url = this.f4216c;
        f.c(url, "Argument must not be null");
        return url.toString();
    }

    public final String d() {
        if (TextUtils.isEmpty(this.f4218e)) {
            String str = this.f4217d;
            if (TextUtils.isEmpty(str)) {
                URL url = this.f4216c;
                f.c(url, "Argument must not be null");
                str = url.toString();
            }
            this.f4218e = Uri.encode(str, "@#&=*+-_.,:!?()/~'%;$");
        }
        return this.f4218e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (!c().equals(hVar.c()) || !this.f4215b.equals(hVar.f4215b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        if (this.f4221h == 0) {
            int hashCode = c().hashCode();
            this.f4221h = hashCode;
            this.f4221h = this.f4215b.f4226b.hashCode() + (hashCode * 31);
        }
        return this.f4221h;
    }

    public final String toString() {
        return c();
    }

    public h(String str, l lVar) {
        this.f4216c = null;
        if (!TextUtils.isEmpty(str)) {
            this.f4217d = str;
            f.c(lVar, "Argument must not be null");
            this.f4215b = lVar;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}
