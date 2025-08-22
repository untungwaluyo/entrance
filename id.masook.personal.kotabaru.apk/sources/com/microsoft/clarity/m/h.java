package com.microsoft.clarity.m;

import H7.m;
import I7.o;
import V3.b;
import com.microsoft.clarity.models.display.commands.DrawVertices;
import com.microsoft.clarity.models.display.common.IRect;
import com.microsoft.clarity.models.display.images.Lattice;
import com.microsoft.clarity.models.display.images.Sampling;
import d8.k;
import java.util.ArrayList;
import java.util.Iterator;

public abstract class h implements b {

    /* renamed from: a  reason: collision with root package name */
    public static final ArrayList f15175a = b.b("UNUSED", "CLIP_PATH", "CLIP_REGION", "CLIP_RECT", "CLIP_RRECT", "CONCAT", "DRAW_BITMAP_RETIRED_2016_REMOVED_2018", "DRAW_BITMAP_MATRIX_RETIRED_2016_REMOVED_2018", "DRAW_BITMAP_NINE_RETIRED_2016_REMOVED_2018", "DRAW_BITMAP_RECT_RETIRED_2016_REMOVED_2018", "DRAW_CLEAR", "DRAW_DATA", "DRAW_OVAL", "DRAW_PAINT", "DRAW_PATH", "DRAW_PICTURE", "DRAW_POINTS", "DRAW_POS_TEXT_REMOVED_1_2019", "DRAW_POS_TEXT_TOP_BOTTOM_REMOVED_1_2019", "DRAW_POS_TEXT_H_REMOVED_1_2019", "DRAW_POS_TEXT_H_TOP_BOTTOM_REMOVED_1_2019", "DRAW_RECT", "DRAW_RRECT", "DRAW_SPRITE_RETIRED_2015_REMOVED_2018", "DRAW_TEXT_REMOVED_1_2019", "DRAW_TEXT_ON_PATH_RETIRED_08_2018_REMOVED_10_2018", "DRAW_TEXT_TOP_BOTTOM_REMOVED_1_2019", "DRAW_VERTICES_RETIRED_03_2017_REMOVED_01_2018", "RESTORE", "ROTATE", "SAVE", "SAVE_LAYER_SAVEFLAGS_DEPRECATED_2015_REMOVED_12_2020", "SCALE", "SET_MATRIX", "SKEW", "TRANSLATE", "NOOP", "BEGIN_COMMENT_GROUP_obsolete", "COMMENT_obsolete", "END_COMMENT_GROUP_obsolete", "DRAW_DRRECT", "PUSH_CULL", "POP_CULL", "DRAW_PATCH", "DRAW_PICTURE_MATRIX_PAINT", "DRAW_TEXT_BLOB", "DRAW_IMAGE", "DRAW_IMAGE_RECT_STRICT_obsolete", "DRAW_ATLAS", "DRAW_IMAGE_NINE", "DRAW_IMAGE_RECT", "SAVE_LAYER_SAVELAYERFLAGS_DEPRECATED_JAN_2016_REMOVED_01_2018", "SAVE_LAYER_SAVELAYERREC", "DRAW_ANNOTATION", "DRAW_DRAWABLE", "DRAW_DRAWABLE_MATRIX", "DRAW_TEXT_RSXFORM_DEPRECATED_DEC_2018", "TRANSLATE_Z", "DRAW_SHADOW_REC", "DRAW_IMAGE_LATTICE", "DRAW_ARC", "DRAW_REGION", "DRAW_VERTICES_OBJECT", "FLUSH", "DRAW_EDGEAA_IMAGE_SET", "SAVE_BEHIND", "DRAW_EDGEAA_QUAD", "DRAW_BEHIND_PAINT", "CONCAT44", "CLIP_SHADER_IN_PAINT", "MARK_CTM", "SET_M44", "DRAW_IMAGE2", "DRAW_IMAGE_RECT2", "DRAW_IMAGE_LATTICE2", "DRAW_EDGEAA_IMAGE_SET2");

    /* renamed from: b  reason: collision with root package name */
    public static final k f15176b = new k("id=([0-9]+),");

