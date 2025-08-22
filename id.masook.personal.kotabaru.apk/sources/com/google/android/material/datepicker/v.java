package com.google.android.material.datepicker;

import H0.o0;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import id.masook.personal.kotabaru.R;

public final class v extends o0 {

    /* renamed from: u  reason: collision with root package name */
    public final TextView f14040u;

    /* renamed from: v  reason: collision with root package name */
    public final MaterialCalendarGridView f14041v;

    public v(LinearLayout linearLayout, boolean z9) {
        super(linearLayout);
        TextView textView = (TextView) linearLayout.findViewById(R.id.month_title);
        this.f14040u = textView;
        ViewCompat.c0(textView, true);
        this.f14041v = (MaterialCalendarGridView) linearLayout.findViewById(R.id.month_grid);
        if (!z9) {
            textView.setVisibility(8);
        }
    }
}
