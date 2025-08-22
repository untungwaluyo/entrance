package p;

import android.view.KeyEvent;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;

public final class J0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f21687a;

    public J0(SearchView searchView) {
        this.f21687a = searchView;
    }

    public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
        this.f21687a.s();
        return true;
    }
}
