package com.microsoft.clarity.m;

import com.microsoft.clarity.g.K;
import com.microsoft.clarity.models.display.common.Flattenable;
import com.microsoft.clarity.models.display.images.Sampling;
import com.microsoft.clarity.models.display.paints.Color4f;
import com.microsoft.clarity.models.display.paints.Paint;
import com.microsoft.clarity.models.display.paints.colorfilters.ColorFilter;
import com.microsoft.clarity.models.display.paints.colorfilters.ModeColorFilter;
import com.microsoft.clarity.models.display.paints.loopers.Looper;
import com.microsoft.clarity.models.display.paints.maskfilters.MaskFilter;
import com.microsoft.clarity.models.display.paints.patheffects.PathEffect;
import com.microsoft.clarity.models.display.paints.shaders.GradientShaderDescriptor;
import com.microsoft.clarity.models.display.paints.shaders.ImageShader;
import com.microsoft.clarity.models.display.paints.shaders.Shader;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.u;

public abstract class l implements c {

    /* renamed from: a  reason: collision with root package name */
    public final K f15180a;

    public l(t tVar, K k2) {
        k.f(tVar, "pathParser");
        this.f15180a = k2;
    }

    public static GradientShaderDescriptor b(d dVar) {
        ArrayList arrayList;
        int l5 = dVar.l();
        int i6 = (l5 >>> 8) & 15;
        int i9 = l5 & 255;
        int l7 = dVar.l();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < l7; i10++) {
            arrayList2.add(new Color4f(dVar.b(), dVar.b(), dVar.b(), dVar.b()));
        }
        if ((536870912 & l5) != 0) {
            dVar.a(dVar.l(), false);
        }
        if ((Integer.MIN_VALUE & l5) != 0) {
            ArrayList arrayList3 = new ArrayList();
            int l8 = dVar.l();
            for (int i11 = 0; i11 < l8; i11++) {
                arrayList3.add(Float.valueOf(dVar.b()));
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        return new GradientShaderDescriptor(((long) i6) & 4294967295L, ((long) i9) & 4294967295L, arrayList2, arrayList, (l5 & 1073741824) != 0 ? dVar.e() : null);
    }

    public final Paint a(d dVar, List list) {
        PathEffect pathEffect;
        Looper looper;
        Shader shader;
        ColorFilter colorFilter;
        MaskFilter maskFilter;
        ColorFilter colorFilter2;
        Looper looper2;
        d dVar2 = dVar;
        List list2 = list;
        float b9 = dVar.b();
        float b10 = dVar.b();
        Color4f color4f = new Color4f(dVar.b(), dVar.b(), dVar.b(), dVar.b());
        int l5 = dVar.l();
        boolean z9 = (l5 & 1) != 0;
        boolean z10 = (l5 & 2) != 0;
        int i6 = (l5 >>> 8) & 255;
        int i9 = (l5 >>> 16) & 3;
        int i10 = (l5 >>> 18) & 3;
        int i11 = (l5 >>> 20) & 3;
        if (((l5 >>> 24) & 2) != 0) {
            Shader shader2 = (Shader) a(dVar2, list2, u.a(Shader.class), false);
            MaskFilter maskFilter2 = (MaskFilter) a(dVar2, list2, u.a(MaskFilter.class), false);
            PathEffect pathEffect2 = (PathEffect) a(dVar2, list2, u.a(PathEffect.class), false);
            ColorFilter colorFilter3 = (ColorFilter) a(dVar2, list2, u.a(ColorFilter.class), false);
            if (c()) {
                colorFilter2 = colorFilter3;
                looper2 = (Looper) a(dVar2, list2, u.a(Looper.class), false);
            } else {
                colorFilter2 = colorFilter3;
                looper2 = null;
            }
            Class<Flattenable> cls = Flattenable.class;
            maskFilter = maskFilter2;
            a(dVar2, list2, u.a(cls), true);
            if (b()) {
                a(dVar2, list2, u.a(cls), true);
            }
            shader = shader2;
            PathEffect pathEffect3 = pathEffect2;
            looper = looper2;
            colorFilter = colorFilter2;
            pathEffect = pathEffect3;
        } else {
            maskFilter = null;
            colorFilter = null;
            shader = null;
            looper = null;
            pathEffect = null;
        }
        return new Paint(color4f, ((long) i11) & 4294967295L, ((long) i6) & 4294967295L, ((long) i9) & 4294967295L, ((long) i10) & 4294967295L, b9, b10, z9, z10, colorFilter, maskFilter, shader, looper, pathEffect);
    }

    public abstract boolean b();

    public abstract ImageShader c(d dVar);

    public abstract boolean c();

    public Sampling d(d dVar) {
        k.f(dVar, "buffer");
        return dVar.j();
    }

    public ModeColorFilter e(d dVar) {
        k.f(dVar, "buffer");
        return new ModeColorFilter(Long.valueOf(((long) dVar.l()) & 4294967295L), (Color4f) null, ((long) dVar.l()) & 4294967295L);
    }

    /* JADX WARNING: type inference failed for: r8v0 */
    /* JADX WARNING: type inference failed for: r8v1, types: [com.microsoft.clarity.models.display.common.Flattenable] */
    /* JADX WARNING: type inference failed for: r8v4 */
    /* JADX WARNING: type inference failed for: r3v17 */
    /* JADX WARNING: type inference failed for: r8v9 */
    /* JADX WARNING: type inference failed for: r8v17, types: [com.microsoft.clarity.models.display.paints.colorfilters.ColorFilter] */
    /* JADX WARNING: type inference failed for: r3v53 */
    /* JADX WARNING: type inference failed for: r3v54 */
    /* JADX WARNING: type inference failed for: r8v24 */
    /* JADX WARNING: type inference failed for: r11v16, types: [com.microsoft.clarity.models.display.paints.shaders.RadialGradientShader] */
    /* JADX WARNING: type inference failed for: r8v25 */
    /* JADX WARNING: type inference failed for: r11v17, types: [com.microsoft.clarity.models.display.paints.shaders.LinearGradientShader] */
    /* JADX WARNING: type inference failed for: r3v55 */
    /* JADX WARNING: type inference failed for: r3v56 */
    /* JADX WARNING: type inference failed for: r8v26 */
    /* JADX WARNING: type inference failed for: r11v18, types: [com.microsoft.clarity.models.display.paints.shaders.SweepGradientShader] */
    /* JADX WARNING: type inference failed for: r11v19, types: [com.microsoft.clarity.models.display.paints.colorfilters.MatrixColorFilter] */
    /* JADX WARNING: type inference failed for: r11v20, types: [com.microsoft.clarity.models.display.paints.colorfilters.MatrixColorFilter] */
    /* JADX WARNING: type inference failed for: r8v27 */
    /* JADX WARNING: type inference failed for: r8v28 */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x03d2, code lost:
        if (r7.equals("SkPath1DPathEffectImpl") == false) goto L_0x0405;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x03db, code lost:
        if (r7.equals("SkPath1DPathEffect") == false) goto L_0x0405;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x008d, code lost:
        if (r7.equals("SkBlendModeColorFilter") == false) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x00a4, code lost:
        if (r7.equals("SkColorMatrixFilterRowMajor255") == false) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x00ae, code lost:
        if (r7.equals("SkModeColorFilter") == false) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x00b1, code lost:
        r8 = e(r23);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00bd, code lost:
        if (r7.equals("SkColorFilter_Matrix") == false) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00c6, code lost:
        if (r7.equals("SkMatrixColorFilter") == false) goto L_0x0115;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00c9, code lost:
        r12 = new java.util.ArrayList();
        r2 = r23.d();
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00d3, code lost:
        if (r3 >= r2) goto L_0x00e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00d5, code lost:
        r12.add(java.lang.Float.valueOf(r23.b()));
        r3 = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00e6, code lost:
        if (r7.equals("SkColorMatrixFilterRowMajor255") == false) goto L_0x00f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00e8, code lost:
        r11 = new com.microsoft.clarity.models.display.paints.colorfilters.MatrixColorFilter(r12, (java.lang.Boolean) null, (java.lang.Boolean) null, 6, (kotlin.jvm.internal.e) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00f9, code lost:
        if (r23.l() != 1) goto L_0x00fc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00fc, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00fd, code lost:
        r11 = new com.microsoft.clarity.models.display.paints.colorfilters.MatrixColorFilter(r12, java.lang.Boolean.valueOf(r6), (java.lang.Boolean) null, 4, (kotlin.jvm.internal.e) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0115, code lost:
        r1.a(r9, false);
        r0.f15180a.f14758a.invoke(new com.microsoft.clarity.c.d("Unknown mode color factory ".concat(r7), "ColorFilter", getClass().getName()), com.microsoft.clarity.models.telemetry.ErrorType.Parsing);
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.microsoft.clarity.models.display.common.Flattenable a(com.microsoft.clarity.m.d r23, java.util.List r24, b8.C0415c r25, boolean r26) {
        /*
            r22 = this;
            r0 = r22
            r1 = r23
            r2 = r24
            r3 = r25
            r4 = 2
            r5 = 0
            r6 = 1
            int r7 = r23.l()
            r8 = 0
            if (r7 != 0) goto L_0x0013
            return r8
        L_0x0013:
            int r7 = r7 - r6
            int r9 = r23.l()
            int r10 = r1.f15171b
            int r10 = r10 + r9
            java.lang.Object r7 = r2.get(r7)
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Class<com.microsoft.clarity.models.display.paints.maskfilters.MaskFilter> r11 = com.microsoft.clarity.models.display.paints.maskfilters.MaskFilter.class
            kotlin.jvm.internal.d r11 = kotlin.jvm.internal.u.a(r11)
            boolean r11 = kotlin.jvm.internal.k.a(r3, r11)
            if (r11 == 0) goto L_0x0070
            java.lang.String r2 = "SkBlurMaskFilterImpl"
            boolean r2 = kotlin.jvm.internal.k.a(r7, r2)
            if (r2 == 0) goto L_0x004d
            com.microsoft.clarity.models.display.paints.maskfilters.BlurMaskFilter r8 = new com.microsoft.clarity.models.display.paints.maskfilters.BlurMaskFilter
            float r2 = r23.b()
            int r3 = r23.d()
            int r4 = r23.d()
            r4 = r4 & r6
            if (r4 != 0) goto L_0x0047
            goto L_0x0048
        L_0x0047:
            r6 = 0
        L_0x0048:
            r8.<init>(r2, r3, r6)
            goto L_0x0479
        L_0x004d:
            r1.a(r9, r5)
            com.microsoft.clarity.g.K r2 = r0.f15180a
            com.microsoft.clarity.c.d r3 = new com.microsoft.clarity.c.d
            java.lang.String r4 = "Unknown mask filter factory "
            java.lang.String r4 = A1.c.j(r4, r7)
            java.lang.Class r6 = r22.getClass()
            java.lang.String r6 = r6.getName()
            java.lang.String r7 = "MaskFilter"
            r3.<init>(r4, r7, r6)
            com.microsoft.clarity.models.telemetry.ErrorType r4 = com.microsoft.clarity.models.telemetry.ErrorType.Parsing
            com.microsoft.clarity.i.l r2 = r2.f14758a
            r2.invoke(r3, r4)
            goto L_0x0479
        L_0x0070:
            java.lang.Class<com.microsoft.clarity.models.display.paints.colorfilters.ColorFilter> r11 = com.microsoft.clarity.models.display.paints.colorfilters.ColorFilter.class
            kotlin.jvm.internal.d r12 = kotlin.jvm.internal.u.a(r11)
            boolean r12 = kotlin.jvm.internal.k.a(r3, r12)
            if (r12 == 0) goto L_0x0181
            int r3 = r7.hashCode()
            java.lang.String r4 = "SkColorMatrixFilterRowMajor255"
            switch(r3) {
                case -1147767893: goto L_0x010d;
                case -722509150: goto L_0x00c0;
                case -49229699: goto L_0x00b7;
                case 547428736: goto L_0x00a8;
                case 1006596431: goto L_0x00a0;
                case 1243982427: goto L_0x0091;
                case 1644251423: goto L_0x0087;
                default: goto L_0x0085;
            }
        L_0x0085:
            goto L_0x0115
        L_0x0087:
            java.lang.String r2 = "SkBlendModeColorFilter"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x00b1
            goto L_0x0115
        L_0x0091:
            java.lang.String r2 = "SkRuntimeColorFilter"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x009b
            goto L_0x0115
        L_0x009b:
            r1.a(r9, r5)
            goto L_0x0479
        L_0x00a0:
            boolean r2 = r7.equals(r4)
            if (r2 != 0) goto L_0x00c9
            goto L_0x0115
        L_0x00a8:
            java.lang.String r2 = "SkModeColorFilter"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x00b1
            goto L_0x0115
        L_0x00b1:
            com.microsoft.clarity.models.display.paints.colorfilters.ModeColorFilter r8 = r22.e(r23)
            goto L_0x0479
        L_0x00b7:
            java.lang.String r2 = "SkColorFilter_Matrix"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x00c9
            goto L_0x0115
        L_0x00c0:
            java.lang.String r2 = "SkMatrixColorFilter"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x00c9
            goto L_0x0115
        L_0x00c9:
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            int r2 = r23.d()
            r3 = 0
        L_0x00d3:
            if (r3 >= r2) goto L_0x00e2
            float r8 = r23.b()
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            r12.add(r8)
            int r3 = r3 + r6
            goto L_0x00d3
        L_0x00e2:
            boolean r2 = r7.equals(r4)
            if (r2 == 0) goto L_0x00f5
            com.microsoft.clarity.models.display.paints.colorfilters.MatrixColorFilter r8 = new com.microsoft.clarity.models.display.paints.colorfilters.MatrixColorFilter
            r13 = 0
            r14 = 0
            r15 = 6
            r16 = 0
            r11 = r8
            r11.<init>(r12, r13, r14, r15, r16)
            goto L_0x0479
        L_0x00f5:
            int r2 = r23.l()
            if (r2 != r6) goto L_0x00fc
            goto L_0x00fd
        L_0x00fc:
            r6 = 0
        L_0x00fd:
            com.microsoft.clarity.models.display.paints.colorfilters.MatrixColorFilter r8 = new com.microsoft.clarity.models.display.paints.colorfilters.MatrixColorFilter
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r6)
            r16 = 0
            r14 = 0
            r15 = 4
            r11 = r8
            r11.<init>(r12, r13, r14, r15, r16)
            goto L_0x0479
        L_0x010d:
            java.lang.String r3 = "SkWorkingFormatColorFilter"
            boolean r3 = r7.equals(r3)
            if (r3 != 0) goto L_0x0138
        L_0x0115:
            r1.a(r9, r5)
            com.microsoft.clarity.g.K r2 = r0.f15180a
            com.microsoft.clarity.c.d r3 = new com.microsoft.clarity.c.d
            java.lang.String r4 = "Unknown mode color factory "
            java.lang.String r4 = r4.concat(r7)
            java.lang.Class r6 = r22.getClass()
            java.lang.String r6 = r6.getName()
            java.lang.String r7 = "ColorFilter"
            r3.<init>(r4, r7, r6)
            com.microsoft.clarity.models.telemetry.ErrorType r4 = com.microsoft.clarity.models.telemetry.ErrorType.Parsing
            com.microsoft.clarity.i.l r2 = r2.f14758a
            r2.invoke(r3, r4)
            goto L_0x0479
        L_0x0138:
            kotlin.jvm.internal.d r3 = kotlin.jvm.internal.u.a(r11)
            com.microsoft.clarity.models.display.common.Flattenable r2 = r0.a(r1, r2, r3, r5)
            r8 = r2
            com.microsoft.clarity.models.display.paints.colorfilters.ColorFilter r8 = (com.microsoft.clarity.models.display.paints.colorfilters.ColorFilter) r8
            int r2 = r23.l()
            if (r2 != r6) goto L_0x014b
            r2 = 1
            goto L_0x014c
        L_0x014b:
            r2 = 0
        L_0x014c:
            int r3 = r23.l()
            if (r3 != r6) goto L_0x0154
            r3 = 1
            goto L_0x0155
        L_0x0154:
            r3 = 0
        L_0x0155:
            int r4 = r23.l()
            if (r4 != r6) goto L_0x015d
            r4 = 1
            goto L_0x015e
        L_0x015d:
            r4 = 0
        L_0x015e:
            if (r2 != 0) goto L_0x016c
            int r2 = r23.d()
            r7 = 0
        L_0x0165:
            if (r7 >= r2) goto L_0x016c
            r23.b()
            int r7 = r7 + r6
            goto L_0x0165
        L_0x016c:
            if (r3 != 0) goto L_0x017a
            int r2 = r23.d()
            r3 = 0
        L_0x0173:
            if (r3 >= r2) goto L_0x017a
            r23.b()
            int r3 = r3 + r6
            goto L_0x0173
        L_0x017a:
            if (r4 != 0) goto L_0x0479
            r23.l()
            goto L_0x0479
        L_0x0181:
            java.lang.Class<com.microsoft.clarity.models.display.paints.shaders.Shader> r11 = com.microsoft.clarity.models.display.paints.shaders.Shader.class
            kotlin.jvm.internal.d r12 = kotlin.jvm.internal.u.a(r11)
            boolean r12 = kotlin.jvm.internal.k.a(r3, r12)
            if (r12 == 0) goto L_0x0306
            int r3 = r7.hashCode()
            switch(r3) {
                case -1563993337: goto L_0x02aa;
                case -105494919: goto L_0x028c;
                case 1051007501: goto L_0x0249;
                case 1637828415: goto L_0x023b;
                case 1804542734: goto L_0x01f1;
                case 1880965000: goto L_0x01e1;
                case 2017248932: goto L_0x0196;
                default: goto L_0x0194;
            }
        L_0x0194:
            goto L_0x02b2
        L_0x0196:
            java.lang.String r2 = "SkSweepGradient"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x01a0
            goto L_0x02b2
        L_0x01a0:
            com.microsoft.clarity.models.display.paints.shaders.GradientShaderDescriptor r2 = b(r23)
            com.microsoft.clarity.models.display.common.Point r12 = new com.microsoft.clarity.models.display.common.Point
            float r3 = r23.b()
            float r4 = r23.b()
            r12.<init>(r3, r4)
            float r3 = r23.b()
            float r4 = r23.b()
            float r7 = -r3
            r8 = 360(0x168, float:5.04E-43)
            float r8 = (float) r8
            float r13 = r7 * r8
            float r6 = (float) r6
            float r6 = r6 / r4
            float r6 = r6 - r3
            float r14 = r6 * r8
            com.microsoft.clarity.models.display.paints.shaders.SweepGradientShader r3 = new com.microsoft.clarity.models.display.paints.shaders.SweepGradientShader
            long r15 = r2.getTileMode()
            long r17 = r2.getGradFlags()
            java.util.List r19 = r2.getColors()
            java.util.List r20 = r2.getPos()
            java.util.List r21 = r2.getLocalMatrix()
            r11 = r3
            r11.<init>(r12, r13, r14, r15, r17, r19, r20, r21)
        L_0x01de:
            r8 = r3
            goto L_0x0479
        L_0x01e1:
            java.lang.String r2 = "SkImageShader"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x01eb
            goto L_0x02b2
        L_0x01eb:
            com.microsoft.clarity.models.display.paints.shaders.ImageShader r8 = r22.c(r23)
            goto L_0x0479
        L_0x01f1:
            java.lang.String r2 = "SkColor4Shader"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x01fb
            goto L_0x02b2
        L_0x01fb:
            com.microsoft.clarity.models.display.paints.Color4f r2 = new com.microsoft.clarity.models.display.paints.Color4f
            float r3 = r23.b()
            float r7 = r23.b()
            float r9 = r23.b()
            float r11 = r23.b()
            r2.<init>(r3, r7, r9, r11)
            int r3 = r23.l()
            if (r3 != r6) goto L_0x0235
            int r3 = r23.d()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r7 = 0
        L_0x0220:
            if (r7 >= r3) goto L_0x022f
            byte r8 = r23.a()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r4.add(r8)
            int r7 = r7 + r6
            goto L_0x0220
        L_0x022f:
            com.microsoft.clarity.models.display.paints.shaders.Color4Shader r3 = new com.microsoft.clarity.models.display.paints.shaders.Color4Shader
            r3.<init>(r2, r4)
            goto L_0x01de
        L_0x0235:
            com.microsoft.clarity.models.display.paints.shaders.Color4Shader r3 = new com.microsoft.clarity.models.display.paints.shaders.Color4Shader
            r3.<init>(r2, r8, r4, r8)
            goto L_0x01de
        L_0x023b:
            java.lang.String r2 = "SkRTShader"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x0244
            goto L_0x02b2
        L_0x0244:
            r1.a(r9, r5)
            goto L_0x0479
        L_0x0249:
            java.lang.String r2 = "SkLinearGradient"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x0252
            goto L_0x02b2
        L_0x0252:
            com.microsoft.clarity.models.display.paints.shaders.GradientShaderDescriptor r2 = b(r23)
            com.microsoft.clarity.models.display.common.Point r12 = new com.microsoft.clarity.models.display.common.Point
            float r3 = r23.b()
            float r4 = r23.b()
            r12.<init>(r3, r4)
            com.microsoft.clarity.models.display.common.Point r13 = new com.microsoft.clarity.models.display.common.Point
            float r3 = r23.b()
            float r4 = r23.b()
            r13.<init>(r3, r4)
            com.microsoft.clarity.models.display.paints.shaders.LinearGradientShader r3 = new com.microsoft.clarity.models.display.paints.shaders.LinearGradientShader
            long r14 = r2.getTileMode()
            long r16 = r2.getGradFlags()
            java.util.List r18 = r2.getColors()
            java.util.List r19 = r2.getPos()
            java.util.List r20 = r2.getLocalMatrix()
            r11 = r3
            r11.<init>(r12, r13, r14, r16, r18, r19, r20)
            goto L_0x01de
        L_0x028c:
            java.lang.String r3 = "SkLocalMatrixShader"
            boolean r3 = r7.equals(r3)
            if (r3 != 0) goto L_0x0295
            goto L_0x02b2
        L_0x0295:
            java.util.ArrayList r3 = r23.e()
            kotlin.jvm.internal.d r4 = kotlin.jvm.internal.u.a(r11)
            com.microsoft.clarity.models.display.common.Flattenable r2 = r0.a(r1, r2, r4, r5)
            com.microsoft.clarity.models.display.paints.shaders.Shader r2 = (com.microsoft.clarity.models.display.paints.shaders.Shader) r2
            com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader r8 = new com.microsoft.clarity.models.display.paints.shaders.LocalMatrixShader
            r8.<init>(r3, r2)
            goto L_0x0479
        L_0x02aa:
            java.lang.String r2 = "SkRadialGradient"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x02d5
        L_0x02b2:
            r1.a(r9, r5)
            com.microsoft.clarity.g.K r2 = r0.f15180a
            com.microsoft.clarity.c.d r3 = new com.microsoft.clarity.c.d
            java.lang.String r4 = "Unknown shader factory "
            java.lang.String r4 = r4.concat(r7)
            java.lang.Class r6 = r22.getClass()
            java.lang.String r6 = r6.getName()
            java.lang.String r7 = "Shader"
            r3.<init>(r4, r7, r6)
            com.microsoft.clarity.models.telemetry.ErrorType r4 = com.microsoft.clarity.models.telemetry.ErrorType.Parsing
            com.microsoft.clarity.i.l r2 = r2.f14758a
            r2.invoke(r3, r4)
            goto L_0x0479
        L_0x02d5:
            com.microsoft.clarity.models.display.paints.shaders.GradientShaderDescriptor r2 = b(r23)
            com.microsoft.clarity.models.display.common.Point r12 = new com.microsoft.clarity.models.display.common.Point
            float r3 = r23.b()
            float r4 = r23.b()
            r12.<init>(r3, r4)
            float r13 = r23.b()
            com.microsoft.clarity.models.display.paints.shaders.RadialGradientShader r3 = new com.microsoft.clarity.models.display.paints.shaders.RadialGradientShader
            long r14 = r2.getTileMode()
            long r16 = r2.getGradFlags()
            java.util.List r18 = r2.getColors()
            java.util.List r19 = r2.getPos()
            java.util.List r20 = r2.getLocalMatrix()
            r11 = r3
            r11.<init>(r12, r13, r14, r16, r18, r19, r20)
            goto L_0x01de
        L_0x0306:
            java.lang.Class<com.microsoft.clarity.models.display.paints.loopers.Looper> r11 = com.microsoft.clarity.models.display.paints.loopers.Looper.class
            kotlin.jvm.internal.d r11 = kotlin.jvm.internal.u.a(r11)
            boolean r11 = kotlin.jvm.internal.k.a(r3, r11)
            if (r11 == 0) goto L_0x0393
            java.lang.String r3 = "SkLayerDrawLooper"
            boolean r3 = kotlin.jvm.internal.k.a(r7, r3)
            if (r3 == 0) goto L_0x0370
            int r3 = r23.d()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r8 = 0
        L_0x0324:
            if (r8 >= r3) goto L_0x0369
            r9 = 4
            r1.a(r9, r5)
            int r9 = r23.d()
            int r11 = r23.d()
            int r12 = r23.l()
            if (r12 == 0) goto L_0x033a
            r12 = 1
            goto L_0x033b
        L_0x033a:
            r12 = 0
        L_0x033b:
            float r13 = r23.b()
            java.lang.Float r13 = java.lang.Float.valueOf(r13)
            float r14 = r23.b()
            java.lang.Float r14 = java.lang.Float.valueOf(r14)
            java.lang.Float[] r15 = new java.lang.Float[r4]
            r15[r5] = r13
            r15[r6] = r14
            java.util.ArrayList r13 = V3.b.b(r15)
            com.microsoft.clarity.models.display.paints.Paint r14 = r22.a(r23, r24)
            com.microsoft.clarity.models.display.paints.loopers.Layer r15 = new com.microsoft.clarity.models.display.paints.loopers.Layer
            com.microsoft.clarity.models.display.paints.loopers.LayerInfo r4 = new com.microsoft.clarity.models.display.paints.loopers.LayerInfo
            r4.<init>(r9, r11, r13, r12)
            r15.<init>(r4, r14)
            r7.add(r15)
            int r8 = r8 + r6
            r4 = 2
            goto L_0x0324
        L_0x0369:
            com.microsoft.clarity.models.display.paints.loopers.LayerDrawLooper r8 = new com.microsoft.clarity.models.display.paints.loopers.LayerDrawLooper
            r8.<init>(r7)
            goto L_0x0479
        L_0x0370:
            r1.a(r9, r5)
            com.microsoft.clarity.g.K r2 = r0.f15180a
            com.microsoft.clarity.c.d r3 = new com.microsoft.clarity.c.d
            java.lang.String r4 = "Unknown looper factory "
            java.lang.String r4 = A1.c.j(r4, r7)
            java.lang.Class r6 = r22.getClass()
            java.lang.String r6 = r6.getName()
            java.lang.String r7 = "Looper"
            r3.<init>(r4, r7, r6)
            com.microsoft.clarity.models.telemetry.ErrorType r4 = com.microsoft.clarity.models.telemetry.ErrorType.Parsing
            com.microsoft.clarity.i.l r2 = r2.f14758a
            r2.invoke(r3, r4)
            goto L_0x0479
        L_0x0393:
            java.lang.Class<com.microsoft.clarity.models.display.paints.patheffects.PathEffect> r2 = com.microsoft.clarity.models.display.paints.patheffects.PathEffect.class
            kotlin.jvm.internal.d r2 = kotlin.jvm.internal.u.a(r2)
            boolean r2 = kotlin.jvm.internal.k.a(r3, r2)
            if (r2 == 0) goto L_0x044b
            int r2 = r7.hashCode()
            r3 = -1718606998(0xffffffff9990236a, float:-1.4903555E-23)
            if (r2 == r3) goto L_0x03fd
            r3 = -813937690(0xffffffffcf7c4be6, float:-4.23283251E9)
            if (r2 == r3) goto L_0x03d5
            r3 = -550846682(0xffffffffdf2abf26, float:-1.2303594E19)
            if (r2 == r3) goto L_0x03cc
            r3 = 1771577571(0x699820e3, float:2.2989003E25)
            if (r2 == r3) goto L_0x03b8
            goto L_0x0405
        L_0x03b8:
            java.lang.String r2 = "SkCornerPathEffect"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x03c1
            goto L_0x0405
        L_0x03c1:
            float r2 = r23.b()
            com.microsoft.clarity.models.display.paints.patheffects.CornerPathEffect r3 = new com.microsoft.clarity.models.display.paints.patheffects.CornerPathEffect
            r3.<init>(r2)
            goto L_0x01de
        L_0x03cc:
            java.lang.String r2 = "SkPath1DPathEffectImpl"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x03de
            goto L_0x0405
        L_0x03d5:
            java.lang.String r2 = "SkPath1DPathEffect"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x03de
            goto L_0x0405
        L_0x03de:
            float r12 = r23.b()
            com.microsoft.clarity.models.display.paths.Path r13 = com.microsoft.clarity.m.t.b(r23)
            float r14 = r23.b()
            int r15 = r23.l()
            com.microsoft.clarity.models.display.paints.patheffects.Path1DPathEffect r2 = new com.microsoft.clarity.models.display.paints.patheffects.Path1DPathEffect
            if (r13 != 0) goto L_0x03f4
            goto L_0x0479
        L_0x03f4:
            r16 = 0
            r11 = r2
            r11.<init>(r12, r13, r14, r15, r16)
            r8 = r2
            goto L_0x0479
        L_0x03fd:
            java.lang.String r2 = "SkDashImpl"
            boolean r2 = r7.equals(r2)
            if (r2 != 0) goto L_0x0427
        L_0x0405:
            r1.a(r9, r5)
            com.microsoft.clarity.g.K r2 = r0.f15180a
            com.microsoft.clarity.c.d r3 = new com.microsoft.clarity.c.d
            java.lang.String r4 = "Unknown PathEffect factory "
            java.lang.String r4 = r4.concat(r7)
            java.lang.Class r6 = r22.getClass()
            java.lang.String r6 = r6.getName()
            java.lang.String r7 = "PathEffect"
            r3.<init>(r4, r7, r6)
            com.microsoft.clarity.models.telemetry.ErrorType r4 = com.microsoft.clarity.models.telemetry.ErrorType.Parsing
            com.microsoft.clarity.i.l r2 = r2.f14758a
            r2.invoke(r3, r4)
            goto L_0x0479
        L_0x0427:
            float r2 = r23.b()
            int r3 = r23.l()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r7 = 0
        L_0x0435:
            if (r7 >= r3) goto L_0x0444
            float r8 = r23.b()
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            r4.add(r8)
            int r7 = r7 + r6
            goto L_0x0435
        L_0x0444:
            com.microsoft.clarity.models.display.paints.patheffects.DashPathEffect r3 = new com.microsoft.clarity.models.display.paints.patheffects.DashPathEffect
            r3.<init>(r2, r4)
            goto L_0x01de
        L_0x044b:
            if (r26 != 0) goto L_0x0479
            com.microsoft.clarity.g.K r2 = r0.f15180a
            com.microsoft.clarity.c.d r4 = new com.microsoft.clarity.c.d
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Unknown flattenable class "
            r6.<init>(r7)
            kotlin.jvm.internal.d r3 = (kotlin.jvm.internal.d) r3
            java.lang.String r3 = r3.c()
            r6.append(r3)
            java.lang.String r3 = r6.toString()
            java.lang.Class r6 = r22.getClass()
            java.lang.String r6 = r6.getName()
            java.lang.String r7 = "Flattenable"
            r4.<init>(r3, r7, r6)
            com.microsoft.clarity.models.telemetry.ErrorType r3 = com.microsoft.clarity.models.telemetry.ErrorType.Parsing
            com.microsoft.clarity.i.l r2 = r2.f14758a
            r2.invoke(r4, r3)
        L_0x0479:
            int r2 = r1.f15171b
            int r10 = r10 - r2
            r1.a(r10, r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.microsoft.clarity.m.l.a(com.microsoft.clarity.m.d, java.util.List, b8.c, boolean):com.microsoft.clarity.models.display.common.Flattenable");
    }
}
