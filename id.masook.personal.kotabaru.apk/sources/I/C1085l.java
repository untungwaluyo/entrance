package i;

import I0.Y;
import R.f;
import V2.d;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppLocalesMetadataHolderService;
import java.lang.ref.WeakReference;
import u.C1746a;

/* renamed from: i.l  reason: case insensitive filesystem */
public abstract class C1085l {

    /* renamed from: a  reason: collision with root package name */
    public static final Y f17319a = new Y(new d(5));

    /* renamed from: b  reason: collision with root package name */
    public static final int f17320b = -100;

    /* renamed from: c  reason: collision with root package name */
    public static f f17321c = null;

    /* renamed from: d  reason: collision with root package name */
    public static f f17322d = null;

    /* renamed from: e  reason: collision with root package name */
    public static Boolean f17323e = null;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f17324f = false;

    /* renamed from: g  reason: collision with root package name */
    public static final u.f f17325g = new u.f(0);

    /* renamed from: h  reason: collision with root package name */
    public static final Object f17326h = new Object();

    /* renamed from: i  reason: collision with root package name */
    public static final Object f17327i = new Object();

    public static boolean b(Context context) {
        int i6;
        if (f17323e == null) {
            try {
                int i9 = AppLocalesMetadataHolderService.f6844a;
                if (Build.VERSION.SDK_INT >= 24) {
                    i6 = C1067D.a() | 128;
                } else {
                    i6 = 640;
                }
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, AppLocalesMetadataHolderService.class), i6).metaData;
                if (bundle != null) {
                    f17323e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f17323e = Boolean.FALSE;
            }
        }
        return f17323e.booleanValue();
    }

    public static void e(C1097x xVar) {
        synchronized (f17326h) {
            try {
                u.f fVar = f17325g;
                fVar.getClass();
                C1746a aVar = new C1746a(fVar);
                while (aVar.hasNext()) {
                    C1085l lVar = (C1085l) ((WeakReference) aVar.next()).get();
                    if (lVar == xVar || lVar == null) {
                        aVar.remove();
                    }
                }
            } finally {
            }
        }
    }

    public abstract void a();

    public abstract void c();

    public abstract void d();

    public abstract boolean f(int i6);

    public abstract void g(int i6);

    public abstract void h(View view);

    public abstract void i(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void j(CharSequence charSequence);
}
