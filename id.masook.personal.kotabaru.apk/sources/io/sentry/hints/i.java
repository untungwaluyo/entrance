package io.sentry.hints;

import B8.e;
import B8.l;
import B8.n;
import F0.d;
import H1.k;
import I4.C0093g;
import I7.m;
import I8.C0101a;
import I8.y;
import J1.z;
import L1.a;
import L7.h;
import L8.g;
import Q1.G;
import Q2.b;
import W1.f;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Path;
import android.media.MediaExtractor;
import android.media.MediaMetadataRetriever;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import b3.C0399x;
import b3.H;
import b4.C0406b;
import com.bumptech.glide.c;
import com.google.android.gms.internal.measurement.C0526b3;
import com.google.android.gms.internal.measurement.C0546f3;
import com.google.android.gms.internal.measurement.C0551g3;
import com.google.android.gms.internal.measurement.C0556h3;
import com.google.android.gms.internal.measurement.C0635x3;
import com.google.android.gms.internal.measurement.C0640y3;
import com.google.android.gms.internal.measurement.C0645z3;
import com.google.android.gms.internal.measurement.Z2;
import com.google.android.gms.internal.measurement.e4;
import com.google.android.gms.internal.measurement.f4;
import com.google.android.gms.internal.measurement.g4;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import d8.C0857a;
import d8.s;
import f3.C0924a;
import f3.C0939p;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import javax.net.ssl.SSLSocket;

public final class i implements l, d, h, a, g, G, b, k, C0924a, f, b4.d, C0399x {

    /* renamed from: b  reason: collision with root package name */
    public static final /* synthetic */ i f18970b = new i(14);

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ i f18971c = new i(17);

    /* renamed from: d  reason: collision with root package name */
    public static volatile i f18972d;

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ i f18973e = new i(20);

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ i f18974f = new i(21);

    /* renamed from: g  reason: collision with root package name */
    public static final /* synthetic */ i f18975g = new i(22);

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ i f18976h = new i(23);

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ i f18977i = new i(24);
    public static final /* synthetic */ i j = new i(25);

    /* renamed from: k  reason: collision with root package name */
    public static final /* synthetic */ i f18978k = new i(26);

    /* renamed from: l  reason: collision with root package name */
    public static final /* synthetic */ i f18979l = new i(27);

    /* renamed from: m  reason: collision with root package name */
    public static final /* synthetic */ i f18980m = new i(28);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18981a;

    public /* synthetic */ i(int i6) {
        this.f18981a = i6;
    }

    public static final boolean r(y yVar) {
        y yVar2 = J8.d.f3230e;
        return !s.v(yVar.b(), ".class", true);
    }

