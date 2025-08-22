package com.google.android.gms.internal.measurement;

import C.c;
import I4.w;
import L8.h;
import O2.a;
import O3.b;
import V2.n;
import b3.C0366k0;
import b3.C0369l0;
import com.facebook.stetho.websocket.CloseCodes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class L1 extends C0552h {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f13274c = 0;

    /* renamed from: d  reason: collision with root package name */
    public final Object f13275d;

    public L1(c cVar) {
        super("internal.eventLogger");
        this.f13275d = cVar;
    }

    public final C0582n d(w wVar, List list) {
        HashMap hashMap;
        Object obj;
        String str;
        int i6;
        TreeMap treeMap;
        switch (this.f13274c) {
            case 0:
                a.o(this.f13546a, 3, list);
                String b9 = ((C0611t) wVar.f2684c).c(wVar, (C0582n) list.get(0)).b();
                C0611t tVar = (C0611t) wVar.f2684c;
                long v9 = (long) a.v(tVar.c(wVar, (C0582n) list.get(1)).c().doubleValue());
                C0582n c9 = tVar.c(wVar, (C0582n) list.get(2));
                if (c9 instanceof C0567k) {
                    hashMap = a.x((C0567k) c9);
                } else {
                    hashMap = new HashMap();
                }
                c cVar = (c) this.f13275d;
                cVar.getClass();
                HashMap hashMap2 = new HashMap();
                for (String str2 : hashMap.keySet()) {
                    HashMap hashMap3 = ((C0522b) cVar.f464c).f13419c;
                    if (hashMap3.containsKey(str2)) {
                        obj = hashMap3.get(str2);
                    } else {
                        obj = null;
                    }
                    hashMap2.put(str2, C0522b.b(obj, hashMap.get(str2), str2));
                }
                ((ArrayList) cVar.f463b).add(new C0522b(b9, v9, hashMap2));
                return C0582n.f13587f0;
            case 1:
                a.o("getValue", 2, list);
                C0582n c10 = ((C0611t) wVar.f2684c).c(wVar, (C0582n) list.get(0));
                C0582n c11 = ((C0611t) wVar.f2684c).c(wVar, (C0582n) list.get(1));
                String b10 = c10.b();
                n nVar = (n) this.f13275d;
                Map map = (Map) ((C0369l0) nVar.f5931c).f8635e.get((String) nVar.f5930b);
                if (map == null || !map.containsKey(b10)) {
                    str = null;
                } else {
                    str = (String) map.get(b10);
                }
                if (str != null) {
                    return new C0597q(str);
                }
                return c11;
            case 2:
                return C0582n.f13587f0;
            case 3:
                try {
                    return b.t(((C0366k0) this.f13275d).call());
                } catch (Exception unused) {
                    return C0582n.f13587f0;
                }
            default:
                a.o(this.f13546a, 3, list);
                ((C0611t) wVar.f2684c).c(wVar, (C0582n) list.get(0)).b();
                C0611t tVar2 = (C0611t) wVar.f2684c;
                C0582n c12 = tVar2.c(wVar, (C0582n) list.get(1));
                if (c12 instanceof C0577m) {
                    C0582n c13 = tVar2.c(wVar, (C0582n) list.get(2));
                    if (c13 instanceof C0567k) {
                        C0567k kVar = (C0567k) c13;
                        if (kVar.f13568a.containsKey("type")) {
                            String b11 = kVar.g("type").b();
                            if (kVar.f13568a.containsKey("priority")) {
                                i6 = a.u(kVar.g("priority").c().doubleValue());
                            } else {
                                i6 = CloseCodes.NORMAL_CLOSURE;
                            }
                            C0577m mVar = (C0577m) c12;
                            C0611t tVar3 = (C0611t) this.f13275d;
                            tVar3.getClass();
                            if ("create".equals(b11)) {
                                treeMap = (TreeMap) tVar3.f13628b;
                            } else if ("edit".equals(b11)) {
                                treeMap = (TreeMap) tVar3.f13627a;
                            } else {
                                throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(b11)));
                            }
                            if (treeMap.containsKey(Integer.valueOf(i6))) {
                                i6 = ((Integer) treeMap.lastKey()).intValue() + 1;
                            }
                            treeMap.put(Integer.valueOf(i6), mVar);
                            return C0582n.f13587f0;
                        }
                        throw new IllegalArgumentException("Undefined rule type");
                    }
                    throw new IllegalArgumentException("Invalid callback params");
                }
                throw new IllegalArgumentException("Invalid callback type");
        }
    }

    public L1(h hVar) {
        super("internal.logger");
        this.f13275d = hVar;
        this.f13547b.put("log", new n4(this, false, true));
        this.f13547b.put("silent", new C0619u2("silent", 1));
        ((C0552h) this.f13547b.get("silent")).i("log", new n4(this, true, true));
        this.f13547b.put("unmonitored", new C0619u2("unmonitored", 2));
        ((C0552h) this.f13547b.get("unmonitored")).i("log", new n4(this, false, false));
    }

    public L1(C0366k0 k0Var) {
        super("internal.appMetadata");
        this.f13275d = k0Var;
    }

    public L1(C0611t tVar) {
        super("internal.registerCallback");
        this.f13275d = tVar;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public L1(C0619u2 u2Var, n nVar) {
        super("getValue");
        this.f13275d = nVar;
    }
}
