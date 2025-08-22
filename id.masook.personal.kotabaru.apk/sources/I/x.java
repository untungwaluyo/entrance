package I;

import I4.w;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;

public final class x {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2128a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f2129b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f2130c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f2131d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public CharSequence f2132e;

    /* renamed from: f  reason: collision with root package name */
    public CharSequence f2133f;

    /* renamed from: g  reason: collision with root package name */
    public PendingIntent f2134g;

    /* renamed from: h  reason: collision with root package name */
    public IconCompat f2135h;

    /* renamed from: i  reason: collision with root package name */
    public int f2136i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f2137k = true;

    /* renamed from: l  reason: collision with root package name */
    public y f2138l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f2139m = false;

    /* renamed from: n  reason: collision with root package name */
    public Bundle f2140n;

    /* renamed from: o  reason: collision with root package name */
    public int f2141o = 0;

    /* renamed from: p  reason: collision with root package name */
    public int f2142p = 0;

    /* renamed from: q  reason: collision with root package name */
    public String f2143q;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f2144r;

    /* renamed from: s  reason: collision with root package name */
    public final Notification f2145s;

    /* renamed from: t  reason: collision with root package name */
    public final ArrayList f2146t;

    public x(Context context, String str) {
        Notification notification = new Notification();
        this.f2145s = notification;
        this.f2128a = context;
        this.f2143q = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.j = 0;
        this.f2146t = new ArrayList();
        this.f2144r = true;
    }

    public static CharSequence b(String str) {
        if (str != null && str.length() > 5120) {
            return str.subSequence(0, 5120);
        }
        return str;
    }

    public final Notification a() {
        Notification notification;
        Bundle bundle;
        w wVar = new w(this);
        x xVar = (x) wVar.f2685d;
        y yVar = xVar.f2138l;
        if (yVar != null) {
            yVar.j(wVar);
        }
        int i6 = Build.VERSION.SDK_INT;
        Notification.Builder builder = (Notification.Builder) wVar.f2684c;
        if (i6 >= 26) {
            notification = builder.build();
        } else if (i6 >= 24) {
            notification = builder.build();
        } else {
            builder.setExtras((Bundle) wVar.f2686e);
            notification = builder.build();
        }
        if (yVar != null) {
            xVar.f2138l.getClass();
        }
        if (!(yVar == null || (bundle = notification.extras) == null)) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", yVar.k());
        }
        return notification;
    }

    public final void c(boolean z9) {
        Notification notification = this.f2145s;
        if (z9) {
            notification.flags |= 16;
        } else {
            notification.flags &= -17;
        }
    }

    public final void d(Bitmap bitmap) {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f2128a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_width);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.compat_notification_large_icon_max_height);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double min = Math.min(((double) dimensionPixelSize) / ((double) Math.max(1, bitmap.getWidth())), ((double) dimensionPixelSize2) / ((double) Math.max(1, bitmap.getHeight())));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(((double) bitmap.getWidth()) * min), (int) Math.ceil(((double) bitmap.getHeight()) * min), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.f7220k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f7222b = bitmap;
            iconCompat = iconCompat2;
        }
        this.f2135h = iconCompat;
    }

    public final void e(y yVar) {
        if (this.f2138l != yVar) {
            this.f2138l = yVar;
            if (((x) yVar.f2148b) != this) {
                yVar.f2148b = this;
                e(yVar);
            }
        }
    }
}
