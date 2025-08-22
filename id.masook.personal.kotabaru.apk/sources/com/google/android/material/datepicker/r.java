package com.google.android.material.datepicker;

import android.os.Bundle;

public final class r<S> extends x {

    /* renamed from: W  reason: collision with root package name */
    public int f14021W;

    /* renamed from: X  reason: collision with root package name */
    public z f14022X;

    /* renamed from: Y  reason: collision with root package name */
    public C0647b f14023Y;

    public final void B(Bundle bundle) {
        super.B(bundle);
        if (bundle == null) {
            bundle = this.f23095g;
        }
        this.f14021W = bundle.getInt("THEME_RES_ID_KEY");
        this.f14022X = (z) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f14023Y = (C0647b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x006e, code lost:
        if (r5.equals("samsung") != false) goto L_0x0070;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View C(android.view.LayoutInflater r24, android.view.ViewGroup r25) {
        /*
            r23 = this;
            r0 = r23
            r1 = 17
            r2 = 0
            android.view.ContextThemeWrapper r4 = new android.view.ContextThemeWrapper
            android.content.Context r5 = r23.n()
            int r6 = r0.f14021W
            r4.<init>(r5, r6)
            r5 = r24
            android.view.LayoutInflater r4 = r5.cloneInContext(r4)
            com.google.android.material.datepicker.z r15 = r0.f14022X
            com.google.android.material.datepicker.b r14 = r0.f14023Y
            com.google.android.material.datepicker.o r13 = new com.google.android.material.datepicker.o
            r12 = 1
            r13.<init>(r12, r0)
            r15.getClass()
            r5 = 2131427539(0x7f0b00d3, float:1.8476697E38)
            r6 = r25
            android.view.View r4 = r4.inflate(r5, r6, r2)
            r5 = 2131231624(0x7f080388, float:1.8079334E38)
            android.view.View r5 = r4.findViewById(r5)
            r11 = r5
            com.google.android.material.textfield.TextInputLayout r11 = (com.google.android.material.textfield.TextInputLayout) r11
            r5 = 2131231623(0x7f080387, float:1.8079332E38)
            android.view.View r5 = r4.findViewById(r5)
            r10 = r5
            com.google.android.material.textfield.TextInputLayout r10 = (com.google.android.material.textfield.TextInputLayout) r10
            android.widget.EditText r9 = r11.getEditText()
            android.widget.EditText r8 = r10.getEditText()
            java.lang.String r5 = android.os.Build.MANUFACTURER
            java.lang.String r6 = ""
            if (r5 == 0) goto L_0x0055
            java.util.Locale r7 = java.util.Locale.ENGLISH
            java.lang.String r7 = r5.toLowerCase(r7)
            goto L_0x0056
        L_0x0055:
            r7 = r6
        L_0x0056:
            java.lang.String r12 = "lge"
            boolean r7 = r7.equals(r12)
            if (r7 != 0) goto L_0x0070
            if (r5 == 0) goto L_0x0067
            java.util.Locale r7 = java.util.Locale.ENGLISH
            java.lang.String r5 = r5.toLowerCase(r7)
            goto L_0x0068
        L_0x0067:
            r5 = r6
        L_0x0068:
            java.lang.String r7 = "samsung"
            boolean r5 = r5.equals(r7)
            if (r5 == 0) goto L_0x0076
        L_0x0070:
            r9.setInputType(r1)
            r8.setInputType(r1)
        L_0x0076:
            android.content.res.Resources r5 = r4.getResources()
            r7 = 2131821079(0x7f110217, float:1.9274891E38)
            java.lang.String r5 = r5.getString(r7)
            r15.f14059a = r5
            java.util.concurrent.atomic.AtomicReference r5 = com.google.android.material.datepicker.C.f13922a
            r5 = 3
            java.util.Locale r7 = java.util.Locale.getDefault()
            java.text.DateFormat r5 = java.text.DateFormat.getDateInstance(r5, r7)
            java.text.SimpleDateFormat r5 = (java.text.SimpleDateFormat) r5
            java.lang.String r5 = r5.toPattern()
            java.lang.String r7 = "[^dMy/\\-.]"
            java.lang.String r5 = r5.replaceAll(r7, r6)
            java.lang.String r7 = "d{1,2}"
            java.lang.String r12 = "dd"
            java.lang.String r5 = r5.replaceAll(r7, r12)
            java.lang.String r7 = "M{1,2}"
            java.lang.String r12 = "MM"
            java.lang.String r5 = r5.replaceAll(r7, r12)
            java.lang.String r7 = "y{1,4}"
            java.lang.String r12 = "yyyy"
            java.lang.String r5 = r5.replaceAll(r7, r12)
            java.lang.String r7 = "\\.$"
            java.lang.String r5 = r5.replaceAll(r7, r6)
            java.lang.String r6 = "My"
            java.lang.String r7 = "M/y"
            java.lang.String r5 = r5.replaceAll(r6, r7)
            java.text.SimpleDateFormat r12 = new java.text.SimpleDateFormat
            java.util.Locale r6 = java.util.Locale.getDefault()
            r12.<init>(r5, r6)
            java.lang.String r5 = "UTC"
            java.util.TimeZone r5 = java.util.TimeZone.getTimeZone(r5)
            r12.setTimeZone(r5)
            r12.setLenient(r2)
            java.lang.Long r5 = r15.f14060b
            if (r5 == 0) goto L_0x00e4
            java.lang.String r5 = r12.format(r5)
            r9.setText(r5)
            java.lang.Long r5 = r15.f14060b
            r15.f14062d = r5
        L_0x00e4:
            java.lang.Long r5 = r15.f14061c
            if (r5 == 0) goto L_0x00f3
            java.lang.String r5 = r12.format(r5)
            r8.setText(r5)
            java.lang.Long r5 = r15.f14061c
            r15.f14063e = r5
        L_0x00f3:
            android.content.res.Resources r5 = r4.getResources()
            java.lang.String r6 = r12.toPattern()
            r7 = 2131821095(0x7f110227, float:1.9274923E38)
            java.lang.String r7 = r5.getString(r7)
            r1 = 2131821094(0x7f110226, float:1.9274921E38)
            java.lang.String r1 = r5.getString(r1)
            r2 = 2131821093(0x7f110225, float:1.927492E38)
            java.lang.String r2 = r5.getString(r2)
            java.util.Locale r5 = java.util.Locale.getDefault()
            java.lang.String r5 = r5.getLanguage()
            java.util.Locale r16 = java.util.Locale.KOREAN
            java.lang.String r3 = r16.getLanguage()
            boolean r3 = r5.equals(r3)
            java.lang.String r5 = "y"
            java.lang.String r0 = "M"
            r25 = r8
            java.lang.String r8 = "d"
            if (r3 == 0) goto L_0x013e
            java.lang.String r3 = "d+"
            java.lang.String r3 = r6.replaceAll(r3, r8)
            java.lang.String r6 = "M+"
            java.lang.String r3 = r3.replaceAll(r6, r0)
            java.lang.String r6 = "y+"
            java.lang.String r6 = r3.replaceAll(r6, r5)
        L_0x013e:
            java.lang.String r2 = r6.replace(r8, r2)
            java.lang.String r0 = r2.replace(r0, r1)
            java.lang.String r0 = r0.replace(r5, r7)
            r11.setPlaceholderText(r0)
            r10.setPlaceholderText(r0)
            com.google.android.material.datepicker.y r1 = new com.google.android.material.datepicker.y
            r2 = 0
            r5 = r1
            r6 = r15
            r7 = r0
            r3 = r25
            r8 = r12
            r17 = r9
            r9 = r11
            r16 = r10
            r10 = r14
            r18 = r11
            r20 = r12
            r19 = 1
            r12 = r16
            r21 = r13
            r22 = r14
            r14 = r2
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r2 = r17
            r2.addTextChangedListener(r1)
            com.google.android.material.datepicker.y r1 = new com.google.android.material.datepicker.y
            r14 = 1
            r5 = r1
            r8 = r20
            r9 = r16
            r10 = r22
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r3.addTextChangedListener(r1)
            r0 = 2
            android.widget.EditText[] r1 = new android.widget.EditText[r0]
            r5 = 0
            r1[r5] = r2
            r1[r19] = r3
            K3.a r2 = new K3.a
            r2.<init>(r1, r0)
            r3 = 0
        L_0x0192:
            if (r3 >= r0) goto L_0x019c
            r6 = r1[r3]
            r6.setOnFocusChangeListener(r2)
            int r3 = r3 + 1
            goto L_0x0192
        L_0x019c:
            r0 = r1[r5]
            A3.u r1 = new A3.u
            r2 = 17
            r1.<init>((java.lang.Object) r0, (int) r2)
            r2 = 100
            r0.postDelayed(r1, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.r.C(android.view.LayoutInflater, android.view.ViewGroup):android.view.View");
    }

    public final void J(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f14021W);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f14022X);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f14023Y);
    }
}
