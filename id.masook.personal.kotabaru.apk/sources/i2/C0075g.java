package I2;

import E0.d;
import E1.c;
import E2.i;
import E2.o;
import E2.q;
import M.b;
import S.a;
import V.C0194d;
import V3.g;
import a.C0252a;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Messenger;
import android.os.RemoteException;
import android.support.v4.media.e;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.FrameMetricsAggregator;
import androidx.recyclerview.widget.RecyclerView;
import b3.C0403z;
import c3.C0446a;
import com.google.android.gms.internal.measurement.C0540e2;
import com.google.android.material.datepicker.C0648c;
import f3.C0933j;
import f3.C0939p;
import g6.C1000p;
import h4.C1045a;
import h4.j;
import h4.s;
import h4.x;
import h4.y;
import i4.C1120d;
import id.masook.personal.kotabaru.R;
import io.sentry.C1219j1;
import io.sentry.C1245q;
import io.sentry.S1;
import io.sentry.android.core.C1161b;
import io.sentry.android.core.C1162c;
import io.sentry.android.core.D;
import io.sentry.android.core.S;
import io.sentry.android.core.SentryAndroidOptions;
import j4.C1292b;
import j4.C1293c;
import j4.C1294d;
import j4.C1295e;
import j4.m;
import j4.n;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.locks.ReentrantLock;
import k4.C1322A;
import k4.C1323B;
import k4.C1332d0;
import k4.C1338g0;
import k4.C1340h0;
import k4.F;
import k4.K0;
import k4.O;
import k4.P;
import k4.Q;
import m2.C1408c;
import n2.C1440a;
import n4.C1443a;
import n4.C1444b;
import o4.C1503a;
import p.D0;
import p.S0;
import p.r;
import p2.p;
import y1.C1868e;
import z4.f;

/* renamed from: I2.g  reason: case insensitive filesystem */
public final class C0075g {

    /* renamed from: a  reason: collision with root package name */
    public final Object f2499a;

    /* renamed from: b  reason: collision with root package name */
    public Object f2500b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f2501c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f2502d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f2503e;

    /* renamed from: f  reason: collision with root package name */
    public Object f2504f;

    public /* synthetic */ C0075g(ViewGroup viewGroup, AppCompatButton appCompatButton, View view, View view2, View view3, TextView textView) {
        this.f2499a = viewGroup;
        this.f2500b = appCompatButton;
        this.f2501c = view;
        this.f2502d = view2;
        this.f2503e = view3;
        this.f2504f = textView;
    }

