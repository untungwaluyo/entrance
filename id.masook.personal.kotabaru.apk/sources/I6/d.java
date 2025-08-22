package I6;

import android.view.View;

public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2710a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f2711b;

    public /* synthetic */ d(f fVar, int i6) {
        this.f2710a = i6;
        this.f2711b = fVar;
    }

    /* JADX WARNING: type inference failed for: r1v25, types: [I6.z, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0119  */
    /* JADX WARNING: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onClick(android.view.View r11) {
        /*
            r10 = this;
            int r11 = r10.f2710a
            switch(r11) {
                case 0: goto L_0x01cf;
                case 1: goto L_0x01c1;
                case 2: goto L_0x01b3;
                case 3: goto L_0x0147;
                case 4: goto L_0x0132;
                case 5: goto L_0x011d;
                default: goto L_0x0005;
            }
        L_0x0005:
            I6.f r11 = r10.f2711b
            g6.b r0 = r11.f2715C0
            kotlin.jvm.internal.k.c(r0)
            android.widget.CheckBox r0 = r0.f16531f
            boolean r0 = r0.isChecked()
            java.util.ArrayList r1 = r11.f2720H0
            r2 = 1
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 0
            if (r0 != 0) goto L_0x0055
            g6.b r0 = r11.f2715C0
            kotlin.jvm.internal.k.c(r0)
            android.view.View r0 = r0.f16533h
            android.widget.CheckBox r0 = (android.widget.CheckBox) r0
            boolean r0 = r0.isChecked()
            if (r0 != 0) goto L_0x0055
            g6.b r0 = r11.f2715C0
            kotlin.jvm.internal.k.c(r0)
            android.widget.CheckBox r0 = r0.f16532g
            boolean r0 = r0.isChecked()
            if (r0 != 0) goto L_0x0055
            g6.b r0 = r11.f2715C0
            kotlin.jvm.internal.k.c(r0)
            android.view.View r0 = r0.f16535k
            android.widget.CheckBox r0 = (android.widget.CheckBox) r0
            boolean r0 = r0.isChecked()
            if (r0 != 0) goto L_0x0055
            r1.set(r3, r6)
            r1.set(r2, r6)
            r1.set(r5, r6)
            r1.set(r4, r6)
            r11.f2719G0 = r3
            goto L_0x00b9
        L_0x0055:
            g6.b r0 = r11.f2715C0
            kotlin.jvm.internal.k.c(r0)
            android.widget.CheckBox r0 = r0.f16531f
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L_0x006a
            r11.f2719G0 = r2
            java.lang.String r0 = "wfa"
            r1.set(r3, r0)
            goto L_0x006d
        L_0x006a:
            r1.set(r3, r6)
        L_0x006d:
            g6.b r0 = r11.f2715C0
            kotlin.jvm.internal.k.c(r0)
            android.view.View r0 = r0.f16533h
            android.widget.CheckBox r0 = (android.widget.CheckBox) r0
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L_0x0084
            r11.f2719G0 = r2
            java.lang.String r0 = "wfo"
            r1.set(r2, r0)
            goto L_0x0087
        L_0x0084:
            r1.set(r2, r6)
        L_0x0087:
            g6.b r0 = r11.f2715C0
            kotlin.jvm.internal.k.c(r0)
            android.widget.CheckBox r0 = r0.f16532g
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L_0x009c
            r11.f2719G0 = r2
            java.lang.String r0 = "wfh"
            r1.set(r5, r0)
            goto L_0x009f
        L_0x009c:
            r1.set(r5, r6)
        L_0x009f:
            g6.b r0 = r11.f2715C0
            kotlin.jvm.internal.k.c(r0)
            android.view.View r0 = r0.f16535k
            android.widget.CheckBox r0 = (android.widget.CheckBox) r0
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L_0x00b6
            r11.f2719G0 = r2
            java.lang.String r0 = "dinas-luar"
            r1.set(r4, r0)
            goto L_0x00b9
        L_0x00b6:
            r1.set(r4, r6)
        L_0x00b9:
            g6.b r0 = r11.f2715C0
            kotlin.jvm.internal.k.c(r0)
            android.widget.TextView r0 = r0.f16538n
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            boolean r0 = r0.isChecked()
            if (r0 != 0) goto L_0x00e8
            g6.b r0 = r11.f2715C0
            kotlin.jvm.internal.k.c(r0)
            android.view.View r0 = r0.f16536l
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            boolean r0 = r0.isChecked()
            if (r0 != 0) goto L_0x00e8
            g6.b r0 = r11.f2715C0
            kotlin.jvm.internal.k.c(r0)
            android.widget.TextView r0 = r0.f16537m
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L_0x00e7
            goto L_0x00e8
        L_0x00e7:
            r2 = 0
        L_0x00e8:
            r11.f2718F0 = r2
            L8.d r0 = L8.d.b()
            I6.z r1 = new I6.z
            id.masook.masookpersonal.data.remote.models.DataRiwayatBottom r9 = new id.masook.masookpersonal.data.remote.models.DataRiwayatBottom
            java.lang.String r3 = r11.f2716D0
            java.lang.String r4 = r11.f2717E0
            g6.b r2 = r11.f2715C0
            kotlin.jvm.internal.k.c(r2)
            android.widget.TextView r2 = r2.f16538n
            android.widget.RadioButton r2 = (android.widget.RadioButton) r2
            boolean r6 = r2.isChecked()
            boolean r7 = r11.f2718F0
            boolean r8 = r11.f2719G0
            java.util.ArrayList r5 = r11.f2720H0
            r2 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r1.<init>()
            r1.f2801a = r9
            r0.e(r1)
            android.app.Dialog r11 = r11.v0
            if (r11 == 0) goto L_0x011c
            r11.dismiss()
        L_0x011c:
            return
        L_0x011d:
            I6.f r11 = r10.f2711b
            g6.b r0 = r11.f2715C0
            kotlin.jvm.internal.k.c(r0)
            android.widget.TextView r0 = r0.f16538n
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L_0x0131
            r11.g0()
        L_0x0131:
            return
        L_0x0132:
            I6.f r11 = r10.f2711b
            g6.b r0 = r11.f2715C0
            kotlin.jvm.internal.k.c(r0)
            android.widget.TextView r0 = r0.f16538n
            android.widget.RadioButton r0 = (android.widget.RadioButton) r0
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L_0x0146
            r11.g0()
        L_0x0146:
            return
        L_0x0147:
            I6.f r11 = r10.f2711b
            r0 = 1
            r11.f2718F0 = r0
            r1 = 0
            W6.a.f6255h = r1
            W6.a.f6256i = r1
            g6.b r2 = r11.f2715C0
            kotlin.jvm.internal.k.c(r2)
            android.widget.TextView r2 = r2.f16538n
            android.widget.RadioButton r2 = (android.widget.RadioButton) r2
            g6.b r3 = r11.f2715C0
            kotlin.jvm.internal.k.c(r3)
            android.widget.TextView r3 = r3.f16537m
            android.widget.RadioButton r3 = (android.widget.RadioButton) r3
            g6.b r4 = r11.f2715C0
            kotlin.jvm.internal.k.c(r4)
            android.view.View r4 = r4.f16536l
            android.widget.RadioButton r4 = (android.widget.RadioButton) r4
            r2.setChecked(r0)
            r4.setChecked(r1)
            r3.setChecked(r1)
            g6.b r0 = r11.f2715C0
            kotlin.jvm.internal.k.c(r0)
            g6.b r1 = r11.f2715C0
            kotlin.jvm.internal.k.c(r1)
            android.view.ViewGroup r1 = r1.j
            androidx.constraintlayout.widget.ConstraintLayout r1 = (androidx.constraintlayout.widget.ConstraintLayout) r1
            android.content.Context r1 = r1.getContext()
            r2 = 2131165360(0x7f0700b0, float:1.7944935E38)
            android.graphics.drawable.Drawable r1 = K.e.e(r1, r2)
            android.view.ViewGroup r0 = r0.j
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0.setBackground(r1)
            g6.b r0 = r11.f2715C0
            kotlin.jvm.internal.k.c(r0)
            g6.b r11 = r11.f2715C0
            kotlin.jvm.internal.k.c(r11)
            android.view.ViewGroup r11 = r11.j
            androidx.constraintlayout.widget.ConstraintLayout r11 = (androidx.constraintlayout.widget.ConstraintLayout) r11
            android.content.Context r11 = r11.getContext()
            android.graphics.drawable.Drawable r11 = K.e.e(r11, r2)
            android.view.View r0 = r0.f16534i
            androidx.constraintlayout.widget.ConstraintLayout r0 = (androidx.constraintlayout.widget.ConstraintLayout) r0
            r0.setBackground(r11)
            return
        L_0x01b3:
            I6.f r11 = r10.f2711b
            r0 = 1
            r11.f2718F0 = r0
            W6.a.f6255h = r0
            r0 = 0
            W6.a.f6256i = r0
            r11.j0()
            return
        L_0x01c1:
            I6.f r11 = r10.f2711b
            r0 = 1
            r11.f2718F0 = r0
            r1 = 0
            W6.a.f6255h = r1
            W6.a.f6256i = r0
            r11.i0()
            return
        L_0x01cf:
            I6.f r11 = r10.f2711b
            r0 = 0
            r11.f2719G0 = r0
            r11.f2718F0 = r0
            W6.a.f6251d = r0
            W6.a.f6252e = r0
            W6.a.f6253f = r0
            W6.a.f6254g = r0
            W6.a.f6255h = r0
            W6.a.f6256i = r0
            java.lang.String r1 = ""
            W6.a.j = r1
            W6.a.f6257k = r1
            r11.j0()
            g6.b r1 = r11.f2715C0
            kotlin.jvm.internal.k.c(r1)
            android.widget.TextView r1 = r1.f16537m
            android.widget.RadioButton r1 = (android.widget.RadioButton) r1
            r1.setChecked(r0)
            g6.b r1 = r11.f2715C0
            kotlin.jvm.internal.k.c(r1)
            android.view.View r1 = r1.f16536l
            android.widget.RadioButton r1 = (android.widget.RadioButton) r1
            r1.setChecked(r0)
            g6.b r1 = r11.f2715C0
            kotlin.jvm.internal.k.c(r1)
            android.widget.TextView r1 = r1.f16538n
            android.widget.RadioButton r1 = (android.widget.RadioButton) r1
            r1.setChecked(r0)
            g6.b r1 = r11.f2715C0
            kotlin.jvm.internal.k.c(r1)
            android.widget.CheckBox r1 = r1.f16532g
            r1.setChecked(r0)
            g6.b r1 = r11.f2715C0
            kotlin.jvm.internal.k.c(r1)
            android.view.View r1 = r1.f16533h
            android.widget.CheckBox r1 = (android.widget.CheckBox) r1
            r1.setChecked(r0)
            g6.b r1 = r11.f2715C0
            kotlin.jvm.internal.k.c(r1)
            android.widget.CheckBox r1 = r1.f16531f
            r1.setChecked(r0)
            g6.b r11 = r11.f2715C0
            kotlin.jvm.internal.k.c(r11)
            android.view.View r11 = r11.f16535k
            android.widget.CheckBox r11 = (android.widget.CheckBox) r11
            r11.setChecked(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: I6.d.onClick(android.view.View):void");
    }
}
