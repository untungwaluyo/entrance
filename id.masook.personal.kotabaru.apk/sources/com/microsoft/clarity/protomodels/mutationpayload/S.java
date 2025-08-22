package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class S extends V implements H0 {
    public S() {
        super(MutationPayload$FillViewCommandsAnnotationCommandPayload.DEFAULT_INSTANCE);
    }

    public final S a(int i6) {
        copyOnWrite();
        ((MutationPayload$FillViewCommandsAnnotationCommandPayload) this.instance).setId(i6);
        return this;
    }
}
