package R6;

import L7.d;
import L7.i;
import V7.l;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import androidx.appcompat.widget.SearchView;
import androidx.lifecycle.Q;
import f8.C0965v;
import f8.C0966w;
import id.masook.masookpersonal.ui.presensi.selectLocation.SelectLocActivity;
import kotlin.jvm.internal.k;

public final class b implements TextWatcher {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5057a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f5058b;

    public /* synthetic */ b(Object obj, int i6) {
        this.f5057a = i6;
        this.f5058b = obj;
    }

    public final void afterTextChanged(Editable editable) {
        switch (this.f5057a) {
            case 0:
                k.f(editable, "editable");
                return;
            case 1:
                ((l) this.f5058b).invoke(String.valueOf(editable));
                return;
            default:
                return;
        }
    }

    public final void beforeTextChanged(CharSequence charSequence, int i6, int i9, int i10) {
        switch (this.f5057a) {
            case 0:
                k.f(charSequence, "charSequence");
                return;
            default:
                return;
        }
    }

    public final void onTextChanged(CharSequence charSequence, int i6, int i9, int i10) {
        Object obj = this.f5058b;
        switch (this.f5057a) {
            case 0:
                k.f(charSequence, "charSequence");
                try {
                    int i11 = SelectLocActivity.f17917M;
                    i iVar = (i) ((SelectLocActivity) obj).f17921E.getValue();
                    String obj2 = charSequence.toString();
                    iVar.getClass();
                    k.f(obj2, "search");
                    C0966w.q(Q.g(iVar), (i) null, (C0965v) null, new h(iVar, obj2, (d) null), 3);
                    return;
                } catch (Exception e9) {
                    e9.printStackTrace();
                    return;
                }
            case 1:
                return;
            default:
                SearchView searchView = (SearchView) obj;
                Editable text = searchView.f7042p.getText();
                searchView.f7043p0 = text;
                boolean isEmpty = TextUtils.isEmpty(text);
                searchView.x(!isEmpty);
                int i12 = 8;
                if (searchView.f7040V && !searchView.f7034O && isEmpty) {
                    searchView.f7052u.setVisibility(8);
                    i12 = 0;
                }
                searchView.f7055w.setVisibility(i12);
                searchView.t();
                searchView.w();
                if (searchView.f7030K != null && !TextUtils.equals(charSequence, searchView.f7041W)) {
                    searchView.f7030K.onQueryTextChange(charSequence.toString());
                }
                searchView.f7041W = charSequence.toString();
                return;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(int i6, int i9, int i10, CharSequence charSequence) {
    }

    private final void c(int i6, int i9, int i10, CharSequence charSequence) {
    }

    private final void d(int i6, int i9, int i10, CharSequence charSequence) {
    }
}
