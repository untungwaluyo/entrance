package F5;

import android.view.View;
import id.jagr.mod.hanggar.monthandyearpicker.MonthPickerView;

public final class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1293a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MonthPickerView f1294b;

    public /* synthetic */ d(MonthPickerView monthPickerView, int i6) {
        this.f1293a = i6;
        this.f1294b = monthPickerView;
    }

    public final void onClick(View view) {
        switch (this.f1293a) {
            case 0:
                this.f1294b.getClass();
                throw null;
            case 1:
                this.f1294b.getClass();
                throw null;
            case 2:
                MonthPickerView monthPickerView = this.f1294b;
                if (monthPickerView.f17597b.getVisibility() == 8) {
                    monthPickerView.f17596a.setVisibility(8);
                    monthPickerView.f17597b.setVisibility(0);
                    monthPickerView.f17600e.setTextColor(monthPickerView.f17603h);
                    monthPickerView.f17599d.setTextColor(monthPickerView.f17602g);
                    return;
                }
                return;
            default:
                MonthPickerView monthPickerView2 = this.f1294b;
                if (monthPickerView2.f17596a.getVisibility() == 8) {
                    monthPickerView2.f17597b.setVisibility(8);
                    monthPickerView2.f17596a.setVisibility(0);
                    monthPickerView2.f17600e.setTextColor(monthPickerView2.f17602g);
                    monthPickerView2.f17599d.setTextColor(monthPickerView2.f17603h);
                    return;
                }
                return;
        }
    }
}
