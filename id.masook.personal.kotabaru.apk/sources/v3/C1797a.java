package v3;

import K5.e;
import android.content.Context;
import com.bumptech.glide.c;
import id.masook.personal.kotabaru.R;

/* renamed from: v3.a  reason: case insensitive filesystem */
public final class C1797a {

    /* renamed from: f  reason: collision with root package name */
    public static final int f23672f = ((int) Math.round(5.1000000000000005d));

    /* renamed from: a  reason: collision with root package name */
    public final boolean f23673a;

    /* renamed from: b  reason: collision with root package name */
    public final int f23674b;

    /* renamed from: c  reason: collision with root package name */
    public final int f23675c;

    /* renamed from: d  reason: collision with root package name */
    public final int f23676d;

    /* renamed from: e  reason: collision with root package name */
    public final float f23677e;

    public C1797a(Context context) {
        boolean n5 = c.n(context, R.attr.elevationOverlayEnabled, false);
        int n9 = e.n(context, R.attr.elevationOverlayColor, 0);
        int n10 = e.n(context, R.attr.elevationOverlayAccentColor, 0);
        int n11 = e.n(context, R.attr.colorSurface, 0);
        float f9 = context.getResources().getDisplayMetrics().density;
        this.f23673a = n5;
        this.f23674b = n9;
        this.f23675c = n10;
        this.f23676d = n11;
        this.f23677e = f9;
    }
}
