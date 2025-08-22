package com.microsoft.clarity.models.display.typefaces;

import I7.o;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.AssetType;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.models.display.common.Asset;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$Typeface;
import com.microsoft.clarity.protomodels.mutationpayload.R0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class Typeface extends Asset implements IProtoModel<MutationPayload$Typeface> {
    private final Long collectionIndex;
    private final List<FontCoordinate> coordinates;
    private final String familyName;
    private final String fullName;
    private final Float italicValue;
    private final Long paletteIndex;
    private final String postscriptName;
    private final Float slantValue;
    private final FontStyle style;
    private final Float weightValue;
    private final Float widthValue;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Typeface(String str, String str2, String str3, FontStyle fontStyle, Long l5, Float f9, Float f10, Float f11, Float f12, Long l7, List list, String str4, int i6, e eVar) {
        this(str, str2, str3, fontStyle, l5, f9, f10, f11, f12, l7, list, (i6 & 2048) != 0 ? null : str4);
    }

    public final Long getCollectionIndex() {
        return this.collectionIndex;
    }

    public final List<FontCoordinate> getCoordinates() {
        return this.coordinates;
    }

    public final String getFamilyName() {
        return this.familyName;
    }

    public final String getFullName() {
        return this.fullName;
    }

    public final Float getItalicValue() {
        return this.italicValue;
    }

    public final Long getPaletteIndex() {
        return this.paletteIndex;
    }

    public final String getPostscriptName() {
        return this.postscriptName;
    }

    public final Float getSlantValue() {
        return this.slantValue;
    }

    public final FontStyle getStyle() {
        return this.style;
    }

    public final Float getWeightValue() {
        return this.weightValue;
    }

    public final Float getWidthValue() {
        return this.widthValue;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Typeface(String str, String str2, String str3, FontStyle fontStyle, Long l5, Float f9, Float f10, Float f11, Float f12, Long l7, List<FontCoordinate> list, String str4) {
        super(AssetType.Typeface, (byte[]) null, str4);
        k.f(fontStyle, "style");
        this.familyName = str;
        this.fullName = str2;
        this.postscriptName = str3;
        this.style = fontStyle;
        this.collectionIndex = l5;
        this.weightValue = f9;
        this.widthValue = f10;
        this.slantValue = f11;
        this.italicValue = f12;
        this.paletteIndex = l7;
        this.coordinates = list;
    }

    public MutationPayload$Typeface toProtobufInstance() {
        R0 a3 = MutationPayload$Typeface.newBuilder().a(this.style.toProtobufInstance());
        if (getDataHash() != null) {
            a3.a(getDataHash());
        }
        String str = this.familyName;
        if (str != null) {
            a3.b(str);
        }
        String str2 = this.fullName;
        if (str2 != null) {
            a3.c(str2);
        }
        String str3 = this.postscriptName;
        if (str3 != null) {
            a3.d(str3);
        }
        Long l5 = this.collectionIndex;
        if (l5 != null) {
            a3.a((double) l5.longValue());
        }
        List<FontCoordinate> list = this.coordinates;
        if (list != null) {
            ArrayList arrayList = new ArrayList(o.L(list));
            for (FontCoordinate protobufInstance : list) {
                arrayList.add(protobufInstance.toProtobufInstance());
            }
            a3.a(arrayList);
        }
        Float f9 = this.weightValue;
        if (f9 != null) {
            a3.c(f9.floatValue());
        }
        Float f10 = this.widthValue;
        if (f10 != null) {
            a3.d(f10.floatValue());
        }
        Float f11 = this.slantValue;
        if (f11 != null) {
            a3.b(f11.floatValue());
        }
        Float f12 = this.italicValue;
        if (f12 != null) {
            a3.a(f12.floatValue());
        }
        Long l7 = this.paletteIndex;
        if (l7 != null) {
            a3.b((double) l7.longValue());
        }
        C0656b0 build = a3.build();
        k.e(build, "builder.build()");
        return (MutationPayload$Typeface) build;
    }
}
