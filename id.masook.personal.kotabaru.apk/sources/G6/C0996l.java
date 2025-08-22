package g6;

import android.util.SparseIntArray;
import id.masook.personal.kotabaru.R;

/* renamed from: g6.l  reason: case insensitive filesystem */
public final class C0996l extends C0995k {

    /* renamed from: C  reason: collision with root package name */
    public static final SparseIntArray f16639C;

    /* renamed from: B  reason: collision with root package name */
    public long f16640B = -1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f16639C = sparseIntArray;
        sparseIntArray.put(R.id.clLoginDialog, 1);
        sparseIntArray.put(R.id.imgLogo, 2);
        sparseIntArray.put(R.id.txtWarningWrapper, 3);
        sparseIntArray.put(R.id.icInformation, 4);
        sparseIntArray.put(R.id.txtWarning, 5);
        sparseIntArray.put(R.id.tiLoginUsername, 6);
        sparseIntArray.put(R.id.etLoginUsername, 7);
        sparseIntArray.put(R.id.tiLoginPassword, 8);
        sparseIntArray.put(R.id.etLoginPassword, 9);
        sparseIntArray.put(R.id.tvLupaKataSandiLink, 10);
        sparseIntArray.put(R.id.btnLogin, 11);
        sparseIntArray.put(R.id.tvLinkAktivasi, 12);
        sparseIntArray.put(R.id.poweredByTitleLeftLine, 13);
        sparseIntArray.put(R.id.poweredByTitle, 14);
        sparseIntArray.put(R.id.poweredByTitleRightLine, 15);
        sparseIntArray.put(R.id.logo_zoom, 16);
        sparseIntArray.put(R.id.logo_masook, 17);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C0996l(android.view.View r14) {
        /*
            r13 = this;
            android.util.SparseIntArray r0 = f16639C
            r1 = 18
            r2 = 0
            java.lang.Object[] r0 = d0.g.C(r14, r1, r2, r0)
            r1 = 11
            r1 = r0[r1]
            r6 = r1
            com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton r6 = (com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton) r6
            r1 = 1
            r1 = r0[r1]
            androidx.appcompat.widget.LinearLayoutCompat r1 = (androidx.appcompat.widget.LinearLayoutCompat) r1
            r1 = 9
            r1 = r0[r1]
            r7 = r1
            com.google.android.material.textfield.TextInputEditText r7 = (com.google.android.material.textfield.TextInputEditText) r7
            r1 = 7
            r1 = r0[r1]
            r8 = r1
            com.google.android.material.textfield.TextInputEditText r8 = (com.google.android.material.textfield.TextInputEditText) r8
            r1 = 4
            r1 = r0[r1]
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r1 = 2
            r1 = r0[r1]
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r1 = 17
            r1 = r0[r1]
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r1 = 16
            r1 = r0[r1]
            android.widget.ImageView r1 = (android.widget.ImageView) r1
            r1 = 14
            r1 = r0[r1]
            android.widget.TextView r1 = (android.widget.TextView) r1
            r1 = 13
            r1 = r0[r1]
            android.view.View r1 = (android.view.View) r1
            r1 = 15
            r1 = r0[r1]
            android.view.View r1 = (android.view.View) r1
            r1 = 8
            r1 = r0[r1]
            com.google.android.material.textfield.TextInputLayout r1 = (com.google.android.material.textfield.TextInputLayout) r1
            r1 = 6
            r1 = r0[r1]
            com.google.android.material.textfield.TextInputLayout r1 = (com.google.android.material.textfield.TextInputLayout) r1
            r1 = 12
            r1 = r0[r1]
            r9 = r1
            android.widget.TextView r9 = (android.widget.TextView) r9
            r1 = 10
            r1 = r0[r1]
            r10 = r1
            android.widget.TextView r10 = (android.widget.TextView) r10
            r1 = 5
            r1 = r0[r1]
            r11 = r1
            android.widget.TextView r11 = (android.widget.TextView) r11
            r1 = 3
            r1 = r0[r1]
            r12 = r1
            androidx.appcompat.widget.LinearLayoutCompat r12 = (androidx.appcompat.widget.LinearLayoutCompat) r12
            r4 = 0
            r3 = r13
            r5 = r14
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r3 = -1
            r13.f16640B = r3
            r1 = 0
            r0 = r0[r1]
            androidx.appcompat.widget.LinearLayoutCompat r0 = (androidx.appcompat.widget.LinearLayoutCompat) r0
            r0.setTag(r2)
            r13.F(r14)
            r13.A()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g6.C0996l.<init>(android.view.View):void");
    }

    public final void A() {
        synchronized (this) {
            this.f16640B = 2;
        }
        D();
    }

    public final void v() {
        synchronized (this) {
            this.f16640B = 0;
        }
    }

    public final boolean y() {
        synchronized (this) {
            try {
                if (this.f16640B != 0) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
