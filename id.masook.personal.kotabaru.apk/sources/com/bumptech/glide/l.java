package com.bumptech.glide;

import W1.a;
import W1.u;
import Z1.c;
import d2.m;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public final class l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final u f9270a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ m f9271b;

    public l(m mVar, u uVar) {
        this.f9271b = mVar;
        this.f9270a = uVar;
    }

    public final void a(boolean z9) {
        if (z9) {
            synchronized (this.f9271b) {
                u uVar = this.f9270a;
                Iterator it = m.e((Set) uVar.f6192c).iterator();
                while (it.hasNext()) {
                    c cVar = (c) it.next();
                    if (!cVar.k() && !cVar.e()) {
                        cVar.clear();
                        if (!uVar.f6191b) {
                            cVar.j();
                        } else {
                            ((HashSet) uVar.f6193d).add(cVar);
                        }
                    }
                }
            }
        }
    }
}
