package io.sentry.android.replay;

import kotlin.jvm.internal.k;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    public volatile p f18761a;

    public final boolean a(p pVar) {
        k.f(pVar, "newState");
        switch (n.f18760a[this.f18761a.ordinal()]) {
            case 1:
                if (pVar == p.STARTED || pVar == p.CLOSED) {
                    return true;
                }
                break;
            case 2:
                if (pVar == p.PAUSED || pVar == p.STOPPED || pVar == p.CLOSED) {
                    return true;
                }
                break;
            case 3:
                if (pVar == p.PAUSED || pVar == p.STOPPED || pVar == p.CLOSED) {
                    return true;
                }
                break;
            case 4:
                if (pVar == p.RESUMED || pVar == p.STOPPED || pVar == p.CLOSED) {
                    return true;
                }
                break;
            case 5:
                if (pVar == p.STARTED || pVar == p.CLOSED) {
                    return true;
                }
                break;
            case 6:
                break;
            default:
                throw new RuntimeException();
        }
        return false;
    }
}
