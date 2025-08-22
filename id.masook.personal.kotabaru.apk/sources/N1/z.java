package N1;

import H1.h;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.net.URL;

public final class z implements r {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4260a;

    /* renamed from: b  reason: collision with root package name */
    public final r f4261b;

    public /* synthetic */ z(r rVar, int i6) {
        this.f4260a = i6;
        this.f4261b = rVar;
    }

    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        switch (this.f4260a) {
            case 0:
                String str = (String) obj;
                return true;
            default:
                URL url = (URL) obj;
                return true;
        }
    }

    public final q b(Object obj, int i6, int i9, h hVar) {
        Uri uri;
        switch (this.f4260a) {
            case 0:
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    uri = null;
                } else if (str.charAt(0) == '/') {
                    uri = Uri.fromFile(new File(str));
                } else {
                    Uri parse = Uri.parse(str);
                    if (parse.getScheme() == null) {
                        uri = Uri.fromFile(new File(str));
                    } else {
                        uri = parse;
                    }
                }
                if (uri == null) {
                    return null;
                }
                r rVar = this.f4261b;
                if (!rVar.a(uri)) {
                    return null;
                }
                return rVar.b(uri, i6, i9, hVar);
            default:
                return this.f4261b.b(new h((URL) obj), i6, i9, hVar);
        }
    }
}
