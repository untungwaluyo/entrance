package i;

import A3.k;
import M4.a0;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import h.C1014a;
import id.masook.personal.kotabaru.R;
import java.lang.ref.WeakReference;

/* renamed from: i.f  reason: case insensitive filesystem */
public final class C1079f {

    /* renamed from: a  reason: collision with root package name */
    public final Context f17295a;

    /* renamed from: b  reason: collision with root package name */
    public final C1080g f17296b;

    /* renamed from: c  reason: collision with root package name */
    public final Window f17297c;

    /* renamed from: d  reason: collision with root package name */
    public CharSequence f17298d;

    /* renamed from: e  reason: collision with root package name */
    public AlertController$RecycleListView f17299e;

    /* renamed from: f  reason: collision with root package name */
    public Button f17300f;

    /* renamed from: g  reason: collision with root package name */
    public Button f17301g;

    /* renamed from: h  reason: collision with root package name */
    public Button f17302h;

    /* renamed from: i  reason: collision with root package name */
    public NestedScrollView f17303i;
    public Drawable j;

    /* renamed from: k  reason: collision with root package name */
    public ImageView f17304k;

    /* renamed from: l  reason: collision with root package name */
    public TextView f17305l;

    /* renamed from: m  reason: collision with root package name */
    public TextView f17306m;

    /* renamed from: n  reason: collision with root package name */
    public View f17307n;

    /* renamed from: o  reason: collision with root package name */
    public ListAdapter f17308o;

    /* renamed from: p  reason: collision with root package name */
    public int f17309p = -1;

    /* renamed from: q  reason: collision with root package name */
    public final int f17310q;

    /* renamed from: r  reason: collision with root package name */
    public final int f17311r;

    /* renamed from: s  reason: collision with root package name */
    public final int f17312s;

    /* renamed from: t  reason: collision with root package name */
    public final int f17313t;

    /* renamed from: u  reason: collision with root package name */
    public final boolean f17314u;

    /* renamed from: v  reason: collision with root package name */
    public final a0 f17315v;

    /* renamed from: w  reason: collision with root package name */
    public final k f17316w = new k(this, 3);

    public C1079f(Context context, C1080g gVar, Window window) {
        this.f17295a = context;
        this.f17296b = gVar;
        this.f17297c = window;
        a0 a0Var = new a0();
        a0Var.f4021b = new WeakReference(gVar);
        this.f17315v = a0Var;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, C1014a.f16809e, R.attr.alertDialogStyle, 0);
        this.f17310q = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.getResourceId(2, 0);
        this.f17311r = obtainStyledAttributes.getResourceId(4, 0);
        obtainStyledAttributes.getResourceId(5, 0);
        this.f17312s = obtainStyledAttributes.getResourceId(7, 0);
        this.f17313t = obtainStyledAttributes.getResourceId(3, 0);
        this.f17314u = obtainStyledAttributes.getBoolean(6, true);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        gVar.e().f(1);
    }

    public static void a(View view, View view2, View view3) {
        int i6;
        int i9 = 4;
        if (view2 != null) {
            if (view.canScrollVertically(-1)) {
                i6 = 0;
            } else {
                i6 = 4;
            }
            view2.setVisibility(i6);
        }
        if (view3 != null) {
            if (view.canScrollVertically(1)) {
                i9 = 0;
            }
            view3.setVisibility(i9);
        }
    }

    public static ViewGroup b(View view, View view2) {
        if (view == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (view instanceof ViewStub) {
            view = ((ViewStub) view).inflate();
        }
        return (ViewGroup) view;
    }
}
