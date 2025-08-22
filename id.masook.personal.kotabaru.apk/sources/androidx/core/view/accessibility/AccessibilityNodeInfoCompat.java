package androidx.core.view.accessibility;

import N.b;
import V.C0212w;
import W.a;
import W.g;
import W.h;
import W.i;
import W.j;
import W.k;
import W.l;
import W.m;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import id.masook.personal.kotabaru.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

public class AccessibilityNodeInfoCompat {

    /* renamed from: d  reason: collision with root package name */
    public static int f7258d;

    /* renamed from: a  reason: collision with root package name */
    public final AccessibilityNodeInfo f7259a;

    /* renamed from: b  reason: collision with root package name */
    public int f7260b = -1;

    /* renamed from: c  reason: collision with root package name */
    public int f7261c = -1;

    public static class AccessibilityActionCompat {

        /* renamed from: A  reason: collision with root package name */
        public static final AccessibilityActionCompat f7262A;

        /* renamed from: B  reason: collision with root package name */
        public static final AccessibilityActionCompat f7263B;

        /* renamed from: C  reason: collision with root package name */
        public static final AccessibilityActionCompat f7264C;

        /* renamed from: D  reason: collision with root package name */
        public static final AccessibilityActionCompat f7265D;

        /* renamed from: E  reason: collision with root package name */
        public static final AccessibilityActionCompat f7266E;

        /* renamed from: F  reason: collision with root package name */
        public static final AccessibilityActionCompat f7267F;

        /* renamed from: G  reason: collision with root package name */
        public static final AccessibilityActionCompat f7268G;

        /* renamed from: H  reason: collision with root package name */
        public static final AccessibilityActionCompat f7269H;

        /* renamed from: I  reason: collision with root package name */
        public static final AccessibilityActionCompat f7270I;

        /* renamed from: J  reason: collision with root package name */
        public static final AccessibilityActionCompat f7271J;

        /* renamed from: K  reason: collision with root package name */
        public static final AccessibilityActionCompat f7272K;

        /* renamed from: L  reason: collision with root package name */
        public static final AccessibilityActionCompat f7273L;

        /* renamed from: M  reason: collision with root package name */
        public static final AccessibilityActionCompat f7274M;

        /* renamed from: N  reason: collision with root package name */
        public static final AccessibilityActionCompat f7275N;

        /* renamed from: O  reason: collision with root package name */
        public static final AccessibilityActionCompat f7276O;

        /* renamed from: P  reason: collision with root package name */
        public static final AccessibilityActionCompat f7277P;
        public static final AccessibilityActionCompat Q;

        /* renamed from: R  reason: collision with root package name */
        public static final AccessibilityActionCompat f7278R;

        /* renamed from: S  reason: collision with root package name */
        public static final AccessibilityActionCompat f7279S;

        /* renamed from: T  reason: collision with root package name */
        public static final AccessibilityActionCompat f7280T;

        /* renamed from: U  reason: collision with root package name */
        public static final AccessibilityActionCompat f7281U;

        /* renamed from: e  reason: collision with root package name */
        public static final AccessibilityActionCompat f7282e = new AccessibilityActionCompat(1, (CharSequence) null);

        /* renamed from: f  reason: collision with root package name */
        public static final AccessibilityActionCompat f7283f = new AccessibilityActionCompat(2, (CharSequence) null);

        /* renamed from: g  reason: collision with root package name */
        public static final AccessibilityActionCompat f7284g = new AccessibilityActionCompat(4, (CharSequence) null);

        /* renamed from: h  reason: collision with root package name */
        public static final AccessibilityActionCompat f7285h = new AccessibilityActionCompat(8, (CharSequence) null);

        /* renamed from: i  reason: collision with root package name */
        public static final AccessibilityActionCompat f7286i = new AccessibilityActionCompat(16, (CharSequence) null);
        public static final AccessibilityActionCompat j = new AccessibilityActionCompat(32, (CharSequence) null);

        /* renamed from: k  reason: collision with root package name */
        public static final AccessibilityActionCompat f7287k = new AccessibilityActionCompat(64, (CharSequence) null);

