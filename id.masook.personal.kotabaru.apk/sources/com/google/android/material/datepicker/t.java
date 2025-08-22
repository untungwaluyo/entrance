package com.google.android.material.datepicker;

import H0.C0004b;
import U.b;
import android.content.Context;
import android.os.Build;
import android.widget.BaseAdapter;
import android.widget.TextView;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;

public final class t extends BaseAdapter {

    /* renamed from: f  reason: collision with root package name */
    public static final int f14031f = C.g((Calendar) null).getMaximum(4);

    /* renamed from: g  reason: collision with root package name */
    public static final int f14032g = ((C.g((Calendar) null).getMaximum(7) + C.g((Calendar) null).getMaximum(5)) - 1);

    /* renamed from: a  reason: collision with root package name */
    public final s f14033a;

    /* renamed from: b  reason: collision with root package name */
    public final z f14034b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList f14035c;

    /* renamed from: d  reason: collision with root package name */
    public C0648c f14036d;

    /* renamed from: e  reason: collision with root package name */
    public final C0647b f14037e;

    public t(s sVar, z zVar, C0647b bVar) {
        this.f14033a = sVar;
        this.f14034b = zVar;
        this.f14037e = bVar;
        this.f14035c = zVar.b();
    }

    public final int a() {
        int i6 = this.f14037e.f13940e;
        s sVar = this.f14033a;
        Calendar calendar = sVar.f14024a;
        int i9 = calendar.get(7);
        if (i6 <= 0) {
            i6 = calendar.getFirstDayOfWeek();
        }
        int i10 = i9 - i6;
        if (i10 < 0) {
            return i10 + sVar.f14027d;
        }
        return i10;
    }

    /* renamed from: b */
    public final Long getItem(int i6) {
        if (i6 < a() || i6 > c()) {
            return null;
        }
        Calendar d9 = C.d(this.f14033a.f14024a);
        d9.set(5, (i6 - a()) + 1);
        return Long.valueOf(d9.getTimeInMillis());
    }

    public final int c() {
        return (a() + this.f14033a.f14028e) - 1;
    }

