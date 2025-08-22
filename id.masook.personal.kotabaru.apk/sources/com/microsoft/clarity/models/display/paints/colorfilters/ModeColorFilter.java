package com.microsoft.clarity.models.display.paints.colorfilters;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.paints.Color4f;
import com.microsoft.clarity.protomodels.mutationpayload.C0787g;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$ColorFilter;
import kotlin.jvm.internal.k;

public final class ModeColorFilter extends ColorFilter {
    private final Long color;
    private final Color4f color4f;
    private final long mode;
    private final ColorFilterType type = ColorFilterType.ModeColorFilter;

    public ModeColorFilter(Long l5, Color4f color4f2, long j) {
        this.color = l5;
        this.color4f = color4f2;
        this.mode = j;
    }

    public static /* synthetic */ ModeColorFilter copy$default(ModeColorFilter modeColorFilter, Long l5, Color4f color4f2, long j, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            l5 = modeColorFilter.color;
        }
        if ((i6 & 2) != 0) {
            color4f2 = modeColorFilter.color4f;
        }
        if ((i6 & 4) != 0) {
            j = modeColorFilter.mode;
        }
        return modeColorFilter.copy(l5, color4f2, j);
    }

    public final Long component1() {
        return this.color;
    }

    public final Color4f component2() {
        return this.color4f;
    }

    public final long component3() {
        return this.mode;
    }

    public final ModeColorFilter copy(Long l5, Color4f color4f2, long j) {
        return new ModeColorFilter(l5, color4f2, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModeColorFilter)) {
            return false;
        }
        ModeColorFilter modeColorFilter = (ModeColorFilter) obj;
        return k.a(this.color, modeColorFilter.color) && k.a(this.color4f, modeColorFilter.color4f) && this.mode == modeColorFilter.mode;
    }

    public final Long getColor() {
        return this.color;
    }

    public final Color4f getColor4f() {
        return this.color4f;
    }

    public final long getMode() {
        return this.mode;
    }

    public ColorFilterType getType() {
        return this.type;
    }

    public int hashCode() {
        Long l5 = this.color;
        int i6 = 0;
        int hashCode = (l5 == null ? 0 : l5.hashCode()) * 31;
        Color4f color4f2 = this.color4f;
        if (color4f2 != null) {
            i6 = color4f2.hashCode();
        }
        long j = this.mode;
        return ((int) (j ^ (j >>> 32))) + ((hashCode + i6) * 31);
    }

    public String toString() {
        return "ModeColorFilter(color=" + this.color + ", color4f=" + this.color4f + ", mode=" + this.mode + ')';
    }

    public MutationPayload$ColorFilter toProtobufInstance() {
        C0787g b9 = MutationPayload$ColorFilter.newBuilder().a(getType().toProtobufType()).b((double) this.mode);
        Long l5 = this.color;
        if (l5 != null) {
            b9.a((double) l5.longValue());
        }
        Color4f color4f2 = this.color4f;
        if (color4f2 != null) {
            b9.a(color4f2.toProtobufInstance());
        }
        C0656b0 build = b9.build();
        k.e(build, "builder.build()");
        return (MutationPayload$ColorFilter) build;
    }
}
