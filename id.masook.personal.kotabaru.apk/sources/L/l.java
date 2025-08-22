package L;

import B5.d;
import H0.w0;
import M.f;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

public abstract class l {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadLocal f3655a = new ThreadLocal();

    /* renamed from: b  reason: collision with root package name */
    public static final WeakHashMap f3656b = new WeakHashMap(0);

    /* renamed from: c  reason: collision with root package name */
    public static final Object f3657c = new Object();

    public static void a(j jVar, int i6, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f3657c) {
            try {
                WeakHashMap weakHashMap = f3656b;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(jVar);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(jVar, sparseArray);
                }
                sparseArray.append(i6, new i(colorStateList, jVar.f3653a.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static Typeface b(Context context, int i6) {
        if (context.isRestricted()) {
            return null;
        }
        return c(context, i6, new TypedValue(), 0, (b) null, false, false);
    }

    public static Typeface c(Context context, int i6, TypedValue typedValue, int i9, b bVar, boolean z9, boolean z10) {
        int i10 = i6;
        TypedValue typedValue2 = typedValue;
        int i11 = i9;
        b bVar2 = bVar;
        Resources resources = context.getResources();
        resources.getValue(i10, typedValue2, true);
        CharSequence charSequence = typedValue2.string;
        if (charSequence != null) {
            String charSequence2 = charSequence.toString();
            Typeface typeface = null;
            if (charSequence2.startsWith("res/")) {
                int i12 = typedValue2.assetCookie;
                w0 w0Var = f.f3885b;
                Typeface typeface2 = (Typeface) w0Var.g(f.b(resources, i10, charSequence2, i12, i11));
                if (typeface2 != null) {
                    if (bVar2 != null) {
                        new Handler(Looper.getMainLooper()).post(new d((Object) bVar2, (Object) typeface2, 6));
                    }
                    typeface = typeface2;
                } else if (!z10) {
                    try {
                        if (charSequence2.toLowerCase().endsWith(".xml")) {
                            d j = b.j(resources.getXml(i10), resources);
                            if (j != null) {
                                typeface = f.a(context, j, resources, i6, charSequence2, typedValue2.assetCookie, i9, bVar, z9);
                            } else if (bVar2 != null) {
                                bVar2.a(-3);
                            }
                        } else {
                            int i13 = typedValue2.assetCookie;
                            Typeface n5 = f.f3884a.n(context, resources, i6, charSequence2, i9);
                            if (n5 != null) {
                                w0Var.k(f.b(resources, i10, charSequence2, i13, i11), n5);
                            }
                            if (bVar2 != null) {
                                if (n5 != null) {
                                    new Handler(Looper.getMainLooper()).post(new d((Object) bVar2, (Object) n5, 6));
                                } else {
                                    bVar2.a(-3);
                                }
                            }
                            typeface = n5;
                        }
                    } catch (IOException | XmlPullParserException unused) {
                        if (bVar2 != null) {
                            bVar2.a(-3);
                        }
                    }
                }
            } else if (bVar2 != null) {
                bVar2.a(-3);
            }
            if (typeface != null || bVar2 != null || z10) {
                return typeface;
            }
            throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i6) + " could not be retrieved.");
        }
        throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i10) + "\" (" + Integer.toHexString(i6) + ") is not a Font: " + typedValue2);
    }
}
