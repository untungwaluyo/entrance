package w;

import H1.j;
import I4.C0090d;
import K1.a;
import K5.h;
import N1.A;
import N1.C;
import N1.C0144a;
import N1.C0146c;
import N1.C0148e;
import N1.g;
import N1.y;
import Q1.C0149a;
import Q1.C0150b;
import Q1.C0151c;
import Q1.C0154f;
import Q1.C0155g;
import Q1.D;
import Q1.H;
import Q1.r;
import V1.d;
import V7.l;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.support.v4.media.session.i;
import android.widget.EditText;
import androidx.datastore.preferences.protobuf.C0283g;
import com.bumptech.glide.e;
import com.bumptech.glide.f;
import com.bumptech.glide.integration.okhttp3.OkHttpGlideModule;
import d4.C0846b;
import io.sentry.util.k;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.UUID;
import p.D0;
import q0.b;
import q0.c;
import y1.C1867d;
import y1.C1868e;

/* renamed from: w.a  reason: case insensitive filesystem */
public abstract class C1807a {
    public static void a(StringBuilder sb, Object obj, l lVar) {
        boolean z9;
        if (lVar != null) {
            sb.append((CharSequence) lVar.invoke(obj));
            return;
        }
        if (obj == null) {
            z9 = true;
        } else {
            z9 = obj instanceof CharSequence;
        }
        if (z9) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append(obj.toString());
        }
    }

    public static final void b(int i6, StringBuilder sb) {
        for (int i9 = 0; i9 < i6; i9++) {
            sb.append("?");
            if (i9 < i6 - 1) {
                sb.append(",");
            }
        }
    }

    public static String c(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i6 = 0; i6 < bArr.length; i6++) {
            sb.append(String.format("%02x", new Object[]{Byte.valueOf(bArr[i6])}));
        }
        return sb.toString();
    }

    public static final void d(Closeable closeable, Throwable th) {
        if (closeable == null) {
            return;
        }
        if (th == null) {
            closeable.close();
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th2) {
            i.a(th, th2);
        }
    }

    public static void e(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e9) {
                throw e9;
            } catch (Exception unused) {
            }
        }
    }

    public static byte[] f(ArrayDeque arrayDeque, int i6) {
        if (arrayDeque.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) arrayDeque.remove();
        if (bArr.length == i6) {
            return bArr;
        }
        int length = i6 - bArr.length;
        byte[] copyOf = Arrays.copyOf(bArr, i6);
        while (length > 0) {
            byte[] bArr2 = (byte[]) arrayDeque.remove();
            int min = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, copyOf, i6 - length, min);
            length -= min;
        }
        return copyOf;
    }

    public static long[] g(Serializable serializable) {
        if (serializable instanceof int[]) {
            int[] iArr = (int[]) serializable;
            long[] jArr = new long[iArr.length];
            for (int i6 = 0; i6 < iArr.length; i6++) {
                jArr[i6] = (long) iArr[i6];
            }
            return jArr;
        } else if (serializable instanceof long[]) {
            return (long[]) serializable;
        } else {
            return null;
        }
    }

    public static void h(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    public static void i(b bVar, c cVar, int i6) {
        byte[] bArr = new byte[8192];
        while (i6 > 0) {
            int min = Math.min(i6, 8192);
            int read = bVar.read(bArr, 0, min);
            if (read == min) {
                i6 -= read;
                cVar.write(bArr, 0, read);
            } else {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v8, types: [java.lang.Object, N1.s] */
    /* JADX WARNING: type inference failed for: r6v12, types: [java.lang.Object, H1.d] */
    public static com.bumptech.glide.i j(com.bumptech.glide.b bVar, ArrayList arrayList) {
        j jVar;
        j jVar2;
        Resources resources;
        int i6;
        String str;
        com.bumptech.glide.b bVar2 = bVar;
        a aVar = bVar2.f9217a;
        e eVar = bVar2.f9219c;
        Context applicationContext = eVar.getApplicationContext();
        f fVar = eVar.f9240h;
        com.bumptech.glide.i iVar = new com.bumptech.glide.i();
        Object obj = new Object();
        V1.c cVar = iVar.f9254g;
        synchronized (cVar) {
            cVar.f5900a.add(obj);
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 27) {
            iVar.i(new Object());
        }
        Resources resources2 = applicationContext.getResources();
        ArrayList f9 = iVar.f();
        K1.f fVar2 = bVar2.f9220d;
        U1.a aVar2 = new U1.a(applicationContext, f9, aVar, fVar2);
        H h5 = new H(aVar, new C0846b(11));
        r rVar = new r(iVar.f(), resources2.getDisplayMetrics(), aVar, fVar2);
        if (i9 < 28 || !fVar.f9242a.containsKey(com.bumptech.glide.c.class)) {
            jVar = new C0154f(rVar, 0);
            jVar2 = new C0149a(rVar, fVar2, 2);
        } else {
            jVar2 = new C0155g(1);
            jVar = new C0155g(0);
        }
        Class<ByteBuffer> cls = ByteBuffer.class;
        Class<Drawable> cls2 = Drawable.class;
        U1.a aVar3 = aVar2;
        Class<InputStream> cls3 = InputStream.class;
        if (i9 >= 28) {
            i6 = i9;
            resources = resources2;
            iVar.d("Animation", cls3, cls2, new S1.a(new h((Object) f9, (Object) fVar2, 24), 1));
            iVar.d("Animation", cls, cls2, new S1.a(new h((Object) f9, (Object) fVar2, 24), 0));
        } else {
            i6 = i9;
            resources = resources2;
        }
        S1.c cVar2 = new S1.c(applicationContext);
        C0150b bVar3 = new C0150b(fVar2);
        S1.c cVar3 = cVar2;
        Class<Drawable> cls4 = cls2;
        B1.j jVar3 = new B1.j(3, false);
        d dVar = new d(1);
        ContentResolver contentResolver = applicationContext.getContentResolver();
        d dVar2 = dVar;
        B1.j jVar4 = jVar3;
        iVar.a(cls, new C0146c(2));
        iVar.a(cls3, new C1868e(fVar2, 11));
        Class<Bitmap> cls5 = Bitmap.class;
        iVar.d("Bitmap", cls, cls5, jVar);
        iVar.d("Bitmap", cls3, cls5, jVar2);
        ContentResolver contentResolver2 = contentResolver;
        Context context = applicationContext;
        String str2 = Build.FINGERPRINT;
        boolean equals = "robolectric".equals(str2);
        String str3 = str2;
        Class<ParcelFileDescriptor> cls6 = ParcelFileDescriptor.class;
        if (!equals) {
            str = "Animation";
            iVar.d("Bitmap", cls6, cls5, new C0154f(rVar, 1));
        } else {
            str = "Animation";
        }
        Class<AssetFileDescriptor> cls7 = AssetFileDescriptor.class;
        iVar.d("Bitmap", cls7, cls5, new H(aVar, new io.sentry.hints.i(10)));
        iVar.d("Bitmap", cls6, cls5, h5);
        A a3 = A.f4189b;
        iVar.c(cls5, cls5, a3);
        Class<AssetFileDescriptor> cls8 = cls7;
        iVar.d("Bitmap", cls5, cls5, new D(0));
        iVar.b(cls5, bVar3);
        Resources resources3 = resources;
        Class<BitmapDrawable> cls9 = BitmapDrawable.class;
        iVar.d("BitmapDrawable", cls, cls9, new C0149a(resources3, jVar));
        iVar.d("BitmapDrawable", cls3, cls9, new C0149a(resources3, jVar2));
        iVar.d("BitmapDrawable", cls6, cls9, new C0149a(resources3, h5));
        iVar.b(cls9, new h((Object) aVar, (Object) bVar3, 17));
        U1.a aVar4 = aVar3;
        U1.i iVar2 = new U1.i(f9, aVar4, fVar2);
        Class<U1.c> cls10 = U1.c.class;
        String str4 = str;
        iVar.d(str4, cls3, cls10, iVar2);
        iVar.d(str4, cls, cls10, aVar4);
        iVar.b(cls10, new io.sentry.hints.i(13));
        Class<F1.d> cls11 = F1.d.class;
        iVar.c(cls11, cls11, a3);
        iVar.d("Bitmap", cls11, cls5, new C0151c(aVar));
        Class<Uri> cls12 = Uri.class;
        S1.c cVar4 = cVar3;
        Class<Drawable> cls13 = cls4;
        iVar.d("legacy_append", cls12, cls13, cVar4);
        Class<U1.c> cls14 = cls10;
        iVar.d("legacy_append", cls12, cls5, new C0149a(cVar4, aVar, 1));
        iVar.j(new R1.a(0));
        Class<File> cls15 = File.class;
        iVar.c(cls15, cls, new A(3));
        a aVar5 = aVar;
        iVar.c(cls15, cls3, new g(new C0146c(5)));
        iVar.d("legacy_append", cls15, cls15, new D(2));
        iVar.c(cls15, cls6, new g(new C0146c(4)));
        iVar.c(cls15, cls15, a3);
        iVar.j(new com.bumptech.glide.load.data.l(fVar2));
        if (!"robolectric".equals(str3)) {
            iVar.j(new R1.a(2));
        }
        Context context2 = context;
        C0148e eVar2 = new C0148e(context2, 2);
        C0148e eVar3 = new C0148e(context2, 0);
        Class<BitmapDrawable> cls16 = cls9;
        C0148e eVar4 = new C0148e(context2, 1);
        Class cls17 = Integer.TYPE;
        iVar.c(cls17, cls3, eVar2);
        Class<Bitmap> cls18 = cls5;
        Class<Integer> cls19 = Integer.class;
        iVar.c(cls19, cls3, eVar2);
        Class<AssetFileDescriptor> cls20 = cls8;
        iVar.c(cls17, cls20, eVar3);
        iVar.c(cls19, cls20, eVar3);
        iVar.c(cls17, cls13, eVar4);
        iVar.c(cls19, cls13, eVar4);
        iVar.c(cls12, cls3, new C0148e(context2, 5));
        iVar.c(cls12, cls20, new C0148e(context2, 4));
        y yVar = new y(resources3, 2);
        String str5 = "legacy_append";
        y yVar2 = new y(resources3, 0);
        Class<Drawable> cls21 = cls13;
        y yVar3 = new y(resources3, 1);
        iVar.c(cls19, cls12, yVar);
        iVar.c(cls17, cls12, yVar);
        iVar.c(cls19, cls20, yVar2);
        iVar.c(cls17, cls20, yVar2);
        iVar.c(cls19, cls3, yVar3);
        iVar.c(cls17, cls3, yVar3);
        Class<String> cls22 = String.class;
        iVar.c(cls22, cls3, new G1.b(1));
        iVar.c(cls12, cls3, new G1.b(1));
        iVar.c(cls22, cls3, new A(6));
        iVar.c(cls22, cls6, new A(5));
        iVar.c(cls22, cls20, new A(4));
        iVar.c(cls12, cls3, new C0144a(context2.getAssets(), 1));
        iVar.c(cls12, cls20, new C0144a(context2.getAssets(), 0));
        iVar.c(cls12, cls3, new C0148e(context2, 6));
        iVar.c(cls12, cls3, new C0148e(context2, 7));
        int i10 = i6;
        if (i10 >= 29) {
            iVar.c(cls12, cls3, new O1.b(context2, cls3));
            iVar.c(cls12, cls6, new O1.b(context2, cls6));
        }
        ContentResolver contentResolver3 = contentResolver2;
        iVar.c(cls12, cls3, new C(contentResolver3, 2));
        iVar.c(cls12, cls6, new C(contentResolver3, 1));
        iVar.c(cls12, cls20, new C(contentResolver3, 0));
        iVar.c(cls12, cls3, new A(7));
        iVar.c(URL.class, cls3, new Object());
        iVar.c(cls12, cls15, new C0148e(context2, 3));
        iVar.c(N1.h.class, cls3, new G1.b(2));
        Class<byte[]> cls23 = byte[].class;
        iVar.c(cls23, cls, new A(1));
        iVar.c(cls23, cls3, new A(2));
        iVar.c(cls12, cls12, a3);
        Class<Drawable> cls24 = cls21;
        iVar.c(cls24, cls24, a3);
        iVar.d(str5, cls24, cls24, new D(1));
        Class<BitmapDrawable> cls25 = cls16;
        Class<Bitmap> cls26 = cls18;
        iVar.k(cls26, cls25, new C1867d(resources3, 15));
        B1.j jVar5 = jVar4;
        iVar.k(cls26, cls23, jVar5);
        a aVar6 = aVar5;
        d dVar3 = dVar2;
        iVar.k(cls24, cls23, new C.c(aVar6, jVar5, dVar3, 16));
        iVar.k(cls14, cls23, dVar3);
        if (i10 >= 23) {
            H h9 = new H(aVar6, new z4.d(10));
            iVar.d("legacy_append", ByteBuffer.class, cls26, h9);
            iVar.d("legacy_append", ByteBuffer.class, cls25, new C0149a(resources3, h9));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            OkHttpGlideModule okHttpGlideModule = (OkHttpGlideModule) it.next();
            try {
                okHttpGlideModule.a(iVar);
            } catch (AbstractMethodError e9) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: ".concat(okHttpGlideModule.getClass().getName()), e9);
            }
        }
        return iVar;
    }

    public static void k(Serializable serializable) {
        o();
        String.valueOf(serializable);
        o();
        String.valueOf(serializable);
    }

    public static String l(C0283g gVar) {
        StringBuilder sb = new StringBuilder(gVar.size());
        for (int i6 = 0; i6 < gVar.size(); i6++) {
            byte a3 = gVar.a(i6);
            if (a3 == 34) {
                sb.append("\\\"");
            } else if (a3 == 39) {
                sb.append("\\'");
            } else if (a3 != 92) {
                switch (a3) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (a3 >= 32 && a3 <= 126) {
                            sb.append((char) a3);
                            break;
                        } else {
                            sb.append('\\');
                            sb.append((char) (((a3 >>> 6) & 3) + 48));
                            sb.append((char) (((a3 >>> 3) & 7) + 48));
                            sb.append((char) ((a3 & 7) + 48));
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static String m() {
        byte[] bArr = new byte[16];
        io.sentry.util.h.a().b(bArr);
        byte b9 = (byte) (bArr[6] & 15);
        bArr[6] = b9;
        bArr[6] = (byte) (b9 | 64);
        byte b10 = (byte) (bArr[8] & 63);
        bArr[8] = b10;
        bArr[8] = (byte) (b10 | Byte.MIN_VALUE);
        long j = 0;
        long j5 = 0;
        for (int i6 = 0; i6 < 8; i6++) {
            j5 = (j5 << 8) | ((long) (bArr[i6] & 255));
        }
        for (int i9 = 8; i9 < 16; i9++) {
            j = (j << 8) | ((long) (bArr[i9] & 255));
        }
        UUID uuid = new UUID(j5, j);
        char[] cArr = k.f19471a;
        long mostSignificantBits = uuid.getMostSignificantBits();
        long leastSignificantBits = uuid.getLeastSignificantBits();
        char[] cArr2 = new char[32];
        k.a(cArr2, mostSignificantBits);
        char[] cArr3 = k.f19471a;
        cArr2[16] = cArr3[(int) ((-1152921504606846976L & leastSignificantBits) >>> 60)];
        cArr2[17] = cArr3[(int) ((1080863910568919040L & leastSignificantBits) >>> 56)];
        cArr2[18] = cArr3[(int) ((67553994410557440L & leastSignificantBits) >>> 52)];
        cArr2[19] = cArr3[(int) ((4222124650659840L & leastSignificantBits) >>> 48)];
        cArr2[20] = cArr3[(int) ((263882790666240L & leastSignificantBits) >>> 44)];
        cArr2[21] = cArr3[(int) ((16492674416640L & leastSignificantBits) >>> 40)];
        cArr2[22] = cArr3[(int) ((1030792151040L & leastSignificantBits) >>> 36)];
        cArr2[23] = cArr3[(int) ((64424509440L & leastSignificantBits) >>> 32)];
        cArr2[24] = cArr3[(int) ((4026531840L & leastSignificantBits) >>> 28)];
        cArr2[25] = cArr3[(int) ((251658240 & leastSignificantBits) >>> 24)];
        cArr2[26] = cArr3[(int) ((15728640 & leastSignificantBits) >>> 20)];
        cArr2[27] = cArr3[(int) ((983040 & leastSignificantBits) >>> 16)];
        cArr2[28] = cArr3[(int) ((61440 & leastSignificantBits) >>> 12)];
        cArr2[29] = cArr3[(int) ((3840 & leastSignificantBits) >>> 8)];
        cArr2[30] = cArr3[(int) ((240 & leastSignificantBits) >>> 4)];
        cArr2[31] = cArr3[(int) (15 & leastSignificantBits)];
        return new String(cArr2);
    }

    public static Drawable n(Context context, int i6) {
        return D0.d().f(context, i6);
    }

    public static void o() {
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        stackTrace[2].getMethodName();
        String className = stackTrace[2].getClassName();
        stackTrace[2].getLineNumber();
        className.substring(className.lastIndexOf(46) + 1);
    }

    public static boolean p(EditText editText) {
        if (editText.getInputType() != 0) {
            return true;
        }
        return false;
    }

    public static byte[] q(C0090d dVar) {
        int i6;
        ArrayDeque arrayDeque = new ArrayDeque(20);
        int min = Math.min(8192, Math.max(128, Integer.highestOneBit(0) * 2));
        int i9 = 0;
        while (i9 < 2147483639) {
            int min2 = Math.min(min, 2147483639 - i9);
            byte[] bArr = new byte[min2];
            arrayDeque.add(bArr);
            int i10 = 0;
            while (i10 < min2) {
                int read = dVar.read(bArr, i10, min2 - i10);
                if (read == -1) {
                    return f(arrayDeque, i9);
                }
                i10 += read;
                i9 += read;
            }
            long j = (long) min;
            if (min < 4096) {
                i6 = 4;
            } else {
                i6 = 2;
            }
            long j5 = j * ((long) i6);
            if (j5 > 2147483647L) {
                min = Integer.MAX_VALUE;
            } else if (j5 < -2147483648L) {
                min = Integer.MIN_VALUE;
            } else {
                min = (int) j5;
            }
        }
        if (dVar.read() == -1) {
            return f(arrayDeque, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    public static int r(int i6) {
        int[] iArr = {1, 2, 3, 4, 5, 6};
        int i9 = 0;
        while (i9 < 6) {
            int i10 = iArr[i9];
            int i11 = i10 - 1;
            if (i10 == 0) {
                throw null;
            } else if (i11 == i6) {
                return i10;
            } else {
                i9++;
            }
        }
        return 1;
    }
}
