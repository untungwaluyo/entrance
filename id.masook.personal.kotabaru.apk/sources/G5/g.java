package G5;

import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PathEffect;
import android.graphics.Picture;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.text.TextPaint;
import io.sentry.internal.debugmeta.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

public final class g extends DefaultHandler {

    /* renamed from: A  reason: collision with root package name */
    public int f1465A = 0;

    /* renamed from: B  reason: collision with root package name */
    public boolean f1466B = false;

    /* renamed from: C  reason: collision with root package name */
    public final RectF f1467C = new RectF();

    /* renamed from: a  reason: collision with root package name */
    public final a f1468a;

    /* renamed from: b  reason: collision with root package name */
    public Picture f1469b;

    /* renamed from: c  reason: collision with root package name */
    public Canvas f1470c;

    /* renamed from: d  reason: collision with root package name */
    public Paint f1471d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1472e = false;

    /* renamed from: f  reason: collision with root package name */
    public final Stack f1473f = new Stack();

    /* renamed from: g  reason: collision with root package name */
    public final Stack f1474g = new Stack();

    /* renamed from: h  reason: collision with root package name */
    public Paint f1475h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f1476i = false;
    public final Stack j = new Stack();

    /* renamed from: k  reason: collision with root package name */
    public final Stack f1477k = new Stack();

    /* renamed from: l  reason: collision with root package name */
    public RectF f1478l = new RectF();

    /* renamed from: m  reason: collision with root package name */
    public RectF f1479m = new RectF();

    /* renamed from: n  reason: collision with root package name */
    public RectF f1480n = null;

