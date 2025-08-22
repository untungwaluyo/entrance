package o;

import B1.j;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import i.C1077d;
import i.C1080g;

public final class g implements w, AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public Context f21045a;

    /* renamed from: b  reason: collision with root package name */
    public LayoutInflater f21046b;

    /* renamed from: c  reason: collision with root package name */
    public k f21047c;

    /* renamed from: d  reason: collision with root package name */
    public ExpandedMenuView f21048d;

    /* renamed from: e  reason: collision with root package name */
    public v f21049e;

    /* renamed from: f  reason: collision with root package name */
    public f f21050f;

    public g(ContextWrapper contextWrapper) {
        this.f21045a = contextWrapper;
        this.f21046b = LayoutInflater.from(contextWrapper);
    }

    public final void b(k kVar, boolean z9) {
        v vVar = this.f21049e;
        if (vVar != null) {
            vVar.b(kVar, z9);
        }
    }

    public final void d(Parcelable parcelable) {
        SparseArray sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f21048d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    public final void e(boolean z9) {
        f fVar = this.f21050f;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    public final boolean g(m mVar) {
        return false;
    }

    public final int getId() {
        return 0;
    }

    public final void h(v vVar) {
        throw null;
    }

    public final void i(Context context, k kVar) {
        if (this.f21045a != null) {
            this.f21045a = context;
            if (this.f21046b == null) {
                this.f21046b = LayoutInflater.from(context);
            }
        }
        this.f21047c = kVar;
        f fVar = this.f21050f;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    public final boolean j() {
        return false;
    }

    public final Parcelable k() {
        if (this.f21048d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray sparseArray = new SparseArray();
        ExpandedMenuView expandedMenuView = this.f21048d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [android.content.DialogInterface$OnClickListener, o.v, java.lang.Object, o.l, android.content.DialogInterface$OnDismissListener] */
    public final boolean l(C c9) {
        if (!c9.hasVisibleItems()) {
            return false;
        }
        ? obj = new Object();
        obj.f21080a = c9;
        Context context = c9.f21058a;
        j jVar = new j(context);
        C1077d dVar = (C1077d) jVar.f360b;
        g gVar = new g(dVar.f17286a);
        obj.f21082c = gVar;
        gVar.f21049e = obj;
        c9.b(gVar, context);
        g gVar2 = obj.f21082c;
        if (gVar2.f21050f == null) {
            gVar2.f21050f = new f(gVar2);
        }
        dVar.f17292g = gVar2.f21050f;
        dVar.f17293h = obj;
        View view = c9.f21071o;
        if (view != null) {
            dVar.f17290e = view;
        } else {
            dVar.f17288c = c9.f21070n;
            dVar.f17289d = c9.f21069m;
        }
        dVar.f17291f = obj;
        C1080g b9 = jVar.b();
        obj.f21081b = b9;
        b9.setOnDismissListener(obj);
        WindowManager.LayoutParams attributes = obj.f21081b.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        obj.f21081b.show();
        v vVar = this.f21049e;
        if (vVar == null) {
            return true;
        }
        vVar.i(c9);
        return true;
    }

    public final boolean m(m mVar) {
        return false;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i6, long j) {
        this.f21047c.q(this.f21050f.getItem(i6), this, 0);
    }
}
