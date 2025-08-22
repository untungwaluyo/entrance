package B8;

import A0.e;
import I4.w;
import I7.t;
import J7.j;
import K4.c;
import O0.n;
import O0.o;
import O0.p;
import O0.q;
import O0.r;
import O0.s;
import W0.a;
import X3.b;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.support.v4.media.session.h;
import android.support.v4.media.session.i;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.bumptech.glide.d;
import com.facebook.stetho.server.http.HttpStatus;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.internal.measurement.C0532d;
import com.google.android.gms.internal.measurement.C0547g;
import com.google.android.gms.internal.measurement.C0577m;
import com.google.android.gms.internal.measurement.C0582n;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import java.util.zip.ZipException;
import kotlin.jvm.internal.k;
import q7.C1616a;
import t8.C1743a;
import t8.C1744b;
import v7.C1806a;

public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    public static long f442a;

    /* renamed from: b  reason: collision with root package name */
    public static Method f443b;

    /* renamed from: c  reason: collision with root package name */
    public static Method f444c;

    /* renamed from: d  reason: collision with root package name */
    public static Method f445d;

    /* JADX WARNING: Removed duplicated region for block: B:25:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x009d A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.google.android.gms.internal.measurement.C0582n A(com.google.android.gms.internal.measurement.C0532d r10, I4.w r11, java.util.ArrayList r12, boolean r13) {
        /*
            r0 = -1
            java.lang.String r1 = "reduce"
            r2 = 1
            O2.a.p(r1, r2, r12)
            r3 = 2
            O2.a.q(r1, r3, r12)
            r1 = 0
            java.lang.Object r4 = r12.get(r1)
            com.google.android.gms.internal.measurement.n r4 = (com.google.android.gms.internal.measurement.C0582n) r4
            java.lang.Object r5 = r11.f2684c
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C0611t) r5
            com.google.android.gms.internal.measurement.n r4 = r5.c(r11, r4)
            boolean r5 = r4 instanceof com.google.android.gms.internal.measurement.C0552h
            if (r5 == 0) goto L_0x00a6
            int r5 = r12.size()
            if (r5 != r3) goto L_0x003f
            java.lang.Object r12 = r12.get(r2)
            com.google.android.gms.internal.measurement.n r12 = (com.google.android.gms.internal.measurement.C0582n) r12
            java.lang.Object r5 = r11.f2684c
            com.google.android.gms.internal.measurement.t r5 = (com.google.android.gms.internal.measurement.C0611t) r5
            com.google.android.gms.internal.measurement.n r12 = r5.c(r11, r12)
            boolean r5 = r12 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r5 != 0) goto L_0x0037
            goto L_0x0046
        L_0x0037:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Failed to parse initial value"
            r10.<init>(r11)
            throw r10
        L_0x003f:
            int r12 = r10.q()
            if (r12 == 0) goto L_0x009e
            r12 = 0
        L_0x0046:
            com.google.android.gms.internal.measurement.h r4 = (com.google.android.gms.internal.measurement.C0552h) r4
            int r5 = r10.q()
            if (r13 == 0) goto L_0x0050
            r6 = 0
            goto L_0x0052
        L_0x0050:
            int r6 = r5 + -1
        L_0x0052:
            if (r13 == 0) goto L_0x0056
            int r5 = r5 + r0
            goto L_0x0057
        L_0x0056:
            r5 = 0
        L_0x0057:
            if (r2 == r13) goto L_0x005a
            goto L_0x005b
        L_0x005a:
            r0 = 1
        L_0x005b:
            if (r12 != 0) goto L_0x0062
            com.google.android.gms.internal.measurement.n r12 = r10.r(r6)
        L_0x0061:
            int r6 = r6 + r0
        L_0x0062:
            int r13 = r5 - r6
            int r13 = r13 * r0
            if (r13 < 0) goto L_0x009d
            boolean r13 = r10.u(r6)
            if (r13 == 0) goto L_0x0061
            com.google.android.gms.internal.measurement.n r13 = r10.r(r6)
            double r7 = (double) r6
            com.google.android.gms.internal.measurement.g r9 = new com.google.android.gms.internal.measurement.g
            java.lang.Double r7 = java.lang.Double.valueOf(r7)
            r9.<init>(r7)
            r7 = 4
            com.google.android.gms.internal.measurement.n[] r7 = new com.google.android.gms.internal.measurement.C0582n[r7]
            r7[r1] = r12
            r7[r2] = r13
            r7[r3] = r9
            r12 = 3
            r7[r12] = r10
            java.util.List r12 = java.util.Arrays.asList(r7)
            com.google.android.gms.internal.measurement.n r12 = r4.d(r11, r12)
            boolean r13 = r12 instanceof com.google.android.gms.internal.measurement.C0542f
            if (r13 != 0) goto L_0x0095
            goto L_0x0061
        L_0x0095:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Reduce operation failed"
            r10.<init>(r11)
            throw r10
        L_0x009d:
            return r12
        L_0x009e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Empty array with no initial value error"
            r10.<init>(r11)
            throw r10
        L_0x00a6:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "Callback should be a method"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: B8.g.A(com.google.android.gms.internal.measurement.d, I4.w, java.util.ArrayList, boolean):com.google.android.gms.internal.measurement.n");
    }

    public static C0532d B(C0532d dVar, w wVar, C0577m mVar, Boolean bool, Boolean bool2) {
        C0532d dVar2 = new C0532d();
        Iterator m4 = dVar.m();
        while (m4.hasNext()) {
            int intValue = ((Integer) m4.next()).intValue();
            if (dVar.u(intValue)) {
                C0582n d9 = mVar.d(wVar, Arrays.asList(new C0582n[]{dVar.r(intValue), new C0547g(Double.valueOf((double) intValue)), dVar}));
                if (d9.a().equals(bool)) {
                    break;
                } else if (bool2 == null || d9.a().equals(bool2)) {
                    dVar2.s(intValue, d9);
                }
            }
        }
        return dVar2;
    }

    public static final void a(Logger logger, C1743a aVar, C1744b bVar, String str) {
        logger.fine(bVar.f23367b + ' ' + String.format("%-22s", Arrays.copyOf(new Object[]{str}, 1)) + ": " + aVar.f23362a);
    }

    public static void b(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = d.H(drawable).mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                drawable.setTintList(colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
                drawable.setTintList(ColorStateList.valueOf(colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public static ImageView.ScaleType d(int i6) {
        if (i6 == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i6 == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i6 == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i6 == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i6 == 5) {
            return ImageView.ScaleType.CENTER_CROP;
        }
        if (i6 != 6) {
            return ImageView.ScaleType.CENTER;
        }
        return ImageView.ScaleType.CENTER_INSIDE;
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean e() {
        /*
            java.lang.String r0 = "delivery_metrics_exported_to_big_query_enabled"
            r1 = 0
            V3.g.c()     // Catch:{ IllegalStateException -> 0x0045 }
            V3.g r2 = V3.g.c()
            r2.a()
            java.lang.String r3 = "com.google.firebase.messaging"
            android.content.Context r2 = r2.f5977a
            android.content.SharedPreferences r3 = r2.getSharedPreferences(r3, r1)
            java.lang.String r4 = "export_to_big_query"
            boolean r5 = r3.contains(r4)
            if (r5 == 0) goto L_0x0022
            boolean r0 = r3.getBoolean(r4, r1)
            return r0
        L_0x0022:
            android.content.pm.PackageManager r3 = r2.getPackageManager()     // Catch:{  }
            if (r3 == 0) goto L_0x0045
            java.lang.String r2 = r2.getPackageName()     // Catch:{  }
            r4 = 128(0x80, float:1.794E-43)
            android.content.pm.ApplicationInfo r2 = r3.getApplicationInfo(r2, r4)     // Catch:{  }
            if (r2 == 0) goto L_0x0045
            android.os.Bundle r3 = r2.metaData     // Catch:{  }
            if (r3 == 0) goto L_0x0045
            boolean r3 = r3.containsKey(r0)     // Catch:{  }
            if (r3 == 0) goto L_0x0045
            android.os.Bundle r2 = r2.metaData     // Catch:{  }
            boolean r0 = r2.getBoolean(r0, r1)     // Catch:{  }
            return r0
        L_0x0045:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: B8.g.e():boolean");
    }

    /* JADX WARNING: type inference failed for: r0v6, types: [A0.e, java.lang.Object] */
    public static e f(RandomAccessFile randomAccessFile) {
        long length = randomAccessFile.length();
        long j = length - 22;
        long j5 = 0;
        if (j >= 0) {
            long j9 = length - 65558;
            if (j9 >= 0) {
                j5 = j9;
            }
            int reverseBytes = Integer.reverseBytes(101010256);
            do {
                randomAccessFile.seek(j);
                if (randomAccessFile.readInt() == reverseBytes) {
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    randomAccessFile.skipBytes(2);
                    ? obj = new Object();
                    obj.f12b = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                    obj.f11a = ((long) Integer.reverseBytes(randomAccessFile.readInt())) & 4294967295L;
                    return obj;
                }
                j--;
            } while (j >= j5);
            throw new ZipException("End Of Central Directory signature not found");
        }
        throw new ZipException("File too short to be a zip file: " + randomAccessFile.length());
    }

    public static final String g(long j) {
        String str;
        if (j <= -999500000) {
            str = h.p(new StringBuilder(), (j - ((long) 500000000)) / ((long) 1000000000), " s ");
        } else if (j <= -999500) {
            str = h.p(new StringBuilder(), (j - ((long) 500000)) / ((long) 1000000), " ms");
        } else if (j <= 0) {
            str = h.p(new StringBuilder(), (j - ((long) HttpStatus.HTTP_INTERNAL_SERVER_ERROR)) / ((long) CloseCodes.NORMAL_CLOSURE), " µs");
        } else if (j < 999500) {
            str = h.p(new StringBuilder(), (j + ((long) HttpStatus.HTTP_INTERNAL_SERVER_ERROR)) / ((long) CloseCodes.NORMAL_CLOSURE), " µs");
        } else if (j < 999500000) {
            str = h.p(new StringBuilder(), (j + ((long) 500000)) / ((long) 1000000), " ms");
        } else {
            str = h.p(new StringBuilder(), (j + ((long) 500000000)) / ((long) 1000000000), " s ");
        }
        return String.format("%6s", Arrays.copyOf(new Object[]{str}, 1));
    }

    public static String h(KeyEvent.Callback callback) {
        if (callback == null) {
            return null;
        }
        String canonicalName = callback.getClass().getCanonicalName();
        if (canonicalName != null) {
            return canonicalName;
        }
        return callback.getClass().getSimpleName();
    }

    public static void j(Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static boolean k() {
        if (Build.VERSION.SDK_INT >= 29) {
            return a.c();
        }
        Class<Trace> cls = Trace.class;
        try {
            if (f443b == null) {
                f442a = cls.getField("TRACE_TAG_APP").getLong((Object) null);
                f443b = cls.getMethod("isTagEnabled", new Class[]{Long.TYPE});
            }
            return ((Boolean) f443b.invoke((Object) null, new Object[]{Long.valueOf(f442a)})).booleanValue();
        } catch (Exception e9) {
            j(e9);
            return false;
        }
    }

    public static boolean l(byte b9) {
        if (b9 > -65) {
            return true;
        }
        return false;
    }

    public static boolean m() {
        return h.f447b;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: J4.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: J4.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: J4.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v5, resolved type: J4.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r17v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v18, resolved type: J4.d} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0193  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0075 A[SYNTHETIC, Splitter:B:32:0x0075] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a1  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00b2  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00de  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00f1  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00fd  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0111  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0120  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0129  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x012c  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0145 A[SYNTHETIC, Splitter:B:85:0x0145] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x015b A[SYNTHETIC, Splitter:B:90:0x015b] */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x016d A[SYNTHETIC, Splitter:B:95:0x016d] */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0174  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void n(android.content.Intent r22) {
        /*
            r0 = r22
            r1 = 4
            boolean r2 = u(r22)
            if (r2 == 0) goto L_0x0012
            java.lang.String r2 = "_nr"
            android.os.Bundle r3 = r22.getExtras()
            o(r2, r3)
        L_0x0012:
            r2 = 0
            if (r0 == 0) goto L_0x0027
            java.lang.String r3 = "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT"
            java.lang.String r4 = r22.getAction()
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0022
            goto L_0x0027
        L_0x0022:
            boolean r3 = e()
            goto L_0x0028
        L_0x0027:
            r3 = 0
        L_0x0028:
            if (r3 == 0) goto L_0x01e2
            B4.b r3 = com.google.firebase.messaging.FirebaseMessaging.f14326l
            java.lang.Object r3 = r3.get()
            m2.f r3 = (m2.f) r3
            if (r3 != 0) goto L_0x0036
            goto L_0x01e2
        L_0x0036:
            r4 = 0
            if (r0 != 0) goto L_0x003b
            goto L_0x019b
        L_0x003b:
            android.os.Bundle r5 = r22.getExtras()
            if (r5 != 0) goto L_0x0043
            android.os.Bundle r5 = android.os.Bundle.EMPTY
        L_0x0043:
            java.lang.String r6 = "google.ttl"
            java.lang.Object r6 = r5.get(r6)
            boolean r7 = r6 instanceof java.lang.Integer
            if (r7 == 0) goto L_0x0056
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
        L_0x0053:
            r16 = r6
            goto L_0x0067
        L_0x0056:
            boolean r7 = r6 instanceof java.lang.String
            if (r7 == 0) goto L_0x0065
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ NumberFormatException -> 0x0062 }
            int r6 = java.lang.Integer.parseInt(r7)     // Catch:{ NumberFormatException -> 0x0062 }
            goto L_0x0053
        L_0x0062:
            java.util.Objects.toString(r6)
        L_0x0065:
            r16 = 0
        L_0x0067:
            java.lang.String r6 = "google.to"
            java.lang.String r6 = r5.getString(r6)
            boolean r7 = android.text.TextUtils.isEmpty(r6)
            if (r7 != 0) goto L_0x0075
        L_0x0073:
            r11 = r6
            goto L_0x008e
        L_0x0075:
            V3.g r6 = V3.g.c()     // Catch:{ ExecutionException -> 0x01db, InterruptedException -> 0x01d9 }
            java.lang.Object r7 = C4.d.f567m     // Catch:{ ExecutionException -> 0x01db, InterruptedException -> 0x01d9 }
            java.lang.Class<C4.e> r7 = C4.e.class
            java.lang.Object r6 = r6.b(r7)     // Catch:{ ExecutionException -> 0x01db, InterruptedException -> 0x01d9 }
            C4.d r6 = (C4.d) r6     // Catch:{ ExecutionException -> 0x01db, InterruptedException -> 0x01d9 }
            f3.p r6 = r6.d()     // Catch:{ ExecutionException -> 0x01db, InterruptedException -> 0x01d9 }
            java.lang.Object r6 = a.C0252a.e(r6)     // Catch:{ ExecutionException -> 0x01db, InterruptedException -> 0x01d9 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ ExecutionException -> 0x01db, InterruptedException -> 0x01d9 }
            goto L_0x0073
        L_0x008e:
            V3.g r6 = V3.g.c()
            r6.a()
            android.content.Context r6 = r6.f5977a
            java.lang.String r13 = r6.getPackageName()
            boolean r6 = K4.c.G(r5)
            if (r6 == 0) goto L_0x00a5
            J4.b r6 = J4.b.DISPLAY_NOTIFICATION
        L_0x00a3:
            r12 = r6
            goto L_0x00a8
        L_0x00a5:
            J4.b r6 = J4.b.DATA_MESSAGE
            goto L_0x00a3
        L_0x00a8:
            java.lang.String r6 = "google.delivered_priority"
            java.lang.String r6 = r5.getString(r6)
            r7 = 2
            r8 = 1
            if (r6 != 0) goto L_0x00c8
            java.lang.String r6 = "google.priority_reduced"
            java.lang.String r6 = r5.getString(r6)
            java.lang.String r9 = "1"
            boolean r6 = r9.equals(r6)
            if (r6 == 0) goto L_0x00c2
        L_0x00c0:
            r6 = 2
            goto L_0x00dc
        L_0x00c2:
            java.lang.String r6 = "google.priority"
            java.lang.String r6 = r5.getString(r6)
        L_0x00c8:
            java.lang.String r9 = "high"
            boolean r9 = r9.equals(r6)
            if (r9 == 0) goto L_0x00d2
            r6 = 1
            goto L_0x00dc
        L_0x00d2:
            java.lang.String r9 = "normal"
            boolean r6 = r9.equals(r6)
            if (r6 == 0) goto L_0x00db
            goto L_0x00c0
        L_0x00db:
            r6 = 0
        L_0x00dc:
            if (r6 != r7) goto L_0x00e1
            r2 = 5
            r15 = 5
            goto L_0x00e9
        L_0x00e1:
            if (r6 != r8) goto L_0x00e8
            r2 = 10
            r15 = 10
            goto L_0x00e9
        L_0x00e8:
            r15 = 0
        L_0x00e9:
            java.lang.String r2 = "google.message_id"
            java.lang.String r2 = r5.getString(r2)
            if (r2 != 0) goto L_0x00f7
            java.lang.String r2 = "message_id"
            java.lang.String r2 = r5.getString(r2)
        L_0x00f7:
            java.lang.String r6 = ""
            if (r2 == 0) goto L_0x00fd
            r10 = r2
            goto L_0x00fe
        L_0x00fd:
            r10 = r6
        L_0x00fe:
            java.lang.String r2 = "from"
            java.lang.String r2 = r5.getString(r2)
            if (r2 == 0) goto L_0x010f
            java.lang.String r9 = "/topics/"
            boolean r9 = r2.startsWith(r9)
            if (r9 == 0) goto L_0x010f
            r4 = r2
        L_0x010f:
            if (r4 == 0) goto L_0x0114
            r17 = r4
            goto L_0x0116
        L_0x0114:
            r17 = r6
        L_0x0116:
            java.lang.String r2 = "collapse_key"
            java.lang.String r2 = r5.getString(r2)
            if (r2 == 0) goto L_0x0120
            r14 = r2
            goto L_0x0121
        L_0x0120:
            r14 = r6
        L_0x0121:
            java.lang.String r2 = "google.c.a.m_l"
            java.lang.String r2 = r5.getString(r2)
            if (r2 == 0) goto L_0x012c
            r18 = r2
            goto L_0x012e
        L_0x012c:
            r18 = r6
        L_0x012e:
            java.lang.String r2 = "google.c.a.c_l"
            java.lang.String r2 = r5.getString(r2)
            if (r2 == 0) goto L_0x0139
            r19 = r2
            goto L_0x013b
        L_0x0139:
            r19 = r6
        L_0x013b:
            java.lang.String r2 = "google.c.sender.id"
            boolean r4 = r5.containsKey(r2)
            r20 = 0
            if (r4 == 0) goto L_0x014e
            java.lang.String r2 = r5.getString(r2)     // Catch:{ NumberFormatException -> 0x014e }
            long r4 = java.lang.Long.parseLong(r2)     // Catch:{ NumberFormatException -> 0x014e }
            goto L_0x018d
        L_0x014e:
            V3.g r2 = V3.g.c()
            r2.a()
            V3.i r4 = r2.f5979c
            java.lang.String r5 = r4.f5995e
            if (r5 == 0) goto L_0x0160
            long r4 = java.lang.Long.parseLong(r5)     // Catch:{ NumberFormatException -> 0x0160 }
            goto L_0x018d
        L_0x0160:
            r2.a()
            java.lang.String r2 = r4.f5992b
            java.lang.String r4 = "1:"
            boolean r4 = r2.startsWith(r4)
            if (r4 != 0) goto L_0x0174
            long r4 = java.lang.Long.parseLong(r2)     // Catch:{ NumberFormatException -> 0x0172 }
            goto L_0x018d
        L_0x0172:
            goto L_0x017d
        L_0x0174:
            java.lang.String r4 = ":"
            java.lang.String[] r2 = r2.split(r4)
            int r4 = r2.length
            if (r4 >= r7) goto L_0x0180
        L_0x017d:
            r4 = r20
            goto L_0x018d
        L_0x0180:
            r2 = r2[r8]
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L_0x0189
            goto L_0x017d
        L_0x0189:
            long r4 = java.lang.Long.parseLong(r2)     // Catch:{ NumberFormatException -> 0x0172 }
        L_0x018d:
            int r2 = (r4 > r20 ? 1 : (r4 == r20 ? 0 : -1))
            if (r2 <= 0) goto L_0x0193
            r8 = r4
            goto L_0x0195
        L_0x0193:
            r8 = r20
        L_0x0195:
            J4.d r4 = new J4.d
            r7 = r4
            r7.<init>(r8, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
        L_0x019b:
            if (r4 != 0) goto L_0x019e
            goto L_0x01e2
        L_0x019e:
            java.lang.String r2 = "google.product_id"
            r5 = 111881503(0x6ab2d1f, float:6.438935E-35)
            int r0 = r0.getIntExtra(r2, r5)     // Catch:{ RuntimeException -> 0x01e2 }
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch:{ RuntimeException -> 0x01e2 }
            m2.b r2 = new m2.b     // Catch:{ RuntimeException -> 0x01e2 }
            r2.<init>(r0)     // Catch:{ RuntimeException -> 0x01e2 }
            java.lang.String r0 = "FCM_CLIENT_EVENT_LOGGING"
            java.lang.String r5 = "proto"
            m2.c r6 = new m2.c     // Catch:{ RuntimeException -> 0x01e2 }
            r6.<init>(r5)     // Catch:{ RuntimeException -> 0x01e2 }
            C4.g r5 = new C4.g     // Catch:{ RuntimeException -> 0x01e2 }
            r5.<init>(r1)     // Catch:{ RuntimeException -> 0x01e2 }
            p2.o r3 = (p2.o) r3     // Catch:{ RuntimeException -> 0x01e2 }
            D8.a r0 = r3.a(r0, r6, r5)     // Catch:{ RuntimeException -> 0x01e2 }
            J4.e r3 = new J4.e     // Catch:{ RuntimeException -> 0x01e2 }
            r3.<init>(r4)     // Catch:{ RuntimeException -> 0x01e2 }
            m2.a r4 = new m2.a     // Catch:{ RuntimeException -> 0x01e2 }
            m2.d r5 = m2.C1409d.f20550a     // Catch:{ RuntimeException -> 0x01e2 }
            r4.<init>(r3, r5, r2)     // Catch:{ RuntimeException -> 0x01e2 }
            l4.a r2 = new l4.a     // Catch:{ RuntimeException -> 0x01e2 }
            r2.<init>(r1)     // Catch:{ RuntimeException -> 0x01e2 }
            r0.v(r4, r2)     // Catch:{ RuntimeException -> 0x01e2 }
            goto L_0x01e2
        L_0x01d9:
            r0 = move-exception
            goto L_0x01dc
        L_0x01db:
            r0 = move-exception
        L_0x01dc:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L_0x01e2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B8.g.n(android.content.Intent):void");
    }

    public static void o(String str, Bundle bundle) {
        String str2;
        try {
            V3.g.c();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString("from");
            String str3 = null;
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException unused) {
                }
            }
            if (bundle.containsKey("google.c.a.udt")) {
                str3 = bundle.getString("google.c.a.udt");
            }
            if (str3 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(str3));
                } catch (NumberFormatException unused2) {
                }
            }
            if (c.G(bundle)) {
                str2 = "display";
            } else {
                str2 = "data";
            }
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                bundle2.toString();
            }
            X3.a aVar = (X3.a) V3.g.c().b(X3.a.class);
            if (aVar != null) {
                ((b) aVar).a("fcm", str, bundle2);
            }
        } catch (IllegalStateException unused3) {
        }
    }

    public static s p(R0.a aVar, String str) {
        Throwable th;
        Map map;
        Throwable th2;
        Throwable th3;
        j jVar;
        boolean z9;
        boolean z10;
        String str2;
        R0.a aVar2 = aVar;
        String str3 = str;
        k.f(aVar2, "connection");
        R0.c C2 = aVar2.C("PRAGMA table_info(`" + str3 + "`)");
        try {
            long j = 0;
            if (!C2.e0()) {
                map = t.f2837a;
                i.i(C2, (Throwable) null);
            } else {
                int b9 = C1806a.b(C2, "name");
                int b10 = C1806a.b(C2, "type");
                int b11 = C1806a.b(C2, "notnull");
                int b12 = C1806a.b(C2, "pk");
                int b13 = C1806a.b(C2, "dflt_value");
                J7.g gVar = new J7.g();
                while (true) {
                    String m4 = C2.m(b9);
                    String m9 = C2.m(b10);
                    if (C2.getLong(b11) != j) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    int i6 = (int) C2.getLong(b12);
                    if (C2.isNull(b13)) {
                        str2 = null;
                    } else {
                        str2 = C2.m(b13);
                    }
                    gVar.put(m4, new p(m4, m9, z10, i6, str2, 2));
                    if (!C2.e0()) {
                        break;
                    }
                    j = 0;
                }
                map = gVar.b();
                i.i(C2, (Throwable) null);
            }
            R0.c C9 = aVar2.C("PRAGMA foreign_key_list(`" + str3 + "`)");
            try {
                int b14 = C1806a.b(C9, "id");
                int b15 = C1806a.b(C9, "seq");
                int b16 = C1806a.b(C9, "table");
                int b17 = C1806a.b(C9, "on_delete");
                int b18 = C1806a.b(C9, "on_update");
                List a3 = o.a(C9);
                C9.reset();
                j jVar2 = new j();
                while (C9.e0()) {
                    if (C9.getLong(b15) == 0) {
                        int i9 = (int) C9.getLong(b14);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i10 = b14;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object next : a3) {
                            int i11 = b15;
                            List list = a3;
                            if (((n) next).f4435a == i9) {
                                arrayList3.add(next);
                            }
                            b15 = i11;
                            a3 = list;
                        }
                        int i12 = b15;
                        List list2 = a3;
                        Iterator it = arrayList3.iterator();
                        while (it.hasNext()) {
                            n nVar = (n) it.next();
                            arrayList.add(nVar.f4437c);
                            arrayList2.add(nVar.f4438d);
                        }
                        jVar2.add(new q(C9.m(b16), C9.m(b17), C9.m(b18), arrayList, arrayList2));
                        b14 = i10;
                        b15 = i12;
                        a3 = list2;
                    }
                }
                j f9 = i.f(jVar2);
                i.i(C9, (Throwable) null);
                R0.c C10 = aVar2.C("PRAGMA index_list(`" + str3 + "`)");
                try {
                    int b19 = C1806a.b(C10, "name");
                    int b20 = C1806a.b(C10, "origin");
                    int b21 = C1806a.b(C10, "unique");
                    if (b19 != -1 && b20 != -1 && b21 != -1) {
                        j jVar3 = new j();
                        while (true) {
                            if (!C10.e0()) {
                                j f10 = i.f(jVar3);
                                i.i(C10, (Throwable) null);
                                jVar = f10;
                                break;
                            } else if ("c".equals(C10.m(b20))) {
                                String m10 = C10.m(b19);
                                if (C10.getLong(b21) == 1) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                r b22 = o.b(aVar2, m10, z9);
                                if (b22 == null) {
                                    i.i(C10, (Throwable) null);
                                    jVar = null;
                                    break;
                                }
                                jVar3.add(b22);
                            }
                        }
                    } else {
                        i.i(C10, (Throwable) null);
                        jVar = null;
                    }
                    return new s(str3, map, f9, jVar);
                } catch (Throwable th4) {
                    Throwable th5 = th4;
                    i.i(C10, th3);
                    throw th5;
                }
            } catch (Throwable th6) {
                Throwable th7 = th6;
                i.i(C9, th2);
                throw th7;
            }
        } catch (Throwable th8) {
            Throwable th9 = th8;
            i.i(C2, th);
            throw th9;
        }
    }

    public static void q(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() != null && colorStateList != null && colorStateList.isStateful()) {
            int[] drawableState = textInputLayout.getDrawableState();
            int[] drawableState2 = checkableImageButton.getDrawableState();
            int length = drawableState.length;
            int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
            System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
            int colorForState = colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor());
            Drawable mutate = d.H(drawable).mutate();
            mutate.setTintList(ColorStateList.valueOf(colorForState));
            checkableImageButton.setImageDrawable(mutate);
        }
    }

    public static void s(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean z9;
        boolean E9 = ViewCompat.E(checkableImageButton);
        boolean z10 = false;
        int i6 = 1;
        if (onLongClickListener != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (E9 || z9) {
            z10 = true;
        }
        checkableImageButton.setFocusable(z10);
        checkableImageButton.setClickable(E9);
        checkableImageButton.setPressable(E9);
        checkableImageButton.setLongClickable(z9);
        if (!z10) {
            i6 = 2;
        }
        ViewCompat.j0(checkableImageButton, i6);
    }

    public static void t(TextView textView, CharSequence charSequence) {
        boolean z9;
        CharSequence text = textView.getText();
        if (charSequence == text) {
            return;
        }
        if (charSequence != null || text.length() != 0) {
            if (!(charSequence instanceof Spanned)) {
                boolean z10 = true;
                int i6 = 0;
                if (charSequence == null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (text != null) {
                    z10 = false;
                }
                if (z9 == z10) {
                    if (charSequence != null) {
                        int length = charSequence.length();
                        if (length == text.length()) {
                            while (i6 < length) {
                                if (charSequence.charAt(i6) == text.charAt(i6)) {
                                    i6++;
                                }
                            }
                            return;
                        }
                    } else {
                        return;
                    }
                }
            } else if (charSequence.equals(text)) {
                return;
            }
            textView.setText(charSequence);
        }
    }

    public static boolean u(Intent intent) {
        Bundle extras;
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }

    public static final S0.b x(int i6) {
        if (i6 != 0) {
            if (i6 == 90) {
                return C1616a.f22369c;
            }
            if (i6 == 180) {
                return q7.c.f22373d;
            }
            if (i6 == 270) {
                return C1616a.f22370d;
            }
            if (i6 != 360) {
                throw new IllegalArgumentException(A1.c.g(i6, "Cannot convert ", " to absolute Orientation."));
            }
        }
        return q7.c.f22372c;
    }

    public static String y(String str) {
        if (str.length() <= 127) {
            return str;
        }
        return str.substring(0, 127);
    }

    public static final void z(FileOutputStream fileOutputStream, String str, Charset charset) {
        boolean z9;
        k.f(charset, "charset");
        if (str.length() < 16384) {
            byte[] bytes = str.getBytes(charset);
            k.e(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            return;
        }
        CharsetEncoder newEncoder = charset.newEncoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        CharsetEncoder onUnmappableCharacter = newEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        CharBuffer allocate = CharBuffer.allocate(8192);
        k.c(onUnmappableCharacter);
        ByteBuffer allocate2 = ByteBuffer.allocate(8192 * ((int) ((float) Math.ceil((double) onUnmappableCharacter.maxBytesPerChar()))));
        k.e(allocate2, "allocate(...)");
        int i6 = 0;
        int i9 = 0;
        while (i6 < str.length()) {
            int min = Math.min(8192 - i9, str.length() - i6);
            int i10 = i6 + min;
            char[] array = allocate.array();
            k.e(array, "array(...)");
            str.getChars(i6, i10, array, i9);
            allocate.limit(min + i9);
            i9 = 1;
            if (i10 == str.length()) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (onUnmappableCharacter.encode(allocate, allocate2, z9).isUnderflow()) {
                fileOutputStream.write(allocate2.array(), 0, allocate2.position());
                if (allocate.position() != allocate.limit()) {
                    allocate.put(0, allocate.get());
                } else {
                    i9 = 0;
                }
                allocate.clear();
                allocate2.clear();
                i6 = i10;
            } else {
                throw new IllegalStateException("Check failed.");
            }
        }
    }

    public boolean c() {
        return false;
    }

    public abstract void i(C1.b bVar, float f9, float f10);

    public abstract void v();

    public abstract void w();

    public void r() {
    }
}
