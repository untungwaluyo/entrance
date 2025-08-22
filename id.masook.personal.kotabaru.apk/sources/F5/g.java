package F5;

import K4.c;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
import id.jagr.mod.hanggar.monthandyearpicker.MonthPickerView;
import y1.C1867d;

public final class g extends ListView {

    /* renamed from: a  reason: collision with root package name */
    public int f1295a;

    /* renamed from: b  reason: collision with root package name */
    public int f1296b;

    /* renamed from: c  reason: collision with root package name */
    public int f1297c;

    /* renamed from: d  reason: collision with root package name */
    public int f1298d;

    /* renamed from: e  reason: collision with root package name */
    public int f1299e;

    /* renamed from: f  reason: collision with root package name */
    public int f1300f;

    /* renamed from: g  reason: collision with root package name */
    public Paint f1301g;

    /* renamed from: h  reason: collision with root package name */
    public Paint f1302h;

    /* renamed from: i  reason: collision with root package name */
    public Paint f1303i;
    public String[] j;

    /* renamed from: k  reason: collision with root package name */
    public int f1304k;

    /* renamed from: l  reason: collision with root package name */
    public int f1305l;

    /* renamed from: m  reason: collision with root package name */
    public int f1306m;

    /* renamed from: n  reason: collision with root package name */
    public int f1307n;

    /* renamed from: o  reason: collision with root package name */
    public int f1308o;

    /* renamed from: p  reason: collision with root package name */
    public int f1309p;

    /* renamed from: q  reason: collision with root package name */
    public int f1310q;

    /* renamed from: r  reason: collision with root package name */
    public int f1311r;

    /* renamed from: s  reason: collision with root package name */
    public int f1312s;

    /* renamed from: t  reason: collision with root package name */
    public int f1313t;

    /* renamed from: u  reason: collision with root package name */
    public C1867d f1314u;

    public final void onDraw(Canvas canvas) {
        Paint paint;
        Canvas canvas2 = canvas;
        int i6 = this.f1300f;
        int i9 = this.f1304k;
        int i10 = (((i6 + i9) / 2) - 1) + this.f1305l;
        int i11 = this.f1299e;
        int i12 = this.f1298d;
        int i13 = this.f1295a;
        int i14 = (i11 - (i12 * 2)) / (i13 * 2);
        int i15 = 0;
        int i16 = 0;
        while (true) {
            String[] strArr = this.j;
            if (i15 < strArr.length) {
                int i17 = (((i16 * 2) + 1) * i14) + i12;
                if (this.f1313t == i15) {
                    canvas2.drawCircle((float) i17, (float) (i10 - (i9 / 3)), (float) this.f1306m, this.f1303i);
                    int i18 = this.f1309p;
                    if (i18 != 0) {
                        this.f1301g.setColor(i18);
                    }
                } else {
                    int i19 = this.f1308o;
                    if (i19 != 0) {
                        this.f1301g.setColor(i19);
                    }
                }
                if (i15 < this.f1312s || i15 > this.f1311r) {
                    paint = this.f1302h;
                } else {
                    paint = this.f1301g;
                }
                canvas2.drawText(strArr[i15], (float) i17, (float) i10, paint);
                i16++;
                if (i16 == i13) {
                    i10 += i6;
                    i16 = 0;
                }
                i15++;
            } else {
                return;
            }
        }
    }

    public final void onMeasure(int i6, int i9) {
        setMeasuredDimension(View.MeasureSpec.getSize(i6), (this.f1305l * 2) + (this.f1300f * this.f1297c));
    }

    public final void onSizeChanged(int i6, int i9, int i10, int i11) {
        this.f1299e = i6;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        C1867d dVar;
        if (motionEvent.getAction() == 1) {
            float x = motionEvent.getX();
            float y8 = motionEvent.getY();
            int i6 = this.f1298d;
            float f9 = (float) i6;
            int i9 = -1;
            if (x >= f9) {
                int i10 = this.f1299e - i6;
                if (x <= ((float) i10)) {
                    int i11 = ((int) (y8 - ((float) this.f1305l))) / this.f1300f;
                    float f10 = x - f9;
                    int i12 = this.f1295a;
                    int i13 = (i11 * i12) + ((int) ((f10 * ((float) i12)) / ((float) (i10 - i6)))) + 1;
                    if (i13 >= 0 && i13 <= this.f1296b) {
                        i9 = i13 - 1;
                    }
                }
            }
            if (i9 >= 0 && (dVar = this.f1314u) != null) {
                h hVar = (h) dVar.f24375b;
                if (i9 >= hVar.f1315a && i9 <= hVar.f1316b) {
                    hVar.f1317c = i9;
                    hVar.notifyDataSetChanged();
                    c cVar = hVar.f1320f;
                    if (cVar != null) {
                        MonthPickerView monthPickerView = (MonthPickerView) cVar.f3545b;
                        monthPickerView.f17604i = i9;
                        String str = monthPickerView.f17605k[i9];
                        TextView textView = monthPickerView.f17599d;
                        textView.setText(str);
                        monthPickerView.f17597b.setVisibility(8);
                        monthPickerView.f17596a.setVisibility(0);
                        textView.setTextColor(monthPickerView.f17603h);
                        monthPickerView.f17600e.setTextColor(monthPickerView.f17602g);
                    }
                }
            }
        }
        return true;
    }
}
