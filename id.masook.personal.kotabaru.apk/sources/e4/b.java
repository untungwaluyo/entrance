package E4;

import F2.f;
import F2.h;
import H2.B;
import H2.l;
import T3.e;
import T3.m;
import U3.a;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Shader;
import android.os.Bundle;
import android.os.Looper;
import e2.C0866d;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import q8.C1620D;
import u.i;
import y1.C1867d;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1008a;

    /* renamed from: b  reason: collision with root package name */
    public int f1009b;

    /* renamed from: c  reason: collision with root package name */
    public Object f1010c;

    /* renamed from: d  reason: collision with root package name */
    public Object f1011d;

    /* JADX WARNING: type inference failed for: r1v1, types: [u.i, java.util.Map] */
    public b(byte b9, int i6) {
        this.f1008a = i6;
        switch (i6) {
            case 1:
                this.f1010c = Collections.synchronizedMap(new i(0));
                this.f1009b = 0;
                return;
            default:
                return;
        }
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [android.graphics.Shader] */
    /* JADX WARNING: type inference failed for: r15v14, types: [android.graphics.RadialGradient] */
    /* JADX WARNING: type inference failed for: r3v5 */
    /* JADX WARNING: type inference failed for: r10v21, types: [android.graphics.LinearGradient] */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01c8, code lost:
        throw new org.xmlpull.v1.XmlPullParserException(r3.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static E4.b c(android.content.res.Resources r29, int r30, android.content.res.Resources.Theme r31) {
        /*
            r0 = r29
            r1 = r31
            java.lang.String r2 = "gradient"
            android.content.res.XmlResourceParser r3 = r29.getXml(r30)
            android.util.AttributeSet r4 = android.util.Xml.asAttributeSet(r3)
        L_0x000e:
            int r5 = r3.next()
            r6 = 2
            r7 = 1
            if (r5 == r6) goto L_0x0019
            if (r5 == r7) goto L_0x0019
            goto L_0x000e
        L_0x0019:
            if (r5 != r6) goto L_0x028b
            java.lang.String r5 = r3.getName()
            r5.getClass()
            r8 = 0
            boolean r9 = r5.equals(r2)
            if (r9 != 0) goto L_0x005d
            java.lang.String r2 = "selector"
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L_0x003f
            android.content.res.ColorStateList r0 = L.c.b(r0, r3, r4, r1)
            E4.b r1 = new E4.b
            int r2 = r0.getDefaultColor()
            r1.<init>((android.graphics.Shader) r8, (android.content.res.ColorStateList) r0, (int) r2)
            return r1
        L_0x003f:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": unsupported complex color tag "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x005d:
            java.lang.String r5 = r3.getName()
            boolean r2 = r5.equals(r2)
            if (r2 == 0) goto L_0x026d
            int[] r2 = H.a.f1519d
            android.content.res.TypedArray r2 = L.b.g(r0, r1, r4, r2)
            java.lang.String r5 = "startX"
            boolean r5 = L.b.d(r3, r5)
            r9 = 0
            if (r5 != 0) goto L_0x0078
            r11 = 0
            goto L_0x007f
        L_0x0078:
            r5 = 8
            float r5 = r2.getFloat(r5, r9)
            r11 = r5
        L_0x007f:
            java.lang.String r5 = "startY"
            boolean r5 = L.b.d(r3, r5)
            if (r5 != 0) goto L_0x0089
            r12 = 0
            goto L_0x0090
        L_0x0089:
            r5 = 9
            float r5 = r2.getFloat(r5, r9)
            r12 = r5
        L_0x0090:
            java.lang.String r5 = "endX"
            boolean r5 = L.b.d(r3, r5)
            if (r5 != 0) goto L_0x009a
            r13 = 0
            goto L_0x00a1
        L_0x009a:
            r5 = 10
            float r5 = r2.getFloat(r5, r9)
            r13 = r5
        L_0x00a1:
            java.lang.String r5 = "endY"
            boolean r5 = L.b.d(r3, r5)
            if (r5 != 0) goto L_0x00ab
            r14 = 0
            goto L_0x00b2
        L_0x00ab:
            r5 = 11
            float r5 = r2.getFloat(r5, r9)
            r14 = r5
        L_0x00b2:
            java.lang.String r5 = "centerX"
            boolean r5 = L.b.d(r3, r5)
            r10 = 3
            if (r5 != 0) goto L_0x00bd
            r5 = 0
            goto L_0x00c1
        L_0x00bd:
            float r5 = r2.getFloat(r10, r9)
        L_0x00c1:
            java.lang.String r15 = "centerY"
            boolean r15 = L.b.d(r3, r15)
            if (r15 != 0) goto L_0x00cb
            r15 = 0
            goto L_0x00d0
        L_0x00cb:
            r15 = 4
            float r15 = r2.getFloat(r15, r9)
        L_0x00d0:
            java.lang.String r8 = "type"
            boolean r8 = L.b.d(r3, r8)
            r10 = 0
            if (r8 != 0) goto L_0x00db
            r8 = 0
            goto L_0x00df
        L_0x00db:
            int r8 = r2.getInt(r6, r10)
        L_0x00df:
            java.lang.String r6 = "startColor"
            boolean r6 = L.b.d(r3, r6)
            if (r6 != 0) goto L_0x00e9
            r6 = 0
            goto L_0x00ed
        L_0x00e9:
            int r6 = r2.getColor(r10, r10)
        L_0x00ed:
            java.lang.String r9 = "centerColor"
            boolean r19 = L.b.d(r3, r9)
            boolean r9 = L.b.d(r3, r9)
            if (r9 != 0) goto L_0x00fb
            r9 = 0
            goto L_0x0100
        L_0x00fb:
            r9 = 7
            int r9 = r2.getColor(r9, r10)
        L_0x0100:
            java.lang.String r7 = "endColor"
            boolean r7 = L.b.d(r3, r7)
            if (r7 != 0) goto L_0x010a
            r7 = 0
            goto L_0x0111
        L_0x010a:
            r7 = 1
            int r21 = r2.getColor(r7, r10)
            r7 = r21
        L_0x0111:
            java.lang.String r10 = "tileMode"
            boolean r10 = L.b.d(r3, r10)
            if (r10 != 0) goto L_0x011d
            r22 = r5
            r5 = 0
            goto L_0x0126
        L_0x011d:
            r10 = 6
            r22 = r5
            r5 = 0
            int r10 = r2.getInt(r10, r5)
            r5 = r10
        L_0x0126:
            java.lang.String r10 = "gradientRadius"
            boolean r10 = L.b.d(r3, r10)
            if (r10 != 0) goto L_0x0132
            r23 = r15
            r10 = 0
            goto L_0x013a
        L_0x0132:
            r10 = 5
            r23 = r15
            r15 = 0
            float r10 = r2.getFloat(r10, r15)
        L_0x013a:
            r2.recycle()
            int r2 = r3.getDepth()
            r15 = 1
            int r2 = r2 + r15
            java.util.ArrayList r15 = new java.util.ArrayList
            r24 = r10
            r10 = 20
            r15.<init>(r10)
            r25 = r14
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>(r10)
        L_0x0153:
            int r10 = r3.next()
            r26 = r13
            r13 = 1
            if (r10 == r13) goto L_0x01c9
            int r13 = r3.getDepth()
            r27 = r12
            if (r13 >= r2) goto L_0x0167
            r12 = 3
            if (r10 == r12) goto L_0x01cb
        L_0x0167:
            r12 = 2
            if (r10 == r12) goto L_0x016f
        L_0x016a:
            r13 = r26
            r12 = r27
            goto L_0x0153
        L_0x016f:
            if (r13 > r2) goto L_0x016a
            java.lang.String r10 = r3.getName()
            java.lang.String r12 = "item"
            boolean r10 = r10.equals(r12)
            if (r10 != 0) goto L_0x017e
            goto L_0x016a
        L_0x017e:
            int[] r10 = H.a.f1520e
            android.content.res.TypedArray r10 = L.b.g(r0, r1, r4, r10)
            r12 = 0
            boolean r13 = r10.hasValue(r12)
            r12 = 1
            boolean r20 = r10.hasValue(r12)
            if (r13 == 0) goto L_0x01ae
            if (r20 == 0) goto L_0x01ae
            r13 = 0
            int r21 = r10.getColor(r13, r13)
            r13 = 0
            float r28 = r10.getFloat(r12, r13)
            r10.recycle()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r21)
            r14.add(r10)
            java.lang.Float r10 = java.lang.Float.valueOf(r28)
            r15.add(r10)
            goto L_0x016a
        L_0x01ae:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": <item> tag requires a 'color' attribute and a 'offset' attribute!"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x01c9:
            r27 = r12
        L_0x01cb:
            int r0 = r14.size()
            if (r0 <= 0) goto L_0x01d7
            K5.h r0 = new K5.h
            r0.<init>((java.util.ArrayList) r14, (java.util.ArrayList) r15)
            goto L_0x01d8
        L_0x01d7:
            r0 = 0
        L_0x01d8:
            if (r0 == 0) goto L_0x01dc
        L_0x01da:
            r1 = 1
            goto L_0x01ea
        L_0x01dc:
            if (r19 == 0) goto L_0x01e4
            K5.h r0 = new K5.h
            r0.<init>((int) r6, (int) r9, (int) r7)
            goto L_0x01da
        L_0x01e4:
            K5.h r0 = new K5.h
            r0.<init>((int) r6, (int) r7)
            goto L_0x01da
        L_0x01ea:
            if (r8 == r1) goto L_0x022a
            r2 = 2
            if (r8 == r2) goto L_0x0217
            android.graphics.LinearGradient r3 = new android.graphics.LinearGradient
            if (r5 == r1) goto L_0x01fd
            if (r5 == r2) goto L_0x01fa
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.CLAMP
        L_0x01f7:
            r17 = r1
            goto L_0x0200
        L_0x01fa:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.MIRROR
            goto L_0x01f7
        L_0x01fd:
            android.graphics.Shader$TileMode r1 = android.graphics.Shader.TileMode.REPEAT
            goto L_0x01f7
        L_0x0200:
            java.lang.Object r1 = r0.f3555b
            r15 = r1
            int[] r15 = (int[]) r15
            java.lang.Object r0 = r0.f3556c
            r16 = r0
            float[] r16 = (float[]) r16
            r1 = 0
            r10 = r3
            r12 = r27
            r13 = r26
            r14 = r25
            r10.<init>(r11, r12, r13, r14, r15, r16, r17)
            goto L_0x025e
        L_0x0217:
            r1 = 0
            android.graphics.SweepGradient r3 = new android.graphics.SweepGradient
            java.lang.Object r2 = r0.f3555b
            int[] r2 = (int[]) r2
            java.lang.Object r0 = r0.f3556c
            float[] r0 = (float[]) r0
            r9 = r22
            r15 = r23
            r3.<init>(r9, r15, r2, r0)
            goto L_0x025e
        L_0x022a:
            r9 = r22
            r15 = r23
            r1 = 0
            r2 = 0
            int r2 = (r24 > r2 ? 1 : (r24 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x0265
            android.graphics.RadialGradient r3 = new android.graphics.RadialGradient
            r2 = 1
            if (r5 == r2) goto L_0x0244
            r2 = 2
            if (r5 == r2) goto L_0x0241
            android.graphics.Shader$TileMode r2 = android.graphics.Shader.TileMode.CLAMP
        L_0x023e:
            r21 = r2
            goto L_0x0247
        L_0x0241:
            android.graphics.Shader$TileMode r2 = android.graphics.Shader.TileMode.MIRROR
            goto L_0x023e
        L_0x0244:
            android.graphics.Shader$TileMode r2 = android.graphics.Shader.TileMode.REPEAT
            goto L_0x023e
        L_0x0247:
            java.lang.Object r2 = r0.f3555b
            r19 = r2
            int[] r19 = (int[]) r19
            java.lang.Object r0 = r0.f3556c
            r20 = r0
            float[] r20 = (float[]) r20
            r0 = r15
            r15 = r3
            r16 = r9
            r17 = r0
            r18 = r24
            r15.<init>(r16, r17, r18, r19, r20, r21)
        L_0x025e:
            E4.b r0 = new E4.b
            r2 = 0
            r0.<init>((android.graphics.Shader) r3, (android.content.res.ColorStateList) r2, (int) r1)
            return r0
        L_0x0265:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r1 = "<gradient> tag requires 'gradientRadius' attribute with radial type"
            r0.<init>(r1)
            throw r0
        L_0x026d:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r3.getPositionDescription()
            r1.append(r2)
            java.lang.String r2 = ": invalid gradient color tag "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x028b:
            org.xmlpull.v1.XmlPullParserException r0 = new org.xmlpull.v1.XmlPullParserException
            java.lang.String r1 = "No start tag found"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: E4.b.c(android.content.res.Resources, int, android.content.res.Resources$Theme):E4.b");
    }

    public c a() {
        if ("".isEmpty()) {
            long longValue = ((Long) this.f1011d).longValue();
            return new c(this.f1009b, longValue, (String) this.f1010c);
        }
        throw new IllegalStateException("Missing required properties:".concat(""));
    }

    public m b() {
        e eVar = (e) this.f1011d;
        if (eVar == null) {
            m a3 = m.a(this.f1009b, (Object[]) this.f1010c, this);
            e eVar2 = (e) this.f1011d;
            if (eVar2 == null) {
                return a3;
            }
            throw eVar2.a();
        }
        throw eVar.a();
    }

    public boolean d() {
        ColorStateList colorStateList;
        if (((Shader) this.f1010c) != null || (colorStateList = (ColorStateList) this.f1011d) == null || !colorStateList.isStateful()) {
            return false;
        }
        return true;
    }

    public void e(Object obj, Object obj2) {
        int i6 = (this.f1009b + 1) * 2;
        Object[] objArr = (Object[]) this.f1010c;
        if (i6 > objArr.length) {
            this.f1010c = Arrays.copyOf(objArr, V3.b.k(objArr.length, i6));
        }
        O3.b.e(obj, obj2);
        Object[] objArr2 = (Object[]) this.f1010c;
        int i9 = this.f1009b;
        int i10 = i9 * 2;
        objArr2[i10] = obj;
        objArr2[i10 + 1] = obj2;
        this.f1009b = i9 + 1;
    }

    public void f(Collection collection) {
        if (collection instanceof Collection) {
            int size = (collection.size() + this.f1009b) * 2;
            Object[] objArr = (Object[]) this.f1010c;
            if (size > objArr.length) {
                this.f1010c = Arrays.copyOf(objArr, V3.b.k(objArr.length, size));
            }
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            e(entry.getKey(), entry.getValue());
        }
    }

    public void g(l lVar) {
        Map map = (Map) this.f1010c;
        if (!map.containsKey("ConnectionlessLifecycleHelper")) {
            map.put("ConnectionlessLifecycleHelper", lVar);
            if (this.f1009b > 0) {
                new S2.e(Looper.getMainLooper(), 2).post(new a(9, this, lVar, false));
                return;
            }
            return;
        }
        throw new IllegalArgumentException("LifecycleCallback with tag ConnectionlessLifecycleHelper already added to this fragment.");
    }

    public void h(int i6, int i9, Intent intent) {
        for (l lVar : ((Map) this.f1010c).values()) {
            B b9 = (B) lVar.f1926c.get();
            H2.e eVar = lVar.f1930g;
            AtomicReference atomicReference = lVar.f1926c;
            if (i6 != 1) {
                if (i6 == 2) {
                    int b10 = lVar.f1928e.b(lVar.a(), f.f1143a);
                    if (b10 == 0) {
                        atomicReference.set((Object) null);
                        S2.e eVar2 = eVar.f1917n;
                        eVar2.sendMessage(eVar2.obtainMessage(3));
                    } else if (b9 != null) {
                        if (b9.f1887b.f1132b == 18 && b10 == 18) {
                        }
                    }
                }
            } else if (i9 == -1) {
                atomicReference.set((Object) null);
                S2.e eVar3 = eVar.f1917n;
                eVar3.sendMessage(eVar3.obtainMessage(3));
            } else if (i9 == 0) {
                if (b9 != null) {
                    int i10 = 13;
                    if (intent != null) {
                        i10 = intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13);
                    }
                    F2.b bVar = new F2.b(1, i10, (PendingIntent) null, b9.f1887b.toString());
                    atomicReference.set((Object) null);
                    eVar.h(bVar, b9.f1886a);
                }
            }
            if (b9 != null) {
                atomicReference.set((Object) null);
                eVar.h(b9.f1887b, b9.f1886a);
            }
        }
    }

    public void i(Bundle bundle) {
        Bundle bundle2;
        this.f1009b = 1;
        this.f1011d = bundle;
        for (Map.Entry entry : ((Map) this.f1010c).entrySet()) {
            l lVar = (l) entry.getValue();
            if (bundle != null) {
                bundle2 = bundle.getBundle((String) entry.getKey());
            } else {
                bundle2 = null;
            }
            lVar.b(bundle2);
        }
    }

    public void j(Bundle bundle) {
        if (bundle != null) {
            for (Map.Entry entry : ((Map) this.f1010c).entrySet()) {
                Bundle bundle2 = new Bundle();
                B b9 = (B) ((l) entry.getValue()).f1926c.get();
                if (b9 != null) {
                    bundle2.putBoolean("resolving_error", true);
                    bundle2.putInt("failed_client_id", b9.f1886a);
                    F2.b bVar = b9.f1887b;
                    bundle2.putInt("failed_status", bVar.f1132b);
                    bundle2.putParcelable("failed_resolution", bVar.f1133c);
                }
                bundle.putBundle((String) entry.getKey(), bundle2);
            }
        }
    }

    public String toString() {
        switch (this.f1008a) {
            case 5:
                StringBuilder sb = new StringBuilder();
                if (((C1620D) this.f1011d) == C1620D.HTTP_1_0) {
                    sb.append("HTTP/1.0");
                } else {
                    sb.append("HTTP/1.1");
                }
                sb.append(' ');
                sb.append(this.f1009b);
                sb.append(' ');
                sb.append((String) this.f1010c);
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public b(C1620D d9, int i6, String str) {
        this.f1008a = 5;
        this.f1011d = d9;
        this.f1009b = i6;
        this.f1010c = str;
    }

    public b(Shader shader, ColorStateList colorStateList, int i6) {
        this.f1008a = 3;
        this.f1010c = shader;
        this.f1011d = colorStateList;
        this.f1009b = i6;
    }

    public b(int i6) {
        this.f1008a = 4;
        this.f1010c = new Object[(i6 * 2)];
        this.f1009b = 0;
    }

    public b(h hVar) {
        this.f1008a = 2;
        this.f1011d = C0866d.a(150, new C1867d(this, 7));
        this.f1010c = hVar;
    }
}
