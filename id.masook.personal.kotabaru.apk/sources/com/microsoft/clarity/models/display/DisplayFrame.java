package com.microsoft.clarity.models.display;

import A1.c;
import I7.o;
import V7.l;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.j.a;
import com.microsoft.clarity.models.IProtoPageEventModel;
import com.microsoft.clarity.models.display.blobs.TextBlob;
import com.microsoft.clarity.models.display.commands.DisplayCommand;
import com.microsoft.clarity.models.display.common.Vertices;
import com.microsoft.clarity.models.display.images.Image;
import com.microsoft.clarity.models.display.paints.Paint;
import com.microsoft.clarity.models.display.paths.Path;
import com.microsoft.clarity.models.display.typefaces.Typeface;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.models.viewhierarchy.ViewHierarchy;
import com.microsoft.clarity.protomodels.mutationpayload.C0814u;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommandV2;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayFrameV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;

public final class DisplayFrame implements IProtoPageEventModel<MutationPayload$DisplayFrameV2>, IDisplayFrame {
    private List<? extends DisplayCommand> commands;
    private final float density;
    private final l forceStartNewSessionCallback;
    private List<Image> images;
    private final boolean isForceStartNewSessionFirstFrame;
    private final boolean isKeyFrame;
    private final boolean isNewPageFirstFrame;
    private final int keyboardHeight;
    private List<Paint> paints;
    private final List<Path> paths;
    private final int screenHeight;
    private final ScreenMetadata screenMetadata;
    private final int screenWidth;
    private final List<SubDisplayFrame> subDisplayFrames;
    private final int systemBackgroundColor;
    private List<TextBlob> textBlobs;
    private final long timestamp;
    private List<Typeface> typefaces;
    private final List<Vertices> vertices;
    private final ViewHierarchy viewHierarchy;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public DisplayFrame(long r25, boolean r27, com.microsoft.clarity.models.viewhierarchy.ViewHierarchy r28, com.microsoft.clarity.models.observers.ScreenMetadata r29, int r30, int r31, int r32, int r33, float r34, boolean r35, V7.l r36, boolean r37, com.microsoft.clarity.m.C0774a r38) {
        /*
            r24 = this;
            r0 = r38
            java.lang.String r1 = "viewHierarchy"
            r6 = r28
            kotlin.jvm.internal.k.f(r6, r1)
            java.lang.String r1 = "screenMetadata"
            r7 = r29
            kotlin.jvm.internal.k.f(r7, r1)
            java.lang.String r1 = "parseResult"
            kotlin.jvm.internal.k.f(r0, r1)
            java.util.List r1 = r0.f15162a
            java.util.List r15 = r0.f15163b
            java.util.List r14 = r0.f15164c
            java.util.List r13 = r0.f15165d
            java.util.List r12 = r0.f15166e
            java.util.ArrayList r11 = r0.f15167f
            java.util.List r10 = r0.f15168g
            java.util.ArrayList r0 = r0.f15169h
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = I7.o.L(r0)
            r2.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L_0x0032:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0047
            java.lang.Object r3 = r0.next()
            com.microsoft.clarity.m.a r3 = (com.microsoft.clarity.m.C0774a) r3
            com.microsoft.clarity.models.display.SubDisplayFrame r4 = new com.microsoft.clarity.models.display.SubDisplayFrame
            r4.<init>(r3)
            r2.add(r4)
            goto L_0x0032
        L_0x0047:
            java.util.ArrayList r23 = I7.n.q0(r2)
            r2 = r24
            r3 = r25
            r5 = r27
            r6 = r28
            r7 = r29
            r8 = r30
            r9 = r31
            r0 = r10
            r10 = r32
            r21 = r11
            r11 = r33
            r20 = r12
            r12 = r34
            r19 = r13
            r13 = r35
            r18 = r14
            r14 = r36
            r17 = r15
            r15 = r37
            r16 = r1
            r22 = r0
            r2.<init>(r3, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.models.display.DisplayFrame.<init>(long, boolean, com.microsoft.clarity.models.viewhierarchy.ViewHierarchy, com.microsoft.clarity.models.observers.ScreenMetadata, int, int, int, int, float, boolean, V7.l, boolean, com.microsoft.clarity.m.a):void");
    }

    public static /* synthetic */ DisplayFrame copy$default(DisplayFrame displayFrame, long j, boolean z9, ViewHierarchy viewHierarchy2, ScreenMetadata screenMetadata2, int i6, int i9, int i10, int i11, float f9, boolean z10, l lVar, boolean z11, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, int i12, Object obj) {
        DisplayFrame displayFrame2 = displayFrame;
        int i13 = i12;
        return displayFrame.copy((i13 & 1) != 0 ? displayFrame.getTimestamp() : j, (i13 & 2) != 0 ? displayFrame2.isKeyFrame : z9, (i13 & 4) != 0 ? displayFrame2.viewHierarchy : viewHierarchy2, (i13 & 8) != 0 ? displayFrame.getScreenMetadata() : screenMetadata2, (i13 & 16) != 0 ? displayFrame2.screenWidth : i6, (i13 & 32) != 0 ? displayFrame2.screenHeight : i9, (i13 & 64) != 0 ? displayFrame2.keyboardHeight : i10, (i13 & 128) != 0 ? displayFrame2.systemBackgroundColor : i11, (i13 & 256) != 0 ? displayFrame2.density : f9, (i13 & 512) != 0 ? displayFrame2.isForceStartNewSessionFirstFrame : z10, (i13 & 1024) != 0 ? displayFrame2.forceStartNewSessionCallback : lVar, (i13 & 2048) != 0 ? displayFrame2.isNewPageFirstFrame : z11, (i13 & 4096) != 0 ? displayFrame2.commands : list, (i13 & 8192) != 0 ? displayFrame2.typefaces : list2, (i13 & 16384) != 0 ? displayFrame2.images : list3, (i13 & 32768) != 0 ? displayFrame2.textBlobs : list4, (i13 & 65536) != 0 ? displayFrame2.vertices : list5, (i13 & 131072) != 0 ? displayFrame2.paints : list6, (i13 & 262144) != 0 ? displayFrame2.paths : list7, (i13 & 524288) != 0 ? displayFrame2.subDisplayFrames : list8);
    }

    public final long component1() {
        return getTimestamp();
    }

    public final boolean component10() {
        return this.isForceStartNewSessionFirstFrame;
    }

    public final l component11() {
        return this.forceStartNewSessionCallback;
    }

    public final boolean component12() {
        return this.isNewPageFirstFrame;
    }

    public final List<DisplayCommand> component13() {
        return this.commands;
    }

    public final List<Typeface> component14() {
        return this.typefaces;
    }

    public final List<Image> component15() {
        return this.images;
    }

    public final List<TextBlob> component16() {
        return this.textBlobs;
    }

    public final List<Vertices> component17() {
        return this.vertices;
    }

    public final List<Paint> component18() {
        return this.paints;
    }

    public final List<Path> component19() {
        return this.paths;
    }

    public final boolean component2() {
        return this.isKeyFrame;
    }

    public final List<SubDisplayFrame> component20() {
        return this.subDisplayFrames;
    }

    public final ViewHierarchy component3() {
        return this.viewHierarchy;
    }

    public final ScreenMetadata component4() {
        return getScreenMetadata();
    }

    public final int component5() {
        return this.screenWidth;
    }

    public final int component6() {
        return this.screenHeight;
    }

    public final int component7() {
        return this.keyboardHeight;
    }

    public final int component8() {
        return this.systemBackgroundColor;
    }

    public final float component9() {
        return this.density;
    }

    public final DisplayFrame copy(long j, boolean z9, ViewHierarchy viewHierarchy2, ScreenMetadata screenMetadata2, int i6, int i9, int i10, int i11, float f9, boolean z10, l lVar, boolean z11, List<? extends DisplayCommand> list, List<Typeface> list2, List<Image> list3, List<TextBlob> list4, List<Vertices> list5, List<Paint> list6, List<Path> list7, List<SubDisplayFrame> list8) {
        long j5 = j;
        k.f(viewHierarchy2, "viewHierarchy");
        k.f(screenMetadata2, "screenMetadata");
        k.f(list, "commands");
        k.f(list2, "typefaces");
        k.f(list3, "images");
        k.f(list4, "textBlobs");
        k.f(list5, "vertices");
        k.f(list6, "paints");
        k.f(list7, "paths");
        k.f(list8, "subDisplayFrames");
        return new DisplayFrame(j, z9, viewHierarchy2, screenMetadata2, i6, i9, i10, i11, f9, z10, lVar, z11, list, list2, list3, list4, list5, list6, list7, list8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisplayFrame)) {
            return false;
        }
        DisplayFrame displayFrame = (DisplayFrame) obj;
        return getTimestamp() == displayFrame.getTimestamp() && this.isKeyFrame == displayFrame.isKeyFrame && k.a(this.viewHierarchy, displayFrame.viewHierarchy) && k.a(getScreenMetadata(), displayFrame.getScreenMetadata()) && this.screenWidth == displayFrame.screenWidth && this.screenHeight == displayFrame.screenHeight && this.keyboardHeight == displayFrame.keyboardHeight && this.systemBackgroundColor == displayFrame.systemBackgroundColor && Float.compare(this.density, displayFrame.density) == 0 && this.isForceStartNewSessionFirstFrame == displayFrame.isForceStartNewSessionFirstFrame && k.a(this.forceStartNewSessionCallback, displayFrame.forceStartNewSessionCallback) && this.isNewPageFirstFrame == displayFrame.isNewPageFirstFrame && k.a(this.commands, displayFrame.commands) && k.a(this.typefaces, displayFrame.typefaces) && k.a(this.images, displayFrame.images) && k.a(this.textBlobs, displayFrame.textBlobs) && k.a(this.vertices, displayFrame.vertices) && k.a(this.paints, displayFrame.paints) && k.a(this.paths, displayFrame.paths) && k.a(this.subDisplayFrames, displayFrame.subDisplayFrames);
    }

