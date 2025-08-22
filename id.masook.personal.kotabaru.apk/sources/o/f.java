package o;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;

public final class f extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public int f21043a = -1;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f21044b;

    public f(g gVar) {
        this.f21044b = gVar;
        a();
    }

    public final void a() {
        k kVar = this.f21044b.f21047c;
        m mVar = kVar.f21078v;
        if (mVar != null) {
            kVar.i();
            ArrayList arrayList = kVar.j;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (((m) arrayList.get(i6)) == mVar) {
                    this.f21043a = i6;
                    return;
                }
            }
        }
        this.f21043a = -1;
    }

    /* renamed from: b */
    public final m getItem(int i6) {
        g gVar = this.f21044b;
        k kVar = gVar.f21047c;
        kVar.i();
        ArrayList arrayList = kVar.j;
        gVar.getClass();
        int i9 = this.f21043a;
        if (i9 >= 0 && i6 >= i9) {
            i6++;
        }
        return (m) arrayList.get(i6);
    }

    public final int getCount() {
        g gVar = this.f21044b;
        k kVar = gVar.f21047c;
        kVar.i();
        int size = kVar.j.size();
        gVar.getClass();
        if (this.f21043a < 0) {
            return size;
        }
        return size - 1;
    }

    public final long getItemId(int i6) {
        return (long) i6;
    }

    public final View getView(int i6, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f21044b.f21046b.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((x) view).a(getItem(i6));
        return view;
    }

    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
