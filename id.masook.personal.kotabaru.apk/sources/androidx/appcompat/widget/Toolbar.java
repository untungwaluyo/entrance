package androidx.appcompat.widget;

import A3.k;
import C.c;
import J1.C;
import K5.e;
import V.C0200j;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.core.view.ViewCompat;
import b0.C0330b;
import g6.C1006w;
import g6.V;
import h.C1014a;
import h0.C1015a;
import i.C1096w;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import n.h;
import o.m;
import p.C1516b0;
import p.C1533k;
import p.F0;
import p.W0;
import p.X0;
import p.Y0;
import p.Z0;
import p.a1;
import p.b1;
import p.d1;
import p.l1;
import s0.y;
import w.C1807a;

public class Toolbar extends ViewGroup implements C0200j {

    /* renamed from: A  reason: collision with root package name */
    public ColorStateList f7105A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f7106B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f7107C;

    /* renamed from: D  reason: collision with root package name */
    public final ArrayList f7108D;

    /* renamed from: E  reason: collision with root package name */
    public final ArrayList f7109E;

    /* renamed from: F  reason: collision with root package name */
    public final int[] f7110F;

    /* renamed from: G  reason: collision with root package name */
    public final c f7111G;

    /* renamed from: H  reason: collision with root package name */
    public ArrayList f7112H;

    /* renamed from: I  reason: collision with root package name */
    public a1 f7113I;

    /* renamed from: J  reason: collision with root package name */
    public final C1006w f7114J;

    /* renamed from: K  reason: collision with root package name */
    public d1 f7115K;

    /* renamed from: L  reason: collision with root package name */
    public C1533k f7116L;

    /* renamed from: M  reason: collision with root package name */
    public Y0 f7117M;

    /* renamed from: N  reason: collision with root package name */
    public C f7118N;

    /* renamed from: O  reason: collision with root package name */
    public C1015a f7119O;

    /* renamed from: P  reason: collision with root package name */
    public boolean f7120P;
    public OnBackInvokedCallback Q;

    /* renamed from: R  reason: collision with root package name */
    public OnBackInvokedDispatcher f7121R;

    /* renamed from: S  reason: collision with root package name */
    public boolean f7122S;

    /* renamed from: T  reason: collision with root package name */
    public final io.sentry.android.replay.capture.c f7123T;

    /* renamed from: a  reason: collision with root package name */
    public ActionMenuView f7124a;

    /* renamed from: b  reason: collision with root package name */
    public AppCompatTextView f7125b;

    /* renamed from: c  reason: collision with root package name */
    public AppCompatTextView f7126c;

    /* renamed from: d  reason: collision with root package name */
    public AppCompatImageButton f7127d;

    /* renamed from: e  reason: collision with root package name */
    public AppCompatImageView f7128e;

    /* renamed from: f  reason: collision with root package name */
    public final Drawable f7129f;

    /* renamed from: g  reason: collision with root package name */
    public final CharSequence f7130g;

    /* renamed from: h  reason: collision with root package name */
    public AppCompatImageButton f7131h;

    /* renamed from: i  reason: collision with root package name */
    public View f7132i;
    public Context j;

    /* renamed from: k  reason: collision with root package name */
    public int f7133k;

    /* renamed from: l  reason: collision with root package name */
    public int f7134l;

    /* renamed from: m  reason: collision with root package name */
    public int f7135m;

    /* renamed from: n  reason: collision with root package name */
    public final int f7136n;

    /* renamed from: o  reason: collision with root package name */
    public final int f7137o;

    /* renamed from: p  reason: collision with root package name */
    public int f7138p;

    /* renamed from: q  reason: collision with root package name */
    public int f7139q;

    /* renamed from: r  reason: collision with root package name */
    public int f7140r;

    /* renamed from: s  reason: collision with root package name */
    public int f7141s;

    /* renamed from: t  reason: collision with root package name */
    public F0 f7142t;

    /* renamed from: u  reason: collision with root package name */
    public int f7143u;

    /* renamed from: v  reason: collision with root package name */
    public int f7144v;

    /* renamed from: w  reason: collision with root package name */
    public final int f7145w;
    public CharSequence x;

    /* renamed from: y  reason: collision with root package name */
    public CharSequence f7146y;

