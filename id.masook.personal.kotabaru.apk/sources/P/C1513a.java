package p;

import V.P;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* renamed from: p.a  reason: case insensitive filesystem */
public final class C1513a implements P {

    /* renamed from: a  reason: collision with root package name */
    public boolean f21756a;

    /* renamed from: b  reason: collision with root package name */
    public int f21757b;

    /* renamed from: c  reason: collision with root package name */
    public final View f21758c;

    public C1513a(FloatingActionButton floatingActionButton) {
        this.f21756a = false;
        this.f21757b = 0;
        this.f21758c = floatingActionButton;
    }

    public void a() {
        if (!this.f21756a) {
            ActionBarContextView actionBarContextView = (ActionBarContextView) this.f21758c;
            actionBarContextView.f6887f = null;
            C1513a.super.setVisibility(this.f21757b);
        }
    }

    public void b() {
        this.f21756a = true;
    }

    public void c() {
        C1513a.super.setVisibility(0);
        this.f21756a = false;
    }

    public C1513a(ActionBarContextView actionBarContextView) {
        this.f21758c = actionBarContextView;
        this.f21756a = false;
    }
}
