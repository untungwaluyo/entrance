package x6;

import android.view.MenuItem;
import android.widget.PopupMenu;
import id.masook.masookpersonal.ui.cuti.detailCuti.DetailCutiActivity;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

public final /* synthetic */ class b implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f24167a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DetailCutiActivity f24168b;

    public /* synthetic */ b(DetailCutiActivity detailCutiActivity, int i6) {
        this.f24167a = i6;
        this.f24168b = detailCutiActivity;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        DetailCutiActivity detailCutiActivity = this.f24168b;
        switch (this.f24167a) {
            case 0:
                int i6 = DetailCutiActivity.f17704R;
                k.c(menuItem);
                detailCutiActivity.getClass();
                int itemId = menuItem.getItemId();
                if (itemId == R.id.approv) {
                    detailCutiActivity.r(5);
                } else if (itemId == R.id.rejected) {
                    detailCutiActivity.r(6);
                }
                return true;
            case 1:
                int i9 = DetailCutiActivity.f17704R;
                k.c(menuItem);
                detailCutiActivity.getClass();
                if (menuItem.getItemId() == R.id.batal_approv) {
                    detailCutiActivity.r(7);
                }
                return true;
            case 2:
                int i10 = DetailCutiActivity.f17704R;
                k.c(menuItem);
                detailCutiActivity.u(menuItem);
                return true;
            default:
                int i11 = DetailCutiActivity.f17704R;
                k.c(menuItem);
                detailCutiActivity.u(menuItem);
                return true;
        }
    }
}