    public static Lattice d(d dVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int d9 = dVar.d();
        for (int i6 = 0; i6 < d9; i6++) {
            arrayList.add(Integer.valueOf(dVar.d()));
        }
        int d10 = dVar.d();
        for (int i9 = 0; i9 < d10; i9++) {
            arrayList2.add(Integer.valueOf(dVar.d()));
        }
        int d11 = dVar.d();
        int i10 = ((d11 + 3) >>> 2) << 2;
        for (int i11 = 0; i11 < d11; i11++) {
            arrayList3.add(Integer.valueOf(dVar.a()));
        }
        dVar.a(i10 - d11, false);
        for (int i12 = 0; i12 < d11; i12++) {
            arrayList4.add(new m(dVar.l()));
        }
        IRect iRect = new IRect(dVar.d(), dVar.d(), dVar.d(), dVar.d());
        ArrayList arrayList5 = new ArrayList(o.L(arrayList4));
        Iterator it = arrayList4.iterator();
        while (it.hasNext()) {
            arrayList5.add(Long.valueOf(((long) ((m) it.next()).f2053a) & 4294967295L));
        }
        return new Lattice(arrayList, arrayList2, arrayList3, iRect, arrayList5);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: com.microsoft.clarity.models.display.commands.DrawDRRect} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v34, resolved type: com.microsoft.clarity.models.display.commands.DrawImageLattice} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: com.microsoft.clarity.models.display.commands.DrawImageLattice} */
    /* JADX WARNING: type inference failed for: r10v0 */
    /* JADX WARNING: type inference failed for: r2v17 */
    /* JADX WARNING: type inference failed for: r10v12, types: [com.microsoft.clarity.models.display.common.Rect] */
    /* JADX WARNING: type inference failed for: r14v26 */
    /* JADX WARNING: type inference failed for: r10v22, types: [com.microsoft.clarity.models.display.commands.DisplayCommand] */
    /* JADX WARNING: type inference failed for: r10v23 */
    /* JADX WARNING: type inference failed for: r10v27 */
    /* JADX WARNING: type inference failed for: r14v77 */
    /* JADX WARNING: type inference failed for: r10v30 */
    /* JADX WARNING: type inference failed for: r2v35, types: [com.microsoft.clarity.models.display.commands.DrawImage] */
    /* JADX WARNING: type inference failed for: r14v78 */
    /* JADX WARNING: type inference failed for: r1v39, types: [com.microsoft.clarity.models.display.commands.DrawArc] */
    /* JADX WARNING: type inference failed for: r14v79 */
    /* JADX WARNING: type inference failed for: r10v31 */
    /* JADX WARNING: type inference failed for: r2v36, types: [com.microsoft.clarity.models.display.commands.DrawImageLattice] */
    /* JADX WARNING: type inference failed for: r14v80 */
    /* JADX WARNING: type inference failed for: r14v81 */
    /* JADX WARNING: type inference failed for: r2v37, types: [com.microsoft.clarity.models.display.commands.DrawImage] */
    /* JADX WARNING: type inference failed for: r2v38, types: [com.microsoft.clarity.models.display.commands.DrawImageRect] */
    /* JADX WARNING: type inference failed for: r10v32 */
    /* JADX WARNING: Code restructure failed: missing block: B:179:0x05d1, code lost:
        r14.a(r0 - 4, false);
        r14 = a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:180:0x05da, code lost:
        if (r14 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:181:0x05dc, code lost:
        r14.a(new com.microsoft.clarity.c.d("Unknown op code: " + java.lang.String.valueOf(((long) r1) & 4294967295L) + ' ' + ((java.lang.String) r2.get(r1)), "OpCode", getClass().getName()), com.microsoft.clarity.models.telemetry.ErrorType.Parsing);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:?, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:187:?, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:191:?, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:193:?, code lost:
        return r14;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:199:?, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:207:?, code lost:
        return null;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* renamed from: b */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.microsoft.clarity.models.display.commands.DisplayCommand a(com.microsoft.clarity.m.d r14) {
        /*
            r13 = this;
            java.lang.String r0 = "buffer"
            kotlin.jvm.internal.k.f(r14, r0)
            int r0 = r14.l()
            int r1 = r0 >>> 24
            r2 = 16777215(0xffffff, float:2.3509886E-38)
            r0 = r0 & r2
            if (r0 != r2) goto L_0x0015
            int r0 = r14.l()
        L_0x0015:
            java.util.ArrayList r2 = f15175a
            java.lang.Object r3 = r2.get(r1)
            java.lang.String r3 = (java.lang.String) r3
            int r4 = r3.hashCode()
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r7 = 2
            r8 = 1
            r9 = 0
            r10 = 0
            switch(r4) {
                case -1786840618: goto L_0x05c9;
                case -1591970486: goto L_0x05bb;
                case -1590712816: goto L_0x05a8;
                case -1332186515: goto L_0x058b;
                case -1332176320: goto L_0x056d;
                case -1332113409: goto L_0x054f;
                case -1121890196: goto L_0x0505;
                case -1049093241: goto L_0x04db;
                case -649099571: goto L_0x04b9;
                case -511075918: goto L_0x048a;
                case -455540434: goto L_0x0471;
                case -308579266: goto L_0x0435;
                case -42987337: goto L_0x0405;
                case 2537853: goto L_0x03f4;
                case 66138676: goto L_0x03cd;
                case 78713130: goto L_0x03b4;
                case 199490708: goto L_0x039f;
                case 803513915: goto L_0x0369;
                case 829952572: goto L_0x034c;
                case 932120596: goto L_0x0332;
                case 995751127: goto L_0x0306;
                case 1119528015: goto L_0x02d3;
                case 1213008820: goto L_0x02a8;
                case 1213071731: goto L_0x01b3;
                case 1646081664: goto L_0x0188;
                case 1652196739: goto L_0x016e;
                case 1654546043: goto L_0x014f;
                case 1695470858: goto L_0x00dd;
                case 1756682846: goto L_0x00c8;
                case 1815502446: goto L_0x00b7;
                case 1837114129: goto L_0x007b;
                case 1837229123: goto L_0x0044;
                case 1993501460: goto L_0x002f;
                default: goto L_0x002d;
            }
        L_0x002d:
            goto L_0x05d1
        L_0x002f:
            java.lang.String r4 = "CONCAT"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0039
            goto L_0x05d1
        L_0x0039:
            com.microsoft.clarity.models.display.commands.Concat r10 = new com.microsoft.clarity.models.display.commands.Concat
            java.util.ArrayList r14 = r14.e()
            r10.<init>(r14)
            goto L_0x0613
        L_0x0044:
            java.lang.String r4 = "DRAW_IMAGE_RECT"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x004e
            goto L_0x05d1
        L_0x004e:
            int r0 = r14.d()
            int r0 = r0 - r8
            int r1 = r14.d()
            int r2 = r14.d()
            if (r2 == 0) goto L_0x0061
            com.microsoft.clarity.models.display.common.Rect r10 = r14.i()
        L_0x0061:
            r3 = r10
            com.microsoft.clarity.models.display.common.Rect r4 = r14.i()
            int r6 = r14.d()
            com.microsoft.clarity.models.display.commands.DrawImageRect r14 = new com.microsoft.clarity.models.display.commands.DrawImageRect
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            r7 = 0
            r2 = r14
            r2.<init>(r3, r4, r5, r6, r7, r8)
            goto L_0x0202
        L_0x007b:
            java.lang.String r4 = "DRAW_IMAGE_NINE"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0085
            goto L_0x05d1
        L_0x0085:
            int r0 = r14.d()
            int r0 = r0 - r8
            int r1 = r14.d()
            com.microsoft.clarity.models.display.common.IRect r2 = new com.microsoft.clarity.models.display.common.IRect
            int r3 = r14.d()
            int r4 = r14.d()
            int r5 = r14.d()
            int r6 = r14.d()
            r2.<init>(r3, r4, r5, r6)
            com.microsoft.clarity.models.display.common.Rect r14 = r14.i()
            com.microsoft.clarity.models.display.commands.DrawImageNine r3 = new com.microsoft.clarity.models.display.commands.DrawImageNine
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.<init>(r2, r14, r1, r0)
        L_0x00b4:
            r10 = r3
            goto L_0x0613
        L_0x00b7:
            java.lang.String r4 = "RESTORE"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x00c1
            goto L_0x05d1
        L_0x00c1:
            com.microsoft.clarity.models.display.commands.Restore r10 = new com.microsoft.clarity.models.display.commands.Restore
            r10.<init>()
            goto L_0x0613
        L_0x00c8:
            java.lang.String r4 = "SET_MATRIX"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x00d2
            goto L_0x05d1
        L_0x00d2:
            com.microsoft.clarity.models.display.commands.SetMatrix r10 = new com.microsoft.clarity.models.display.commands.SetMatrix
            java.util.ArrayList r14 = r14.e()
            r10.<init>(r14)
            goto L_0x0613
        L_0x00dd:
            java.lang.String r4 = "DRAW_ANNOTATION"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x00e7
            goto L_0x05d1
        L_0x00e7:
            r14.b()
            r14.b()
            r14.b()
            r14.b()
            int r0 = r14.l()
            int r1 = r0 + 4
            int r1 = r1 >>> r7
            int r1 = r1 << r7
            java.lang.String r2 = r14.a(r0)
            java.lang.String r3 = "RenderNode"
            boolean r3 = d8.s.A(r2, r3, r9)
            if (r3 != 0) goto L_0x010f
            java.lang.String r3 = "/RenderNode"
            boolean r3 = d8.s.A(r2, r3, r9)
            if (r3 == 0) goto L_0x013e
        L_0x010f:
            d8.k r3 = f15176b
            d8.h r3 = r3.a(r2)
            if (r3 == 0) goto L_0x0128
            java.util.List r3 = r3.a()
            d8.f r3 = (d8.f) r3
            java.lang.Object r3 = r3.get(r8)
            java.lang.String r3 = (java.lang.String) r3
            int r3 = java.lang.Integer.parseInt(r3)
            goto L_0x0129
        L_0x0128:
            r3 = 0
        L_0x0129:
            java.lang.String r4 = "R"
            boolean r2 = d8.s.A(r2, r4, r9)
            if (r2 == 0) goto L_0x0138
            com.microsoft.clarity.models.display.commands.DrawViewStartAnnotation r2 = new com.microsoft.clarity.models.display.commands.DrawViewStartAnnotation
            r2.<init>(r3, r9)
        L_0x0136:
            r10 = r2
            goto L_0x013e
        L_0x0138:
            com.microsoft.clarity.models.display.commands.DrawViewEndAnnotation r2 = new com.microsoft.clarity.models.display.commands.DrawViewEndAnnotation
            r2.<init>(r3, r9)
            goto L_0x0136
        L_0x013e:
            int r1 = r1 - r0
            r14.a(r1, r9)
            int r0 = r14.l()
            int r0 = r0 + 3
            int r0 = r0 >>> r7
            int r0 = r0 << r7
            r14.a(r0, r9)
            goto L_0x0613
        L_0x014f:
            java.lang.String r4 = "DRAW_RRECT"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0159
            goto L_0x05d1
        L_0x0159:
            int r0 = r14.d()
            int r0 = r0 - r8
            com.microsoft.clarity.models.display.common.RRect r14 = r14.h()
            com.microsoft.clarity.models.display.commands.DrawRRect r1 = new com.microsoft.clarity.models.display.commands.DrawRRect
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.<init>(r14, r0)
        L_0x016b:
            r10 = r1
            goto L_0x0613
        L_0x016e:
            java.lang.String r4 = "DRAW_PAINT"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0178
            goto L_0x05d1
        L_0x0178:
            com.microsoft.clarity.models.display.commands.DrawPaint r10 = new com.microsoft.clarity.models.display.commands.DrawPaint
            int r14 = r14.d()
            int r14 = r14 - r8
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            r10.<init>(r14)
            goto L_0x0613
        L_0x0188:
            java.lang.String r4 = "DRAW_IMAGE"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0192
            goto L_0x05d1
        L_0x0192:
            int r0 = r14.d()
            int r0 = r0 - r8
            int r1 = r14.d()
            float r3 = r14.b()
            float r4 = r14.b()
            com.microsoft.clarity.models.display.commands.DrawImage r14 = new com.microsoft.clarity.models.display.commands.DrawImage
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            r6 = 0
            r2 = r14
            r2.<init>(r3, r4, r5, r6, r7)
            goto L_0x0202
        L_0x01b3:
            java.lang.String r4 = "CLIP_RECT"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x01bd
            goto L_0x05d1
        L_0x01bd:
            com.microsoft.clarity.models.display.common.Rect r1 = r14.i()
            int r2 = r14.l()
            com.microsoft.clarity.models.display.commands.ClipRect r3 = new com.microsoft.clarity.models.display.commands.ClipRect
            com.microsoft.clarity.models.display.commands.ClipCommand$Companion r4 = com.microsoft.clarity.models.display.commands.ClipCommand.Companion
            int r5 = r4.m4extractClipOpFromFlagsWZ4Q5Ns(r2)
            boolean r2 = r4.m3extractAntiAliasFromFlagsWZ4Q5Ns(r2)
            r3.<init>(r1, r5, r2)
            r1 = 28
            if (r0 != r1) goto L_0x01db
            r14.d()
        L_0x01db:
            com.microsoft.clarity.models.display.common.Rect r14 = r3.getRect()
            float r14 = r14.getRight()
            int r14 = (int) r14
            r0 = 999991(0xf4237, float:1.401286E-39)
            if (r14 != r0) goto L_0x0205
            com.microsoft.clarity.models.display.common.Rect r14 = r3.getRect()
            float r14 = r14.getBottom()
            int r14 = (int) r14
            if (r14 != r0) goto L_0x0205
            com.microsoft.clarity.models.display.commands.DrawViewStartAnnotation r14 = new com.microsoft.clarity.models.display.commands.DrawViewStartAnnotation
            com.microsoft.clarity.models.display.common.Rect r0 = r3.getRect()
            float r0 = r0.getLeft()
            int r0 = (int) r0
            r14.<init>(r0, r9, r7, r10)
        L_0x0202:
            r10 = r14
            goto L_0x0613
        L_0x0205:
            com.microsoft.clarity.models.display.common.Rect r14 = r3.getRect()
            float r14 = r14.getRight()
            int r14 = (int) r14
            r0 = 999992(0xf4238, float:1.401287E-39)
            if (r14 != r0) goto L_0x022d
            com.microsoft.clarity.models.display.common.Rect r14 = r3.getRect()
            float r14 = r14.getBottom()
            int r14 = (int) r14
            if (r14 != r0) goto L_0x022d
            com.microsoft.clarity.models.display.commands.DrawViewEndAnnotation r14 = new com.microsoft.clarity.models.display.commands.DrawViewEndAnnotation
            com.microsoft.clarity.models.display.common.Rect r0 = r3.getRect()
            float r0 = r0.getLeft()
            int r0 = (int) r0
            r14.<init>(r0, r9, r7, r10)
            goto L_0x0202
        L_0x022d:
            com.microsoft.clarity.models.display.common.Rect r14 = r3.getRect()
            float r14 = r14.getRight()
            int r14 = (int) r14
            r0 = 999988(0xf4234, float:1.401282E-39)
            if (r14 != r0) goto L_0x0256
            com.microsoft.clarity.models.display.common.Rect r14 = r3.getRect()
            float r14 = r14.getBottom()
            int r14 = (int) r14
            if (r14 != r0) goto L_0x0256
            com.microsoft.clarity.models.display.commands.FillViewContentCommandsAnnotation r10 = new com.microsoft.clarity.models.display.commands.FillViewContentCommandsAnnotation
            com.microsoft.clarity.models.display.common.Rect r14 = r3.getRect()
            float r14 = r14.getLeft()
            int r14 = (int) r14
            r10.<init>(r14)
            goto L_0x0613
        L_0x0256:
            com.microsoft.clarity.models.display.common.Rect r14 = r3.getRect()
            float r14 = r14.getRight()
            int r14 = (int) r14
            r0 = 999989(0xf4235, float:1.401283E-39)
            if (r14 != r0) goto L_0x027f
            com.microsoft.clarity.models.display.common.Rect r14 = r3.getRect()
            float r14 = r14.getBottom()
            int r14 = (int) r14
            if (r14 != r0) goto L_0x027f
            com.microsoft.clarity.models.display.commands.DrawViewContentStartAnnotation r10 = new com.microsoft.clarity.models.display.commands.DrawViewContentStartAnnotation
            com.microsoft.clarity.models.display.common.Rect r14 = r3.getRect()
            float r14 = r14.getLeft()
            int r14 = (int) r14
            r10.<init>(r14)
            goto L_0x0613
        L_0x027f:
            com.microsoft.clarity.models.display.common.Rect r14 = r3.getRect()
            float r14 = r14.getRight()
            int r14 = (int) r14
            r0 = 999990(0xf4236, float:1.401284E-39)
            if (r14 != r0) goto L_0x00b4
            com.microsoft.clarity.models.display.common.Rect r14 = r3.getRect()
            float r14 = r14.getBottom()
            int r14 = (int) r14
            if (r14 != r0) goto L_0x00b4
            com.microsoft.clarity.models.display.commands.DrawViewContentEndAnnotation r10 = new com.microsoft.clarity.models.display.commands.DrawViewContentEndAnnotation
            com.microsoft.clarity.models.display.common.Rect r14 = r3.getRect()
            float r14 = r14.getLeft()
            int r14 = (int) r14
            r10.<init>(r14)
            goto L_0x0613
        L_0x02a8:
            java.lang.String r4 = "CLIP_PATH"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x02b2
            goto L_0x05d1
        L_0x02b2:
            int r1 = r14.d()
            int r1 = r1 - r8
            int r2 = r14.l()
            com.microsoft.clarity.models.display.commands.ClipPath r3 = new com.microsoft.clarity.models.display.commands.ClipPath
            com.microsoft.clarity.models.display.commands.ClipCommand$Companion r4 = com.microsoft.clarity.models.display.commands.ClipCommand.Companion
            int r5 = r4.m4extractClipOpFromFlagsWZ4Q5Ns(r2)
            boolean r2 = r4.m3extractAntiAliasFromFlagsWZ4Q5Ns(r2)
            r3.<init>(r1, r5, r2)
            r1 = 16
            if (r0 != r1) goto L_0x00b4
            r14.d()
            goto L_0x00b4
        L_0x02d3:
            java.lang.String r4 = "DRAW_IMAGE_RECT2"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x02dd
            goto L_0x05d1
        L_0x02dd:
            int r0 = r14.d()
            int r0 = r0 - r8
            int r1 = r14.d()
            com.microsoft.clarity.models.display.common.Rect r3 = r14.i()
            com.microsoft.clarity.models.display.common.Rect r4 = r14.i()
            com.microsoft.clarity.models.display.images.Sampling r7 = r13.e(r14)
            int r6 = r14.d()
            com.microsoft.clarity.models.display.commands.DrawImageRect r10 = new com.microsoft.clarity.models.display.commands.DrawImageRect
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
            r2 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8)
            goto L_0x0613
        L_0x0306:
            java.lang.String r4 = "DRAW_IMAGE_LATTICE"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0310
            goto L_0x05d1
        L_0x0310:
            int r0 = r14.d()
            int r0 = r0 - r8
            int r1 = r14.d()
            com.microsoft.clarity.models.display.images.Lattice r3 = d(r14)
            com.microsoft.clarity.models.display.common.Rect r4 = r14.i()
            com.microsoft.clarity.models.display.commands.DrawImageLattice r14 = new com.microsoft.clarity.models.display.commands.DrawImageLattice
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            r6 = 0
            r2 = r14
            r2.<init>(r3, r4, r5, r6, r7)
            goto L_0x0202
        L_0x0332:
            java.lang.String r4 = "DRAW_BEHIND_PAINT"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x033c
            goto L_0x05d1
        L_0x033c:
            com.microsoft.clarity.models.display.commands.DrawBehindPaint r10 = new com.microsoft.clarity.models.display.commands.DrawBehindPaint
            int r14 = r14.d()
            int r14 = r14 - r8
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            r10.<init>(r14)
            goto L_0x0613
        L_0x034c:
            java.lang.String r4 = "SAVE_BEHIND"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0356
            goto L_0x05d1
        L_0x0356:
            int r0 = r14.d()
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0362
            com.microsoft.clarity.models.display.common.Rect r10 = r14.i()
        L_0x0362:
            com.microsoft.clarity.models.display.commands.SaveBehind r14 = new com.microsoft.clarity.models.display.commands.SaveBehind
            r14.<init>(r0, r10)
            goto L_0x0202
        L_0x0369:
            java.lang.String r4 = "DRAW_IMAGE_LATTICE2"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0373
            goto L_0x05d1
        L_0x0373:
            int r0 = r14.d()
            int r0 = r0 - r8
            int r1 = r14.d()
            com.microsoft.clarity.models.display.images.Lattice r8 = d(r14)
            com.microsoft.clarity.models.display.common.Rect r9 = r14.i()
            int r14 = r14.l()
            com.microsoft.clarity.models.display.commands.DrawImageLattice r2 = new com.microsoft.clarity.models.display.commands.DrawImageLattice
            java.lang.Integer r10 = java.lang.Integer.valueOf(r1)
            long r3 = (long) r14
            long r3 = r3 & r5
            java.lang.Long r11 = java.lang.Long.valueOf(r3)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r0)
            r7 = r2
            r7.<init>(r8, r9, r10, r11, r12)
        L_0x039c:
            r10 = r2
            goto L_0x0613
        L_0x039f:
            java.lang.String r4 = "CONCAT44"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x03a9
            goto L_0x05d1
        L_0x03a9:
            com.microsoft.clarity.models.display.commands.Concat44 r10 = new com.microsoft.clarity.models.display.commands.Concat44
            java.util.ArrayList r14 = r14.f()
            r10.<init>(r14)
            goto L_0x0613
        L_0x03b4:
            java.lang.String r4 = "SCALE"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x03be
            goto L_0x05d1
        L_0x03be:
            com.microsoft.clarity.models.display.commands.Scale r10 = new com.microsoft.clarity.models.display.commands.Scale
            float r0 = r14.b()
            float r14 = r14.b()
            r10.<init>(r0, r14)
            goto L_0x0613
        L_0x03cd:
            java.lang.String r4 = "DRAW_TEXT_BLOB"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x03d7
            goto L_0x05d1
        L_0x03d7:
            com.microsoft.clarity.models.display.commands.DrawTextBlob r10 = new com.microsoft.clarity.models.display.commands.DrawTextBlob
            int r0 = r14.d()
            int r0 = r0 - r8
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r14.d()
            int r1 = r1 - r8
            float r2 = r14.b()
            float r14 = r14.b()
            r10.<init>(r0, r1, r2, r14)
            goto L_0x0613
        L_0x03f4:
            java.lang.String r4 = "SAVE"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x03fe
            goto L_0x05d1
        L_0x03fe:
            com.microsoft.clarity.models.display.commands.Save r10 = new com.microsoft.clarity.models.display.commands.Save
            r10.<init>()
            goto L_0x0613
        L_0x0405:
            java.lang.String r4 = "DRAW_ARC"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x040f
            goto L_0x05d1
        L_0x040f:
            int r0 = r14.d()
            int r0 = r0 - r8
            com.microsoft.clarity.models.display.common.Rect r2 = r14.i()
            float r3 = r14.b()
            float r4 = r14.b()
            int r14 = r14.d()
            if (r14 == 0) goto L_0x0428
            r5 = 1
            goto L_0x0429
        L_0x0428:
            r5 = 0
        L_0x0429:
            com.microsoft.clarity.models.display.commands.DrawArc r14 = new com.microsoft.clarity.models.display.commands.DrawArc
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            r1 = r14
            r1.<init>(r2, r3, r4, r5, r6)
            goto L_0x0202
        L_0x0435:
            java.lang.String r4 = "DRAW_POINTS"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x043f
            goto L_0x05d1
        L_0x043f:
            int r0 = r14.d()
            int r0 = r0 - r8
            int r1 = r14.d()
            int r2 = r14.d()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L_0x0451:
            if (r9 >= r2) goto L_0x0466
            com.microsoft.clarity.models.display.common.Point r4 = new com.microsoft.clarity.models.display.common.Point
            float r5 = r14.b()
            float r6 = r14.b()
            r4.<init>(r5, r6)
            r3.add(r4)
            int r9 = r9 + 1
            goto L_0x0451
        L_0x0466:
            com.microsoft.clarity.models.display.commands.DrawPoints r14 = new com.microsoft.clarity.models.display.commands.DrawPoints
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r14.<init>(r1, r3, r0)
            goto L_0x0202
        L_0x0471:
            java.lang.String r4 = "TRANSLATE"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x047b
            goto L_0x05d1
        L_0x047b:
            com.microsoft.clarity.models.display.commands.Translate r10 = new com.microsoft.clarity.models.display.commands.Translate
            float r0 = r14.b()
            float r14 = r14.b()
            r10.<init>(r0, r14)
            goto L_0x0613
        L_0x048a:
            java.lang.String r4 = "DRAW_IMAGE2"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0494
            goto L_0x05d1
        L_0x0494:
            int r0 = r14.d()
            int r0 = r0 - r8
            int r1 = r14.d()
            float r3 = r14.b()
            float r4 = r14.b()
            com.microsoft.clarity.models.display.images.Sampling r6 = r13.e(r14)
            com.microsoft.clarity.models.display.commands.DrawImage r14 = new com.microsoft.clarity.models.display.commands.DrawImage
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            r2 = r14
            r2.<init>(r3, r4, r5, r6, r7)
            goto L_0x0202
        L_0x04b9:
            java.lang.String r4 = "DRAW_DRRECT"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x04c3
            goto L_0x05d1
        L_0x04c3:
            int r0 = r14.d()
            int r0 = r0 - r8
            com.microsoft.clarity.models.display.common.RRect r1 = r14.h()
            com.microsoft.clarity.models.display.common.RRect r14 = r14.h()
            com.microsoft.clarity.models.display.commands.DrawDRRect r2 = new com.microsoft.clarity.models.display.commands.DrawDRRect
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r14, r0)
            goto L_0x039c
        L_0x04db:
            java.lang.String r4 = "CLIP_RRECT"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x04e5
            goto L_0x05d1
        L_0x04e5:
            com.microsoft.clarity.models.display.common.RRect r1 = r14.h()
            int r2 = r14.l()
            com.microsoft.clarity.models.display.commands.ClipRRect r3 = new com.microsoft.clarity.models.display.commands.ClipRRect
            com.microsoft.clarity.models.display.commands.ClipCommand$Companion r4 = com.microsoft.clarity.models.display.commands.ClipCommand.Companion
            int r5 = r4.m4extractClipOpFromFlagsWZ4Q5Ns(r2)
            boolean r2 = r4.m3extractAntiAliasFromFlagsWZ4Q5Ns(r2)
            r3.<init>(r1, r5, r2)
            r1 = 60
            if (r0 != r1) goto L_0x00b4
            r14.d()
            goto L_0x00b4
        L_0x0505:
            java.lang.String r4 = "SAVE_LAYER_SAVELAYERREC"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x050f
            goto L_0x05d1
        L_0x050f:
            int r0 = r14.d()
            r1 = r0 & 1
            if (r1 == 0) goto L_0x051c
            com.microsoft.clarity.models.display.common.Rect r1 = r14.i()
            goto L_0x051d
        L_0x051c:
            r1 = r10
        L_0x051d:
            r2 = r0 & 2
            if (r2 == 0) goto L_0x052b
            int r2 = r14.d()
            int r2 = r2 - r8
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L_0x052c
        L_0x052b:
            r2 = r10
        L_0x052c:
            r3 = r0 & 4
            if (r3 == 0) goto L_0x053a
            int r3 = r14.d()
            int r3 = r3 - r8
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x053b
        L_0x053a:
            r3 = r10
        L_0x053b:
            r0 = r0 & 8
            if (r0 == 0) goto L_0x0548
            int r14 = r14.d()
            int r14 = r14 - r8
            java.lang.Integer r10 = java.lang.Integer.valueOf(r14)
        L_0x0548:
            com.microsoft.clarity.models.display.commands.SaveLayer r14 = new com.microsoft.clarity.models.display.commands.SaveLayer
            r14.<init>(r1, r10, r3, r2)
            goto L_0x0202
        L_0x054f:
            java.lang.String r4 = "DRAW_RECT"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0559
            goto L_0x05d1
        L_0x0559:
            int r0 = r14.d()
            int r0 = r0 - r8
            com.microsoft.clarity.models.display.common.Rect r14 = r14.i()
            com.microsoft.clarity.models.display.commands.DrawRect r1 = new com.microsoft.clarity.models.display.commands.DrawRect
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.<init>(r14, r0)
            goto L_0x016b
        L_0x056d:
            java.lang.String r4 = "DRAW_PATH"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0576
            goto L_0x05d1
        L_0x0576:
            int r0 = r14.d()
            int r0 = r0 - r8
            int r14 = r14.d()
            int r14 = r14 - r8
            com.microsoft.clarity.models.display.commands.DrawPath r1 = new com.microsoft.clarity.models.display.commands.DrawPath
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.<init>(r14, r0)
            goto L_0x016b
        L_0x058b:
            java.lang.String r4 = "DRAW_OVAL"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0594
            goto L_0x05d1
        L_0x0594:
            int r0 = r14.d()
            int r0 = r0 - r8
            com.microsoft.clarity.models.display.common.Rect r14 = r14.i()
            com.microsoft.clarity.models.display.commands.DrawOval r1 = new com.microsoft.clarity.models.display.commands.DrawOval
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.<init>(r14, r0)
            goto L_0x016b
        L_0x05a8:
            java.lang.String r4 = "SET_M44"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x05b1
            goto L_0x05d1
        L_0x05b1:
            com.microsoft.clarity.models.display.commands.SetMatrix44 r10 = new com.microsoft.clarity.models.display.commands.SetMatrix44
            java.util.ArrayList r14 = r14.f()
            r10.<init>(r14)
            goto L_0x0613
        L_0x05bb:
            java.lang.String r4 = "DRAW_VERTICES_OBJECT"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x05c4
            goto L_0x05d1
        L_0x05c4:
            com.microsoft.clarity.models.display.commands.DrawVertices r10 = r13.c(r14)
            goto L_0x0613
        L_0x05c9:
            java.lang.String r4 = "UNUSED"
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x0614
        L_0x05d1:
            int r0 = r0 + -4
            r14.a(r0, r9)
            com.microsoft.clarity.l.a r14 = r13.a()
            if (r14 == 0) goto L_0x0613
            com.microsoft.clarity.c.d r0 = new com.microsoft.clarity.c.d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Unknown op code: "
            r3.<init>(r4)
            long r7 = (long) r1
            long r4 = r7 & r5
            java.lang.String r4 = java.lang.String.valueOf(r4)
            r3.append(r4)
            r4 = 32
            r3.append(r4)
            java.lang.Object r1 = r2.get(r1)
            java.lang.String r1 = (java.lang.String) r1
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            java.lang.Class r2 = r13.getClass()
            java.lang.String r2 = r2.getName()
            java.lang.String r3 = "OpCode"
            r0.<init>(r1, r3, r2)
            com.microsoft.clarity.models.telemetry.ErrorType r1 = com.microsoft.clarity.models.telemetry.ErrorType.Parsing
            r14.a(r0, r1)
        L_0x0613:
            return r10
        L_0x0614:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "UNUSED Op Code"
            r14.<init>(r0)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.m.h.a(com.microsoft.clarity.m.d):com.microsoft.clarity.models.display.commands.DisplayCommand");
    }

    public abstract DrawVertices c(d dVar);

    public Sampling e(d dVar) {
        kotlin.jvm.internal.k.f(dVar, "buffer");
        return dVar.j();
    }
}
