package com.microsoft.clarity.models.display.paints.patheffects;

import com.google.protobuf.C0656b0;
import com.microsoft.clarity.j.a;
import com.microsoft.clarity.models.display.paths.Path;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$PathEffect;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class Path1DPathEffect extends PathEffect {
    private final float advance;
    private final Path path;
    private final float phase;
    private final int style;
    private final PathEffectType type;

    public /* synthetic */ Path1DPathEffect(float f9, Path path2, float f10, int i6, e eVar) {
        this(f9, path2, f10, i6);
    }

    /* renamed from: copy-hJeF8fQ$default  reason: not valid java name */
    public static /* synthetic */ Path1DPathEffect m7copyhJeF8fQ$default(Path1DPathEffect path1DPathEffect, float f9, Path path2, float f10, int i6, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            f9 = path1DPathEffect.advance;
        }
        if ((i9 & 2) != 0) {
            path2 = path1DPathEffect.path;
        }
        if ((i9 & 4) != 0) {
            f10 = path1DPathEffect.phase;
        }
        if ((i9 & 8) != 0) {
            i6 = path1DPathEffect.style;
        }
        return path1DPathEffect.m9copyhJeF8fQ(f9, path2, f10, i6);
    }

    public final float component1() {
        return this.advance;
    }

    public final Path component2() {
        return this.path;
    }

    public final float component3() {
        return this.phase;
    }

    /* renamed from: component4-pVg5ArA  reason: not valid java name */
    public final int m8component4pVg5ArA() {
        return this.style;
    }

    /* renamed from: copy-hJeF8fQ  reason: not valid java name */
    public final Path1DPathEffect m9copyhJeF8fQ(float f9, Path path2, float f10, int i6) {
        k.f(path2, "path");
        return new Path1DPathEffect(f9, path2, f10, i6, (e) null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Path1DPathEffect)) {
            return false;
        }
        Path1DPathEffect path1DPathEffect = (Path1DPathEffect) obj;
        return Float.compare(this.advance, path1DPathEffect.advance) == 0 && k.a(this.path, path1DPathEffect.path) && Float.compare(this.phase, path1DPathEffect.phase) == 0 && this.style == path1DPathEffect.style;
    }

    public final float getAdvance() {
        return this.advance;
    }

    public final Path getPath() {
        return this.path;
    }

    public final float getPhase() {
        return this.phase;
    }

    /* renamed from: getStyle-pVg5ArA  reason: not valid java name */
    public final int m10getStylepVg5ArA() {
        return this.style;
    }

    public PathEffectType getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode = this.path.hashCode();
        return this.style + a.a(this.phase, (hashCode + (Float.floatToIntBits(this.advance) * 31)) * 31, 31);
    }

    public String toString() {
        return "Path1DPathEffect(advance=" + this.advance + ", path=" + this.path + ", phase=" + this.phase + ", style=" + String.valueOf(((long) this.style) & 4294967295L) + ')';
    }

    private Path1DPathEffect(float f9, Path path2, float f10, int i6) {
        this.advance = f9;
        this.path = path2;
        this.phase = f10;
        this.style = i6;
        this.type = PathEffectType.Path1DPathEffect;
    }

    public MutationPayload$PathEffect toProtobufInstance() {
        C0656b0 build = MutationPayload$PathEffect.newBuilder().a(getType().toProtobufType()).a(this.advance).a(this.path.toProtobufInstance()).b(this.phase).a(((long) this.style) & 4294967295L).build();
        k.e(build, "newBuilder()\n           …g())\n            .build()");
        return (MutationPayload$PathEffect) build;
    }
}
