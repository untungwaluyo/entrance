package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.V;
import java.util.ArrayList;

public final class M0 extends V implements N0 {
    public M0() {
        super(MutationPayload$TextBlob.DEFAULT_INSTANCE);
    }

    public final void a(MutationPayload$Rect mutationPayload$Rect) {
        copyOnWrite();
        ((MutationPayload$TextBlob) this.instance).setBounds(mutationPayload$Rect);
    }

    public final void a(ArrayList arrayList) {
        copyOnWrite();
        ((MutationPayload$TextBlob) this.instance).addAllRuns(arrayList);
    }
}
