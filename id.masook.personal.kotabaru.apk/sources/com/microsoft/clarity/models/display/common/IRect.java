package com.microsoft.clarity.models.display.common;

import android.support.v4.media.session.h;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Rect;
import kotlin.jvm.internal.k;

public final class IRect implements IProtoModel<MutationPayload$Rect> {
    private final int bottom;
    private final int left;
    private final int right;
    private final int top;

    public IRect(int i6, int i9, int i10, int i11) {
        this.left = i6;
        this.top = i9;
        this.right = i10;
        this.bottom = i11;
    }

    public static /* synthetic */ IRect copy$default(IRect iRect, int i6, int i9, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i6 = iRect.left;
        }
        if ((i12 & 2) != 0) {
            i9 = iRect.top;
        }
        if ((i12 & 4) != 0) {
            i10 = iRect.right;
        }
        if ((i12 & 8) != 0) {
            i11 = iRect.bottom;
        }
        return iRect.copy(i6, i9, i10, i11);
    }

    public final int component1() {
        return this.left;
    }

    public final int component2() {
        return this.top;
    }

    public final int component3() {
        return this.right;
    }

    public final int component4() {
        return this.bottom;
    }

    public final IRect copy(int i6, int i9, int i10, int i11) {
        return new IRect(i6, i9, i10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IRect)) {
            return false;
        }
        IRect iRect = (IRect) obj;
        return this.left == iRect.left && this.top == iRect.top && this.right == iRect.right && this.bottom == iRect.bottom;
    }

    public final int getBottom() {
        return this.bottom;
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getRight() {
        return this.right;
    }

    public final int getTop() {
        return this.top;
    }

    public int hashCode() {
        int i6 = this.top;
        int i9 = this.right;
        return this.bottom + ((i9 + ((i6 + (this.left * 31)) * 31)) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IRect(left=");
        sb.append(this.left);
        sb.append(", top=");
        sb.append(this.top);
        sb.append(", right=");
        sb.append(this.right);
        sb.append(", bottom=");
        return h.o(sb, this.bottom, ')');
    }

    public MutationPayload$Rect toProtobufInstance() {
        C0656b0 build = MutationPayload$Rect.newBuilder().a((float) this.bottom).b((float) this.left).c((float) this.right).d((float) this.top).build();
        k.e(build, "newBuilder()\n           …t())\n            .build()");
        return (MutationPayload$Rect) build;
    }
}
