package com.facetec.sdk;

import com.facetec.sdk.ch;

public final /* synthetic */ class N implements ch.d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f9493a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ aq f9494b;

    public /* synthetic */ N(aq aqVar, int i6) {
        this.f9493a = i6;
        this.f9494b = aqVar;
    }

    public final void onPreSessionProgress(cv cvVar, cs csVar, co coVar, cn cnVar) {
        switch (this.f9493a) {
            case 0:
                ((ay) this.f9494b).c(cvVar, csVar, coVar, cnVar);
                return;
            default:
                ((bc) this.f9494b).a(cvVar, csVar, coVar, cnVar);
                return;
        }
    }
}
