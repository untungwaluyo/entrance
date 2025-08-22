package com.google.android.material.datepicker;

import A3.f;
import A3.k;
import H0.L;
import a1.C0258e;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import id.masook.personal.kotabaru.R;
import y1.C1868e;

public final class l<S> extends x {

    /* renamed from: W  reason: collision with root package name */
    public int f13970W;

    /* renamed from: X  reason: collision with root package name */
    public z f13971X;

    /* renamed from: Y  reason: collision with root package name */
    public C0647b f13972Y;

    /* renamed from: Z  reason: collision with root package name */
    public s f13973Z;

    /* renamed from: p0  reason: collision with root package name */
    public int f13974p0;

    /* renamed from: q0  reason: collision with root package name */
    public C0648c f13975q0;

    /* renamed from: r0  reason: collision with root package name */
    public RecyclerView f13976r0;

    /* renamed from: s0  reason: collision with root package name */
    public RecyclerView f13977s0;

    /* renamed from: t0  reason: collision with root package name */
    public View f13978t0;

    /* renamed from: u0  reason: collision with root package name */
    public View f13979u0;
    public View v0;

    /* renamed from: w0  reason: collision with root package name */
    public View f13980w0;

    public final void B(Bundle bundle) {
        super.B(bundle);
        if (bundle == null) {
            bundle = this.f23095g;
        }
        this.f13970W = bundle.getInt("THEME_RES_ID_KEY");
        this.f13971X = (z) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f13972Y = (C0647b) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        if (bundle.getParcelable("DAY_VIEW_DECORATOR_KEY") == null) {
            this.f13973Z = (s) bundle.getParcelable("CURRENT_MONTH_KEY");
            return;
        }
        throw new ClassCastException();
    }

    public final View C(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i6;
        int i9;
        C0651f fVar;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(n(), this.f13970W);
        this.f13975q0 = new C0648c(contextThemeWrapper);
        LayoutInflater cloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        s sVar = this.f13972Y.f13936a;
        if (q.k0(contextThemeWrapper, 16843277)) {
            i9 = R.layout.mtrl_calendar_vertical;
            i6 = 1;
        } else {
            i9 = R.layout.mtrl_calendar_horizontal;
            i6 = 0;
        }
        View inflate = cloneInContext.inflate(i9, viewGroup, false);
        Resources resources = R().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_days_of_week_height);
        int i10 = t.f14031f;
        int i11 = dimensionPixelOffset + dimensionPixelSize;
        inflate.setMinimumHeight(i11 + (resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_vertical_padding) * (i10 - 1)) + (resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_height) * i10) + resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) inflate.findViewById(R.id.mtrl_calendar_days_of_week);
        ViewCompat.b0(gridView, new h(0));
        int i12 = this.f13972Y.f13940e;
        if (i12 <= 0) {
            fVar = new C0651f();
        }
        gridView.setAdapter(fVar);
        gridView.setNumColumns(sVar.f14027d);
        gridView.setEnabled(false);
        this.f13977s0 = (RecyclerView) inflate.findViewById(R.id.mtrl_calendar_months);
        this.f13977s0.setLayoutManager(new i(this, i6, i6));
        this.f13977s0.setTag("MONTHS_VIEW_GROUP_TAG");
        w wVar = new w(contextThemeWrapper, this.f13971X, this.f13972Y, new C1868e(this, 20));
        this.f13977s0.setAdapter(wVar);
        int integer = contextThemeWrapper.getResources().getInteger(R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
        this.f13976r0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f13976r0.setLayoutManager(new GridLayoutManager(integer));
            this.f13976r0.setAdapter(new F(this));
            this.f13976r0.i(new j(this));
        }
        if (inflate.findViewById(R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) inflate.findViewById(R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            ViewCompat.b0(materialButton, new C0258e(this, 1));
            View findViewById = inflate.findViewById(R.id.month_navigation_previous);
            this.f13978t0 = findViewById;
            findViewById.setTag("NAVIGATION_PREV_TAG");
            View findViewById2 = inflate.findViewById(R.id.month_navigation_next);
            this.f13979u0 = findViewById2;
            findViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.v0 = inflate.findViewById(R.id.mtrl_calendar_year_selector_frame);
            this.f13980w0 = inflate.findViewById(R.id.mtrl_calendar_day_selector_frame);
            b0(1);
            materialButton.setText(this.f13973Z.d());
            this.f13977s0.j(new k(this, wVar, materialButton));
            materialButton.setOnClickListener(new k(this, 1));
            this.f13979u0.setOnClickListener(new g(this, wVar, 1));
            this.f13978t0.setOnClickListener(new g(this, wVar, 0));
        }
        if (!q.k0(contextThemeWrapper, 16843277)) {
            new L().a(this.f13977s0);
        }
        this.f13977s0.f0(wVar.f14042d.f13936a.e(this.f13973Z));
        ViewCompat.b0(this.f13977s0, new h(1));
        return inflate;
    }

    public final void J(Bundle bundle) {
        bundle.putInt("THEME_RES_ID_KEY", this.f13970W);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f13971X);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f13972Y);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", (Parcelable) null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f13973Z);
    }

    public final void Z(o oVar) {
        this.f14046V.add(oVar);
    }

    public final void a0(s sVar) {
        boolean z9;
        w wVar = (w) this.f13977s0.getAdapter();
        int e9 = wVar.f14042d.f13936a.e(sVar);
        int e10 = e9 - wVar.f14042d.f13936a.e(this.f13973Z);
        boolean z10 = false;
        if (Math.abs(e10) > 3) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (e10 > 0) {
            z10 = true;
        }
        this.f13973Z = sVar;
        if (z9 && z10) {
            this.f13977s0.f0(e9 - 3);
            this.f13977s0.post(new f((Object) this, e9, 4));
        } else if (z9) {
            this.f13977s0.f0(e9 + 3);
            this.f13977s0.post(new f((Object) this, e9, 4));
        } else {
            this.f13977s0.post(new f((Object) this, e9, 4));
        }
    }

    public final void b0(int i6) {
        this.f13974p0 = i6;
        if (i6 == 2) {
            this.f13976r0.getLayoutManager().o0(this.f13973Z.f14026c - ((F) this.f13976r0.getAdapter()).f13926d.f13972Y.f13936a.f14026c);
            this.v0.setVisibility(0);
            this.f13980w0.setVisibility(8);
            this.f13978t0.setVisibility(8);
            this.f13979u0.setVisibility(8);
        } else if (i6 == 1) {
            this.v0.setVisibility(8);
            this.f13980w0.setVisibility(0);
            this.f13978t0.setVisibility(0);
            this.f13979u0.setVisibility(0);
            a0(this.f13973Z);
        }
    }
}
