package g6;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton;
import com.google.android.material.textfield.TextInputEditText;
import d0.C0828b;
import d0.g;

/* renamed from: g6.c  reason: case insensitive filesystem */
public abstract class C0985c extends g {

    /* renamed from: z  reason: collision with root package name */
    public static final /* synthetic */ int f16541z = 0;

    /* renamed from: t  reason: collision with root package name */
    public final CircularProgressButton f16542t;

    /* renamed from: u  reason: collision with root package name */
    public final TextInputEditText f16543u;

    /* renamed from: v  reason: collision with root package name */
    public final TextInputEditText f16544v;

    /* renamed from: w  reason: collision with root package name */
    public final AppCompatImageView f16545w;
    public final LinearLayoutCompat x;

    /* renamed from: y  reason: collision with root package name */
    public final AppCompatTextView f16546y;

    public C0985c(C0828b bVar, View view, CircularProgressButton circularProgressButton, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, AppCompatImageView appCompatImageView, LinearLayoutCompat linearLayoutCompat, AppCompatTextView appCompatTextView) {
        super(bVar, view, 0);
        this.f16542t = circularProgressButton;
        this.f16543u = textInputEditText;
        this.f16544v = textInputEditText2;
        this.f16545w = appCompatImageView;
        this.x = linearLayoutCompat;
        this.f16546y = appCompatTextView;
    }
}
