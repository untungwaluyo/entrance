package G5;

import A1.c;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import z.e;

public final class a {

    /* renamed from: b  reason: collision with root package name */
    public static String f1429b;

    /* renamed from: c  reason: collision with root package name */
    public static final RectF f1430c = new RectF();

    /* renamed from: d  reason: collision with root package name */
    public static final Matrix f1431d = new Matrix();

    /* renamed from: e  reason: collision with root package name */
    public static final Matrix f1432e = new Matrix();

    /* renamed from: a  reason: collision with root package name */
    public final g f1433a = new g(this);

    public a(InputStream inputStream) {
        f1429b = null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x00b8  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x008a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Matrix a(java.lang.String r17) {
        /*
            r0 = r17
            r1 = 5
            r2 = 3
            r3 = 4
            r4 = 6
            r5 = 7
            r6 = 0
            r7 = 1
            r8 = 2
            r9 = 0
            java.lang.String r10 = "matrix("
            boolean r10 = r0.startsWith(r10)
            if (r10 == 0) goto L_0x0081
            java.lang.String r10 = r0.substring(r5)
            java.util.ArrayList r10 = e(r10)
            int r11 = r10.size()
            if (r11 != r4) goto L_0x0081
            android.graphics.Matrix r11 = new android.graphics.Matrix
            r11.<init>()
            java.lang.Object r12 = r10.get(r6)
            java.lang.Float r12 = (java.lang.Float) r12
            float r12 = r12.floatValue()
            java.lang.Object r13 = r10.get(r8)
            java.lang.Float r13 = (java.lang.Float) r13
            float r13 = r13.floatValue()
            java.lang.Object r14 = r10.get(r3)
            java.lang.Float r14 = (java.lang.Float) r14
            float r14 = r14.floatValue()
            java.lang.Object r15 = r10.get(r7)
            java.lang.Float r15 = (java.lang.Float) r15
            float r15 = r15.floatValue()
            java.lang.Object r16 = r10.get(r2)
            java.lang.Float r16 = (java.lang.Float) r16
            float r16 = r16.floatValue()
            java.lang.Object r10 = r10.get(r1)
            java.lang.Float r10 = (java.lang.Float) r10
            float r10 = r10.floatValue()
            r5 = 9
            float[] r5 = new float[r5]
            r5[r6] = r12
            r5[r7] = r13
            r5[r8] = r14
            r5[r2] = r15
            r5[r3] = r16
            r5[r1] = r10
            r5[r4] = r9
            r1 = 7
            r5[r1] = r9
            r1 = 1065353216(0x3f800000, float:1.0)
            r2 = 8
            r5[r2] = r1
            r11.setValues(r5)
            goto L_0x0082
        L_0x0081:
            r11 = 0
        L_0x0082:
            java.lang.String r1 = "scale"
            java.util.ArrayList r1 = f(r0, r1)
            if (r1 == 0) goto L_0x00b0
            java.lang.Object r2 = r1.get(r6)
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            int r3 = r1.size()
            if (r3 <= r7) goto L_0x00a5
            java.lang.Object r1 = r1.get(r7)
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L_0x00a6
        L_0x00a5:
            r1 = r2
        L_0x00a6:
            if (r11 != 0) goto L_0x00ad
            android.graphics.Matrix r11 = new android.graphics.Matrix
            r11.<init>()
        L_0x00ad:
            r11.postScale(r2, r1)
        L_0x00b0:
            java.lang.String r1 = "skewX"
            java.util.ArrayList r1 = f(r0, r1)
            if (r1 == 0) goto L_0x00d2
            java.lang.Object r1 = r1.get(r6)
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            if (r11 != 0) goto L_0x00c9
            android.graphics.Matrix r11 = new android.graphics.Matrix
            r11.<init>()
        L_0x00c9:
            double r1 = (double) r1
            double r1 = java.lang.Math.tan(r1)
            float r1 = (float) r1
            r11.preSkew(r1, r9)
        L_0x00d2:
            java.lang.String r1 = "skewY"
            java.util.ArrayList r1 = f(r0, r1)
            if (r1 == 0) goto L_0x00f4
            java.lang.Object r1 = r1.get(r6)
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            if (r11 != 0) goto L_0x00eb
            android.graphics.Matrix r11 = new android.graphics.Matrix
            r11.<init>()
        L_0x00eb:
            double r1 = (double) r1
            double r1 = java.lang.Math.tan(r1)
            float r1 = (float) r1
            r11.preSkew(r9, r1)
        L_0x00f4:
            java.lang.String r1 = "rotate"
            java.util.ArrayList r1 = f(r0, r1)
            if (r1 == 0) goto L_0x012e
            java.lang.Object r2 = r1.get(r6)
            java.lang.Float r2 = (java.lang.Float) r2
            float r2 = r2.floatValue()
            if (r11 != 0) goto L_0x010d
            android.graphics.Matrix r11 = new android.graphics.Matrix
            r11.<init>()
        L_0x010d:
            int r3 = r1.size()
            if (r3 <= r8) goto L_0x012b
            java.lang.Object r3 = r1.get(r7)
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            java.lang.Object r1 = r1.get(r8)
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            r11.preRotate(r2, r3, r1)
            goto L_0x012e
        L_0x012b:
            r11.preRotate(r2)
        L_0x012e:
            java.lang.String r1 = "translate"
            java.util.ArrayList r0 = f(r0, r1)
            if (r0 == 0) goto L_0x015a
            java.lang.Object r1 = r0.get(r6)
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            int r2 = r0.size()
            if (r2 <= r7) goto L_0x0150
            java.lang.Object r0 = r0.get(r7)
            java.lang.Float r0 = (java.lang.Float) r0
            float r9 = r0.floatValue()
        L_0x0150:
            if (r11 != 0) goto L_0x0157
            android.graphics.Matrix r11 = new android.graphics.Matrix
            r11.<init>()
        L_0x0157:
            r11.postTranslate(r1, r9)
        L_0x015a:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: G5.a.a(java.lang.String):android.graphics.Matrix");
    }

    public static String c(String str, Attributes attributes) {
        int length = attributes.getLength();
        for (int i6 = 0; i6 < length; i6++) {
            if (attributes.getLocalName(i6).equals(str)) {
                return attributes.getValue(i6);
            }
        }
        return null;
    }

    public static Float d(String str, Float f9) {
        int i6;
        float f10;
        if (str == null) {
            return f9;
        }
        int[] e9 = e.e(4);
        int length = e9.length;
        int i9 = 0;
        while (true) {
            if (i9 >= length) {
                i6 = 0;
                break;
            }
            i6 = e9[i9];
            if (str.endsWith(c.b(i6))) {
                break;
            }
            i9++;
        }
        if (i6 != 0) {
            str = str.substring(0, str.length() - c.b(i6).length());
        }
        float parseFloat = Float.parseFloat(str);
        if (i6 != 0) {
            int d9 = e.d(i6);
            if (d9 == 0) {
                parseFloat /= 100.0f;
            } else if (d9 == 1) {
                parseFloat += 0.5f;
            }
            String str2 = f1429b;
            String b9 = c.b(i6);
            if (str2 == null) {
                f1429b = b9;
            }
            if (f1429b.equals(b9)) {
                f10 = 1.0f;
                if (!(i6 == 1 || i6 == 2 || i6 == 3)) {
                    if (i6 == 4) {
                        f10 = 100.0f;
                    } else {
                        throw null;
                    }
                }
            } else {
                throw new IllegalStateException("Mixing units; SVG contains both " + f1429b + " and " + b9);
            }
        } else {
            f10 = 1.0f;
        }
        return Float.valueOf(parseFloat * f10);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList e(java.lang.String r10) {
        /*
            int r0 = r10.length()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            r3 = 1
            r4 = 1
            r5 = 0
            r6 = 0
        L_0x000e:
            if (r4 >= r0) goto L_0x005f
            if (r6 == 0) goto L_0x0014
            r6 = 0
            goto L_0x005c
        L_0x0014:
            char r7 = r10.charAt(r4)
            switch(r7) {
                case 9: goto L_0x0038;
                case 10: goto L_0x0038;
                case 32: goto L_0x0038;
                case 41: goto L_0x001e;
                case 44: goto L_0x0038;
                case 45: goto L_0x0038;
                case 65: goto L_0x001e;
                case 67: goto L_0x001e;
                case 69: goto L_0x001c;
                case 72: goto L_0x001e;
                case 76: goto L_0x001e;
                case 77: goto L_0x001e;
                case 81: goto L_0x001e;
                case 83: goto L_0x001e;
                case 84: goto L_0x001e;
                case 86: goto L_0x001e;
                case 90: goto L_0x001e;
                case 97: goto L_0x001e;
                case 99: goto L_0x001e;
                case 101: goto L_0x001c;
                case 104: goto L_0x001e;
                case 108: goto L_0x001e;
                case 109: goto L_0x001e;
                case 113: goto L_0x001e;
                case 115: goto L_0x001e;
                case 116: goto L_0x001e;
                case 118: goto L_0x001e;
                case 122: goto L_0x001e;
                default: goto L_0x001b;
            }
        L_0x001b:
            goto L_0x005c
        L_0x001c:
            r6 = 1
            goto L_0x005c
        L_0x001e:
            java.lang.String r10 = r10.substring(r5, r4)
            java.lang.String r0 = r10.trim()
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0037
            float r10 = java.lang.Float.parseFloat(r10)
            java.lang.Float r10 = java.lang.Float.valueOf(r10)
            r1.add(r10)
        L_0x0037:
            return r1
        L_0x0038:
            java.lang.String r8 = r10.substring(r5, r4)
            java.lang.String r9 = r8.trim()
            int r9 = r9.length()
            if (r9 <= 0) goto L_0x005a
            float r5 = java.lang.Float.parseFloat(r8)
            java.lang.Float r5 = java.lang.Float.valueOf(r5)
            r1.add(r5)
            r5 = 45
            if (r7 != r5) goto L_0x0057
            r5 = r4
            goto L_0x005c
        L_0x0057:
            int r5 = r4 + 1
            goto L_0x001c
        L_0x005a:
            int r5 = r5 + 1
        L_0x005c:
            int r4 = r4 + 1
            goto L_0x000e
        L_0x005f:
            java.lang.String r10 = r10.substring(r5)
            int r0 = r10.length()
            if (r0 <= 0) goto L_0x0074
            float r10 = java.lang.Float.parseFloat(r10)     // Catch:{ NumberFormatException -> 0x0074 }
            java.lang.Float r10 = java.lang.Float.valueOf(r10)     // Catch:{ NumberFormatException -> 0x0074 }
            r1.add(r10)     // Catch:{ NumberFormatException -> 0x0074 }
        L_0x0074:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: G5.a.e(java.lang.String):java.util.ArrayList");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r3 = (r3.length() + 1) + r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.util.ArrayList f(java.lang.String r2, java.lang.String r3) {
        /*
            java.lang.String r0 = "("
            java.lang.String r0 = r3.concat(r0)
            int r0 = r2.indexOf(r0)
            r1 = -1
            if (r0 <= r1) goto L_0x002b
            int r3 = r3.length()
            int r3 = r3 + 1
            int r3 = r3 + r0
            java.lang.String r0 = ")"
            int r0 = r2.indexOf(r0, r3)
            if (r0 <= r1) goto L_0x002b
            java.lang.String r2 = r2.substring(r3, r0)
            java.util.ArrayList r2 = e(r2)
            int r3 = r2.size()
            if (r3 <= 0) goto L_0x002b
            return r2
        L_0x002b:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: G5.a.f(java.lang.String, java.lang.String):java.util.ArrayList");
    }

    public final io.sentry.internal.debugmeta.c b(InputStream inputStream) {
        if (inputStream != null) {
            g gVar = this.f1433a;
            gVar.getClass();
            gVar.f1469b = new Picture();
            try {
                System.currentTimeMillis();
                if (inputStream.markSupported()) {
                    inputStream.mark(4);
                    byte[] bArr = new byte[2];
                    int read = inputStream.read(bArr, 0, 2);
                    int i6 = 65535 & (bArr[0] + (bArr[1] << 8));
                    inputStream.reset();
                    if (read == 2 && i6 == 35615) {
                        inputStream = new GZIPInputStream(inputStream);
                    }
                }
                XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                xMLReader.setContentHandler(gVar);
                xMLReader.parse(new InputSource(inputStream));
                Picture picture = gVar.f1469b;
                RectF rectF = gVar.f1480n;
                io.sentry.internal.debugmeta.c cVar = new io.sentry.internal.debugmeta.c(10, false);
                cVar.f18995b = picture;
                cVar.f18996c = rectF;
                Float.isInfinite(gVar.f1481o.top);
                return cVar;
            } catch (IOException e9) {
                e = e9;
                throw new RuntimeException(e);
            } catch (SAXException e10) {
                e = e10;
                throw new RuntimeException(e);
            } catch (ParserConfigurationException e11) {
                e = e11;
                throw new RuntimeException(e);
            }
        } else {
            throw new NullPointerException("An InputStream must be provided");
        }
    }
}