        /* renamed from: l  reason: collision with root package name */
        public static final AccessibilityActionCompat f7288l = new AccessibilityActionCompat(128, (CharSequence) null);

        /* renamed from: m  reason: collision with root package name */
        public static final AccessibilityActionCompat f7289m;

        /* renamed from: n  reason: collision with root package name */
        public static final AccessibilityActionCompat f7290n;

        /* renamed from: o  reason: collision with root package name */
        public static final AccessibilityActionCompat f7291o;

        /* renamed from: p  reason: collision with root package name */
        public static final AccessibilityActionCompat f7292p;

        /* renamed from: q  reason: collision with root package name */
        public static final AccessibilityActionCompat f7293q = new AccessibilityActionCompat(4096, (CharSequence) null);

        /* renamed from: r  reason: collision with root package name */
        public static final AccessibilityActionCompat f7294r = new AccessibilityActionCompat(8192, (CharSequence) null);

        /* renamed from: s  reason: collision with root package name */
        public static final AccessibilityActionCompat f7295s = new AccessibilityActionCompat(16384, (CharSequence) null);

        /* renamed from: t  reason: collision with root package name */
        public static final AccessibilityActionCompat f7296t = new AccessibilityActionCompat(32768, (CharSequence) null);

        /* renamed from: u  reason: collision with root package name */
        public static final AccessibilityActionCompat f7297u = new AccessibilityActionCompat(65536, (CharSequence) null);

        /* renamed from: v  reason: collision with root package name */
        public static final AccessibilityActionCompat f7298v = new AccessibilityActionCompat(131072, l.class);

        /* renamed from: w  reason: collision with root package name */
        public static final AccessibilityActionCompat f7299w = new AccessibilityActionCompat(262144, (CharSequence) null);
        public static final AccessibilityActionCompat x = new AccessibilityActionCompat(524288, (CharSequence) null);

        /* renamed from: y  reason: collision with root package name */
        public static final AccessibilityActionCompat f7300y = new AccessibilityActionCompat(1048576, (CharSequence) null);

        /* renamed from: z  reason: collision with root package name */
        public static final AccessibilityActionCompat f7301z = new AccessibilityActionCompat(2097152, m.class);

        /* renamed from: a  reason: collision with root package name */
        public final Object f7302a;

        /* renamed from: b  reason: collision with root package name */
        public final int f7303b;

        /* renamed from: c  reason: collision with root package name */
        public final Class f7304c;

        /* renamed from: d  reason: collision with root package name */
        protected final AccessibilityViewCommand f7305d;

