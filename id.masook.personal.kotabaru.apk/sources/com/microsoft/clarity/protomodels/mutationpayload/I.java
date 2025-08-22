package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;
import java.util.List;

public final class I extends V implements H0 {
    public I() {
        super(MutationPayload$DrawPointsCommandPayload.DEFAULT_INSTANCE);
    }

    public final I a(List list) {
        copyOnWrite();
        ((MutationPayload$DrawPointsCommandPayload) this.instance).addAllPoints(list);
        return this;
    }

    public final I b(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawPointsCommandPayload) this.instance).setPointMode(i6);
        return this;
    }

    public final void a(int i6) {
        copyOnWrite();
        ((MutationPayload$DrawPointsCommandPayload) this.instance).setPaintIndex(i6);
    }
}