    public static P b(P p5, C1295e eVar, C1444b bVar, Map map) {
        Map map2;
        O a3 = p5.a();
        String c9 = ((C1293c) eVar.f19682b).c();
        if (c9 != null) {
            a3.f19979e = new C1332d0(c9);
        } else {
            Log.isLoggable("FirebaseCrashlytics", 2);
        }
        boolean isEmpty = map.isEmpty();
        c cVar = (c) bVar.f20838d;
        if (isEmpty) {
            map2 = ((C1294d) ((AtomicMarkableReference) cVar.f908d).getReference()).a();
        } else {
            HashMap hashMap = new HashMap(((C1294d) ((AtomicMarkableReference) cVar.f908d).getReference()).a());
            for (Map.Entry entry : map.entrySet()) {
                String b9 = C1294d.b(1024, (String) entry.getKey());
                if (hashMap.size() < 64 || hashMap.containsKey(b9)) {
                    hashMap.put(b9, C1294d.b(1024, (String) entry.getValue()));
                }
            }
            map2 = Collections.unmodifiableMap(hashMap);
        }
        List l5 = l(map2);
        List l7 = l(((C1294d) ((AtomicMarkableReference) ((c) bVar.f20839e).f908d).getReference()).a());
        if (!l5.isEmpty() || !l7.isEmpty()) {
            Q q5 = p5.f19985c;
            a3.f19977c = new Q(q5.f19989a, l5, l7, q5.f19992d, q5.f19993e, q5.f19994f, q5.f19995g);
        }
        return a3.a();
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [java.lang.Object, k4.e0] */
    public static K0 c(P p5, C1444b bVar) {
        List a3 = ((n) bVar.f20840f).a();
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        while (i6 < a3.size()) {
            m mVar = (m) a3.get(i6);
            mVar.getClass();
            ? obj = new Object();
            C1292b bVar2 = (C1292b) mVar;
            String str = bVar2.f19675e;
            if (str != null) {
                String str2 = bVar2.f19672b;
                if (str2 != null) {
                    obj.f20081a = new C1338g0(str2, str);
                    String str3 = bVar2.f19673c;
                    if (str3 != null) {
                        obj.f20082b = str3;
                        String str4 = bVar2.f19674d;
                        if (str4 != null) {
                            obj.f20083c = str4;
                            obj.f20084d = bVar2.f19676f;
                            obj.f20085e = (byte) (obj.f20085e | 1);
                            arrayList.add(obj.a());
                            i6++;
                        } else {
                            throw new NullPointerException("Null parameterValue");
                        }
                    } else {
                        throw new NullPointerException("Null parameterKey");
                    }
                } else {
                    throw new NullPointerException("Null rolloutId");
                }
            } else {
                throw new NullPointerException("Null variantId");
            }
        }
        if (arrayList.isEmpty()) {
            return p5;
        }
        O a7 = p5.a();
        a7.f19980f = new C1340h0(arrayList);
        return a7.a();
    }

    public static boolean d(int[] iArr, int i6) {
        for (int i9 : iArr) {
            if (i9 == i6) {
                return true;
            }
        }
        return false;
    }

    public static String f(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[8192];
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    String byteArrayOutputStream2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                    byteArrayOutputStream.close();
                    bufferedInputStream.close();
                    return byteArrayOutputStream2;
                }
            }
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
        throw th;
    }

    public static C0075g g(Context context, y yVar, C1444b bVar, C0648c cVar, C1295e eVar, C1444b bVar2, C1219j1 j1Var, C1000p pVar, V2.n nVar, j jVar, C1120d dVar) {
        s sVar = new s(context, yVar, cVar, j1Var, pVar);
        C1444b bVar3 = bVar;
        C1443a aVar = new C1443a(bVar, pVar, jVar);
        l4.c cVar2 = C1503a.f21290b;
        p.b(context);
        return new C0075g(sVar, aVar, new C1503a(new o4.c(p.a().c(new C1440a(C1503a.f21291c, C1503a.f21292d)).a("FIREBASE_CRASHLYTICS_REPORT", new C1408c("json"), C1503a.f21293e), pVar.b(), nVar)), eVar, bVar2, yVar, dVar);
    }

    public static ColorStateList h(Context context, int i6) {
        int c9 = S0.c(context, R.attr.colorControlHighlight);
        int b9 = S0.b(context, R.attr.colorButtonNormal);
        int b10 = b.b(c9, i6);
        int b11 = b.b(c9, i6);
        return new ColorStateList(new int[][]{S0.f21723b, S0.f21725d, S0.f21724c, S0.f21727f}, new int[]{b9, b10, b11, i6});
    }

    public static LayerDrawable k(D0 d02, Context context, int i6) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i6);
        Drawable f9 = d02.f(context, R.drawable.abc_star_black_48dp);
        Drawable f10 = d02.f(context, R.drawable.abc_star_half_black_48dp);
        if ((f9 instanceof BitmapDrawable) && f9.getIntrinsicWidth() == dimensionPixelSize && f9.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable2 = (BitmapDrawable) f9;
            bitmapDrawable = new BitmapDrawable(bitmapDrawable2.getBitmap());
        } else {
            Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            f9.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            f9.draw(canvas);
            bitmapDrawable2 = new BitmapDrawable(createBitmap);
            bitmapDrawable = new BitmapDrawable(createBitmap);
        }
        bitmapDrawable.setTileModeX(Shader.TileMode.REPEAT);
        if ((f10 instanceof BitmapDrawable) && f10.getIntrinsicWidth() == dimensionPixelSize && f10.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) f10;
        } else {
            Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(createBitmap2);
            f10.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            f10.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(createBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable2, bitmapDrawable3, bitmapDrawable});
        layerDrawable.setId(0, 16908288);
        layerDrawable.setId(1, 16908303);
        layerDrawable.setId(2, 16908301);
        return layerDrawable;
    }

    public static List l(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str != null) {
                String str2 = (String) entry.getValue();
                if (str2 != null) {
                    arrayList.add(new F(str, str2));
                } else {
                    throw new NullPointerException("Null value");
                }
            } else {
                throw new NullPointerException("Null key");
            }
        }
        Collections.sort(arrayList, new a(2));
        return Collections.unmodifiableList(arrayList);
    }

    public static C0075g n(LayoutInflater layoutInflater) {
        View inflate = layoutInflater.inflate(R.layout.activity_select_location, (ViewGroup) null, false);
        int i6 = R.id.btnAkurasikan;
        AppCompatButton appCompatButton = (AppCompatButton) C0540e2.n(inflate, R.id.btnAkurasikan);
        if (appCompatButton != null) {
            i6 = R.id.btnKembali;
            AppCompatButton appCompatButton2 = (AppCompatButton) C0540e2.n(inflate, R.id.btnKembali);
            if (appCompatButton2 != null) {
                i6 = R.id.clPanduan;
                if (((ConstraintLayout) C0540e2.n(inflate, R.id.clPanduan)) != null) {
                    i6 = R.id.imgSearch;
                    if (((ImageView) C0540e2.n(inflate, R.id.imgSearch)) != null) {
                        i6 = R.id.line;
                        if (C0540e2.n(inflate, R.id.line) != null) {
                            i6 = R.id.llContainerTips1;
                            if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.llContainerTips1)) != null) {
                                i6 = R.id.llContainerTips2;
                                if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.llContainerTips2)) != null) {
                                    i6 = R.id.llcButtonLocation;
                                    if (((LinearLayoutCompat) C0540e2.n(inflate, R.id.llcButtonLocation)) != null) {
                                        i6 = R.id.pgGetLocationLoading;
                                        ProgressBar progressBar = (ProgressBar) C0540e2.n(inflate, R.id.pgGetLocationLoading);
                                        if (progressBar != null) {
                                            i6 = R.id.rvListLokasi;
                                            RecyclerView recyclerView = (RecyclerView) C0540e2.n(inflate, R.id.rvListLokasi);
                                            if (recyclerView != null) {
                                                i6 = R.id.searchWrapper;
                                                if (((ConstraintLayout) C0540e2.n(inflate, R.id.searchWrapper)) != null) {
                                                    i6 = R.id.tvtitleOne;
                                                    if (((TextView) C0540e2.n(inflate, R.id.tvtitleOne)) != null) {
                                                        i6 = R.id.tvtitlePanduan;
                                                        if (((TextView) C0540e2.n(inflate, R.id.tvtitlePanduan)) != null) {
                                                            i6 = R.id.tvtitleTwo;
                                                            if (((TextView) C0540e2.n(inflate, R.id.tvtitleTwo)) != null) {
                                                                i6 = R.id.txtSearch;
                                                                EditText editText = (EditText) C0540e2.n(inflate, R.id.txtSearch);
                                                                if (editText != null) {
                                                                    return new C0075g((ConstraintLayout) inflate, appCompatButton, appCompatButton2, progressBar, recyclerView, editText);
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(inflate.getResources().getResourceName(i6)));
    }

    public static void s(Drawable drawable, int i6, PorterDuff.Mode mode) {
        Drawable mutate = drawable.mutate();
        if (mode == null) {
            mode = r.f21892b;
        }
        mutate.setColorFilter(r.c(i6, mode));
    }

    public void a(Activity activity) {
        C1245q a3 = ((io.sentry.util.a) this.f2504f).a();
        try {
            if (!o()) {
                a3.close();
                return;
            }
            p(new C1161b(this, activity, 0), "FrameMetricsAggregator.add");
            C1162c e9 = e();
            if (e9 != null) {
                ((WeakHashMap) this.f2502d).put(activity, e9);
            }
            a3.close();
            return;
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    public C1162c e() {
        FrameMetricsAggregator frameMetricsAggregator;
        int i6;
        int i9;
        SparseIntArray sparseIntArray;
        if (!o() || (frameMetricsAggregator = (FrameMetricsAggregator) this.f2499a) == null) {
            return null;
        }
        SparseIntArray[] l5 = frameMetricsAggregator.f7200a.l();
        int i10 = 0;
        if (l5 == null || l5.length <= 0 || (sparseIntArray = l5[0]) == null) {
            i9 = 0;
            i6 = 0;
        } else {
            int i11 = 0;
            i9 = 0;
            i6 = 0;
            while (i10 < sparseIntArray.size()) {
                int keyAt = sparseIntArray.keyAt(i10);
                int valueAt = sparseIntArray.valueAt(i10);
                i11 += valueAt;
                if (keyAt > 700) {
                    i6 += valueAt;
                } else if (keyAt > 16) {
                    i9 += valueAt;
                }
                i10++;
            }
            i10 = i11;
        }
        return new C1162c(i10, i9, i6);
    }

    public C0939p i(C0939p pVar) {
        return pVar.e(new d(0), new C0.a(this, 1));
    }

    public void j() {
        Messenger messenger;
        android.support.v4.media.b bVar = ((e) this.f2504f).f6789a;
        V2.n nVar = bVar.f6785f;
        if (!(nVar == null || (messenger = bVar.f6786g) == null)) {
            try {
                nVar.y(7, (Bundle) null, messenger);
            } catch (RemoteException unused) {
            }
        }
        bVar.f6781b.disconnect();
        ((BroadcastReceiver.PendingResult) this.f2503e).finish();
    }

    public ColorStateList m(Context context, int i6) {
        if (i6 == R.drawable.abc_edit_text_material) {
            return K.e.d(context, R.color.abc_tint_edittext);
        }
        if (i6 == 2131165315) {
            return K.e.d(context, R.color.abc_tint_switch_track);
        }
        if (i6 == R.drawable.abc_switch_thumb_material) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList d9 = S0.d(context, R.attr.colorSwitchThumbNormal);
            if (d9 == null || !d9.isStateful()) {
                iArr[0] = S0.f21723b;
                iArr2[0] = S0.b(context, R.attr.colorSwitchThumbNormal);
                iArr[1] = S0.f21726e;
                iArr2[1] = S0.c(context, R.attr.colorControlActivated);
                iArr[2] = S0.f21727f;
                iArr2[2] = S0.c(context, R.attr.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = S0.f21723b;
                iArr[0] = iArr3;
                iArr2[0] = d9.getColorForState(iArr3, 0);
                iArr[1] = S0.f21726e;
                iArr2[1] = S0.c(context, R.attr.colorControlActivated);
                iArr[2] = S0.f21727f;
                iArr2[2] = d9.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        } else if (i6 == R.drawable.abc_btn_default_mtrl_shape) {
            return h(context, S0.c(context, R.attr.colorButtonNormal));
        } else {
            if (i6 == R.drawable.abc_btn_borderless_material) {
                return h(context, 0);
            }
            if (i6 == R.drawable.abc_btn_colored_material) {
                return h(context, S0.c(context, R.attr.colorAccent));
            }
            if (i6 == 2131165310 || i6 == R.drawable.abc_spinner_textfield_background_material) {
                return K.e.d(context, R.color.abc_tint_spinner);
            }
            if (d((int[]) this.f2500b, i6)) {
                return S0.d(context, R.attr.colorControlNormal);
            }
            if (d((int[]) this.f2503e, i6)) {
                return K.e.d(context, R.color.abc_tint_default);
            }
            if (d((int[]) this.f2504f, i6)) {
                return K.e.d(context, R.color.abc_tint_btn_checkable);
            }
            if (i6 == R.drawable.abc_seekbar_thumb_material) {
                return K.e.d(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
    }

    public boolean o() {
        if (((FrameMetricsAggregator) this.f2499a) != null) {
            SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) this.f2500b;
            if (!sentryAndroidOptions.isEnableFramesTracking() || sentryAndroidOptions.isEnablePerformanceV2()) {
                return false;
            }
            return true;
        }
        return false;
    }

    public void p(Runnable runnable, String str) {
        try {
            if (io.sentry.android.core.internal.util.d.f18506a.c()) {
                runnable.run();
            } else {
                ((D) this.f2503e).c(new S(this, runnable, str, 1));
            }
        } catch (Throwable unused) {
            if (str != null) {
                ((SentryAndroidOptions) this.f2500b).getLogger().h(S1.WARNING, "Failed to execute ".concat(str), new Object[0]);
            }
        }
    }

    public C0939p q(Executor executor, String str) {
        boolean z9;
        C0933j jVar;
        String str2 = str;
        ArrayList b9 = ((C1443a) this.f2500b).b();
        ArrayList arrayList = new ArrayList();
        Iterator it = b9.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            try {
                l4.c cVar = C1443a.f20828g;
                String e9 = C1443a.e(file);
                cVar.getClass();
                arrayList.add(new C1045a(l4.c.i(e9), file.getName(), file));
            } catch (IOException unused) {
                Objects.toString(file);
                file.delete();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C1045a aVar = (C1045a) it2.next();
            if (str2 == null || str2.equals(aVar.f16932b)) {
                C1503a aVar2 = (C1503a) this.f2501c;
                C1323B b10 = aVar.f16931a;
                boolean z10 = true;
                if (b10.f19894f == null || b10.f19895g == null) {
                    x b11 = ((y) this.f2504f).b(true);
                    C1322A a3 = aVar.f16931a.a();
                    a3.f19882e = b11.f17021a;
                    C1322A a7 = a3.a().a();
                    a7.f19883f = b11.f17022b;
                    aVar = new C1045a(a7.a(), aVar.f16932b, aVar.f16933c);
                }
                if (str2 != null) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                o4.c cVar2 = aVar2.f21294a;
                synchronized (cVar2.f21304f) {
                    try {
                        jVar = new C0933j();
                        if (z9) {
                            ((AtomicInteger) cVar2.f21307i.f5930b).getAndIncrement();
                            if (cVar2.f21304f.size() >= cVar2.f21303e) {
                                z10 = false;
                            }
                            if (z10) {
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                cVar2.f21304f.size();
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                cVar2.f21305g.execute(new E2.j(cVar2, aVar, jVar, 13, false));
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                jVar.c(aVar);
                            } else {
                                cVar2.a();
                                Log.isLoggable("FirebaseCrashlytics", 3);
                                ((AtomicInteger) cVar2.f21307i.f5931c).getAndIncrement();
                                jVar.c(aVar);
                            }
                        } else {
                            cVar2.b(aVar, jVar);
                        }
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
                arrayList2.add(jVar.f16151a.e(executor, new C0.a(this, 15)));
            } else {
                Executor executor2 = executor;
            }
        }
        return C0252a.C(arrayList2);
    }

    public void r(String str, String str2, Bundle bundle) {
        int i6;
        String str3;
        int a3;
        PackageInfo packageInfo;
        bundle.putString("scope", str2);
        bundle.putString("sender", str);
        bundle.putString("subtype", str);
        g gVar = (g) this.f2499a;
        gVar.a();
        bundle.putString("gmp_app_id", gVar.f5979c.f5992b);
        C0194d dVar = (C0194d) this.f2500b;
        synchronized (dVar) {
            try {
                if (dVar.f5835c == 0) {
                    packageInfo = ((Context) dVar.f5834b).getPackageManager().getPackageInfo("com.google.android.gms", 0);
                    if (packageInfo != null) {
                        dVar.f5835c = packageInfo.versionCode;
                    }
                }
            } catch (PackageManager.NameNotFoundException e9) {
                e9.toString();
                packageInfo = null;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
            i6 = dVar.f5835c;
        }
        bundle.putString("gmsv", Integer.toString(i6));
        bundle.putString("osv", Integer.toString(Build.VERSION.SDK_INT));
        bundle.putString("app_ver", ((C0194d) this.f2500b).a());
        bundle.putString("app_ver_name", ((C0194d) this.f2500b).b());
        g gVar2 = (g) this.f2499a;
        gVar2.a();
        try {
            str3 = Base64.encodeToString(MessageDigest.getInstance("SHA-1").digest(gVar2.f5978b.getBytes()), 11);
        } catch (NoSuchAlgorithmException unused) {
            str3 = "[HASH-ERROR]";
        }
        bundle.putString("firebase-app-name-hash", str3);
        try {
            String str4 = ((C4.a) C0252a.e(((C4.d) ((C4.e) this.f2504f)).e())).f560a;
            if (!TextUtils.isEmpty(str4)) {
                bundle.putString("Goog-Firebase-Installations-Auth", str4);
            }
        } catch (InterruptedException | ExecutionException unused2) {
        }
        bundle.putString("appid", (String) C0252a.e(((C4.d) ((C4.e) this.f2504f)).d()));
        bundle.putString("cliv", "fcm-24.1.2");
        f fVar = (f) ((B4.b) this.f2503e).get();
        K4.b bVar = (K4.b) ((B4.b) this.f2502d).get();
        if (fVar != null && bVar != null && (a3 = ((z4.c) fVar).a()) != 1) {
            bundle.putString("Firebase-Client-Log-Type", Integer.toString(z.e.d(a3)));
            bundle.putString("Firebase-Client", bVar.a());
        }
    }

    public C0939p t(String str, String str2, Bundle bundle) {
        int i6;
        try {
            r(str, str2, bundle);
            E2.b bVar = (E2.b) this.f2501c;
            E2.r rVar = bVar.f942c;
            int b9 = rVar.b();
            i iVar = i.f957c;
            if (b9 >= 12000000) {
                q d9 = q.d(bVar.f941b);
                synchronized (d9) {
                    i6 = d9.f985a;
                    d9.f985a = i6 + 1;
                }
                return d9.e(new o(i6, 1, bundle, 1)).e(iVar, E2.d.f948b);
            } else if (rVar.c() != 0) {
                return bVar.a(bundle).f(iVar, new io.sentry.internal.debugmeta.c((Object) bVar, (Object) bundle, 7));
            } else {
                return C0252a.p(new IOException("MISSING_INSTANCEID_SERVICE"));
            }
        } catch (InterruptedException | ExecutionException e9) {
            return C0252a.p(e9);
        }
    }

    public /* synthetic */ C0075g(ConstraintLayout constraintLayout, View view, View view2, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.f2499a = view;
        this.f2500b = view2;
        this.f2501c = textView;
        this.f2502d = textView2;
        this.f2503e = textView3;
        this.f2504f = textView4;
    }

    public C0075g(Set set, String str, String str2) {
        C0446a aVar = C0446a.f9067b;
        Set emptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.f2499a = emptySet;
        Map emptyMap = Collections.emptyMap();
        this.f2501c = str;
        this.f2502d = str2;
        this.f2503e = aVar;
        HashSet hashSet = new HashSet(emptySet);
        Iterator it = emptyMap.values().iterator();
        if (!it.hasNext()) {
            this.f2500b = Collections.unmodifiableSet(hashSet);
            return;
        }
        throw A1.c.f(it);
    }

    public C0075g() {
        this.f2499a = new int[]{2131165325, 2131165323, 2131165249};
        this.f2500b = new int[]{2131165273, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.f2501c = new int[]{2131165322, 2131165324, 2131165266, R.drawable.abc_text_cursor_material, 2131165319, 2131165320, 2131165321};
        this.f2502d = new int[]{2131165298, R.drawable.abc_cab_background_internal_bg, 2131165297};
        this.f2503e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        this.f2504f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
    }

    public C0075g(SentryAndroidOptions sentryAndroidOptions) {
        D d9 = new D();
        this.f2499a = null;
        this.f2501c = new ConcurrentHashMap();
        this.f2502d = new WeakHashMap();
        this.f2504f = new ReentrantLock();
        if (C0403z.g("androidx.core.app.FrameMetricsAggregator", sentryAndroidOptions.getLogger())) {
            this.f2499a = new FrameMetricsAggregator();
        }
        this.f2500b = sentryAndroidOptions;
        this.f2503e = d9;
    }

    public C0075g(s sVar, C1443a aVar, C1503a aVar2, C1295e eVar, C1444b bVar, y yVar, C1120d dVar) {
        this.f2499a = sVar;
        this.f2500b = aVar;
        this.f2501c = aVar2;
        this.f2502d = eVar;
        this.f2503e = bVar;
        this.f2504f = yVar;
    }

    public C0075g(g gVar, C0194d dVar, B4.b bVar, B4.b bVar2, C4.e eVar) {
        gVar.a();
        E2.b bVar3 = new E2.b(gVar.f5977a);
        this.f2499a = gVar;
        this.f2500b = dVar;
        this.f2501c = bVar3;
        this.f2502d = bVar;
        this.f2503e = bVar2;
        this.f2504f = eVar;
    }

    public C0075g(BroadcastReceiver.PendingResult pendingResult, Context context, Intent intent) {
        this.f2499a = new android.support.v4.media.f(new C1868e(this, 17));
        this.f2501c = context;
        this.f2502d = intent;
        this.f2503e = pendingResult;
    }
}
