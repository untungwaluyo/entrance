package X0;

import B4.a;
import I7.o;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import b4.d;
import c1.C0436e;
import c1.C0443l;
import c1.H;
import c1.I;
import c1.J;
import c4.C0458k;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import f.C0882a;
import f.b;
import f3.C0928e;
import id.masook.masookpersonal.ui.MainActivity;
import io.sentry.C1225l1;
import io.sentry.C1226m;
import io.sentry.C1237p1;
import io.sentry.C1248r0;
import io.sentry.C1273z1;
import io.sentry.V;
import io.sentry.protocol.t;
import io.sentry.util.c;
import io.sentry.util.h;
import io.sentry.v2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.k;
import l1.p;
import l1.q;
import w.C1807a;

public final /* synthetic */ class l implements m, a, d, C0928e, C1248r0, C1225l1, c, C1237p1, b, l4.b {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6327a;

    public /* synthetic */ l(int i6) {
        this.f6327a = i6;
    }

    private final void l(B4.b bVar) {
    }

    public void a(v2 v2Var) {
    }

    /* JADX WARNING: type inference failed for: r6v5, types: [java.lang.Object, k4.e0] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(android.util.JsonReader r12) {
        /*
            r11 = this;
            r0 = 0
            r1 = -1
            java.lang.String r2 = "Missing required properties:"
            r3 = 0
            r4 = 2
            r5 = 1
            int r6 = r11.f6327a
            switch(r6) {
                case 27: goto L_0x017a;
                case 28: goto L_0x0107;
                default: goto L_0x000c;
            }
        L_0x000c:
            k4.e0 r6 = new k4.e0
            r6.<init>()
            r12.beginObject()
        L_0x0014:
            boolean r7 = r12.hasNext()
            if (r7 == 0) goto L_0x00ff
            java.lang.String r7 = r12.nextName()
            r7.getClass()
            int r8 = r7.hashCode()
            switch(r8) {
                case -1536268810: goto L_0x004b;
                case -1027290370: goto L_0x0040;
                case 1098747284: goto L_0x0035;
                case 1124454216: goto L_0x002a;
                default: goto L_0x0028;
            }
        L_0x0028:
            r7 = -1
            goto L_0x0055
        L_0x002a:
            java.lang.String r8 = "parameterValue"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x0033
            goto L_0x0028
        L_0x0033:
            r7 = 3
            goto L_0x0055
        L_0x0035:
            java.lang.String r8 = "rolloutVariant"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x003e
            goto L_0x0028
        L_0x003e:
            r7 = 2
            goto L_0x0055
        L_0x0040:
            java.lang.String r8 = "templateVersion"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x0049
            goto L_0x0028
        L_0x0049:
            r7 = 1
            goto L_0x0055
        L_0x004b:
            java.lang.String r8 = "parameterKey"
            boolean r7 = r7.equals(r8)
            if (r7 != 0) goto L_0x0054
            goto L_0x0028
        L_0x0054:
            r7 = 0
        L_0x0055:
            switch(r7) {
                case 0: goto L_0x00ed;
                case 1: goto L_0x00df;
                case 2: goto L_0x006d;
                case 3: goto L_0x005c;
                default: goto L_0x0058;
            }
        L_0x0058:
            r12.skipValue()
            goto L_0x0014
        L_0x005c:
            java.lang.String r7 = r12.nextString()
            if (r7 == 0) goto L_0x0065
            r6.f20083c = r7
            goto L_0x0014
        L_0x0065:
            java.lang.NullPointerException r12 = new java.lang.NullPointerException
            java.lang.String r0 = "Null parameterValue"
            r12.<init>(r0)
            throw r12
        L_0x006d:
            r12.beginObject()
            r7 = r3
            r8 = r7
        L_0x0072:
            boolean r9 = r12.hasNext()
            if (r9 == 0) goto L_0x00b1
            java.lang.String r9 = r12.nextName()
            r9.getClass()
            java.lang.String r10 = "variantId"
            boolean r10 = r9.equals(r10)
            if (r10 != 0) goto L_0x00a2
            java.lang.String r10 = "rolloutId"
            boolean r9 = r9.equals(r10)
            if (r9 != 0) goto L_0x0093
            r12.skipValue()
            goto L_0x0072
        L_0x0093:
            java.lang.String r7 = r12.nextString()
            if (r7 == 0) goto L_0x009a
            goto L_0x0072
        L_0x009a:
            java.lang.NullPointerException r12 = new java.lang.NullPointerException
            java.lang.String r0 = "Null rolloutId"
            r12.<init>(r0)
            throw r12
        L_0x00a2:
            java.lang.String r8 = r12.nextString()
            if (r8 == 0) goto L_0x00a9
            goto L_0x0072
        L_0x00a9:
            java.lang.NullPointerException r12 = new java.lang.NullPointerException
            java.lang.String r0 = "Null variantId"
            r12.<init>(r0)
            throw r12
        L_0x00b1:
            r12.endObject()
            if (r7 == 0) goto L_0x00c2
            if (r8 != 0) goto L_0x00b9
            goto L_0x00c2
        L_0x00b9:
            k4.g0 r9 = new k4.g0
            r9.<init>(r7, r8)
            r6.f20081a = r9
            goto L_0x0014
        L_0x00c2:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            if (r7 != 0) goto L_0x00ce
            java.lang.String r0 = " rolloutId"
            r12.append(r0)
        L_0x00ce:
            if (r8 != 0) goto L_0x00d5
            java.lang.String r0 = " variantId"
            r12.append(r0)
        L_0x00d5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r12 = android.support.v4.media.session.h.q(r12, r2)
            r0.<init>(r12)
            throw r0
        L_0x00df:
            long r7 = r12.nextLong()
            r6.f20084d = r7
            byte r7 = r6.f20085e
            r7 = r7 | r5
            byte r7 = (byte) r7
            r6.f20085e = r7
            goto L_0x0014
        L_0x00ed:
            java.lang.String r7 = r12.nextString()
            if (r7 == 0) goto L_0x00f7
            r6.f20082b = r7
            goto L_0x0014
        L_0x00f7:
            java.lang.NullPointerException r12 = new java.lang.NullPointerException
            java.lang.String r0 = "Null parameterKey"
            r12.<init>(r0)
            throw r12
        L_0x00ff:
            r12.endObject()
            k4.f0 r12 = r6.a()
            return r12
        L_0x0107:
            r12.beginObject()
            r0 = r3
        L_0x010b:
            boolean r1 = r12.hasNext()
            if (r1 == 0) goto L_0x014f
            java.lang.String r1 = r12.nextName()
            r1.getClass()
            java.lang.String r5 = "filename"
            boolean r5 = r1.equals(r5)
            if (r5 != 0) goto L_0x013f
            java.lang.String r5 = "contents"
            boolean r1 = r1.equals(r5)
            if (r1 != 0) goto L_0x012c
            r12.skipValue()
            goto L_0x010b
        L_0x012c:
            java.lang.String r0 = r12.nextString()
            byte[] r0 = android.util.Base64.decode(r0, r4)
            if (r0 == 0) goto L_0x0137
            goto L_0x010b
        L_0x0137:
            java.lang.NullPointerException r12 = new java.lang.NullPointerException
            java.lang.String r0 = "Null contents"
            r12.<init>(r0)
            throw r12
        L_0x013f:
            java.lang.String r1 = r12.nextString()
            if (r1 == 0) goto L_0x0147
            r3 = r1
            goto L_0x010b
        L_0x0147:
            java.lang.NullPointerException r12 = new java.lang.NullPointerException
            java.lang.String r0 = "Null filename"
            r12.<init>(r0)
            throw r12
        L_0x014f:
            r12.endObject()
            if (r3 == 0) goto L_0x015d
            if (r0 != 0) goto L_0x0157
            goto L_0x015d
        L_0x0157:
            k4.H r12 = new k4.H
            r12.<init>(r3, r0)
            return r12
        L_0x015d:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            if (r3 != 0) goto L_0x0169
            java.lang.String r1 = " filename"
            r12.append(r1)
        L_0x0169:
            if (r0 != 0) goto L_0x0170
            java.lang.String r0 = " contents"
            r12.append(r0)
        L_0x0170:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r12 = android.support.v4.media.session.h.q(r12, r2)
            r0.<init>(r12)
            throw r0
        L_0x017a:
            r12.beginObject()
            r6 = r3
            r7 = r6
        L_0x017f:
            boolean r8 = r12.hasNext()
            if (r8 == 0) goto L_0x01e9
            java.lang.String r8 = r12.nextName()
            r8.getClass()
            int r9 = r8.hashCode()
            switch(r9) {
                case -609862170: goto L_0x01ab;
                case 3002454: goto L_0x01a0;
                case 230943785: goto L_0x0195;
                default: goto L_0x0193;
            }
        L_0x0193:
            r8 = -1
            goto L_0x01b5
        L_0x0195:
            java.lang.String r9 = "buildId"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x019e
            goto L_0x0193
        L_0x019e:
            r8 = 2
            goto L_0x01b5
        L_0x01a0:
            java.lang.String r9 = "arch"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x01a9
            goto L_0x0193
        L_0x01a9:
            r8 = 1
            goto L_0x01b5
        L_0x01ab:
            java.lang.String r9 = "libraryName"
            boolean r8 = r8.equals(r9)
            if (r8 != 0) goto L_0x01b4
            goto L_0x0193
        L_0x01b4:
            r8 = 0
        L_0x01b5:
            switch(r8) {
                case 0: goto L_0x01da;
                case 1: goto L_0x01cb;
                case 2: goto L_0x01bc;
                default: goto L_0x01b8;
            }
        L_0x01b8:
            r12.skipValue()
            goto L_0x017f
        L_0x01bc:
            java.lang.String r7 = r12.nextString()
            if (r7 == 0) goto L_0x01c3
            goto L_0x017f
        L_0x01c3:
            java.lang.NullPointerException r12 = new java.lang.NullPointerException
            java.lang.String r0 = "Null buildId"
            r12.<init>(r0)
            throw r12
        L_0x01cb:
            java.lang.String r3 = r12.nextString()
            if (r3 == 0) goto L_0x01d2
            goto L_0x017f
        L_0x01d2:
            java.lang.NullPointerException r12 = new java.lang.NullPointerException
            java.lang.String r0 = "Null arch"
            r12.<init>(r0)
            throw r12
        L_0x01da:
            java.lang.String r6 = r12.nextString()
            if (r6 == 0) goto L_0x01e1
            goto L_0x017f
        L_0x01e1:
            java.lang.NullPointerException r12 = new java.lang.NullPointerException
            java.lang.String r0 = "Null libraryName"
            r12.<init>(r0)
            throw r12
        L_0x01e9:
            r12.endObject()
            if (r3 == 0) goto L_0x01f9
            if (r6 == 0) goto L_0x01f9
            if (r7 != 0) goto L_0x01f3
            goto L_0x01f9
        L_0x01f3:
            k4.E r12 = new k4.E
            r12.<init>(r3, r6, r7)
            return r12
        L_0x01f9:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            if (r3 != 0) goto L_0x0205
            java.lang.String r0 = " arch"
            r12.append(r0)
        L_0x0205:
            if (r6 != 0) goto L_0x020c
            java.lang.String r0 = " libraryName"
            r12.append(r0)
        L_0x020c:
            if (r7 != 0) goto L_0x0213
            java.lang.String r0 = " buildId"
            r12.append(r0)
        L_0x0213:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r12 = android.support.v4.media.session.h.q(r12, r2)
            r0.<init>(r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X0.l.b(android.util.JsonReader):java.lang.Object");
    }

    public void c(V v9) {
        switch (this.f6327a) {
            case 21:
                k.f(v9, "it");
                v9.g(t.f19249b);
                return;
            default:
                v9.m(new C0.a(v9, 27));
                return;
        }
    }

    public ArrayList d(Object obj) {
        C0443l lVar;
        H h5;
        ArrayList arrayList;
        long j;
        long j5;
        boolean z9;
        boolean z10;
        List<p> list = (List) obj;
        if (list == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(o.L(list));
        for (p pVar : list) {
            ArrayList arrayList3 = pVar.f20382q;
            if (!arrayList3.isEmpty()) {
                lVar = (C0443l) arrayList3.get(0);
            } else {
                lVar = C0443l.f9036c;
            }
            C0443l lVar2 = lVar;
            UUID fromString = UUID.fromString(pVar.f20367a);
            k.e(fromString, "fromString(id)");
            HashSet hashSet = new HashSet(pVar.f20381p);
            long j9 = pVar.f20371e;
            int i6 = (j9 > 0 ? 1 : (j9 == 0 ? 0 : -1));
            if (i6 != 0) {
                h5 = new H(j9, pVar.f20372f);
            } else {
                h5 = null;
            }
            I i9 = I.f8974a;
            int i10 = pVar.f20374h;
            long j10 = pVar.f20370d;
            I i11 = pVar.f20368b;
            if (i11 == i9) {
                l lVar3 = q.f20383y;
                if (i11 != i9 || i10 <= 0) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                if (i6 != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                arrayList = arrayList2;
                j = j10;
                j5 = O2.a.a(z9, i10, pVar.f20375i, pVar.j, pVar.f20376k, pVar.f20377l, z10, j, pVar.f20372f, j9, pVar.f20379n);
            } else {
                arrayList = arrayList2;
                j = j10;
                j5 = Long.MAX_VALUE;
            }
            long j11 = j5;
            C0436e eVar = pVar.f20373g;
            arrayList.add(new J(fromString, pVar.f20368b, hashSet, pVar.f20369c, lVar2, i10, pVar.f20378m, eVar, j, h5, j11, pVar.f20380o));
            arrayList2 = arrayList;
        }
        return arrayList2;
    }

    public void e(Object obj) {
        int i6 = MainActivity.f17631U;
        k.f((C0882a) obj, "it");
    }

    public void f(B4.b bVar) {
        switch (this.f6327a) {
            case 2:
                return;
            default:
                bVar.get().getClass();
                throw new ClassCastException();
        }
    }

    public Object g() {
        boolean z9;
        switch (this.f6327a) {
            case 11:
                return new C1273z1();
            case 12:
                byte[] bArr = new byte[8];
                h.a().b(bArr);
                byte b9 = (byte) (bArr[6] & 15);
                bArr[6] = b9;
                bArr[6] = (byte) (b9 | 64);
                long j = 0;
                for (int i6 = 0; i6 < 8; i6++) {
                    j = (j << 8) | ((long) (bArr[i6] & 255));
                }
                char[] cArr = new char[16];
                io.sentry.util.k.a(cArr, j);
                return new String(cArr);
            case 18:
                try {
                    ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                    ActivityManager.getMyMemoryState(runningAppProcessInfo);
                    if (runningAppProcessInfo.importance == 100) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    return Boolean.valueOf(z9);
                } catch (Throwable unused) {
                    return Boolean.FALSE;
                }
            case 22:
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                for (io.sentry.clientreport.d dVar : io.sentry.clientreport.d.values()) {
                    for (C1226m category : C1226m.values()) {
                        concurrentHashMap.put(new io.sentry.clientreport.c(dVar.getReason(), category.getCategory()), new AtomicLong(0));
                    }
                }
                return Collections.unmodifiableMap(concurrentHashMap);
            default:
                return C1807a.m();
        }
    }

    public Object h(D8.a aVar) {
        switch (this.f6327a) {
            case 3:
                return (ScheduledExecutorService) ExecutorsRegistrar.f14311a.get();
            case 4:
                return (ScheduledExecutorService) ExecutorsRegistrar.f14313c.get();
            case 5:
                return (ScheduledExecutorService) ExecutorsRegistrar.f14312b.get();
            default:
                b4.l lVar = ExecutorsRegistrar.f14311a;
                return C0458k.f9105a;
        }
    }

    public Object i() {
        return null;
    }

    public void j(k kVar, n nVar) {
        switch (this.f6327a) {
            case 0:
                kVar.d();
                return;
            default:
                kVar.e();
                return;
        }
    }

    public Object k(Context context) {
        switch (this.f6327a) {
            case 15:
                try {
                    ApplicationInfo applicationInfo = context.getApplicationInfo();
                    int i6 = applicationInfo.labelRes;
                    if (i6 != 0) {
                        return context.getString(i6);
                    }
                    CharSequence charSequence = applicationInfo.nonLocalizedLabel;
                    if (charSequence != null) {
                        return charSequence.toString();
                    }
                    return context.getPackageManager().getApplicationLabel(applicationInfo).toString();
                } catch (Throwable unused) {
                    return null;
                }
            case 16:
                try {
                    return context.getPackageManager().getApplicationInfo(context.getPackageName(), PackageManager.ApplicationInfoFlags.of(128));
                } catch (Throwable unused2) {
                    return null;
                }
            case 17:
                try {
                    return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
                } catch (Throwable unused3) {
                    return null;
                }
            case 19:
                try {
                    return context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0));
                } catch (Throwable unused4) {
                    return null;
                }
            default:
                try {
                    return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                } catch (Throwable unused5) {
                    return null;
                }
        }
    }

    public void o(Exception exc) {
    }
}
