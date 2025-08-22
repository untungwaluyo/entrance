package androidx.core.view.accessibility;

import N.b;
import R.f;
import R.i;
import V.C0212w;
import android.graphics.Rect;
import android.os.Build;
import android.view.accessibility.AccessibilityWindowInfo;

public class AccessibilityWindowInfoCompat {

    /* renamed from: a  reason: collision with root package name */
    public final AccessibilityWindowInfo f7309a;

    public AccessibilityWindowInfoCompat() {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f7309a = b.c();
        } else {
            this.f7309a = null;
        }
    }

    public void a(Rect rect) {
        this.f7309a.getBoundsInScreen(rect);
    }

    public int b() {
        return this.f7309a.getChildCount();
    }

    public int c() {
        return this.f7309a.getId();
    }

    public int d() {
        return this.f7309a.getLayer();
    }

    public AccessibilityWindowInfoCompat e() {
        AccessibilityWindowInfo parent = this.f7309a.getParent();
        if (parent != null) {
            return new AccessibilityWindowInfoCompat(parent);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AccessibilityWindowInfoCompat)) {
            return false;
        }
        AccessibilityWindowInfo accessibilityWindowInfo = ((AccessibilityWindowInfoCompat) obj).f7309a;
        AccessibilityWindowInfo accessibilityWindowInfo2 = this.f7309a;
        if (accessibilityWindowInfo2 != null) {
            return accessibilityWindowInfo2.equals(accessibilityWindowInfo);
        }
        if (accessibilityWindowInfo == null) {
            return true;
        }
        return false;
    }

    public int f() {
        return this.f7309a.getType();
    }

    public boolean g() {
        return this.f7309a.isActive();
    }

    public boolean h() {
        return this.f7309a.isFocused();
    }

    public int hashCode() {
        AccessibilityWindowInfo accessibilityWindowInfo = this.f7309a;
        if (accessibilityWindowInfo == null) {
            return 0;
        }
        return accessibilityWindowInfo.hashCode();
    }

    public String toString() {
        String str;
        boolean z9;
        long j;
        f fVar;
        StringBuilder sb = new StringBuilder("AccessibilityWindowInfo[id=");
        Rect rect = new Rect();
        a(rect);
        sb.append(c());
        sb.append(", type=");
        int f9 = f();
        boolean z10 = true;
        if (f9 == 1) {
            str = "TYPE_APPLICATION";
        } else if (f9 == 2) {
            str = "TYPE_INPUT_METHOD";
        } else if (f9 == 3) {
            str = "TYPE_SYSTEM";
        } else if (f9 != 4) {
            str = "<UNKNOWN>";
        } else {
            str = "TYPE_ACCESSIBILITY_OVERLAY";
        }
        sb.append(str);
        sb.append(", layer=");
        sb.append(d());
        sb.append(", bounds=");
        sb.append(rect);
        sb.append(", focused=");
        sb.append(h());
        sb.append(", active=");
        sb.append(g());
        sb.append(", hasParent=");
        if (e() != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        sb.append(z9);
        sb.append(", hasChildren=");
        if (b() <= 0) {
            z10 = false;
        }
        sb.append(z10);
        sb.append(", transitionTime=");
        int i6 = Build.VERSION.SDK_INT;
        AccessibilityWindowInfo accessibilityWindowInfo = this.f7309a;
        if (i6 >= 34) {
            j = C0212w.h(accessibilityWindowInfo);
        } else {
            j = 0;
        }
        sb.append(j);
        sb.append(", locales=");
        if (i6 >= 34) {
            fVar = new f(new i(C0212w.e(accessibilityWindowInfo)));
        } else {
            fVar = f.f5011b;
        }
        sb.append(fVar);
        sb.append(']');
        return sb.toString();
    }

    public AccessibilityWindowInfoCompat(AccessibilityWindowInfo accessibilityWindowInfo) {
        this.f7309a = accessibilityWindowInfo;
    }
}
