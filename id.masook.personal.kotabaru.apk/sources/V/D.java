package V;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public final class D implements View.OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public WindowInsetsCompat f5789a = null;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f5790b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0204n f5791c;

    public D(View view, C0204n nVar) {
        this.f5790b = view;
        this.f5791c = nVar;
    }

    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        WindowInsetsCompat s3 = WindowInsetsCompat.s(windowInsets, view);
        int i6 = Build.VERSION.SDK_INT;
        C0204n nVar = this.f5791c;
        if (i6 < 30) {
            E.a(windowInsets, this.f5790b);
            if (s3.equals(this.f5789a)) {
                return nVar.l(view, s3).q();
            }
        }
        this.f5789a = s3;
        WindowInsetsCompat l5 = nVar.l(view, s3);
        if (i6 >= 30) {
            return l5.q();
        }
        ViewCompat.Z(view);
        return l5.q();
    }
}
