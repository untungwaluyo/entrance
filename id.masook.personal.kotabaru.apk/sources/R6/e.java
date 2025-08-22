package R6;

import H0.o0;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import id.masook.personal.kotabaru.R;
import kotlin.jvm.internal.k;

public final class e extends o0 {

    /* renamed from: A  reason: collision with root package name */
    public final ImageView f5062A;

    /* renamed from: B  reason: collision with root package name */
    public final TextView f5063B;

    /* renamed from: C  reason: collision with root package name */
    public final ConstraintLayout f5064C;

    /* renamed from: u  reason: collision with root package name */
    public final TextView f5065u;

    /* renamed from: v  reason: collision with root package name */
    public final TextView f5066v;

    /* renamed from: w  reason: collision with root package name */
    public final LinearLayout f5067w;
    public final LinearLayoutCompat x;

    /* renamed from: y  reason: collision with root package name */
    public final ImageView f5068y;

    /* renamed from: z  reason: collision with root package name */
    public final TextView f5069z;

    public e(View view) {
        super(view);
        View findViewById = view.findViewById(R.id.locationName);
        k.e(findViewById, "findViewById(...)");
        this.f5065u = (TextView) findViewById;
        View findViewById2 = view.findViewById(R.id.locationAddress);
        k.e(findViewById2, "findViewById(...)");
        this.f5066v = (TextView) findViewById2;
        View findViewById3 = view.findViewById(R.id.locationWrapper);
        k.e(findViewById3, "findViewById(...)");
        this.f5067w = (LinearLayout) findViewById3;
        View findViewById4 = view.findViewById(R.id.llcInfoLokasiContainer);
        k.e(findViewById4, "findViewById(...)");
        this.x = (LinearLayoutCompat) findViewById4;
        View findViewById5 = view.findViewById(R.id.imgStatusJangkauan);
        k.e(findViewById5, "findViewById(...)");
        this.f5068y = (ImageView) findViewById5;
        View findViewById6 = view.findViewById(R.id.tvStatus);
        k.e(findViewById6, "findViewById(...)");
        this.f5069z = (TextView) findViewById6;
        View findViewById7 = view.findViewById(R.id.clStatusJangkauan);
        k.e(findViewById7, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById7;
        View findViewById8 = view.findViewById(R.id.imgStatusJarak);
        k.e(findViewById8, "findViewById(...)");
        this.f5062A = (ImageView) findViewById8;
        View findViewById9 = view.findViewById(R.id.tvStatusJarak);
        k.e(findViewById9, "findViewById(...)");
        this.f5063B = (TextView) findViewById9;
        View findViewById10 = view.findViewById(R.id.clStatusJarak);
        k.e(findViewById10, "findViewById(...)");
        ConstraintLayout constraintLayout2 = (ConstraintLayout) findViewById10;
        View findViewById11 = view.findViewById(R.id.clContainerChecked);
        k.e(findViewById11, "findViewById(...)");
        this.f5064C = (ConstraintLayout) findViewById11;
    }
}
