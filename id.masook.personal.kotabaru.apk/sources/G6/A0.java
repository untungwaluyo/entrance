package g6;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import d0.C0828b;
import d0.g;
import id.masook.masookpersonal.data.remote.models.AktivitasPresensiManual;

public abstract class A0 extends g {

    /* renamed from: A  reason: collision with root package name */
    public final View f16345A;

    /* renamed from: B  reason: collision with root package name */
    public AktivitasPresensiManual f16346B;

    /* renamed from: t  reason: collision with root package name */
    public final AppCompatButton f16347t;

    /* renamed from: u  reason: collision with root package name */
    public final LinearLayout f16348u;

    /* renamed from: v  reason: collision with root package name */
    public final TextView f16349v;

    /* renamed from: w  reason: collision with root package name */
    public final TextView f16350w;
    public final TextView x;

    /* renamed from: y  reason: collision with root package name */
    public final ImageView f16351y;

    /* renamed from: z  reason: collision with root package name */
    public final TextView f16352z;

    public A0(C0828b bVar, View view, AppCompatButton appCompatButton, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, ImageView imageView, TextView textView4, View view2) {
        super(bVar, view, 0);
        this.f16347t = appCompatButton;
        this.f16348u = linearLayout;
        this.f16349v = textView;
        this.f16350w = textView2;
        this.x = textView3;
        this.f16351y = imageView;
        this.f16352z = textView4;
        this.f16345A = view2;
    }
}
