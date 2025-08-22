package M;

import L.e;
import L.f;
import S.j;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class i extends g {

    /* renamed from: h  reason: collision with root package name */
    public final Class f3895h;

    /* renamed from: i  reason: collision with root package name */
    public final Constructor f3896i;
    public final Method j;

    /* renamed from: k  reason: collision with root package name */
    public final Method f3897k;

    /* renamed from: l  reason: collision with root package name */
    public final Method f3898l;

    /* renamed from: m  reason: collision with root package name */
    public final Method f3899m;

    /* renamed from: n  reason: collision with root package name */
    public final Method f3900n;

    public i() {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Constructor<?> constructor;
        Class<?> cls;
        Method method5;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            constructor = cls.getConstructor(new Class[0]);
            method4 = M(cls);
            Class cls2 = Integer.TYPE;
            method3 = cls.getMethod("addFontFromBuffer", new Class[]{ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2});
            method2 = cls.getMethod("freeze", new Class[0]);
            method5 = cls.getMethod("abortCreation", new Class[0]);
            method = N(cls);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            method5 = null;
            constructor = null;
            method4 = null;
            method3 = null;
            method2 = null;
            method = null;
        }
        this.f3895h = cls;
        this.f3896i = constructor;
        this.j = method4;
        this.f3897k = method3;
        this.f3898l = method2;
        this.f3899m = method5;
        this.f3900n = method;
    }

    public static Method M(Class cls) {
        Class cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", new Class[]{AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class});
    }

    public final void H(Object obj) {
        try {
            this.f3899m.invoke(obj, new Object[0]);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    public final boolean I(Context context, Object obj, String str, int i6, int i9, int i10, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.j.invoke(obj, new Object[]{context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i6), Integer.valueOf(i9), Integer.valueOf(i10), fontVariationAxisArr})).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface J(Object obj) {
        try {
            Object newInstance = Array.newInstance(this.f3895h, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f3900n.invoke((Object) null, new Object[]{newInstance, -1, -1});
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean K(Object obj) {
        try {
            return ((Boolean) this.f3898l.invoke(obj, new Object[0])).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public final Object L() {
        try {
            return this.f3896i.newInstance(new Object[0]);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    public Method N(Class cls) {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", new Class[]{Array.newInstance(cls, 1).getClass(), cls2, cls2});
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    public final Typeface j(Context context, e eVar, Resources resources, int i6) {
        if (this.j == null) {
            return super.j(context, eVar, resources, i6);
        }
        Object L9 = L();
        if (L9 == null) {
            return null;
        }
        for (f fVar : eVar.f3638a) {
            String str = fVar.f3639a;
            FontVariationAxis[] fromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(fVar.f3642d);
            if (!I(context, L9, str, fVar.f3643e, fVar.f3640b, fVar.f3641c ? 1 : 0, fromFontVariationSettings)) {
                H(L9);
                return null;
            }
        }
        if (!K(L9)) {
            return null;
        }
        return J(L9);
    }

    public final Typeface k(Context context, j[] jVarArr, int i6) {
        ParcelFileDescriptor openFileDescriptor;
        Typeface J9;
        boolean z9;
        if (jVarArr.length < 1) {
            return null;
        }
        if (this.j != null) {
            HashMap hashMap = new HashMap();
            for (j jVar : jVarArr) {
                if (jVar.f5255e == 0) {
                    Uri uri = jVar.f5251a;
                    if (!hashMap.containsKey(uri)) {
                        hashMap.put(uri, android.support.v4.media.session.i.v(context, uri));
                    }
                }
            }
            Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
            Object L9 = L();
            if (L9 == null) {
                return null;
            }
            boolean z10 = false;
            for (j jVar2 : jVarArr) {
                ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(jVar2.f5251a);
                if (byteBuffer != null) {
                    try {
                        z9 = ((Boolean) this.f3897k.invoke(L9, new Object[]{byteBuffer, Integer.valueOf(jVar2.f5252b), null, Integer.valueOf(jVar2.f5253c), Integer.valueOf(jVar2.f5254d ? 1 : 0)})).booleanValue();
                    } catch (IllegalAccessException | InvocationTargetException unused) {
                        z9 = false;
                    }
                    if (!z9) {
                        H(L9);
                        return null;
                    }
                    z10 = true;
                }
            }
            if (!z10) {
                H(L9);
                return null;
            } else if (K(L9) && (J9 = J(L9)) != null) {
                return Typeface.create(J9, i6);
            } else {
                return null;
            }
        } else {
            j o5 = o(jVarArr, i6);
            try {
                openFileDescriptor = context.getContentResolver().openFileDescriptor(o5.f5251a, "r", (CancellationSignal) null);
                if (openFileDescriptor == null) {
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                    }
                    return null;
                }
                Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(o5.f5253c).setItalic(o5.f5254d).build();
                openFileDescriptor.close();
                return build;
            } catch (IOException unused2) {
                return null;
            } catch (Throwable th) {
                th.addSuppressed(th);
            }
        }
        throw th;
    }

    public final Typeface n(Context context, Resources resources, int i6, String str, int i9) {
        if (this.j == null) {
            return super.n(context, resources, i6, str, i9);
        }
        Object L9 = L();
        if (L9 == null) {
            return null;
        }
        if (!I(context, L9, str, 0, -1, -1, (FontVariationAxis[]) null)) {
            H(L9);
            return null;
        } else if (!K(L9)) {
            return null;
        } else {
            return J(L9);
        }
    }
}
