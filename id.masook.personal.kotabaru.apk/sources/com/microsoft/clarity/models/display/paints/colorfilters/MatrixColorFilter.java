package com.microsoft.clarity.models.display.paints.colorfilters;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.C0787g;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$ColorFilter;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$FloatList;
import java.util.List;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class MatrixColorFilter extends ColorFilter {
    private final Boolean isRGBA;
    private final List<Float> matrix;
    private final Boolean rowMajor;
    private final ColorFilterType type;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MatrixColorFilter(List list, Boolean bool, Boolean bool2, int i6, e eVar) {
        this(list, (i6 & 2) != 0 ? null : bool, (i6 & 4) != 0 ? null : bool2);
    }

    public static /* synthetic */ MatrixColorFilter copy$default(MatrixColorFilter matrixColorFilter, List<Float> list, Boolean bool, Boolean bool2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            list = matrixColorFilter.matrix;
        }
        if ((i6 & 2) != 0) {
            bool = matrixColorFilter.isRGBA;
        }
        if ((i6 & 4) != 0) {
            bool2 = matrixColorFilter.rowMajor;
        }
        return matrixColorFilter.copy(list, bool, bool2);
    }

    public final List<Float> component1() {
        return this.matrix;
    }

    public final Boolean component2() {
        return this.isRGBA;
    }

    public final Boolean component3() {
        return this.rowMajor;
    }

    public final MatrixColorFilter copy(List<Float> list, Boolean bool, Boolean bool2) {
        k.f(list, "matrix");
        return new MatrixColorFilter(list, bool, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatrixColorFilter)) {
            return false;
        }
        MatrixColorFilter matrixColorFilter = (MatrixColorFilter) obj;
        return k.a(this.matrix, matrixColorFilter.matrix) && k.a(this.isRGBA, matrixColorFilter.isRGBA) && k.a(this.rowMajor, matrixColorFilter.rowMajor);
    }

    public final List<Float> getMatrix() {
        return this.matrix;
    }

    public final Boolean getRowMajor() {
        return this.rowMajor;
    }

    public ColorFilterType getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = this.matrix.hashCode() * 31;
        Boolean bool = this.isRGBA;
        int i6 = 0;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.rowMajor;
        if (bool2 != null) {
            i6 = bool2.hashCode();
        }
        return hashCode2 + i6;
    }

    public final Boolean isRGBA() {
        return this.isRGBA;
    }

    public String toString() {
        return "MatrixColorFilter(matrix=" + this.matrix + ", isRGBA=" + this.isRGBA + ", rowMajor=" + this.rowMajor + ')';
    }

    public MatrixColorFilter(List<Float> list, Boolean bool, Boolean bool2) {
        k.f(list, "matrix");
        this.matrix = list;
        this.isRGBA = bool;
        this.rowMajor = bool2;
        this.type = ColorFilterType.MatrixColorFilter;
    }

    public MutationPayload$ColorFilter toProtobufInstance() {
        C0787g a3 = MutationPayload$ColorFilter.newBuilder().a(getType().toProtobufType()).a((MutationPayload$FloatList) MutationPayload$FloatList.newBuilder().a(this.matrix).build());
        Boolean bool = this.isRGBA;
        if (bool != null) {
            a3.a(bool.booleanValue());
        }
        Boolean bool2 = this.rowMajor;
        if (bool2 != null) {
            a3.b(bool2.booleanValue());
        }
        C0656b0 build = a3.build();
        k.e(build, "builder.build()");
        return (MutationPayload$ColorFilter) build;
    }
}
