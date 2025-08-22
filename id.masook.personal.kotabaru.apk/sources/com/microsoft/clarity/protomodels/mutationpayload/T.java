package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.V;

public final class T extends V implements U {
    public T() {
        super(MutationPayload$FloatList.DEFAULT_INSTANCE);
    }

    public final T a(Iterable iterable) {
        copyOnWrite();
        ((MutationPayload$FloatList) this.instance).addAllValue(iterable);
        return this;
    }
}
