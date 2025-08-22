package J1;

import H3.a;
import M.c;
import T.e;
import T.f;
import V.n0;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.gms.internal.measurement.N1;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import i.C1068E;
import j4.i;
import j4.j;
import o.k;
import o.v;
import p.C1523f;
import p.C1533k;
import y3.D;
import y3.F;
import y3.G;

public final class C implements v, j, F {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2956a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f2957b;

    public C(Uri uri, boolean z9, boolean z10) {
        this.f2957b = uri;
        this.f2956a = z9;
    }

    public void a(i iVar, int i6) {
        boolean z9 = this.f2956a;
        StringBuilder sb = (StringBuilder) this.f2957b;
        if (z9) {
            this.f2956a = false;
        } else {
            sb.append(", ");
        }
        sb.append(i6);
    }

    public void b(k kVar, boolean z9) {
        C1533k kVar2;
        if (!this.f2956a) {
            this.f2956a = true;
            C1068E e9 = (C1068E) this.f2957b;
            ActionMenuView actionMenuView = e9.f17229b.f21772a.f7124a;
            if (!(actionMenuView == null || (kVar2 = actionMenuView.f6935t) == null)) {
                kVar2.c();
                C1523f fVar = kVar2.f21842u;
                if (fVar != null && fVar.b()) {
                    fVar.f21130i.dismiss();
                }
            }
            e9.f17230c.onPanelClosed(108, kVar);
            this.f2956a = false;
        }
    }

    public WindowInsetsCompat c(View view, WindowInsetsCompat windowInsetsCompat, G g5) {
        boolean z9;
        int i6;
        int i9;
        int i10;
        int i11;
        int i12;
        c e9 = windowInsetsCompat.e(n0.d());
        c e10 = windowInsetsCompat.e(n0.c());
        int i13 = e9.f3878b;
        BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f2957b;
        bottomSheetBehavior.f13866w = i13;
        boolean g9 = D.g(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        if (bottomSheetBehavior.f13853o) {
            int h5 = windowInsetsCompat.h();
            bottomSheetBehavior.f13865v = h5;
            paddingBottom = h5 + g5.f24398d;
        }
        if (bottomSheetBehavior.f13854p) {
            if (g9) {
                i12 = g5.f24397c;
            } else {
                i12 = g5.f24395a;
            }
            paddingLeft = i12 + e9.f3877a;
        }
        if (bottomSheetBehavior.f13856q) {
            if (g9) {
                i11 = g5.f24395a;
            } else {
                i11 = g5.f24397c;
            }
            paddingRight = i11 + e9.f3879c;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        boolean z10 = true;
        if (!bottomSheetBehavior.f13860s || marginLayoutParams.leftMargin == (i10 = e9.f3877a)) {
            z9 = false;
        } else {
            marginLayoutParams.leftMargin = i10;
            z9 = true;
        }
        if (bottomSheetBehavior.f13862t && marginLayoutParams.rightMargin != (i9 = e9.f3879c)) {
            marginLayoutParams.rightMargin = i9;
            z9 = true;
        }
        if (!bottomSheetBehavior.f13864u || marginLayoutParams.topMargin == (i6 = e9.f3878b)) {
            z10 = z9;
        } else {
            marginLayoutParams.topMargin = i6;
        }
        if (z10) {
            view.setLayoutParams(marginLayoutParams);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        boolean z11 = this.f2956a;
        if (z11) {
            bottomSheetBehavior.f13851m = e10.f3880d;
        }
        if (bottomSheetBehavior.f13853o || z11) {
            bottomSheetBehavior.O();
        }
        return windowInsetsCompat;
    }

    public boolean d() {
        return this.f2956a;
    }

    public boolean e(CharSequence charSequence, int i6) {
        if (charSequence == null || i6 < 0 || charSequence.length() - i6 < 0) {
            throw new IllegalArgumentException();
        } else if (((e) this.f2957b) == null) {
            return d();
        } else {
            char c9 = 2;
            for (int i9 = 0; i9 < i6 && c9 == 2; i9++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i9));
                C c10 = f.f5411a;
                if (directionality != 0) {
                    if (!(directionality == 1 || directionality == 2)) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                break;
                            case 16:
                            case 17:
                                break;
                            default:
                                c9 = 2;
                                break;
                        }
                    }
                    c9 = 0;
                }
                c9 = 1;
            }
            if (c9 == 0) {
                return true;
            }
            if (c9 != 1) {
                return d();
            }
            return false;
        }
    }

    public synchronized void f(z zVar, boolean z9) {
        try {
            if (!this.f2956a) {
                if (!z9) {
                    this.f2956a = true;
                    zVar.e();
                    this.f2956a = false;
                }
            }
            ((Handler) this.f2957b).obtainMessage(1, zVar).sendToTarget();
        } catch (Throwable th) {
            while (true) {
                throw th;
            }
        }
    }

    public N1 g(long j, String str) {
        Long valueOf = Long.valueOf(j);
        Object obj = N1.f13295g;
        return new N1(this, str, valueOf, 0);
    }

    public N1 h(String str, boolean z9) {
        Boolean valueOf = Boolean.valueOf(z9);
        Object obj = N1.f13295g;
        return new N1(this, str, valueOf, 1);
    }

    public boolean i(k kVar) {
        ((C1068E) this.f2957b).f17230c.onMenuOpened(108, kVar);
        return true;
    }

    public N1 j(String str, String str2) {
        Object obj = N1.f13295g;
        return new N1(this, str, str2, 3);
    }

    public /* synthetic */ C(Object obj) {
        this.f2957b = obj;
    }

    public C() {
        this.f2957b = new Handler(Looper.getMainLooper(), new a(1));
    }

    public C(boolean z9, String[] strArr) {
        this.f2956a = z9;
        this.f2957b = strArr;
    }

    public C(e eVar, boolean z9) {
        this((Object) eVar);
        this.f2956a = z9;
    }

    public C(StringBuilder sb) {
        this.f2957b = sb;
        this.f2956a = true;
    }

    public C(BottomSheetBehavior bottomSheetBehavior, boolean z9) {
        this.f2957b = bottomSheetBehavior;
        this.f2956a = z9;
    }
}
