package com.microsoft.clarity.g;

import H7.r;
import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import com.microsoft.clarity.models.viewhierarchy.EditTextInfo;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.t;

/* renamed from: com.microsoft.clarity.g.l  reason: case insensitive filesystem */
public final class C0735l extends l implements V7.l {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0731h f14867a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Window f14868b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ t f14869c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ C0741s f14870d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f14871e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ View f14872f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ t f14873g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0735l(C0731h hVar, Window window, t tVar, C0741s sVar, boolean z9, View view, t tVar2) {
        super(1);
        this.f14867a = hVar;
        this.f14868b = window;
        this.f14869c = tVar;
        this.f14870d = sVar;
        this.f14871e = z9;
        this.f14872f = view;
        this.f14873g = tVar2;
    }

    public final Object invoke(Object obj) {
        EditText editText;
        Point point = (Point) obj;
        k.f(point, "rootViewLocationOnScreen");
        this.f14867a.f14842c.set(point.x, point.y);
        if (this.f14867a.f14848i == null) {
            View currentFocus = this.f14868b.getCurrentFocus();
            if (currentFocus instanceof EditText) {
                editText = (EditText) currentFocus;
            } else {
                editText = null;
            }
            if (editText != null) {
                this.f14867a.f14848i = new EditTextInfo(editText.hashCode(), editText.length());
            }
        }
        t tVar = this.f14869c;
        C0741s sVar = this.f14870d;
        View rootView = this.f14868b.getDecorView().getRootView();
        k.e(rootView, "window.decorView.rootView");
        tVar.f20330a = sVar.a(rootView, (ViewGroup) null, this.f14871e, true, this.f14867a);
        if (k.a(this.f14868b.getDecorView().getRootView(), this.f14872f)) {
            this.f14873g.f20330a = this.f14869c.f20330a;
        }
        return r.f2055a;
    }
}
