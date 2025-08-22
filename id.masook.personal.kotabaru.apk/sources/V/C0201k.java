package V;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.Objects;

/* renamed from: V.k  reason: case insensitive filesystem */
public final class C0201k {

    /* renamed from: a  reason: collision with root package name */
    public ViewParent f5865a;

    /* renamed from: b  reason: collision with root package name */
    public ViewParent f5866b;

    /* renamed from: c  reason: collision with root package name */
    public final ViewGroup f5867c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f5868d;

    /* renamed from: e  reason: collision with root package name */
    public int[] f5869e;

    public C0201k(ViewGroup viewGroup) {
        this.f5867c = viewGroup;
    }

    public final boolean a(float f9, float f10, boolean z9) {
        ViewParent e9;
        if (!this.f5868d || (e9 = e(0)) == null) {
            return false;
        }
        try {
            return e9.onNestedFling(this.f5867c, f9, f10, z9);
        } catch (AbstractMethodError unused) {
            Objects.toString(e9);
            return false;
        }
    }

    public final boolean b(float f9, float f10) {
        ViewParent e9;
        if (!this.f5868d || (e9 = e(0)) == null) {
            return false;
        }
        try {
            return e9.onNestedPreFling(this.f5867c, f9, f10);
        } catch (AbstractMethodError unused) {
            Objects.toString(e9);
            return false;
        }
    }

    public final boolean c(int i6, int i9, int i10, int[] iArr, int[] iArr2) {
        ViewParent e9;
        int i11;
        int i12;
        int[] iArr3;
        int i13 = i6;
        int i14 = i9;
        int i15 = i10;
        int[] iArr4 = iArr2;
        if (!this.f5868d || (e9 = e(i15)) == null) {
            return false;
        }
        if (i13 != 0 || i14 != 0) {
            ViewGroup viewGroup = this.f5867c;
            if (iArr4 != null) {
                viewGroup.getLocationInWindow(iArr4);
                i12 = iArr4[0];
                i11 = iArr4[1];
            } else {
                i12 = 0;
                i11 = 0;
            }
            if (iArr == null) {
                if (this.f5869e == null) {
                    this.f5869e = new int[2];
                }
                iArr3 = this.f5869e;
            } else {
                iArr3 = iArr;
            }
            iArr3[0] = 0;
            iArr3[1] = 0;
            if (e9 instanceof C0202l) {
                ((C0202l) e9).c(viewGroup, i6, i9, iArr3, i10);
            } else if (i15 == 0) {
                try {
                    e9.onNestedPreScroll(viewGroup, i6, i14, iArr3);
                } catch (AbstractMethodError unused) {
                    Objects.toString(e9);
                }
            }
            if (iArr4 != null) {
                viewGroup.getLocationInWindow(iArr4);
                iArr4[0] = iArr4[0] - i12;
                iArr4[1] = iArr4[1] - i11;
            }
            if (iArr3[0] == 0 && iArr3[1] == 0) {
                return false;
            }
            return true;
        } else if (iArr4 == null) {
            return false;
        } else {
            iArr4[0] = 0;
            iArr4[1] = 0;
            return false;
        }
    }

    public final boolean d(int i6, int i9, int i10, int i11, int[] iArr, int i12, int[] iArr2) {
        ViewParent e9;
        int i13;
        int i14;
        int[] iArr3;
        int[] iArr4 = iArr;
        int i15 = i12;
        if (!this.f5868d || (e9 = e(i15)) == null) {
            return false;
        }
        if (i6 == 0 && i9 == 0 && i10 == 0 && i11 == 0) {
            if (iArr4 != null) {
                iArr4[0] = 0;
                iArr4[1] = 0;
            }
            return false;
        }
        ViewGroup viewGroup = this.f5867c;
        if (iArr4 != null) {
            viewGroup.getLocationInWindow(iArr4);
            i14 = iArr4[0];
            i13 = iArr4[1];
        } else {
            i14 = 0;
            i13 = 0;
        }
        if (iArr2 == null) {
            if (this.f5869e == null) {
                this.f5869e = new int[2];
            }
            int[] iArr5 = this.f5869e;
            iArr5[0] = 0;
            iArr5[1] = 0;
            iArr3 = iArr5;
        } else {
            iArr3 = iArr2;
        }
        if (e9 instanceof C0203m) {
            ((C0203m) e9).d(viewGroup, i6, i9, i10, i11, i12, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i10;
            iArr3[1] = iArr3[1] + i11;
            if (e9 instanceof C0202l) {
                ((C0202l) e9).e(viewGroup, i6, i9, i10, i11, i12);
            } else if (i15 == 0) {
                try {
                    e9.onNestedScroll(viewGroup, i6, i9, i10, i11);
                } catch (AbstractMethodError unused) {
                    Objects.toString(e9);
                }
            }
        }
        if (iArr4 != null) {
            viewGroup.getLocationInWindow(iArr4);
            iArr4[0] = iArr4[0] - i14;
            iArr4[1] = iArr4[1] - i13;
        }
        return true;
    }

    public final ViewParent e(int i6) {
        if (i6 == 0) {
            return this.f5865a;
        }
        if (i6 != 1) {
            return null;
        }
        return this.f5866b;
    }

    public final boolean f(int i6) {
        if (e(i6) != null) {
            return true;
        }
        return false;
    }

    public final boolean g(int i6, int i9) {
        boolean z9;
        if (f(i9)) {
            return true;
        }
        if (this.f5868d) {
            View view = this.f5867c;
            View view2 = view;
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                boolean z10 = parent instanceof C0202l;
                if (z10) {
                    z9 = ((C0202l) parent).f(view2, view, i6, i9);
                } else {
                    if (i9 == 0) {
                        try {
                            z9 = parent.onStartNestedScroll(view2, view, i6);
                        } catch (AbstractMethodError unused) {
                            Objects.toString(parent);
                        }
                    }
                    z9 = false;
                }
                if (z9) {
                    if (i9 == 0) {
                        this.f5865a = parent;
                    } else if (i9 == 1) {
                        this.f5866b = parent;
                    }
                    if (z10) {
                        ((C0202l) parent).a(view2, view, i6, i9);
                    } else if (i9 == 0) {
                        try {
                            parent.onNestedScrollAccepted(view2, view, i6);
                        } catch (AbstractMethodError unused2) {
                            Objects.toString(parent);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view2 = (View) parent;
                }
            }
        }
        return false;
    }

    public final void h(int i6) {
        ViewParent e9 = e(i6);
        if (e9 != null) {
            boolean z9 = e9 instanceof C0202l;
            ViewGroup viewGroup = this.f5867c;
            if (z9) {
                ((C0202l) e9).b(viewGroup, i6);
            } else if (i6 == 0) {
                try {
                    e9.onStopNestedScroll(viewGroup);
                } catch (AbstractMethodError unused) {
                    Objects.toString(e9);
                }
            }
            if (i6 == 0) {
                this.f5865a = null;
            } else if (i6 == 1) {
                this.f5866b = null;
            }
        }
    }
}
