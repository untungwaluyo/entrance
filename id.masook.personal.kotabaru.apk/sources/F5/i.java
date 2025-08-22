package F5;

import K3.v;
import L8.h;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.SearchView;
import id.jagr.mod.hanggar.monthandyearpicker.MonthPickerView;
import id.jagr.mod.hanggar.monthandyearpicker.YearPickerView;
import kotlin.jvm.internal.j;
import p.C1555v0;
import p.G;

public final class i implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1322a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f1323b;

    public /* synthetic */ i(Object obj, int i6) {
        this.f1322a = i6;
        this.f1323b = obj;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i6, long j) {
        Object obj;
        switch (this.f1322a) {
            case 0:
                YearPickerView yearPickerView = (YearPickerView) this.f1323b;
                k kVar = yearPickerView.f17606a;
                int i9 = kVar.f1327d + i6;
                if (kVar.f1326c != i9) {
                    kVar.f1326c = i9;
                    kVar.notifyDataSetChanged();
                }
                j jVar = yearPickerView.f17609d;
                if (jVar != null) {
                    MonthPickerView monthPickerView = (MonthPickerView) ((h) jVar).f3856b;
                    monthPickerView.j = i9;
                    String e9 = j.e(i9, "");
                    TextView textView = monthPickerView.f17600e;
                    textView.setText(e9);
                    textView.setTextColor(monthPickerView.f17602g);
                    monthPickerView.f17599d.setTextColor(monthPickerView.f17603h);
                    return;
                }
                return;
            case 1:
                View view2 = null;
                v vVar = (v) this.f1323b;
                if (i6 < 0) {
                    C1555v0 v0Var = vVar.f3515e;
                    if (!v0Var.f21934z.isShowing()) {
                        obj = null;
                    } else {
                        obj = v0Var.f21913c.getSelectedItem();
                    }
                } else {
                    obj = vVar.getAdapter().getItem(i6);
                }
                v.a(vVar, obj);
                AdapterView.OnItemClickListener onItemClickListener = vVar.getOnItemClickListener();
                C1555v0 v0Var2 = vVar.f3515e;
                if (onItemClickListener != null) {
                    if (view == null || i6 < 0) {
                        if (v0Var2.f21934z.isShowing()) {
                            view2 = v0Var2.f21913c.getSelectedView();
                        }
                        view = view2;
                        if (!v0Var2.f21934z.isShowing()) {
                            i6 = -1;
                        } else {
                            i6 = v0Var2.f21913c.getSelectedItemPosition();
                        }
                        if (!v0Var2.f21934z.isShowing()) {
                            j = Long.MIN_VALUE;
                        } else {
                            j = v0Var2.f21913c.getSelectedItemId();
                        }
                    }
                    onItemClickListener.onItemClick(v0Var2.f21913c, view, i6, j);
                }
                v0Var2.dismiss();
                return;
            case 2:
                G g5 = (G) this.f1323b;
                g5.f21682H.setSelection(i6);
                AppCompatSpinner appCompatSpinner = g5.f21682H;
                if (appCompatSpinner.getOnItemClickListener() != null) {
                    appCompatSpinner.performItemClick(view, i6, g5.f21679E.getItemId(i6));
                }
                g5.dismiss();
                return;
            default:
                ((SearchView) this.f1323b).p(i6);
                return;
        }
    }
}
