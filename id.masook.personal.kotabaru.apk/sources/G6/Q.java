package g6;

import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import d0.C0828b;
import d0.g;
import id.masook.masookpersonal.data.remote.models.Kuesioner;

public abstract class Q extends g {

    /* renamed from: z  reason: collision with root package name */
    public static final /* synthetic */ int f16462z = 0;

    /* renamed from: t  reason: collision with root package name */
    public final Button f16463t;

    /* renamed from: u  reason: collision with root package name */
    public final ConstraintLayout f16464u;

    /* renamed from: v  reason: collision with root package name */
    public final LinearLayoutCompat f16465v;

    /* renamed from: w  reason: collision with root package name */
    public final ProgressBar f16466w;
    public final TextView x;

    /* renamed from: y  reason: collision with root package name */
    public Kuesioner f16467y;

    public Q(C0828b bVar, View view, Button button, ConstraintLayout constraintLayout, LinearLayoutCompat linearLayoutCompat, ProgressBar progressBar, TextView textView) {
        super(bVar, view, 0);
        this.f16463t = button;
        this.f16464u = constraintLayout;
        this.f16465v = linearLayoutCompat;
        this.f16466w = progressBar;
        this.x = textView;
    }
}
