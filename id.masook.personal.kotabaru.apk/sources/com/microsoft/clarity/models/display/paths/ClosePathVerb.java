package com.microsoft.clarity.models.display.paths;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$PathVerb;
import kotlin.jvm.internal.k;

public final class ClosePathVerb extends PathVerb {
    private final PathVerbType type = PathVerbType.ClosePathVerb;

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!ClosePathVerb.class.equals(cls)) {
            return false;
        }
        k.d(obj, "null cannot be cast to non-null type com.microsoft.clarity.models.display.paths.ClosePathVerb");
        if (getType() == ((ClosePathVerb) obj).getType()) {
            return true;
        }
        return false;
    }

    public PathVerbType getType() {
        return this.type;
    }

    public int hashCode() {
        return getType().hashCode();
    }

    public MutationPayload$PathVerb toProtobufInstance() {
        C0656b0 build = MutationPayload$PathVerb.newBuilder().a(getType().toProtobufType()).build();
        k.e(build, "newBuilder()\n           …e())\n            .build()");
        return (MutationPayload$PathVerb) build;
    }
}
