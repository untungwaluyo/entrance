package p;

import android.view.View;
import androidx.appcompat.widget.SearchView;

public final class I0 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f21686a;

    public I0(SearchView searchView) {
        this.f21686a = searchView;
    }

    public final void onFocusChange(View view, boolean z9) {
        SearchView searchView = this.f21686a;
        View.OnFocusChangeListener onFocusChangeListener = searchView.f7031L;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(searchView, z9);
        }
    }
}