    /* renamed from: z  reason: collision with root package name */
    public ColorStateList f7147z;

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i6 = 0; i6 < menu.size(); i6++) {
            arrayList.add(menu.getItem(i6));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new h(getContext());
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$MarginLayoutParams, p.Z0] */
    public static Z0 h() {
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.f21755b = 0;
        marginLayoutParams.f21754a = 8388627;
        return marginLayoutParams;
    }

    public static Z0 i(ViewGroup.LayoutParams layoutParams) {
        boolean z9 = layoutParams instanceof Z0;
        if (z9) {
            Z0 z0 = (Z0) layoutParams;
            Z0 z02 = new Z0(z0);
            z02.f21755b = 0;
            z02.f21755b = z0.f21755b;
            return z02;
        } else if (z9) {
            Z0 z03 = new Z0((Z0) layoutParams);
            z03.f21755b = 0;
            return z03;
        } else if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Z0 z04 = new Z0((ViewGroup.LayoutParams) marginLayoutParams);
            z04.f21755b = 0;
            z04.leftMargin = marginLayoutParams.leftMargin;
            z04.topMargin = marginLayoutParams.topMargin;
            z04.rightMargin = marginLayoutParams.rightMargin;
            z04.bottomMargin = marginLayoutParams.bottomMargin;
            return z04;
        } else {
            Z0 z05 = new Z0(layoutParams);
            z05.f21755b = 0;
            return z05;
        }
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(ArrayList arrayList, int i6) {
        boolean z9;
        if (getLayoutDirection() == 1) {
            z9 = true;
        } else {
            z9 = false;
        }
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i6, getLayoutDirection());
        arrayList.clear();
        if (z9) {
            for (int i9 = childCount - 1; i9 >= 0; i9--) {
                View childAt = getChildAt(i9);
                Z0 z0 = (Z0) childAt.getLayoutParams();
                if (z0.f21755b == 0 && u(childAt)) {
                    int i10 = z0.f21754a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i10, layoutDirection) & 7;
                    if (!(absoluteGravity2 == 1 || absoluteGravity2 == 3 || absoluteGravity2 == 5)) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            Z0 z02 = (Z0) childAt2.getLayoutParams();
            if (z02.f21755b == 0 && u(childAt2)) {
                int i12 = z02.f21754a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i12, layoutDirection2) & 7;
                if (!(absoluteGravity3 == 1 || absoluteGravity3 == 3 || absoluteGravity3 == 5)) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z9) {
        Z0 z0;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            z0 = h();
        } else if (!checkLayoutParams(layoutParams)) {
            z0 = i(layoutParams);
        } else {
            z0 = (Z0) layoutParams;
        }
        z0.f21755b = 1;
        if (!z9 || this.f7132i == null) {
            addView(view, z0);
            return;
        }
        view.setLayoutParams(z0);
        this.f7109E.add(view);
    }

    public final void c() {
        if (this.f7131h == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), (AttributeSet) null, R.attr.toolbarNavigationButtonStyle);
            this.f7131h = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f7129f);
            this.f7131h.setContentDescription(this.f7130g);
            Z0 h5 = h();
            h5.f21754a = (this.f7136n & 112) | 8388611;
            h5.f21755b = 2;
            this.f7131h.setLayoutParams(h5);
            this.f7131h.setOnClickListener(new k(this, 7));
        }
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!super.checkLayoutParams(layoutParams) || !(layoutParams instanceof Z0)) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, p.F0] */
    public final void d() {
        if (this.f7142t == null) {
            ? obj = new Object();
            obj.f21670a = 0;
            obj.f21671b = 0;
            obj.f21672c = Integer.MIN_VALUE;
            obj.f21673d = Integer.MIN_VALUE;
            obj.f21674e = 0;
            obj.f21675f = 0;
            obj.f21676g = false;
            obj.f21677h = false;
            this.f7142t = obj;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f7124a;
        if (actionMenuView.f6931p == null) {
            o.k kVar = (o.k) actionMenuView.getMenu();
            if (this.f7117M == null) {
                this.f7117M = new Y0(this);
            }
            this.f7124a.setExpandedActionViewsExclusive(true);
            kVar.b(this.f7117M, this.j);
            w();
        }
    }

    public final void f() {
        if (this.f7124a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), (AttributeSet) null);
            this.f7124a = actionMenuView;
            actionMenuView.setPopupTheme(this.f7133k);
            this.f7124a.setOnMenuItemClickListener(this.f7114J);
            ActionMenuView actionMenuView2 = this.f7124a;
            C c9 = this.f7118N;
            C1096w wVar = new C1096w(this, 8);
            actionMenuView2.f6936u = c9;
            actionMenuView2.f6937v = wVar;
            Z0 h5 = h();
            h5.f21754a = (this.f7136n & 112) | 8388613;
            this.f7124a.setLayoutParams(h5);
            b(this.f7124a, false);
        }
    }

    public final void g() {
        if (this.f7127d == null) {
            this.f7127d = new AppCompatImageButton(getContext(), (AttributeSet) null, R.attr.toolbarNavigationButtonStyle);
            Z0 h5 = h();
            h5.f21754a = (this.f7136n & 112) | 8388611;
            this.f7127d.setLayoutParams(h5);
        }
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        AppCompatImageButton appCompatImageButton = this.f7131h;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        AppCompatImageButton appCompatImageButton = this.f7131h;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        F0 f02 = this.f7142t;
        if (f02 == null) {
            return 0;
        }
        if (f02.f21676g) {
            return f02.f21670a;
        }
        return f02.f21671b;
    }

    public int getContentInsetEndWithActions() {
        int i6 = this.f7144v;
        if (i6 != Integer.MIN_VALUE) {
            return i6;
        }
        return getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        F0 f02 = this.f7142t;
        if (f02 != null) {
            return f02.f21670a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        F0 f02 = this.f7142t;
        if (f02 != null) {
            return f02.f21671b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        F0 f02 = this.f7142t;
        if (f02 == null) {
            return 0;
        }
        if (f02.f21676g) {
            return f02.f21671b;
        }
        return f02.f21670a;
    }

    public int getContentInsetStartWithNavigation() {
        int i6 = this.f7143u;
        if (i6 != Integer.MIN_VALUE) {
            return i6;
        }
        return getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        o.k kVar;
        ActionMenuView actionMenuView = this.f7124a;
        if (actionMenuView == null || (kVar = actionMenuView.f6931p) == null || !kVar.hasVisibleItems()) {
            return getContentInsetEnd();
        }
        return Math.max(getContentInsetEnd(), Math.max(this.f7144v, 0));
    }

    public int getCurrentContentInsetLeft() {
        if (getLayoutDirection() == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        if (getLayoutDirection() == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.f7143u, 0));
        }
        return getContentInsetStart();
    }

    public Drawable getLogo() {
        AppCompatImageView appCompatImageView = this.f7128e;
        if (appCompatImageView != null) {
            return appCompatImageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        AppCompatImageView appCompatImageView = this.f7128e;
        if (appCompatImageView != null) {
            return appCompatImageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f7124a.getMenu();
    }

    public View getNavButtonView() {
        return this.f7127d;
    }

    public CharSequence getNavigationContentDescription() {
        AppCompatImageButton appCompatImageButton = this.f7127d;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        AppCompatImageButton appCompatImageButton = this.f7127d;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getDrawable();
        }
        return null;
    }

    public C1533k getOuterActionMenuPresenter() {
        return this.f7116L;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f7124a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.j;
    }

    public int getPopupTheme() {
        return this.f7133k;
    }

    public CharSequence getSubtitle() {
        return this.f7146y;
    }

    public final TextView getSubtitleTextView() {
        return this.f7126c;
    }

    public CharSequence getTitle() {
        return this.x;
    }

    public int getTitleMarginBottom() {
        return this.f7141s;
    }

    public int getTitleMarginEnd() {
        return this.f7139q;
    }

    public int getTitleMarginStart() {
        return this.f7138p;
    }

    public int getTitleMarginTop() {
        return this.f7140r;
    }

    public final TextView getTitleTextView() {
        return this.f7125b;
    }

    public C1516b0 getWrapper() {
        if (this.f7115K == null) {
            this.f7115K = new d1(this, true);
        }
        return this.f7115K;
    }

    public final int j(View view, int i6) {
        int i9;
        Z0 z0 = (Z0) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        if (i6 > 0) {
            i9 = (measuredHeight - i6) / 2;
        } else {
            i9 = 0;
        }
        int i10 = z0.f21754a & 112;
        if (!(i10 == 16 || i10 == 48 || i10 == 80)) {
            i10 = this.f7145w & 112;
        }
        if (i10 == 48) {
            return getPaddingTop() - i9;
        }
        if (i10 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - z0.bottomMargin) - i9;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int i11 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i12 = z0.topMargin;
        if (i11 < i12) {
            i11 = i12;
        } else {
            int i13 = (((height - paddingBottom) - measuredHeight) - i11) - paddingTop;
            int i14 = z0.bottomMargin;
            if (i13 < i14) {
                i11 = Math.max(0, i11 - (i14 - i13));
            }
        }
        return paddingTop + i11;
    }

    public void m(int i6) {
        getMenuInflater().inflate(i6, getMenu());
    }

    public final void n() {
        Iterator it = this.f7112H.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(((MenuItem) it.next()).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it2 = ((CopyOnWriteArrayList) this.f7111G.f464c).iterator();
        while (it2.hasNext()) {
            ((y) it2.next()).f23130a.j();
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.f7112H = currentMenuItems2;
    }

    public final boolean o(View view) {
        if (view.getParent() == this || this.f7109E.contains(view)) {
            return true;
        }
        return false;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        w();
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.f7123T);
        w();
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f7107C = false;
        }
        if (!this.f7107C) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f7107C = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f7107C = false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:102:0x0291 A[LOOP:0: B:101:0x028f->B:102:0x0291, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x02ad A[LOOP:1: B:104:0x02ab->B:105:0x02ad, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x02cd A[LOOP:2: B:107:0x02cb->B:108:0x02cd, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:111:0x030e  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x031b A[LOOP:3: B:115:0x0319->B:116:0x031b, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00cb  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x012e  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0132  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0166  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x019e  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01ad  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x021b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            r19 = this;
            r0 = r19
            int r1 = r19.getLayoutDirection()
            r2 = 0
            r3 = 1
            if (r1 != r3) goto L_0x000c
            r1 = 1
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            int r4 = r19.getWidth()
            int r5 = r19.getHeight()
            int r6 = r19.getPaddingLeft()
            int r7 = r19.getPaddingRight()
            int r8 = r19.getPaddingTop()
            int r9 = r19.getPaddingBottom()
            int r10 = r4 - r7
            int[] r11 = r0.f7110F
            r11[r3] = r2
            r11[r2] = r2
            int r12 = androidx.core.view.ViewCompat.t(r19)
            if (r12 < 0) goto L_0x003a
            int r13 = r24 - r22
            int r12 = java.lang.Math.min(r12, r13)
            goto L_0x003b
        L_0x003a:
            r12 = 0
        L_0x003b:
            androidx.appcompat.widget.AppCompatImageButton r13 = r0.f7127d
            boolean r13 = r0.u(r13)
            if (r13 == 0) goto L_0x0056
            if (r1 == 0) goto L_0x004e
            androidx.appcompat.widget.AppCompatImageButton r13 = r0.f7127d
            int r13 = r0.r(r13, r10, r12, r11)
            r14 = r13
            r13 = r6
            goto L_0x0058
        L_0x004e:
            androidx.appcompat.widget.AppCompatImageButton r13 = r0.f7127d
            int r13 = r0.q(r13, r6, r12, r11)
        L_0x0054:
            r14 = r10
            goto L_0x0058
        L_0x0056:
            r13 = r6
            goto L_0x0054
        L_0x0058:
            androidx.appcompat.widget.AppCompatImageButton r15 = r0.f7131h
            boolean r15 = r0.u(r15)
            if (r15 == 0) goto L_0x006f
            if (r1 == 0) goto L_0x0069
            androidx.appcompat.widget.AppCompatImageButton r15 = r0.f7131h
            int r14 = r0.r(r15, r14, r12, r11)
            goto L_0x006f
        L_0x0069:
            androidx.appcompat.widget.AppCompatImageButton r15 = r0.f7131h
            int r13 = r0.q(r15, r13, r12, r11)
        L_0x006f:
            androidx.appcompat.widget.ActionMenuView r15 = r0.f7124a
            boolean r15 = r0.u(r15)
            if (r15 == 0) goto L_0x0086
            if (r1 == 0) goto L_0x0080
            androidx.appcompat.widget.ActionMenuView r15 = r0.f7124a
            int r13 = r0.q(r15, r13, r12, r11)
            goto L_0x0086
        L_0x0080:
            androidx.appcompat.widget.ActionMenuView r15 = r0.f7124a
            int r14 = r0.r(r15, r14, r12, r11)
        L_0x0086:
            int r15 = r19.getCurrentContentInsetLeft()
            int r16 = r19.getCurrentContentInsetRight()
            int r3 = r15 - r13
            int r3 = java.lang.Math.max(r2, r3)
            r11[r2] = r3
            int r3 = r10 - r14
            int r3 = r16 - r3
            int r3 = java.lang.Math.max(r2, r3)
            r17 = 1
            r11[r17] = r3
            int r3 = java.lang.Math.max(r13, r15)
            int r10 = r10 - r16
            int r10 = java.lang.Math.min(r14, r10)
            android.view.View r13 = r0.f7132i
            boolean r13 = r0.u(r13)
            if (r13 == 0) goto L_0x00c3
            if (r1 == 0) goto L_0x00bd
            android.view.View r13 = r0.f7132i
            int r10 = r0.r(r13, r10, r12, r11)
            goto L_0x00c3
        L_0x00bd:
            android.view.View r13 = r0.f7132i
            int r3 = r0.q(r13, r3, r12, r11)
        L_0x00c3:
            androidx.appcompat.widget.AppCompatImageView r13 = r0.f7128e
            boolean r13 = r0.u(r13)
            if (r13 == 0) goto L_0x00da
            if (r1 == 0) goto L_0x00d4
            androidx.appcompat.widget.AppCompatImageView r13 = r0.f7128e
            int r10 = r0.r(r13, r10, r12, r11)
            goto L_0x00da
        L_0x00d4:
            androidx.appcompat.widget.AppCompatImageView r13 = r0.f7128e
            int r3 = r0.q(r13, r3, r12, r11)
        L_0x00da:
            androidx.appcompat.widget.AppCompatTextView r13 = r0.f7125b
            boolean r13 = r0.u(r13)
            androidx.appcompat.widget.AppCompatTextView r14 = r0.f7126c
            boolean r14 = r0.u(r14)
            if (r13 == 0) goto L_0x00ff
            androidx.appcompat.widget.AppCompatTextView r15 = r0.f7125b
            android.view.ViewGroup$LayoutParams r15 = r15.getLayoutParams()
            p.Z0 r15 = (p.Z0) r15
            int r2 = r15.topMargin
            r23 = r7
            androidx.appcompat.widget.AppCompatTextView r7 = r0.f7125b
            int r7 = r7.getMeasuredHeight()
            int r7 = r7 + r2
            int r2 = r15.bottomMargin
            int r2 = r2 + r7
            goto L_0x0102
        L_0x00ff:
            r23 = r7
            r2 = 0
        L_0x0102:
            if (r14 == 0) goto L_0x011c
            androidx.appcompat.widget.AppCompatTextView r7 = r0.f7126c
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
            p.Z0 r7 = (p.Z0) r7
            int r15 = r7.topMargin
            r16 = r4
            androidx.appcompat.widget.AppCompatTextView r4 = r0.f7126c
            int r4 = r4.getMeasuredHeight()
            int r4 = r4 + r15
            int r7 = r7.bottomMargin
            int r4 = r4 + r7
            int r2 = r2 + r4
            goto L_0x011e
        L_0x011c:
            r16 = r4
        L_0x011e:
            if (r13 != 0) goto L_0x0129
            if (r14 == 0) goto L_0x0123
            goto L_0x0129
        L_0x0123:
            r18 = r6
            r22 = r12
            goto L_0x0283
        L_0x0129:
            if (r13 == 0) goto L_0x012e
            androidx.appcompat.widget.AppCompatTextView r4 = r0.f7125b
            goto L_0x0130
        L_0x012e:
            androidx.appcompat.widget.AppCompatTextView r4 = r0.f7126c
        L_0x0130:
            if (r14 == 0) goto L_0x0135
            androidx.appcompat.widget.AppCompatTextView r7 = r0.f7126c
            goto L_0x0137
        L_0x0135:
            androidx.appcompat.widget.AppCompatTextView r7 = r0.f7125b
        L_0x0137:
            android.view.ViewGroup$LayoutParams r4 = r4.getLayoutParams()
            p.Z0 r4 = (p.Z0) r4
            android.view.ViewGroup$LayoutParams r7 = r7.getLayoutParams()
            p.Z0 r7 = (p.Z0) r7
            if (r13 == 0) goto L_0x014d
            androidx.appcompat.widget.AppCompatTextView r15 = r0.f7125b
            int r15 = r15.getMeasuredWidth()
            if (r15 > 0) goto L_0x0157
        L_0x014d:
            if (r14 == 0) goto L_0x015a
            androidx.appcompat.widget.AppCompatTextView r15 = r0.f7126c
            int r15 = r15.getMeasuredWidth()
            if (r15 <= 0) goto L_0x015a
        L_0x0157:
            r17 = 1
            goto L_0x015c
        L_0x015a:
            r17 = 0
        L_0x015c:
            int r15 = r0.f7145w
            r15 = r15 & 112(0x70, float:1.57E-43)
            r18 = r6
            r6 = 48
            if (r15 == r6) goto L_0x019e
            r6 = 80
            if (r15 == r6) goto L_0x0192
            int r6 = r5 - r8
            int r6 = r6 - r9
            int r6 = r6 - r2
            int r6 = r6 / 2
            int r15 = r4.topMargin
            r22 = r12
            int r12 = r0.f7140r
            int r15 = r15 + r12
            if (r6 >= r15) goto L_0x017b
            r6 = r15
            goto L_0x0190
        L_0x017b:
            int r5 = r5 - r9
            int r5 = r5 - r2
            int r5 = r5 - r6
            int r5 = r5 - r8
            int r2 = r4.bottomMargin
            int r4 = r0.f7141s
            int r2 = r2 + r4
            if (r5 >= r2) goto L_0x0190
            int r2 = r7.bottomMargin
            int r2 = r2 + r4
            int r2 = r2 - r5
            int r6 = r6 - r2
            r2 = 0
            int r6 = java.lang.Math.max(r2, r6)
        L_0x0190:
            int r8 = r8 + r6
            goto L_0x01ab
        L_0x0192:
            r22 = r12
            int r5 = r5 - r9
            int r4 = r7.bottomMargin
            int r5 = r5 - r4
            int r4 = r0.f7141s
            int r5 = r5 - r4
            int r8 = r5 - r2
            goto L_0x01ab
        L_0x019e:
            r22 = r12
            int r2 = r19.getPaddingTop()
            int r4 = r4.topMargin
            int r2 = r2 + r4
            int r4 = r0.f7140r
            int r8 = r2 + r4
        L_0x01ab:
            if (r1 == 0) goto L_0x021b
            if (r17 == 0) goto L_0x01b3
            int r1 = r0.f7138p
        L_0x01b1:
            r2 = 1
            goto L_0x01b5
        L_0x01b3:
            r1 = 0
            goto L_0x01b1
        L_0x01b5:
            r4 = r11[r2]
            int r1 = r1 - r4
            r4 = 0
            int r5 = java.lang.Math.max(r4, r1)
            int r10 = r10 - r5
            int r1 = -r1
            int r1 = java.lang.Math.max(r4, r1)
            r11[r2] = r1
            if (r13 == 0) goto L_0x01eb
            androidx.appcompat.widget.AppCompatTextView r1 = r0.f7125b
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            p.Z0 r1 = (p.Z0) r1
            androidx.appcompat.widget.AppCompatTextView r2 = r0.f7125b
            int r2 = r2.getMeasuredWidth()
            int r2 = r10 - r2
            androidx.appcompat.widget.AppCompatTextView r4 = r0.f7125b
            int r4 = r4.getMeasuredHeight()
            int r4 = r4 + r8
            androidx.appcompat.widget.AppCompatTextView r5 = r0.f7125b
            r5.layout(r2, r8, r10, r4)
            int r5 = r0.f7139q
            int r2 = r2 - r5
            int r1 = r1.bottomMargin
            int r8 = r4 + r1
            goto L_0x01ec
        L_0x01eb:
            r2 = r10
        L_0x01ec:
            if (r14 == 0) goto L_0x0212
            androidx.appcompat.widget.AppCompatTextView r1 = r0.f7126c
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            p.Z0 r1 = (p.Z0) r1
            int r1 = r1.topMargin
            int r8 = r8 + r1
            androidx.appcompat.widget.AppCompatTextView r1 = r0.f7126c
            int r1 = r1.getMeasuredWidth()
            int r1 = r10 - r1
            androidx.appcompat.widget.AppCompatTextView r4 = r0.f7126c
            int r4 = r4.getMeasuredHeight()
            int r4 = r4 + r8
            androidx.appcompat.widget.AppCompatTextView r5 = r0.f7126c
            r5.layout(r1, r8, r10, r4)
            int r1 = r0.f7139q
            int r1 = r10 - r1
            goto L_0x0213
        L_0x0212:
            r1 = r10
        L_0x0213:
            if (r17 == 0) goto L_0x0283
            int r1 = java.lang.Math.min(r2, r1)
            r10 = r1
            goto L_0x0283
        L_0x021b:
            if (r17 == 0) goto L_0x0221
            int r1 = r0.f7138p
        L_0x021f:
            r2 = 0
            goto L_0x0223
        L_0x0221:
            r1 = 0
            goto L_0x021f
        L_0x0223:
            r4 = r11[r2]
            int r1 = r1 - r4
            int r4 = java.lang.Math.max(r2, r1)
            int r3 = r3 + r4
            int r1 = -r1
            int r1 = java.lang.Math.max(r2, r1)
            r11[r2] = r1
            if (r13 == 0) goto L_0x0257
            androidx.appcompat.widget.AppCompatTextView r1 = r0.f7125b
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            p.Z0 r1 = (p.Z0) r1
            androidx.appcompat.widget.AppCompatTextView r2 = r0.f7125b
            int r2 = r2.getMeasuredWidth()
            int r2 = r2 + r3
            androidx.appcompat.widget.AppCompatTextView r4 = r0.f7125b
            int r4 = r4.getMeasuredHeight()
            int r4 = r4 + r8
            androidx.appcompat.widget.AppCompatTextView r5 = r0.f7125b
            r5.layout(r3, r8, r2, r4)
            int r5 = r0.f7139q
            int r2 = r2 + r5
            int r1 = r1.bottomMargin
            int r8 = r4 + r1
            goto L_0x0258
        L_0x0257:
            r2 = r3
        L_0x0258:
            if (r14 == 0) goto L_0x027c
            androidx.appcompat.widget.AppCompatTextView r1 = r0.f7126c
            android.view.ViewGroup$LayoutParams r1 = r1.getLayoutParams()
            p.Z0 r1 = (p.Z0) r1
            int r1 = r1.topMargin
            int r8 = r8 + r1
            androidx.appcompat.widget.AppCompatTextView r1 = r0.f7126c
            int r1 = r1.getMeasuredWidth()
            int r1 = r1 + r3
            androidx.appcompat.widget.AppCompatTextView r4 = r0.f7126c
            int r4 = r4.getMeasuredHeight()
            int r4 = r4 + r8
            androidx.appcompat.widget.AppCompatTextView r5 = r0.f7126c
            r5.layout(r3, r8, r1, r4)
            int r4 = r0.f7139q
            int r1 = r1 + r4
            goto L_0x027d
        L_0x027c:
            r1 = r3
        L_0x027d:
            if (r17 == 0) goto L_0x0283
            int r3 = java.lang.Math.max(r2, r1)
        L_0x0283:
            java.util.ArrayList r1 = r0.f7108D
            r2 = 3
            r0.a(r1, r2)
            int r2 = r1.size()
            r4 = r3
            r3 = 0
        L_0x028f:
            if (r3 >= r2) goto L_0x02a0
            java.lang.Object r5 = r1.get(r3)
            android.view.View r5 = (android.view.View) r5
            r12 = r22
            int r4 = r0.q(r5, r4, r12, r11)
            int r3 = r3 + 1
            goto L_0x028f
        L_0x02a0:
            r12 = r22
            r2 = 5
            r0.a(r1, r2)
            int r2 = r1.size()
            r3 = 0
        L_0x02ab:
            if (r3 >= r2) goto L_0x02ba
            java.lang.Object r5 = r1.get(r3)
            android.view.View r5 = (android.view.View) r5
            int r10 = r0.r(r5, r10, r12, r11)
            int r3 = r3 + 1
            goto L_0x02ab
        L_0x02ba:
            r3 = 1
            r0.a(r1, r3)
            r2 = 0
            r5 = r11[r2]
            r2 = r11[r3]
            int r3 = r1.size()
            r6 = r2
            r7 = r5
            r2 = 0
            r5 = 0
        L_0x02cb:
            if (r2 >= r3) goto L_0x02fe
            java.lang.Object r8 = r1.get(r2)
            android.view.View r8 = (android.view.View) r8
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            p.Z0 r9 = (p.Z0) r9
            int r13 = r9.leftMargin
            int r13 = r13 - r7
            int r7 = r9.rightMargin
            int r7 = r7 - r6
            r6 = 0
            int r9 = java.lang.Math.max(r6, r13)
            int r14 = java.lang.Math.max(r6, r7)
            int r13 = -r13
            int r13 = java.lang.Math.max(r6, r13)
            int r7 = -r7
            int r7 = java.lang.Math.max(r6, r7)
            int r8 = r8.getMeasuredWidth()
            int r8 = r8 + r9
            int r8 = r8 + r14
            int r5 = r5 + r8
            int r2 = r2 + 1
            r6 = r7
            r7 = r13
            goto L_0x02cb
        L_0x02fe:
            r6 = 0
            int r2 = r16 - r18
            int r2 = r2 - r23
            int r2 = r2 / 2
            int r2 = r2 + r18
            int r3 = r5 / 2
            int r2 = r2 - r3
            int r5 = r5 + r2
            if (r2 >= r4) goto L_0x030e
            goto L_0x0315
        L_0x030e:
            if (r5 <= r10) goto L_0x0314
            int r5 = r5 - r10
            int r4 = r2 - r5
            goto L_0x0315
        L_0x0314:
            r4 = r2
        L_0x0315:
            int r2 = r1.size()
        L_0x0319:
            if (r6 >= r2) goto L_0x0328
            java.lang.Object r3 = r1.get(r6)
            android.view.View r3 = (android.view.View) r3
            int r4 = r0.q(r3, r4, r12, r11)
            int r6 = r6 + 1
            goto L_0x0319
        L_0x0328:
            r1.clear()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    public final void onMeasure(int i6, int i9) {
        char c9;
        char c10;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z9 = l1.f21858a;
        int i17 = 0;
        if (getLayoutDirection() == 1) {
            c10 = 1;
            c9 = 0;
        } else {
            c10 = 0;
            c9 = 1;
        }
        if (u(this.f7127d)) {
            t(this.f7127d, i6, 0, i9, this.f7137o);
            i12 = k(this.f7127d) + this.f7127d.getMeasuredWidth();
            i11 = Math.max(0, l(this.f7127d) + this.f7127d.getMeasuredHeight());
            i10 = View.combineMeasuredStates(0, this.f7127d.getMeasuredState());
        } else {
            i12 = 0;
            i11 = 0;
            i10 = 0;
        }
        if (u(this.f7131h)) {
            t(this.f7131h, i6, 0, i9, this.f7137o);
            i12 = k(this.f7131h) + this.f7131h.getMeasuredWidth();
            i11 = Math.max(i11, l(this.f7131h) + this.f7131h.getMeasuredHeight());
            i10 = View.combineMeasuredStates(i10, this.f7131h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i12);
        int max2 = Math.max(0, currentContentInsetStart - i12);
        int[] iArr = this.f7110F;
        iArr[c10] = max2;
        if (u(this.f7124a)) {
            t(this.f7124a, i6, max, i9, this.f7137o);
            i13 = k(this.f7124a) + this.f7124a.getMeasuredWidth();
            i11 = Math.max(i11, l(this.f7124a) + this.f7124a.getMeasuredHeight());
            i10 = View.combineMeasuredStates(i10, this.f7124a.getMeasuredState());
        } else {
            i13 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = max + Math.max(currentContentInsetEnd, i13);
        iArr[c9] = Math.max(0, currentContentInsetEnd - i13);
        if (u(this.f7132i)) {
            max3 += s(this.f7132i, i6, max3, i9, 0, iArr);
            i11 = Math.max(i11, l(this.f7132i) + this.f7132i.getMeasuredHeight());
            i10 = View.combineMeasuredStates(i10, this.f7132i.getMeasuredState());
        }
        if (u(this.f7128e)) {
            max3 += s(this.f7128e, i6, max3, i9, 0, iArr);
            i11 = Math.max(i11, l(this.f7128e) + this.f7128e.getMeasuredHeight());
            i10 = View.combineMeasuredStates(i10, this.f7128e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt = getChildAt(i18);
            if (((Z0) childAt.getLayoutParams()).f21755b == 0 && u(childAt)) {
                View view = childAt;
                max3 += s(childAt, i6, max3, i9, 0, iArr);
                i11 = Math.max(i11, l(view) + view.getMeasuredHeight());
                i10 = View.combineMeasuredStates(i10, view.getMeasuredState());
            }
        }
        int i19 = this.f7140r + this.f7141s;
        int i20 = this.f7138p + this.f7139q;
        if (u(this.f7125b)) {
            s(this.f7125b, i6, max3 + i20, i9, i19, iArr);
            int k2 = k(this.f7125b) + this.f7125b.getMeasuredWidth();
            i14 = l(this.f7125b) + this.f7125b.getMeasuredHeight();
            i16 = View.combineMeasuredStates(i10, this.f7125b.getMeasuredState());
            i15 = k2;
        } else {
            i16 = i10;
            i15 = 0;
            i14 = 0;
        }
        if (u(this.f7126c)) {
            int i21 = i14 + i19;
            i15 = Math.max(i15, s(this.f7126c, i6, max3 + i20, i9, i21, iArr));
            i14 = l(this.f7126c) + this.f7126c.getMeasuredHeight() + i14;
            i16 = View.combineMeasuredStates(i16, this.f7126c.getMeasuredState());
        } else {
            int i22 = i16;
        }
        int max4 = Math.max(i11, i14);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max4;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight + max3 + i15, getSuggestedMinimumWidth()), i6, -16777216 & i16);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i9, i16 << 16);
        if (this.f7120P) {
            int childCount2 = getChildCount();
            int i23 = 0;
            while (true) {
                if (i23 >= childCount2) {
                    break;
                }
                View childAt2 = getChildAt(i23);
                if (u(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                    break;
                }
                i23++;
            }
        }
        i17 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i17);
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        o.k kVar;
        MenuItem findItem;
        if (!(parcelable instanceof b1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b1 b1Var = (b1) parcelable;
        super.onRestoreInstanceState(b1Var.f7980a);
        ActionMenuView actionMenuView = this.f7124a;
        if (actionMenuView != null) {
            kVar = actionMenuView.f6931p;
        } else {
            kVar = null;
        }
        int i6 = b1Var.f21760c;
        if (!(i6 == 0 || this.f7117M == null || kVar == null || (findItem = kVar.findItem(i6)) == null)) {
            findItem.expandActionView();
        }
        if (b1Var.f21761d) {
            io.sentry.android.replay.capture.c cVar = this.f7123T;
            removeCallbacks(cVar);
            post(cVar);
        }
    }

    public final void onRtlPropertiesChanged(int i6) {
        super.onRtlPropertiesChanged(i6);
        d();
        F0 f02 = this.f7142t;
        boolean z9 = true;
        if (i6 != 1) {
            z9 = false;
        }
        if (z9 != f02.f21676g) {
            f02.f21676g = z9;
            if (!f02.f21677h) {
                f02.f21670a = f02.f21674e;
                f02.f21671b = f02.f21675f;
            } else if (z9) {
                int i9 = f02.f21673d;
                if (i9 == Integer.MIN_VALUE) {
                    i9 = f02.f21674e;
                }
                f02.f21670a = i9;
                int i10 = f02.f21672c;
                if (i10 == Integer.MIN_VALUE) {
                    i10 = f02.f21675f;
                }
                f02.f21671b = i10;
            } else {
                int i11 = f02.f21672c;
                if (i11 == Integer.MIN_VALUE) {
                    i11 = f02.f21674e;
                }
                f02.f21670a = i11;
                int i12 = f02.f21673d;
                if (i12 == Integer.MIN_VALUE) {
                    i12 = f02.f21675f;
                }
                f02.f21671b = i12;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.os.Parcelable, p.b1, b0.b] */
    public Parcelable onSaveInstanceState() {
        m mVar;
        ? bVar = new C0330b(super.onSaveInstanceState());
        Y0 y02 = this.f7117M;
        if (!(y02 == null || (mVar = y02.f21752b) == null)) {
            bVar.f21760c = mVar.f21086a;
        }
        bVar.f21761d = p();
        return bVar;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f7106B = false;
        }
        if (!this.f7106B) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f7106B = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f7106B = false;
        }
        return true;
    }

    public final boolean p() {
        C1533k kVar;
        ActionMenuView actionMenuView = this.f7124a;
        if (actionMenuView == null || (kVar = actionMenuView.f6935t) == null || !kVar.f()) {
            return false;
        }
        return true;
    }

    public final int q(View view, int i6, int i9, int[] iArr) {
        Z0 z0 = (Z0) view.getLayoutParams();
        int i10 = z0.leftMargin - iArr[0];
        int max = Math.max(0, i10) + i6;
        iArr[0] = Math.max(0, -i10);
        int j5 = j(view, i9);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, j5, max + measuredWidth, view.getMeasuredHeight() + j5);
        return measuredWidth + z0.rightMargin + max;
    }

    public final int r(View view, int i6, int i9, int[] iArr) {
        Z0 z0 = (Z0) view.getLayoutParams();
        int i10 = z0.rightMargin - iArr[1];
        int max = i6 - Math.max(0, i10);
        iArr[1] = Math.max(0, -i10);
        int j5 = j(view, i9);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, j5, max, view.getMeasuredHeight() + j5);
        return max - (measuredWidth + z0.leftMargin);
    }

    public final int s(View view, int i6, int i9, int i10, int i11, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i12 = marginLayoutParams.leftMargin - iArr[0];
        int i13 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i13) + Math.max(0, i12);
        iArr[0] = Math.max(0, -i12);
        iArr[1] = Math.max(0, -i13);
        view.measure(ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + max + i9, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i10, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i11, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    public void setBackInvokedCallbackEnabled(boolean z9) {
        if (this.f7122S != z9) {
            this.f7122S = z9;
            w();
        }
    }

    public void setCollapseContentDescription(int i6) {
        setCollapseContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setCollapseIcon(int i6) {
        setCollapseIcon(C1807a.n(getContext(), i6));
    }

    public void setCollapsible(boolean z9) {
        this.f7120P = z9;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i6) {
        if (i6 < 0) {
            i6 = Integer.MIN_VALUE;
        }
        if (i6 != this.f7144v) {
            this.f7144v = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i6) {
        if (i6 < 0) {
            i6 = Integer.MIN_VALUE;
        }
        if (i6 != this.f7143u) {
            this.f7143u = i6;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i6) {
        setLogo(C1807a.n(getContext(), i6));
    }

    public void setLogoDescription(int i6) {
        setLogoDescription(getContext().getText(i6));
    }

    public void setNavigationContentDescription(int i6) {
        setNavigationContentDescription(i6 != 0 ? getContext().getText(i6) : null);
    }

    public void setNavigationIcon(int i6) {
        setNavigationIcon(C1807a.n(getContext(), i6));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.f7127d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(a1 a1Var) {
        this.f7113I = a1Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f7124a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i6) {
        if (this.f7133k != i6) {
            this.f7133k = i6;
            if (i6 == 0) {
                this.j = getContext();
            } else {
                this.j = new ContextThemeWrapper(getContext(), i6);
            }
        }
    }

    public void setSubtitle(int i6) {
        setSubtitle(getContext().getText(i6));
    }

    public void setSubtitleTextColor(int i6) {
        setSubtitleTextColor(ColorStateList.valueOf(i6));
    }

    public void setTitle(int i6) {
        setTitle(getContext().getText(i6));
    }

    public void setTitleMarginBottom(int i6) {
        this.f7141s = i6;
        requestLayout();
    }

    public void setTitleMarginEnd(int i6) {
        this.f7139q = i6;
        requestLayout();
    }

    public void setTitleMarginStart(int i6) {
        this.f7138p = i6;
        requestLayout();
    }

    public void setTitleMarginTop(int i6) {
        this.f7140r = i6;
        requestLayout();
    }

    public void setTitleTextColor(int i6) {
        setTitleTextColor(ColorStateList.valueOf(i6));
    }

    public final void t(View view, int i6, int i9, int i10, int i11) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i9, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i10, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i11 >= 0) {
            if (mode != 0) {
                i11 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i11);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean u(View view) {
        if (view == null || view.getParent() != this || view.getVisibility() == 8) {
            return false;
        }
        return true;
    }

    public final boolean v() {
        C1533k kVar;
        ActionMenuView actionMenuView = this.f7124a;
        if (actionMenuView == null || (kVar = actionMenuView.f6935t) == null || !kVar.n()) {
            return false;
        }
        return true;
    }

    public final void w() {
        boolean z9;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher a3 = X0.a(this);
            Y0 y02 = this.f7117M;
            if (y02 == null || y02.f21752b == null || a3 == null || !isAttachedToWindow() || !this.f7122S) {
                z9 = false;
            } else {
                z9 = true;
            }
            if (z9 && this.f7121R == null) {
                if (this.Q == null) {
                    this.Q = X0.b(new W0(this, 0));
                }
                X0.c(a3, this.Q);
                this.f7121R = a3;
            } else if (!z9 && (onBackInvokedDispatcher = this.f7121R) != null) {
                X0.d(onBackInvokedDispatcher, this.Q);
                this.f7121R = null;
            }
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f7145w = 8388627;
        this.f7108D = new ArrayList();
        this.f7109E = new ArrayList();
        this.f7110F = new int[2];
        this.f7111G = new c((Runnable) new W0(this, 1));
        this.f7112H = new ArrayList();
        this.f7114J = new C1006w((Object) this);
        this.f7123T = new io.sentry.android.replay.capture.c(this, 8);
        Context context2 = getContext();
        int[] iArr = C1014a.f16828z;
        V X2 = V.X(context2, attributeSet, iArr, i6);
        ViewCompat.a0(this, context, iArr, attributeSet, (TypedArray) X2.f16483c, i6, 0);
        TypedArray typedArray = (TypedArray) X2.f16483c;
        this.f7134l = typedArray.getResourceId(28, 0);
        this.f7135m = typedArray.getResourceId(19, 0);
        this.f7145w = typedArray.getInteger(0, 8388627);
        this.f7136n = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f7141s = dimensionPixelOffset;
        this.f7140r = dimensionPixelOffset;
        this.f7139q = dimensionPixelOffset;
        this.f7138p = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f7138p = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f7139q = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f7140r = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f7141s = dimensionPixelOffset5;
        }
        this.f7137o = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        F0 f02 = this.f7142t;
        f02.f21677h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            f02.f21674e = dimensionPixelSize;
            f02.f21670a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            f02.f21675f = dimensionPixelSize2;
            f02.f21671b = dimensionPixelSize2;
        }
        if (!(dimensionPixelOffset6 == Integer.MIN_VALUE && dimensionPixelOffset7 == Integer.MIN_VALUE)) {
            f02.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f7143u = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f7144v = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f7129f = X2.Q(4);
        this.f7130g = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.j = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable Q3 = X2.Q(16);
        if (Q3 != null) {
            setNavigationIcon(Q3);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable Q9 = X2.Q(11);
        if (Q9 != null) {
            setLogo(Q9);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(X2.P(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(X2.P(20));
        }
        if (typedArray.hasValue(14)) {
            m(typedArray.getResourceId(14, 0));
        }
        X2.Z();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams, p.Z0] */
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        marginLayoutParams.f21754a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1014a.f16806b);
        marginLayoutParams.f21754a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        marginLayoutParams.f21755b = 0;
        return marginLayoutParams;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        AppCompatImageButton appCompatImageButton = this.f7131h;
        if (appCompatImageButton != null) {
            appCompatImageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f7131h.setImageDrawable(drawable);
            return;
        }
        AppCompatImageButton appCompatImageButton = this.f7131h;
        if (appCompatImageButton != null) {
            appCompatImageButton.setImageDrawable(this.f7129f);
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f7128e == null) {
                this.f7128e = new AppCompatImageView(getContext(), (AttributeSet) null);
            }
            if (!o(this.f7128e)) {
                b(this.f7128e, true);
            }
        } else {
            AppCompatImageView appCompatImageView = this.f7128e;
            if (appCompatImageView != null && o(appCompatImageView)) {
                removeView(this.f7128e);
                this.f7109E.remove(this.f7128e);
            }
        }
        AppCompatImageView appCompatImageView2 = this.f7128e;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f7128e == null) {
            this.f7128e = new AppCompatImageView(getContext(), (AttributeSet) null);
        }
        AppCompatImageView appCompatImageView = this.f7128e;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        AppCompatImageButton appCompatImageButton = this.f7127d;
        if (appCompatImageButton != null) {
            appCompatImageButton.setContentDescription(charSequence);
            e.x(this.f7127d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!o(this.f7127d)) {
                b(this.f7127d, true);
            }
        } else {
            AppCompatImageButton appCompatImageButton = this.f7127d;
            if (appCompatImageButton != null && o(appCompatImageButton)) {
                removeView(this.f7127d);
                this.f7109E.remove(this.f7127d);
            }
        }
        AppCompatImageButton appCompatImageButton2 = this.f7127d;
        if (appCompatImageButton2 != null) {
            appCompatImageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f7126c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context, (AttributeSet) null);
                this.f7126c = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f7126c.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f7135m;
                if (i6 != 0) {
                    this.f7126c.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.f7105A;
                if (colorStateList != null) {
                    this.f7126c.setTextColor(colorStateList);
                }
            }
            if (!o(this.f7126c)) {
                b(this.f7126c, true);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.f7126c;
            if (appCompatTextView2 != null && o(appCompatTextView2)) {
                removeView(this.f7126c);
                this.f7109E.remove(this.f7126c);
            }
        }
        AppCompatTextView appCompatTextView3 = this.f7126c;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.f7146y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f7105A = colorStateList;
        AppCompatTextView appCompatTextView = this.f7126c;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.f7125b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context, (AttributeSet) null);
                this.f7125b = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.f7125b.setEllipsize(TextUtils.TruncateAt.END);
                int i6 = this.f7134l;
                if (i6 != 0) {
                    this.f7125b.setTextAppearance(context, i6);
                }
                ColorStateList colorStateList = this.f7147z;
                if (colorStateList != null) {
                    this.f7125b.setTextColor(colorStateList);
                }
            }
            if (!o(this.f7125b)) {
                b(this.f7125b, true);
            }
        } else {
            AppCompatTextView appCompatTextView2 = this.f7125b;
            if (appCompatTextView2 != null && o(appCompatTextView2)) {
                removeView(this.f7125b);
                this.f7109E.remove(this.f7125b);
            }
        }
        AppCompatTextView appCompatTextView3 = this.f7125b;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.x = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f7147z = colorStateList;
        AppCompatTextView appCompatTextView = this.f7125b;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }
}
