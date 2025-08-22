package H0;

import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import z.e;

public abstract class o0 {

    /* renamed from: t  reason: collision with root package name */
    public static final List f1736t = Collections.emptyList();

    /* renamed from: a  reason: collision with root package name */
    public final View f1737a;

    /* renamed from: b  reason: collision with root package name */
    public WeakReference f1738b;

    /* renamed from: c  reason: collision with root package name */
    public int f1739c = -1;

    /* renamed from: d  reason: collision with root package name */
    public int f1740d = -1;

    /* renamed from: e  reason: collision with root package name */
    public long f1741e = -1;

    /* renamed from: f  reason: collision with root package name */
    public int f1742f = -1;

    /* renamed from: g  reason: collision with root package name */
    public int f1743g = -1;

    /* renamed from: h  reason: collision with root package name */
    public o0 f1744h = null;

    /* renamed from: i  reason: collision with root package name */
    public o0 f1745i = null;
    public int j;

    /* renamed from: k  reason: collision with root package name */
    public ArrayList f1746k = null;

    /* renamed from: l  reason: collision with root package name */
    public List f1747l = null;

    /* renamed from: m  reason: collision with root package name */
    public int f1748m = 0;

    /* renamed from: n  reason: collision with root package name */
    public e0 f1749n = null;

    /* renamed from: o  reason: collision with root package name */
    public boolean f1750o = false;

    /* renamed from: p  reason: collision with root package name */
    public int f1751p = 0;

    /* renamed from: q  reason: collision with root package name */
    public int f1752q = -1;

    /* renamed from: r  reason: collision with root package name */
    public RecyclerView f1753r;

    /* renamed from: s  reason: collision with root package name */
    public O f1754s;

    public o0(View view) {
        if (view != null) {
            this.f1737a = view;
            return;
        }
        throw new IllegalArgumentException("itemView may not be null");
    }

    public final void a(int i6) {
        this.j = i6 | this.j;
    }

    public final int b() {
        int i6 = this.f1743g;
        if (i6 == -1) {
            return this.f1739c;
        }
        return i6;
    }

    public final List c() {
        ArrayList arrayList;
        int i6 = this.j & 1024;
        List list = f1736t;
        if (i6 != 0 || (arrayList = this.f1746k) == null || arrayList.size() == 0) {
            return list;
        }
        return this.f1747l;
    }

    public final boolean d(int i6) {
        if ((i6 & this.j) != 0) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        View view = this.f1737a;
        if (view.getParent() == null || view.getParent() == this.f1753r) {
            return false;
        }
        return true;
    }

    public final boolean f() {
        if ((this.j & 1) != 0) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        if ((this.j & 4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean h() {
        if ((this.j & 16) != 0 || ViewCompat.F(this.f1737a)) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        if ((this.j & 8) != 0) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        if (this.f1749n != null) {
            return true;
        }
        return false;
    }

    public final boolean k() {
        if ((this.j & 256) != 0) {
            return true;
        }
        return false;
    }

    public final boolean l() {
        if ((this.j & 2) != 0) {
            return true;
        }
        return false;
    }

    public final void m(int i6, boolean z9) {
        if (this.f1740d == -1) {
            this.f1740d = this.f1739c;
        }
        if (this.f1743g == -1) {
            this.f1743g = this.f1739c;
        }
        if (z9) {
            this.f1743g += i6;
        }
        this.f1739c += i6;
        View view = this.f1737a;
        if (view.getLayoutParams() != null) {
            ((Z) view.getLayoutParams()).f1613c = true;
        }
    }

    public final void n() {
        if (!RecyclerView.f7710O0 || !k()) {
            this.j = 0;
            this.f1739c = -1;
            this.f1740d = -1;
            this.f1741e = -1;
            this.f1743g = -1;
            this.f1748m = 0;
            this.f1744h = null;
            this.f1745i = null;
            ArrayList arrayList = this.f1746k;
            if (arrayList != null) {
                arrayList.clear();
            }
            this.j &= -1025;
            this.f1751p = 0;
            this.f1752q = -1;
            RecyclerView.l(this);
            return;
        }
        throw new IllegalStateException("Attempting to reset temp-detached ViewHolder: " + this + ". ViewHolders should be fully detached before resetting.");
    }

    public final void o(boolean z9) {
        int i6;
        int i9 = this.f1748m;
        if (z9) {
            i6 = i9 - 1;
        } else {
            i6 = i9 + 1;
        }
        this.f1748m = i6;
        if (i6 < 0) {
            this.f1748m = 0;
            if (!RecyclerView.f7710O0) {
                toString();
            } else {
                throw new RuntimeException("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            }
        } else if (!z9 && i6 == 1) {
            this.j |= 16;
        } else if (z9 && i6 == 0) {
            this.j &= -17;
        }
        if (RecyclerView.f7711P0) {
            toString();
        }
    }

    public final boolean p() {
        if ((this.j & 128) != 0) {
            return true;
        }
        return false;
    }

    public final boolean q() {
        if ((this.j & 32) != 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String str;
        String str2;
        if (getClass().isAnonymousClass()) {
            str = "ViewHolder";
        } else {
            str = getClass().getSimpleName();
        }
        StringBuilder c9 = e.c(str, "{");
        c9.append(Integer.toHexString(hashCode()));
        c9.append(" position=");
        c9.append(this.f1739c);
        c9.append(" id=");
        c9.append(this.f1741e);
        c9.append(", oldPos=");
        c9.append(this.f1740d);
        c9.append(", pLpos:");
        c9.append(this.f1743g);
        StringBuilder sb = new StringBuilder(c9.toString());
        if (j()) {
            sb.append(" scrap ");
            if (this.f1750o) {
                str2 = "[changeScrap]";
            } else {
                str2 = "[attachedScrap]";
            }
            sb.append(str2);
        }
        if (g()) {
            sb.append(" invalid");
        }
        if (!f()) {
            sb.append(" unbound");
        }
        if ((this.j & 2) != 0) {
            sb.append(" update");
        }
        if (i()) {
            sb.append(" removed");
        }
        if (p()) {
            sb.append(" ignored");
        }
        if (k()) {
            sb.append(" tmpDetached");
        }
        if (!h()) {
            sb.append(" not recyclable(" + this.f1748m + ")");
        }
        if ((this.j & 512) != 0 || g()) {
            sb.append(" undefined adapter position");
        }
        if (this.f1737a.getParent() == null) {
            sb.append(" no parent");
        }
        sb.append("}");
        return sb.toString();
    }
}
