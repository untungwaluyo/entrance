package com.bumptech.glide;

import H7.g;
import H7.h;
import J7.f;
import J8.b;
import K5.e;
import Y.d;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Log;
import android.util.Size;
import android.util.SizeF;
import android.util.TypedValue;
import android.widget.EdgeEffect;
import androidx.fragment.app.FragmentActivity;
import c1.C0434c;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.k;
import o0.C1479b;
import q8.C1624H;
import q8.C1659y;
import r8.C1681c;
import s0.C1709q;
import w5.C1829b;
import w5.C1830c;

public abstract class c {
    public static final ExecutorService a(boolean z9) {
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new C0434c(z9));
        k.e(newFixedThreadPool, "newFixedThreadPool(\n    …)),\n        factory\n    )");
        return newFixedThreadPool;
    }

    public static final boolean b(byte[] bArr, int i6, byte[] bArr2, int i9, int i10) {
        k.f(bArr, "a");
        k.f(bArr2, "b");
        for (int i11 = 0; i11 < i10; i11++) {
            if (bArr[i11 + i6] != bArr2[i11 + i9]) {
                return false;
            }
        }
        return true;
    }

    public static final Bundle c(g... gVarArr) {
        Bundle bundle = new Bundle(gVarArr.length);
        for (g gVar : gVarArr) {
            String str = (String) gVar.f2047a;
            Object obj = gVar.f2048b;
            if (obj == null) {
                bundle.putString(str, (String) null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                k.c(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else if (Serializable.class.isAssignableFrom(componentType)) {
                    bundle.putSerializable(str, (Serializable) obj);
                } else {
                    throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else if (obj instanceof SizeF) {
                bundle.putSizeF(str, (SizeF) obj);
            } else {
                throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + '\"');
            }
        }
        return bundle;
    }

    public static final void d(long j, long j5, long j9) {
        if ((j5 | j9) < 0 || j5 > j || j - j5 < j9) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j5 + " byteCount=" + j9);
        }
    }

    public static C1624H e(String str, C1659y yVar) {
        k.f(str, "<this>");
        g f9 = d.f(yVar);
        byte[] bytes = str.getBytes((Charset) f9.f2047a);
        k.e(bytes, "getBytes(...)");
        int length = bytes.length;
        C1681c.a((long) bytes.length, (long) 0, (long) length);
        return new C1624H((C1659y) f9.f2048b, length, bytes);
    }

    public static final h f(Throwable th) {
        k.f(th, "exception");
        return new h(th);
    }

    public static float g(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return d.b(edgeEffect);
        }
        return 0.0f;
    }

    public static void h(C1709q qVar) {
        C1830c cVar;
        C1709q qVar2 = qVar;
        while (true) {
            qVar2 = qVar2.f23109v;
            if (qVar2 != null) {
                if (qVar2 instanceof C1830c) {
                    cVar = (C1830c) qVar2;
                    break;
                }
            } else {
                FragmentActivity l5 = qVar.l();
                if (l5 instanceof C1830c) {
                    cVar = (C1830c) l5;
                } else if (l5.getApplication() instanceof C1830c) {
                    cVar = (C1830c) l5.getApplication();
                } else {
                    throw new IllegalArgumentException(A1.c.j("No injector was found for ", qVar.getClass().getCanonicalName()));
                }
            }
        }
        if (Log.isLoggable("dagger.android.support", 3)) {
            cVar.getClass();
        }
        C1829b b9 = cVar.b();
        e.f(b9, "%s.androidInjector() returned null", cVar.getClass());
        ((f) b9).a(qVar);
    }

    public static boolean i() {
        try {
            if (Class.forName("android.os.Looper").getDeclaredMethod("getMainLooper", new Class[0]).invoke((Object) null, new Object[0]) != null) {
                return true;
            }
            return false;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return false;
        }
    }

    public static float j(EdgeEffect edgeEffect, float f9, float f10) {
        if (Build.VERSION.SDK_INT >= 31) {
            return d.c(edgeEffect, f9, f10);
        }
        Y.c.a(edgeEffect, f9, f10);
        return f9;
    }

    public static void k(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long j = 0;
        for (int i6 = 0; i6 < size; i6++) {
            Animator animator = (Animator) arrayList.get(i6);
            j = Math.max(j, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(new int[]{0, 0});
        ofInt.setDuration(j);
        arrayList.add(0, ofInt);
        animatorSet.playTogether(arrayList);
    }

    /* JADX WARNING: type inference failed for: r0v14, types: [o0.b, J7.f] */
    public static C1479b l(MappedByteBuffer mappedByteBuffer) {
        long j;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i6 = duplicate.getShort() & 65535;
        if (i6 <= 100) {
            duplicate.position(duplicate.position() + 6);
            int i9 = 0;
            while (true) {
                if (i9 >= i6) {
                    j = -1;
                    break;
                }
                int i10 = duplicate.getInt();
                duplicate.position(duplicate.position() + 4);
                j = ((long) duplicate.getInt()) & 4294967295L;
                duplicate.position(duplicate.position() + 4);
                if (1835365473 == i10) {
                    break;
                }
                i9++;
            }
            if (j != -1) {
                duplicate.position(duplicate.position() + ((int) (j - ((long) duplicate.position()))));
                duplicate.position(duplicate.position() + 12);
                long j5 = ((long) duplicate.getInt()) & 4294967295L;
                for (int i11 = 0; ((long) i11) < j5; i11++) {
                    int i12 = duplicate.getInt();
                    long j9 = ((long) duplicate.getInt()) & 4294967295L;
                    duplicate.getInt();
                    if (1164798569 == i12 || 1701669481 == i12) {
                        duplicate.position((int) (j9 + j));
                        ? fVar = new f();
                        duplicate.order(ByteOrder.LITTLE_ENDIAN);
                        int position = duplicate.position() + duplicate.getInt(duplicate.position());
                        fVar.f3203d = duplicate;
                        fVar.f3200a = position;
                        int i13 = position - duplicate.getInt(position);
                        fVar.f3201b = i13;
                        fVar.f3202c = ((ByteBuffer) fVar.f3203d).getShort(i13);
                        return fVar;
                    }
                }
            }
            throw new IOException("Cannot read metadata.");
        }
        throw new IOException("Cannot read metadata.");
    }

    public static TypedValue m(Context context, int i6) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i6, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean n(Context context, int i6, boolean z9) {
        TypedValue m4 = m(context, i6);
        if (m4 == null || m4.type != 18) {
            return z9;
        }
        if (m4.data != 0) {
            return true;
        }
        return false;
    }

    public static TypedValue o(Context context, String str, int i6) {
        TypedValue m4 = m(context, i6);
        if (m4 != null) {
            return m4;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", new Object[]{str, context.getResources().getResourceName(i6)}));
    }

    public static final void p(Object obj) {
        if (obj instanceof h) {
            throw ((h) obj).f2049a;
        }
    }

    public static final String q(byte b9) {
        char[] cArr = b.f3224a;
        return new String(new char[]{cArr[(b9 >> 4) & 15], cArr[b9 & 15]});
    }

    public static final String r(int i6) {
        int i9 = 0;
        if (i6 == 0) {
            return "0";
        }
        char[] cArr = b.f3224a;
        char[] cArr2 = {cArr[(i6 >> 28) & 15], cArr[(i6 >> 24) & 15], cArr[(i6 >> 20) & 15], cArr[(i6 >> 16) & 15], cArr[(i6 >> 12) & 15], cArr[(i6 >> 8) & 15], cArr[(i6 >> 4) & 15], cArr[i6 & 15]};
        while (i9 < 8 && cArr2[i9] == '0') {
            i9++;
        }
        if (i9 < 0) {
            throw new IndexOutOfBoundsException(A1.c.g(i9, "startIndex: ", ", endIndex: 8, size: 8"));
        } else if (i9 <= 8) {
            return new String(cArr2, i9, 8 - i9);
        } else {
            throw new IllegalArgumentException(A1.c.g(i9, "startIndex: ", " > endIndex: 8"));
        }
    }

    public static CopyOnWriteArrayList s(CopyOnWriteArrayList copyOnWriteArrayList) {
        ArrayList arrayList = new ArrayList();
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            if (it.hasNext()) {
                throw A1.c.f(it);
            }
        }
        return new CopyOnWriteArrayList(arrayList);
    }

    public static String t(Object... objArr) {
        int length;
        int length2;
        int indexOf;
        String str;
        int i6 = 0;
        int i9 = 0;
        while (true) {
            length = objArr.length;
            if (i9 >= length) {
                break;
            }
            Object obj = objArr[i9];
            if (obj == null) {
                str = "null";
            } else {
                try {
                    str = obj.toString();
                } catch (Exception e9) {
                    String g5 = j.g(obj.getClass().getName(), "@", Integer.toHexString(System.identityHashCode(obj)));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(g5), e9);
                    str = "<" + g5 + " threw " + e9.getClass().getName() + ">";
                }
            }
            objArr[i9] = str;
            i9++;
        }
        StringBuilder sb = new StringBuilder((length * 16) + 29);
        int i10 = 0;
        while (true) {
            length2 = objArr.length;
            if (i6 >= length2 || (indexOf = "expected a non-null reference".indexOf("%s", i10)) == -1) {
                sb.append("expected a non-null reference", i10, 29);
            } else {
                sb.append("expected a non-null reference", i10, indexOf);
                sb.append(objArr[i6]);
                i10 = indexOf + 2;
                i6++;
            }
        }
        sb.append("expected a non-null reference", i10, 29);
        if (i6 < length2) {
            sb.append(" [");
            sb.append(objArr[i6]);
            for (int i11 = i6 + 1; i11 < objArr.length; i11++) {
                sb.append(", ");
                sb.append(objArr[i11]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static boolean u(byte b9) {
        if (b9 > -65) {
            return true;
        }
        return false;
    }
}
