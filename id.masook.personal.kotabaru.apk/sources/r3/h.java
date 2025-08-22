package r3;

import S0.c;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import h0.C1015a;
import java.util.HashMap;
import java.util.HashSet;
import y3.C1879f;

public final class h implements ViewGroup.OnHierarchyChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f22859a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ChipGroup f22860b;

    public h(ChipGroup chipGroup) {
        this.f22860b = chipGroup;
    }

    public final void onChildViewAdded(View view, View view2) {
        ChipGroup chipGroup = this.f22860b;
        if (view == chipGroup && (view2 instanceof Chip)) {
            if (view2.getId() == -1) {
                view2.setId(ViewCompat.f());
            }
            Chip chip = (Chip) view2;
            c cVar = chipGroup.f13920h;
            ((HashMap) cVar.f5260c).put(Integer.valueOf(chip.getId()), chip);
            if (chip.isChecked()) {
                cVar.a(chip);
            }
            chip.setInternalOnCheckedChangeListener(new C1015a((Object) cVar));
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f22859a;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewAdded(view, view2);
        }
    }

    public final void onChildViewRemoved(View view, View view2) {
        ChipGroup chipGroup = this.f22860b;
        if (view == chipGroup && (view2 instanceof Chip)) {
            Chip chip = (Chip) view2;
            c cVar = chipGroup.f13920h;
            cVar.getClass();
            chip.setInternalOnCheckedChangeListener((C1879f) null);
            ((HashMap) cVar.f5260c).remove(Integer.valueOf(chip.getId()));
            ((HashSet) cVar.f5261d).remove(Integer.valueOf(chip.getId()));
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f22859a;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewRemoved(view, view2);
        }
    }
}
