package com.facetec.sdk;

import com.facetec.sdk.by;
import com.facetec.sdk.ce;
import com.facetec.sdk.cu;
import com.facetec.sdk.dc;
import java.lang.ref.WeakReference;

public final /* synthetic */ class C implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9326a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f9327b;

    public /* synthetic */ C(Object obj, int i6) {
        this.f9326a = i6;
        this.f9327b = obj;
    }

    public final void run() {
        switch (this.f9326a) {
            case 0:
                ((ab) this.f9327b).j();
                return;
            case 1:
                ((bl) this.f9327b).e();
                return;
            case 2:
                ((br) this.f9327b).e();
                return;
            case 3:
                ((by.AnonymousClass3) this.f9327b).d();
                return;
            case 4:
                ((ce.AnonymousClass2) this.f9327b).b();
                return;
            case 5:
                ((ce.AnonymousClass3) this.f9327b).b();
                return;
            case 6:
                ch.e((WeakReference) this.f9327b);
                return;
            case 7:
                ((cu.AnonymousClass5) this.f9327b).a();
                return;
            case 8:
                ((cx) this.f9327b).b();
                return;
            case 9:
                ((dc.AnonymousClass3) this.f9327b).c();
                return;
            default:
                ((cz) this.f9327b).j();
                return;
        }
    }
}
