package com.microsoft.clarity.models.display.paints.shaders;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.paints.Color4f;
import com.microsoft.clarity.protomodels.mutationpayload.J0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$IntList;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Shader;
import java.util.List;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class Color4Shader extends Shader {
    private final Color4f color4f;
    private final List<Integer> colorSpaceData;
    private final ShaderType type;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Color4Shader(Color4f color4f2, List list, int i6, e eVar) {
        this(color4f2, (i6 & 2) != 0 ? null : list);
    }

    public static /* synthetic */ Color4Shader copy$default(Color4Shader color4Shader, Color4f color4f2, List<Integer> list, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            color4f2 = color4Shader.color4f;
        }
        if ((i6 & 2) != 0) {
            list = color4Shader.colorSpaceData;
        }
        return color4Shader.copy(color4f2, list);
    }

    public final Color4f component1() {
        return this.color4f;
    }

    public final List<Integer> component2() {
        return this.colorSpaceData;
    }

    public final Color4Shader copy(Color4f color4f2, List<Integer> list) {
        k.f(color4f2, "color4f");
        return new Color4Shader(color4f2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Color4Shader)) {
            return false;
        }
        Color4Shader color4Shader = (Color4Shader) obj;
        return k.a(this.color4f, color4Shader.color4f) && k.a(this.colorSpaceData, color4Shader.colorSpaceData);
    }

    public final Color4f getColor4f() {
        return this.color4f;
    }

    public final List<Integer> getColorSpaceData() {
        return this.colorSpaceData;
    }

    public ShaderType getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = this.color4f.hashCode() * 31;
        List<Integer> list = this.colorSpaceData;
        return hashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "Color4Shader(color4f=" + this.color4f + ", colorSpaceData=" + this.colorSpaceData + ')';
    }

    public Color4Shader(Color4f color4f2, List<Integer> list) {
        k.f(color4f2, "color4f");
        this.color4f = color4f2;
        this.colorSpaceData = list;
        this.type = ShaderType.Color4Shader;
    }

    public MutationPayload$Shader toProtobufInstance() {
        J0 a3 = MutationPayload$Shader.newBuilder().a(getType().toProtobufType()).a(this.color4f.toProtobufInstance());
        if (this.colorSpaceData != null) {
            a3.a((MutationPayload$IntList) MutationPayload$IntList.newBuilder().a(this.colorSpaceData).build());
        }
        C0656b0 build = a3.build();
        k.e(build, "builder.build()");
        return (MutationPayload$Shader) build;
    }
}
