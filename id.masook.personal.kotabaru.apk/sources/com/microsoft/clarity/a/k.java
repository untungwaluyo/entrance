package com.microsoft.clarity.a;

import H7.r;
import V7.a;
import android.view.View;
import com.microsoft.clarity.i.t;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.l;

public final class k extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f14669a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(View view) {
        super(0);
        this.f14669a = view;
    }

    public final Object invoke() {
        r rVar;
        Object obj = G.f14640o;
        View view = this.f14669a;
        synchronized (obj) {
            try {
                t tVar = G.f14627a;
                if (tVar != null) {
                    tVar.a(view);
                } else {
                    ArrayList arrayList = G.f14630d;
                    if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (kotlin.jvm.internal.k.a(((WeakReference) it.next()).get(), view)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    G.f14630d.add(new WeakReference(view));
                }
                rVar = r.f2055a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }
}
