package io.sentry;

import V2.n;
import android.support.v4.media.session.h;
import io.sentry.protocol.t;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Map;

public final class U1 implements C1269y0 {

    /* renamed from: a  reason: collision with root package name */
    public t f18162a;

    /* renamed from: b  reason: collision with root package name */
    public Double f18163b;

    /* renamed from: c  reason: collision with root package name */
    public String f18164c;

    /* renamed from: d  reason: collision with root package name */
    public W1 f18165d;

    /* renamed from: e  reason: collision with root package name */
    public Integer f18166e;

    /* renamed from: f  reason: collision with root package name */
    public Map f18167f;

    /* renamed from: g  reason: collision with root package name */
    public HashMap f18168g;

    public final void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        nVar.p("timestamp");
        nVar.E(iLogger, BigDecimal.valueOf(this.f18163b.doubleValue()).setScale(6, RoundingMode.DOWN));
        nVar.p("trace_id");
        nVar.E(iLogger, this.f18162a);
        nVar.p("body");
        nVar.H(this.f18164c);
        nVar.p("level");
        nVar.E(iLogger, this.f18165d);
        if (this.f18166e != null) {
            nVar.p("severity_number");
            nVar.E(iLogger, this.f18166e);
        }
        if (this.f18167f != null) {
            nVar.p("attributes");
            nVar.E(iLogger, this.f18167f);
        }
        HashMap hashMap = this.f18168g;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                h.x(this.f18168g, str, nVar, str, iLogger);
            }
        }
        nVar.f();
    }
}
