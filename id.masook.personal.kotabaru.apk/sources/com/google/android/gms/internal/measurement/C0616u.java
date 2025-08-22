package com.google.android.gms.internal.measurement;

import I4.w;
import O2.a;
import java.util.Arrays;
import java.util.Comparator;

/* renamed from: com.google.android.gms.internal.measurement.u  reason: case insensitive filesystem */
public final class C0616u implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0552h f13650a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ w f13651b;

    public C0616u(C0552h hVar, w wVar) {
        this.f13650a = hVar;
        this.f13651b = wVar;
    }

    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        C0582n nVar = (C0582n) obj;
        C0582n nVar2 = (C0582n) obj2;
        if (nVar instanceof r) {
            if (!(nVar2 instanceof r)) {
                return 1;
            }
            return 0;
        } else if (nVar2 instanceof r) {
            return -1;
        } else {
            C0552h hVar = this.f13650a;
            if (hVar == null) {
                return nVar.b().compareTo(nVar2.b());
            }
            return (int) a.v(hVar.d(this.f13651b, Arrays.asList(new C0582n[]{nVar, nVar2})).c().doubleValue());
        }
    }
}
