package com.google.android.material.datepicker;

import android.os.Build;
import android.widget.BaseAdapter;
import java.util.Calendar;

/* renamed from: com.google.android.material.datepicker.f  reason: case insensitive filesystem */
public final class C0651f extends BaseAdapter {

    /* renamed from: d  reason: collision with root package name */
    public static final int f13954d;

    /* renamed from: a  reason: collision with root package name */
    public final Calendar f13955a;

    /* renamed from: b  reason: collision with root package name */
    public final int f13956b;

    /* renamed from: c  reason: collision with root package name */
    public final int f13957c;

    static {
        int i6;
        if (Build.VERSION.SDK_INT >= 26) {
            i6 = 4;
        } else {
            i6 = 1;
        }
        f13954d = i6;
    }

    public C0651f() {
        Calendar g5 = C.g((Calendar) null);
        this.f13955a = g5;
        this.f13956b = g5.getMaximum(7);
        this.f13957c = g5.getFirstDayOfWeek();
    }

    public final int getCount() {
        return this.f13956b;
    }

    public final Object getItem(int i6) {
        int i9 = this.f13956b;
        if (i6 >= i9) {
            return null;
        }
        int i10 = i6 + this.f13957c;
        if (i10 > i9) {
            i10 -= i9;
        }
        return Integer.valueOf(i10);
    }

    public final long getItemId(int i6) {
        return 0;
    }

    /* JADX WARNING: type inference failed for: r6v7, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View getView(int r5, android.view.View r6, android.view.ViewGroup r7) {
        /*
            r4 = this;
            r0 = 0
            r1 = r6
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r6 != 0) goto L_0x0018
            android.content.Context r6 = r7.getContext()
            android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r6)
            r1 = 2131427518(0x7f0b00be, float:1.8476655E38)
            android.view.View r6 = r6.inflate(r1, r7, r0)
            r1 = r6
            android.widget.TextView r1 = (android.widget.TextView) r1
        L_0x0018:
            int r6 = r4.f13957c
            int r5 = r5 + r6
            int r6 = r4.f13956b
            if (r5 <= r6) goto L_0x0020
            int r5 = r5 - r6
        L_0x0020:
            java.util.Calendar r6 = r4.f13955a
            r2 = 7
            r6.set(r2, r5)
            android.content.res.Resources r5 = r1.getResources()
            android.content.res.Configuration r5 = r5.getConfiguration()
            java.util.Locale r5 = r5.locale
            int r3 = f13954d
            java.lang.String r5 = r6.getDisplayName(r2, r3, r5)
            r1.setText(r5)
            android.content.Context r5 = r7.getContext()
            r7 = 2131821074(0x7f110212, float:1.927488E38)
            java.lang.String r5 = r5.getString(r7)
            r7 = 2
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.lang.String r6 = r6.getDisplayName(r2, r7, r3)
            r7 = 1
            java.lang.Object[] r7 = new java.lang.Object[r7]
            r7[r0] = r6
            java.lang.String r5 = java.lang.String.format(r5, r7)
            r1.setContentDescription(r5)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.C0651f.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    public C0651f(int i6) {
        Calendar g5 = C.g((Calendar) null);
        this.f13955a = g5;
        this.f13956b = g5.getMaximum(7);
        this.f13957c = i6;
    }
}