    public static I8.l s(String str) {
        int i6;
        String str2 = str;
        kotlin.jvm.internal.k.f(str2, "<this>");
        byte[] bArr = C0101a.f2873a;
        int length = str.length();
        while (length > 0 && ((r10 = str2.charAt(length - 1)) == '=' || r10 == 10 || r10 == 13 || r10 == ' ' || r10 == 9)) {
            length--;
        }
        int i9 = (int) ((((long) length) * 6) / 8);
        byte[] bArr2 = new byte[i9];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i10 < length) {
                char charAt = str2.charAt(i10);
                if ('A' <= charAt && charAt < '[') {
                    i6 = charAt - 'A';
                } else if ('a' <= charAt && charAt < '{') {
                    i6 = charAt - 'G';
                } else if ('0' > charAt || charAt >= ':') {
                    if (charAt != '+' && charAt != '-') {
                        if (charAt != '/' && charAt != '_') {
                            if (charAt != 10 && charAt != 13 && charAt != ' ' && charAt != 9) {
                                break;
                            }
                            i10++;
                        } else {
                            i6 = 63;
                        }
                    } else {
                        i6 = 62;
                    }
                } else {
                    i6 = charAt + 4;
                }
                int i14 = i6 | (i12 << 6);
                i11++;
                if (i11 % 4 == 0) {
                    bArr2[i13] = (byte) (i14 >> 16);
                    int i15 = i13 + 2;
                    bArr2[i13 + 1] = (byte) (i14 >> 8);
                    i13 += 3;
                    bArr2[i15] = (byte) i14;
                }
                i12 = i14;
                i10++;
            } else {
                int i16 = i11 % 4;
                if (i16 != 1) {
                    if (i16 == 2) {
                        bArr2[i13] = (byte) ((i12 << 12) >> 16);
                        i13 = 1 + i13;
                    } else if (i16 == 3) {
                        int i17 = i12 << 6;
                        int i18 = 1 + i13;
                        bArr2[i13] = (byte) (i17 >> 16);
                        i13 += 2;
                        bArr2[i18] = (byte) (i17 >> 8);
                    }
                    if (i13 != i9) {
                        bArr2 = Arrays.copyOf(bArr2, i13);
                        kotlin.jvm.internal.k.e(bArr2, "copyOf(...)");
                    }
                }
            }
        }
        bArr2 = null;
        if (bArr2 != null) {
            return new I8.l(bArr2);
        }
        return null;
    }

    public static I8.l t(String str) {
        if (str.length() % 2 == 0) {
            int length = str.length() / 2;
            byte[] bArr = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                int i9 = i6 * 2;
                bArr[i6] = (byte) (J8.b.a(str.charAt(i9 + 1)) + (J8.b.a(str.charAt(i9)) << 4));
            }
            return new I8.l(bArr);
        }
        throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
    }

    public static I8.l u(String str) {
        kotlin.jvm.internal.k.f(str, "<this>");
        byte[] bytes = str.getBytes(C0857a.f15772a);
        kotlin.jvm.internal.k.e(bytes, "getBytes(...)");
        I8.l lVar = new I8.l(bytes);
        lVar.f2897c = str;
        return lVar;
    }

    public static Path v(float f9, float f10, float f11, float f12) {
        Path path = new Path();
        path.moveTo(f9, f10);
        path.lineTo(f11, f12);
        return path;
    }

    public static int w(Level level) {
        int intValue = level.intValue();
        if (intValue < 800) {
            if (intValue < 500) {
                return 2;
            }
            return 3;
        } else if (intValue < 900) {
            return 4;
        } else {
            if (intValue < 1000) {
                return 5;
            }
            return 6;
        }
    }

    public static I8.l x(byte[] bArr) {
        I8.l lVar = I8.l.f2894d;
        int length = bArr.length;
        c.d((long) bArr.length, (long) 0, (long) length);
        return new I8.l(m.c0(bArr, 0, length));
    }

    public Object a() {
        switch (this.f18981a) {
            case 20:
                C0551g3 g3Var = (C0551g3) C0546f3.f13538b.f13539a.f5284a;
                return new Boolean(((Boolean) C0556h3.f13552a.b()).booleanValue());
            case 21:
                C0640y3 y3Var = (C0640y3) C0635x3.f13724b.f13725a.f5284a;
                return new Boolean(((Boolean) C0645z3.f13732a.b()).booleanValue());
            case 22:
                List list = H.f8148a;
                f4 f4Var = (f4) e4.f13527b.f13528a.f5284a;
                Boolean bool = (Boolean) g4.f13545b.b();
                bool.getClass();
                return bool;
            case 23:
                List list2 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13470l0.b()).longValue());
            case 24:
                List list3 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13481r.b()).longValue());
            case 25:
                List list4 = H.f8148a;
                Z2.f13404b.get();
                return (String) C0526b3.f13438N.b();
            case 26:
                List list5 = H.f8148a;
                Z2.f13404b.get();
                Long l5 = (Long) C0526b3.f13434J.b();
                l5.getClass();
                return l5;
            case 27:
                List list6 = H.f8148a;
                Z2.f13404b.get();
                return Integer.valueOf((int) ((Long) C0526b3.f13439O.b()).longValue());
            default:
                List list7 = H.f8148a;
                Z2.f13404b.get();
                Long l7 = (Long) C0526b3.f13433I.b();
                l7.getClass();
                return l7;
        }
    }

    public boolean b(SSLSocket sSLSocket) {
        return s.A(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    public void c(Level level, String str) {
        if (level != Level.OFF) {
            Log.println(w(level), "EventBus", str);
        }
    }

    public void d(int i6, Serializable serializable) {
        if (i6 == 6 || i6 == 7 || i6 == 8) {
            Throwable th = (Throwable) serializable;
        }
    }

    public n e(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> cls2 = cls;
        while (!cls2.getSimpleName().equals("OpenSSLSocketImpl")) {
            cls2 = cls2.getSuperclass();
            if (cls2 == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new e(cls2);
    }

    public boolean f(Object obj, File file, H1.h hVar) {
        try {
            d2.b.d(((U1.g) ((U1.c) ((z) obj).get()).f5531a.f5530b).f5548a.f1112d.asReadOnlyBuffer(), file);
            return true;
        } catch (IOException unused) {
            Log.isLoggable("GifEncoder", 5);
            return false;
        }
    }

    public int g(Context context, String str) {
        return Q2.d.a(context, str);
    }

    public /* synthetic */ Object h(D8.a aVar) {
        return AnalyticsConnectorRegistrar.lambda$getComponents$0(aVar);
    }

    public int i(H1.h hVar) {
        return 1;
    }

    public File j(H1.e eVar) {
        return null;
    }

    public void k(MediaMetadataRetriever mediaMetadataRetriever, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaMetadataRetriever.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    public int l(Context context, boolean z9, String str) {
        return Q2.d.d(context, z9, str);
    }

    public void o(MediaExtractor mediaExtractor, Object obj) {
        AssetFileDescriptor assetFileDescriptor = (AssetFileDescriptor) obj;
        mediaExtractor.setDataSource(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
    }

    public /* synthetic */ Object p(C0939p pVar) {
        return null;
    }

    public void q(Level level, String str, Throwable th) {
        if (level != Level.OFF) {
            int w7 = w(level);
            StringBuilder c9 = z.e.c(str, "\n");
            c9.append(Log.getStackTraceString(th));
            Log.println(w7, "EventBus", c9.toString());
        }
    }

    public List y(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (C0406b bVar : componentRegistrar.getComponents()) {
            String str = bVar.f8849a;
            if (str != null) {
                C0093g gVar = new C0093g((Object) str, (Object) bVar, 3);
                bVar = new C0406b(str, bVar.f8850b, bVar.f8851c, bVar.f8852d, bVar.f8853e, gVar, bVar.f8855g);
            }
            arrayList.add(bVar);
        }
        return arrayList;
    }

    public void m(FragmentActivity fragmentActivity) {
    }

    public void n(H1.e eVar, C.c cVar) {
    }
}
