package F5;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import id.jagr.mod.hanggar.monthandyearpicker.YearPickerView;
import id.masook.personal.kotabaru.R;

public final class k extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final int f1324a = R.layout.year_label_text_view;

    /* renamed from: b  reason: collision with root package name */
    public final LayoutInflater f1325b;

    /* renamed from: c  reason: collision with root package name */
    public int f1326c;

    /* renamed from: d  reason: collision with root package name */
    public int f1327d;

    /* renamed from: e  reason: collision with root package name */
    public int f1328e;

    /* renamed from: f  reason: collision with root package name */
    public int f1329f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ YearPickerView f1330g;

    public k(YearPickerView yearPickerView, Context context) {
        this.f1330g = yearPickerView;
        this.f1325b = LayoutInflater.from(context);
    }

    public final boolean areAllItemsEnabled() {
        return true;
    }

    public final int getCount() {
        return this.f1329f;
    }

    public final Object getItem(int i6) {
        return Integer.valueOf(this.f1327d + i6);
    }

    public final long getItemId(int i6) {
        return (long) (this.f1327d + i6);
    }

    public final int getItemViewType(int i6) {
        return 0;
    }

    public final View getView(int i6, View view, ViewGroup viewGroup) {
        boolean z9;
        TextView textView;
        boolean z10 = true;
        if (view == null) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            textView = (TextView) this.f1325b.inflate(this.f1324a, viewGroup, false);
        } else {
            textView = (TextView) view;
        }
        int i9 = this.f1327d + i6;
        if (this.f1326c != i9) {
            z10 = false;
        }
        if (z9 || textView.getTag() != null || textView.getTag().equals(Boolean.valueOf(z10))) {
            YearPickerView yearPickerView = this.f1330g;
            if (z10) {
                if (yearPickerView.f17610e.containsKey("monthBgSelectedColor")) {
                    textView.setTextColor(((Integer) yearPickerView.f17610e.get("monthBgSelectedColor")).intValue());
                }
                textView.setTextSize(25.0f);
            } else {
                if (yearPickerView.f17610e.containsKey("monthFontColorNormal")) {
                    textView.setTextColor(((Integer) yearPickerView.f17610e.get("monthFontColorNormal")).intValue());
                }
                textView.setTextSize(20.0f);
            }
            textView.setTag(Boolean.valueOf(z10));
        }
        textView.setText(Integer.toString(i9));
        return textView;
    }

    public final int getViewTypeCount() {
        return 1;
    }

    public final boolean hasStableIds() {
        return true;
    }

    public final boolean isEmpty() {
        return false;
    }

    public final boolean isEnabled(int i6) {
        return true;
    }
}
