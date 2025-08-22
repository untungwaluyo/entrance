package com.microsoft.clarity.models.display.paths;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.common.RRect;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$PathVerb;
import kotlin.jvm.internal.k;

public final class AddRRectPathVerb extends PathVerb {
    private final boolean isCCW;
    private final RRect rRect;
    private final PathVerbType type = PathVerbType.AddRRectPathVerb;

    public AddRRectPathVerb(RRect rRect2, boolean z9) {
        k.f(rRect2, "rRect");
        this.rRect = rRect2;
        this.isCCW = z9;
    }

    public static /* synthetic */ AddRRectPathVerb copy$default(AddRRectPathVerb addRRectPathVerb, RRect rRect2, boolean z9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            rRect2 = addRRectPathVerb.rRect;
        }
        if ((i6 & 2) != 0) {
            z9 = addRRectPathVerb.isCCW;
        }
        return addRRectPathVerb.copy(rRect2, z9);
    }

    public final RRect component1() {
        return this.rRect;
    }

    public final boolean component2() {
        return this.isCCW;
    }

    public final AddRRectPathVerb copy(RRect rRect2, boolean z9) {
        k.f(rRect2, "rRect");
        return new AddRRectPathVerb(rRect2, z9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddRRectPathVerb)) {
            return false;
        }
        AddRRectPathVerb addRRectPathVerb = (AddRRectPathVerb) obj;
        return k.a(this.rRect, addRRectPathVerb.rRect) && this.isCCW == addRRectPathVerb.isCCW;
    }

    public final RRect getRRect() {
        return this.rRect;
    }

    public PathVerbType getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = this.rRect.hashCode() * 31;
        boolean z9 = this.isCCW;
        if (z9) {
            z9 = true;
        }
        return hashCode + (z9 ? 1 : 0);
    }

    public final boolean isCCW() {
        return this.isCCW;
    }

    public String toString() {
        return "AddRRectPathVerb(rRect=" + this.rRect + ", isCCW=" + this.isCCW + ')';
    }

    public MutationPayload$PathVerb toProtobufInstance() {
        C0656b0 build = MutationPayload$PathVerb.newBuilder().a(getType().toProtobufType()).a(this.rRect.toProtobufInstance()).a(this.isCCW).build();
        k.e(build, "newBuilder()\n           …CCW)\n            .build()");
        return (MutationPayload$PathVerb) build;
    }
}
