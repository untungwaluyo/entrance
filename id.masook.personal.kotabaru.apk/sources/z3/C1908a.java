package z3;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import d.C0826a;
import id.masook.personal.kotabaru.R;
import l1.C1393f;

/* renamed from: z3.a  reason: case insensitive filesystem */
public abstract class C1908a {

    /* renamed from: a  reason: collision with root package name */
    public final TimeInterpolator f24655a;

    /* renamed from: b  reason: collision with root package name */
    public final View f24656b;

    /* renamed from: c  reason: collision with root package name */
    public final int f24657c;

    /* renamed from: d  reason: collision with root package name */
    public final int f24658d;

    /* renamed from: e  reason: collision with root package name */
    public final int f24659e;

    /* renamed from: f  reason: collision with root package name */
    public C0826a f24660f;

    public C1908a(View view) {
        this.f24656b = view;
        Context context = view.getContext();
        this.f24655a = C1393f.u(context, R.attr.motionEasingStandardDecelerateInterpolator, new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f));
        this.f24657c = C1393f.t(context, R.attr.motionDurationMedium2, 300);
        this.f24658d = C1393f.t(context, R.attr.motionDurationShort3, 150);
        this.f24659e = C1393f.t(context, R.attr.motionDurationShort2, 100);
    }
}
