package com.microsoft.clarity.models.display.blobs;

import I7.o;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.j.a;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.models.display.common.Point;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$FloatList;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$TextBlobRun;
import com.microsoft.clarity.protomodels.mutationpayload.O0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class TextBlobRun implements IProtoModel<MutationPayload$TextBlobRun> {
    private final List<Long> clusters;
    private final Float fontScaleX;
    private final float fontSize;
    private final Float fontSkewX;
    private List<Long> glyphs;
    private final Point point;
    private List<? extends List<Float>> positions;
    private String text;
    private Integer typefaceIndex;

    public TextBlobRun(Point point2, float f9, Float f10, Float f11, Integer num, List<Long> list, List<? extends List<Float>> list2, List<Long> list3, String str) {
        k.f(point2, "point");
        this.point = point2;
        this.fontSize = f9;
        this.fontScaleX = f10;
        this.fontSkewX = f11;
        this.typefaceIndex = num;
        this.glyphs = list;
        this.positions = list2;
        this.clusters = list3;
        this.text = str;
    }

    public static /* synthetic */ TextBlobRun copy$default(TextBlobRun textBlobRun, Point point2, float f9, Float f10, Float f11, Integer num, List list, List list2, List list3, String str, int i6, Object obj) {
        TextBlobRun textBlobRun2 = textBlobRun;
        int i9 = i6;
        return textBlobRun.copy((i9 & 1) != 0 ? textBlobRun2.point : point2, (i9 & 2) != 0 ? textBlobRun2.fontSize : f9, (i9 & 4) != 0 ? textBlobRun2.fontScaleX : f10, (i9 & 8) != 0 ? textBlobRun2.fontSkewX : f11, (i9 & 16) != 0 ? textBlobRun2.typefaceIndex : num, (i9 & 32) != 0 ? textBlobRun2.glyphs : list, (i9 & 64) != 0 ? textBlobRun2.positions : list2, (i9 & 128) != 0 ? textBlobRun2.clusters : list3, (i9 & 256) != 0 ? textBlobRun2.text : str);
    }

    public final Point component1() {
        return this.point;
    }

    public final float component2() {
        return this.fontSize;
    }

    public final Float component3() {
        return this.fontScaleX;
    }

    public final Float component4() {
        return this.fontSkewX;
    }

    public final Integer component5() {
        return this.typefaceIndex;
    }

    public final List<Long> component6() {
        return this.glyphs;
    }

    public final List<List<Float>> component7() {
        return this.positions;
    }

    public final List<Long> component8() {
        return this.clusters;
    }

    public final String component9() {
        return this.text;
    }

    public final TextBlobRun copy(Point point2, float f9, Float f10, Float f11, Integer num, List<Long> list, List<? extends List<Float>> list2, List<Long> list3, String str) {
        k.f(point2, "point");
        return new TextBlobRun(point2, f9, f10, f11, num, list, list2, list3, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextBlobRun)) {
            return false;
        }
        TextBlobRun textBlobRun = (TextBlobRun) obj;
        return k.a(this.point, textBlobRun.point) && Float.compare(this.fontSize, textBlobRun.fontSize) == 0 && k.a(this.fontScaleX, textBlobRun.fontScaleX) && k.a(this.fontSkewX, textBlobRun.fontSkewX) && k.a(this.typefaceIndex, textBlobRun.typefaceIndex) && k.a(this.glyphs, textBlobRun.glyphs) && k.a(this.positions, textBlobRun.positions) && k.a(this.clusters, textBlobRun.clusters) && k.a(this.text, textBlobRun.text);
    }

    public final List<Long> getClusters() {
        return this.clusters;
    }

    public final Float getFontScaleX() {
        return this.fontScaleX;
    }

    public final float getFontSize() {
        return this.fontSize;
    }

    public final Float getFontSkewX() {
        return this.fontSkewX;
    }

    public final List<Long> getGlyphs() {
        return this.glyphs;
    }

    public final Point getPoint() {
        return this.point;
    }

    public final List<List<Float>> getPositions() {
        return this.positions;
    }

    public final String getText() {
        return this.text;
    }

    public final Integer getTypefaceIndex() {
        return this.typefaceIndex;
    }

    public int hashCode() {
        int i6;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int a3 = a.a(this.fontSize, this.point.hashCode() * 31, 31);
        Float f9 = this.fontScaleX;
        int i14 = 0;
        if (f9 == null) {
            i6 = 0;
        } else {
            i6 = f9.hashCode();
        }
        int i15 = (a3 + i6) * 31;
        Float f10 = this.fontSkewX;
        if (f10 == null) {
            i9 = 0;
        } else {
            i9 = f10.hashCode();
        }
        int i16 = (i15 + i9) * 31;
        Integer num = this.typefaceIndex;
        if (num == null) {
            i10 = 0;
        } else {
            i10 = num.hashCode();
        }
        int i17 = (i16 + i10) * 31;
        List<Long> list = this.glyphs;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i18 = (i17 + i11) * 31;
        List<? extends List<Float>> list2 = this.positions;
        if (list2 == null) {
            i12 = 0;
        } else {
            i12 = list2.hashCode();
        }
        int i19 = (i18 + i12) * 31;
        List<Long> list3 = this.clusters;
        if (list3 == null) {
            i13 = 0;
        } else {
            i13 = list3.hashCode();
        }
        int i20 = (i19 + i13) * 31;
        String str = this.text;
        if (str != null) {
            i14 = str.hashCode();
        }
        return i20 + i14;
    }

    public final void setGlyphs(List<Long> list) {
        this.glyphs = list;
    }

    public final void setPositions(List<? extends List<Float>> list) {
        this.positions = list;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTypefaceIndex(Integer num) {
        this.typefaceIndex = num;
    }

    public String toString() {
        return "TextBlobRun(point=" + this.point + ", fontSize=" + this.fontSize + ", fontScaleX=" + this.fontScaleX + ", fontSkewX=" + this.fontSkewX + ", typefaceIndex=" + this.typefaceIndex + ", glyphs=" + this.glyphs + ", positions=" + this.positions + ", clusters=" + this.clusters + ", text=" + this.text + ')';
    }

    public MutationPayload$TextBlobRun toProtobufInstance() {
        O0 b9 = MutationPayload$TextBlobRun.newBuilder().a(this.point.toProtobufInstance()).b(this.fontSize);
        String str = this.text;
        if (str != null) {
            b9.a(str);
        }
        Float f9 = this.fontScaleX;
        if (f9 != null) {
            b9.a(f9.floatValue());
        }
        Float f10 = this.fontSkewX;
        if (f10 != null) {
            b9.c(f10.floatValue());
        }
        Integer num = this.typefaceIndex;
        if (num != null) {
            b9.a(num.intValue());
        }
        List<Long> list = this.glyphs;
        if (list != null) {
            ArrayList arrayList = new ArrayList(o.L(list));
            for (Number longValue : list) {
                arrayList.add(Double.valueOf((double) longValue.longValue()));
            }
            b9.b(arrayList);
        }
        List<Long> list2 = this.clusters;
        if (list2 != null) {
            ArrayList arrayList2 = new ArrayList(o.L(list2));
            for (Number longValue2 : list2) {
                arrayList2.add(Double.valueOf((double) longValue2.longValue()));
            }
            b9.a(arrayList2);
        }
        List<? extends List<Float>> list3 = this.positions;
        if (list3 != null) {
            for (List a3 : list3) {
                b9.a((MutationPayload$FloatList) MutationPayload$FloatList.newBuilder().a(a3).build());
            }
        }
        C0656b0 build = b9.build();
        k.e(build, "builder.build()");
        return (MutationPayload$TextBlobRun) build;
    }
}
