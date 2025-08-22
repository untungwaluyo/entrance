package i;

import I0.Y;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.gms.internal.measurement.J1;
import d.l;

/* renamed from: i.z  reason: case insensitive filesystem */
public class C1099z extends l implements C1082i {

    /* renamed from: d  reason: collision with root package name */
    public C1097x f17410d;

    /* renamed from: e  reason: collision with root package name */
    public final C1098y f17411e;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C1099z(android.content.Context r5, int r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 2130903474(0x7f0301b2, float:1.7413767E38)
            if (r6 != 0) goto L_0x0015
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r3 = r5.getTheme()
            r3.resolveAttribute(r1, r2, r0)
            int r2 = r2.resourceId
            goto L_0x0016
        L_0x0015:
            r2 = r6
        L_0x0016:
            r4.<init>(r5, r2)
            i.y r2 = new i.y
            r2.<init>(r4)
            r4.f17411e = r2
            i.l r2 = r4.e()
            if (r6 != 0) goto L_0x0034
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.content.res.Resources$Theme r5 = r5.getTheme()
            r5.resolveAttribute(r1, r6, r0)
            int r6 = r6.resourceId
        L_0x0034:
            r5 = r2
            i.x r5 = (i.C1097x) r5
            r5.f17381T = r6
            r2.c()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: i.C1099z.<init>(android.content.Context, int):void");
    }

    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        C1097x xVar = (C1097x) e();
        xVar.u();
        ((ViewGroup) xVar.f17363A.findViewById(16908290)).addView(view, layoutParams);
        xVar.f17390m.a(xVar.f17389l.getCallback());
    }

    public final void dismiss() {
        super.dismiss();
        e().d();
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return J1.f(this.f17411e, getWindow().getDecorView(), this, keyEvent);
    }

    public final C1085l e() {
        if (this.f17410d == null) {
            Y y8 = C1085l.f17319a;
            this.f17410d = new C1097x(getContext(), getWindow(), this, this);
        }
        return this.f17410d;
    }

    public final boolean f(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public final View findViewById(int i6) {
        C1097x xVar = (C1097x) e();
        xVar.u();
        return xVar.f17389l.findViewById(i6);
    }

    public final void invalidateOptionsMenu() {
        e().a();
    }

    public void onCreate(Bundle bundle) {
        C1097x xVar = (C1097x) e();
        LayoutInflater from = LayoutInflater.from(xVar.f17388k);
        if (from.getFactory() == null) {
            from.setFactory2(xVar);
        } else {
            boolean z9 = from.getFactory2() instanceof C1097x;
        }
        super.onCreate(bundle);
        e().c();
    }

    public final void onStop() {
        super.onStop();
        C1097x xVar = (C1097x) e();
        xVar.B();
        A1 a12 = xVar.f17392o;
        if (a12 != null) {
            a12.C(false);
        }
    }

    public void setContentView(int i6) {
        d();
        e().g(i6);
    }

    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        e().j(charSequence);
    }

    public void setContentView(View view) {
        d();
        e().h(view);
    }

    public final void setTitle(int i6) {
        super.setTitle(i6);
        e().j(getContext().getString(i6));
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d();
        e().i(view, layoutParams);
    }
}
