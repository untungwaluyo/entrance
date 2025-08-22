package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import u.C1749d;
import u.e;
import u.i;

public abstract class P1 {

    /* renamed from: a  reason: collision with root package name */
    public static final e f13314a = new i(0);

    public static synchronized void a() {
        synchronized (P1.class) {
            e eVar = f13314a;
            Iterator it = ((C1749d) eVar.values()).iterator();
            if (!it.hasNext()) {
                eVar.clear();
            } else {
                ((P1) it.next()).getClass();
                throw null;
            }
        }
    }
}
