package E6;

import android.widget.RadioGroup;
import id.masook.personal.kotabaru.R;

public final /* synthetic */ class a implements RadioGroup.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f1028a;

    public /* synthetic */ a(c cVar) {
        this.f1028a = cVar;
    }

    public final void onCheckedChanged(RadioGroup radioGroup, int i6) {
        c cVar = this.f1028a;
        if (i6 == R.id.rbDiajukan) {
            cVar.f1033D0 = "4";
        } else if (i6 == R.id.rbDisetujui) {
            cVar.f1033D0 = "5";
        } else if (i6 == R.id.rbDitolak) {
            cVar.f1033D0 = "6";
        } else if (i6 == R.id.rbDibatalkan) {
            cVar.f1033D0 = "8";
        } else {
            cVar.f1033D0 = null;
        }
    }
}
