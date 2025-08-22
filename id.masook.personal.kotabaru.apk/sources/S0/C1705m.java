package s0;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import d.l;
import id.masook.personal.kotabaru.R;
import io.sentry.android.replay.capture.c;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;

/* renamed from: s0.m  reason: case insensitive filesystem */
public class C1705m extends C1709q implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: V  reason: collision with root package name */
    public Handler f23043V;

    /* renamed from: W  reason: collision with root package name */
    public final c f23044W = new c(this, 11);

    /* renamed from: X  reason: collision with root package name */
    public final C1701i f23045X = new C1701i(this);

    /* renamed from: Y  reason: collision with root package name */
    public final C1702j f23046Y = new C1702j(this);

    /* renamed from: Z  reason: collision with root package name */
    public int f23047Z = 0;

    /* renamed from: p0  reason: collision with root package name */
    public int f23048p0 = 0;

    /* renamed from: q0  reason: collision with root package name */
    public boolean f23049q0 = true;

    /* renamed from: r0  reason: collision with root package name */
    public boolean f23050r0 = true;

    /* renamed from: s0  reason: collision with root package name */
    public int f23051s0 = -1;

    /* renamed from: t0  reason: collision with root package name */
    public boolean f23052t0;

    /* renamed from: u0  reason: collision with root package name */
    public final C1703k f23053u0 = new C1703k(this);
    public Dialog v0;

    /* renamed from: w0  reason: collision with root package name */
    public boolean f23054w0;

    /* renamed from: x0  reason: collision with root package name */
    public boolean f23055x0;

    /* renamed from: y0  reason: collision with root package name */
    public boolean f23056y0;
    public boolean z0 = false;

    public void A(FragmentActivity fragmentActivity) {
        super.A(fragmentActivity);
        this.Q.e(this.f23053u0);
        if (!this.f23056y0) {
            this.f23055x0 = false;
        }
    }

    public void B(Bundle bundle) {
        boolean z9;
        super.B(bundle);
        this.f23043V = new Handler();
        if (this.x == 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f23050r0 = z9;
        if (bundle != null) {
            this.f23047Z = bundle.getInt("android:style", 0);
            this.f23048p0 = bundle.getInt("android:theme", 0);
            this.f23049q0 = bundle.getBoolean("android:cancelable", true);
            this.f23050r0 = bundle.getBoolean("android:showsDialog", this.f23050r0);
            this.f23051s0 = bundle.getInt("android:backStackId", -1);
        }
    }

    public void E() {
        this.f23074E = true;
        Dialog dialog = this.v0;
        if (dialog != null) {
            this.f23054w0 = true;
            dialog.setOnDismissListener((DialogInterface.OnDismissListener) null);
            this.v0.dismiss();
            if (!this.f23055x0) {
                onDismiss(this.v0);
            }
            this.v0 = null;
            this.z0 = false;
        }
    }

    public final void F() {
        this.f23074E = true;
        if (!this.f23056y0 && !this.f23055x0) {
            this.f23055x0 = true;
        }
        this.Q.i(this.f23053u0);
    }

    public final LayoutInflater G(Bundle bundle) {
        LayoutInflater G9 = super.G(bundle);
        boolean z9 = this.f23050r0;
        if (!z9 || this.f23052t0) {
            if (Log.isLoggable("FragmentManager", 2)) {
                toString();
            }
            return G9;
        }
        if (z9 && !this.z0) {
            try {
                this.f23052t0 = true;
                Dialog b02 = b0();
                this.v0 = b02;
                if (this.f23050r0) {
                    d0(b02, this.f23047Z);
                    Context n5 = n();
                    if (n5 instanceof Activity) {
                        this.v0.setOwnerActivity((Activity) n5);
                    }
                    this.v0.setCancelable(this.f23049q0);
                    this.v0.setOnCancelListener(this.f23045X);
                    this.v0.setOnDismissListener(this.f23046Y);
                    this.z0 = true;
                } else {
                    this.v0 = null;
                }
            } finally {
                this.f23052t0 = false;
            }
        }
        if (Log.isLoggable("FragmentManager", 2)) {
            toString();
        }
        Dialog dialog = this.v0;
        if (dialog != null) {
            return G9.cloneInContext(dialog.getContext());
        }
        return G9;
    }

    public void J(Bundle bundle) {
        Dialog dialog = this.v0;
        if (dialog != null) {
            Bundle onSaveInstanceState = dialog.onSaveInstanceState();
            onSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", onSaveInstanceState);
        }
        int i6 = this.f23047Z;
        if (i6 != 0) {
            bundle.putInt("android:style", i6);
        }
        int i9 = this.f23048p0;
        if (i9 != 0) {
            bundle.putInt("android:theme", i9);
        }
        boolean z9 = this.f23049q0;
        if (!z9) {
            bundle.putBoolean("android:cancelable", z9);
        }
        boolean z10 = this.f23050r0;
        if (!z10) {
            bundle.putBoolean("android:showsDialog", z10);
        }
        int i10 = this.f23051s0;
        if (i10 != -1) {
            bundle.putInt("android:backStackId", i10);
        }
    }

    public void K() {
        this.f23074E = true;
        Dialog dialog = this.v0;
        if (dialog != null) {
            this.f23054w0 = false;
            dialog.show();
            View decorView = this.v0.getWindow().getDecorView();
            k.f(decorView, "<this>");
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    public void L() {
        this.f23074E = true;
        Dialog dialog = this.v0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    public final void N(Bundle bundle) {
        Bundle bundle2;
        this.f23074E = true;
        if (this.v0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.v0.onRestoreInstanceState(bundle2);
        }
    }

    public final void O(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.O(layoutInflater, viewGroup, bundle);
        if (this.f23076G == null && this.v0 != null && bundle != null && (bundle2 = bundle.getBundle("android:savedDialogState")) != null) {
            this.v0.onRestoreInstanceState(bundle2);
        }
    }

    public void Z() {
        a0(true, false);
    }

    public final void a0(boolean z9, boolean z10) {
        if (!this.f23055x0) {
            this.f23055x0 = true;
            this.f23056y0 = false;
            Dialog dialog = this.v0;
            if (dialog != null) {
                dialog.setOnDismissListener((DialogInterface.OnDismissListener) null);
                this.v0.dismiss();
                if (!z10) {
                    if (Looper.myLooper() == this.f23043V.getLooper()) {
                        onDismiss(this.v0);
                    } else {
                        this.f23043V.post(this.f23044W);
                    }
                }
            }
            this.f23054w0 = true;
            if (this.f23051s0 >= 0) {
                C1689E p5 = p();
                int i6 = this.f23051s0;
                if (i6 >= 0) {
                    p5.w(new C1688D(p5, i6), z9);
                    this.f23051s0 = -1;
                    return;
                }
                throw new IllegalArgumentException(j.e(i6, "Bad id: "));
            }
            C1693a aVar = new C1693a(p());
            aVar.f23002o = true;
            C1689E e9 = this.f23106s;
            if (e9 == null || e9 == aVar.f23003p) {
                aVar.b(new L(3, this));
                if (z9) {
                    aVar.d(true);
                } else {
                    aVar.d(false);
                }
            } else {
                throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
            }
        }
    }

    public Dialog b0() {
        if (Log.isLoggable("FragmentManager", 3)) {
            toString();
        }
        return new l(R(), this.f23048p0);
    }

    public final void c0(int i6) {
        if (Log.isLoggable("FragmentManager", 2)) {
            toString();
        }
        this.f23047Z = 0;
        if (i6 != 0) {
            this.f23048p0 = i6;
        }
    }

    public void d0(Dialog dialog, int i6) {
        if (!(i6 == 1 || i6 == 2)) {
            if (i6 == 3) {
                Window window = dialog.getWindow();
                if (window != null) {
                    window.addFlags(24);
                }
            } else {
                return;
            }
        }
        dialog.requestWindowFeature(1);
    }

    public final void e0(C1693a aVar, String str) {
        this.f23055x0 = false;
        this.f23056y0 = true;
        aVar.e(0, this, str, 1);
        this.f23054w0 = false;
        this.f23051s0 = aVar.d(false);
    }

    public void f0(C1690F f9, String str) {
        this.f23055x0 = false;
        this.f23056y0 = true;
        f9.getClass();
        C1693a aVar = new C1693a(f9);
        aVar.f23002o = true;
        aVar.e(0, this, str, 1);
        aVar.d(false);
    }

    public final u i() {
        return new C1704l(this, new C1707o(this));
    }

    public void onDismiss(DialogInterface dialogInterface) {
        if (!this.f23054w0) {
            if (Log.isLoggable("FragmentManager", 3)) {
                toString();
            }
            a0(true, true);
        }
    }

    public final void y() {
        this.f23074E = true;
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
