package V;

import J7.f;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.a;

public final class A extends f {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5787e;

    public A(int i6, Class cls, int i9, int i10, int i11) {
        this.f5787e = i11;
        this.f3200a = i6;
        this.f3203d = cls;
        this.f3202c = i9;
        this.f3201b = i10;
    }

    public final Object c(View view) {
        switch (this.f5787e) {
            case 0:
                return Boolean.valueOf(a.c(view));
            case 1:
                return a.a(view);
            case 2:
                return J.b(view);
            default:
                return Boolean.valueOf(a.b(view));
        }
    }

    public final void d(View view, Object obj) {
        switch (this.f5787e) {
            case 0:
                a.f(view, ((Boolean) obj).booleanValue());
                return;
            case 1:
                a.e(view, (CharSequence) obj);
                return;
            case 2:
                J.c(view, (CharSequence) obj);
                return;
            default:
                a.d(view, ((Boolean) obj).booleanValue());
                return;
        }
    }

    public final boolean g(Object obj, Object obj2) {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        switch (this.f5787e) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                boolean z13 = false;
                if (bool == null || !bool.booleanValue()) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                if (bool2 == null || !bool2.booleanValue()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z9 == z10) {
                    z13 = true;
                }
                return !z13;
            case 1:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            case 2:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                boolean z14 = false;
                if (bool3 == null || !bool3.booleanValue()) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (bool4 == null || !bool4.booleanValue()) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                if (z11 == z12) {
                    z14 = true;
                }
                return !z14;
        }
    }
}
