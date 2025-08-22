package com.google.android.material.datepicker;

import U.b;

public final class p {

    /* renamed from: a  reason: collision with root package name */
    public final z f13988a;

    /* renamed from: b  reason: collision with root package name */
    public C0647b f13989b;

    /* renamed from: c  reason: collision with root package name */
    public int f13990c = 0;

    /* renamed from: d  reason: collision with root package name */
    public String f13991d = null;

    /* renamed from: e  reason: collision with root package name */
    public b f13992e = null;

    public p(z zVar) {
        this.f13988a = zVar;
    }

    /* JADX WARNING: type inference failed for: r0v12, types: [java.lang.Object, com.google.android.material.datepicker.a] */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00af, code lost:
        if (r3.a(r4.f13937b) <= 0) goto L_0x00d2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.material.datepicker.q a() {
        /*
            r9 = this;
            com.google.android.material.datepicker.b r0 = r9.f13989b
            if (r0 != 0) goto L_0x0020
            com.google.android.material.datepicker.a r0 = new com.google.android.material.datepicker.a
            r0.<init>()
            long r1 = com.google.android.material.datepicker.C0646a.f13929f
            r0.f13931a = r1
            long r1 = com.google.android.material.datepicker.C0646a.f13930g
            r0.f13932b = r1
            com.google.android.material.datepicker.e r1 = new com.google.android.material.datepicker.e
            r2 = -9223372036854775808
            r1.<init>(r2)
            r0.f13935e = r1
            com.google.android.material.datepicker.b r0 = r0.a()
            r9.f13989b = r0
        L_0x0020:
            int r0 = r9.f13990c
            com.google.android.material.datepicker.z r1 = r9.f13988a
            if (r0 != 0) goto L_0x002b
            r0 = 2131821086(0x7f11021e, float:1.9274905E38)
            r9.f13990c = r0
        L_0x002b:
            U.b r0 = r9.f13992e
            r2 = 0
            if (r0 == 0) goto L_0x0079
            java.lang.Object r3 = r0.f5512a
            java.lang.Object r0 = r0.f5513b
            if (r3 == 0) goto L_0x0051
            if (r0 == 0) goto L_0x0051
            r4 = r3
            java.lang.Long r4 = (java.lang.Long) r4
            long r4 = r4.longValue()
            r6 = r0
            java.lang.Long r6 = (java.lang.Long) r6
            long r6 = r6.longValue()
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 > 0) goto L_0x004b
            goto L_0x0051
        L_0x004b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>()
            throw r0
        L_0x0051:
            if (r3 != 0) goto L_0x0055
            r3 = r2
            goto L_0x0063
        L_0x0055:
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            long r3 = com.google.android.material.datepicker.C.a(r3)
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
        L_0x0063:
            r1.f14060b = r3
            if (r0 != 0) goto L_0x0069
            r0 = r2
            goto L_0x0077
        L_0x0069:
            java.lang.Long r0 = (java.lang.Long) r0
            long r3 = r0.longValue()
            long r3 = com.google.android.material.datepicker.C.a(r3)
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
        L_0x0077:
            r1.f14061c = r0
        L_0x0079:
            com.google.android.material.datepicker.b r0 = r9.f13989b
            com.google.android.material.datepicker.s r3 = r0.f13939d
            if (r3 != 0) goto L_0x00d4
            java.util.ArrayList r3 = r1.b()
            boolean r3 = r3.isEmpty()
            if (r3 != 0) goto L_0x00b2
            java.util.ArrayList r3 = r1.b()
            java.util.Iterator r3 = r3.iterator()
            java.lang.Object r3 = r3.next()
            java.lang.Long r3 = (java.lang.Long) r3
            long r3 = r3.longValue()
            com.google.android.material.datepicker.s r3 = com.google.android.material.datepicker.s.c(r3)
            com.google.android.material.datepicker.b r4 = r9.f13989b
            com.google.android.material.datepicker.s r5 = r4.f13936a
            int r5 = r3.compareTo(r5)
            if (r5 < 0) goto L_0x00b2
            com.google.android.material.datepicker.s r4 = r4.f13937b
            int r4 = r3.compareTo(r4)
            if (r4 > 0) goto L_0x00b2
            goto L_0x00d2
        L_0x00b2:
            com.google.android.material.datepicker.s r3 = new com.google.android.material.datepicker.s
            java.util.Calendar r4 = com.google.android.material.datepicker.C.f()
            r3.<init>(r4)
            com.google.android.material.datepicker.b r4 = r9.f13989b
            com.google.android.material.datepicker.s r5 = r4.f13936a
            int r5 = r3.compareTo(r5)
            if (r5 < 0) goto L_0x00ce
            com.google.android.material.datepicker.s r4 = r4.f13937b
            int r4 = r3.compareTo(r4)
            if (r4 > 0) goto L_0x00ce
            goto L_0x00d2
        L_0x00ce:
            com.google.android.material.datepicker.b r3 = r9.f13989b
            com.google.android.material.datepicker.s r3 = r3.f13936a
        L_0x00d2:
            r0.f13939d = r3
        L_0x00d4:
            com.google.android.material.datepicker.q r0 = new com.google.android.material.datepicker.q
            r0.<init>()
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r4 = "OVERRIDE_THEME_RES_ID"
            r5 = 0
            r3.putInt(r4, r5)
            java.lang.String r4 = "DATE_SELECTOR_KEY"
            r3.putParcelable(r4, r1)
            java.lang.String r1 = "CALENDAR_CONSTRAINTS_KEY"
            com.google.android.material.datepicker.b r4 = r9.f13989b
            r3.putParcelable(r1, r4)
            java.lang.String r1 = "DAY_VIEW_DECORATOR_KEY"
            r3.putParcelable(r1, r2)
            java.lang.String r1 = "TITLE_TEXT_RES_ID_KEY"
            int r4 = r9.f13990c
            r3.putInt(r1, r4)
            java.lang.String r1 = "TITLE_TEXT_KEY"
            java.lang.String r4 = r9.f13991d
            r3.putCharSequence(r1, r4)
            java.lang.String r1 = "INPUT_MODE_KEY"
            r3.putInt(r1, r5)
            java.lang.String r1 = "POSITIVE_BUTTON_TEXT_RES_ID_KEY"
            r3.putInt(r1, r5)
            java.lang.String r1 = "POSITIVE_BUTTON_TEXT_KEY"
            r3.putCharSequence(r1, r2)
            java.lang.String r1 = "POSITIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY"
            r3.putInt(r1, r5)
            java.lang.String r1 = "POSITIVE_BUTTON_CONTENT_DESCRIPTION_KEY"
            r3.putCharSequence(r1, r2)
            java.lang.String r1 = "NEGATIVE_BUTTON_TEXT_RES_ID_KEY"
            r3.putInt(r1, r5)
            java.lang.String r1 = "NEGATIVE_BUTTON_TEXT_KEY"
            r3.putCharSequence(r1, r2)
            java.lang.String r1 = "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_RES_ID_KEY"
            r3.putInt(r1, r5)
            java.lang.String r1 = "NEGATIVE_BUTTON_CONTENT_DESCRIPTION_KEY"
            r3.putCharSequence(r1, r2)
            r0.V(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.p.a():com.google.android.material.datepicker.q");
    }
}
