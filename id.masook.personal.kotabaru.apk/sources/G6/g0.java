package g6;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import d0.C0828b;
import d0.g;

public abstract class g0 extends g {

    /* renamed from: y  reason: collision with root package name */
    public static final /* synthetic */ int f16590y = 0;

    /* renamed from: t  reason: collision with root package name */
    public final ConstraintLayout f16591t;

    /* renamed from: u  reason: collision with root package name */
    public final ImageView f16592u;

    /* renamed from: v  reason: collision with root package name */
    public final LinearLayoutCompat f16593v;

    /* renamed from: w  reason: collision with root package name */
    public final RecyclerView f16594w;
    public final TextView x;

    public g0(C0828b bVar, View view, ConstraintLayout constraintLayout, ImageView imageView, LinearLayoutCompat linearLayoutCompat, RecyclerView recyclerView, TextView textView) {
        super(bVar, view, 0);
        this.f16591t = constraintLayout;
        this.f16592u = imageView;
        this.f16593v = linearLayoutCompat;
        this.f16594w = recyclerView;
        this.x = textView;
    }
}
