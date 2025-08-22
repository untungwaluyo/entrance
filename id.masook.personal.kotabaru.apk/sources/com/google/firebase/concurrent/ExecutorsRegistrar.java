package com.google.firebase.concurrent;

import I4.m;
import Q2.e;
import a4.C0262a;
import a4.b;
import a4.c;
import a4.d;
import b4.C0405a;
import b4.C0406b;
import b4.l;
import b4.p;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

public class ExecutorsRegistrar implements ComponentRegistrar {

    /* renamed from: a  reason: collision with root package name */
    public static final l f14311a = new l(new m(3));

    /* renamed from: b  reason: collision with root package name */
    public static final l f14312b = new l(new m(4));

    /* renamed from: c  reason: collision with root package name */
    public static final l f14313c = new l(new m(5));

    /* renamed from: d  reason: collision with root package name */
    public static final l f14314d = new l(new m(6));

    public final List getComponents() {
        Class<C0262a> cls = C0262a.class;
        Class<ScheduledExecutorService> cls2 = ScheduledExecutorService.class;
        p pVar = new p(cls, cls2);
        Class<ExecutorService> cls3 = ExecutorService.class;
        Class<Executor> cls4 = Executor.class;
        p[] pVarArr = {new p(cls, cls3), new p(cls, cls4)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(pVar);
        for (p d9 : pVarArr) {
            e.d(d9, "Null interface");
        }
        Collections.addAll(hashSet, pVarArr);
        X0.l lVar = new X0.l(3);
        HashSet hashSet4 = new HashSet(hashSet);
        HashSet hashSet5 = new HashSet(hashSet2);
        String str = "Null interface";
        C0406b bVar = new C0406b((String) null, hashSet4, hashSet5, 0, 0, lVar, hashSet3);
        Class<b> cls5 = b.class;
        p pVar2 = new p(cls5, cls2);
        p[] pVarArr2 = {new p(cls5, cls3), new p(cls5, cls4)};
        HashSet hashSet6 = new HashSet();
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        hashSet6.add(pVar2);
        for (p d10 : pVarArr2) {
            e.d(d10, str);
        }
        Collections.addAll(hashSet6, pVarArr2);
        C0406b bVar2 = new C0406b((String) null, new HashSet(hashSet6), new HashSet(hashSet7), 0, 0, new X0.l(4), hashSet8);
        Class<c> cls6 = c.class;
        p pVar3 = new p(cls6, cls2);
        p[] pVarArr3 = {new p(cls6, cls3), new p(cls6, cls4)};
        HashSet hashSet9 = new HashSet();
        HashSet hashSet10 = new HashSet();
        HashSet hashSet11 = new HashSet();
        hashSet9.add(pVar3);
        for (p d11 : pVarArr3) {
            e.d(d11, str);
        }
        Collections.addAll(hashSet9, pVarArr3);
        C0406b bVar3 = new C0406b((String) null, new HashSet(hashSet9), new HashSet(hashSet10), 0, 0, new X0.l(5), hashSet11);
        C0405a a3 = C0406b.a(new p(d.class, cls4));
        a3.f8847f = new X0.l(6);
        return Arrays.asList(new C0406b[]{bVar, bVar2, bVar3, a3.b()});
    }
}
