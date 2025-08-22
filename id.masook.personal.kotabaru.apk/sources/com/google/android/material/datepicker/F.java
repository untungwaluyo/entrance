package com.google.android.material.datepicker;

import H0.C0004b;
import H0.O;
import H0.o0;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import id.masook.personal.kotabaru.R;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;

public final class F extends O {

    /* renamed from: d  reason: collision with root package name */
    public final l f13926d;

    public F(l lVar) {
        this.f13926d = lVar;
    }

    public final int a() {
        return this.f13926d.f13972Y.f13941f;
    }

    public final void e(o0 o0Var, int i6) {
        String str;
        Object obj;
        l lVar = this.f13926d;
        int i9 = lVar.f13972Y.f13936a.f14026c + i6;
        String format = String.format(Locale.getDefault(), "%d", new Object[]{Integer.valueOf(i9)});
        TextView textView = ((E) o0Var).f13925u;
        textView.setText(format);
        Context context = textView.getContext();
        if (C.f().get(1) == i9) {
            str = String.format(context.getString(R.string.mtrl_picker_navigate_to_current_year_description), new Object[]{Integer.valueOf(i9)});
        } else {
            str = String.format(context.getString(R.string.mtrl_picker_navigate_to_year_description), new Object[]{Integer.valueOf(i9)});
        }
        textView.setContentDescription(str);
        C0648c cVar = lVar.f13975q0;
        Calendar f9 = C.f();
        if (f9.get(1) == i9) {
            obj = cVar.f13948f;
        } else {
            obj = cVar.f13946d;
        }
        C0004b bVar = (C0004b) obj;
        Iterator it = lVar.f13971X.b().iterator();
        while (it.hasNext()) {
            f9.setTimeInMillis(((Long) it.next()).longValue());
            if (f9.get(1) == i9) {
                bVar = (C0004b) cVar.f13947e;
            }
        }
        bVar.m(textView);
        textView.setOnClickListener(new D(this, i9));
    }

    public final o0 g(ViewGroup viewGroup, int i6) {
        return new E((TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_year, viewGroup, false));
    }
}
