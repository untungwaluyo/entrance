package L;

import G3.c;
import H.a;
import S.e;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.TypedValue;
import android.util.Xml;
import com.facebook.stetho.server.http.HttpStatus;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final float[][] f3630a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* renamed from: b  reason: collision with root package name */
    public static final float[][] f3631b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    /* renamed from: c  reason: collision with root package name */
    public static final float[] f3632c = {95.047f, 100.0f, 108.883f};

    /* renamed from: d  reason: collision with root package name */
    public static final float[][] f3633d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    /* renamed from: e  reason: collision with root package name */
    public static final Object f3634e = new Object();

    /* renamed from: f  reason: collision with root package name */
    public static Method f3635f;

    /* renamed from: g  reason: collision with root package name */
    public static boolean f3636g;

    public static E4.b b(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i6) {
        E4.b bVar;
        if (d(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i6, typedValue);
            int i9 = typedValue.type;
            if (i9 >= 28 && i9 <= 31) {
                return new E4.b((Shader) null, (ColorStateList) null, typedValue.data);
            }
            try {
                bVar = E4.b.c(typedArray.getResources(), typedArray.getResourceId(i6, 0), theme);
            } catch (Exception unused) {
                bVar = null;
            }
            if (bVar != null) {
                return bVar;
            }
        }
        return new E4.b((Shader) null, (ColorStateList) null, 0);
    }

    public static String c(TypedArray typedArray, XmlResourceParser xmlResourceParser, String str, int i6) {
        if (!d(xmlResourceParser, str)) {
            return null;
        }
        return typedArray.getString(i6);
    }

    public static boolean d(XmlPullParser xmlPullParser, String str) {
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null) {
            return true;
        }
        return false;
    }

    public static int e(float f9) {
        float f10;
        boolean z9;
        float f11;
        if (f9 < 1.0f) {
            return -16777216;
        }
        if (f9 > 99.0f) {
            return -1;
        }
        float f12 = (f9 + 16.0f) / 116.0f;
        if (f9 > 8.0f) {
            f10 = f12 * f12 * f12;
        } else {
            f10 = f9 / 903.2963f;
        }
        float f13 = f12 * f12 * f12;
        if (f13 > 0.008856452f) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (z9) {
            f11 = f13;
        } else {
            f11 = ((f12 * 116.0f) - 16.0f) / 903.2963f;
        }
        if (!z9) {
            f13 = ((f12 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f3632c;
        return M.b.a((double) (f11 * fArr[0]), (double) (f10 * fArr[1]), (double) (f13 * fArr[2]));
    }

    public static float f(int i6) {
        float pow;
        float f9 = ((float) i6) / 255.0f;
        if (f9 <= 0.04045f) {
            pow = f9 / 12.92f;
        } else {
            pow = (float) Math.pow((double) ((f9 + 0.055f) / 1.055f), 2.4000000953674316d);
        }
        return pow * 100.0f;
    }

    public static TypedArray g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        if (theme == null) {
            return resources.obtainAttributes(attributeSet, iArr);
        }
        return theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static d j(XmlResourceParser xmlResourceParser, Resources resources) {
        int next;
        int i6;
        boolean z9;
        int i9;
        int i10;
        e eVar;
        Resources resources2 = resources;
        do {
            next = xmlResourceParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            xmlResourceParser.require(2, (String) null, "font-family");
            if (xmlResourceParser.getName().equals("font-family")) {
                TypedArray obtainAttributes = resources2.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), a.f1517b);
                String string = obtainAttributes.getString(0);
                String string2 = obtainAttributes.getString(5);
                String string3 = obtainAttributes.getString(6);
                String string4 = obtainAttributes.getString(2);
                int resourceId = obtainAttributes.getResourceId(1, 0);
                int integer = obtainAttributes.getInteger(3, 1);
                int integer2 = obtainAttributes.getInteger(4, HttpStatus.HTTP_INTERNAL_SERVER_ERROR);
                String string5 = obtainAttributes.getString(7);
                obtainAttributes.recycle();
                if (string == null || string2 == null || string3 == null) {
                    ArrayList arrayList = new ArrayList();
                    while (xmlResourceParser.next() != 3) {
                        if (xmlResourceParser.getEventType() == 2) {
                            if (xmlResourceParser.getName().equals("font")) {
                                TypedArray obtainAttributes2 = resources2.obtainAttributes(Xml.asAttributeSet(xmlResourceParser), a.f1518c);
                                int i11 = 8;
                                if (!obtainAttributes2.hasValue(8)) {
                                    i11 = 1;
                                }
                                int i12 = obtainAttributes2.getInt(i11, 400);
                                if (obtainAttributes2.hasValue(6)) {
                                    i6 = 6;
                                } else {
                                    i6 = 2;
                                }
                                if (1 == obtainAttributes2.getInt(i6, 0)) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                int i13 = 9;
                                if (!obtainAttributes2.hasValue(9)) {
                                    i13 = 3;
                                }
                                if (obtainAttributes2.hasValue(7)) {
                                    i9 = 7;
                                } else {
                                    i9 = 4;
                                }
                                String string6 = obtainAttributes2.getString(i9);
                                int i14 = obtainAttributes2.getInt(i13, 0);
                                if (obtainAttributes2.hasValue(5)) {
                                    i10 = 5;
                                } else {
                                    i10 = 0;
                                }
                                int resourceId2 = obtainAttributes2.getResourceId(i10, 0);
                                String string7 = obtainAttributes2.getString(i10);
                                obtainAttributes2.recycle();
                                while (xmlResourceParser.next() != 3) {
                                    m(xmlResourceParser);
                                }
                                arrayList.add(new f(string7, string6, z9, i12, i14, resourceId2));
                            } else {
                                m(xmlResourceParser);
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        return new e((f[]) arrayList.toArray(new f[0]));
                    }
                } else {
                    while (xmlResourceParser.next() != 3) {
                        m(xmlResourceParser);
                    }
                    List k2 = k(resources2, resourceId);
                    if (string4 != null) {
                        eVar = new e(string, string2, string4, k2);
                    } else {
                        eVar = null;
                    }
                    return new g(new e(string, string2, string3, k2), eVar, integer, integer2, string5);
                }
            } else {
                m(xmlResourceParser);
            }
            return null;
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static List k(Resources resources, int i6) {
        if (i6 == 0) {
            return Collections.emptyList();
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i6);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            if (obtainTypedArray.getType(0) == 1) {
                for (int i9 = 0; i9 < obtainTypedArray.length(); i9++) {
                    int resourceId = obtainTypedArray.getResourceId(i9, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String decode : stringArray) {
                            arrayList2.add(Base64.decode(decode, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i6);
                ArrayList arrayList3 = new ArrayList();
                for (String decode2 : stringArray2) {
                    arrayList3.add(Base64.decode(decode2, 0));
                }
                arrayList.add(arrayList3);
            }
            obtainTypedArray.recycle();
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:11|12|13|15|16) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0029 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void l(android.content.res.Resources.Theme r6) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L_0x000a
            L.k.a(r6)
            goto L_0x003c
        L_0x000a:
            r1 = 23
            if (r0 < r1) goto L_0x003c
            java.lang.Object r0 = f3634e
            monitor-enter(r0)
            boolean r1 = f3636g     // Catch:{ all -> 0x0027 }
            r2 = 0
            if (r1 != 0) goto L_0x002b
            r1 = 1
            java.lang.Class<android.content.res.Resources$Theme> r3 = android.content.res.Resources.Theme.class
            java.lang.String r4 = "rebase"
            java.lang.Class[] r5 = new java.lang.Class[r2]     // Catch:{ NoSuchMethodException -> 0x0029 }
            java.lang.reflect.Method r3 = r3.getDeclaredMethod(r4, r5)     // Catch:{ NoSuchMethodException -> 0x0029 }
            f3635f = r3     // Catch:{ NoSuchMethodException -> 0x0029 }
            r3.setAccessible(r1)     // Catch:{ NoSuchMethodException -> 0x0029 }
            goto L_0x0029
        L_0x0027:
            r6 = move-exception
            goto L_0x003a
        L_0x0029:
            f3636g = r1     // Catch:{ all -> 0x0027 }
        L_0x002b:
            java.lang.reflect.Method r1 = f3635f     // Catch:{ all -> 0x0027 }
            if (r1 == 0) goto L_0x0038
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0035 }
            r1.invoke(r6, r2)     // Catch:{ IllegalAccessException | InvocationTargetException -> 0x0035 }
            goto L_0x0038
        L_0x0035:
            r6 = 0
            f3635f = r6     // Catch:{ all -> 0x0027 }
        L_0x0038:
            monitor-exit(r0)     // Catch:{ all -> 0x0027 }
            goto L_0x003c
        L_0x003a:
            monitor-exit(r0)     // Catch:{ all -> 0x0027 }
            throw r6
        L_0x003c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: L.b.l(android.content.res.Resources$Theme):void");
    }

    public static void m(XmlResourceParser xmlResourceParser) {
        int i6 = 1;
        while (i6 > 0) {
            int next = xmlResourceParser.next();
            if (next == 2) {
                i6++;
            } else if (next == 3) {
                i6--;
            }
        }
    }

    public static float n() {
        return ((float) Math.pow((((double) 50.0f) + 16.0d) / 116.0d, 3.0d)) * 100.0f;
    }

    public void a(int i6) {
        new Handler(Looper.getMainLooper()).post(new c(this, i6, 1));
    }

    public abstract void h(int i6);

    public abstract void i(Typeface typeface);
}
