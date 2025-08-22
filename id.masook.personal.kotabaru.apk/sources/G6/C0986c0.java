package g6;

import M5.b;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import d0.C0828b;
import d0.g;
import id.masook.masookpersonal.data.remote.models.User;

/* renamed from: g6.c0  reason: case insensitive filesystem */
public abstract class C0986c0 extends g {

    /* renamed from: D  reason: collision with root package name */
    public static final /* synthetic */ int f16547D = 0;

    /* renamed from: A  reason: collision with root package name */
    public final TextView f16548A;

    /* renamed from: B  reason: collision with root package name */
    public User f16549B;

    /* renamed from: C  reason: collision with root package name */
    public b f16550C;

    /* renamed from: t  reason: collision with root package name */
    public final Button f16551t;

    /* renamed from: u  reason: collision with root package name */
    public final ConstraintLayout f16552u;

    /* renamed from: v  reason: collision with root package name */
    public final ImageView f16553v;

    /* renamed from: w  reason: collision with root package name */
    public final ImageView f16554w;
    public final ProgressBar x;

    /* renamed from: y  reason: collision with root package name */
    public final TextView f16555y;

    /* renamed from: z  reason: collision with root package name */
    public final TextView f16556z;

    public C0986c0(C0828b bVar, View view, Button button, ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ProgressBar progressBar, TextView textView, TextView textView2, TextView textView3) {
        super(bVar, view, 0);
        this.f16551t = button;
        this.f16552u = constraintLayout;
        this.f16553v = imageView;
        this.f16554w = imageView2;
        this.x = progressBar;
        this.f16555y = textView;
        this.f16556z = textView2;
        this.f16548A = textView3;
    }

    public abstract void G(b bVar);
}
