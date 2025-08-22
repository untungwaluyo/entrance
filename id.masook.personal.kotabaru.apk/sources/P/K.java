package p;

import I.C0032a;
import L.b;
import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextHelper;
import java.lang.ref.WeakReference;

public final class K extends b {

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f21688h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f21689i;
    public final /* synthetic */ WeakReference j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ AppCompatTextHelper f21690k;

    public K(AppCompatTextHelper appCompatTextHelper, int i6, int i9, WeakReference weakReference) {
        this.f21690k = appCompatTextHelper;
        this.f21688h = i6;
        this.f21689i = i9;
        this.j = weakReference;
    }

    public final void i(Typeface typeface) {
        int i6;
        boolean z9;
        if (Build.VERSION.SDK_INT >= 28 && (i6 = this.f21688h) != -1) {
            if ((this.f21689i & 2) != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            typeface = O.a(typeface, i6, z9);
        }
        AppCompatTextHelper appCompatTextHelper = this.f21690k;
        if (appCompatTextHelper.f6986m) {
            appCompatTextHelper.f6985l = typeface;
            TextView textView = (TextView) this.j.get();
            if (textView == null) {
                return;
            }
            if (textView.isAttachedToWindow()) {
                textView.post(new C0032a(appCompatTextHelper.j, 3, textView, typeface));
            } else {
                textView.setTypeface(typeface, appCompatTextHelper.j);
            }
        }
    }

    public final void h(int i6) {
    }
}
