package x3;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import i.C1096w;

/* renamed from: x3.b  reason: case insensitive filesystem */
public final class C1838b {

    /* renamed from: a  reason: collision with root package name */
    public final C1096w f24082a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FloatingActionButton f24083b;

    public C1838b(FloatingActionButton floatingActionButton, C1096w wVar) {
        this.f24083b = floatingActionButton;
        this.f24082a = wVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1838b) || !((C1838b) obj).f24082a.equals(this.f24082a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f24082a.hashCode();
    }
}
