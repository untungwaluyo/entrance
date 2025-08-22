package F5;

import K4.c;
import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ListView;
import id.masook.personal.kotabaru.R;
import java.text.DateFormatSymbols;
import java.util.HashMap;
import java.util.Locale;
import y1.C1867d;

public final class h extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public int f1315a;

    /* renamed from: b  reason: collision with root package name */
    public int f1316b;

    /* renamed from: c  reason: collision with root package name */
    public int f1317c;

    /* renamed from: d  reason: collision with root package name */
    public final Context f1318d;

    /* renamed from: e  reason: collision with root package name */
    public HashMap f1319e;

    /* renamed from: f  reason: collision with root package name */
    public c f1320f;

    /* renamed from: g  reason: collision with root package name */
    public final C1867d f1321g = new C1867d(this, 3);

    public h(Context context) {
        this.f1318d = context;
        this.f1315a = 0;
        this.f1316b = 11;
        this.f1317c = 7;
        notifyDataSetInvalidated();
    }

    public final int getCount() {
        return 1;
    }

    public final Object getItem(int i6) {
        return null;
    }

    public final long getItemId(int i6) {
        return (long) i6;
    }

    /* JADX WARNING: type inference failed for: r10v2, types: [F5.g, android.view.View, android.widget.ListView] */
    public final View getView(int i6, View view, ViewGroup viewGroup) {
        g gVar;
        Context context = this.f1318d;
        if (view != null) {
            gVar = (g) view;
        } else {
            ? listView = new ListView(context, (AttributeSet) null, R.style.MonthPickerDialogStyle);
            listView.f1295a = 4;
            listView.f1296b = 4;
            listView.f1297c = 3;
            listView.f1298d = 40;
            listView.f1300f = 100;
            listView.f1313t = -1;
            listView.j = new DateFormatSymbols(Locale.getDefault()).getShortMonths();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            int applyDimension = (int) TypedValue.applyDimension(2, 16.0f, displayMetrics);
            listView.f1304k = applyDimension;
            int applyDimension2 = (int) TypedValue.applyDimension(1, 16.0f, displayMetrics);
            listView.f1305l = applyDimension2;
            if (listView.getResources().getConfiguration().orientation == 1) {
                listView.f1306m = (int) TypedValue.applyDimension(1, 43.0f, displayMetrics);
            } else {
                listView.f1306m = (int) TypedValue.applyDimension(1, 43.0f, displayMetrics);
            }
            listView.f1300f = (((int) TypedValue.applyDimension(1, 250.0f, displayMetrics)) - applyDimension2) / 3;
            listView.f1298d = (int) TypedValue.applyDimension(1, 16.0f, displayMetrics);
            HashMap hashMap = this.f1319e;
            if (hashMap.containsKey("monthBgSelectedColor")) {
                listView.f1307n = ((Integer) hashMap.get("monthBgSelectedColor")).intValue();
            }
            if (hashMap.containsKey("monthFontColorNormal")) {
                listView.f1308o = ((Integer) hashMap.get("monthFontColorNormal")).intValue();
            }
            if (hashMap.containsKey("monthFontColorSelected")) {
                listView.f1309p = ((Integer) hashMap.get("monthFontColorSelected")).intValue();
            }
            if (hashMap.containsKey("monthFontColorDisabled")) {
                listView.f1310q = ((Integer) hashMap.get("monthFontColorDisabled")).intValue();
            }
            Paint paint = new Paint();
            listView.f1303i = paint;
            paint.setAntiAlias(true);
            int i9 = listView.f1307n;
            if (i9 != 0) {
                listView.f1303i.setColor(i9);
            }
            Paint paint2 = listView.f1303i;
            Paint.Align align = Paint.Align.CENTER;
            paint2.setTextAlign(align);
            Paint paint3 = listView.f1303i;
            Paint.Style style = Paint.Style.FILL;
            paint3.setStyle(style);
            listView.f1303i.setFakeBoldText(true);
            Paint paint4 = new Paint();
            listView.f1301g = paint4;
            paint4.setAntiAlias(true);
            int i10 = listView.f1308o;
            if (i10 != 0) {
                listView.f1301g.setColor(i10);
            }
            float f9 = (float) applyDimension;
            listView.f1301g.setTextSize(f9);
            listView.f1301g.setTextAlign(align);
            listView.f1301g.setStyle(style);
            listView.f1301g.setFakeBoldText(false);
            Paint paint5 = new Paint();
            listView.f1302h = paint5;
            paint5.setAntiAlias(true);
            int i11 = listView.f1310q;
            if (i11 != 0) {
                listView.f1302h.setColor(i11);
            }
            listView.f1302h.setTextSize(f9);
            listView.f1302h.setTextAlign(align);
            listView.f1302h.setStyle(style);
            listView.f1302h.setFakeBoldText(false);
            listView.setLayoutParams(new AbsListView.LayoutParams(-1, -1));
            listView.setClickable(true);
            listView.f1314u = this.f1321g;
            gVar = listView;
        }
        gVar.setBackgroundDrawable(context.getDrawable(R.drawable.month_ripplr));
        int i12 = this.f1317c;
        int i13 = this.f1315a;
        int i14 = this.f1316b;
        gVar.f1313t = i12;
        gVar.f1312s = i13;
        gVar.f1311r = i14;
        gVar.f1296b = 12;
        gVar.f1297c = 3;
        gVar.invalidate();
        return gVar;
    }
}
