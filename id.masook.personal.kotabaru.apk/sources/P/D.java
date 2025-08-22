package p;

import B1.j;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.appcompat.widget.AppCompatSpinner;
import i.C1077d;
import i.C1080g;

public final class D implements I, DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public C1080g f21653a;

    /* renamed from: b  reason: collision with root package name */
    public E f21654b;

    /* renamed from: c  reason: collision with root package name */
    public CharSequence f21655c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AppCompatSpinner f21656d;

    public D(AppCompatSpinner appCompatSpinner) {
        this.f21656d = appCompatSpinner;
    }

    public final boolean a() {
        C1080g gVar = this.f21653a;
        if (gVar != null) {
            return gVar.isShowing();
        }
        return false;
    }

    public final int b() {
        return 0;
    }

    public final void dismiss() {
        C1080g gVar = this.f21653a;
        if (gVar != null) {
            gVar.dismiss();
            this.f21653a = null;
        }
    }

    public final Drawable e() {
        return null;
    }

    public final void g(CharSequence charSequence) {
        this.f21655c = charSequence;
    }

    public final void l(int i6, int i9) {
        if (this.f21654b != null) {
            AppCompatSpinner appCompatSpinner = this.f21656d;
            j jVar = new j(appCompatSpinner.getPopupContext());
            CharSequence charSequence = this.f21655c;
            C1077d dVar = (C1077d) jVar.f360b;
            if (charSequence != null) {
                dVar.f17289d = charSequence;
            }
            E e9 = this.f21654b;
            int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
            dVar.f17292g = e9;
            dVar.f17293h = this;
            dVar.j = selectedItemPosition;
            dVar.f17294i = true;
            C1080g b9 = jVar.b();
            this.f21653a = b9;
            AlertController$RecycleListView alertController$RecycleListView = b9.f17317f.f17299e;
            alertController$RecycleListView.setTextDirection(i6);
            alertController$RecycleListView.setTextAlignment(i9);
            this.f21653a.show();
        }
    }

    public final int m() {
        return 0;
    }

    public final CharSequence n() {
        return this.f21655c;
    }

    public final void onClick(DialogInterface dialogInterface, int i6) {
        AppCompatSpinner appCompatSpinner = this.f21656d;
        appCompatSpinner.setSelection(i6);
        if (appCompatSpinner.getOnItemClickListener() != null) {
            appCompatSpinner.performItemClick((View) null, i6, this.f21654b.getItemId(i6));
        }
        dismiss();
    }

    public final void p(ListAdapter listAdapter) {
        this.f21654b = (E) listAdapter;
    }

    public final void h(Drawable drawable) {
    }

    public final void i(int i6) {
    }

    public final void j(int i6) {
    }

    public final void k(int i6) {
    }
}
