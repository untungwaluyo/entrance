package id.jagr.mod.hanggar.monthandyearpicker;

import F5.a;
import F5.b;
import F5.c;
import F5.e;
import F5.f;
import F5.h;
import android.content.res.Configuration;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.TextView;
import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.Locale;

public class MonthPickerView extends FrameLayout {

    /* renamed from: l  reason: collision with root package name */
    public static final int f17595l = Calendar.getInstance().get(1);

    /* renamed from: a  reason: collision with root package name */
    public final YearPickerView f17596a;

    /* renamed from: b  reason: collision with root package name */
    public final ListView f17597b;

    /* renamed from: c  reason: collision with root package name */
    public final h f17598c;

    /* renamed from: d  reason: collision with root package name */
    public final TextView f17599d;

    /* renamed from: e  reason: collision with root package name */
    public final TextView f17600e;

    /* renamed from: f  reason: collision with root package name */
    public final TextView f17601f;

    /* renamed from: g  reason: collision with root package name */
    public final int f17602g;

    /* renamed from: h  reason: collision with root package name */
    public final int f17603h;

    /* renamed from: i  reason: collision with root package name */
    public int f17604i;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public final String[] f17605k = new DateFormatSymbols(Locale.getDefault()).getShortMonths();

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public MonthPickerView(android.content.Context r18, android.util.AttributeSet r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = 0
            r0.<init>(r1, r2, r3)
            java.lang.String r4 = "layout_inflater"
            java.lang.Object r4 = r1.getSystemService(r4)
            android.view.LayoutInflater r4 = (android.view.LayoutInflater) r4
            r5 = 2131427508(0x7f0b00b4, float:1.8476634E38)
            r4.inflate(r5, r0)
            java.text.DateFormatSymbols r4 = new java.text.DateFormatSymbols
            java.util.Locale r5 = java.util.Locale.getDefault()
            r4.<init>(r5)
            java.lang.String[] r4 = r4.getShortMonths()
            r0.f17605k = r4
            int[] r4 = A5.a.f131d
            android.content.res.TypedArray r2 = r1.obtainStyledAttributes(r2, r4, r3, r3)
            r4 = 1
            int r5 = r2.getColor(r4, r3)
            r6 = 2
            int r6 = r2.getColor(r6, r3)
            r0.f17603h = r6
            r7 = 3
            int r7 = r2.getColor(r7, r3)
            r0.f17602g = r7
            r8 = 5
            int r8 = r2.getColor(r8, r3)
            r9 = 6
            int r9 = r2.getColor(r9, r3)
            r10 = 8
            int r10 = r2.getColor(r10, r3)
            r11 = 9
            int r11 = r2.getColor(r11, r3)
            r12 = 7
            int r12 = r2.getColor(r12, r3)
            r13 = 4
            int r13 = r2.getColor(r13, r3)
            int r3 = r2.getColor(r3, r3)
            if (r10 != 0) goto L_0x0071
            android.content.res.Resources r10 = r17.getResources()
            r14 = 2131034265(0x7f050099, float:1.7679043E38)
            int r10 = r10.getColor(r14)
        L_0x0071:
            r14 = 2131034267(0x7f05009b, float:1.7679047E38)
            if (r11 != 0) goto L_0x007e
            android.content.res.Resources r11 = r17.getResources()
            int r11 = r11.getColor(r14)
        L_0x007e:
            if (r12 != 0) goto L_0x008b
            android.content.res.Resources r12 = r17.getResources()
            r15 = 2131034264(0x7f050098, float:1.767904E38)
            int r12 = r12.getColor(r15)
        L_0x008b:
            if (r6 != 0) goto L_0x009a
            android.content.res.Resources r6 = r17.getResources()
            r15 = 2131034266(0x7f05009a, float:1.7679045E38)
            int r6 = r6.getColor(r15)
            r0.f17603h = r6
        L_0x009a:
            if (r7 != 0) goto L_0x00a6
            android.content.res.Resources r6 = r17.getResources()
            int r6 = r6.getColor(r14)
            r0.f17602g = r6
        L_0x00a6:
            if (r13 != 0) goto L_0x00b0
            android.content.res.Resources r6 = r17.getResources()
            int r13 = r6.getColor(r14)
        L_0x00b0:
            if (r8 != 0) goto L_0x00ba
            android.content.res.Resources r6 = r17.getResources()
            int r8 = r6.getColor(r14)
        L_0x00ba:
            r6 = 16843829(0x1010435, float:2.3696576E-38)
            if (r5 != 0) goto L_0x00cd
            android.util.TypedValue r5 = new android.util.TypedValue
            r5.<init>()
            android.content.res.Resources$Theme r7 = r18.getTheme()
            r7.resolveAttribute(r6, r5, r4)
            int r5 = r5.data
        L_0x00cd:
            if (r9 != 0) goto L_0x00dd
            android.util.TypedValue r7 = new android.util.TypedValue
            r7.<init>()
            android.content.res.Resources$Theme r9 = r18.getTheme()
            r9.resolveAttribute(r6, r7, r4)
            int r9 = r7.data
        L_0x00dd:
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            if (r8 == 0) goto L_0x00ed
            java.lang.Integer r7 = java.lang.Integer.valueOf(r8)
            java.lang.String r14 = "monthBgColor"
            r6.put(r14, r7)
        L_0x00ed:
            if (r9 == 0) goto L_0x00f8
            java.lang.Integer r7 = java.lang.Integer.valueOf(r9)
            java.lang.String r9 = "monthBgSelectedColor"
            r6.put(r9, r7)
        L_0x00f8:
            if (r10 == 0) goto L_0x0103
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            java.lang.String r9 = "monthFontColorNormal"
            r6.put(r9, r7)
        L_0x0103:
            if (r11 == 0) goto L_0x010e
            java.lang.Integer r7 = java.lang.Integer.valueOf(r11)
            java.lang.String r9 = "monthFontColorSelected"
            r6.put(r9, r7)
        L_0x010e:
            if (r12 == 0) goto L_0x0119
            java.lang.Integer r7 = java.lang.Integer.valueOf(r12)
            java.lang.String r9 = "monthFontColorDisabled"
            r6.put(r9, r7)
        L_0x0119:
            r2.recycle()
            r2 = 2131231473(0x7f0802f1, float:1.8079028E38)
            android.view.View r2 = r0.findViewById(r2)
            android.widget.ListView r2 = (android.widget.ListView) r2
            r0.f17597b = r2
            r7 = 2131232297(0x7f080629, float:1.80807E38)
            android.view.View r7 = r0.findViewById(r7)
            id.jagr.mod.hanggar.monthandyearpicker.YearPickerView r7 = (id.jagr.mod.hanggar.monthandyearpicker.YearPickerView) r7
            r0.f17596a = r7
            r9 = 2131231593(0x7f080369, float:1.8079271E38)
            android.view.View r9 = r0.findViewById(r9)
            android.widget.TextView r9 = (android.widget.TextView) r9
            r0.f17599d = r9
            r10 = 2131232296(0x7f080628, float:1.8080697E38)
            android.view.View r10 = r0.findViewById(r10)
            android.widget.TextView r10 = (android.widget.TextView) r10
            r0.f17600e = r10
            r11 = 2131231995(0x7f0804fb, float:1.8080087E38)
            android.view.View r11 = r0.findViewById(r11)
            android.widget.TextView r11 = (android.widget.TextView) r11
            r0.f17601f = r11
            r12 = 2131231727(0x7f0803ef, float:1.8079543E38)
            android.view.View r12 = r0.findViewById(r12)
            android.widget.RelativeLayout r12 = (android.widget.RelativeLayout) r12
            r14 = 2131231247(0x7f08020f, float:1.807857E38)
            android.view.View r14 = r0.findViewById(r14)
            android.widget.LinearLayout r14 = (android.widget.LinearLayout) r14
            r15 = 2131230782(0x7f08003e, float:1.8077626E38)
            android.view.View r15 = r0.findViewById(r15)
            android.widget.RelativeLayout r15 = (android.widget.RelativeLayout) r15
            r4 = 2131231672(0x7f0803b8, float:1.8079432E38)
            android.view.View r4 = r0.findViewById(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r16 = r7
            r7 = 2131230924(0x7f0800cc, float:1.8077915E38)
            android.view.View r7 = r0.findViewById(r7)
            android.widget.TextView r7 = (android.widget.TextView) r7
            if (r3 == 0) goto L_0x018b
            r4.setTextColor(r3)
            r7.setTextColor(r3)
            goto L_0x0191
        L_0x018b:
            r4.setTextColor(r5)
            r7.setTextColor(r5)
        L_0x0191:
            int r3 = r0.f17602g
            if (r3 == 0) goto L_0x0198
            r9.setTextColor(r3)
        L_0x0198:
            int r3 = r0.f17603h
            if (r3 == 0) goto L_0x019f
            r10.setTextColor(r3)
        L_0x019f:
            if (r13 == 0) goto L_0x01a4
            r11.setTextColor(r13)
        L_0x01a4:
            if (r5 == 0) goto L_0x01a9
            r14.setBackgroundColor(r5)
        L_0x01a9:
            if (r8 == 0) goto L_0x01ae
            r12.setBackgroundColor(r8)
        L_0x01ae:
            if (r8 == 0) goto L_0x01b3
            r15.setBackgroundColor(r8)
        L_0x01b3:
            F5.d r3 = new F5.d
            r5 = 0
            r3.<init>(r0, r5)
            r4.setOnClickListener(r3)
            F5.d r3 = new F5.d
            r4 = 1
            r3.<init>(r0, r4)
            r7.setOnClickListener(r3)
            F5.h r3 = new F5.h
            r3.<init>(r1)
            r0.f17598c = r3
            r3.f1319e = r6
            K4.c r1 = new K4.c
            r4 = 3
            r1.<init>((java.lang.Object) r0, (int) r4)
            r3.f1320f = r1
            r2.setAdapter(r3)
            int r1 = f17595l
            int r2 = r1 + -1899
            r7 = r16
            F5.k r3 = r7.f17606a
            int r4 = r3.f1327d
            r5 = 1900(0x76c, float:2.662E-42)
            if (r4 != r5) goto L_0x01ef
            int r4 = r3.f1328e
            if (r4 != r1) goto L_0x01ef
            int r4 = r3.f1329f
            if (r4 == r2) goto L_0x01f8
        L_0x01ef:
            r3.f1327d = r5
            r3.f1328e = r1
            r3.f1329f = r2
            r3.notifyDataSetInvalidated()
        L_0x01f8:
            r7.setColors(r6)
            java.util.Calendar r1 = java.util.Calendar.getInstance()
            r2 = 1
            int r1 = r1.get(r2)
            r7.setYear(r1)
            L8.h r1 = new L8.h
            r2 = 3
            r1.<init>((java.lang.Object) r0, (int) r2)
            r7.setOnYearSelectedListener(r1)
            F5.d r1 = new F5.d
            r2 = 2
            r1.<init>(r0, r2)
            r9.setOnClickListener(r1)
            F5.d r1 = new F5.d
            r2 = 3
            r1.<init>(r0, r2)
            r10.setOnClickListener(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: id.jagr.mod.hanggar.monthandyearpicker.MonthPickerView.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    public int getMonth() {
        return this.f17604i;
    }

    public int getYear() {
        return this.j;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        throw null;
    }

    public void setActivatedMonth(int i6) {
        if (i6 < 0 || i6 > 11) {
            throw new IllegalArgumentException("Month out of range please send months between Calendar.JANUARY, Calendar.DECEMBER");
        }
        h hVar = this.f17598c;
        hVar.getClass();
        if (i6 < 0 || i6 > 11) {
            throw new IllegalArgumentException("Month out of range please send months between Calendar.JANUARY, Calendar.DECEMBER");
        }
        hVar.f1317c = i6;
        this.f17599d.setText(this.f17605k[i6]);
    }

    public void setActivatedYear(int i6) {
        this.f17596a.setActivatedYear(i6);
        this.f17600e.setText(Integer.toString(i6));
    }

    public void setMaxMonth(int i6) {
        if (i6 > 11 || i6 < 0) {
            throw new IllegalArgumentException("Month out of range please send months between Calendar.JANUARY, Calendar.DECEMBER");
        }
        h hVar = this.f17598c;
        hVar.getClass();
        if (i6 > 11 || i6 < 0) {
            throw new IllegalArgumentException("Month out of range please send months between Calendar.JANUARY, Calendar.DECEMBER");
        }
        hVar.f1316b = i6;
    }

    public void setMaxYear(int i6) {
        this.f17596a.setMaxYear(i6);
    }

    public void setMinMonth(int i6) {
        if (i6 < 0 || i6 > 11) {
            throw new IllegalArgumentException("Month out of range please send months between Calendar.JANUARY, Calendar.DECEMBER");
        }
        h hVar = this.f17598c;
        hVar.getClass();
        if (i6 < 0 || i6 > 11) {
            throw new IllegalArgumentException("Month out of range please send months between Calendar.JANUARY, Calendar.DECEMBER");
        }
        hVar.f1315a = i6;
    }

    public void setMinYear(int i6) {
        this.f17596a.setMinYear(i6);
    }

    public void setTitle(String str) {
        TextView textView = this.f17601f;
        if (str == null || str.trim().length() <= 0) {
            textView.setVisibility(8);
            return;
        }
        textView.setText(str);
        textView.setVisibility(0);
    }

    public void setOnCancelListener(e eVar) {
    }

    public void setOnConfigurationChanged(a aVar) {
    }

    public void setOnDateListener(f fVar) {
    }

    public void setOnMonthChangedListener(b bVar) {
    }

    public void setOnYearChangedListener(c cVar) {
    }
}