    /* renamed from: o  reason: collision with root package name */
    public final RectF f1481o = new RectF(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: p  reason: collision with root package name */
    public final Stack f1482p = new Stack();

    /* renamed from: q  reason: collision with root package name */
    public final Stack f1483q = new Stack();

    /* renamed from: r  reason: collision with root package name */
    public final HashMap f1484r = new HashMap();

    /* renamed from: s  reason: collision with root package name */
    public c f1485s = null;

    /* renamed from: t  reason: collision with root package name */
    public final Stack f1486t = new Stack();

    /* renamed from: u  reason: collision with root package name */
    public final Stack f1487u = new Stack();

    /* renamed from: v  reason: collision with root package name */
    public final HashMap f1488v = new HashMap();

    /* renamed from: w  reason: collision with root package name */
    public boolean f1489w = false;
    public final Stack x = new Stack();

    /* renamed from: y  reason: collision with root package name */
    public final Matrix f1490y = new Matrix();

    /* renamed from: z  reason: collision with root package name */
    public boolean f1491z = false;

    public g(a aVar) {
        this.f1468a = aVar;
    }

    public static void a(g gVar, Attributes attributes, c cVar, TextPaint textPaint) {
        int i6;
        Typeface typeface;
        if (!"none".equals(attributes.getValue("display"))) {
            Float d9 = a.d(a.c("font-size", attributes), (Float) null);
            if (d9 == null) {
                d9 = a.d(cVar.l("font-size"), (Float) null);
            }
            if (d9 != null) {
                textPaint.setTextSize(d9.floatValue());
            }
            gVar.f1468a.getClass();
            Typeface typeface2 = textPaint.getTypeface();
            String c9 = a.c("font-family", attributes);
            if (c9 == null) {
                c9 = cVar.l("font-family");
            }
            String c10 = a.c("font-style", attributes);
            if (c10 == null) {
                c10 = cVar.l("font-style");
            }
            String c11 = a.c("font-weight", attributes);
            if (c11 == null) {
                c11 = cVar.l("font-weight");
            }
            if ("italic".equals(c10)) {
                i6 = 2;
            } else {
                i6 = 0;
            }
            if ("bold".equals(c11)) {
                i6 |= 1;
            }
            if (typeface2 == null) {
                typeface = Typeface.create(c9, i6);
            } else {
                typeface = Typeface.create(typeface2, i6);
            }
            if (typeface != null) {
                textPaint.setTypeface(typeface);
            }
            if (h(attributes) != null) {
                textPaint.setTextAlign(h(attributes));
            }
        }
    }

    public static void b(c cVar, Integer num, boolean z9, Paint paint) {
        String str;
        paint.setShader((Shader) null);
        paint.setColor((num.intValue() & 16777215) | -16777216);
        Float o5 = cVar.o("opacity");
        if (z9) {
            str = "fill-opacity";
        } else {
            str = "stroke-opacity";
        }
        Float o9 = cVar.o(str);
        if (o5 == null) {
            o5 = o9;
        } else if (o9 != null) {
            o5 = Float.valueOf(o9.floatValue() * o5.floatValue());
        }
        if (o5 == null) {
            paint.setAlpha(255);
        } else {
            paint.setAlpha((int) (o5.floatValue() * 255.0f));
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [G5.c, java.lang.Object] */
    public static c d(boolean z9, Attributes attributes) {
        Shader.TileMode tileMode;
        ? obj = new Object();
        obj.f1446k = new ArrayList();
        obj.f1447l = new ArrayList();
        obj.f1448m = null;
        obj.f1449n = null;
        obj.f1450o = false;
        obj.f1437a = a.c("id", attributes);
        obj.f1439c = z9;
        if (z9) {
            obj.f1440d = a.d(a.c("x1", attributes), Float.valueOf(0.0f)).floatValue();
            obj.f1442f = a.d(a.c("x2", attributes), Float.valueOf(1.0f)).floatValue();
            obj.f1441e = a.d(a.c("y1", attributes), Float.valueOf(0.0f)).floatValue();
            obj.f1443g = a.d(a.c("y2", attributes), Float.valueOf(0.0f)).floatValue();
        } else {
            obj.f1444h = a.d(a.c("cx", attributes), Float.valueOf(0.0f)).floatValue();
            obj.f1445i = a.d(a.c("cy", attributes), Float.valueOf(0.0f)).floatValue();
            obj.j = a.d(a.c("r", attributes), Float.valueOf(0.0f)).floatValue();
        }
        String c9 = a.c("gradientTransform", attributes);
        if (c9 != null) {
            obj.f1448m = a.a(c9);
        }
        String c10 = a.c("spreadMethod", attributes);
        if (c10 == null) {
            c10 = "pad";
        }
        if (c10.equals("reflect")) {
            tileMode = Shader.TileMode.MIRROR;
        } else if (c10.equals("repeat")) {
            tileMode = Shader.TileMode.REPEAT;
        } else {
            tileMode = Shader.TileMode.CLAMP;
        }
        obj.f1451p = tileMode;
        String c11 = a.c("gradientUnits", attributes);
        if (c11 == null) {
            c11 = "objectBoundingBox";
        }
        obj.f1450o = !c11.equals("userSpaceOnUse");
        String c12 = a.c("href", attributes);
        if (c12 != null) {
            if (c12.startsWith("#")) {
                c12 = c12.substring(1);
            }
            obj.f1438b = c12;
        }
        return obj;
    }

    public static Paint.Align h(Attributes attributes) {
        String c9 = a.c("text-anchor", attributes);
        if (c9 == null) {
            return null;
        }
        if ("middle".equals(c9)) {
            return Paint.Align.CENTER;
        }
        if ("end".equals(c9)) {
            return Paint.Align.RIGHT;
        }
        return Paint.Align.LEFT;
    }

    public final boolean c(c cVar, RectF rectF) {
        Shader shader;
        if ("none".equals(cVar.l("display"))) {
            return false;
        }
        String l5 = cVar.l("fill");
        if (l5 != null) {
            if (l5.startsWith("url(#")) {
                c cVar2 = (c) this.f1484r.get(l5.substring(5, l5.length() - 1));
                if (cVar2 != null) {
                    shader = cVar2.f1449n;
                } else {
                    shader = null;
                }
                if (shader != null) {
                    this.f1475h.setShader(shader);
                    if (rectF != null) {
                        Matrix matrix = this.f1490y;
                        matrix.set(cVar2.f1448m);
                        if (cVar2.f1450o) {
                            matrix.preTranslate(rectF.left, rectF.top);
                            matrix.preScale(rectF.width(), rectF.height());
                        }
                        shader.setLocalMatrix(matrix);
                    }
                    return true;
                }
                this.f1475h.setShader((Shader) null);
                b(cVar, -16777216, true, this.f1475h);
                return true;
            } else if (l5.equalsIgnoreCase("none")) {
                this.f1475h.setShader((Shader) null);
                this.f1475h.setColor(0);
                return false;
            } else {
                this.f1475h.setShader((Shader) null);
                Integer m4 = cVar.m("fill");
                if (m4 != null) {
                    b(cVar, m4, true, this.f1475h);
                    return true;
                }
                String str = a.f1429b;
                b(cVar, -16777216, true, this.f1475h);
                return true;
            }
        } else if (!this.f1476i) {
            this.f1475h.setShader((Shader) null);
            this.f1475h.setColor(-16777216);
            return true;
        } else if (this.f1475h.getColor() != 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void characters(char[] cArr, int i6, int i9) {
        Stack stack = this.f1486t;
        if (!stack.isEmpty()) {
            f fVar = (f) stack.peek();
            if (fVar.f1461h == null) {
                fVar.f1461h = new String(cArr, i6, i9);
            } else {
                fVar.f1461h += new String(cArr, i6, i9);
            }
            String str = a.f1429b;
        }
    }

    public final void e(float f9, float f10) {
        RectF rectF = this.f1481o;
        if (f9 < rectF.left) {
            rectF.left = f9;
        }
        if (f9 > rectF.right) {
            rectF.right = f9;
        }
        if (f10 < rectF.top) {
            rectF.top = f10;
        }
        if (f10 > rectF.bottom) {
            rectF.bottom = f10;
        }
    }

    public final void endDocument() {
        this.f1488v.clear();
        this.f1483q.clear();
    }

    public final void endElement(String str, String str2, String str3) {
        c cVar;
        f fVar;
        TextPaint textPaint;
        Stack stack = this.x;
        if (stack.empty() || !str2.equals(stack.peek())) {
            str2.getClass();
            HashMap hashMap = this.f1484r;
            char c9 = 65535;
            switch (str2.hashCode()) {
                case -916589195:
                    if (str2.equals("linearGradient")) {
                        c9 = 0;
                        break;
                    }
                    break;
                case 103:
                    if (str2.equals("g")) {
                        c9 = 1;
                        break;
                    }
                    break;
                case 114276:
                    if (str2.equals("svg")) {
                        c9 = 2;
                        break;
                    }
                    break;
                case 3079438:
                    if (str2.equals("defs")) {
                        c9 = 3;
                        break;
                    }
                    break;
                case 3556653:
                    if (str2.equals("text")) {
                        c9 = 4;
                        break;
                    }
                    break;
                case 110665150:
                    if (str2.equals("tspan")) {
                        c9 = 5;
                        break;
                    }
                    break;
                case 763377263:
                    if (str2.equals("radialGradient")) {
                        c9 = 6;
                        break;
                    }
                    break;
                case 917656469:
                    if (str2.equals("clipPath")) {
                        c9 = 7;
                        break;
                    }
                    break;
            }
            switch (c9) {
                case 0:
                case 6:
                    c cVar2 = this.f1485s;
                    String str4 = cVar2.f1437a;
                    if (str4 != null) {
                        hashMap.put(str4, cVar2);
                        return;
                    }
                    return;
                case 1:
                    String str5 = ((e) this.f1487u.pop()).f1453a;
                    i();
                    if (this.f1466B) {
                        this.f1466B = false;
                    }
                    if (this.f1491z) {
                        int i6 = this.f1465A - 1;
                        this.f1465A = i6;
                        if (i6 == 0) {
                            this.f1491z = false;
                        }
                    }
                    j();
                    this.f1475h = (Paint) this.j.pop();
                    this.f1476i = ((Boolean) this.f1477k.pop()).booleanValue();
                    this.f1471d = (Paint) this.f1473f.pop();
                    this.f1472e = ((Boolean) this.f1474g.pop()).booleanValue();
                    this.f1470c.restore();
                    return;
                case 2:
                    this.f1468a.getClass();
                    this.f1469b.endRecording();
                    return;
                case 3:
                    for (c cVar3 : hashMap.values()) {
                        String str6 = cVar3.f1438b;
                        if (!(str6 == null || (cVar = (c) hashMap.get(str6)) == null)) {
                            cVar3.f1438b = cVar.f1437a;
                            cVar3.f1446k = cVar.f1446k;
                            cVar3.f1447l = cVar.f1447l;
                            if (cVar3.f1448m == null) {
                                cVar3.f1448m = cVar.f1448m;
                            } else if (cVar.f1448m != null) {
                                Matrix matrix = new Matrix(cVar.f1448m);
                                matrix.preConcat(cVar3.f1448m);
                                cVar3.f1448m = matrix;
                            }
                        }
                        int size = cVar3.f1447l.size();
                        int[] iArr = new int[size];
                        for (int i9 = 0; i9 < size; i9++) {
                            iArr[i9] = ((Integer) cVar3.f1447l.get(i9)).intValue();
                        }
                        int size2 = cVar3.f1446k.size();
                        float[] fArr = new float[size2];
                        for (int i10 = 0; i10 < size2; i10++) {
                            fArr[i10] = ((Float) cVar3.f1446k.get(i10)).floatValue();
                        }
                        if (size == 0) {
                            String str7 = a.f1429b;
                        }
                        if (cVar3.f1439c) {
                            cVar3.f1449n = new LinearGradient(cVar3.f1440d, cVar3.f1441e, cVar3.f1442f, cVar3.f1443g, iArr, fArr, cVar3.f1451p);
                        } else {
                            cVar3.f1449n = new RadialGradient(cVar3.f1444h, cVar3.f1445i, cVar3.j, iArr, fArr, cVar3.f1451p);
                        }
                    }
                    this.f1489w = false;
                    return;
                case 4:
                case 5:
                    Stack stack2 = this.f1486t;
                    if (!stack2.isEmpty() && (fVar = (f) stack2.pop()) != null) {
                        Canvas canvas = this.f1470c;
                        if (fVar.f1461h != null) {
                            Rect rect = new Rect();
                            TextPaint textPaint2 = fVar.f1459f;
                            TextPaint textPaint3 = fVar.f1460g;
                            if (textPaint2 == null) {
                                textPaint = textPaint3;
                            } else {
                                textPaint = textPaint2;
                            }
                            String str8 = fVar.f1461h;
                            textPaint.getTextBounds(str8, 0, str8.length(), rect);
                            int i11 = fVar.j;
                            if (i11 == 1) {
                                fVar.f1457d = (float) (-rect.centerY());
                            } else if (i11 == 2) {
                                fVar.f1457d = (float) rect.height();
                            }
                            float measureText = textPaint.measureText(fVar.f1461h);
                            int i12 = fVar.f1462i;
                            if (i12 == 1) {
                                fVar.f1456c = (-measureText) / 2.0f;
                            } else if (i12 == 2) {
                                fVar.f1456c = -measureText;
                            }
                            RectF rectF = fVar.f1463k;
                            float f9 = fVar.f1454a;
                            float f10 = fVar.f1455b;
                            rectF.set(f9, f10, measureText + f9, ((float) rect.height()) + f10);
                            if (fVar.f1461h != null) {
                                if (textPaint3 != null) {
                                    fVar.a(canvas, fVar, true);
                                }
                                if (textPaint2 != null) {
                                    fVar.a(canvas, fVar, false);
                                }
                            }
                        }
                    }
                    if (str2.equals("text")) {
                        j();
                        return;
                    }
                    return;
                case 7:
                    if (this.f1491z) {
                        int i13 = this.f1465A - 1;
                        this.f1465A = i13;
                        if (i13 == 0) {
                            this.f1491z = false;
                            return;
                        }
                        return;
                    }
                    return;
                default:
                    return;
            }
        } else {
            stack.pop();
        }
    }

    public final void f(RectF rectF, Paint paint) {
        float f9;
        RectF rectF2 = this.f1467C;
        ((Matrix) this.f1483q.peek()).mapRect(rectF2, rectF);
        if (paint == null) {
            f9 = 0.0f;
        } else {
            f9 = this.f1471d.getStrokeWidth() / 2.0f;
        }
        e(rectF2.left - f9, rectF2.top - f9);
        e(rectF2.right + f9, rectF2.bottom + f9);
    }

    public final boolean g(c cVar, RectF rectF) {
        Shader shader;
        if ("none".equals(cVar.l("display"))) {
            return false;
        }
        String l5 = cVar.l("stroke");
        if (l5 != null) {
            if (l5.equalsIgnoreCase("none")) {
                this.f1471d.setShader((Shader) null);
                this.f1471d.setPathEffect((PathEffect) null);
                this.f1471d.setColor(0);
                return false;
            }
            Float o5 = cVar.o("stroke-width");
            if (o5 != null) {
                this.f1471d.setStrokeWidth(o5.floatValue());
            }
            String l7 = cVar.l("stroke-dasharray");
            if (l7 == null || l7.equalsIgnoreCase("none")) {
                this.f1471d.setPathEffect((PathEffect) null);
            } else {
                String[] split = l7.split(", ?");
                float[] fArr = new float[split.length];
                for (int i6 = 0; i6 < split.length; i6++) {
                    fArr[i6] = Float.parseFloat(split[i6]);
                }
                this.f1471d.setPathEffect(new DashPathEffect(fArr, 0.0f));
            }
            String l8 = cVar.l("stroke-linecap");
            if ("round".equals(l8)) {
                this.f1471d.setStrokeCap(Paint.Cap.ROUND);
            } else if ("square".equals(l8)) {
                this.f1471d.setStrokeCap(Paint.Cap.SQUARE);
            } else if ("butt".equals(l8)) {
                this.f1471d.setStrokeCap(Paint.Cap.BUTT);
            }
            String l9 = cVar.l("stroke-linejoin");
            if ("miter".equals(l9)) {
                this.f1471d.setStrokeJoin(Paint.Join.MITER);
            } else if ("round".equals(l9)) {
                this.f1471d.setStrokeJoin(Paint.Join.ROUND);
            } else if ("bevel".equals(l9)) {
                this.f1471d.setStrokeJoin(Paint.Join.BEVEL);
            }
            this.f1471d.setStyle(Paint.Style.STROKE);
            if (l5.startsWith("url(#")) {
                c cVar2 = (c) this.f1484r.get(l5.substring(5, l5.length() - 1));
                if (cVar2 != null) {
                    shader = cVar2.f1449n;
                } else {
                    shader = null;
                }
                if (shader != null) {
                    this.f1471d.setShader(shader);
                    if (rectF != null) {
                        Matrix matrix = this.f1490y;
                        matrix.set(cVar2.f1448m);
                        if (cVar2.f1450o) {
                            matrix.preTranslate(rectF.left, rectF.top);
                            matrix.preScale(rectF.width(), rectF.height());
                        }
                        shader.setLocalMatrix(matrix);
                    }
                    return true;
                }
                String str = a.f1429b;
                this.f1471d.setShader((Shader) null);
                b(cVar, -16777216, true, this.f1471d);
                return true;
            }
            Integer m4 = cVar.m("stroke");
            if (m4 != null) {
                b(cVar, m4, false, this.f1471d);
                return true;
            }
            String str2 = a.f1429b;
            b(cVar, -16777216, true, this.f1471d);
            return true;
        } else if (!this.f1472e) {
            this.f1471d.setShader((Shader) null);
            this.f1471d.setColor(0);
            return false;
        } else if (this.f1471d.getColor() != 0) {
            return true;
        } else {
            return false;
        }
    }

    public final void i() {
        this.f1468a.getClass();
    }

    public final void j() {
        if (((Boolean) this.f1482p.pop()).booleanValue()) {
            this.f1470c.restore();
            this.f1483q.pop();
        }
    }

    public final void k(Attributes attributes) {
        boolean z9;
        String c9 = a.c("transform", attributes);
        if (c9 != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f1482p.push(Boolean.valueOf(z9));
        if (z9) {
            this.f1470c.save();
            Matrix a3 = a.a(c9);
            if (a3 != null) {
                this.f1470c.concat(a3);
                Stack stack = this.f1483q;
                a3.postConcat((Matrix) stack.peek());
                stack.push(a3);
            }
        }
    }

    public final void startDocument() {
        Paint paint = new Paint();
        this.f1471d = paint;
        paint.setAntiAlias(true);
        this.f1471d.setStyle(Paint.Style.STROKE);
        Paint paint2 = new Paint();
        this.f1475h = paint2;
        paint2.setAntiAlias(true);
        this.f1475h.setStyle(Paint.Style.FILL);
        this.f1483q.push(new Matrix());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: G5.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v7, resolved type: G5.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v19, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v1, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v20, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v21, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v6, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v7, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v22, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v8, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v9, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v8, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v18, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r28v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v4, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v17, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v5, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v4, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r24v5, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v28, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v15, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v10, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v6, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v1, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v3, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v7, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v11, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v33, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v34, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v35, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v10, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v14, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v33, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v36, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v18, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v15, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v14, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v19, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v38, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v35, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v20, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v15, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v12, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v16, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v21, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v36, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v39, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v17, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v22, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v38, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v15, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v9, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v5, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v10, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v16, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v39, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v40, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v7, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v22, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v2, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v24, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v41, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v19, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v41, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v18, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v42, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v42, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v25, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v24, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v20, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v43, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v27, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v21, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v26, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v44, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v22, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v27, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v45, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v28, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v23, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v17, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v24, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v29, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v47, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v18, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v48, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v19, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v49, resolved type: float} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v53, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v22, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r4v4, types: [java.lang.Object, G5.j] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:228:0x06bc, code lost:
        r18 = r3;
        r31 = r4;
        r0 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:229:0x06c1, code lost:
        r22 = r14;
        r23 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:230:0x06c6, code lost:
        r6 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:232:0x06d8, code lost:
        r22 = r14;
        r23 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x06dc, code lost:
        r6 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x077d, code lost:
        r18 = r3;
        r31 = r4;
        r0 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:254:0x0797, code lost:
        r7 = r7 + r1;
        r8 = r8 + r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:306:0x09dc, code lost:
        if (r6 != false) goto L_0x09e0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:307:0x09de, code lost:
        r9 = r7;
        r10 = r8;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void startElement(java.lang.String r35, java.lang.String r36, java.lang.String r37, org.xml.sax.Attributes r38) {
        /*
            r34 = this;
            r0 = r34
            r1 = r36
            r2 = r38
            r4 = 1
            java.util.Stack r5 = r0.x
            boolean r6 = r5.empty()
            if (r6 != 0) goto L_0x0010
            return
        L_0x0010:
            java.lang.String r6 = "id"
            java.lang.String r6 = G5.a.c(r6, r2)
            android.graphics.Paint r7 = r0.f1471d
            r8 = 255(0xff, float:3.57E-43)
            r7.setAlpha(r8)
            android.graphics.Paint r7 = r0.f1475h
            r7.setAlpha(r8)
            boolean r7 = r0.f1466B
            java.lang.String r8 = "y"
            java.lang.String r9 = "x"
            java.lang.String r10 = "rect"
            java.lang.String r11 = "height"
            java.lang.String r12 = "width"
            r13 = 0
            r14 = 0
            if (r7 == 0) goto L_0x0086
            boolean r1 = r1.equals(r10)
            if (r1 == 0) goto L_0x0085
            java.lang.String r1 = G5.a.c(r9, r2)
            java.lang.Float r1 = G5.a.d(r1, r14)
            if (r1 != 0) goto L_0x0046
            java.lang.Float r1 = java.lang.Float.valueOf(r13)
        L_0x0046:
            java.lang.String r3 = G5.a.c(r8, r2)
            java.lang.Float r3 = G5.a.d(r3, r14)
            if (r3 != 0) goto L_0x0054
            java.lang.Float r3 = java.lang.Float.valueOf(r13)
        L_0x0054:
            java.lang.String r4 = G5.a.c(r12, r2)
            java.lang.Float r4 = G5.a.d(r4, r14)
            java.lang.String r2 = G5.a.c(r11, r2)
            java.lang.Float r2 = G5.a.d(r2, r14)
            android.graphics.RectF r5 = new android.graphics.RectF
            float r6 = r1.floatValue()
            float r7 = r3.floatValue()
            float r1 = r1.floatValue()
            float r4 = r4.floatValue()
            float r4 = r4 + r1
            float r1 = r3.floatValue()
            float r2 = r2.floatValue()
            float r2 = r2 + r1
            r5.<init>(r6, r7, r4, r2)
            r0.f1480n = r5
        L_0x0085:
            return
        L_0x0086:
            boolean r7 = r0.f1491z
            java.lang.String r15 = "path"
            if (r7 != 0) goto L_0x0095
            java.lang.String r7 = "use"
            boolean r7 = r1.equals(r7)
            if (r7 == 0) goto L_0x0095
            r1 = r15
        L_0x0095:
            java.lang.String r7 = "svg"
            boolean r7 = r1.equals(r7)
            G5.a r14 = r0.f1468a
            r3 = 0
            if (r7 == 0) goto L_0x0166
            java.lang.String r1 = "viewBox"
            java.lang.String r1 = G5.a.c(r1, r2)
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 == 0) goto L_0x00f1
            java.lang.String r2 = " "
            java.lang.String[] r1 = r1.split(r2)
            int r2 = r1.length
            r6 = 4
            if (r2 != r6) goto L_0x011f
            r2 = r1[r3]
            java.lang.Float r3 = java.lang.Float.valueOf(r13)
            java.lang.Float r2 = G5.a.d(r2, r3)
            float r2 = r2.floatValue()
            r3 = r1[r4]
            java.lang.Float r4 = java.lang.Float.valueOf(r13)
            java.lang.Float r3 = G5.a.d(r3, r4)
            float r3 = r3.floatValue()
            r4 = 2
            r4 = r1[r4]
            java.lang.Float r6 = java.lang.Float.valueOf(r5)
            java.lang.Float r4 = G5.a.d(r4, r6)
            float r4 = r4.floatValue()
            r6 = 3
            r1 = r1[r6]
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            java.lang.Float r1 = G5.a.d(r1, r5)
            float r5 = r1.floatValue()
            r1 = r5
            r5 = r4
            goto L_0x0122
        L_0x00f1:
            java.lang.String r1 = G5.a.c(r12, r2)
            r3 = 0
            java.lang.Float r1 = G5.a.d(r1, r3)
            java.lang.String r2 = G5.a.c(r11, r2)
            java.lang.Float r2 = G5.a.d(r2, r3)
            if (r1 == 0) goto L_0x011f
            if (r2 == 0) goto L_0x011f
            float r1 = r1.floatValue()
            double r3 = (double) r1
            double r3 = java.lang.Math.ceil(r3)
            int r1 = (int) r3
            float r5 = (float) r1
            float r1 = r2.floatValue()
            double r1 = (double) r1
            double r1 = java.lang.Math.ceil(r1)
            int r1 = (int) r1
            float r1 = (float) r1
        L_0x011c:
            r2 = 0
            r3 = 0
            goto L_0x0122
        L_0x011f:
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            goto L_0x011c
        L_0x0122:
            int r4 = (r5 > r13 ? 1 : (r5 == r13 ? 0 : -1))
            if (r4 < 0) goto L_0x012a
            int r4 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r4 >= 0) goto L_0x012e
        L_0x012a:
            r5 = 1120403456(0x42c80000, float:100.0)
            r1 = 1120403456(0x42c80000, float:100.0)
        L_0x012e:
            android.graphics.RectF r4 = new android.graphics.RectF
            float r5 = r5 + r2
            float r1 = r1 + r3
            r4.<init>(r2, r3, r5, r1)
            r0.f1480n = r4
            android.graphics.Picture r1 = r0.f1469b
            float r2 = r4.width()
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            int r2 = (int) r2
            android.graphics.RectF r3 = r0.f1480n
            float r3 = r3.height()
            double r3 = (double) r3
            double r3 = java.lang.Math.ceil(r3)
            int r3 = (int) r3
            android.graphics.Canvas r1 = r1.beginRecording(r2, r3)
            r0.f1470c = r1
            android.graphics.RectF r2 = r0.f1480n
            float r3 = r2.left
            float r3 = -r3
            float r2 = r2.top
            float r2 = -r2
            r1.translate(r3, r2)
            r14.getClass()
        L_0x0163:
            r2 = r0
            goto L_0x0ac1
        L_0x0166:
            java.lang.String r7 = "defs"
            boolean r7 = r1.equals(r7)
            if (r7 == 0) goto L_0x0171
            r0.f1489w = r4
            goto L_0x0163
        L_0x0171:
            java.lang.String r7 = "linearGradient"
            boolean r7 = r1.equals(r7)
            if (r7 == 0) goto L_0x0180
            G5.c r1 = d(r4, r2)
            r0.f1485s = r1
            goto L_0x0163
        L_0x0180:
            java.lang.String r7 = "radialGradient"
            boolean r7 = r1.equals(r7)
            if (r7 == 0) goto L_0x018f
            G5.c r1 = d(r3, r2)
            r0.f1485s = r1
            goto L_0x0163
        L_0x018f:
            java.lang.String r7 = "stop"
            boolean r7 = r1.equals(r7)
            r16 = 1132396544(0x437f0000, float:255.0)
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r7 == 0) goto L_0x01e7
            G5.c r1 = r0.f1485s
            if (r1 == 0) goto L_0x0163
            io.sentry.internal.debugmeta.c r1 = new io.sentry.internal.debugmeta.c
            r1.<init>((org.xml.sax.Attributes) r2)
            java.lang.String r2 = "offset"
            java.lang.Float r2 = r1.o(r2)
            if (r2 != 0) goto L_0x01b0
            java.lang.Float r2 = java.lang.Float.valueOf(r13)
        L_0x01b0:
            java.lang.String r4 = "stop-color"
            java.lang.Integer r4 = r1.m(r4)
            int r4 = r4.intValue()
            java.lang.String r5 = "stop-opacity"
            java.lang.Float r1 = r1.o(r5)
            if (r1 != 0) goto L_0x01c6
            java.lang.Float r1 = java.lang.Float.valueOf(r3)
        L_0x01c6:
            float r1 = r1.floatValue()
            float r1 = r1 * r16
            int r1 = java.lang.Math.round(r1)
            int r1 = r1 << 24
            r1 = r1 | r4
            G5.c r3 = r0.f1485s
            java.util.ArrayList r3 = r3.f1446k
            r3.add(r2)
            G5.c r2 = r0.f1485s
            java.util.ArrayList r2 = r2.f1447l
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.add(r1)
            goto L_0x0163
        L_0x01e7:
            java.lang.String r7 = "g"
            boolean r7 = r1.equals(r7)
            if (r7 == 0) goto L_0x02d2
            io.sentry.internal.debugmeta.c r1 = new io.sentry.internal.debugmeta.c
            r1.<init>((org.xml.sax.Attributes) r2)
            java.lang.String r5 = "bounds"
            boolean r5 = r5.equalsIgnoreCase(r6)
            if (r5 == 0) goto L_0x01fe
            r0.f1466B = r4
        L_0x01fe:
            boolean r5 = r0.f1491z
            if (r5 == 0) goto L_0x0207
            int r5 = r0.f1465A
            int r5 = r5 + r4
            r0.f1465A = r5
        L_0x0207:
            java.lang.String r5 = "display"
            java.lang.String r5 = r1.l(r5)
            java.lang.String r7 = "none"
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L_0x021d
            boolean r5 = r0.f1491z
            if (r5 != 0) goto L_0x021d
            r0.f1491z = r4
            r0.f1465A = r4
        L_0x021d:
            java.lang.String r5 = "opacity"
            java.lang.String r7 = G5.a.c(r5, r2)
            r8 = 0
            java.lang.Float r7 = G5.a.d(r7, r8)
            if (r7 != 0) goto L_0x022e
            java.lang.Float r7 = r1.o(r5)
        L_0x022e:
            if (r7 == 0) goto L_0x0266
            float r5 = r7.floatValue()
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x0266
            android.graphics.Canvas r3 = r0.f1470c
            android.graphics.Matrix r3 = r3.getMatrix()
            r3.invert(r3)
            android.graphics.RectF r5 = new android.graphics.RectF
            android.graphics.Canvas r8 = r0.f1470c
            int r8 = r8.getWidth()
            float r8 = (float) r8
            android.graphics.Canvas r9 = r0.f1470c
            int r9 = r9.getHeight()
            float r9 = (float) r9
            r5.<init>(r13, r13, r8, r9)
            r3.mapRect(r5)
            android.graphics.Canvas r3 = r0.f1470c
            float r7 = r7.floatValue()
            float r7 = r7 * r16
            int r7 = (int) r7
            r8 = 31
            r3.saveLayerAlpha(r5, r7, r8)
            goto L_0x026b
        L_0x0266:
            android.graphics.Canvas r3 = r0.f1470c
            r3.save()
        L_0x026b:
            r0.k(r2)
            java.util.Stack r2 = r0.j
            android.graphics.Paint r3 = new android.graphics.Paint
            android.graphics.Paint r5 = r0.f1475h
            r3.<init>(r5)
            r2.push(r3)
            java.util.Stack r2 = r0.f1473f
            android.graphics.Paint r3 = new android.graphics.Paint
            android.graphics.Paint r5 = r0.f1471d
            r3.<init>(r5)
            r2.push(r3)
            java.util.Stack r2 = r0.f1477k
            boolean r3 = r0.f1476i
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r2.push(r3)
            java.util.Stack r2 = r0.f1474g
            boolean r3 = r0.f1472e
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r2.push(r3)
            r2 = 0
            r0.c(r1, r2)
            r0.g(r1, r2)
            boolean r2 = r0.f1476i
            java.lang.String r3 = "fill"
            java.lang.String r3 = r1.l(r3)
            if (r3 == 0) goto L_0x02af
            r3 = 1
            goto L_0x02b0
        L_0x02af:
            r3 = 0
        L_0x02b0:
            r2 = r2 | r3
            r0.f1476i = r2
            boolean r2 = r0.f1472e
            java.lang.String r3 = "stroke"
            java.lang.String r1 = r1.l(r3)
            if (r1 == 0) goto L_0x02be
            goto L_0x02bf
        L_0x02be:
            r4 = 0
        L_0x02bf:
            r1 = r2 | r4
            r0.f1472e = r1
            G5.e r1 = new G5.e
            r1.<init>(r6)
            java.util.Stack r2 = r0.f1487u
            r2.push(r1)
            r14.getClass()
            goto L_0x0163
        L_0x02d2:
            boolean r7 = r0.f1491z
            java.lang.String r3 = "ry"
            java.lang.String r4 = "rx"
            r17 = 1073741824(0x40000000, float:2.0)
            if (r7 != 0) goto L_0x03ec
            boolean r7 = r1.equals(r10)
            if (r7 == 0) goto L_0x03ec
            java.lang.Float r1 = java.lang.Float.valueOf(r13)
            java.lang.String r5 = G5.a.c(r9, r2)
            java.lang.Float r1 = G5.a.d(r5, r1)
            java.lang.Float r5 = java.lang.Float.valueOf(r13)
            java.lang.String r6 = G5.a.c(r8, r2)
            java.lang.Float r5 = G5.a.d(r6, r5)
            java.lang.String r6 = G5.a.c(r12, r2)
            r7 = 0
            java.lang.Float r6 = G5.a.d(r6, r7)
            java.lang.String r8 = G5.a.c(r11, r2)
            java.lang.Float r8 = G5.a.d(r8, r7)
            java.lang.String r4 = G5.a.c(r4, r2)
            java.lang.Float r4 = G5.a.d(r4, r7)
            java.lang.String r3 = G5.a.c(r3, r2)
            java.lang.Float r3 = G5.a.d(r3, r7)
            if (r3 != 0) goto L_0x031e
            r3 = r4
        L_0x031e:
            if (r4 != 0) goto L_0x0321
            r4 = r3
        L_0x0321:
            if (r4 == 0) goto L_0x032b
            float r7 = r4.floatValue()
            int r7 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r7 >= 0) goto L_0x032f
        L_0x032b:
            java.lang.Float r4 = java.lang.Float.valueOf(r13)
        L_0x032f:
            if (r3 == 0) goto L_0x0339
            float r7 = r3.floatValue()
            int r7 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r7 >= 0) goto L_0x033d
        L_0x0339:
            java.lang.Float r3 = java.lang.Float.valueOf(r13)
        L_0x033d:
            float r7 = r4.floatValue()
            float r9 = r6.floatValue()
            float r9 = r9 / r17
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 <= 0) goto L_0x0355
            float r4 = r6.floatValue()
            float r4 = r4 / r17
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
        L_0x0355:
            float r7 = r3.floatValue()
            float r9 = r8.floatValue()
            float r9 = r9 / r17
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 <= 0) goto L_0x036d
            float r3 = r8.floatValue()
            float r3 = r3 / r17
            java.lang.Float r3 = java.lang.Float.valueOf(r3)
        L_0x036d:
            r0.k(r2)
            io.sentry.internal.debugmeta.c r7 = new io.sentry.internal.debugmeta.c
            r7.<init>((org.xml.sax.Attributes) r2)
            android.graphics.RectF r2 = r0.f1479m
            float r9 = r1.floatValue()
            float r10 = r5.floatValue()
            float r1 = r1.floatValue()
            float r6 = r6.floatValue()
            float r6 = r6 + r1
            float r1 = r5.floatValue()
            float r5 = r8.floatValue()
            float r5 = r5 + r1
            r2.set(r9, r10, r6, r5)
            android.graphics.RectF r1 = r0.f1479m
            boolean r1 = r0.c(r7, r1)
            if (r1 == 0) goto L_0x03bd
            android.graphics.RectF r1 = r0.f1479m
            r14.getClass()
            r0.f1479m = r1
            if (r1 == 0) goto L_0x03b7
            android.graphics.Canvas r2 = r0.f1470c
            float r5 = r4.floatValue()
            float r6 = r3.floatValue()
            android.graphics.Paint r8 = r0.f1475h
            r2.drawRoundRect(r1, r5, r6, r8)
            r34.i()
        L_0x03b7:
            android.graphics.RectF r1 = r0.f1479m
            r2 = 0
            r0.f(r1, r2)
        L_0x03bd:
            android.graphics.RectF r1 = r0.f1479m
            boolean r1 = r0.g(r7, r1)
            if (r1 == 0) goto L_0x03e7
            android.graphics.RectF r1 = r0.f1479m
            r14.getClass()
            r0.f1479m = r1
            if (r1 == 0) goto L_0x03e0
            android.graphics.Canvas r2 = r0.f1470c
            float r4 = r4.floatValue()
            float r3 = r3.floatValue()
            android.graphics.Paint r5 = r0.f1471d
            r2.drawRoundRect(r1, r4, r3, r5)
            r34.i()
        L_0x03e0:
            android.graphics.RectF r1 = r0.f1479m
            android.graphics.Paint r2 = r0.f1471d
            r0.f(r1, r2)
        L_0x03e7:
            r34.j()
            goto L_0x0163
        L_0x03ec:
            boolean r7 = r0.f1491z
            if (r7 != 0) goto L_0x0474
            java.lang.String r7 = "line"
            boolean r7 = r1.equals(r7)
            if (r7 == 0) goto L_0x0474
            java.lang.String r1 = "x1"
            java.lang.String r1 = G5.a.c(r1, r2)
            r3 = 0
            java.lang.Float r1 = G5.a.d(r1, r3)
            java.lang.String r4 = "x2"
            java.lang.String r4 = G5.a.c(r4, r2)
            java.lang.Float r4 = G5.a.d(r4, r3)
            java.lang.String r5 = "y1"
            java.lang.String r5 = G5.a.c(r5, r2)
            java.lang.Float r5 = G5.a.d(r5, r3)
            java.lang.String r6 = "y2"
            java.lang.String r6 = G5.a.c(r6, r2)
            java.lang.Float r3 = G5.a.d(r6, r3)
            io.sentry.internal.debugmeta.c r6 = new io.sentry.internal.debugmeta.c
            r6.<init>((org.xml.sax.Attributes) r2)
            android.graphics.RectF r7 = r0.f1479m
            boolean r6 = r0.g(r6, r7)
            if (r6 == 0) goto L_0x0163
            r0.k(r2)
            android.graphics.RectF r2 = r0.f1478l
            float r1 = r1.floatValue()
            float r5 = r5.floatValue()
            float r4 = r4.floatValue()
            float r3 = r3.floatValue()
            r2.set(r1, r5, r4, r3)
            android.graphics.RectF r1 = r0.f1479m
            android.graphics.RectF r2 = r0.f1478l
            r1.set(r2)
            android.graphics.RectF r1 = r0.f1478l
            r14.getClass()
            r0.f1478l = r1
            if (r1 == 0) goto L_0x0468
            android.graphics.Canvas r2 = r0.f1470c
            float r3 = r1.left
            float r4 = r1.top
            float r5 = r1.right
            float r6 = r1.bottom
            android.graphics.Paint r7 = r0.f1471d
            r2.drawLine(r3, r4, r5, r6, r7)
            r34.i()
        L_0x0468:
            android.graphics.RectF r1 = r0.f1479m
            android.graphics.Paint r2 = r0.f1471d
            r0.f(r1, r2)
            r34.j()
            goto L_0x0163
        L_0x0474:
            boolean r7 = r0.f1491z
            if (r7 != 0) goto L_0x0540
            java.lang.String r7 = "circle"
            boolean r7 = r1.equals(r7)
            java.lang.String r8 = "ellipse"
            if (r7 != 0) goto L_0x0488
            boolean r7 = r1.equals(r8)
            if (r7 == 0) goto L_0x0540
        L_0x0488:
            java.lang.String r5 = "cx"
            java.lang.String r5 = G5.a.c(r5, r2)
            r6 = 0
            java.lang.Float r5 = G5.a.d(r5, r6)
            java.lang.String r7 = "cy"
            java.lang.String r7 = G5.a.c(r7, r2)
            java.lang.Float r7 = G5.a.d(r7, r6)
            boolean r1 = r1.equals(r8)
            if (r1 == 0) goto L_0x04b4
            java.lang.String r1 = G5.a.c(r4, r2)
            java.lang.Float r1 = G5.a.d(r1, r6)
            java.lang.String r3 = G5.a.c(r3, r2)
            java.lang.Float r3 = G5.a.d(r3, r6)
            goto L_0x04bf
        L_0x04b4:
            java.lang.String r1 = "r"
            java.lang.String r1 = G5.a.c(r1, r2)
            java.lang.Float r1 = G5.a.d(r1, r6)
            r3 = r1
        L_0x04bf:
            if (r5 == 0) goto L_0x0163
            if (r7 == 0) goto L_0x0163
            if (r1 == 0) goto L_0x0163
            if (r3 == 0) goto L_0x0163
            r0.k(r2)
            io.sentry.internal.debugmeta.c r4 = new io.sentry.internal.debugmeta.c
            r4.<init>((org.xml.sax.Attributes) r2)
            android.graphics.RectF r2 = r0.f1479m
            float r6 = r5.floatValue()
            float r8 = r1.floatValue()
            float r6 = r6 - r8
            float r8 = r7.floatValue()
            float r9 = r3.floatValue()
            float r8 = r8 - r9
            float r5 = r5.floatValue()
            float r1 = r1.floatValue()
            float r1 = r1 + r5
            float r5 = r7.floatValue()
            float r3 = r3.floatValue()
            float r3 = r3 + r5
            r2.set(r6, r8, r1, r3)
            android.graphics.RectF r1 = r0.f1479m
            boolean r1 = r0.c(r4, r1)
            if (r1 == 0) goto L_0x0519
            android.graphics.RectF r1 = r0.f1479m
            r14.getClass()
            r0.f1479m = r1
            if (r1 == 0) goto L_0x0513
            android.graphics.Canvas r2 = r0.f1470c
            android.graphics.Paint r3 = r0.f1475h
            r2.drawOval(r1, r3)
            r34.i()
        L_0x0513:
            android.graphics.RectF r1 = r0.f1479m
            r2 = 0
            r0.f(r1, r2)
        L_0x0519:
            android.graphics.RectF r1 = r0.f1479m
            boolean r1 = r0.g(r4, r1)
            if (r1 == 0) goto L_0x053b
            android.graphics.RectF r1 = r0.f1479m
            r14.getClass()
            r0.f1479m = r1
            if (r1 == 0) goto L_0x0534
            android.graphics.Canvas r2 = r0.f1470c
            android.graphics.Paint r3 = r0.f1471d
            r2.drawOval(r1, r3)
            r34.i()
        L_0x0534:
            android.graphics.RectF r1 = r0.f1479m
            android.graphics.Paint r2 = r0.f1471d
            r0.f(r1, r2)
        L_0x053b:
            r34.j()
            goto L_0x0163
        L_0x0540:
            boolean r3 = r0.f1491z
            if (r3 != 0) goto L_0x0612
            java.lang.String r3 = "polygon"
            boolean r4 = r1.equals(r3)
            if (r4 != 0) goto L_0x0554
            java.lang.String r4 = "polyline"
            boolean r4 = r1.equals(r4)
            if (r4 == 0) goto L_0x0612
        L_0x0554:
            int r4 = r38.getLength()
            r5 = 0
        L_0x0559:
            if (r5 >= r4) goto L_0x0574
            java.lang.String r6 = r2.getLocalName(r5)
            java.lang.String r7 = "points"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L_0x0571
            java.lang.String r4 = r2.getValue(r5)
            java.util.ArrayList r4 = G5.a.e(r4)
            r6 = 1
            goto L_0x0576
        L_0x0571:
            r6 = 1
            int r5 = r5 + r6
            goto L_0x0559
        L_0x0574:
            r6 = 1
            r4 = 0
        L_0x0576:
            if (r4 == 0) goto L_0x0163
            android.graphics.Path r5 = new android.graphics.Path
            r5.<init>()
            int r7 = r4.size()
            if (r7 <= r6) goto L_0x0163
            r0.k(r2)
            io.sentry.internal.debugmeta.c r7 = new io.sentry.internal.debugmeta.c
            r7.<init>((org.xml.sax.Attributes) r2)
            r2 = 0
            java.lang.Object r8 = r4.get(r2)
            java.lang.Float r8 = (java.lang.Float) r8
            float r2 = r8.floatValue()
            java.lang.Object r8 = r4.get(r6)
            java.lang.Float r8 = (java.lang.Float) r8
            float r8 = r8.floatValue()
            r5.moveTo(r2, r8)
            r2 = 2
        L_0x05a4:
            int r8 = r4.size()
            if (r2 >= r8) goto L_0x05c7
            java.lang.Object r8 = r4.get(r2)
            java.lang.Float r8 = (java.lang.Float) r8
            float r8 = r8.floatValue()
            int r9 = r2 + 1
            java.lang.Object r6 = r4.get(r9)
            java.lang.Float r6 = (java.lang.Float) r6
            float r6 = r6.floatValue()
            r5.lineTo(r8, r6)
            r6 = 2
            int r2 = r2 + r6
            r6 = 1
            goto L_0x05a4
        L_0x05c7:
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L_0x05d0
            r5.close()
        L_0x05d0:
            android.graphics.RectF r1 = r0.f1479m
            r2 = 0
            r5.computeBounds(r1, r2)
            android.graphics.RectF r1 = r0.f1479m
            boolean r1 = r0.c(r7, r1)
            if (r1 == 0) goto L_0x05f1
            r14.getClass()
            android.graphics.Canvas r1 = r0.f1470c
            android.graphics.Paint r2 = r0.f1475h
            r1.drawPath(r5, r2)
            r34.i()
            android.graphics.RectF r1 = r0.f1479m
            r2 = 0
            r0.f(r1, r2)
        L_0x05f1:
            android.graphics.RectF r1 = r0.f1479m
            boolean r1 = r0.g(r7, r1)
            if (r1 == 0) goto L_0x060d
            r14.getClass()
            android.graphics.Canvas r1 = r0.f1470c
            android.graphics.Paint r2 = r0.f1471d
            r1.drawPath(r5, r2)
            r34.i()
            android.graphics.RectF r1 = r0.f1479m
            android.graphics.Paint r2 = r0.f1471d
            r0.f(r1, r2)
        L_0x060d:
            r34.j()
            goto L_0x0163
        L_0x0612:
            boolean r3 = r0.f1491z
            if (r3 != 0) goto L_0x0a44
            boolean r3 = r1.equals(r15)
            if (r3 == 0) goto L_0x0a44
            java.lang.String r1 = "d"
            java.lang.String r3 = G5.a.c(r1, r2)
            boolean r4 = r0.f1489w
            java.util.HashMap r5 = r0.f1488v
            if (r4 == 0) goto L_0x0630
            java.lang.String r1 = G5.a.c(r1, r2)
            r5.put(r6, r1)
            return
        L_0x0630:
            if (r3 != 0) goto L_0x0659
            java.lang.String r1 = "href"
            java.lang.String r1 = G5.a.c(r1, r2)
            if (r1 == 0) goto L_0x0647
            java.lang.String r4 = "#"
            boolean r4 = r1.startsWith(r4)
            if (r4 == 0) goto L_0x0647
            r4 = 1
            java.lang.String r1 = r1.substring(r4)
        L_0x0647:
            if (r1 == 0) goto L_0x0656
            boolean r4 = r5.containsKey(r1)
            if (r4 == 0) goto L_0x0656
            java.lang.Object r1 = r5.get(r1)
            r3 = r1
            java.lang.String r3 = (java.lang.String) r3
        L_0x0656:
            if (r3 != 0) goto L_0x0659
            return
        L_0x0659:
            int r1 = r3.length()
            G5.j r4 = new G5.j
            r4.<init>()
            r4.f1500b = r3
            r5 = 0
            r4.f1501c = r5
            int r6 = r3.length()
            r4.f1502d = r6
            char r6 = r3.charAt(r5)
            r4.f1499a = r6
            r4.e()
            android.graphics.Path r5 = new android.graphics.Path
            r5.<init>()
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
        L_0x0682:
            int r15 = r4.f1501c
            if (r15 >= r1) goto L_0x09f5
            char r15 = r3.charAt(r15)
            switch(r15) {
                case 43: goto L_0x0690;
                case 44: goto L_0x068d;
                case 45: goto L_0x0690;
                case 46: goto L_0x0690;
                case 47: goto L_0x068d;
                case 48: goto L_0x0690;
                case 49: goto L_0x0690;
                case 50: goto L_0x0690;
                case 51: goto L_0x0690;
                case 52: goto L_0x0690;
                case 53: goto L_0x0690;
                case 54: goto L_0x0690;
                case 55: goto L_0x0690;
                case 56: goto L_0x0690;
                case 57: goto L_0x0690;
                default: goto L_0x068d;
            }
        L_0x068d:
            r25 = r1
            goto L_0x06ac
        L_0x0690:
            r13 = 109(0x6d, float:1.53E-43)
            if (r6 == r13) goto L_0x0698
            r13 = 77
            if (r6 != r13) goto L_0x069c
        L_0x0698:
            r25 = r1
            r1 = 1
            goto L_0x06b4
        L_0x069c:
            java.lang.String r13 = "lhvcsqta"
            r25 = r1
            char r1 = java.lang.Character.toLowerCase(r6)
            int r1 = r13.indexOf(r1)
            if (r1 < 0) goto L_0x06ac
            r15 = r6
            goto L_0x06b9
        L_0x06ac:
            char r1 = r4.b()
            r4.f1499a = r1
            r6 = r15
            goto L_0x06b9
        L_0x06b4:
            int r13 = r6 + -1
            char r1 = (char) r13
            r15 = r6
            r6 = r1
        L_0x06b9:
            switch(r6) {
                case 65: goto L_0x081d;
                case 67: goto L_0x07de;
                case 72: goto L_0x07c7;
                case 76: goto L_0x07a9;
                case 77: goto L_0x0784;
                case 81: goto L_0x075c;
                case 83: goto L_0x0718;
                case 84: goto L_0x06f5;
                case 86: goto L_0x06e0;
                case 90: goto L_0x06c9;
                case 97: goto L_0x081d;
                case 99: goto L_0x07de;
                case 104: goto L_0x07c7;
                case 108: goto L_0x07a9;
                case 109: goto L_0x0784;
                case 113: goto L_0x075c;
                case 115: goto L_0x0718;
                case 116: goto L_0x06f5;
                case 118: goto L_0x06e0;
                case 122: goto L_0x06c9;
                default: goto L_0x06bc;
            }
        L_0x06bc:
            r18 = r3
            r31 = r4
            r0 = r5
        L_0x06c1:
            r22 = r14
            r23 = r15
            r4 = 0
        L_0x06c6:
            r6 = 0
            goto L_0x09dc
        L_0x06c9:
            r5.close()
            r5.moveTo(r11, r12)
            r18 = r3
            r31 = r4
            r0 = r5
            r7 = r11
            r9 = r7
            r8 = r12
            r10 = r8
        L_0x06d8:
            r22 = r14
            r23 = r15
        L_0x06dc:
            r4 = 0
            r6 = 1
            goto L_0x09dc
        L_0x06e0:
            float r1 = r4.a()
            boolean r6 = java.lang.Character.isLowerCase(r6)
            if (r6 == 0) goto L_0x06f0
            r6 = 0
            r5.rLineTo(r6, r1)
            float r8 = r8 + r1
            goto L_0x06bc
        L_0x06f0:
            r5.lineTo(r7, r1)
            r8 = r1
            goto L_0x06bc
        L_0x06f5:
            float r1 = r4.a()
            float r13 = r4.a()
            boolean r6 = java.lang.Character.isLowerCase(r6)
            if (r6 == 0) goto L_0x0705
            float r1 = r1 + r7
            float r13 = r13 + r8
        L_0x0705:
            float r7 = r7 * r17
            float r9 = r7 - r9
            float r8 = r8 * r17
            float r10 = r8 - r10
            r5.quadTo(r9, r10, r1, r13)
            r7 = r1
            r18 = r3
            r31 = r4
            r0 = r5
            r8 = r13
            goto L_0x06d8
        L_0x0718:
            float r1 = r4.a()
            float r13 = r4.a()
            float r18 = r4.a()
            float r19 = r4.a()
            boolean r6 = java.lang.Character.isLowerCase(r6)
            if (r6 == 0) goto L_0x0734
            float r1 = r1 + r7
            float r18 = r18 + r7
            float r13 = r13 + r8
            float r19 = r19 + r8
        L_0x0734:
            r6 = r18
            r26 = r19
            float r7 = r7 * r17
            float r19 = r7 - r9
            float r8 = r8 * r17
            float r20 = r8 - r10
            r18 = r5
            r21 = r1
            r22 = r13
            r23 = r6
            r24 = r26
            r18.cubicTo(r19, r20, r21, r22, r23, r24)
            r9 = r1
            r18 = r3
            r31 = r4
            r0 = r5
            r7 = r6
            r10 = r13
            r22 = r14
            r23 = r15
            r8 = r26
            goto L_0x06dc
        L_0x075c:
            float r1 = r4.a()
            float r9 = r4.a()
            float r10 = r4.a()
            float r13 = r4.a()
            boolean r6 = java.lang.Character.isLowerCase(r6)
            if (r6 == 0) goto L_0x0776
            float r1 = r1 + r7
            float r10 = r10 + r7
            float r9 = r9 + r8
            float r13 = r13 + r8
        L_0x0776:
            r7 = r10
            r8 = r13
            r10 = r9
            r9 = r1
            r5.quadTo(r9, r10, r7, r8)
        L_0x077d:
            r18 = r3
            r31 = r4
            r0 = r5
            goto L_0x06d8
        L_0x0784:
            float r1 = r4.a()
            float r13 = r4.a()
            boolean r6 = java.lang.Character.isLowerCase(r6)
            if (r6 == 0) goto L_0x079b
            float r11 = r11 + r1
            float r12 = r12 + r13
            r5.rMoveTo(r1, r13)
        L_0x0797:
            float r7 = r7 + r1
            float r8 = r8 + r13
            goto L_0x06bc
        L_0x079b:
            r5.moveTo(r1, r13)
            r7 = r1
            r11 = r7
            r18 = r3
            r31 = r4
            r0 = r5
            r8 = r13
            r12 = r8
            goto L_0x06c1
        L_0x07a9:
            float r1 = r4.a()
            float r13 = r4.a()
            boolean r6 = java.lang.Character.isLowerCase(r6)
            if (r6 == 0) goto L_0x07bb
            r5.rLineTo(r1, r13)
            goto L_0x0797
        L_0x07bb:
            r5.lineTo(r1, r13)
            r7 = r1
            r18 = r3
            r31 = r4
            r0 = r5
            r8 = r13
            goto L_0x06c1
        L_0x07c7:
            float r1 = r4.a()
            boolean r6 = java.lang.Character.isLowerCase(r6)
            if (r6 == 0) goto L_0x07d8
            r6 = 0
            r5.rLineTo(r1, r6)
            float r7 = r7 + r1
            goto L_0x06bc
        L_0x07d8:
            r5.lineTo(r1, r8)
            r7 = r1
            goto L_0x06bc
        L_0x07de:
            float r1 = r4.a()
            float r9 = r4.a()
            float r10 = r4.a()
            float r13 = r4.a()
            float r18 = r4.a()
            float r19 = r4.a()
            boolean r6 = java.lang.Character.isLowerCase(r6)
            if (r6 == 0) goto L_0x0804
            float r1 = r1 + r7
            float r10 = r10 + r7
            float r18 = r18 + r7
            float r9 = r9 + r8
            float r13 = r13 + r8
            float r19 = r19 + r8
        L_0x0804:
            r20 = r9
            r9 = r10
            r10 = r13
            r7 = r18
            r8 = r19
            r19 = r1
            r18 = r5
            r21 = r9
            r22 = r10
            r23 = r7
            r24 = r8
            r18.cubicTo(r19, r20, r21, r22, r23, r24)
            goto L_0x077d
        L_0x081d:
            float r1 = r4.a()
            float r13 = r4.a()
            r18 = r3
            float r3 = r4.a()
            r4.e()
            r19 = r9
            char r9 = r4.f1499a
            int r9 = r9 + -48
            r20 = r10
            char r10 = r4.b()
            r4.f1499a = r10
            r4.d()
            r4.e()
            char r10 = r4.f1499a
            int r10 = r10 + -48
            r21 = r11
            char r11 = r4.b()
            r4.f1499a = r11
            r4.d()
            float r11 = r4.a()
            float r22 = r4.a()
            boolean r6 = java.lang.Character.isLowerCase(r6)
            if (r6 == 0) goto L_0x0862
            float r11 = r11 + r7
            float r22 = r22 + r8
        L_0x0862:
            r6 = r22
            r22 = 0
            int r23 = (r1 > r22 ? 1 : (r1 == r22 ? 0 : -1))
            if (r23 == 0) goto L_0x09c2
            int r23 = (r13 > r22 ? 1 : (r13 == r22 ? 0 : -1))
            if (r23 != 0) goto L_0x087b
            r31 = r4
            r0 = r5
            r1 = r6
            r24 = r12
            r22 = r14
            r23 = r15
            r4 = 0
            goto L_0x09cd
        L_0x087b:
            int r22 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            if (r22 != 0) goto L_0x0890
            int r22 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r22 != 0) goto L_0x0890
            r31 = r4
            r0 = r5
            r1 = r6
            r24 = r12
            r22 = r14
            r23 = r15
            r4 = 0
            goto L_0x09d0
        L_0x0890:
            float r1 = java.lang.Math.abs(r1)
            float r13 = java.lang.Math.abs(r13)
            r22 = 1078530011(0x40490fdb, float:3.1415927)
            float r22 = r22 * r3
            r23 = 1127481344(0x43340000, float:180.0)
            r24 = r12
            float r12 = r22 / r23
            r22 = r14
            r23 = r15
            double r14 = (double) r12
            r12 = r4
            r26 = r5
            double r4 = java.lang.Math.sin(r14)
            float r4 = (float) r4
            double r14 = java.lang.Math.cos(r14)
            float r5 = (float) r14
            float r14 = r7 - r11
            float r14 = r14 / r17
            float r15 = r8 - r6
            float r15 = r15 / r17
            float r27 = r5 * r14
            float r28 = r4 * r15
            float r0 = r28 + r27
            float r2 = -r4
            float r2 = r2 * r14
            float r15 = r15 * r5
            float r15 = r15 + r2
            float r2 = r0 * r0
            float r14 = r15 * r15
            float r27 = r1 * r1
            float r28 = r13 * r13
            float r29 = r2 / r27
            float r30 = r14 / r28
            float r30 = r30 + r29
            r29 = 1065361605(0x3f8020c5, float:1.001)
            r31 = r12
            float r12 = r30 * r29
            r16 = 1065353216(0x3f800000, float:1.0)
            int r29 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            r30 = r6
            if (r29 <= 0) goto L_0x08f7
            r29 = r7
            double r6 = (double) r12
            double r6 = java.lang.Math.sqrt(r6)
            float r6 = (float) r6
            float r1 = r1 * r6
            float r13 = r13 * r6
            float r27 = r1 * r1
            float r28 = r13 * r13
            goto L_0x08f9
        L_0x08f7:
            r29 = r7
        L_0x08f9:
            float r6 = r27 * r28
            float r27 = r27 * r14
            float r6 = r6 - r27
            float r28 = r28 * r2
            float r6 = r6 - r28
            float r27 = r27 + r28
            float r6 = r6 / r27
            double r6 = (double) r6
            double r6 = java.lang.Math.sqrt(r6)
            float r2 = (float) r6
            if (r9 != r10) goto L_0x0911
            r6 = -1
            goto L_0x0912
        L_0x0911:
            r6 = 1
        L_0x0912:
            float r6 = (float) r6
            float r2 = r2 * r6
            float r6 = r2 * r1
            float r6 = r6 * r15
            float r6 = r6 / r13
            float r2 = -r2
            float r2 = r2 * r13
            float r2 = r2 * r0
            float r2 = r2 / r1
            float r7 = r5 * r6
            float r9 = r4 * r2
            float r7 = r7 - r9
            float r9 = r29 + r11
            float r9 = r9 / r17
            float r9 = r9 + r7
            float r4 = r4 * r6
            float r5 = r5 * r2
            float r5 = r5 + r4
            float r8 = r8 + r30
            float r8 = r8 / r17
            float r8 = r8 + r5
            float r4 = r0 - r6
            float r4 = r4 / r1
            float r5 = r15 - r2
            float r5 = r5 / r13
            r14 = r11
            r7 = 1065353216(0x3f800000, float:1.0)
            double r11 = (double) r7
            r28 = r8
            r27 = r9
            r7 = 0
            double r8 = (double) r7
            double r7 = java.lang.Math.atan2(r11, r8)
            double r11 = (double) r4
            double r4 = (double) r5
            double r32 = java.lang.Math.atan2(r11, r4)
            double r7 = r7 - r32
            double r7 = java.lang.Math.toDegrees(r7)
            float r7 = (float) r7
            r8 = 1135869952(0x43b40000, float:360.0)
            float r7 = r7 % r8
            float r0 = -r0
            float r0 = r0 - r6
            float r0 = r0 / r1
            float r6 = -r15
            float r6 = r6 - r2
            float r6 = r6 / r13
            double r4 = java.lang.Math.atan2(r11, r4)
            double r11 = (double) r0
            double r8 = (double) r6
            double r8 = java.lang.Math.atan2(r11, r8)
            double r4 = r4 - r8
            double r4 = java.lang.Math.toDegrees(r4)
            float r2 = (float) r4
            r0 = 1135869952(0x43b40000, float:360.0)
            float r2 = r2 % r0
            r4 = 0
            if (r10 != 0) goto L_0x097a
            int r5 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r5 <= 0) goto L_0x097a
            float r2 = r2 - r0
            goto L_0x0981
        L_0x097a:
            if (r10 == 0) goto L_0x0981
            int r5 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r5 >= 0) goto L_0x0981
            float r2 = r2 + r0
        L_0x0981:
            float r0 = r3 % r0
            android.graphics.RectF r5 = G5.a.f1430c
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L_0x099a
            float r9 = r27 - r1
            float r8 = r28 - r13
            float r0 = r27 + r1
            float r1 = r28 + r13
            r5.set(r9, r8, r0, r1)
            r0 = r26
            r0.arcTo(r5, r7, r2)
            goto L_0x09be
        L_0x099a:
            r0 = r26
            float r6 = -r1
            float r8 = -r13
            r5.set(r6, r8, r1, r13)
            android.graphics.Matrix r1 = G5.a.f1431d
            r1.reset()
            r1.postRotate(r3)
            r9 = r27
            r8 = r28
            r1.postTranslate(r9, r8)
            android.graphics.Matrix r3 = G5.a.f1432e
            r1.invert(r3)
            r0.transform(r3)
            r0.arcTo(r5, r7, r2)
            r0.transform(r1)
        L_0x09be:
            r11 = r14
            r1 = r30
            goto L_0x09d0
        L_0x09c2:
            r31 = r4
            r0 = r5
            r24 = r12
            r22 = r14
            r23 = r15
            r4 = 0
            r1 = r6
        L_0x09cd:
            r0.lineTo(r11, r1)
        L_0x09d0:
            r8 = r1
            r7 = r11
            r9 = r19
            r10 = r20
            r11 = r21
            r12 = r24
            goto L_0x06c6
        L_0x09dc:
            if (r6 != 0) goto L_0x09e0
            r9 = r7
            r10 = r8
        L_0x09e0:
            r31.e()
            r2 = r38
            r5 = r0
            r3 = r18
            r14 = r22
            r6 = r23
            r1 = r25
            r4 = r31
            r13 = 0
            r0 = r34
            goto L_0x0682
        L_0x09f5:
            r3 = r2
            r22 = r14
            r2 = r0
            r0 = r5
            r2.k(r3)
            io.sentry.internal.debugmeta.c r1 = new io.sentry.internal.debugmeta.c
            r1.<init>((org.xml.sax.Attributes) r3)
            android.graphics.RectF r3 = r2.f1479m
            r4 = 0
            r0.computeBounds(r3, r4)
            android.graphics.RectF r3 = r2.f1479m
            boolean r3 = r2.c(r1, r3)
            if (r3 == 0) goto L_0x0a23
            r22.getClass()
            android.graphics.Canvas r3 = r2.f1470c
            android.graphics.Paint r4 = r2.f1475h
            r3.drawPath(r0, r4)
            r34.i()
            android.graphics.RectF r3 = r2.f1479m
            r4 = 0
            r2.f(r3, r4)
        L_0x0a23:
            android.graphics.RectF r3 = r2.f1479m
            boolean r1 = r2.g(r1, r3)
            if (r1 == 0) goto L_0x0a3f
            r22.getClass()
            android.graphics.Canvas r1 = r2.f1470c
            android.graphics.Paint r3 = r2.f1471d
            r1.drawPath(r0, r3)
            r34.i()
            android.graphics.RectF r0 = r2.f1479m
            android.graphics.Paint r1 = r2.f1471d
            r2.f(r0, r1)
        L_0x0a3f:
            r34.j()
            goto L_0x0ac1
        L_0x0a44:
            r3 = r2
            r4 = 0
            r2 = r0
            boolean r0 = r2.f1491z
            java.util.Stack r6 = r2.f1486t
            if (r0 != 0) goto L_0x0a70
            java.lang.String r0 = "text"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0a70
            r2.k(r3)
            G5.f r0 = new G5.f
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto L_0x0a62
            r14 = r4
            goto L_0x0a69
        L_0x0a62:
            java.lang.Object r1 = r6.peek()
            r14 = r1
            G5.f r14 = (G5.f) r14
        L_0x0a69:
            r0.<init>(r2, r3, r14)
            r6.push(r0)
            goto L_0x0ac1
        L_0x0a70:
            boolean r0 = r2.f1491z
            if (r0 != 0) goto L_0x0a94
            java.lang.String r0 = "tspan"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0a94
            G5.f r0 = new G5.f
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto L_0x0a86
            r14 = r4
            goto L_0x0a8d
        L_0x0a86:
            java.lang.Object r1 = r6.peek()
            r14 = r1
            G5.f r14 = (G5.f) r14
        L_0x0a8d:
            r0.<init>(r2, r3, r14)
            r6.push(r0)
            goto L_0x0ac1
        L_0x0a94:
            boolean r0 = r2.f1491z
            if (r0 != 0) goto L_0x0ab1
            java.lang.String r0 = "clipPath"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L_0x0ab1
            boolean r0 = r2.f1491z
            if (r0 != 0) goto L_0x0aaa
            r0 = 1
            r2.f1491z = r0
            r2.f1465A = r0
            goto L_0x0ac1
        L_0x0aaa:
            r0 = 1
            int r1 = r2.f1465A
            int r1 = r1 + r0
            r2.f1465A = r1
            goto L_0x0ac1
        L_0x0ab1:
            boolean r0 = r2.f1491z
            if (r0 != 0) goto L_0x0ac1
            java.lang.String r0 = "metadata"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L_0x0abe
            goto L_0x0ac1
        L_0x0abe:
            r5.push(r1)
        L_0x0ac1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: G5.g.startElement(java.lang.String, java.lang.String, java.lang.String, org.xml.sax.Attributes):void");
    }
}
