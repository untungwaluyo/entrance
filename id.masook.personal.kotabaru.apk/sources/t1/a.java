package t1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.Map;
import p1.w;

public final class a {

    /* renamed from: d  reason: collision with root package name */
    public static final Object f23341d = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final Context f23342a;

    /* renamed from: b  reason: collision with root package name */
    public final String f23343b;

    /* renamed from: c  reason: collision with root package name */
    public final Map f23344c;

    public a(Drawable.Callback callback, String str, Map map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.f23343b = str;
        } else {
            this.f23343b = str.concat("/");
        }
        this.f23344c = map;
        if (!(callback instanceof View)) {
            this.f23342a = null;
        } else {
            this.f23342a = ((View) callback).getContext().getApplicationContext();
        }
    }

    public final void a(String str, Bitmap bitmap) {
        synchronized (f23341d) {
            ((w) this.f23344c.get(str)).f22098f = bitmap;
        }
    }
}
