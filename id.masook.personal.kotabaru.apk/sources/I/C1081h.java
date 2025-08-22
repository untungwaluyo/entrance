package i;

import K5.h;
import android.view.LayoutInflater;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import e.C0859a;

/* renamed from: i.h  reason: case insensitive filesystem */
public final class C1081h implements C0859a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f17318a;

    public C1081h(AppCompatActivity appCompatActivity) {
        this.f17318a = appCompatActivity;
    }

    public final void a(ComponentActivity componentActivity) {
        AppCompatActivity appCompatActivity = this.f17318a;
        C1085l p5 = appCompatActivity.p();
        C1097x xVar = (C1097x) p5;
        LayoutInflater from = LayoutInflater.from(xVar.f17388k);
        if (from.getFactory() == null) {
            from.setFactory2(xVar);
        } else {
            boolean z9 = from.getFactory2() instanceof C1097x;
        }
        ((h) appCompatActivity.f6827d.f3556c).p("androidx:appcompat");
        p5.c();
    }
}
