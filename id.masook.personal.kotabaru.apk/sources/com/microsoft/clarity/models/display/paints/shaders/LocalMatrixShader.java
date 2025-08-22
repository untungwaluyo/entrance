package com.microsoft.clarity.models.display.paints.shaders;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.protomodels.mutationpayload.J0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Shader;
import java.util.List;
import kotlin.jvm.internal.k;

public final class LocalMatrixShader extends Shader {
    private final List<Float> matrix;
    private final Shader shader;
    private final ShaderType type = ShaderType.LocalMatrixShader;

    public LocalMatrixShader(List<Float> list, Shader shader2) {
        k.f(list, "matrix");
        this.matrix = list;
        this.shader = shader2;
    }

    public static /* synthetic */ LocalMatrixShader copy$default(LocalMatrixShader localMatrixShader, List<Float> list, Shader shader2, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            list = localMatrixShader.matrix;
        }
        if ((i6 & 2) != 0) {
            shader2 = localMatrixShader.shader;
        }
        return localMatrixShader.copy(list, shader2);
    }

    public final List<Float> component1() {
        return this.matrix;
    }

    public final Shader component2() {
        return this.shader;
    }

    public final LocalMatrixShader copy(List<Float> list, Shader shader2) {
        k.f(list, "matrix");
        return new LocalMatrixShader(list, shader2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalMatrixShader)) {
            return false;
        }
        LocalMatrixShader localMatrixShader = (LocalMatrixShader) obj;
        return k.a(this.matrix, localMatrixShader.matrix) && k.a(this.shader, localMatrixShader.shader);
    }

    public final List<Float> getMatrix() {
        return this.matrix;
    }

    public final Shader getShader() {
        return this.shader;
    }

    public ShaderType getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = this.matrix.hashCode() * 31;
        Shader shader2 = this.shader;
        return hashCode + (shader2 == null ? 0 : shader2.hashCode());
    }

    public String toString() {
        return "LocalMatrixShader(matrix=" + this.matrix + ", shader=" + this.shader + ')';
    }

    public MutationPayload$Shader toProtobufInstance() {
        J0 b9 = MutationPayload$Shader.newBuilder().a(getType().toProtobufType()).b((Iterable) this.matrix);
        Shader shader2 = this.shader;
        if (shader2 != null) {
            b9.a((MutationPayload$Shader) shader2.toProtobufInstance());
        }
        C0656b0 build = b9.build();
        k.e(build, "builder.build()");
        return (MutationPayload$Shader) build;
    }
}
