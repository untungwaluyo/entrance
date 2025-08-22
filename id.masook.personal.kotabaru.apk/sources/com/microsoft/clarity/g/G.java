package com.microsoft.clarity.g;

import com.microsoft.clarity.models.MaskingMode;
import com.microsoft.clarity.models.display.DisplayFrame;
import com.microsoft.clarity.models.display.common.ImageSize;
import com.microsoft.clarity.models.display.paints.Color4f;
import com.microsoft.clarity.models.display.paints.shaders.ImageShader;
import com.microsoft.clarity.q.a;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class G {

    /* renamed from: a  reason: collision with root package name */
    public final MaskingMode f14748a;

    /* renamed from: b  reason: collision with root package name */
    public final c0 f14749b;

    /* renamed from: c  reason: collision with root package name */
    public final Color4f f14750c = new Color4f(128.0f, 128.0f, 128.0f, 1.0f);

    public G(MaskingMode maskingMode, e0 e0Var) {
        k.f(maskingMode, "maskingMode");
        k.f(e0Var, "typefaceCollection");
        this.f14748a = maskingMode;
        this.f14749b = new c0(e0Var);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v4, resolved type: com.microsoft.clarity.models.MaskingMode} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v1, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: com.microsoft.clarity.models.MaskingMode} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v2, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v3, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v4, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v5, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v6, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v7, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v8, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v9, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v10, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v11, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v12, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v13, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v14, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v15, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v16, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v17, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v18, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v37, resolved type: com.microsoft.clarity.models.observers.FramePicture} */
    /* JADX WARNING: type inference failed for: r3v9 */
    /* JADX WARNING: type inference failed for: r3v10 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x0549 A[LOOP:8: B:163:0x0547->B:164:0x0549, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:201:0x0689  */
    /* JADX WARNING: Removed duplicated region for block: B:226:0x05d4 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0145  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.microsoft.clarity.models.observers.FramePicture r28, com.microsoft.clarity.models.display.DisplayFrame r29) {
        /*
            r27 = this;
            r1 = r27
            r2 = r29
            java.lang.String r0 = "framePicture"
            r3 = r28
            kotlin.jvm.internal.k.f(r3, r0)
            java.lang.String r0 = "frame"
            kotlin.jvm.internal.k.f(r2, r0)
            com.microsoft.clarity.models.LogLevel r0 = com.microsoft.clarity.q.l.f15423a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "Mask picture for "
            r0.<init>(r4)
            com.microsoft.clarity.models.observers.ScreenMetadata r4 = r28.getScreenMetadata()
            java.lang.String r4 = r4.getName()
            r0.append(r4)
            r4 = 35
            r0.append(r4)
            com.microsoft.clarity.models.observers.ScreenMetadata r3 = r28.getScreenMetadata()
            int r3 = r3.getActivityHashCode()
            r0.append(r3)
            r3 = 32
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.microsoft.clarity.q.l.b(r0)
            com.microsoft.clarity.models.viewhierarchy.ViewHierarchy r0 = r29.getViewHierarchy()
            com.microsoft.clarity.models.viewhierarchy.ViewNode r0 = r0.getRoot()
            boolean r0 = r0.isMasked()
            com.microsoft.clarity.models.MaskingMode r3 = r1.f14748a
            com.microsoft.clarity.models.viewhierarchy.ViewHierarchy r4 = r29.getViewHierarchy()
            java.util.Set r4 = r4.getMaskedViewRenderNodeIds()
            com.microsoft.clarity.models.viewhierarchy.ViewHierarchy r5 = r29.getViewHierarchy()
            java.util.Set r5 = r5.getUnmaskedViewRenderNodeIds()
            java.lang.String r6 = "maskingMode"
            kotlin.jvm.internal.k.f(r3, r6)
            java.lang.String r6 = "maskedViewRenderNodeIds"
            kotlin.jvm.internal.k.f(r4, r6)
            java.lang.String r6 = "unmaskedViewRenderNodeIds"
            kotlin.jvm.internal.k.f(r5, r6)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r6 = 1
            java.lang.Boolean[] r7 = new java.lang.Boolean[r6]
            r8 = 0
            r7[r8] = r0
            java.util.ArrayList r7 = V3.b.H(r7)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.List r0 = r29.getCommands()
            java.util.Iterator r11 = r0.iterator()
            r0 = 0
        L_0x008e:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto L_0x05dc
            java.lang.Object r12 = r11.next()
            com.microsoft.clarity.models.display.commands.DisplayCommand r12 = (com.microsoft.clarity.models.display.commands.DisplayCommand) r12
            boolean r14 = r12 instanceof com.microsoft.clarity.models.display.commands.DrawViewStartAnnotation
            if (r14 == 0) goto L_0x00cd
            r14 = r12
            com.microsoft.clarity.models.display.commands.DrawViewStartAnnotation r14 = (com.microsoft.clarity.models.display.commands.DrawViewStartAnnotation) r14
            int r14 = r14.getId()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r14)
            boolean r15 = r4.contains(r15)
            if (r15 == 0) goto L_0x00b5
            java.lang.Boolean r15 = java.lang.Boolean.TRUE
            r7.add(r15)
            goto L_0x00c4
        L_0x00b5:
            java.lang.Integer r15 = java.lang.Integer.valueOf(r14)
            boolean r15 = r5.contains(r15)
            if (r15 == 0) goto L_0x013d
            java.lang.Boolean r15 = java.lang.Boolean.FALSE
            r7.add(r15)
        L_0x00c4:
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            r9.add(r14)
            goto L_0x013d
        L_0x00cd:
            boolean r14 = r12 instanceof com.microsoft.clarity.models.display.commands.DrawViewEndAnnotation
            if (r14 == 0) goto L_0x00f9
            r14 = r12
            com.microsoft.clarity.models.display.commands.DrawViewEndAnnotation r14 = (com.microsoft.clarity.models.display.commands.DrawViewEndAnnotation) r14
            int r14 = r14.getId()
            boolean r15 = r9.isEmpty()
            if (r15 != 0) goto L_0x013d
            java.lang.Object r15 = I7.n.c0(r9)
            java.lang.Number r15 = (java.lang.Number) r15
            int r15 = r15.intValue()
            if (r15 != r14) goto L_0x013d
            int r14 = V3.b.s(r9)
            r9.remove(r14)
            int r14 = V3.b.s(r7)
            r7.remove(r14)
            goto L_0x013d
        L_0x00f9:
            boolean r14 = r12 instanceof com.microsoft.clarity.models.display.commands.ClipRect
            if (r14 == 0) goto L_0x013d
            r14 = r12
            com.microsoft.clarity.models.display.commands.ClipRect r14 = (com.microsoft.clarity.models.display.commands.ClipRect) r14
            java.lang.String r15 = "clipRect"
            kotlin.jvm.internal.k.f(r14, r15)
            com.microsoft.clarity.models.display.common.Rect r15 = r14.getRect()
            float r15 = r15.getRight()
            int r15 = (int) r15
            r13 = 999993(0xf4239, float:1.401289E-39)
            if (r15 != r13) goto L_0x0121
            com.microsoft.clarity.models.display.common.Rect r15 = r14.getRect()
            float r15 = r15.getBottom()
            int r15 = (int) r15
            if (r15 != r13) goto L_0x0121
            r0 = 1
            r13 = 1
            goto L_0x013f
        L_0x0121:
            com.microsoft.clarity.models.display.common.Rect r13 = r14.getRect()
            float r13 = r13.getRight()
            int r13 = (int) r13
            r15 = 999994(0xf423a, float:1.40129E-39)
            if (r13 != r15) goto L_0x013d
            com.microsoft.clarity.models.display.common.Rect r13 = r14.getRect()
            float r13 = r13.getBottom()
            int r13 = (int) r13
            if (r13 != r15) goto L_0x013d
            r0 = 1
            r13 = 0
            goto L_0x013f
        L_0x013d:
            r13 = r0
            r0 = 0
        L_0x013f:
            boolean r14 = r7.isEmpty()
            if (r14 != 0) goto L_0x05d4
            if (r13 == 0) goto L_0x0192
            if (r0 != 0) goto L_0x0192
            boolean r0 = r12 instanceof com.microsoft.clarity.models.display.commands.ClipRect
            if (r0 == 0) goto L_0x0192
            com.microsoft.clarity.models.display.commands.DrawImage r0 = new com.microsoft.clarity.models.display.commands.DrawImage
            java.lang.Integer r19 = java.lang.Integer.valueOf(r8)
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r14 = r0
            r14.<init>(r15, r16, r17, r18, r19)
            com.microsoft.clarity.models.display.commands.ClipRect r12 = (com.microsoft.clarity.models.display.commands.ClipRect) r12
            com.microsoft.clarity.models.display.common.Rect r14 = r12.getRect()
            float r14 = r14.getRight()
            int r14 = (int) r14
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            r0.setMaskedWidth(r14)
            com.microsoft.clarity.models.display.common.Rect r12 = r12.getRect()
            float r12 = r12.getBottom()
            int r12 = (int) r12
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r0.setMaskedHeight(r12)
            com.microsoft.clarity.models.display.paints.Color4f r12 = r1.f14750c
            r0.setMaskedColor(r12)
            r10.add(r0)
            r28 = r3
            r19 = r4
            r20 = r5
            r26 = r7
            goto L_0x05c5
        L_0x0192:
            java.lang.Object r0 = I7.n.c0(r7)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L_0x03de
            boolean r0 = r12 instanceof com.microsoft.clarity.models.display.commands.DrawTextBlob
            if (r0 == 0) goto L_0x01c9
            java.util.List r0 = r29.getTextBlobs()
            int r0 = r0.size()
            r14 = r12
            com.microsoft.clarity.models.display.commands.DrawTextBlob r14 = (com.microsoft.clarity.models.display.commands.DrawTextBlob) r14
            int r15 = r14.getBlobIndex()
            if (r15 < 0) goto L_0x01c9
            if (r15 >= r0) goto L_0x01c9
            java.util.List r0 = r29.getTextBlobs()
            int r14 = r14.getBlobIndex()
            java.lang.Object r0 = r0.get(r14)
            com.microsoft.clarity.models.display.blobs.TextBlob r0 = (com.microsoft.clarity.models.display.blobs.TextBlob) r0
            boolean r14 = r0.getMasked()
            if (r14 == 0) goto L_0x01cf
        L_0x01c9:
            r19 = r4
            r20 = r5
            goto L_0x0316
        L_0x01cf:
            r0.setMasked(r6)
            java.util.List r0 = r0.getRuns()
            kotlin.jvm.internal.k.c(r0)
            java.util.Iterator r0 = r0.iterator()
        L_0x01dd:
            boolean r14 = r0.hasNext()
            if (r14 == 0) goto L_0x01c9
            java.lang.Object r14 = r0.next()
            com.microsoft.clarity.models.display.blobs.TextBlobRun r14 = (com.microsoft.clarity.models.display.blobs.TextBlobRun) r14
            r15 = 0
            r14.setGlyphs(r15)
            java.lang.String r15 = ""
            r14.setText(r15)
            java.util.List r15 = r14.getPositions()
            kotlin.jvm.internal.k.c(r15)
            int r15 = r15.size()
            if (r15 > r6) goto L_0x0200
            goto L_0x01dd
        L_0x0200:
            java.util.List r15 = r14.getPositions()
            kotlin.jvm.internal.k.c(r15)
            java.util.Iterator r15 = r15.iterator()
            boolean r16 = r15.hasNext()
            if (r16 == 0) goto L_0x0310
            java.lang.Object r16 = r15.next()
            r6 = r16
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r6 = r6.get(r8)
            java.lang.Number r6 = (java.lang.Number) r6
            float r6 = r6.floatValue()
        L_0x0223:
            boolean r16 = r15.hasNext()
            if (r16 == 0) goto L_0x0244
            java.lang.Object r16 = r15.next()
            r18 = r0
            r0 = r16
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = r0.get(r8)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r6 = java.lang.Math.max(r6, r0)
            r0 = r18
            goto L_0x0223
        L_0x0244:
            r18 = r0
            java.util.List r0 = r14.getPositions()
            kotlin.jvm.internal.k.c(r0)
            java.util.Iterator r0 = r0.iterator()
            boolean r15 = r0.hasNext()
            if (r15 == 0) goto L_0x030a
            java.lang.Object r15 = r0.next()
            java.util.List r15 = (java.util.List) r15
            java.lang.Object r15 = r15.get(r8)
            java.lang.Number r15 = (java.lang.Number) r15
            float r15 = r15.floatValue()
        L_0x0267:
            boolean r16 = r0.hasNext()
            if (r16 == 0) goto L_0x0288
            java.lang.Object r16 = r0.next()
            r19 = r0
            r0 = r16
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = r0.get(r8)
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r15 = java.lang.Math.min(r15, r0)
            r0 = r19
            goto L_0x0267
        L_0x0288:
            float r6 = r6 - r15
            java.util.List r0 = r14.getPositions()
            kotlin.jvm.internal.k.c(r0)
            int r0 = r0.size()
            r15 = 1
            int r0 = r0 - r15
            float r0 = (float) r0
            float r6 = r6 / r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r15 = r14.getPositions()
            kotlin.jvm.internal.k.c(r15)
            int r15 = r15.size()
        L_0x02a8:
            if (r8 >= r15) goto L_0x02fd
            r19 = r4
            java.util.List r4 = r14.getPositions()
            kotlin.jvm.internal.k.c(r4)
            r20 = r5
            r5 = 0
            java.lang.Object r4 = r4.get(r5)
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r4 = r4.get(r5)
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            float r5 = (float) r8
            float r5 = r5 * r6
            float r5 = r5 + r4
            java.lang.Float r4 = java.lang.Float.valueOf(r5)
            java.util.List r5 = r14.getPositions()
            kotlin.jvm.internal.k.c(r5)
            java.lang.Object r5 = r5.get(r8)
            java.util.List r5 = (java.util.List) r5
            r21 = r6
            r6 = 1
            java.lang.Object r5 = r5.get(r6)
            java.lang.Float r5 = (java.lang.Float) r5
            r6 = 2
            java.lang.Float[] r6 = new java.lang.Float[r6]
            r16 = 0
            r6[r16] = r4
            r4 = 1
            r6[r4] = r5
            java.util.List r5 = V3.b.G(r6)
            r0.add(r5)
            int r8 = r8 + r4
            r4 = r19
            r5 = r20
            r6 = r21
            goto L_0x02a8
        L_0x02fd:
            r19 = r4
            r20 = r5
            r14.setPositions(r0)
            r0 = r18
            r6 = 1
            r8 = 0
            goto L_0x01dd
        L_0x030a:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L_0x0310:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            r0.<init>()
            throw r0
        L_0x0316:
            boolean r0 = r12 instanceof com.microsoft.clarity.models.display.commands.DrawImageBase
            if (r0 == 0) goto L_0x0378
            r0 = r12
            com.microsoft.clarity.models.display.commands.DrawImageBase r0 = (com.microsoft.clarity.models.display.commands.DrawImageBase) r0
            java.lang.Integer r4 = r0.getImageIndex()
            kotlin.jvm.internal.k.c(r4)
            int r4 = r4.intValue()
            if (r4 < 0) goto L_0x0378
            java.util.List r5 = r29.getImages()
            int r5 = r5.size()
            if (r4 >= r5) goto L_0x0378
            java.util.List r5 = r29.getImages()
            java.lang.Object r4 = r5.get(r4)
            com.microsoft.clarity.models.display.images.Image r4 = (com.microsoft.clarity.models.display.images.Image) r4
            byte[] r4 = r4.getData()
            if (r4 == 0) goto L_0x0378
            int r5 = r4.length
            if (r5 != 0) goto L_0x0348
            goto L_0x0378
        L_0x0348:
            com.microsoft.clarity.models.display.common.ImageSize r5 = new com.microsoft.clarity.models.display.common.ImageSize
            r6 = 16
            int r6 = com.microsoft.clarity.q.a.a(r4, r6)
            r8 = 20
            int r4 = com.microsoft.clarity.q.a.a(r4, r8)
            r15 = 0
            r5.<init>(r6, r4, r15)
            com.microsoft.clarity.models.display.paints.Color4f r4 = r1.f14750c
            r0.setMaskedColor(r4)
            int r4 = r5.m6getWidthpVg5ArA()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0.setMaskedWidth(r4)
            int r4 = r5.m5getHeightpVg5ArA()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0.setMaskedHeight(r4)
            r0.setImageIndex(r15)
        L_0x0378:
            boolean r0 = r12 instanceof com.microsoft.clarity.models.display.commands.PaintableCommand
            if (r0 == 0) goto L_0x03e2
            r0 = r12
            com.microsoft.clarity.models.display.commands.PaintableCommand r0 = (com.microsoft.clarity.models.display.commands.PaintableCommand) r0
            java.lang.Integer r0 = r0.getPaintIndex()
            if (r0 == 0) goto L_0x03e2
            java.util.List r4 = r29.getPaints()
            a8.c r4 = V3.b.o(r4)
            int r5 = r0.intValue()
            boolean r4 = r4.a(r5)
            if (r4 != 0) goto L_0x0398
            goto L_0x03e2
        L_0x0398:
            java.util.List r4 = r29.getPaints()
            int r0 = r0.intValue()
            java.lang.Object r0 = r4.get(r0)
            com.microsoft.clarity.models.display.paints.Paint r0 = (com.microsoft.clarity.models.display.paints.Paint) r0
            com.microsoft.clarity.models.display.paints.shaders.Shader r4 = r0.getShader()
            boolean r4 = r4 instanceof com.microsoft.clarity.models.display.paints.shaders.ImageShader
            if (r4 == 0) goto L_0x03b8
            com.microsoft.clarity.models.display.paints.shaders.Shader r0 = r0.getShader()
            com.microsoft.clarity.models.display.paints.shaders.ImageShader r0 = (com.microsoft.clarity.models.display.paints.shaders.ImageShader) r0
            r1.a((com.microsoft.clarity.models.display.paints.shaders.ImageShader) r0, (com.microsoft.clarity.models.display.DisplayFrame) r2)
            goto L_0x03e2
        L_0x03b8:
            com.microsoft.clarity.models.display.paints.shaders.Shader r4 = r0.getShader()
            boolean r4 = r4 instanceof com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader
            if (r4 == 0) goto L_0x03e2
            com.microsoft.clarity.models.display.paints.shaders.Shader r4 = r0.getShader()
            com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader r4 = (com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader) r4
            com.microsoft.clarity.models.display.paints.shaders.Shader r4 = r4.getShader()
            boolean r4 = r4 instanceof com.microsoft.clarity.models.display.paints.shaders.ImageShader
            if (r4 == 0) goto L_0x03e2
            com.microsoft.clarity.models.display.paints.shaders.Shader r0 = r0.getShader()
            com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader r0 = (com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader) r0
            com.microsoft.clarity.models.display.paints.shaders.Shader r0 = r0.getShader()
            com.microsoft.clarity.models.display.paints.shaders.ImageShader r0 = (com.microsoft.clarity.models.display.paints.shaders.ImageShader) r0
            r1.a((com.microsoft.clarity.models.display.paints.shaders.ImageShader) r0, (com.microsoft.clarity.models.display.DisplayFrame) r2)
            goto L_0x03e2
        L_0x03de:
            r19 = r4
            r20 = r5
        L_0x03e2:
            com.microsoft.clarity.models.MaskingMode r0 = com.microsoft.clarity.models.MaskingMode.Balanced
            if (r3 != r0) goto L_0x0424
            int r0 = r7.size()
            r4 = 1
            if (r0 != r4) goto L_0x0424
            boolean r0 = r12 instanceof com.microsoft.clarity.models.display.commands.DrawTextBlob
            if (r0 == 0) goto L_0x0424
            java.util.List r0 = r29.getTextBlobs()
            int r0 = r0.size()
            r4 = r12
            com.microsoft.clarity.models.display.commands.DrawTextBlob r4 = (com.microsoft.clarity.models.display.commands.DrawTextBlob) r4
            int r5 = r4.getBlobIndex()
            if (r5 < 0) goto L_0x0424
            if (r5 >= r0) goto L_0x0424
            com.microsoft.clarity.g.c0 r5 = r1.f14749b
            int r0 = r4.getBlobIndex()
            r5.getClass()
            java.util.List r4 = r29.getTextBlobs()
            java.lang.Object r0 = r4.get(r0)
            r4 = r0
            com.microsoft.clarity.models.display.blobs.TextBlob r4 = (com.microsoft.clarity.models.display.blobs.TextBlob) r4
            boolean r0 = r4.getSanitized()
            if (r0 != 0) goto L_0x0424
            java.util.List r0 = r4.getRuns()
            if (r0 != 0) goto L_0x042a
        L_0x0424:
            r28 = r3
            r26 = r7
            goto L_0x05c2
        L_0x042a:
            java.util.List r0 = r4.getRuns()
            java.util.Iterator r6 = r0.iterator()
        L_0x0432:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x05ba
            java.lang.Object r0 = r6.next()
            r8 = r0
            com.microsoft.clarity.models.display.blobs.TextBlobRun r8 = (com.microsoft.clarity.models.display.blobs.TextBlobRun) r8
            java.util.List r0 = r8.getGlyphs()
            if (r0 != 0) goto L_0x0446
            goto L_0x0432
        L_0x0446:
            java.lang.Integer r0 = r8.getTypefaceIndex()
            if (r0 == 0) goto L_0x045e
            java.util.List r18 = r29.getTypefaces()
            a8.c r14 = V3.b.o(r18)
            int r15 = r0.intValue()
            boolean r14 = r14.a(r15)
            if (r14 != 0) goto L_0x0466
        L_0x045e:
            r28 = r3
            r25 = r6
            r26 = r7
            goto L_0x0580
        L_0x0466:
            java.util.List r14 = r29.getTypefaces()
            int r0 = r0.intValue()
            java.lang.Object r0 = r14.get(r0)
            r14 = r0
            com.microsoft.clarity.models.display.typefaces.Typeface r14 = (com.microsoft.clarity.models.display.typefaces.Typeface) r14
            com.microsoft.clarity.g.e0 r0 = r5.f14820a     // Catch:{ Exception -> 0x04fb }
            java.lang.String r15 = r14.getDataHash()     // Catch:{ Exception -> 0x04fb }
            kotlin.jvm.internal.k.c(r15)     // Catch:{ Exception -> 0x04fb }
            java.util.LinkedHashMap r0 = r0.f14830a     // Catch:{ Exception -> 0x04fb }
            java.lang.Object r0 = r0.get(r15)     // Catch:{ Exception -> 0x04fb }
            com.microsoft.clarity.g.d0 r0 = (com.microsoft.clarity.g.d0) r0     // Catch:{ Exception -> 0x04fb }
            kotlin.jvm.internal.k.c(r0)     // Catch:{ Exception -> 0x04fb }
            java.util.LinkedHashSet r15 = new java.util.LinkedHashSet     // Catch:{ Exception -> 0x04fb }
            r15.<init>()     // Catch:{ Exception -> 0x04fb }
            java.util.List r18 = r8.getGlyphs()     // Catch:{ Exception -> 0x04fb }
            kotlin.jvm.internal.k.c(r18)     // Catch:{ Exception -> 0x04fb }
            java.util.Iterator r18 = r18.iterator()     // Catch:{ Exception -> 0x04fb }
            r1 = 0
        L_0x049a:
            boolean r22 = r18.hasNext()     // Catch:{ Exception -> 0x04fb }
            if (r22 == 0) goto L_0x04ff
            r17 = 1
            int r22 = r1 + 1
            java.lang.Object r23 = r18.next()     // Catch:{ Exception -> 0x04fb }
            java.lang.Number r23 = (java.lang.Number) r23     // Catch:{ Exception -> 0x04fb }
            long r23 = r23.longValue()     // Catch:{ Exception -> 0x04fb }
            r28 = r3
            java.util.LinkedHashSet r3 = r0.f14826f     // Catch:{ Exception -> 0x04f7 }
            r25 = r6
            java.lang.Long r6 = java.lang.Long.valueOf(r23)     // Catch:{ Exception -> 0x04d5 }
            boolean r3 = r3.contains(r6)     // Catch:{ Exception -> 0x04d5 }
            if (r3 == 0) goto L_0x04d9
            java.util.List r3 = r8.getGlyphs()     // Catch:{ Exception -> 0x04d5 }
            kotlin.jvm.internal.k.c(r3)     // Catch:{ Exception -> 0x04d5 }
            r26 = r7
            long r6 = r0.f14829i     // Catch:{ Exception -> 0x04d1 }
            java.lang.Long r6 = java.lang.Long.valueOf(r6)     // Catch:{ Exception -> 0x04d1 }
            r3.set(r1, r6)     // Catch:{ Exception -> 0x04d1 }
            goto L_0x04ee
        L_0x04d1:
            r0 = move-exception
        L_0x04d2:
            r6 = 0
            goto L_0x053b
        L_0x04d5:
            r0 = move-exception
        L_0x04d6:
            r26 = r7
            goto L_0x04d2
        L_0x04d9:
            r26 = r7
            java.util.LinkedHashSet r3 = r0.f14828h     // Catch:{ Exception -> 0x04d1 }
            java.lang.Long r6 = java.lang.Long.valueOf(r23)     // Catch:{ Exception -> 0x04d1 }
            boolean r3 = r3.contains(r6)     // Catch:{ Exception -> 0x04d1 }
            if (r3 == 0) goto L_0x04ee
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ Exception -> 0x04d1 }
            r15.add(r1)     // Catch:{ Exception -> 0x04d1 }
        L_0x04ee:
            r3 = r28
            r1 = r22
            r6 = r25
            r7 = r26
            goto L_0x049a
        L_0x04f7:
            r0 = move-exception
        L_0x04f8:
            r25 = r6
            goto L_0x04d6
        L_0x04fb:
            r0 = move-exception
            r28 = r3
            goto L_0x04f8
        L_0x04ff:
            r28 = r3
            r25 = r6
            r26 = r7
            java.util.Iterator r1 = r15.iterator()     // Catch:{ Exception -> 0x04d1 }
        L_0x0509:
            boolean r3 = r1.hasNext()     // Catch:{ Exception -> 0x04d1 }
            if (r3 == 0) goto L_0x0531
            java.lang.Object r3 = r1.next()     // Catch:{ Exception -> 0x04d1 }
            java.lang.Number r3 = (java.lang.Number) r3     // Catch:{ Exception -> 0x04d1 }
            int r3 = r3.intValue()     // Catch:{ Exception -> 0x04d1 }
            r6 = 0
            com.microsoft.clarity.g.c0.a(r5, r8, r0, r3, r6)     // Catch:{ Exception -> 0x052f }
            r7 = 1
            int r3 = r3 + r7
            java.util.List r15 = r8.getGlyphs()     // Catch:{ Exception -> 0x052f }
            kotlin.jvm.internal.k.c(r15)     // Catch:{ Exception -> 0x052f }
            int r15 = r15.size()     // Catch:{ Exception -> 0x052f }
            int r15 = r15 - r7
            com.microsoft.clarity.g.c0.a(r5, r8, r0, r3, r15)     // Catch:{ Exception -> 0x052f }
            goto L_0x0509
        L_0x052f:
            r0 = move-exception
            goto L_0x053b
        L_0x0531:
            r1 = r27
            r3 = r28
            r6 = r25
            r7 = r26
            goto L_0x0432
        L_0x053b:
            java.util.List r1 = r8.getGlyphs()
            kotlin.jvm.internal.k.c(r1)
            int r1 = r1.size()
            r3 = 0
        L_0x0547:
            if (r3 >= r1) goto L_0x055d
            java.util.List r7 = r8.getGlyphs()
            kotlin.jvm.internal.k.c(r7)
            r15 = 0
            java.lang.Long r6 = java.lang.Long.valueOf(r15)
            r7.set(r3, r6)
            r6 = 1
            int r3 = r3 + r6
            r6 = 0
            goto L_0x0547
        L_0x055d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Sanitizing blob run failed (typeface: '"
            r1.<init>(r3)
            java.lang.String r3 = r14.getFamilyName()
            r1.append(r3)
            java.lang.String r3 = "'). Error: '"
            r1.append(r3)
            r1.append(r0)
            java.lang.String r0 = "'."
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.microsoft.clarity.q.l.c(r0)
            goto L_0x0531
        L_0x0580:
            java.util.List r1 = r8.getGlyphs()
            kotlin.jvm.internal.k.c(r1)
            int r1 = r1.size()
            r3 = 0
        L_0x058c:
            if (r3 >= r1) goto L_0x05a1
            java.util.List r6 = r8.getGlyphs()
            kotlin.jvm.internal.k.c(r6)
            r14 = 0
            java.lang.Long r7 = java.lang.Long.valueOf(r14)
            r6.set(r3, r7)
            r6 = 1
            int r3 = r3 + r6
            goto L_0x058c
        L_0x05a1:
            r6 = 1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Typeface is missing (typefaceIdx: '"
            r1.<init>(r3)
            r1.append(r0)
            java.lang.String r0 = "')."
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.microsoft.clarity.q.l.c(r0)
            goto L_0x0531
        L_0x05ba:
            r28 = r3
            r26 = r7
            r6 = 1
            r4.setSanitized(r6)
        L_0x05c2:
            r10.add(r12)
        L_0x05c5:
            r1 = r27
            r3 = r28
            r0 = r13
            r4 = r19
            r5 = r20
            r7 = r26
            r6 = 1
            r8 = 0
            goto L_0x008e
        L_0x05d4:
            com.microsoft.clarity.c.a r0 = new com.microsoft.clarity.c.a
            java.lang.String r1 = "Masking failed due to imbalanced boundaries (empty mask stack)!"
            r0.<init>(r1)
            throw r0
        L_0x05dc:
            r26 = r7
            r15 = 0
            int r0 = r26.size()
            r1 = 1
            if (r0 != r1) goto L_0x0704
            r2.setCommands(r10)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            java.util.List r3 = r29.getCommands()
            java.util.Iterator r3 = r3.iterator()
        L_0x05fb:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x069f
            java.lang.Object r4 = r3.next()
            com.microsoft.clarity.models.display.commands.DisplayCommand r4 = (com.microsoft.clarity.models.display.commands.DisplayCommand) r4
            boolean r5 = r4 instanceof com.microsoft.clarity.models.display.commands.DrawImageBase
            if (r5 == 0) goto L_0x061e
            r5 = r4
            com.microsoft.clarity.models.display.commands.DrawImageBase r5 = (com.microsoft.clarity.models.display.commands.DrawImageBase) r5
            java.lang.Integer r6 = r5.getImageIndex()
            if (r6 == 0) goto L_0x061e
            java.lang.Integer r5 = r5.getImageIndex()
            kotlin.jvm.internal.k.c(r5)
            r0.add(r5)
        L_0x061e:
            boolean r5 = r4 instanceof com.microsoft.clarity.models.display.commands.PaintableCommand
            if (r5 == 0) goto L_0x068c
            r5 = r4
            com.microsoft.clarity.models.display.commands.PaintableCommand r5 = (com.microsoft.clarity.models.display.commands.PaintableCommand) r5
            java.lang.Integer r5 = r5.getPaintIndex()
            if (r5 == 0) goto L_0x0686
            java.util.List r6 = r29.getPaints()
            a8.c r6 = V3.b.o(r6)
            int r7 = r5.intValue()
            boolean r6 = r6.a(r7)
            if (r6 != 0) goto L_0x063e
            goto L_0x0686
        L_0x063e:
            java.util.List r6 = r29.getPaints()
            int r5 = r5.intValue()
            java.lang.Object r5 = r6.get(r5)
            com.microsoft.clarity.models.display.paints.Paint r5 = (com.microsoft.clarity.models.display.paints.Paint) r5
            com.microsoft.clarity.models.display.paints.shaders.Shader r6 = r5.getShader()
            boolean r6 = r6 instanceof com.microsoft.clarity.models.display.paints.shaders.ImageShader
            if (r6 == 0) goto L_0x065f
            com.microsoft.clarity.models.display.paints.shaders.Shader r5 = r5.getShader()
            com.microsoft.clarity.models.display.paints.shaders.ImageShader r5 = (com.microsoft.clarity.models.display.paints.shaders.ImageShader) r5
            java.lang.Integer r5 = r5.getImageIndex()
            goto L_0x0687
        L_0x065f:
            com.microsoft.clarity.models.display.paints.shaders.Shader r6 = r5.getShader()
            boolean r6 = r6 instanceof com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader
            if (r6 == 0) goto L_0x0686
            com.microsoft.clarity.models.display.paints.shaders.Shader r6 = r5.getShader()
            com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader r6 = (com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader) r6
            com.microsoft.clarity.models.display.paints.shaders.Shader r6 = r6.getShader()
            boolean r6 = r6 instanceof com.microsoft.clarity.models.display.paints.shaders.ImageShader
            if (r6 == 0) goto L_0x0686
            com.microsoft.clarity.models.display.paints.shaders.Shader r5 = r5.getShader()
            com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader r5 = (com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader) r5
            com.microsoft.clarity.models.display.paints.shaders.Shader r5 = r5.getShader()
            com.microsoft.clarity.models.display.paints.shaders.ImageShader r5 = (com.microsoft.clarity.models.display.paints.shaders.ImageShader) r5
            java.lang.Integer r5 = r5.getImageIndex()
            goto L_0x0687
        L_0x0686:
            r5 = r15
        L_0x0687:
            if (r5 == 0) goto L_0x068c
            r0.add(r5)
        L_0x068c:
            boolean r5 = r4 instanceof com.microsoft.clarity.models.display.commands.DrawTextBlob
            if (r5 == 0) goto L_0x05fb
            com.microsoft.clarity.models.display.commands.DrawTextBlob r4 = (com.microsoft.clarity.models.display.commands.DrawTextBlob) r4
            int r4 = r4.getBlobIndex()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r1.add(r4)
            goto L_0x05fb
        L_0x069f:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.List r4 = r29.getImages()
            int r4 = r4.size()
            r5 = 0
        L_0x06ad:
            if (r5 >= r4) goto L_0x06ce
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            boolean r6 = r0.contains(r6)
            if (r6 == 0) goto L_0x06c6
            java.util.List r6 = r29.getImages()
            java.lang.Object r6 = r6.get(r5)
            r3.add(r6)
        L_0x06c4:
            r6 = 1
            goto L_0x06cc
        L_0x06c6:
            com.microsoft.clarity.models.display.images.Image r6 = com.microsoft.clarity.a.I.f14642a
            r3.add(r6)
            goto L_0x06c4
        L_0x06cc:
            int r5 = r5 + r6
            goto L_0x06ad
        L_0x06ce:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r4 = r29.getTextBlobs()
            int r4 = r4.size()
            r8 = 0
        L_0x06dc:
            if (r8 >= r4) goto L_0x06fd
            java.lang.Integer r5 = java.lang.Integer.valueOf(r8)
            boolean r5 = r1.contains(r5)
            if (r5 == 0) goto L_0x06f5
            java.util.List r5 = r29.getTextBlobs()
            java.lang.Object r5 = r5.get(r8)
            r0.add(r5)
        L_0x06f3:
            r5 = 1
            goto L_0x06fb
        L_0x06f5:
            com.microsoft.clarity.models.display.blobs.TextBlob r5 = com.microsoft.clarity.a.I.f14643b
            r0.add(r5)
            goto L_0x06f3
        L_0x06fb:
            int r8 = r8 + r5
            goto L_0x06dc
        L_0x06fd:
            r2.setImages(r3)
            r2.setTextBlobs(r0)
            return
        L_0x0704:
            com.microsoft.clarity.c.a r0 = new com.microsoft.clarity.c.a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Masking failed due to imbalanced boundaries! Mask stack size: "
            r1.<init>(r2)
            int r2 = r26.size()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.g.G.a(com.microsoft.clarity.models.observers.FramePicture, com.microsoft.clarity.models.display.DisplayFrame):void");
    }

    public final void a(ImageShader imageShader, DisplayFrame displayFrame) {
        byte[] data;
        Integer imageIndex = imageShader.getImageIndex();
        k.c(imageIndex);
        int intValue = imageIndex.intValue();
        if (intValue >= 0 && intValue < displayFrame.getImages().size() && (data = displayFrame.getImages().get(intValue).getData()) != null && data.length != 0) {
            ImageSize imageSize = new ImageSize(a.a(data, 16), a.a(data, 20), (e) null);
            imageShader.setMaskedColor(this.f14750c);
            imageShader.setMaskedWidth(Integer.valueOf(imageSize.m6getWidthpVg5ArA()));
            imageShader.setMaskedHeight(Integer.valueOf(imageSize.m5getHeightpVg5ArA()));
            imageShader.setImageIndex((Integer) null);
        }
    }
}
