package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

public final class h extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final k f21051a;

    /* renamed from: b  reason: collision with root package name */
    public int f21052b = -1;

    /* renamed from: c  reason: collision with root package name */
    public boolean f21053c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f21054d;

    /* renamed from: e  reason: collision with root package name */
    public final LayoutInflater f21055e;

    /* renamed from: f  reason: collision with root package name */
    public final int f21056f;

    public h(k kVar, LayoutInflater layoutInflater, boolean z9, int i6) {
        this.f21054d = z9;
        this.f21055e = layoutInflater;
        this.f21051a = kVar;
        this.f21056f = i6;
        a();
    }

    public final void a() {
        k kVar = this.f21051a;
        m mVar = kVar.f21078v;
        if (mVar != null) {
            kVar.i();
            ArrayList arrayList = kVar.j;
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                if (((m) arrayList.get(i6)) == mVar) {
                    this.f21052b = i6;
                    return;
                }
            }
        }
        this.f21052b = -1;
    }

    /* renamed from: b */
    public final m getItem(int i6) {
        ArrayList arrayList;
        k kVar = this.f21051a;
        if (this.f21054d) {
            kVar.i();
            arrayList = kVar.j;
        } else {
            arrayList = kVar.l();
        }
        int i9 = this.f21052b;
        if (i9 >= 0 && i6 >= i9) {
            i6++;
        }
        return (m) arrayList.get(i6);
    }

    public final int getCount() {
        ArrayList arrayList;
        k kVar = this.f21051a;
        if (this.f21054d) {
            kVar.i();
            arrayList = kVar.j;
        } else {
            arrayList = kVar.l();
        }
        if (this.f21052b < 0) {
            return arrayList.size();
        }
        return arrayList.size() - 1;
    }

    public final long getItemId(int i6) {
        return (long) i6;
    }

    public final View getView(int i6, View view, ViewGroup viewGroup) {
        int i9;
        boolean z9 = false;
        if (view == null) {
            view = this.f21055e.inflate(this.f21056f, viewGroup, false);
        }
        int i10 = getItem(i6).f21087b;
        int i11 = i6 - 1;
        if (i11 >= 0) {
            i9 = getItem(i11).f21087b;
        } else {
            i9 = i10;
        }
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f21051a.m() && i10 != i9) {
            z9 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z9);
        x xVar = (x) view;
        if (this.f21053c) {
            listMenuItemView.setForceShowIcon(true);
        }
        xVar.a(getItem(i6));
        return view;
    }

    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
