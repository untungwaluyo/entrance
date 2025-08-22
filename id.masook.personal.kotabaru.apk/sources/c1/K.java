package c1;

import A1.c;
import C0.a;
import H7.p;
import I7.n;
import I7.o;
import L7.d;
import L7.f;
import V7.l;
import a8.C0273c;
import android.graphics.drawable.Drawable;
import android.hardware.Camera;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.session.i;
import android.view.View;
import android.widget.CompoundButton;
import b8.C0420h;
import com.facebook.stetho.server.http.HttpHeaders;
import com.google.android.gms.internal.measurement.A1;
import com.google.android.gms.internal.measurement.Y1;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import f.C0882a;
import f7.C0943a;
import f8.C0969z;
import f8.r;
import g7.C1010a;
import g7.b;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import k8.g;
import kotlin.jvm.internal.k;
import q8.C1617A;
import q8.C1622F;
import q8.C1654t;
import q8.C1659y;
import q8.C1660z;
import s7.C1729g;
import s7.C1731i;
import s7.m;
import s7.q;
import y.C1860l;
import z.e;

public abstract class K {

    /* renamed from: a  reason: collision with root package name */
    public static Field f8992a;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f8993b;

    public static String C(Y1 y12) {
        StringBuilder sb = new StringBuilder(y12.c());
        for (int i6 = 0; i6 < y12.c(); i6++) {
            byte a3 = y12.a(i6);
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

    public static C1860l a(C0969z zVar) {
        return A1.j(new a(zVar, 0));
    }

    public static void b(String str, boolean z9) {
        if (!z9) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void c(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static void d(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final void e(int i6, int i9) {
        String str;
        if (i6 <= 0 || i9 <= 0) {
            if (i6 != i9) {
                str = "Both size " + i6 + " and step " + i9 + " must be greater than zero.";
            } else {
                str = c.g(i6, "size ", " must be greater than zero.");
            }
            throw new IllegalArgumentException(str.toString());
        }
    }

    public static C1660z h(String str, String str2, C1622F f9) {
        StringBuilder b9 = e.b("form-data; name=");
        C1659y yVar = C1617A.f22382f;
        i.b(b9, str);
        if (str2 != null) {
            b9.append("; filename=");
            i.b(b9, str2);
        }
        String sb = b9.toString();
        Y1.e eVar = new Y1.e(2);
        eVar.d("Content-Disposition", sb);
        C1654t e9 = eVar.e();
        if (e9.a(HttpHeaders.CONTENT_TYPE) != null) {
            throw new IllegalArgumentException("Unexpected header: Content-Type");
        } else if (e9.a(HttpHeaders.CONTENT_LENGTH) == null) {
            return new C1660z(e9, f9);
        } else {
            throw new IllegalArgumentException("Unexpected header: Content-Length");
        }
    }

    public static final Set i(List list, l lVar) {
        ArrayList arrayList = new ArrayList();
        for (Object invoke : list) {
            Object invoke2 = lVar.invoke(invoke);
            if (invoke2 != null) {
                arrayList.add(invoke2);
            }
        }
        return n.s0(arrayList);
    }

    public static Drawable j(CompoundButton compoundButton) {
        if (Build.VERSION.SDK_INT >= 23) {
            return K.a.b(compoundButton);
        }
        if (!f8993b) {
            try {
                Field declaredField = CompoundButton.class.getDeclaredField("mButtonDrawable");
                f8992a = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f8993b = true;
        }
        Field field = f8992a;
        if (field != null) {
            try {
                return (Drawable) field.get(compoundButton);
            } catch (IllegalAccessException unused2) {
                f8992a = null;
            }
        }
        return null;
    }

    public static final C0943a k(Camera camera) {
        Camera.Parameters parameters = camera.getParameters();
        k.b(parameters, "parameters");
        m mVar = new m(parameters);
        C0420h[] hVarArr = m.f23257o;
        C0420h hVar = hVarArr[6];
        q qVar = (q) mVar.f23264g.getValue();
        C0420h hVar2 = hVarArr[0];
        Set i6 = i((List) mVar.f23258a.getValue(), C1010a.f16794i);
        C0420h hVar3 = hVarArr[1];
        Set i9 = i((List) mVar.f23259b.getValue(), C1010a.j);
        C0420h hVar4 = hVarArr[11];
        int intValue = ((Number) mVar.f23268l.getValue()).intValue();
        C0420h hVar5 = hVarArr[7];
        boolean booleanValue = ((Boolean) mVar.f23265h.getValue()).booleanValue();
        C0420h hVar6 = hVarArr[12];
        int intValue2 = ((Number) mVar.f23269m.getValue()).intValue();
        C0420h hVar7 = hVarArr[9];
        C0273c cVar = (C0273c) mVar.j.getValue();
        C0420h hVar8 = hVarArr[10];
        C0273c cVar2 = (C0273c) mVar.f23267k.getValue();
        C0420h hVar9 = hVarArr[8];
        Set i10 = i((List) mVar.f23266i.getValue(), b.f16796a);
        C0420h hVar10 = hVarArr[5];
        Set s02 = n.s0((List) mVar.f23263f.getValue());
        C0420h hVar11 = hVarArr[4];
        ArrayList arrayList = new ArrayList();
        for (Iterator it = ((List) mVar.f23262e.getValue()).iterator(); it.hasNext(); it = it) {
            int[] iArr = (int[]) it.next();
            k.g(iArr, "it");
            arrayList.add(new C1729g(iArr[0], iArr[1]));
        }
        Set s03 = n.s0(arrayList);
        C0420h hVar12 = hVarArr[3];
        Set r7 = r((List) mVar.f23261d.getValue());
        C0420h hVar13 = hVarArr[2];
        return new C0943a(qVar, i6, i9, booleanValue, intValue, intValue2, cVar, cVar2, s03, i10, r7, r((List) mVar.f23260c.getValue()), s02);
    }

    public static Set l() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", new Class[0]).invoke((Object) null, new Object[0]);
            if (invoke == null) {
                return Collections.emptySet();
            }
            Set<Object> set = (Set) invoke;
            for (Object obj : set) {
                if (!(obj instanceof int[])) {
                    return Collections.emptySet();
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.emptySet();
        }
    }

    public static Object m(String str, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 34) {
            return R.a.b(str, bundle);
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (C0882a.class.isInstance(parcelable)) {
            return parcelable;
        }
        return null;
    }

    public static d p(d dVar) {
        N7.c cVar;
        d dVar2;
        k.f(dVar, "<this>");
        if (dVar instanceof N7.c) {
            cVar = (N7.c) dVar;
        } else {
            cVar = null;
        }
        if (cVar == null) {
            return dVar;
        }
        d dVar3 = cVar.f4371c;
        if (dVar3 != null) {
            return dVar3;
        }
        f fVar = (f) cVar.getContext().u(L7.e.f3821a);
        if (fVar != null) {
            dVar2 = new g((r) fVar, cVar);
        } else {
            dVar2 = cVar;
        }
        cVar.f4371c = dVar2;
        return dVar2;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [H7.d, H7.s, java.lang.Object] */
    public static H7.d q(V7.a aVar) {
        p pVar = p.f2054a;
        ? obj = new Object();
        obj.f2056a = aVar;
        obj.f2057b = pVar;
        return obj;
    }

    public static final Set r(List list) {
        ArrayList arrayList = new ArrayList(o.L(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Camera.Size size = (Camera.Size) it.next();
            k.g(size, "receiver$0");
            arrayList.add(new C1731i(size.width, size.height));
        }
        return n.s0(arrayList);
    }

    public static ConcurrentHashMap s(Map map) {
        if (map == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!(entry.getKey() == null || entry.getValue() == null)) {
                concurrentHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return concurrentHashMap;
    }

    public abstract void A(View view, float f9, float f10);

    public abstract boolean B(View view, int i6);

    public abstract int f(View view, int i6);

    public abstract int g(View view, int i6);

    public int n(View view) {
        return 0;
    }

    public int o() {
        return 0;
    }

    public abstract void y(int i6);

    public abstract void z(View view, int i6, int i9);

    public void u() {
    }

    public void w() {
    }

    public void v(FloatingActionButton floatingActionButton) {
    }

    public void t(int i6, int i9) {
    }

    public void x(View view, int i6) {
    }
}
