package g6;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import d0.C0828b;
import d0.g;
import id.masook.masookpersonal.data.remote.models.PilihanJawaban;

public abstract class u0 extends g {

    /* renamed from: t  reason: collision with root package name */
    public final ImageView f16748t;

    /* renamed from: u  reason: collision with root package name */
    public final LinearLayoutCompat f16749u;

    /* renamed from: v  reason: collision with root package name */
    public final TextView f16750v;

    /* renamed from: w  reason: collision with root package name */
    public PilihanJawaban f16751w;

    public u0(C0828b bVar, View view, ImageView imageView, LinearLayoutCompat linearLayoutCompat, TextView textView) {
        super(bVar, view, 0);
        this.f16748t = imageView;
        this.f16749u = linearLayoutCompat;
        this.f16750v = textView;
    }
}
