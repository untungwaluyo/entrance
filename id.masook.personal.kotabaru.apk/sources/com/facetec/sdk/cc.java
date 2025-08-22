package com.facetec.sdk;

public final class cc extends ey implements gw {

    /* renamed from: a  reason: collision with root package name */
    private gt f10417a;

    /* renamed from: b  reason: collision with root package name */
    private ea f10418b;

    /* renamed from: d  reason: collision with root package name */
    private go f10419d;

    public cc(ea eaVar, gt gtVar, go goVar) {
        this.f10418b = eaVar;
        this.f10417a = gtVar;
        this.f10419d = goVar;
    }

    public final void b(gr grVar, Object obj) {
        if (obj == null) {
            grVar.f();
        } else {
            this.f10419d.e(grVar, obj == C0501s.ID_SCAN_MATCH ? 9 : obj == C0501s.FACE_SCAN ? 3 : obj == C0501s.ID_SCAN_ONLY ? 0 : -1);
        }
    }

    public final Object b(gm gmVar) {
        int c9 = this.f10417a.c(gmVar);
        if (c9 == 3) {
            return C0501s.FACE_SCAN;
        }
        if (c9 == 5) {
            return C0501s.ID_SCAN_MATCH;
        }
        if (c9 != 10) {
            return null;
        }
        return C0501s.ID_SCAN_ONLY;
    }
}
