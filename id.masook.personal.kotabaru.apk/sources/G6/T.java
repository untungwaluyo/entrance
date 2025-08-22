package g6;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.kizitonwose.calendarview.CalendarView;
import d0.C0828b;
import d0.g;

public abstract class T extends g {

    /* renamed from: B  reason: collision with root package name */
    public static final /* synthetic */ int f16470B = 0;

    /* renamed from: A  reason: collision with root package name */
    public final RecyclerView f16471A;

    /* renamed from: t  reason: collision with root package name */
    public final CalendarView f16472t;

    /* renamed from: u  reason: collision with root package name */
    public final CardView f16473u;

    /* renamed from: v  reason: collision with root package name */
    public final CardView f16474v;

    /* renamed from: w  reason: collision with root package name */
    public final FloatingActionButton f16475w;
    public final TextView x;

    /* renamed from: y  reason: collision with root package name */
    public final ImageView f16476y;

    /* renamed from: z  reason: collision with root package name */
    public final ImageView f16477z;

    public T(C0828b bVar, View view, CalendarView calendarView, CardView cardView, CardView cardView2, FloatingActionButton floatingActionButton, TextView textView, ImageView imageView, ImageView imageView2, RecyclerView recyclerView) {
        super(bVar, view, 0);
        this.f16472t = calendarView;
        this.f16473u = cardView;
        this.f16474v = cardView2;
        this.f16475w = floatingActionButton;
        this.x = textView;
        this.f16476y = imageView;
        this.f16477z = imageView2;
        this.f16471A = recyclerView;
    }
}
