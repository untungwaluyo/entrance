package com.microsoft.clarity.a;

import H7.r;
import V7.a;
import android.view.View;
import com.microsoft.clarity.i.t;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class E extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f14625a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public E(View view) {
        super(0);
        this.f14625a = view;
    }

    public final Object invoke() {
        r rVar;
        Object obj = G.f14640o;
        View view = this.f14625a;
        synchronized (obj) {
            try {
                t tVar = G.f14627a;
                if (tVar != null) {
                    tVar.b(view);
                } else {
                    ArrayList arrayList = G.f14631e;
                    if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (k.a(((WeakReference) it.next()).get(), view)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                    G.f14631e.add(new WeakReference(view));
                }
                rVar = r.f2055a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return rVar;
    }
}
