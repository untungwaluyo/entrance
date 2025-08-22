package com.microsoft.clarity.models.display.paints.shaders;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.display.common.IRect;
import com.microsoft.clarity.models.display.images.Image;
import com.microsoft.clarity.models.display.images.Sampling;
import com.microsoft.clarity.models.display.paints.Color4f;
import com.microsoft.clarity.protomodels.mutationpayload.J0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Sampling;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Shader;
import java.util.List;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class ImageShader extends Shader {
    private final transient Image image;
    private Integer imageIndex;
    private Color4f maskedColor;
    private Integer maskedHeight;
    private Integer maskedWidth;
    private final List<Float> matrix;
    private final boolean raw;
    private final Sampling sampling;
    private final long tX;
    private final long tY;
    private final ShaderType type;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ImageShader(long j, long j5, List list, boolean z9, Image image2, Sampling sampling2, int i6, e eVar) {
        this(j, j5, list, z9, (i6 & 16) != 0 ? new Image((IRect) null, new byte[0], (String) null, (byte[]) null) : image2, sampling2);
    }

    public static /* synthetic */ ImageShader copy$default(ImageShader imageShader, long j, long j5, List list, boolean z9, Image image2, Sampling sampling2, int i6, Object obj) {
        ImageShader imageShader2 = imageShader;
        return imageShader.copy((i6 & 1) != 0 ? imageShader2.tX : j, (i6 & 2) != 0 ? imageShader2.tY : j5, (i6 & 4) != 0 ? imageShader2.matrix : list, (i6 & 8) != 0 ? imageShader2.raw : z9, (i6 & 16) != 0 ? imageShader2.image : image2, (i6 & 32) != 0 ? imageShader2.sampling : sampling2);
    }

    public final long component1() {
        return this.tX;
    }

    public final long component2() {
        return this.tY;
    }

    public final List<Float> component3() {
        return this.matrix;
    }

    public final boolean component4() {
        return this.raw;
    }

    public final Image component5() {
        return this.image;
    }

    public final Sampling component6() {
        return this.sampling;
    }

    public final ImageShader copy(long j, long j5, List<Float> list, boolean z9, Image image2, Sampling sampling2) {
        Image image3 = image2;
        k.f(image3, "image");
        return new ImageShader(j, j5, list, z9, image3, sampling2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageShader)) {
            return false;
        }
        ImageShader imageShader = (ImageShader) obj;
        return this.tX == imageShader.tX && this.tY == imageShader.tY && k.a(this.matrix, imageShader.matrix) && this.raw == imageShader.raw && k.a(this.image, imageShader.image) && k.a(this.sampling, imageShader.sampling);
    }

    public final Image getImage() {
        return this.image;
    }

    public final Integer getImageIndex() {
        return this.imageIndex;
    }

    public final Color4f getMaskedColor() {
        return this.maskedColor;
    }

    public final Integer getMaskedHeight() {
        return this.maskedHeight;
    }

    public final Integer getMaskedWidth() {
        return this.maskedWidth;
    }

    public final List<Float> getMatrix() {
        return this.matrix;
    }

    public final boolean getRaw() {
        return this.raw;
    }

    public final Sampling getSampling() {
        return this.sampling;
    }

    public final long getTX() {
        return this.tX;
    }

    public final long getTY() {
        return this.tY;
    }

    public ShaderType getType() {
        return this.type;
    }

    public int hashCode() {
        int i6;
        long j = this.tX;
        long j5 = this.tY;
        int i9 = (((int) (j5 ^ (j5 >>> 32))) + (((int) (j ^ (j >>> 32))) * 31)) * 31;
        List<Float> list = this.matrix;
        int i10 = 0;
        if (list == null) {
            i6 = 0;
        } else {
            i6 = list.hashCode();
        }
        int i11 = (i9 + i6) * 31;
        boolean z9 = this.raw;
        if (z9) {
            z9 = true;
        }
        int hashCode = (this.image.hashCode() + ((i11 + (z9 ? 1 : 0)) * 31)) * 31;
        Sampling sampling2 = this.sampling;
        if (sampling2 != null) {
            i10 = sampling2.hashCode();
        }
        return hashCode + i10;
    }

    public final void setImageIndex(Integer num) {
        this.imageIndex = num;
    }

    public final void setMaskedColor(Color4f color4f) {
        this.maskedColor = color4f;
    }

    public final void setMaskedHeight(Integer num) {
        this.maskedHeight = num;
    }

    public final void setMaskedWidth(Integer num) {
        this.maskedWidth = num;
    }

    public String toString() {
        return "ImageShader(tX=" + this.tX + ", tY=" + this.tY + ", matrix=" + this.matrix + ", raw=" + this.raw + ", image=" + this.image + ", sampling=" + this.sampling + ')';
    }

    public MutationPayload$Shader toProtobufInstance() {
        J0 a3 = MutationPayload$Shader.newBuilder().a(getType().toProtobufType()).b((double) this.tX).c((double) this.tY).a(this.raw);
        List<Float> list = this.matrix;
        if (list != null) {
            a3.b((Iterable) list);
        }
        Sampling sampling2 = this.sampling;
        if (sampling2 != null) {
            a3.a((MutationPayload$Sampling) sampling2.toProtobufInstance());
        }
        Integer num = this.imageIndex;
        if (num != null) {
            a3.a(num.intValue());
        }
        Integer num2 = this.maskedWidth;
        if (num2 != null) {
            a3.c(num2.intValue());
        }
        if (this.maskedHeight != null) {
            Integer num3 = this.maskedWidth;
            a3.b(num3 != null ? num3.intValue() : 0);
        }
        Color4f color4f = this.maskedColor;
        if (color4f != null) {
            a3.b(color4f.toProtobufInstance());
        }
        C0656b0 build = a3.build();
        k.e(build, "builder.build()");
        return (MutationPayload$Shader) build;
    }

    public ImageShader(long j, long j5, List<Float> list, boolean z9, Image image2, Sampling sampling2) {
        k.f(image2, "image");
        this.tX = j;
        this.tY = j5;
        this.matrix = list;
        this.raw = z9;
        this.image = image2;
        this.sampling = sampling2;
        this.type = ShaderType.ImageShader;
    }
}
