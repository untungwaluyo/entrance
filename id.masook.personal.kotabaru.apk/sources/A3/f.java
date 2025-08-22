package A3;

import H0.Y;
import H2.o;
import K4.c;
import L.b;
import androidx.recyclerview.widget.RecyclerView;
import c1.K;
import com.google.android.material.datepicker.l;
import id.jagr.mod.hanggar.monthandyearpicker.YearPickerView;
import java.util.ArrayList;
import java.util.List;
import n0.C1436f;

public final class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f36a;

    /* renamed from: b  reason: collision with root package name */
    public final int f37b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f38c;

    public /* synthetic */ f(Object obj, int i6, int i9) {
        this.f36a = i9;
        this.f38c = obj;
        this.f37b = i6;
    }

    public final void run() {
        Y y8;
        switch (this.f36a) {
            case 0:
                ((i) this.f38c).i(this.f37b);
                return;
            case 1:
                YearPickerView yearPickerView = (YearPickerView) this.f38c;
                int i6 = this.f37b - yearPickerView.f17606a.f1327d;
                if (i6 >= 0) {
                    yearPickerView.setSelectionCentered(i6);
                    return;
                }
                return;
            case 2:
                ((o) this.f38c).i(this.f37b);
                return;
            case 3:
                b bVar = (b) ((c) this.f38c).f3545b;
                if (bVar != null) {
                    bVar.h(this.f37b);
                    return;
                }
                return;
            case 4:
                RecyclerView recyclerView = ((l) this.f38c).f13977s0;
                if (!recyclerView.x && (y8 = recyclerView.f7768n) != null) {
                    y8.y0(recyclerView, this.f37b);
                    return;
                }
                return;
            default:
                ArrayList arrayList = (ArrayList) this.f38c;
                int size = arrayList.size();
                int i9 = 0;
                if (this.f37b != 1) {
                    while (i9 < size) {
                        ((C1436f) arrayList.get(i9)).a();
                        i9++;
                    }
                    return;
                }
                while (i9 < size) {
                    ((C1436f) arrayList.get(i9)).b();
                    i9++;
                }
                return;
        }
    }

    public f(List list, int i6, Throwable th) {
        this.f36a = 5;
        K.d(list, "initCallbacks cannot be null");
        this.f38c = new ArrayList(list);
        this.f37b = i6;
    }
}
