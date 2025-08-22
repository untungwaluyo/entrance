package h6;

import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.c;
import kotlin.jvm.internal.k;
import n3.f;
import w5.C1829b;
import w5.C1830c;

/* renamed from: h6.m  reason: case insensitive filesystem */
public class C1058m extends f implements C1830c {

    /* renamed from: A0  reason: collision with root package name */
    public com.bumptech.glide.f f17136A0;

    public final void A(FragmentActivity fragmentActivity) {
        k.f(fragmentActivity, "context");
        c.h(this);
        super.A(fragmentActivity);
    }

    public final C1829b b() {
        com.bumptech.glide.f fVar = this.f17136A0;
        if (fVar != null) {
            return fVar;
        }
        k.m("mChildFragmentInjector");
        throw null;
    }
}
