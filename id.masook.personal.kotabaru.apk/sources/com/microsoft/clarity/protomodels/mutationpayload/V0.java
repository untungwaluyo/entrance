package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.H0;
import com.google.protobuf.V;

public final class V0 extends V implements H0 {
    public V0() {
        super(MutationPayload$ViewHierarchy.DEFAULT_INSTANCE);
    }

    public final V0 a(double d9) {
        copyOnWrite();
        ((MutationPayload$ViewHierarchy) this.instance).setTimestamp(d9);
        return this;
    }

    public final V0 a(Iterable iterable) {
        copyOnWrite();
        ((MutationPayload$ViewHierarchy) this.instance).addAllVisibleFragments(iterable);
        return this;
    }

    public final V0 a(MutationPayload$ViewNodeDelta mutationPayload$ViewNodeDelta) {
        copyOnWrite();
        ((MutationPayload$ViewHierarchy) this.instance).setRootDelta(mutationPayload$ViewNodeDelta);
        return this;
    }
}
