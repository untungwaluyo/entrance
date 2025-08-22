package io.sentry.android.replay;

import V7.a;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import d8.k;
import io.sentry.H;
import io.sentry.android.core.Z;
import io.sentry.util.g;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.l;

/* renamed from: io.sentry.android.replay.a  reason: case insensitive filesystem */
public final class C1185a extends l implements a {

    /* renamed from: i  reason: collision with root package name */
    public static final C1185a f18654i = new C1185a(0, 0);
    public static final C1185a j = new C1185a(0, 1);

    /* renamed from: k  reason: collision with root package name */
    public static final C1185a f18655k = new C1185a(0, 2);

    /* renamed from: l  reason: collision with root package name */
    public static final C1185a f18656l = new C1185a(0, 3);

    /* renamed from: m  reason: collision with root package name */
    public static final C1185a f18657m = new C1185a(0, 4);

    /* renamed from: n  reason: collision with root package name */
    public static final C1185a f18658n = new C1185a(0, 5);

    /* renamed from: o  reason: collision with root package name */
    public static final C1185a f18659o = new C1185a(0, 6);

    /* renamed from: p  reason: collision with root package name */
    public static final C1185a f18660p = new C1185a(0, 7);

    /* renamed from: q  reason: collision with root package name */
    public static final C1185a f18661q = new C1185a(0, 8);

    /* renamed from: r  reason: collision with root package name */
    public static final C1185a f18662r = new C1185a(0, 9);

    /* renamed from: s  reason: collision with root package name */
    public static final C1185a f18663s = new C1185a(0, 10);

    /* renamed from: t  reason: collision with root package name */
    public static final C1185a f18664t = new C1185a(0, 11);

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ int f18665h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1185a(int i6, int i9) {
        super(i6);
        this.f18665h = i9;
    }

    /* JADX WARNING: type inference failed for: r0v8, types: [H7.d, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v12, types: [H7.d, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v18, types: [H7.d, java.lang.Object] */
    public final Object invoke() {
        Method method;
        switch (this.f18665h) {
            case 0:
                return new k("_[a-z]");
            case 1:
                return new g();
            case 2:
                return Executors.newSingleThreadScheduledExecutor(new H(2));
            case 3:
                s sVar = new s();
                new Handler(Looper.getMainLooper()).postAtFrontOfQueue(new Z(sVar, 3));
                return sVar;
            case 4:
                return new Paint();
            case 5:
                Bitmap createBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                kotlin.jvm.internal.k.e(createBitmap, "createBitmap(1, 1, Bitmap.Config.ARGB_8888)");
                return createBitmap;
            case 6:
                Class cls = (Class) w.f18819a.getValue();
                if (cls == null) {
                    return null;
                }
                Field declaredField = cls.getDeclaredField("mViews");
                declaredField.setAccessible(true);
                return declaredField;
            case 7:
                try {
                    return Class.forName("android.view.WindowManagerGlobal");
                } catch (Throwable unused) {
                    return null;
                }
            case 8:
                Class cls2 = (Class) w.f18819a.getValue();
                if (cls2 == null || (method = cls2.getMethod("getInstance", new Class[0])) == null) {
                    return null;
                }
                return method.invoke((Object) null, new Object[0]);
            case 9:
                return Executors.newSingleThreadScheduledExecutor(new H(3));
            case 10:
                try {
                    return Class.forName("com.android.internal.policy.DecorView");
                } catch (Throwable unused2) {
                    return null;
                }
            default:
                Class cls3 = (Class) A.f18636a.getValue();
                if (cls3 == null) {
                    return null;
                }
                try {
                    Field declaredField2 = cls3.getDeclaredField("mWindow");
                    declaredField2.setAccessible(true);
                    return declaredField2;
                } catch (NoSuchFieldException unused3) {
                    cls3.toString();
                    return null;
                }
        }
    }
}
