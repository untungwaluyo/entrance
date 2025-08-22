package o7;

import B8.g;
import F7.c;
import S0.b;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.view.Surface;
import b3.C0334A;
import f8.C0958n;
import f8.C0966w;
import h7.C1060a;
import k7.C1373a;
import kotlin.jvm.internal.k;
import n7.C1467a;
import q4.C1613b;
import q7.f;

/* renamed from: o7.b  reason: case insensitive filesystem */
public final class C1510b {

    /* renamed from: a  reason: collision with root package name */
    public final C0958n f21330a = C0966w.a();

    /* renamed from: b  reason: collision with root package name */
    public final C1373a f21331b = new C1373a();

    /* renamed from: c  reason: collision with root package name */
    public C1613b f21332c;

    /* renamed from: d  reason: collision with root package name */
    public Surface f21333d;

    /* renamed from: e  reason: collision with root package name */
    public Camera f21334e;

    /* renamed from: f  reason: collision with root package name */
    public Camera.Parameters f21335f;

    /* renamed from: g  reason: collision with root package name */
    public b f21336g;

    /* renamed from: h  reason: collision with root package name */
    public b f21337h;

    /* renamed from: i  reason: collision with root package name */
    public b f21338i;
    public final C0334A j;

    /* renamed from: k  reason: collision with root package name */
    public final C1060a f21339k;