    public final List<DisplayCommand> getCommands() {
        return this.commands;
    }

    public final float getDensity() {
        return this.density;
    }

    public final l getForceStartNewSessionCallback() {
        return this.forceStartNewSessionCallback;
    }

    public final List<Image> getImages() {
        return this.images;
    }

    public final int getKeyboardHeight() {
        return this.keyboardHeight;
    }

    public final List<Paint> getPaints() {
        return this.paints;
    }

    public final List<Path> getPaths() {
        return this.paths;
    }

    public final int getScreenHeight() {
        return this.screenHeight;
    }

    public ScreenMetadata getScreenMetadata() {
        return this.screenMetadata;
    }

    public final int getScreenWidth() {
        return this.screenWidth;
    }

    public final List<SubDisplayFrame> getSubDisplayFrames() {
        return this.subDisplayFrames;
    }

    public final int getSystemBackgroundColor() {
        return this.systemBackgroundColor;
    }

    public final List<TextBlob> getTextBlobs() {
        return this.textBlobs;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public final List<Typeface> getTypefaces() {
        return this.typefaces;
    }

    public final List<Vertices> getVertices() {
        return this.vertices;
    }

    public final ViewHierarchy getViewHierarchy() {
        return this.viewHierarchy;
    }

    public int hashCode() {
        int i6;
        long timestamp2 = getTimestamp();
        int i9 = ((int) (timestamp2 ^ (timestamp2 >>> 32))) * 31;
        boolean z9 = this.isKeyFrame;
        boolean z10 = true;
        if (z9) {
            z9 = true;
        }
        int hashCode = this.viewHierarchy.hashCode();
        int hashCode2 = getScreenMetadata().hashCode();
        int i10 = this.screenWidth;
        int i11 = this.screenHeight;
        int i12 = this.keyboardHeight;
        int i13 = this.systemBackgroundColor;
        int a3 = a.a(this.density, (i13 + ((i12 + ((i11 + ((i10 + ((hashCode2 + ((hashCode + ((i9 + (z9 ? 1 : 0)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31);
        boolean z11 = this.isForceStartNewSessionFirstFrame;
        if (z11) {
            z11 = true;
        }
        int i14 = (a3 + (z11 ? 1 : 0)) * 31;
        l lVar = this.forceStartNewSessionCallback;
        if (lVar == null) {
            i6 = 0;
        } else {
            i6 = lVar.hashCode();
        }
        int i15 = (i14 + i6) * 31;
        boolean z12 = this.isNewPageFirstFrame;
        if (!z12) {
            z10 = z12;
        }
        return this.subDisplayFrames.hashCode() + c.e(this.paths, c.e(this.paints, c.e(this.vertices, c.e(this.textBlobs, c.e(this.images, c.e(this.typefaces, c.e(this.commands, (i15 + (z10 ? 1 : 0)) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final boolean isForceStartNewSessionFirstFrame() {
        return this.isForceStartNewSessionFirstFrame;
    }

    public final boolean isKeyFrame() {
        return this.isKeyFrame;
    }

    public final boolean isNewPageFirstFrame() {
        return this.isNewPageFirstFrame;
    }

    public final void setCommands(List<? extends DisplayCommand> list) {
        k.f(list, "<set-?>");
        this.commands = list;
    }

    public final void setImages(List<Image> list) {
        k.f(list, "<set-?>");
        this.images = list;
    }

    public final void setPaints(List<Paint> list) {
        k.f(list, "<set-?>");
        this.paints = list;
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
        return "DisplayFrame(timestamp=" + getTimestamp() + ", isKeyFrame=" + this.isKeyFrame + ", viewHierarchy=" + this.viewHierarchy + ", screenMetadata=" + getScreenMetadata() + ", screenWidth=" + this.screenWidth + ", screenHeight=" + this.screenHeight + ", keyboardHeight=" + this.keyboardHeight + ", systemBackgroundColor=" + this.systemBackgroundColor + ", density=" + this.density + ", isForceStartNewSessionFirstFrame=" + this.isForceStartNewSessionFirstFrame + ", forceStartNewSessionCallback=" + this.forceStartNewSessionCallback + ", isNewPageFirstFrame=" + this.isNewPageFirstFrame + ", commands=" + this.commands + ", typefaces=" + this.typefaces + ", images=" + this.images + ", textBlobs=" + this.textBlobs + ", vertices=" + this.vertices + ", paints=" + this.paints + ", paths=" + this.paths + ", subDisplayFrames=" + this.subDisplayFrames + ')';
    }

    public MutationPayload$DisplayFrameV2 toProtobufInstance(long j) {
        C0814u a3 = MutationPayload$DisplayFrameV2.newBuilder().a(((double) getTimestamp()) - ((double) j)).a(this.viewHierarchy.toProtobufInstance()).a(getScreenMetadata().getName()).a(getScreenMetadata().getActivityHashCode()).c(this.screenHeight).d(this.screenWidth).b(this.keyboardHeight).e(this.systemBackgroundColor).a(this.density);
        List<? extends DisplayCommand> list = this.commands;
        ArrayList arrayList = new ArrayList(o.L(list));
        for (DisplayCommand protobufInstance : list) {
            arrayList.add((MutationPayload$DisplayCommandV2) protobufInstance.toProtobufInstance());
        }
        C0814u a7 = a3.a(arrayList);
        List<Typeface> list2 = this.typefaces;
        ArrayList arrayList2 = new ArrayList(o.L(list2));
        for (Typeface protobufInstance2 : list2) {
            arrayList2.add(protobufInstance2.toProtobufInstance());
        }
        C0814u b9 = a7.b(arrayList2);
        List<Image> list3 = this.images;
        ArrayList arrayList3 = new ArrayList(o.L(list3));
        for (Image protobufInstance3 : list3) {
            arrayList3.add(protobufInstance3.toProtobufInstance());
        }
        C0814u a9 = b9.a((List) arrayList3);
        List<TextBlob> list4 = this.textBlobs;
        ArrayList arrayList4 = new ArrayList(o.L(list4));
        for (TextBlob protobufInstance4 : list4) {
            arrayList4.add(protobufInstance4.toProtobufInstance());
        }
        C0814u e9 = a9.e((List) arrayList4);
        List<Vertices> list5 = this.vertices;
        ArrayList arrayList5 = new ArrayList(o.L(list5));
        for (Vertices protobufInstance5 : list5) {
            arrayList5.add(protobufInstance5.toProtobufInstance());
        }
        C0814u f9 = e9.f(arrayList5);
        List<Paint> list6 = this.paints;
        ArrayList arrayList6 = new ArrayList(o.L(list6));
        for (Paint protobufInstance6 : list6) {
            arrayList6.add(protobufInstance6.toProtobufInstance());
        }
        C0814u b10 = f9.b((List) arrayList6);
        List<Path> list7 = this.paths;
        ArrayList arrayList7 = new ArrayList(o.L(list7));
        for (Path protobufInstance7 : list7) {
            arrayList7.add(protobufInstance7.toProtobufInstance());
        }
        C0814u c9 = b10.c((List) arrayList7);
        List<SubDisplayFrame> list8 = this.subDisplayFrames;
        ArrayList arrayList8 = new ArrayList(o.L(list8));
        for (SubDisplayFrame protobufInstance8 : list8) {
            arrayList8.add(protobufInstance8.toProtobufInstance());
        }
        C0656b0 build = c9.d((List) arrayList8).build();
        k.e(build, "newBuilder()\n           …) })\n            .build()");
        return (MutationPayload$DisplayFrameV2) build;
    }

    public DisplayFrame(long j, boolean z9, ViewHierarchy viewHierarchy2, ScreenMetadata screenMetadata2, int i6, int i9, int i10, int i11, float f9, boolean z10, l lVar, boolean z11, List<? extends DisplayCommand> list, List<Typeface> list2, List<Image> list3, List<TextBlob> list4, List<Vertices> list5, List<Paint> list6, List<Path> list7, List<SubDisplayFrame> list8) {
        ViewHierarchy viewHierarchy3 = viewHierarchy2;
        ScreenMetadata screenMetadata3 = screenMetadata2;
        List<? extends DisplayCommand> list9 = list;
        List<Typeface> list10 = list2;
        List<Image> list11 = list3;
        List<TextBlob> list12 = list4;
        List<Vertices> list13 = list5;
        List<Paint> list14 = list6;
        List<Path> list15 = list7;
        List<SubDisplayFrame> list16 = list8;
        k.f(viewHierarchy3, "viewHierarchy");
        k.f(screenMetadata3, "screenMetadata");
        k.f(list9, "commands");
        k.f(list10, "typefaces");
        k.f(list11, "images");
        k.f(list12, "textBlobs");
        k.f(list13, "vertices");
        k.f(list14, "paints");
        k.f(list15, "paths");
        k.f(list16, "subDisplayFrames");
        this.timestamp = j;
        this.isKeyFrame = z9;
        this.viewHierarchy = viewHierarchy3;
        this.screenMetadata = screenMetadata3;
        this.screenWidth = i6;
        this.screenHeight = i9;
        this.keyboardHeight = i10;
        this.systemBackgroundColor = i11;
        this.density = f9;
        this.isForceStartNewSessionFirstFrame = z10;
        this.forceStartNewSessionCallback = lVar;
        this.isNewPageFirstFrame = z11;
        this.commands = list9;
        this.typefaces = list10;
        this.images = list11;
        this.textBlobs = list12;
        this.vertices = list13;
        this.paints = list14;
        this.paths = list15;
        this.subDisplayFrames = list16;
    }
}
