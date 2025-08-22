package id.jagr.mod.hanggar.monthandyearpicker;

import A3.f;
import F5.i;
import F5.j;
import F5.k;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ListView;
import id.masook.personal.kotabaru.R;
import java.util.HashMap;

public class YearPickerView extends ListView {

    /* renamed from: a  reason: collision with root package name */
    public final k f17606a;

    /* renamed from: b  reason: collision with root package name */
    public final int f17607b;

    /* renamed from: c  reason: collision with root package name */
    public final int f17608c;

    /* renamed from: d  reason: collision with root package name */
    public j f17609d;

    /* renamed from: e  reason: collision with root package name */
    public HashMap f17610e;

    public YearPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.style.MonthPickerDialogStyle);
        setLayoutParams(new AbsListView.LayoutParams(-1, -2));
        Resources resources = context.getResources();
        this.f17607b = resources.getDimensionPixelOffset(R.dimen.datepicker_view_animator_height);
        this.f17608c = resources.getDimensionPixelOffset(R.dimen.datepicker_year_label_height);
        setOnItemClickListener(new i(this, 0));
        k kVar = new k(this, getContext());
        this.f17606a = kVar;
        setAdapter(kVar);
        super.setSelector(17170445);
    }

    public int getFirstPositionOffset() {
        View childAt = getChildAt(0);
        if (childAt == null) {
            return 0;
        }
        return childAt.getTop();
    }

    public void setActivatedYear(int i6) {
        k kVar = this.f17606a;
        if (i6 < kVar.f1327d || i6 > kVar.f1328e) {
            throw new IllegalArgumentException("activated date is not in range");
        }
        kVar.f1326c = i6;
        kVar.f1330g.setYear(i6);
    }

    public void setColors(HashMap<String, Integer> hashMap) {
        this.f17610e = hashMap;
    }

    public void setMaxYear(int i6) {
        k kVar = this.f17606a;
        kVar.f1328e = i6;
        kVar.f1329f = (i6 - kVar.f1327d) + 1;
        kVar.notifyDataSetInvalidated();
    }

    public void setMinYear(int i6) {
        k kVar = this.f17606a;
        kVar.f1327d = i6;
        kVar.f1329f = (kVar.f1328e - i6) + 1;
        kVar.notifyDataSetInvalidated();
    }

    public void setOnYearSelectedListener(j jVar) {
        this.f17609d = jVar;
    }

    public void setSelectionCentered(int i6) {
        setSelectionFromTop(i6, (this.f17607b / 2) - (this.f17608c / 2));
    }

    public void setYear(int i6) {
        k kVar = this.f17606a;
        if (kVar.f1326c != i6) {
            kVar.f1326c = i6;
            kVar.notifyDataSetChanged();
        }
        post(new f((Object) this, i6, 1));
    }
}