    public C1510b(C0334A a3, C1060a aVar) {
        k.g(a3, "logger");
        this.j = a3;
        this.f21339k = aVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0160  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0195  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x019b  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object d(o7.C1510b r6, t7.a r7, N7.c r8) {
        /*
            java.lang.String r0 = "auto"
            boolean r1 = r8 instanceof o7.C1509a
            if (r1 == 0) goto L_0x0015
            r1 = r8
            o7.a r1 = (o7.C1509a) r1
            int r2 = r1.f21326e
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0015
            int r2 = r2 - r3
            r1.f21326e = r2
            goto L_0x001a
        L_0x0015:
            o7.a r1 = new o7.a
            r1.<init>(r6, r8)
        L_0x001a:
            java.lang.Object r8 = r1.f21325d
            M7.a r2 = M7.a.f4149a
            int r3 = r1.f21326e
            r4 = 1
            if (r3 == 0) goto L_0x003b
            if (r3 != r4) goto L_0x0033
            t7.a r7 = r1.f21329h
            o7.b r6 = r1.f21328g
            boolean r1 = r8 instanceof H7.h
            if (r1 != 0) goto L_0x002e
            goto L_0x0056
        L_0x002e:
            H7.h r8 = (H7.h) r8
            java.lang.Throwable r6 = r8.f2049a
            throw r6
        L_0x0033:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x003b:
            boolean r3 = r8 instanceof H7.h
            if (r3 != 0) goto L_0x01b5
            b3.A r8 = r6.j
            r8.getClass()
            b3.C0334A.h()
            r1.f21328g = r6
            r1.f21329h = r7
            r1.f21326e = r4
            k7.a r8 = r6.f21331b
            java.lang.Object r8 = r8.j(r1, r7)
            if (r8 != r2) goto L_0x0056
            return r2
        L_0x0056:
            b3.A r8 = r6.j
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "New camera parameters are: "
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            r8.getClass()
            b3.C0334A.g(r1)
            android.hardware.Camera$Parameters r8 = r6.f21335f
            r1 = 0
            java.lang.String r2 = "camera"
            if (r8 == 0) goto L_0x0074
            goto L_0x0081
        L_0x0074:
            android.hardware.Camera r8 = r6.f21334e
            if (r8 == 0) goto L_0x01b1
            android.hardware.Camera$Parameters r8 = r8.getParameters()
            java.lang.String r3 = "camera.parameters"
            kotlin.jvm.internal.k.b(r8, r3)
        L_0x0081:
            java.util.List r3 = u7.C1779a.f23496a
            java.lang.String r3 = "receiver$0"
            kotlin.jvm.internal.k.g(r7, r3)
            s7.d r3 = r7.f23353a
            s7.c r4 = s7.C1725c.f23237e
            boolean r4 = r3.equals(r4)
            java.lang.String r5 = "off"
            if (r4 == 0) goto L_0x0097
            java.lang.String r3 = "on"
            goto L_0x00c0
        L_0x0097:
            s7.c r4 = s7.C1725c.f23236d
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x00a1
            r3 = r5
            goto L_0x00c0
        L_0x00a1:
            s7.c r4 = s7.C1725c.f23234b
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x00ab
            r3 = r0
            goto L_0x00c0
        L_0x00ab:
            s7.c r4 = s7.C1725c.f23238f
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x00b6
            java.lang.String r3 = "torch"
            goto L_0x00c0
        L_0x00b6:
            s7.c r4 = s7.C1725c.f23235c
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x01ab
            java.lang.String r3 = "red-eye"
        L_0x00c0:
            r8.setFlashMode(r3)
            s7.f r3 = r7.f23354b
            s7.e r4 = s7.C1727e.f23243e
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x00d0
            java.lang.String r3 = "edof"
            goto L_0x0110
        L_0x00d0:
            s7.e r4 = s7.C1727e.f23240b
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x00da
            r3 = r0
            goto L_0x0110
        L_0x00da:
            s7.e r4 = s7.C1727e.f23246h
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x00e5
            java.lang.String r3 = "macro"
            goto L_0x0110
        L_0x00e5:
            s7.e r4 = s7.C1727e.f23244f
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x00f0
            java.lang.String r3 = "fixed"
            goto L_0x0110
        L_0x00f0:
            s7.e r4 = s7.C1727e.f23245g
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x00fb
            java.lang.String r3 = "infinity"
            goto L_0x0110
        L_0x00fb:
            s7.e r4 = s7.C1727e.f23242d
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x0106
            java.lang.String r3 = "continuous-video"
            goto L_0x0110
        L_0x0106:
            s7.e r4 = s7.C1727e.f23241c
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x01a5
            java.lang.String r3 = "continuous-picture"
        L_0x0110:
            r8.setFocusMode(r3)
            int r3 = r7.f23355c
            r8.setJpegQuality(r3)
            int r3 = r7.f23356d
            r8.setExposureCompensation(r3)
            s7.b r3 = r7.f23358f
            s7.a r4 = s7.C1723a.f23229b
            boolean r4 = r3.equals(r4)
            if (r4 == 0) goto L_0x0128
            goto L_0x0147
        L_0x0128:
            s7.a r0 = s7.C1723a.f23230c
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x0133
            java.lang.String r0 = "50hz"
            goto L_0x0147
        L_0x0133:
            s7.a r0 = s7.C1723a.f23231d
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x013e
            java.lang.String r0 = "60hz"
            goto L_0x0147
        L_0x013e:
            s7.a r0 = s7.C1723a.f23232e
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x019f
            r0 = r5
        L_0x0147:
            r8.setAntibanding(r0)
            s7.g r0 = r7.f23357e
            int r3 = r0.f23249b
            int r0 = r0.f23248a
            r8.setPreviewFpsRange(r0, r3)
            s7.i r0 = r7.f23361i
            int r3 = r0.f23250a
            int r0 = r0.f23251b
            r8.setPreviewSize(r3, r0)
            java.lang.Integer r0 = r7.f23359g
            if (r0 == 0) goto L_0x0186
            int r0 = r0.intValue()
            java.util.List r3 = u7.C1779a.f23496a
            java.util.Iterator r3 = r3.iterator()
        L_0x016a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x017e
            java.lang.Object r4 = r3.next()
            r5 = r4
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r8.get(r5)
            if (r5 == 0) goto L_0x016a
            goto L_0x017f
        L_0x017e:
            r4 = r1
        L_0x017f:
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L_0x0186
            r8.set(r4, r0)
        L_0x0186:
            s7.i r7 = r7.f23360h
            int r0 = r7.f23250a
            int r7 = r7.f23251b
            r8.setPictureSize(r0, r7)
            r6.f21335f = r8
            android.hardware.Camera r6 = r6.f21334e
            if (r6 == 0) goto L_0x019b
            r6.setParameters(r8)
            H7.r r6 = H7.r.f2055a
            return r6
        L_0x019b:
            kotlin.jvm.internal.k.m(r2)
            throw r1
        L_0x019f:
            A1.a r6 = new A1.a
            r6.<init>()
            throw r6
        L_0x01a5:
            A1.a r6 = new A1.a
            r6.<init>()
            throw r6
        L_0x01ab:
            A1.a r6 = new A1.a
            r6.<init>()
            throw r6
        L_0x01b1:
            kotlin.jvm.internal.k.m(r2)
            throw r1
        L_0x01b5:
            H7.h r8 = (H7.h) r8
            java.lang.Throwable r6 = r8.f2049a
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: o7.C1510b.d(o7.b, t7.a, N7.c):java.lang.Object");
    }

    public final void a(f fVar) {
        int i6;
        int i9;
        int i10;
        String str;
        k.g(fVar, "orientationState");
        this.j.getClass();
        C0334A.h();
        C1060a aVar = this.f21339k;
        b bVar = aVar.f17140c;
        b bVar2 = fVar.f22379a;
        boolean z9 = aVar.f17141d;
        int i11 = bVar2.f5257a;
        int i12 = bVar.f5257a;
        if (z9) {
            i6 = ((i12 - i11) + 360) % 360;
        } else {
            i6 = (i12 + i11) % 360;
        }
        this.f21337h = g.x(360 - i6);
        b bVar3 = fVar.f22380b;
        int i13 = bVar3.f5257a;
        int i14 = bVar.f5257a;
        if (z9) {
            i9 = (360 - ((i14 + i13) % 360)) % 360;
        } else {
            i9 = ((i14 - i13) + 360) % 360;
        }
        this.f21336g = g.x(i9);
        if (z9) {
            i10 = -1;
        } else {
            i10 = 1;
        }
        this.f21338i = g.x((((i10 * i13) + 720) - bVar.f5257a) % 360);
        StringBuilder sb = new StringBuilder("Orientations: ");
        String str2 = E7.b.f1035a;
        sb.append(str2);
        sb.append("Screen orientation (preview) is: ");
        sb.append(bVar3);
        sb.append(". ");
        sb.append(str2);
        sb.append("Camera sensor orientation is always at: ");
        sb.append(bVar);
        sb.append(". ");
        sb.append(str2);
        sb.append("Camera is ");
        if (z9) {
            str = "mirrored.";
        } else {
            str = "not mirrored.";
        }
        sb.append(str);
        C0334A.g(sb.toString());
        StringBuilder sb2 = new StringBuilder("Orientation adjustments: ");
        sb2.append(str2);
        sb2.append("Image orientation will be adjusted by: ");
        b bVar4 = this.f21337h;
        if (bVar4 != null) {
            sb2.append(bVar4.f5257a);
            sb2.append(" degrees. ");
            sb2.append(str2);
            sb2.append("Display orientation will be adjusted by: ");
            b bVar5 = this.f21336g;
            if (bVar5 != null) {
                sb2.append(bVar5.f5257a);
                sb2.append(" degrees. ");
                sb2.append(str2);
                sb2.append("Preview orientation will be adjusted by: ");
                b bVar6 = this.f21338i;
                if (bVar6 != null) {
                    sb2.append(bVar6.f5257a);
                    sb2.append(" degrees.");
                    C0334A.g(sb2.toString());
                    C1613b bVar7 = this.f21332c;
                    if (bVar7 != null) {
                        b bVar8 = this.f21338i;
                        if (bVar8 != null) {
                            bVar7.f22363c = bVar8;
                            Camera camera = this.f21334e;
                            if (camera != null) {
                                b bVar9 = this.f21336g;
                                if (bVar9 != null) {
                                    camera.setDisplayOrientation(bVar9.f5257a);
                                } else {
                                    k.m("displayOrientation");
                                    throw null;
                                }
                            } else {
                                k.m("camera");
                                throw null;
                            }
                        } else {
                            k.m("previewOrientation");
                            throw null;
                        }
                    } else {
                        k.m("previewStream");
                        throw null;
                    }
                } else {
                    k.m("previewOrientation");
                    throw null;
                }
            } else {
                k.m("displayOrientation");
                throw null;
            }
        } else {
            k.m("imageOrientation");
            throw null;
        }
    }

    public final void b(c cVar) {
        k.g(cVar, "preview");
        this.j.getClass();
        C0334A.h();
        Camera camera = this.f21334e;
        if (camera == null) {
            k.m("camera");
            throw null;
        } else if (cVar instanceof F7.b) {
            SurfaceTexture surfaceTexture = ((F7.b) cVar).f1356a;
            camera.setPreviewTexture(surfaceTexture);
            this.f21333d = new Surface(surfaceTexture);
        } else {
            throw new RuntimeException();
        }
    }

    public final void c() {
        this.j.getClass();
        C0334A.h();
        try {
            Camera camera = this.f21334e;
            if (camera != null) {
                camera.startPreview();
            } else {
                k.m("camera");
                throw null;
            }
        } catch (RuntimeException e9) {
            StringBuilder sb = new StringBuilder("Failed to start preview for camera with lens position: ");
            C1060a aVar = this.f21339k;
            sb.append(aVar.f17139b);
            sb.append(" and id: ");
            sb.append(aVar.f17138a);
            throw new C1467a(e9, sb.toString());
        }
    }
}
