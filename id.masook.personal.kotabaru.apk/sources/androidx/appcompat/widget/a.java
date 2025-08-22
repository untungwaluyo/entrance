package androidx.appcompat.widget;

import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;

public final class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchView f7152a;

    public a(SearchView searchView) {
        this.f7152a = searchView;
    }

    public final void onClick(View view) {
        String str;
        SearchView searchView = this.f7152a;
        ImageView imageView = searchView.f7050t;
        SearchView.SearchAutoComplete searchAutoComplete = searchView.f7042p;
        if (view == imageView) {
            searchView.y(false);
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
            View.OnClickListener onClickListener = searchView.f7032M;
            if (onClickListener != null) {
                onClickListener.onClick(searchView);
            }
        } else if (view == searchView.f7054v) {
            searchView.o();
        } else if (view == searchView.f7052u) {
            searchView.s();
        } else if (view == searchView.f7055w) {
            SearchableInfo searchableInfo = searchView.f7049s0;
            if (searchableInfo != null) {
                try {
                    if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                        Intent intent = new Intent(searchView.f7027H);
                        ComponentName searchActivity = searchableInfo.getSearchActivity();
                        if (searchActivity == null) {
                            str = null;
                        } else {
                            str = searchActivity.flattenToShortString();
                        }
                        intent.putExtra("calling_package", str);
                        searchView.getContext().startActivity(intent);
                    } else if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                        searchView.getContext().startActivity(searchView.m(searchView.f7028I, searchableInfo));
                    }
                } catch (ActivityNotFoundException unused) {
                }
            }
        } else if (view == searchAutoComplete) {
            searchView.n();
        }
    }
}