    public final void d(TextView textView, long j) {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        String str;
        C0004b bVar;
        boolean z13 = true;
        if (textView != null) {
            Context context = textView.getContext();
            if (C.f().getTimeInMillis() == j) {
                z9 = true;
            } else {
                z9 = false;
            }
            z zVar = this.f14034b;
            Iterator it = zVar.c().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                Object obj = ((b) it.next()).f5512a;
                if (obj != null && ((Long) obj).longValue() == j) {
                    z10 = true;
                    break;
                }
            }
            Iterator it2 = zVar.c().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z11 = false;
                    break;
                }
                Object obj2 = ((b) it2.next()).f5513b;
                if (obj2 != null && ((Long) obj2).longValue() == j) {
                    z11 = true;
                    break;
                }
            }
            Calendar f9 = C.f();
            Calendar g5 = C.g((Calendar) null);
            g5.setTimeInMillis(j);
            if (f9.get(1) == g5.get(1)) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                Locale locale = Locale.getDefault();
                if (Build.VERSION.SDK_INT >= 24) {
                    str = C.c("MMMMEEEEd", locale).format(new Date(j));
                } else {
                    str = C.e(0, locale).format(new Date(j));
                }
            } else {
                Locale locale2 = Locale.getDefault();
                if (Build.VERSION.SDK_INT >= 24) {
                    str = C.c("yMMMMEEEEd", locale2).format(new Date(j));
                } else {
                    str = C.e(0, locale2).format(new Date(j));
                }
            }
            if (z9) {
                str = String.format(context.getString(R.string.mtrl_picker_today_description), new Object[]{str});
            }
            if (z10) {
                str = String.format(context.getString(R.string.mtrl_picker_start_date_description), new Object[]{str});
            } else if (z11) {
                str = String.format(context.getString(R.string.mtrl_picker_end_date_description), new Object[]{str});
            }
            textView.setContentDescription(str);
            if (j >= this.f14037e.f13938c.f13953a) {
                textView.setEnabled(true);
                Iterator it3 = zVar.b().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z13 = false;
                        break;
                    }
                    if (C.a(j) == C.a(((Long) it3.next()).longValue())) {
                        break;
                    }
                }
                textView.setSelected(z13);
                if (z13) {
                    bVar = (C0004b) this.f14036d.f13944b;
                } else if (C.f().getTimeInMillis() == j) {
                    bVar = (C0004b) this.f14036d.f13945c;
                } else {
                    bVar = (C0004b) this.f14036d.f13943a;
                }
            } else {
                textView.setEnabled(false);
                bVar = (C0004b) this.f14036d.f13949g;
            }
            bVar.m(textView);
        }
    }

    public final void e(MaterialCalendarGridView materialCalendarGridView, long j) {
        s c9 = s.c(j);
        s sVar = this.f14033a;
        if (c9.equals(sVar)) {
            Calendar d9 = C.d(sVar.f14024a);
            d9.setTimeInMillis(j);
            int i6 = d9.get(5);
            d((TextView) materialCalendarGridView.getChildAt((materialCalendarGridView.a().a() + (i6 - 1)) - materialCalendarGridView.getFirstVisiblePosition()), j);
        }
    }

    public final int getCount() {
        return f14032g;
    }

    public final long getItemId(int i6) {
        return (long) (i6 / this.f14033a.f14027d);
    }

    /* JADX WARNING: type inference failed for: r6v10, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x006c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View getView(int r5, android.view.View r6, android.view.ViewGroup r7) {
        /*
            r4 = this;
            r0 = 1
            r1 = 0
            android.content.Context r2 = r7.getContext()
            com.google.android.material.datepicker.c r3 = r4.f14036d
            if (r3 != 0) goto L_0x0011
            com.google.android.material.datepicker.c r3 = new com.google.android.material.datepicker.c
            r3.<init>(r2)
            r4.f14036d = r3
        L_0x0011:
            r2 = r6
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r6 != 0) goto L_0x0028
            android.content.Context r6 = r7.getContext()
            android.view.LayoutInflater r6 = android.view.LayoutInflater.from(r6)
            r2 = 2131427517(0x7f0b00bd, float:1.8476652E38)
            android.view.View r6 = r6.inflate(r2, r7, r1)
            r2 = r6
            android.widget.TextView r2 = (android.widget.TextView) r2
        L_0x0028:
            int r6 = r4.a()
            int r6 = r5 - r6
            if (r6 < 0) goto L_0x005d
            com.google.android.material.datepicker.s r7 = r4.f14033a
            int r3 = r7.f14028e
            if (r6 < r3) goto L_0x0037
            goto L_0x005d
        L_0x0037:
            int r6 = r6 + r0
            r2.setTag(r7)
            android.content.res.Resources r7 = r2.getResources()
            android.content.res.Configuration r7 = r7.getConfiguration()
            java.util.Locale r7 = r7.locale
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r3 = new java.lang.Object[r0]
            r3[r1] = r6
            java.lang.String r6 = "%d"
            java.lang.String r6 = java.lang.String.format(r7, r6, r3)
            r2.setText(r6)
            r2.setVisibility(r1)
            r2.setEnabled(r0)
            goto L_0x0065
        L_0x005d:
            r6 = 8
            r2.setVisibility(r6)
            r2.setEnabled(r1)
        L_0x0065:
            java.lang.Long r5 = r4.getItem(r5)
            if (r5 != 0) goto L_0x006c
            goto L_0x0073
        L_0x006c:
            long r5 = r5.longValue()
            r4.d(r2, r5)
        L_0x0073:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.t.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    public final boolean hasStableIds() {
        return true;
    }
}
