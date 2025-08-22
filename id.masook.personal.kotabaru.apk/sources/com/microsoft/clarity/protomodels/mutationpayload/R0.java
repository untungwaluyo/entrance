package com.microsoft.clarity.protomodels.mutationpayload;

import com.google.protobuf.V;
import java.util.ArrayList;

public final class R0 extends V implements S0 {
    public R0() {
        super(MutationPayload$Typeface.DEFAULT_INSTANCE);
    }

    public final R0 a(MutationPayload$FontStyle mutationPayload$FontStyle) {
        copyOnWrite();
        ((MutationPayload$Typeface) this.instance).setStyle(mutationPayload$FontStyle);
        return this;
    }

    public final void b(String str) {
        copyOnWrite();
        ((MutationPayload$Typeface) this.instance).setFamilyName(str);
    }

    public final void c(String str) {
        copyOnWrite();
        ((MutationPayload$Typeface) this.instance).setFullName(str);
    }

    public final void d(String str) {
        copyOnWrite();
        ((MutationPayload$Typeface) this.instance).setPostscriptName(str);
    }

    public final void a(double d9) {
        copyOnWrite();
        ((MutationPayload$Typeface) this.instance).setCollectionIndex(d9);
    }

    public final void b(float f9) {
        copyOnWrite();
        ((MutationPayload$Typeface) this.instance).setSlantValue(f9);
    }

    public final void c(float f9) {
        copyOnWrite();
        ((MutationPayload$Typeface) this.instance).setWeightValue(f9);
    }

    public final void d(float f9) {
        copyOnWrite();
        ((MutationPayload$Typeface) this.instance).setWidthValue(f9);
    }

    public final void a(ArrayList arrayList) {
        copyOnWrite();
        ((MutationPayload$Typeface) this.instance).addAllCoordinates(arrayList);
    }

    public final void b(double d9) {
        copyOnWrite();
        ((MutationPayload$Typeface) this.instance).setPalleteIndex(d9);
    }

    public final void a(String str) {
        copyOnWrite();
        ((MutationPayload$Typeface) this.instance).setDataHash(str);
    }

    public final void a(float f9) {
        copyOnWrite();
        ((MutationPayload$Typeface) this.instance).setItalicValue(f9);
    }
}