        static {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction2;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction3;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction4;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction5;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction6;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction7;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction8;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction9;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction10;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction11;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction12;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction13;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction14;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction15;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction16;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction17;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction18;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction19;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction20;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction21;
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction22 = null;
            Class<g> cls = g.class;
            f7289m = new AccessibilityActionCompat(256, (Class) cls);
            f7290n = new AccessibilityActionCompat(512, (Class) cls);
            Class<h> cls2 = h.class;
            f7291o = new AccessibilityActionCompat(1024, (Class) cls2);
            f7292p = new AccessibilityActionCompat(2048, (Class) cls2);
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 23) {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN;
            } else {
                accessibilityAction = null;
            }
            f7262A = new AccessibilityActionCompat(accessibilityAction, 16908342, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 23) {
                accessibilityAction2 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION;
            } else {
                accessibilityAction2 = null;
            }
            f7263B = new AccessibilityActionCompat(accessibilityAction2, 16908343, (CharSequence) null, (AccessibilityViewCommand) null, j.class);
            if (i6 >= 23) {
                accessibilityAction3 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP;
            } else {
                accessibilityAction3 = null;
            }
            f7264C = new AccessibilityActionCompat(accessibilityAction3, 16908344, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 23) {
                accessibilityAction4 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT;
            } else {
                accessibilityAction4 = null;
            }
            f7265D = new AccessibilityActionCompat(accessibilityAction4, 16908345, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 23) {
                accessibilityAction5 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN;
            } else {
                accessibilityAction5 = null;
            }
            f7266E = new AccessibilityActionCompat(accessibilityAction5, 16908346, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 23) {
                accessibilityAction6 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT;
            } else {
                accessibilityAction6 = null;
            }
            f7267F = new AccessibilityActionCompat(accessibilityAction6, 16908347, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 29) {
                accessibilityAction7 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP;
            } else {
                accessibilityAction7 = null;
            }
            f7268G = new AccessibilityActionCompat(accessibilityAction7, 16908358, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 29) {
                accessibilityAction8 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN;
            } else {
                accessibilityAction8 = null;
            }
            f7269H = new AccessibilityActionCompat(accessibilityAction8, 16908359, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 29) {
                accessibilityAction9 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT;
            } else {
                accessibilityAction9 = null;
            }
            f7270I = new AccessibilityActionCompat(accessibilityAction9, 16908360, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 29) {
                accessibilityAction10 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT;
            } else {
                accessibilityAction10 = null;
            }
            f7271J = new AccessibilityActionCompat(accessibilityAction10, 16908361, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 23) {
                accessibilityAction11 = AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK;
            } else {
                accessibilityAction11 = null;
            }
            f7272K = new AccessibilityActionCompat(accessibilityAction11, 16908348, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 24) {
                accessibilityAction12 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS;
            } else {
                accessibilityAction12 = null;
            }
            f7273L = new AccessibilityActionCompat(accessibilityAction12, 16908349, (CharSequence) null, (AccessibilityViewCommand) null, k.class);
            if (i6 >= 26) {
                accessibilityAction13 = AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW;
            } else {
                accessibilityAction13 = null;
            }
            f7274M = new AccessibilityActionCompat(accessibilityAction13, 16908354, (CharSequence) null, (AccessibilityViewCommand) null, i.class);
            if (i6 >= 28) {
                accessibilityAction14 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP;
            } else {
                accessibilityAction14 = null;
            }
            f7275N = new AccessibilityActionCompat(accessibilityAction14, 16908356, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 28) {
                accessibilityAction15 = AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP;
            } else {
                accessibilityAction15 = null;
            }
            f7276O = new AccessibilityActionCompat(accessibilityAction15, 16908357, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 30) {
                accessibilityAction16 = AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD;
            } else {
                accessibilityAction16 = null;
            }
            f7277P = new AccessibilityActionCompat(accessibilityAction16, 16908362, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 30) {
                accessibilityAction17 = AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER;
            } else {
                accessibilityAction17 = null;
            }
            Q = new AccessibilityActionCompat(accessibilityAction17, 16908372, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 32) {
                accessibilityAction18 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START;
            } else {
                accessibilityAction18 = null;
            }
            f7278R = new AccessibilityActionCompat(accessibilityAction18, 16908373, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 32) {
                accessibilityAction19 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP;
            } else {
                accessibilityAction19 = null;
            }
            f7279S = new AccessibilityActionCompat(accessibilityAction19, 16908374, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 32) {
                accessibilityAction20 = AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL;
            } else {
                accessibilityAction20 = null;
            }
            f7280T = new AccessibilityActionCompat(accessibilityAction20, 16908375, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 33) {
                accessibilityAction21 = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
            } else {
                accessibilityAction21 = null;
            }
            f7281U = new AccessibilityActionCompat(accessibilityAction21, 16908376, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
            if (i6 >= 34) {
                accessibilityAction22 = C0212w.a();
            }
            new AccessibilityActionCompat(accessibilityAction22, 16908382, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null);
        }

        public AccessibilityActionCompat(int i6, CharSequence charSequence) {
            this((Object) null, i6, charSequence, (AccessibilityViewCommand) null, (Class) null);
        }

        public AccessibilityActionCompat a(CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
            return new AccessibilityActionCompat((Object) null, this.f7303b, charSequence, accessibilityViewCommand, this.f7304c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f7302a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f7302a).getLabel();
        }

