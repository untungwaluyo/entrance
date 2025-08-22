package p;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import de.hdodenhof.circleimageview.CircleImageView;
import id.masook.personal.kotabaru.R;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.k;
import t8.C1745c;
import x8.C1847c;
import x8.n;

public final class h1 {

    /* renamed from: a  reason: collision with root package name */
    public final Object f21811a;

    /* renamed from: b  reason: collision with root package name */
    public Object f21812b;

    /* renamed from: c  reason: collision with root package name */
    public Object f21813c;

    /* renamed from: d  reason: collision with root package name */
    public Object f21814d;

    /* renamed from: e  reason: collision with root package name */
    public Object f21815e;

    /* renamed from: f  reason: collision with root package name */
    public Object f21816f;

    /* renamed from: g  reason: collision with root package name */
    public Object f21817g;

    public h1() {
        this.f21811a = new AtomicBoolean();
        this.f21812b = null;
        this.f21813c = new HashMap(16, 1.0f);
        this.f21814d = new HashMap(16, 1.0f);
        this.f21815e = new HashMap(16, 1.0f);
        this.f21816f = new HashMap(16, 1.0f);
        this.f21817g = null;
    }

    public h1(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, CircleImageView circleImageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        this.f21811a = constraintLayout2;
        this.f21812b = circleImageView;
        this.f21813c = textView;
        this.f21814d = textView2;
        this.f21815e = textView3;
        this.f21816f = textView4;
        this.f21817g = textView5;
    }

    public h1(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f21814d = layoutParams;
        this.f21815e = new Rect();
        this.f21816f = new int[2];
        this.f21817g = new int[2];
        this.f21811a = context;
        View inflate = LayoutInflater.from(context).inflate(R.layout.abc_tooltip, (ViewGroup) null);
        this.f21812b = inflate;
        this.f21813c = (TextView) inflate.findViewById(R.id.message);
        layoutParams.setTitle(h1.class.getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = 2131886084;
        layoutParams.flags = 24;
    }

    public h1(C1745c cVar) {
        k.f(cVar, "taskRunner");
        this.f21811a = cVar;
        this.f21816f = n.f24256a;
        this.f21817g = C1847c.f24212a;
    }
}
