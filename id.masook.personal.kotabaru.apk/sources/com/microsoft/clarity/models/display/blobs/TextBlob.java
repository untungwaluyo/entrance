package com.microsoft.clarity.models.display.blobs;

import I7.o;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.models.display.common.Rect;
import com.microsoft.clarity.protomodels.mutationpayload.M0;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$TextBlob;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class TextBlob implements IProtoModel<MutationPayload$TextBlob> {
    private final Rect bounds;
    private transient boolean masked;
    private final List<TextBlobRun> runs;
    private transient boolean sanitized;

    public TextBlob(Rect rect, List<TextBlobRun> list, boolean z9) {
        this.bounds = rect;
        this.runs = list;
        this.masked = z9;
    }

    public static /* synthetic */ TextBlob copy$default(TextBlob textBlob, Rect rect, List<TextBlobRun> list, boolean z9, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            rect = textBlob.bounds;
        }
        if ((i6 & 2) != 0) {
            list = textBlob.runs;
        }
        if ((i6 & 4) != 0) {
            z9 = textBlob.masked;
        }
        return textBlob.copy(rect, list, z9);
    }

    public final Rect component1() {
        return this.bounds;
    }

    public final List<TextBlobRun> component2() {
        return this.runs;
    }

    public final boolean component3() {
        return this.masked;
    }

    public final TextBlob copy(Rect rect, List<TextBlobRun> list, boolean z9) {
        return new TextBlob(rect, list, z9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextBlob)) {
            return false;
        }
        TextBlob textBlob = (TextBlob) obj;
        return k.a(this.bounds, textBlob.bounds) && k.a(this.runs, textBlob.runs) && this.masked == textBlob.masked;
    }

    public final Rect getBounds() {
        return this.bounds;
    }

    public final boolean getMasked() {
        return this.masked;
    }

    public final List<TextBlobRun> getRuns() {
        return this.runs;
    }

    public final boolean getSanitized() {
        return this.sanitized;
    }

    public int hashCode() {
        Rect rect = this.bounds;
        int i6 = 0;
        int hashCode = (rect == null ? 0 : rect.hashCode()) * 31;
        List<TextBlobRun> list = this.runs;
        if (list != null) {
            i6 = list.hashCode();
        }
        int i9 = (hashCode + i6) * 31;
        boolean z9 = this.masked;
        if (z9) {
            z9 = true;
        }
        return i9 + (z9 ? 1 : 0);
    }

    public final void setMasked(boolean z9) {
        this.masked = z9;
    }

    public final void setSanitized(boolean z9) {
        this.sanitized = z9;
    }

    public String toString() {
        return "TextBlob(bounds=" + this.bounds + ", runs=" + this.runs + ", masked=" + this.masked + ')';
    }

    public MutationPayload$TextBlob toProtobufInstance() {
        M0 newBuilder = MutationPayload$TextBlob.newBuilder();
        List<TextBlobRun> list = this.runs;
        if (list != null) {
            ArrayList arrayList = new ArrayList(o.L(list));
            for (TextBlobRun protobufInstance : list) {
                arrayList.add(protobufInstance.toProtobufInstance());
            }
            newBuilder.a(arrayList);
        }
        Rect rect = this.bounds;
        if (rect != null) {
            newBuilder.a(rect.toProtobufInstance());
        }
        C0656b0 build = newBuilder.build();
        k.e(build, "builder.build()");
        return (MutationPayload$TextBlob) build;
    }

    public TextBlob(Rect rect, List<TextBlobRun> list) {
        this(rect, list, false);
    }
}
