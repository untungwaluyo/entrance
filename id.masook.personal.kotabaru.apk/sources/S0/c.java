package S0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.chip.ChipGroup;
import i.C1096w;
import io.sentry.C1261v1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.k;
import r3.g;
import y3.C1880g;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    public boolean f5258a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f5259b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f5260c;

    /* renamed from: d  reason: collision with root package name */
    public final Serializable f5261d;

    /* renamed from: e  reason: collision with root package name */
    public Object f5262e;

    public c() {
        this.f5260c = new HashMap();
        this.f5261d = new HashSet();
    }

    public boolean a(C1880g gVar) {
        int id2 = gVar.getId();
        HashSet hashSet = (HashSet) this.f5261d;
        if (hashSet.contains(Integer.valueOf(id2))) {
            return false;
        }
        C1880g gVar2 = (C1880g) ((HashMap) this.f5260c).get(Integer.valueOf(c()));
        if (gVar2 != null) {
            e(gVar2, false);
        }
        boolean add = hashSet.add(Integer.valueOf(id2));
        if (!gVar.isChecked()) {
            gVar.setChecked(true);
        }
        return add;
    }

    public ArrayList b(ViewGroup viewGroup) {
        HashSet hashSet = new HashSet((HashSet) this.f5261d);
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if ((childAt instanceof C1880g) && hashSet.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    public int c() {
        if (this.f5258a) {
            HashSet hashSet = (HashSet) this.f5261d;
            if (!hashSet.isEmpty()) {
                return ((Integer) hashSet.iterator().next()).intValue();
            }
        }
        return -1;
    }

    public void d() {
        C1096w wVar = (C1096w) this.f5262e;
        if (wVar != null) {
            new HashSet((HashSet) this.f5261d);
            ChipGroup chipGroup = (ChipGroup) wVar.f17359b;
            g gVar = chipGroup.f13919g;
            if (gVar != null) {
                chipGroup.f13920h.b(chipGroup);
                ChipGroup chipGroup2 = (ChipGroup) ((C1261v1) gVar).f19476a;
                if (chipGroup2.f13920h.f5258a) {
                    chipGroup2.getCheckedChipId();
                    throw null;
                }
            }
        }
    }

    public boolean e(C1880g gVar, boolean z9) {
        int id2 = gVar.getId();
        HashSet hashSet = (HashSet) this.f5261d;
        if (!hashSet.contains(Integer.valueOf(id2))) {
            return false;
        }
        if (!z9 || hashSet.size() != 1 || !hashSet.contains(Integer.valueOf(id2))) {
            boolean remove = hashSet.remove(Integer.valueOf(id2));
            if (gVar.isChecked()) {
                gVar.setChecked(false);
            }
            return remove;
        }
        gVar.setChecked(true);
        return false;
    }

    public c(Context context, String str, b bVar, boolean z9, boolean z10) {
        k.f(context, "context");
        k.f(bVar, "callback");
        this.f5260c = context;
        this.f5261d = str;
        this.f5262e = bVar;
        this.f5258a = z9;
        this.f5259b = z10;
    }
}