        public boolean d(View view, Bundle bundle) {
            if (this.f7305d == null) {
                return false;
            }
            Class cls = this.f7304c;
            if (cls != null) {
                try {
                    if (cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]) == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                } catch (Exception unused) {
                }
            }
            return this.f7305d.a(view);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof AccessibilityActionCompat)) {
                return false;
            }
            Object obj2 = ((AccessibilityActionCompat) obj).f7302a;
            Object obj3 = this.f7302a;
            if (obj3 == null) {
                if (obj2 != null) {
                    return false;
                }
                return true;
            } else if (!obj3.equals(obj2)) {
                return false;
            } else {
                return true;
            }
        }

        public int hashCode() {
            Object obj = this.f7302a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AccessibilityActionCompat: ");
            String h5 = AccessibilityNodeInfoCompat.h(this.f7303b);
            if (h5.equals("ACTION_UNKNOWN") && c() != null) {
                h5 = c().toString();
            }
            sb.append(h5);
            return sb.toString();
        }

        public AccessibilityActionCompat(int i6, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand) {
            this((Object) null, i6, charSequence, accessibilityViewCommand, (Class) null);
        }

        public AccessibilityActionCompat(int i6, Class cls) {
            this((Object) null, i6, (CharSequence) null, (AccessibilityViewCommand) null, cls);
        }

        public AccessibilityActionCompat(Object obj, int i6, CharSequence charSequence, AccessibilityViewCommand accessibilityViewCommand, Class cls) {
            this.f7303b = i6;
            this.f7305d = accessibilityViewCommand;
            if (obj == null) {
                this.f7302a = new AccessibilityNodeInfo.AccessibilityAction(i6, charSequence);
            } else {
                this.f7302a = obj;
            }
            this.f7304c = cls;
        }
    }

    public static class CollectionInfoCompat {

        /* renamed from: a  reason: collision with root package name */
        public final AccessibilityNodeInfo.CollectionInfo f7306a;

        public CollectionInfoCompat(AccessibilityNodeInfo.CollectionInfo collectionInfo) {
            this.f7306a = collectionInfo;
        }

        public static CollectionInfoCompat a(int i6, int i9, boolean z9) {
            return new CollectionInfoCompat(AccessibilityNodeInfo.CollectionInfo.obtain(i6, i9, z9));
        }

        public static CollectionInfoCompat b(int i6, int i9, boolean z9, int i10) {
            return new CollectionInfoCompat(AccessibilityNodeInfo.CollectionInfo.obtain(i6, i9, z9, i10));
        }
    }

    public static class CollectionItemInfoCompat {

        /* renamed from: a  reason: collision with root package name */
        public final AccessibilityNodeInfo.CollectionItemInfo f7307a;

        public CollectionItemInfoCompat(AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo) {
            this.f7307a = collectionItemInfo;
        }

        public static CollectionItemInfoCompat a(int i6, int i9, int i10, int i11, boolean z9, boolean z10) {
            return new CollectionItemInfoCompat(AccessibilityNodeInfo.CollectionItemInfo.obtain(i6, i9, i10, i11, z9, z10));
        }
    }

    public static class RangeInfoCompat {
    }

    public static final class TouchDelegateInfoCompat {
    }

    public AccessibilityNodeInfoCompat(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f7259a = accessibilityNodeInfo;
    }

    public static AccessibilityNodeInfoCompat F0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new AccessibilityNodeInfoCompat(accessibilityNodeInfo);
    }

    public static AccessibilityNodeInfoCompat P() {
        return F0(AccessibilityNodeInfo.obtain());
    }

    public static AccessibilityNodeInfoCompat Q(View view) {
        return F0(AccessibilityNodeInfo.obtain(view));
    }

    public static AccessibilityNodeInfoCompat R(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        return F0(AccessibilityNodeInfo.obtain(accessibilityNodeInfoCompat.f7259a));
    }

    public static String h(int i6) {
        if (i6 == 1) {
            return "ACTION_FOCUS";
        }
        if (i6 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i6) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case 16908354:
                return "ACTION_MOVE_WINDOW";
            case 16908382:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i6) {
                    case 16908342:
                        return "ACTION_SHOW_ON_SCREEN";
                    case 16908343:
                        return "ACTION_SCROLL_TO_POSITION";
                    case 16908344:
                        return "ACTION_SCROLL_UP";
                    case 16908345:
                        return "ACTION_SCROLL_LEFT";
                    case 16908346:
                        return "ACTION_SCROLL_DOWN";
                    case 16908347:
                        return "ACTION_SCROLL_RIGHT";
                    case 16908348:
                        return "ACTION_CONTEXT_CLICK";
                    case 16908349:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i6) {
                            case 16908356:
                                return "ACTION_SHOW_TOOLTIP";
                            case 16908357:
                                return "ACTION_HIDE_TOOLTIP";
                            case 16908358:
                                return "ACTION_PAGE_UP";
                            case 16908359:
                                return "ACTION_PAGE_DOWN";
                            case 16908360:
                                return "ACTION_PAGE_LEFT";
                            case 16908361:
                                return "ACTION_PAGE_RIGHT";
                            case 16908362:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i6) {
                                    case 16908372:
                                        return "ACTION_IME_ENTER";
                                    case 16908373:
                                        return "ACTION_DRAG_START";
                                    case 16908374:
                                        return "ACTION_DRAG_DROP";
                                    case 16908375:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    public static ClickableSpan[] o(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    public boolean A() {
        return this.f7259a.isCheckable();
    }

    public void A0(CharSequence charSequence) {
        int i6 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f7259a;
        if (i6 >= 30) {
            b.f(accessibilityNodeInfo, charSequence);
        } else {
            accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public boolean B() {
        return this.f7259a.isChecked();
    }

    public void B0(CharSequence charSequence) {
        this.f7259a.setText(charSequence);
    }

    public boolean C() {
        return this.f7259a.isClickable();
    }

    public void C0(View view) {
        if (Build.VERSION.SDK_INT >= 22) {
            this.f7259a.setTraversalAfter(view);
        }
    }

    public boolean D() {
        if (Build.VERSION.SDK_INT >= 23) {
            return this.f7259a.isContextClickable();
        }
        return false;
    }

    public void D0(boolean z9) {
        this.f7259a.setVisibleToUser(z9);
    }

    public boolean E() {
        return this.f7259a.isEnabled();
    }

    public AccessibilityNodeInfo E0() {
        return this.f7259a;
    }

    public boolean F() {
        return this.f7259a.isFocusable();
    }

    public boolean G() {
        return this.f7259a.isFocused();
    }

    public boolean H() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f7259a.isImportantForAccessibility();
        }
        return true;
    }

    public boolean I() {
        return this.f7259a.isLongClickable();
    }

    public boolean J() {
        return this.f7259a.isPassword();
    }

    public boolean K() {
        return this.f7259a.isScrollable();
    }

    public boolean L() {
        return this.f7259a.isSelected();
    }

    public boolean M() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f7259a.isShowingHintText();
        }
        return j(4);
    }

    public boolean N() {
        if (Build.VERSION.SDK_INT >= 33) {
            return a.b(this.f7259a);
        }
        return j(8388608);
    }

    public boolean O() {
        return this.f7259a.isVisibleToUser();
    }

    public boolean S(int i6, Bundle bundle) {
        return this.f7259a.performAction(i6, bundle);
    }

    @Deprecated
    public void T() {
    }

    public boolean U(AccessibilityActionCompat accessibilityActionCompat) {
        return this.f7259a.removeAction((AccessibilityNodeInfo.AccessibilityAction) accessibilityActionCompat.f7302a);
    }

    public void V(boolean z9) {
        this.f7259a.setAccessibilityFocused(z9);
    }

    public final void W(int i6, boolean z9) {
        Bundle r7 = r();
        if (r7 != null) {
            int i9 = r7.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i6);
            if (!z9) {
                i6 = 0;
            }
            r7.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i6 | i9);
        }
    }

    @Deprecated
    public void X(Rect rect) {
        this.f7259a.setBoundsInParent(rect);
    }

    public void Y(Rect rect) {
        this.f7259a.setBoundsInScreen(rect);
    }

    public void Z(boolean z9) {
        this.f7259a.setCheckable(z9);
    }

    public void a(int i6) {
        this.f7259a.addAction(i6);
    }

    public void a0(boolean z9) {
        this.f7259a.setChecked(z9);
    }

    public void b(AccessibilityActionCompat accessibilityActionCompat) {
        this.f7259a.addAction((AccessibilityNodeInfo.AccessibilityAction) accessibilityActionCompat.f7302a);
    }

    public void b0(CharSequence charSequence) {
        this.f7259a.setClassName(charSequence);
    }

    public void c(View view) {
        this.f7259a.addChild(view);
    }

    public void c0(boolean z9) {
        this.f7259a.setClickable(z9);
    }

    public void d(View view, int i6) {
        this.f7259a.addChild(view, i6);
    }

    public void d0(Object obj) {
        AccessibilityNodeInfo.CollectionInfo collectionInfo;
        if (obj == null) {
            collectionInfo = null;
        } else {
            collectionInfo = ((CollectionInfoCompat) obj).f7306a;
        }
        this.f7259a.setCollectionInfo(collectionInfo);
    }

    public void e(CharSequence charSequence, View view) {
        int i6;
        if (Build.VERSION.SDK_INT < 26) {
            AccessibilityNodeInfo accessibilityNodeInfo = this.f7259a;
            accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            accessibilityNodeInfo.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
            SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
            if (sparseArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i9 = 0; i9 < sparseArray.size(); i9++) {
                    if (((WeakReference) sparseArray.valueAt(i9)).get() == null) {
                        arrayList.add(Integer.valueOf(i9));
                    }
                }
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    sparseArray.remove(((Integer) arrayList.get(i10)).intValue());
                }
            }
            ClickableSpan[] o5 = o(charSequence);
            if (o5 != null && o5.length > 0) {
                r().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", R.id.accessibility_action_clickable_span);
                SparseArray sparseArray2 = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    view.setTag(R.id.tag_accessibility_clickable_spans, sparseArray2);
                }
                for (int i11 = 0; i11 < o5.length; i11++) {
                    ClickableSpan clickableSpan = o5[i11];
                    int i12 = 0;
                    while (true) {
                        if (i12 >= sparseArray2.size()) {
                            i6 = f7258d;
                            f7258d = i6 + 1;
                            break;
                        } else if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray2.valueAt(i12)).get())) {
                            i6 = sparseArray2.keyAt(i12);
                            break;
                        } else {
                            i12++;
                        }
                    }
                    sparseArray2.put(i6, new WeakReference(o5[i11]));
                    ClickableSpan clickableSpan2 = o5[i11];
                    Spanned spanned = (Spanned) charSequence;
                    f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan2)));
                    f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan2)));
                    f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan2)));
                    f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i6));
                }
            }
        }
    }

    public void e0(Object obj) {
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo;
        if (obj == null) {
            collectionItemInfo = null;
        } else {
            collectionItemInfo = ((CollectionItemInfoCompat) obj).f7307a;
        }
        this.f7259a.setCollectionItemInfo(collectionItemInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AccessibilityNodeInfoCompat)) {
            return false;
        }
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = (AccessibilityNodeInfoCompat) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = accessibilityNodeInfoCompat.f7259a;
        AccessibilityNodeInfo accessibilityNodeInfo2 = this.f7259a;
        if (accessibilityNodeInfo2 == null) {
            if (accessibilityNodeInfo != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo2.equals(accessibilityNodeInfo)) {
            return false;
        }
        if (this.f7261c == accessibilityNodeInfoCompat.f7261c && this.f7260b == accessibilityNodeInfoCompat.f7260b) {
            return true;
        }
        return false;
    }

    public final ArrayList f(String str) {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f7259a;
        ArrayList<Integer> integerArrayList = accessibilityNodeInfo.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList arrayList = new ArrayList();
        accessibilityNodeInfo.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    public void f0(CharSequence charSequence) {
        this.f7259a.setContentDescription(charSequence);
    }

    public List<AccessibilityActionCompat> g() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f7259a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add(new AccessibilityActionCompat(actionList.get(i6), 0, (CharSequence) null, (AccessibilityViewCommand) null, (Class) null));
        }
        return arrayList;
    }

    public void g0(boolean z9) {
        this.f7259a.setDismissable(z9);
    }

    public void h0(boolean z9) {
        this.f7259a.setEnabled(z9);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f7259a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    @Deprecated
    public int i() {
        return this.f7259a.getActions();
    }

    public void i0(CharSequence charSequence) {
        this.f7259a.setError(charSequence);
    }

    public final boolean j(int i6) {
        Bundle r7 = r();
        if (r7 != null && (r7.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i6) == i6) {
            return true;
        }
        return false;
    }

    public void j0(boolean z9) {
        this.f7259a.setFocusable(z9);
    }

    @Deprecated
    public void k(Rect rect) {
        this.f7259a.getBoundsInParent(rect);
    }

    public void k0(boolean z9) {
        this.f7259a.setFocused(z9);
    }

    public void l(Rect rect) {
        this.f7259a.getBoundsInScreen(rect);
    }

    public void l0(boolean z9) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f7259a.setHeading(z9);
        } else {
            W(2, z9);
        }
    }

    public int m() {
        return this.f7259a.getChildCount();
    }

    public void m0(CharSequence charSequence) {
        int i6 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f7259a;
        if (i6 >= 26) {
            accessibilityNodeInfo.setHintText(charSequence);
        } else {
            accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY", charSequence);
        }
    }

    public CharSequence n() {
        return this.f7259a.getClassName();
    }

    public void n0(View view) {
        this.f7259a.setLabelFor(view);
    }

    public void o0(int i6) {
        this.f7259a.setMaxTextLength(i6);
    }

    public CharSequence p() {
        return this.f7259a.getContentDescription();
    }

    public void p0(CharSequence charSequence) {
        this.f7259a.setPackageName(charSequence);
    }

    public CharSequence q() {
        return this.f7259a.getError();
    }

    public void q0(CharSequence charSequence) {
        int i6 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f7259a;
        if (i6 >= 28) {
            accessibilityNodeInfo.setPaneTitle(charSequence);
        } else {
            accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public Bundle r() {
        return this.f7259a.getExtras();
    }

    public void r0(View view) {
        this.f7260b = -1;
        this.f7259a.setParent(view);
    }

    public int s() {
        return this.f7259a.getMaxTextLength();
    }

    public void s0(View view, int i6) {
        this.f7260b = i6;
        this.f7259a.setParent(view, i6);
    }

    public CharSequence t() {
        return this.f7259a.getPackageName();
    }

    public void t0(CharSequence charSequence) {
        this.f7259a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public String toString() {
        CharSequence charSequence;
        boolean z9;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        k(rect);
        sb.append("; boundsInParent: " + rect);
        l(rect);
        sb.append("; boundsInScreen: " + rect);
        int i6 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f7259a;
        if (i6 >= 34) {
            C0212w.c(accessibilityNodeInfo, rect);
        } else {
            Rect rect2 = (Rect) accessibilityNodeInfo.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
            if (rect2 != null) {
                rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
            }
        }
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(t());
        sb.append("; className: ");
        sb.append(n());
        sb.append("; text: ");
        sb.append(v());
        sb.append("; error: ");
        sb.append(q());
        sb.append("; maxTextLength: ");
        sb.append(s());
        sb.append("; stateDescription: ");
        sb.append(u());
        sb.append("; contentDescription: ");
        sb.append(p());
        sb.append("; tooltipText: ");
        sb.append(w());
        sb.append("; viewIdResName: ");
        sb.append(y());
        sb.append("; uniqueId: ");
        sb.append(x());
        sb.append("; checkable: ");
        sb.append(A());
        sb.append("; checked: ");
        sb.append(B());
        sb.append("; fieldRequired: ");
        sb.append(accessibilityNodeInfo.getExtras().getBoolean("androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY"));
        sb.append("; focusable: ");
        sb.append(F());
        sb.append("; focused: ");
        sb.append(G());
        sb.append("; selected: ");
        sb.append(L());
        sb.append("; clickable: ");
        sb.append(C());
        sb.append("; longClickable: ");
        sb.append(I());
        sb.append("; contextClickable: ");
        sb.append(D());
        sb.append("; enabled: ");
        sb.append(E());
        sb.append("; password: ");
        sb.append(J());
        sb.append("; scrollable: " + K());
        sb.append("; containerTitle: ");
        if (i6 >= 34) {
            charSequence = C0212w.d(accessibilityNodeInfo);
        } else {
            charSequence = accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
        }
        sb.append(charSequence);
        sb.append("; granularScrollingSupported: ");
        sb.append(j(67108864));
        sb.append("; importantForAccessibility: ");
        sb.append(H());
        sb.append("; visible: ");
        sb.append(O());
        sb.append("; isTextSelectable: ");
        sb.append(N());
        sb.append("; accessibilityDataSensitive: ");
        if (i6 >= 34) {
            z9 = C0212w.i(accessibilityNodeInfo);
        } else {
            z9 = j(64);
        }
        sb.append(z9);
        sb.append("; [");
        List<AccessibilityActionCompat> g5 = g();
        for (int i9 = 0; i9 < g5.size(); i9++) {
            AccessibilityActionCompat accessibilityActionCompat = g5.get(i9);
            String h5 = h(accessibilityActionCompat.b());
            if (h5.equals("ACTION_UNKNOWN") && accessibilityActionCompat.c() != null) {
                h5 = accessibilityActionCompat.c().toString();
            }
            sb.append(h5);
            if (i9 != g5.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public CharSequence u() {
        int i6 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f7259a;
        if (i6 >= 30) {
            return b.b(accessibilityNodeInfo);
        }
        return accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public void u0(boolean z9) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f7259a.setScreenReaderFocusable(z9);
        } else {
            W(1, z9);
        }
    }

    public CharSequence v() {
        boolean isEmpty = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
        AccessibilityNodeInfo accessibilityNodeInfo = this.f7259a;
        if (isEmpty) {
            return accessibilityNodeInfo.getText();
        }
        ArrayList f9 = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        ArrayList f10 = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        ArrayList f11 = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        ArrayList f12 = f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(accessibilityNodeInfo.getText(), 0, accessibilityNodeInfo.getText().length()));
        for (int i6 = 0; i6 < f9.size(); i6++) {
            spannableString.setSpan(new a(((Integer) f12.get(i6)).intValue(), this, r().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) f9.get(i6)).intValue(), ((Integer) f10.get(i6)).intValue(), ((Integer) f11.get(i6)).intValue());
        }
        return spannableString;
    }

    public void v0(boolean z9) {
        this.f7259a.setScrollable(z9);
    }

    public CharSequence w() {
        int i6 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f7259a;
        if (i6 >= 28) {
            return accessibilityNodeInfo.getTooltipText();
        }
        return accessibilityNodeInfo.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    public void w0(boolean z9) {
        this.f7259a.setSelected(z9);
    }

    public String x() {
        int i6 = Build.VERSION.SDK_INT;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f7259a;
        if (i6 >= 33) {
            return a.a(accessibilityNodeInfo);
        }
        return accessibilityNodeInfo.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void x0(boolean z9) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f7259a.setShowingHintText(z9);
        } else {
            W(4, z9);
        }
    }

    public String y() {
        return this.f7259a.getViewIdResourceName();
    }

    public void y0(View view) {
        this.f7261c = -1;
        this.f7259a.setSource(view);
    }

    public boolean z() {
        return this.f7259a.isAccessibilityFocused();
    }

    public void z0(View view, int i6) {
        this.f7261c = i6;
        this.f7259a.setSource(view, i6);
    }
}
