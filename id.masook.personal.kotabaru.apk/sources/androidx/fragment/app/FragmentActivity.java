package androidx.fragment.app;

import I.C0034c;
import I.C0035d;
import K5.h;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.C0315n;
import androidx.lifecycle.C0316o;
import androidx.lifecycle.C0324x;
import d.e;
import d.f;
import h0.C1015a;
import s0.C1689E;
import s0.C1690F;
import s0.C1709q;
import s0.M;
import s0.r;
import s0.s;

public class FragmentActivity extends ComponentActivity implements C0034c, C0035d {

    /* renamed from: y  reason: collision with root package name */
    public static final /* synthetic */ int f7540y = 0;

    /* renamed from: t  reason: collision with root package name */
    public final C1015a f7541t = new C1015a((Object) new s(this));

    /* renamed from: u  reason: collision with root package name */
    public final C0324x f7542u = new C0324x(this);

    /* renamed from: v  reason: collision with root package name */
    public boolean f7543v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f7544w;
    public boolean x = true;

    public FragmentActivity() {
        ((h) this.f6827d.f3556c).F("android:support:lifecycle", new e(this, 1));
        i(new r(this, 0));
        this.f6834l.add(new r(this, 1));
        j(new f(this, 1));
    }

    public static boolean o(C1689E e9) {
        FragmentActivity fragmentActivity;
        boolean z9 = false;
        for (C1709q qVar : e9.f22910c.l()) {
            if (qVar != null) {
                s sVar = qVar.f23107t;
                if (sVar == null) {
                    fragmentActivity = null;
                } else {
                    fragmentActivity = sVar.f23119e;
                }
                if (fragmentActivity != null) {
                    z9 |= o(qVar.m());
                }
                M m4 = qVar.f23085P;
                C0316o oVar = C0316o.f7629d;
                if (m4 != null) {
                    m4.c();
                    if (m4.f22975c.f7642d.compareTo(oVar) >= 0) {
                        qVar.f23085P.f22975c.g();
                        z9 = true;
                    }
                }
                if (qVar.f23084O.f7642d.compareTo(oVar) >= 0) {
                    qVar.f23084O.g();
                    z9 = true;
                }
            }
        }
        return z9;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x003a, code lost:
        if (r1.equals("--list-dumpables") == false) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0043, code lost:
        if (r1.equals("--dump-dumpable") == false) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004a, code lost:
        if (android.os.Build.VERSION.SDK_INT < 33) goto L_0x005d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void dump(java.lang.String r7, java.io.FileDescriptor r8, java.io.PrintWriter r9, java.lang.String[] r10) {
        /*
            r6 = this;
            super.dump(r7, r8, r9, r10)
            r0 = 0
            if (r10 == 0) goto L_0x005d
            int r1 = r10.length
            if (r1 != 0) goto L_0x000a
            goto L_0x005d
        L_0x000a:
            r1 = r10[r0]
            int r2 = r1.hashCode()
            switch(r2) {
                case -645125871: goto L_0x004d;
                case 100470631: goto L_0x003d;
                case 472614934: goto L_0x0034;
                case 1159329357: goto L_0x0024;
                case 1455016274: goto L_0x0014;
                default: goto L_0x0013;
            }
        L_0x0013:
            goto L_0x005d
        L_0x0014:
            java.lang.String r2 = "--autofill"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x001d
            goto L_0x005d
        L_0x001d:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r1 < r2) goto L_0x005d
            goto L_0x005c
        L_0x0024:
            java.lang.String r2 = "--contentcapture"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x002d
            goto L_0x005d
        L_0x002d:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 29
            if (r1 < r2) goto L_0x005d
            goto L_0x005c
        L_0x0034:
            java.lang.String r2 = "--list-dumpables"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0046
            goto L_0x005d
        L_0x003d:
            java.lang.String r2 = "--dump-dumpable"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0046
            goto L_0x005d
        L_0x0046:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 33
            if (r1 < r2) goto L_0x005d
            goto L_0x005c
        L_0x004d:
            java.lang.String r2 = "--translation"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L_0x0056
            goto L_0x005d
        L_0x0056:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r1 < r2) goto L_0x005d
        L_0x005c:
            return
        L_0x005d:
            r9.print(r7)
            java.lang.String r1 = "Local FragmentActivity "
            r9.print(r1)
            int r1 = java.lang.System.identityHashCode(r6)
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
            r9.print(r1)
            java.lang.String r1 = " State:"
            r9.println(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r7)
            java.lang.String r2 = "  "
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r9.print(r1)
            java.lang.String r2 = "mCreated="
            r9.print(r2)
            boolean r2 = r6.f7543v
            r9.print(r2)
            java.lang.String r2 = " mResumed="
            r9.print(r2)
            boolean r2 = r6.f7544w
            r9.print(r2)
            java.lang.String r2 = " mStopped="
            r9.print(r2)
            boolean r2 = r6.x
            r9.print(r2)
            android.app.Application r2 = r6.getApplication()
            if (r2 == 0) goto L_0x0119
            androidx.lifecycle.a0 r2 = r6.f()
            androidx.lifecycle.P r3 = y0.C1863a.f24366c
            java.lang.String r4 = "store"
            kotlin.jvm.internal.k.f(r2, r4)
            w0.a r4 = w0.C1808a.f23802b
            java.lang.String r5 = "defaultCreationExtras"
            kotlin.jvm.internal.k.f(r4, r5)
            q4.b r5 = new q4.b
            r5.<init>(r2, r3, r4)
            java.lang.Class<y0.a> r2 = y0.C1863a.class
            kotlin.jvm.internal.d r2 = kotlin.jvm.internal.u.a(r2)
            java.lang.String r3 = r2.c()
            if (r3 == 0) goto L_0x0111
            java.lang.String r4 = "androidx.lifecycle.ViewModelProvider.DefaultKey:"
            java.lang.String r3 = r4.concat(r3)
            androidx.lifecycle.X r2 = r5.m(r2, r3)
            y0.a r2 = (y0.C1863a) r2
            u.j r2 = r2.f24367b
            int r3 = r2.f23411c
            if (r3 <= 0) goto L_0x0119
            r9.print(r1)
            java.lang.String r3 = "Loaders:"
            r9.println(r3)
            int r3 = r2.f23411c
            if (r3 > 0) goto L_0x00ef
            goto L_0x0119
        L_0x00ef:
            java.lang.Object[] r7 = r2.f23410b
            r7 = r7[r0]
            if (r7 != 0) goto L_0x010b
            r9.print(r1)
            java.lang.String r7 = "  #"
            r9.print(r7)
            int[] r7 = r2.f23409a
            r7 = r7[r0]
            r9.print(r7)
            java.lang.String r7 = ": "
            r9.print(r7)
            r7 = 0
            throw r7
        L_0x010b:
            java.lang.ClassCastException r7 = new java.lang.ClassCastException
            r7.<init>()
            throw r7
        L_0x0111:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Local and anonymous classes can not be ViewModels"
            r7.<init>(r8)
            throw r7
        L_0x0119:
            h0.a r0 = r6.f7541t
            java.lang.Object r0 = r0.f16829a
            s0.s r0 = (s0.s) r0
            s0.F r0 = r0.f23118d
            r0.v(r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentActivity.dump(java.lang.String, java.io.FileDescriptor, java.io.PrintWriter, java.lang.String[]):void");
    }

    public final C1690F n() {
        return ((s) this.f7541t.f16829a).f23118d;
    }

    public void onActivityResult(int i6, int i9, Intent intent) {
        this.f7541t.g();
        super.onActivityResult(i6, i9, intent);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f7542u.d(C0315n.ON_CREATE);
        C1690F f9 = ((s) this.f7541t.f16829a).f23118d;
        f9.f22899E = false;
        f9.f22900F = false;
        f9.f22906L.f22946g = false;
        f9.t(1);
    }

    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View onCreateView = ((s) this.f7541t.f16829a).f23118d.f22913f.onCreateView(view, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(view, str, context, attributeSet) : onCreateView;
    }

    public void onDestroy() {
        super.onDestroy();
        ((s) this.f7541t.f16829a).f23118d.k();
        this.f7542u.d(C0315n.ON_DESTROY);
    }

    public boolean onMenuItemSelected(int i6, MenuItem menuItem) {
        if (super.onMenuItemSelected(i6, menuItem)) {
            return true;
        }
        if (i6 == 6) {
            return ((s) this.f7541t.f16829a).f23118d.i();
        }
        return false;
    }

    public void onPause() {
        super.onPause();
        this.f7544w = false;
        ((s) this.f7541t.f16829a).f23118d.t(5);
        this.f7542u.d(C0315n.ON_PAUSE);
    }

    public void onPostResume() {
        super.onPostResume();
        this.f7542u.d(C0315n.ON_RESUME);
        C1690F f9 = ((s) this.f7541t.f16829a).f23118d;
        f9.f22899E = false;
        f9.f22900F = false;
        f9.f22906L.f22946g = false;
        f9.t(7);
    }

    public final void onRequestPermissionsResult(int i6, String[] strArr, int[] iArr) {
        this.f7541t.g();
        super.onRequestPermissionsResult(i6, strArr, iArr);
    }

    public void onResume() {
        C1015a aVar = this.f7541t;
        aVar.g();
        super.onResume();
        this.f7544w = true;
        ((s) aVar.f16829a).f23118d.y(true);
    }

    public void onStart() {
        C1015a aVar = this.f7541t;
        aVar.g();
        super.onStart();
        this.x = false;
        boolean z9 = this.f7543v;
        s sVar = (s) aVar.f16829a;
        if (!z9) {
            this.f7543v = true;
            C1690F f9 = sVar.f23118d;
            f9.f22899E = false;
            f9.f22900F = false;
            f9.f22906L.f22946g = false;
            f9.t(4);
        }
        sVar.f23118d.y(true);
        this.f7542u.d(C0315n.ON_START);
        C1690F f10 = sVar.f23118d;
        f10.f22899E = false;
        f10.f22900F = false;
        f10.f22906L.f22946g = false;
        f10.t(5);
    }

    public final void onStateNotSaved() {
        this.f7541t.g();
    }

    public void onStop() {
        super.onStop();
        this.x = true;
        do {
        } while (o(n()));
        C1690F f9 = ((s) this.f7541t.f16829a).f23118d;
        f9.f22900F = true;
        f9.f22906L.f22946g = true;
        f9.t(4);
        this.f7542u.d(C0315n.ON_STOP);
    }

    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View onCreateView = ((s) this.f7541t.f16829a).f23118d.f22913f.onCreateView((View) null, str, context, attributeSet);
        return onCreateView == null ? super.onCreateView(str, context, attributeSet) : onCreateView;
    }
}
