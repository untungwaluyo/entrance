package g6;

import android.view.View;
import android.widget.TextView;
import d0.C0828b;
import d0.g;
import id.masook.masookpersonal.data.remote.models.Aktivitas;

public abstract class m0 extends g {

    /* renamed from: t  reason: collision with root package name */
    public final TextView f16655t;

    /* renamed from: u  reason: collision with root package name */
    public final TextView f16656u;

    /* renamed from: v  reason: collision with root package name */
    public final TextView f16657v;

    /* renamed from: w  reason: collision with root package name */
    public Aktivitas f16658w;
    public String x;

    public m0(C0828b bVar, View view, TextView textView, TextView textView2, TextView textView3) {
        super(bVar, view, 0);
        this.f16655t = textView;
        this.f16656u = textView2;
        this.f16657v = textView3;
    }

    public abstract void G(String str);
}
