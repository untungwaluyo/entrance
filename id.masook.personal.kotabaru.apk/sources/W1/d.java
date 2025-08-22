package W1;

import U3.a;
import android.view.View;
import android.view.ViewTreeObserver;
import d2.m;

public final class d implements ViewTreeObserver.OnDrawListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f6159a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f6160b;

    public d(e eVar, View view) {
        this.f6160b = eVar;
        this.f6159a = view;
    }

    public final void onDraw() {
        m.f().post(new a(18, this, this, false));
    }
}
