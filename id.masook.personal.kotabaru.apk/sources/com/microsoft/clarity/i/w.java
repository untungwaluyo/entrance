package com.microsoft.clarity.i;

import H7.r;
import V7.p;
import com.microsoft.clarity.models.ingest.PayloadUploadResponse;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class w extends l implements p {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ M f15045a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public w(M m4) {
        super(2);
        this.f15045a = m4;
    }

    public final Object invoke(Object obj, Object obj2) {
        PayloadUploadResponse.PayloadUploadResponseData data;
        List<PayloadUploadResponse.PayloadUploadResponseSignal> signals;
        String str = (String) obj;
        PayloadUploadResponse payloadUploadResponse = (PayloadUploadResponse) obj2;
        k.f(str, "sessionId");
        k.f(payloadUploadResponse, "payloadUploadResponse");
        M m4 = this.f15045a;
        m4.getClass();
        if (!(!k.a(u.a(m4), str) || (data = payloadUploadResponse.getData()) == null || (signals = data.getSignals()) == null)) {
            M m9 = this.f15045a;
            for (PayloadUploadResponse.PayloadUploadResponseSignal payloadUploadResponseSignal : signals) {
                p customSignalsCallback = m9.f14954b.getCustomSignalsCallback();
                if (customSignalsCallback != null) {
                    customSignalsCallback.invoke(payloadUploadResponseSignal.getType(), payloadUploadResponseSignal.getValue());
                }
            }
        }
        return r.f2055a;
    }
}
