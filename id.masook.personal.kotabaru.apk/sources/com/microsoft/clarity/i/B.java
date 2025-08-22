package com.microsoft.clarity.i;

import H7.r;
import V7.a;
import com.microsoft.clarity.models.PayloadMetadata;
import com.microsoft.clarity.models.ingest.mutation.MutationErrorEvent;
import com.microsoft.clarity.models.observers.ErrorDisplayFrame;
import com.microsoft.clarity.n.b;
import com.microsoft.clarity.n.f;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class B extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f14930a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ErrorDisplayFrame f14931b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public B(M m4, ErrorDisplayFrame errorDisplayFrame) {
        super(0);
        this.f14930a = m4;
        this.f14931b = errorDisplayFrame;
    }

    public final Object invoke() {
        if (this.f14930a.f14966o != null) {
            long timestamp = this.f14931b.getTimestamp();
            M m4 = this.f14930a;
            if (timestamp >= m4.f14968q) {
                if (m4.e()) {
                    com.microsoft.clarity.q.l.b("Dropping Error Frame because current page payload count has been exceeded");
                } else {
                    this.f14930a.a(this.f14931b.getTimestamp(), this.f14931b.getScreenMetadata());
                    PayloadMetadata payloadMetadata = this.f14930a.f14969r;
                    k.c(payloadMetadata);
                    payloadMetadata.updateDuration(this.f14931b.getTimestamp());
                    M m9 = this.f14930a;
                    b bVar = m9.f14957e;
                    PayloadMetadata payloadMetadata2 = m9.f14969r;
                    k.c(payloadMetadata2);
                    MutationErrorEvent mutationErrorEvent = new MutationErrorEvent(this.f14931b.getTimestamp(), this.f14931b.getReason());
                    f fVar = (f) bVar;
                    fVar.getClass();
                    f.a(fVar.f15239b, payloadMetadata2, mutationErrorEvent.serialize(payloadMetadata2.getPageTimestamp()));
                }
            }
        }
        return r.f2055a;
    }
}
