package o;

import A3.w;
import K3.n;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.transition.Transition;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import i.C1096w;
import id.masook.personal.kotabaru.R;
import java.util.ArrayList;
import java.util.Iterator;
import p.A0;
import p.C1536l0;
import p.C1559x0;

public final class e extends s implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* renamed from: b  reason: collision with root package name */
    public final Context f21020b;

    /* renamed from: c  reason: collision with root package name */
    public final int f21021c;

    /* renamed from: d  reason: collision with root package name */
    public final int f21022d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f21023e;

    /* renamed from: f  reason: collision with root package name */
    public final Handler f21024f;

    /* renamed from: g  reason: collision with root package name */
    public final ArrayList f21025g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    public final ArrayList f21026h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public final w f21027i = new w(this, 1);
    public final n j = new n(this, 2);

    /* renamed from: k  reason: collision with root package name */
    public final C1096w f21028k = new C1096w(this, 6);

    /* renamed from: l  reason: collision with root package name */
    public int f21029l;

    /* renamed from: m  reason: collision with root package name */
    public int f21030m;

    /* renamed from: n  reason: collision with root package name */
    public View f21031n;

    /* renamed from: o  reason: collision with root package name */
    public View f21032o;

    /* renamed from: p  reason: collision with root package name */
    public int f21033p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f21034q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f21035r;

    /* renamed from: s  reason: collision with root package name */
    public int f21036s;

    /* renamed from: t  reason: collision with root package name */
    public int f21037t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f21038u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f21039v;

    /* renamed from: w  reason: collision with root package name */
    public v f21040w;
    public ViewTreeObserver x;

    /* renamed from: y  reason: collision with root package name */
    public t f21041y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f21042z;

    public e(Context context, View view, int i6, boolean z9) {
        int i9 = 0;
        this.f21029l = 0;
        this.f21030m = 0;
        this.f21020b = context;
        this.f21031n = view;
        this.f21022d = i6;
        this.f21023e = z9;
        this.f21038u = false;
        this.f21033p = view.getLayoutDirection() != 1 ? 1 : i9;
        Resources resources = context.getResources();
        this.f21021c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f21024f = new Handler();
    }

    public final boolean a() {
        ArrayList arrayList = this.f21026h;
        if (arrayList.size() <= 0 || !((d) arrayList.get(0)).f21017a.f21934z.isShowing()) {
            return false;
        }
        return true;
    }

    public final void b(k kVar, boolean z9) {
        int i6;
        ArrayList arrayList = this.f21026h;
        int size = arrayList.size();
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                i9 = -1;
                break;
            } else if (kVar == ((d) arrayList.get(i9)).f21018b) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 >= 0) {
            int i10 = i9 + 1;
            if (i10 < arrayList.size()) {
                ((d) arrayList.get(i10)).f21018b.c(false);
            }
            d dVar = (d) arrayList.remove(i9);
            dVar.f21018b.r(this);
            boolean z10 = this.f21042z;
            A0 a02 = dVar.f21017a;
            if (z10) {
                if (Build.VERSION.SDK_INT >= 23) {
                    C1559x0.b(a02.f21934z, (Transition) null);
                }
                a02.f21934z.setAnimationStyle(0);
            }
            a02.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.f21033p = ((d) arrayList.get(size2 - 1)).f21019c;
            } else {
                if (this.f21031n.getLayoutDirection() == 1) {
                    i6 = 0;
                } else {
                    i6 = 1;
                }
                this.f21033p = i6;
            }
            if (size2 == 0) {
                dismiss();
                v vVar = this.f21040w;
                if (vVar != null) {
                    vVar.b(kVar, true);
                }
                ViewTreeObserver viewTreeObserver = this.x;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.x.removeGlobalOnLayoutListener(this.f21027i);
                    }
                    this.x = null;
                }
                this.f21032o.removeOnAttachStateChangeListener(this.j);
                this.f21041y.onDismiss();
            } else if (z9) {
                ((d) arrayList.get(0)).f21018b.c(false);
            }
        }
    }

    public final void c() {
        boolean z9;
        if (!a()) {
            ArrayList arrayList = this.f21025g;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                x((k) it.next());
            }
            arrayList.clear();
            View view = this.f21031n;
            this.f21032o = view;
            if (view != null) {
                if (this.x == null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.x = viewTreeObserver;
                if (z9) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.f21027i);
                }
                this.f21032o.addOnAttachStateChangeListener(this.j);
            }
        }
    }

    public final void dismiss() {
        ArrayList arrayList = this.f21026h;
        int size = arrayList.size();
        if (size > 0) {
            d[] dVarArr = (d[]) arrayList.toArray(new d[size]);
            for (int i6 = size - 1; i6 >= 0; i6--) {
                d dVar = dVarArr[i6];
                if (dVar.f21017a.f21934z.isShowing()) {
                    dVar.f21017a.dismiss();
                }
            }
        }
    }

    public final void e(boolean z9) {
        Iterator it = this.f21026h.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((d) it.next()).f21017a.f21913c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((h) adapter).notifyDataSetChanged();
        }
    }

    public final C1536l0 f() {
        ArrayList arrayList = this.f21026h;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((d) arrayList.get(arrayList.size() - 1)).f21017a.f21913c;
    }

    public final void h(v vVar) {
        this.f21040w = vVar;
    }

    public final boolean j() {
        return false;
    }

    public final Parcelable k() {
        return null;
    }

    public final boolean l(C c9) {
        Iterator it = this.f21026h.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            if (c9 == dVar.f21018b) {
                dVar.f21017a.f21913c.requestFocus();
                return true;
            }
        }
        if (!c9.hasVisibleItems()) {
            return false;
        }
        n(c9);
        v vVar = this.f21040w;
        if (vVar != null) {
            vVar.i(c9);
        }
        return true;
    }

    public final void n(k kVar) {
        kVar.b(this, this.f21020b);
        if (a()) {
            x(kVar);
        } else {
            this.f21025g.add(kVar);
        }
    }

    public final void onDismiss() {
        d dVar;
        ArrayList arrayList = this.f21026h;
        int size = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size) {
                dVar = null;
                break;
            }
            dVar = (d) arrayList.get(i6);
            if (!dVar.f21017a.f21934z.isShowing()) {
                break;
            }
            i6++;
        }
        if (dVar != null) {
            dVar.f21018b.c(false);
        }
    }

    public final boolean onKey(View view, int i6, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i6 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    public final void p(View view) {
        if (this.f21031n != view) {
            this.f21031n = view;
            this.f21030m = Gravity.getAbsoluteGravity(this.f21029l, view.getLayoutDirection());
        }
    }

    public final void q(boolean z9) {
        this.f21038u = z9;
    }

    public final void r(int i6) {
        if (this.f21029l != i6) {
            this.f21029l = i6;
            this.f21030m = Gravity.getAbsoluteGravity(i6, this.f21031n.getLayoutDirection());
        }
    }

    public final void s(int i6) {
        this.f21034q = true;
        this.f21036s = i6;
    }

    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f21041y = (t) onDismissListener;
    }

    public final void u(boolean z9) {
        this.f21039v = z9;
    }

    public final void v(int i6) {
        this.f21035r = true;
        this.f21037t = i6;
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [p.v0, p.A0] */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0138, code lost:
        if (((r3.getWidth() + r12[0]) + r6) > r10.right) goto L_0x013a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x013c, code lost:
        r3 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x0143, code lost:
        if ((r12[0] - r6) < 0) goto L_0x013c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void x(o.k r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            android.content.Context r3 = r0.f21020b
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r3)
            o.h r5 = new o.h
            boolean r6 = r0.f21023e
            r7 = 2131427339(0x7f0b000b, float:1.8476291E38)
            r5.<init>(r1, r4, r6, r7)
            boolean r6 = r18.a()
            r7 = 1
            if (r6 != 0) goto L_0x0022
            boolean r6 = r0.f21038u
            if (r6 == 0) goto L_0x0022
            r5.f21053c = r7
            goto L_0x002e
        L_0x0022:
            boolean r6 = r18.a()
            if (r6 == 0) goto L_0x002e
            boolean r6 = o.s.w(r19)
            r5.f21053c = r6
        L_0x002e:
            int r6 = r0.f21021c
            int r6 = o.s.o(r5, r3, r6)
            p.A0 r8 = new p.A0
            int r9 = r0.f21022d
            r10 = 0
            r8.<init>(r3, r10, r9)
            p.u r3 = r8.f21934z
            i.w r9 = r0.f21028k
            r8.f21650D = r9
            r8.f21925p = r0
            r3.setOnDismissListener(r0)
            android.view.View r9 = r0.f21031n
            r8.f21924o = r9
            int r9 = r0.f21030m
            r8.f21921l = r9
            r8.f21933y = r7
            r3.setFocusable(r7)
            r9 = 2
            r3.setInputMethodMode(r9)
            r8.p(r5)
            r8.r(r6)
            int r5 = r0.f21030m
            r8.f21921l = r5
            java.util.ArrayList r5 = r0.f21026h
            int r11 = r5.size()
            if (r11 <= 0) goto L_0x00e0
            int r11 = r5.size()
            int r11 = r11 - r7
            java.lang.Object r11 = r5.get(r11)
            o.d r11 = (o.d) r11
            o.k r12 = r11.f21018b
            java.util.ArrayList r13 = r12.f21063f
            int r13 = r13.size()
            r14 = 0
        L_0x007e:
            if (r14 >= r13) goto L_0x0094
            android.view.MenuItem r15 = r12.getItem(r14)
            boolean r16 = r15.hasSubMenu()
            if (r16 == 0) goto L_0x0091
            android.view.SubMenu r9 = r15.getSubMenu()
            if (r1 != r9) goto L_0x0091
            goto L_0x0095
        L_0x0091:
            int r14 = r14 + r7
            r9 = 2
            goto L_0x007e
        L_0x0094:
            r15 = r10
        L_0x0095:
            if (r15 != 0) goto L_0x0099
            r2 = r10
            goto L_0x00e2
        L_0x0099:
            p.A0 r9 = r11.f21017a
            p.l0 r9 = r9.f21913c
            android.widget.ListAdapter r12 = r9.getAdapter()
            boolean r13 = r12 instanceof android.widget.HeaderViewListAdapter
            if (r13 == 0) goto L_0x00b2
            android.widget.HeaderViewListAdapter r12 = (android.widget.HeaderViewListAdapter) r12
            int r13 = r12.getHeadersCount()
            android.widget.ListAdapter r12 = r12.getWrappedAdapter()
            o.h r12 = (o.h) r12
            goto L_0x00b5
        L_0x00b2:
            o.h r12 = (o.h) r12
            r13 = 0
        L_0x00b5:
            int r14 = r12.getCount()
            r10 = 0
        L_0x00ba:
            if (r10 >= r14) goto L_0x00c6
            o.m r2 = r12.getItem(r10)
            if (r15 != r2) goto L_0x00c4
            r2 = -1
            goto L_0x00c8
        L_0x00c4:
            int r10 = r10 + r7
            goto L_0x00ba
        L_0x00c6:
            r2 = -1
            r10 = -1
        L_0x00c8:
            if (r10 != r2) goto L_0x00cc
        L_0x00ca:
            r2 = 0
            goto L_0x00e2
        L_0x00cc:
            int r10 = r10 + r13
            int r2 = r9.getFirstVisiblePosition()
            int r10 = r10 - r2
            if (r10 < 0) goto L_0x00ca
            int r2 = r9.getChildCount()
            if (r10 < r2) goto L_0x00db
            goto L_0x00ca
        L_0x00db:
            android.view.View r2 = r9.getChildAt(r10)
            goto L_0x00e2
        L_0x00e0:
            r2 = 0
            r11 = 0
        L_0x00e2:
            if (r2 == 0) goto L_0x01ae
            int r9 = android.os.Build.VERSION.SDK_INT
            r10 = 28
            if (r9 > r10) goto L_0x00fb
            java.lang.reflect.Method r9 = p.A0.f21649E
            if (r9 == 0) goto L_0x00ff
            java.lang.Object[] r10 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x00f9 }
            java.lang.Boolean r12 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x00f9 }
            r13 = 0
            r10[r13] = r12     // Catch:{ Exception -> 0x00f9 }
            r9.invoke(r3, r10)     // Catch:{ Exception -> 0x00f9 }
            goto L_0x00ff
        L_0x00f9:
            goto L_0x00ff
        L_0x00fb:
            r9 = 0
            p.C1561y0.a(r3, r9)
        L_0x00ff:
            int r9 = android.os.Build.VERSION.SDK_INT
            r10 = 23
            if (r9 < r10) goto L_0x0109
            r10 = 0
            p.C1559x0.a(r3, r10)
        L_0x0109:
            int r3 = r5.size()
            int r3 = r3 - r7
            java.lang.Object r3 = r5.get(r3)
            o.d r3 = (o.d) r3
            p.A0 r3 = r3.f21017a
            p.l0 r3 = r3.f21913c
            r10 = 2
            int[] r12 = new int[r10]
            r3.getLocationOnScreen(r12)
            android.graphics.Rect r10 = new android.graphics.Rect
            r10.<init>()
            android.view.View r13 = r0.f21032o
            r13.getWindowVisibleDisplayFrame(r10)
            int r13 = r0.f21033p
            if (r13 != r7) goto L_0x013e
            r17 = 0
            r12 = r12[r17]
            int r3 = r3.getWidth()
            int r3 = r3 + r12
            int r3 = r3 + r6
            int r10 = r10.right
            if (r3 <= r10) goto L_0x013c
        L_0x013a:
            r3 = 0
            goto L_0x0146
        L_0x013c:
            r3 = 1
            goto L_0x0146
        L_0x013e:
            r17 = 0
            r3 = r12[r17]
            int r3 = r3 - r6
            if (r3 >= 0) goto L_0x013a
            goto L_0x013c
        L_0x0146:
            if (r3 != r7) goto L_0x014a
            r13 = 1
            goto L_0x014b
        L_0x014a:
            r13 = 0
        L_0x014b:
            r0.f21033p = r3
            r3 = 26
            r10 = 5
            if (r9 < r3) goto L_0x0157
            r8.f21924o = r2
            r3 = 0
            r12 = 0
            goto L_0x018c
        L_0x0157:
            r3 = 2
            int[] r9 = new int[r3]
            android.view.View r12 = r0.f21031n
            r12.getLocationOnScreen(r9)
            int[] r3 = new int[r3]
            r2.getLocationOnScreen(r3)
            int r12 = r0.f21030m
            r12 = r12 & 7
            if (r12 != r10) goto L_0x0180
            r12 = 0
            r14 = r9[r12]
            android.view.View r15 = r0.f21031n
            int r15 = r15.getWidth()
            int r15 = r15 + r14
            r9[r12] = r15
            r14 = r3[r12]
            int r15 = r2.getWidth()
            int r15 = r15 + r14
            r3[r12] = r15
            goto L_0x0181
        L_0x0180:
            r12 = 0
        L_0x0181:
            r14 = r3[r12]
            r15 = r9[r12]
            int r12 = r14 - r15
            r3 = r3[r7]
            r9 = r9[r7]
            int r3 = r3 - r9
        L_0x018c:
            int r9 = r0.f21030m
            r9 = r9 & r10
            if (r9 != r10) goto L_0x019b
            if (r13 == 0) goto L_0x0195
            int r12 = r12 + r6
            goto L_0x01a4
        L_0x0195:
            int r2 = r2.getWidth()
            int r12 = r12 - r2
            goto L_0x01a4
        L_0x019b:
            if (r13 == 0) goto L_0x01a3
            int r2 = r2.getWidth()
            int r12 = r12 + r2
            goto L_0x01a4
        L_0x01a3:
            int r12 = r12 - r6
        L_0x01a4:
            r8.f21916f = r12
            r8.f21920k = r7
            r8.j = r7
            r8.i(r3)
            goto L_0x01cc
        L_0x01ae:
            boolean r2 = r0.f21034q
            if (r2 == 0) goto L_0x01b6
            int r2 = r0.f21036s
            r8.f21916f = r2
        L_0x01b6:
            boolean r2 = r0.f21035r
            if (r2 == 0) goto L_0x01bf
            int r2 = r0.f21037t
            r8.i(r2)
        L_0x01bf:
            android.graphics.Rect r2 = r0.f21120a
            if (r2 == 0) goto L_0x01c9
            android.graphics.Rect r10 = new android.graphics.Rect
            r10.<init>(r2)
            goto L_0x01ca
        L_0x01c9:
            r10 = 0
        L_0x01ca:
            r8.x = r10
        L_0x01cc:
            o.d r2 = new o.d
            int r3 = r0.f21033p
            r2.<init>(r8, r1, r3)
            r5.add(r2)
            r8.c()
            p.l0 r2 = r8.f21913c
            r2.setOnKeyListener(r0)
            if (r11 != 0) goto L_0x020a
            boolean r3 = r0.f21039v
            if (r3 == 0) goto L_0x020a
            java.lang.CharSequence r3 = r1.f21069m
            if (r3 == 0) goto L_0x020a
            r3 = 2131427346(0x7f0b0012, float:1.8476306E38)
            r5 = 0
            android.view.View r3 = r4.inflate(r3, r2, r5)
            android.widget.FrameLayout r3 = (android.widget.FrameLayout) r3
            r4 = 16908310(0x1020016, float:2.387729E-38)
            android.view.View r4 = r3.findViewById(r4)
            android.widget.TextView r4 = (android.widget.TextView) r4
            r3.setEnabled(r5)
            java.lang.CharSequence r1 = r1.f21069m
            r4.setText(r1)
            r1 = 0
            r2.addHeaderView(r3, r1, r5)
            r8.c()
        L_0x020a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.e.x(o.k):void");
    }

    public final void d(Parcelable parcelable) {
    }
}
