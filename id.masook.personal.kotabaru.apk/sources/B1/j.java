package B1;

import A1.c;
import H1.h;
import J1.z;
import Q1.C;
import V1.a;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import i.C1077d;
import i.C1080g;
import io.sentry.ILogger;
import io.sentry.S1;
import io.sentry.util.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.InetAddress;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import kotlin.jvm.internal.k;
import q8.C1643i;
import u8.o;

public final class j implements a, C1643i, AccessibilityViewCommand {

    /* renamed from: a  reason: collision with root package name */
    public int f359a;

    /* renamed from: b  reason: collision with root package name */
    public Object f360b;

    public /* synthetic */ j(Object obj, int i6) {
        this.f360b = obj;
        this.f359a = i6;
    }

    public boolean a(View view) {
        ((BottomSheetBehavior) this.f360b).H(this.f359a);
        return true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: android.widget.ArrayAdapter} */
    /* JADX WARNING: type inference failed for: r7v1, types: [android.widget.ListAdapter] */
    /* JADX WARNING: type inference failed for: r7v3 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public i.C1080g b() {
        /*
            r10 = this;
            i.g r0 = new i.g
            java.lang.Object r1 = r10.f360b
            i.d r1 = (i.C1077d) r1
            android.view.ContextThemeWrapper r2 = r1.f17286a
            int r3 = r10.f359a
            r0.<init>(r2, r3)
            android.view.View r2 = r1.f17290e
            i.f r3 = r0.f17317f
            if (r2 == 0) goto L_0x0016
            r3.f17307n = r2
            goto L_0x0036
        L_0x0016:
            java.lang.CharSequence r2 = r1.f17289d
            if (r2 == 0) goto L_0x0023
            r3.f17298d = r2
            android.widget.TextView r4 = r3.f17305l
            if (r4 == 0) goto L_0x0023
            r4.setText(r2)
        L_0x0023:
            android.graphics.drawable.Drawable r2 = r1.f17288c
            if (r2 == 0) goto L_0x0036
            r3.j = r2
            android.widget.ImageView r4 = r3.f17304k
            if (r4 == 0) goto L_0x0036
            r5 = 0
            r4.setVisibility(r5)
            android.widget.ImageView r4 = r3.f17304k
            r4.setImageDrawable(r2)
        L_0x0036:
            java.lang.Object r2 = r1.f17292g
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x0079
            int r2 = r3.f17311r
            android.view.LayoutInflater r6 = r1.f17287b
            android.view.View r2 = r6.inflate(r2, r5)
            androidx.appcompat.app.AlertController$RecycleListView r2 = (androidx.appcompat.app.AlertController$RecycleListView) r2
            boolean r6 = r1.f17294i
            if (r6 == 0) goto L_0x004d
            int r6 = r3.f17312s
            goto L_0x004f
        L_0x004d:
            int r6 = r3.f17313t
        L_0x004f:
            java.lang.Object r7 = r1.f17292g
            if (r7 == 0) goto L_0x0054
            goto L_0x005e
        L_0x0054:
            i.e r7 = new i.e
            android.view.ContextThemeWrapper r8 = r1.f17286a
            r9 = 16908308(0x1020014, float:2.3877285E-38)
            r7.<init>(r8, r6, r9, r5)
        L_0x005e:
            r3.f17308o = r7
            int r6 = r1.j
            r3.f17309p = r6
            android.content.DialogInterface$OnClickListener r6 = r1.f17293h
            if (r6 == 0) goto L_0x0070
            i.c r6 = new i.c
            r6.<init>(r1, r3)
            r2.setOnItemClickListener(r6)
        L_0x0070:
            boolean r6 = r1.f17294i
            if (r6 == 0) goto L_0x0077
            r2.setChoiceMode(r4)
        L_0x0077:
            r3.f17299e = r2
        L_0x0079:
            r0.setCancelable(r4)
            r0.setCanceledOnTouchOutside(r4)
            r0.setOnCancelListener(r5)
            r0.setOnDismissListener(r5)
            o.l r1 = r1.f17291f
            if (r1 == 0) goto L_0x008c
            r0.setOnKeyListener(r1)
        L_0x008c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: B1.j.b():i.g");
    }

    public void c(o oVar, IOException iOException) {
        k.f(oVar, "call");
        try {
            ((ImageView) this.f360b).setImageResource(this.f359a);
        } catch (Exception e9) {
            e9.printStackTrace();
        }
    }

    public boolean d() {
        if (((a) this.f360b) != null) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r3v1, types: [android.graphics.drawable.PictureDrawable, G5.h, android.graphics.drawable.Drawable] */
    /* JADX WARNING: type inference failed for: r0v1, types: [android.graphics.drawable.PictureDrawable, G5.h, android.graphics.drawable.Drawable] */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0088, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x008e, code lost:
        throw new java.lang.RuntimeException(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00f7, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00fd, code lost:
        throw new java.lang.RuntimeException(r9);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(u8.o r9, q8.C1628L r10) {
        /*
            r8 = this;
            r0 = 1
            java.lang.String r1 = "call"
            kotlin.jvm.internal.k.f(r9, r1)
            r9 = 0
            q8.P r10 = r10.f22484g
            if (r10 == 0) goto L_0x0010
            java.io.InputStream r10 = r10.byteStream()
            goto L_0x0011
        L_0x0010:
            r10 = r9
        L_0x0011:
            G5.a r1 = new G5.a
            r1.<init>(r10)
            int r2 = G5.h.f1492e
            java.lang.Object r2 = r8.f360b
            android.widget.ImageView r2 = (android.widget.ImageView) r2
            if (r2 == 0) goto L_0x0034
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            if (r3 != r4) goto L_0x002c
            r2.setLayerType(r0, r9)
            goto L_0x0034
        L_0x002c:
            E2.e r3 = new E2.e
            r3.<init>((java.lang.Object) r2, (int) r0)
            r2.post(r3)
        L_0x0034:
            boolean r3 = r2 instanceof android.widget.ImageView
            r4 = 255(0xff, float:3.57E-43)
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r3 == 0) goto L_0x008f
            io.sentry.internal.debugmeta.c r9 = r1.b(r10)     // Catch:{ IOException -> 0x0088, all -> 0x0086 }
            G5.h r0 = new G5.h
            java.lang.Object r1 = r9.f18995b
            android.graphics.Picture r1 = (android.graphics.Picture) r1
            r0.<init>(r1)
            r0.f1493a = r5
            r0.f1494b = r5
            r0.f1495c = r5
            r0.f1496d = r4
            java.lang.Object r9 = r9.f18996c
            android.graphics.RectF r9 = (android.graphics.RectF) r9
            float r1 = r9.left
            int r1 = (int) r1
            float r3 = r9.top
            int r3 = (int) r3
            float r4 = r9.right
            double r4 = (double) r4
            double r4 = java.lang.Math.ceil(r4)
            int r4 = (int) r4
            float r9 = r9.bottom
            double r5 = (double) r9
            double r5 = java.lang.Math.ceil(r5)
            int r9 = (int) r5
            r0.setBounds(r1, r3, r4, r9)
            android.os.Looper r9 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r9 != r1) goto L_0x007c
            r2.setImageDrawable(r0)
            goto L_0x00ef
        L_0x007c:
            G5.b r9 = new G5.b
            r1 = 0
            r9.<init>(r2, r0, r1)
            r2.post(r9)
            goto L_0x00ef
        L_0x0086:
            r9 = move-exception
            throw r9
        L_0x0088:
            r9 = move-exception
            A1.a r10 = new A1.a
            r10.<init>(r9)
            throw r10
        L_0x008f:
            io.sentry.internal.debugmeta.c r1 = r1.b(r10)     // Catch:{ IOException -> 0x00f7, all -> 0x00f5 }
            G5.h r3 = new G5.h
            java.lang.Object r6 = r1.f18995b
            android.graphics.Picture r6 = (android.graphics.Picture) r6
            r3.<init>(r6)
            r3.f1493a = r5
            r3.f1494b = r5
            r3.f1495c = r5
            r3.f1496d = r4
            if (r2 == 0) goto L_0x00bc
            android.os.Looper r4 = android.os.Looper.myLooper()
            android.os.Looper r5 = android.os.Looper.getMainLooper()
            if (r4 != r5) goto L_0x00b4
            r2.setLayerType(r0, r9)
            goto L_0x00bc
        L_0x00b4:
            E2.e r9 = new E2.e
            r9.<init>((java.lang.Object) r2, (int) r0)
            r2.post(r9)
        L_0x00bc:
            java.lang.Object r9 = r1.f18996c
            android.graphics.RectF r9 = (android.graphics.RectF) r9
            float r1 = r9.left
            int r1 = (int) r1
            float r4 = r9.top
            int r4 = (int) r4
            float r5 = r9.right
            double r5 = (double) r5
            double r5 = java.lang.Math.ceil(r5)
            int r5 = (int) r5
            float r9 = r9.bottom
            double r6 = (double) r9
            double r6 = java.lang.Math.ceil(r6)
            int r9 = (int) r6
            r3.setBounds(r1, r4, r5, r9)
            android.os.Looper r9 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r9 != r1) goto L_0x00e7
            r2.setBackground(r3)
            goto L_0x00ef
        L_0x00e7:
            G5.b r9 = new G5.b
            r9.<init>(r2, r3, r0)
            r2.post(r9)
        L_0x00ef:
            if (r10 == 0) goto L_0x00f4
            r10.close()
        L_0x00f4:
            return
        L_0x00f5:
            r9 = move-exception
            throw r9
        L_0x00f7:
            r9 = move-exception
            A1.a r10 = new A1.a
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: B1.j.e(u8.o, q8.L):void");
    }

    public HashMap f(Map map, ILogger iLogger) {
        HashMap hashMap = new HashMap();
        for (Object next : map.keySet()) {
            Object obj = map.get(next);
            if (obj != null) {
                hashMap.put(next.toString(), g(iLogger, obj));
            } else {
                hashMap.put(next.toString(), (Object) null);
            }
        }
        return hashMap;
    }

    public Object g(ILogger iLogger, Object obj) {
        Object obj2;
        ArrayList arrayList = null;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Character) {
            return obj.toString();
        }
        if ((obj instanceof Number) || (obj instanceof Boolean) || (obj instanceof String)) {
            return obj;
        }
        if (obj instanceof Locale) {
            return obj.toString();
        }
        int i6 = 0;
        if (obj instanceof AtomicIntegerArray) {
            AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
            Charset charset = b.f19459a;
            int length = atomicIntegerArray.length();
            ArrayList arrayList2 = new ArrayList(length);
            while (i6 < length) {
                arrayList2.add(Integer.valueOf(atomicIntegerArray.get(i6)));
                i6++;
            }
            return arrayList2;
        } else if (obj instanceof AtomicBoolean) {
            return Boolean.valueOf(((AtomicBoolean) obj).get());
        } else {
            if (obj instanceof URI) {
                return obj.toString();
            }
            if (obj instanceof InetAddress) {
                return obj.toString();
            }
            if (obj instanceof UUID) {
                return obj.toString();
            }
            if (obj instanceof Currency) {
                return obj.toString();
            }
            if (obj instanceof Calendar) {
                return b.a((Calendar) obj);
            }
            if (obj.getClass().isEnum()) {
                return obj.toString();
            }
            HashSet hashSet = (HashSet) this.f360b;
            if (hashSet.contains(obj)) {
                iLogger.h(S1.INFO, "Cyclic reference detected. Calling toString() on object.", new Object[0]);
                return obj.toString();
            }
            hashSet.add(obj);
            if (hashSet.size() > this.f359a) {
                hashSet.remove(obj);
                iLogger.h(S1.INFO, "Max depth exceeded. Calling toString() on object.", new Object[0]);
                return obj.toString();
            }
            try {
                if (obj.getClass().isArray()) {
                    Object[] objArr = (Object[]) obj;
                    ArrayList arrayList3 = new ArrayList();
                    int length2 = objArr.length;
                    while (i6 < length2) {
                        arrayList3.add(g(iLogger, objArr[i6]));
                        i6++;
                    }
                    arrayList = arrayList3;
                } else if (obj instanceof Collection) {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object g5 : (Collection) obj) {
                        arrayList4.add(g(iLogger, g5));
                    }
                    arrayList = arrayList4;
                } else {
                    if (obj instanceof Map) {
                        obj2 = f((Map) obj, iLogger);
                    } else {
                        HashMap h5 = h(iLogger, obj);
                        if (h5.isEmpty()) {
                            obj2 = obj.toString();
                        } else {
                            arrayList = h5;
                        }
                    }
                    arrayList = obj2;
                }
            } catch (Exception e9) {
                iLogger.q(S1.INFO, "Not serializing object due to throwing sub-path.", e9);
            } catch (Throwable th) {
                hashSet.remove(obj);
                throw th;
            }
            hashSet.remove(obj);
            return arrayList;
        }
    }

    public HashMap h(ILogger iLogger, Object obj) {
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        HashMap hashMap = new HashMap();
        for (Field field : declaredFields) {
            if (!Modifier.isTransient(field.getModifiers()) && !Modifier.isStatic(field.getModifiers())) {
                String name = field.getName();
                try {
                    field.setAccessible(true);
                    hashMap.put(name, g(iLogger, field.get(obj)));
                    field.setAccessible(false);
                } catch (Exception unused) {
                    iLogger.h(S1.INFO, c.k("Cannot access field ", name, "."), new Object[0]);
                }
            }
        }
        return hashMap;
    }

    public z n(z zVar, h hVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) zVar.get()).compress((Bitmap.CompressFormat) this.f360b, this.f359a, byteArrayOutputStream);
        zVar.e();
        return new C(byteArrayOutputStream.toByteArray());
    }

    public j(int i6, boolean z9) {
        switch (i6) {
            case 2:
                this.f359a = 1;
                this.f360b = Collections.singletonList((Object) null);
                return;
            case 3:
                this.f360b = Bitmap.CompressFormat.JPEG;
                this.f359a = 100;
                return;
            default:
                this.f359a = 255;
                this.f360b = null;
                return;
        }
    }

    public j(Context context) {
        int g5 = C1080g.g(context, 0);
        this.f360b = new C1077d(new ContextThemeWrapper(context, C1080g.g(context, g5)));
        this.f359a = g5;
    }
}
