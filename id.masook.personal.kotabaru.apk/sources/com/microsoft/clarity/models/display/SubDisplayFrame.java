package com.microsoft.clarity.models.display;

import A1.c;
import I7.n;
import I7.o;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.models.display.blobs.TextBlob;
import com.microsoft.clarity.models.display.commands.DisplayCommand;
import com.microsoft.clarity.models.display.common.Vertices;
import com.microsoft.clarity.models.display.images.Image;
import com.microsoft.clarity.models.display.paints.Paint;
import com.microsoft.clarity.models.display.paths.Path;
import com.microsoft.clarity.models.display.typefaces.Typeface;
import com.microsoft.clarity.protomodels.mutationpayload.C0814u;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayFrameV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class SubDisplayFrame implements IProtoModel<MutationPayload$DisplayFrameV2> {
    private List<? extends DisplayCommand> commands;
    private List<Image> images;
    private final List<Paint> paints;
    private final List<Path> paths;
    private final List<SubDisplayFrame> subDisplayFrames;
    private List<TextBlob> textBlobs;
    private List<Typeface> typefaces;
    private final List<Vertices> vertices;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public SubDisplayFrame(com.microsoft.clarity.m.C0774a r11) {
        /*
            r10 = this;
            java.lang.String r0 = "parseResult"
            kotlin.jvm.internal.k.f(r11, r0)
            java.util.List r2 = r11.f15162a
            java.util.List r3 = r11.f15163b
            java.util.List r4 = r11.f15164c
            java.util.List r5 = r11.f15165d
            java.util.List r6 = r11.f15166e
            java.util.ArrayList r7 = r11.f15167f
            java.util.List r8 = r11.f15168g
            java.util.ArrayList r11 = r11.f15169h
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = I7.o.L(r11)
            r0.<init>(r1)
            java.util.Iterator r11 = r11.iterator()
        L_0x0022:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L_0x0037
            java.lang.Object r1 = r11.next()
            com.microsoft.clarity.m.a r1 = (com.microsoft.clarity.m.C0774a) r1
            com.microsoft.clarity.models.display.SubDisplayFrame r9 = new com.microsoft.clarity.models.display.SubDisplayFrame
            r9.<init>(r1)
            r0.add(r9)
            goto L_0x0022
        L_0x0037:
            java.util.ArrayList r9 = I7.n.q0(r0)
            r1 = r10
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.models.display.SubDisplayFrame.<init>(com.microsoft.clarity.m.a):void");
    }

    public static /* synthetic */ SubDisplayFrame copy$default(SubDisplayFrame subDisplayFrame, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, int i6, Object obj) {
        SubDisplayFrame subDisplayFrame2 = subDisplayFrame;
        int i9 = i6;
        return subDisplayFrame.copy((i9 & 1) != 0 ? subDisplayFrame2.commands : list, (i9 & 2) != 0 ? subDisplayFrame2.typefaces : list2, (i9 & 4) != 0 ? subDisplayFrame2.images : list3, (i9 & 8) != 0 ? subDisplayFrame2.textBlobs : list4, (i9 & 16) != 0 ? subDisplayFrame2.vertices : list5, (i9 & 32) != 0 ? subDisplayFrame2.paints : list6, (i9 & 64) != 0 ? subDisplayFrame2.paths : list7, (i9 & 128) != 0 ? subDisplayFrame2.subDisplayFrames : list8);
    }

    public final List<DisplayCommand> component1() {
        return this.commands;
    }

    public final List<Typeface> component2() {
        return this.typefaces;
    }

    public final List<Image> component3() {
        return this.images;
    }

    public final List<TextBlob> component4() {
        return this.textBlobs;
    }

    public final List<Vertices> component5() {
        return this.vertices;
    }

    public final List<Paint> component6() {
        return this.paints;
    }

    public final List<Path> component7() {
        return this.paths;
    }

    public final List<SubDisplayFrame> component8() {
        return this.subDisplayFrames;
    }

    public final SubDisplayFrame copy(List<? extends DisplayCommand> list, List<Typeface> list2, List<Image> list3, List<TextBlob> list4, List<Vertices> list5, List<Paint> list6, List<Path> list7, List<SubDisplayFrame> list8) {
        k.f(list, "commands");
        k.f(list2, "typefaces");
        k.f(list3, "images");
        k.f(list4, "textBlobs");
        k.f(list5, "vertices");
        List<Paint> list9 = list6;
        k.f(list9, "paints");
        List<Path> list10 = list7;
        k.f(list10, "paths");
        List<SubDisplayFrame> list11 = list8;
        k.f(list11, "subDisplayFrames");
        return new SubDisplayFrame(list, list2, list3, list4, list5, list9, list10, list11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubDisplayFrame)) {
            return false;
        }
        SubDisplayFrame subDisplayFrame = (SubDisplayFrame) obj;
        return k.a(this.commands, subDisplayFrame.commands) && k.a(this.typefaces, subDisplayFrame.typefaces) && k.a(this.images, subDisplayFrame.images) && k.a(this.textBlobs, subDisplayFrame.textBlobs) && k.a(this.vertices, subDisplayFrame.vertices) && k.a(this.paints, subDisplayFrame.paints) && k.a(this.paths, subDisplayFrame.paths) && k.a(this.subDisplayFrames, subDisplayFrame.subDisplayFrames);
    }

    public final List<DisplayCommand> getCommands() {
        return this.commands;
    }

    public final List<Image> getImages() {
        return this.images;
    }

    public final List<Paint> getPaints() {
        return this.paints;
    }

    public final List<Path> getPaths() {
        return this.paths;
    }

    public final List<SubDisplayFrame> getSubDisplayFrames() {
        return this.subDisplayFrames;
    }

    public final List<TextBlob> getTextBlobs() {
        return this.textBlobs;
    }

    public final List<Typeface> getTypefaces() {
        return this.typefaces;
    }

    public final List<Vertices> getVertices() {
        return this.vertices;
    }

    public int hashCode() {
        return this.subDisplayFrames.hashCode() + c.e(this.paths, c.e(this.paints, c.e(this.vertices, c.e(this.textBlobs, c.e(this.images, c.e(this.typefaces, this.commands.hashCode() * 31, 31), 31), 31), 31), 31), 31);
    }

    public final void setCommands(List<? extends DisplayCommand> list) {
        k.f(list, "<set-?>");
        this.commands = list;
    }

    public final void setImages(List<Image> list) {
        k.f(list, "<set-?>");
        this.images = list;
    }

    public final void setTextBlobs(List<TextBlob> list) {
        k.f(list, "<set-?>");
        this.textBlobs = list;
    }

    public final void setTypefaces(List<Typeface> list) {
        k.f(list, "<set-?>");
        this.typefaces = list;
    }

    public String toString() {
        return "SubDisplayFrame(commands=" + this.commands + ", typefaces=" + this.typefaces + ", images=" + this.images + ", textBlobs=" + this.textBlobs + ", vertices=" + this.vertices + ", paints=" + this.paints + ", paths=" + this.paths + ", subDisplayFrames=" + this.subDisplayFrames + ')';
    }

    public MutationPayload$DisplayFrameV2 toProtobufInstance() {
        C0814u newBuilder = MutationPayload$DisplayFrameV2.newBuilder();
        List<? extends DisplayCommand> list = this.commands;
        ArrayList arrayList = new ArrayList(o.L(list));
        for (DisplayCommand protobufInstance : list) {
            arrayList.add((MutationPayload$DisplayCommandV2) protobufInstance.toProtobufInstance());
        }
        C0814u a3 = newBuilder.a(arrayList);
        List<Typeface> list2 = this.typefaces;
        ArrayList arrayList2 = new ArrayList(o.L(list2));
        for (Typeface protobufInstance2 : list2) {
            arrayList2.add(protobufInstance2.toProtobufInstance());
        }
        C0814u b9 = a3.b(arrayList2);
        List<Image> list3 = this.images;
        ArrayList arrayList3 = new ArrayList(o.L(list3));
        for (Image protobufInstance3 : list3) {
            arrayList3.add(protobufInstance3.toProtobufInstance());
        }
        C0814u a7 = b9.a(n.p0(arrayList3));
        List<TextBlob> list4 = this.textBlobs;
        ArrayList arrayList4 = new ArrayList(o.L(list4));
        for (TextBlob protobufInstance4 : list4) {
            arrayList4.add(protobufInstance4.toProtobufInstance());
        }
        C0814u e9 = a7.e(n.p0(arrayList4));
        List<Vertices> list5 = this.vertices;
        ArrayList arrayList5 = new ArrayList(o.L(list5));
        for (Vertices protobufInstance5 : list5) {
            arrayList5.add(protobufInstance5.toProtobufInstance());
        }
        C0814u f9 = e9.f(n.p0(arrayList5));
        List<Paint> list6 = this.paints;
        ArrayList arrayList6 = new ArrayList(o.L(list6));
        for (Paint protobufInstance6 : list6) {
            arrayList6.add(protobufInstance6.toProtobufInstance());
        }
        C0814u b10 = f9.b(n.p0(arrayList6));
        List<Path> list7 = this.paths;
        ArrayList arrayList7 = new ArrayList(o.L(list7));
        for (Path protobufInstance7 : list7) {
            arrayList7.add(protobufInstance7.toProtobufInstance());
        }
        C0814u c9 = b10.c(n.p0(arrayList7));
        List<SubDisplayFrame> list8 = this.subDisplayFrames;
        ArrayList arrayList8 = new ArrayList(o.L(list8));
        for (SubDisplayFrame protobufInstance8 : list8) {
            arrayList8.add(protobufInstance8.toProtobufInstance());
        }
        C0656b0 build = c9.d(n.p0(arrayList8)).build();
        k.e(build, "builder.build()");
        return (MutationPayload$DisplayFrameV2) build;
    }

    public SubDisplayFrame(List<? extends DisplayCommand> list, List<Typeface> list2, List<Image> list3, List<TextBlob> list4, List<Vertices> list5, List<Paint> list6, List<Path> list7, List<SubDisplayFrame> list8) {
        k.f(list, "commands");
        k.f(list2, "typefaces");
        k.f(list3, "images");
        k.f(list4, "textBlobs");
        k.f(list5, "vertices");
        k.f(list6, "paints");
        k.f(list7, "paths");
        k.f(list8, "subDisplayFrames");
        this.commands = list;
        this.typefaces = list2;
        this.images = list3;
        this.textBlobs = list4;
        this.vertices = list5;
        this.paints = list6;
        this.paths = list7;
        this.subDisplayFrames = list8;
    }
}
