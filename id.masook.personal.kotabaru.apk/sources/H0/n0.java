package H0;

import android.os.Build;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

public final class n0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public int f1717a;

    /* renamed from: b  reason: collision with root package name */
    public int f1718b;

    /* renamed from: c  reason: collision with root package name */
    public OverScroller f1719c;

    /* renamed from: d  reason: collision with root package name */
    public Interpolator f1720d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1721e = false;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1722f = false;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f1723g;

    public n0(RecyclerView recyclerView) {
        this.f1723g = recyclerView;
        N n5 = RecyclerView.f7718W0;
        this.f1720d = n5;
        this.f1719c = new OverScroller(recyclerView.getContext(), n5);
    }

    public final void a(int i6, int i9) {
        RecyclerView recyclerView = this.f1723g;
        recyclerView.setScrollState(2);
        this.f1718b = 0;
        this.f1717a = 0;
        Interpolator interpolator = this.f1720d;
        N n5 = RecyclerView.f7718W0;
        if (interpolator != n5) {
            this.f1720d = n5;
            this.f1719c = new OverScroller(recyclerView.getContext(), n5);
        }
        this.f1719c.fling(0, 0, i6, i9, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        b();
    }

    public final void b() {
        if (this.f1721e) {
            this.f1722f = true;
            return;
        }
        RecyclerView recyclerView = this.f1723g;
        recyclerView.removeCallbacks(this);
        ViewCompat.U(recyclerView, this);
    }

    public final void c(int i6, int i9, int i10, Interpolator interpolator) {
        boolean z9;
        int i11;
        RecyclerView recyclerView = this.f1723g;
        if (i10 == Integer.MIN_VALUE) {
            int abs = Math.abs(i6);
            int abs2 = Math.abs(i9);
            if (abs > abs2) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (z9) {
                i11 = recyclerView.getWidth();
            } else {
                i11 = recyclerView.getHeight();
            }
            if (!z9) {
                abs = abs2;
            }
            i10 = Math.min((int) (((((float) abs) / ((float) i11)) + 1.0f) * 300.0f), 2000);
        }
        int i12 = i10;
        if (interpolator == null) {
            interpolator = RecyclerView.f7718W0;
        }
        if (this.f1720d != interpolator) {
            this.f1720d = interpolator;
            this.f1719c = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f1718b = 0;
        this.f1717a = 0;
        recyclerView.setScrollState(2);
        this.f1719c.startScroll(0, 0, i6, i9, i12);
        if (Build.VERSION.SDK_INT < 23) {
            this.f1719c.computeScrollOffset();
        }
        b();
    }

    public final void run() {
        int i6;
        int i9;
        int i10;
        int i11;
        boolean z9;
        boolean z10;
        boolean z11;
        int i12;
        RecyclerView recyclerView = this.f1723g;
        if (recyclerView.f7768n == null) {
            recyclerView.removeCallbacks(this);
            this.f1719c.abortAnimation();
            return;
        }
        this.f1722f = false;
        this.f1721e = true;
        recyclerView.p();
        OverScroller overScroller = this.f1719c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i13 = currY - this.f1718b;
            this.f1717a = currX;
            this.f1718b = currY;
            int o5 = RecyclerView.o(currX - this.f1717a, recyclerView.f7734H, recyclerView.f7738J, recyclerView.getWidth());
            int o9 = RecyclerView.o(i13, recyclerView.f7736I, recyclerView.f7740K, recyclerView.getHeight());
            int[] iArr = recyclerView.f7735H0;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean u9 = recyclerView.u(o5, o9, 1, iArr, (int[]) null);
            int[] iArr2 = recyclerView.f7735H0;
            if (u9) {
                o5 -= iArr2[0];
                o9 -= iArr2[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.n(o5, o9);
            }
            if (recyclerView.f7767m != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
                recyclerView.e0(o5, o9, iArr2);
                int i14 = iArr2[0];
                int i15 = iArr2[1];
                int i16 = o5 - i14;
                int i17 = o9 - i15;
                F f9 = recyclerView.f7768n.f1601e;
                if (f9 != null && !f9.f1556d && f9.f1557e) {
                    int b9 = recyclerView.v0.b();
                    if (b9 == 0) {
                        f9.i();
                    } else if (f9.f1553a >= b9) {
                        f9.f1553a = b9 - 1;
                        f9.g(i14, i15);
                    } else {
                        f9.g(i14, i15);
                    }
                }
                i10 = i14;
                i9 = i16;
                i6 = i17;
                i11 = i15;
            } else {
                i9 = o5;
                i6 = o9;
                i11 = 0;
                i10 = 0;
            }
            if (!recyclerView.f7770p.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.f7735H0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            int i18 = i11;
            recyclerView.v(i10, i11, i9, i6, (int[]) null, 1, iArr3);
            int i19 = i9 - iArr2[0];
            int i20 = i6 - iArr2[1];
            if (!(i10 == 0 && i18 == 0)) {
                recyclerView.w(i10, i18);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            if (overScroller.getCurrX() == overScroller.getFinalX()) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (overScroller.getCurrY() == overScroller.getFinalY()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (overScroller.isFinished() || ((z9 || i19 != 0) && (z10 || i20 != 0))) {
                z11 = true;
            } else {
                z11 = false;
            }
            F f10 = recyclerView.f7768n.f1601e;
            if ((f10 == null || !f10.f1556d) && z11) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i19 < 0) {
                        i12 = -currVelocity;
                    } else if (i19 > 0) {
                        i12 = currVelocity;
                    } else {
                        i12 = 0;
                    }
                    if (i20 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i20 <= 0) {
                        currVelocity = 0;
                    }
                    if (i12 < 0) {
                        recyclerView.y();
                        if (recyclerView.f7734H.isFinished()) {
                            recyclerView.f7734H.onAbsorb(-i12);
                        }
                    } else if (i12 > 0) {
                        recyclerView.z();
                        if (recyclerView.f7738J.isFinished()) {
                            recyclerView.f7738J.onAbsorb(i12);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.A();
                        if (recyclerView.f7736I.isFinished()) {
                            recyclerView.f7736I.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.x();
                        if (recyclerView.f7740K.isFinished()) {
                            recyclerView.f7740K.onAbsorb(currVelocity);
                        }
                    }
                    if (!(i12 == 0 && currVelocity == 0)) {
                        ViewCompat.T(recyclerView);
                    }
                }
                if (RecyclerView.f7716U0) {
                    C0024w wVar = recyclerView.f7781u0;
                    int[] iArr4 = (int[]) wVar.f1839e;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    wVar.f1838d = 0;
                }
            } else {
                b();
                C0026y yVar = recyclerView.f7779t0;
                if (yVar != null) {
                    yVar.a(recyclerView, i10, i18);
                }
            }
        }
        F f11 = recyclerView.f7768n.f1601e;
        if (f11 != null && f11.f1556d) {
            f11.g(0, 0);
        }
        this.f1721e = false;
        if (this.f1722f) {
            recyclerView.removeCallbacks(this);
            ViewCompat.U(recyclerView, this);
            return;
        }
        recyclerView.setScrollState(0);
        recyclerView.k0(1);
    }
}
