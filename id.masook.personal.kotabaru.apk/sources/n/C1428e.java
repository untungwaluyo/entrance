package n;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import o.z;

/* renamed from: n.e  reason: case insensitive filesystem */
public final class C1428e extends ActionMode {

    /* renamed from: a  reason: collision with root package name */
    public final Context f20687a;

    /* renamed from: b  reason: collision with root package name */
    public final C1424a f20688b;

    public C1428e(Context context, C1424a aVar) {
        this.f20687a = context;
        this.f20688b = aVar;
    }

    public final void finish() {
        this.f20688b.a();
    }

    public final View getCustomView() {
        return this.f20688b.b();
    }

    public final Menu getMenu() {
        return new z(this.f20687a, this.f20688b.c());
    }

    public final MenuInflater getMenuInflater() {
        return this.f20688b.d();
    }

    public final CharSequence getSubtitle() {
        return this.f20688b.e();
    }

    public final Object getTag() {
        return this.f20688b.f20673a;
    }

    public final CharSequence getTitle() {
        return this.f20688b.f();
    }

    public final boolean getTitleOptionalHint() {
        return this.f20688b.f20674b;
    }

    public final void invalidate() {
        this.f20688b.g();
    }

    public final boolean isTitleOptional() {
        return this.f20688b.h();
    }

    public final void setCustomView(View view) {
        this.f20688b.i(view);
    }

    public final void setSubtitle(CharSequence charSequence) {
        this.f20688b.k(charSequence);
    }

    public final void setTag(Object obj) {
        this.f20688b.f20673a = obj;
    }

    public final void setTitle(CharSequence charSequence) {
        this.f20688b.m(charSequence);
    }

    public final void setTitleOptionalHint(boolean z9) {
        this.f20688b.o(z9);
    }

    public final void setSubtitle(int i6) {
        this.f20688b.j(i6);
    }

    public final void setTitle(int i6) {
        this.f20688b.l(i6);
    }
}
