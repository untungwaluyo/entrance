package x1;

import B1.j;
import B1.k;
import B1.m;
import D8.a;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import io.sentry.internal.debugmeta.c;
import java.util.HashMap;
import p1.u;
import p1.w;
import p1.y;
import q1.C1603a;
import s1.h;
import s1.r;

public final class d extends b {

    /* renamed from: D  reason: collision with root package name */
    public final C1603a f23997D = new C1603a(3, 0);

    /* renamed from: E  reason: collision with root package name */
    public final Rect f23998E = new Rect();

    /* renamed from: F  reason: collision with root package name */
    public final Rect f23999F = new Rect();

    /* renamed from: G  reason: collision with root package name */
    public final RectF f24000G = new RectF();

    /* renamed from: H  reason: collision with root package name */
    public final w f24001H;

    /* renamed from: I  reason: collision with root package name */
    public r f24002I;

    /* renamed from: J  reason: collision with root package name */
    public r f24003J;

    /* renamed from: K  reason: collision with root package name */
    public final h f24004K;

    /* renamed from: L  reason: collision with root package name */
    public k f24005L;

    /* renamed from: M  reason: collision with root package name */
    public j f24006M;

    public d(u uVar, e eVar) {
        super(uVar, eVar);
        w wVar;
        p1.h hVar = uVar.f22067a;
        if (hVar == null) {
            wVar = null;
        } else {
            wVar = (w) ((HashMap) hVar.c()).get(eVar.f24013g);
        }
        this.f24001H = wVar;
        a aVar = this.f23977p.x;
        if (aVar != null) {
            this.f24004K = new h(this, this, aVar);
        }
    }

    public final void a(RectF rectF, Matrix matrix, boolean z9) {
        super.a(rectF, matrix, z9);
        w wVar = this.f24001H;
        if (wVar != null) {
            float c9 = m.c();
            boolean z10 = this.f23976o.f22078m;
            int i6 = wVar.f22094b;
            int i9 = wVar.f22093a;
            if (z10) {
                rectF.set(0.0f, 0.0f, ((float) i9) * c9, ((float) i6) * c9);
            } else {
                Bitmap s3 = s();
                if (s3 != null) {
                    rectF.set(0.0f, 0.0f, ((float) s3.getWidth()) * c9, ((float) s3.getHeight()) * c9);
                } else {
                    rectF.set(0.0f, 0.0f, ((float) i9) * c9, ((float) i6) * c9);
                }
            }
            this.f23975n.mapRect(rectF);
        }
    }

    public final void f(ColorFilter colorFilter, c cVar) {
        super.f(colorFilter, cVar);
        if (colorFilter == y.f22104F) {
            this.f24002I = new r(cVar, (Object) null);
        } else if (colorFilter == y.f22107I) {
            this.f24003J = new r(cVar, (Object) null);
        } else {
            h hVar = this.f24004K;
            if (colorFilter == 5 && hVar != null) {
                hVar.f23151c.j(cVar);
            } else if (colorFilter == y.f22100B && hVar != null) {
                hVar.c(cVar);
            } else if (colorFilter == y.f22101C && hVar != null) {
                hVar.f23153e.j(cVar);
            } else if (colorFilter == y.f22102D && hVar != null) {
                hVar.f23154f.j(cVar);
            } else if (colorFilter == y.f22103E && hVar != null) {
                hVar.f23155g.j(cVar);
            }
        }
    }

    public final void k(Canvas canvas, Matrix matrix, int i6, B1.a aVar) {
        w wVar;
        Bitmap s3 = s();
        if (s3 != null && !s3.isRecycled() && (wVar = this.f24001H) != null) {
            float c9 = m.c();
            C1603a aVar2 = this.f23997D;
            aVar2.setAlpha(i6);
            r rVar = this.f24002I;
            if (rVar != null) {
                aVar2.setColorFilter((ColorFilter) rVar.e());
            }
            h hVar = this.f24004K;
            if (hVar != null) {
                aVar = hVar.a(matrix, i6);
            }
            int width = s3.getWidth();
            int height = s3.getHeight();
            Rect rect = this.f23998E;
            boolean z9 = false;
            rect.set(0, 0, width, height);
            boolean z10 = this.f23976o.f22078m;
            Rect rect2 = this.f23999F;
            if (z10) {
                rect2.set(0, 0, (int) (((float) wVar.f22093a) * c9), (int) (((float) wVar.f22094b) * c9));
            } else {
                rect2.set(0, 0, (int) (((float) s3.getWidth()) * c9), (int) (((float) s3.getHeight()) * c9));
            }
            if (aVar != null) {
                z9 = true;
            }
            if (z9) {
                if (this.f24005L == null) {
                    this.f24005L = new k();
                }
                if (this.f24006M == null) {
                    this.f24006M = new j(0, false);
                }
                j jVar = this.f24006M;
                jVar.f359a = 255;
                jVar.f360b = null;
                aVar.getClass();
                B1.a aVar3 = new B1.a(aVar);
                jVar.f360b = aVar3;
                aVar3.b(i6);
                RectF rectF = this.f24000G;
                rectF.set((float) rect2.left, (float) rect2.top, (float) rect2.right, (float) rect2.bottom);
                matrix.mapRect(rectF);
                canvas = this.f24005L.e(canvas, rectF, this.f24006M);
            }
            canvas.save();
            canvas.concat(matrix);
            canvas.drawBitmap(s3, rect, rect2, aVar2);
            if (z9) {
                this.f24005L.c();
                if (this.f24005L.f365c == 4) {
                    return;
                }
            }
            canvas.restore();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002b, code lost:
        if (r4 == r2) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0020, code lost:
        if (r2 == null) goto L_0x0030;
     */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0150 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0151  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap s() {
        /*
            r15 = this;
            s1.r r0 = r15.f24003J
            if (r0 == 0) goto L_0x000d
            java.lang.Object r0 = r0.e()
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            if (r0 == 0) goto L_0x000d
            return r0
        L_0x000d:
            x1.e r0 = r15.f23977p
            java.lang.String r0 = r0.f24013g
            p1.u r1 = r15.f23976o
            t1.a r2 = r1.f22073g
            r3 = 0
            if (r2 == 0) goto L_0x0030
            android.content.Context r4 = r1.getContext()
            android.content.Context r2 = r2.f23342a
            if (r4 != 0) goto L_0x0023
            if (r2 != 0) goto L_0x002e
            goto L_0x0030
        L_0x0023:
            boolean r5 = r2 instanceof android.app.Application
            if (r5 == 0) goto L_0x002b
            android.content.Context r4 = r4.getApplicationContext()
        L_0x002b:
            if (r4 != r2) goto L_0x002e
            goto L_0x0030
        L_0x002e:
            r1.f22073g = r3
        L_0x0030:
            t1.a r2 = r1.f22073g
            if (r2 != 0) goto L_0x0047
            t1.a r2 = new t1.a
            android.graphics.drawable.Drawable$Callback r4 = r1.getCallback()
            java.lang.String r5 = r1.f22074h
            p1.h r6 = r1.f22067a
            java.util.Map r6 = r6.c()
            r2.<init>(r4, r5, r6)
            r1.f22073g = r2
        L_0x0047:
            t1.a r1 = r1.f22073g
            if (r1 == 0) goto L_0x014d
            java.lang.String r2 = r1.f23343b
            java.util.Map r4 = r1.f23344c
            java.lang.Object r4 = r4.get(r0)
            p1.w r4 = (p1.w) r4
            if (r4 != 0) goto L_0x0059
            goto L_0x014d
        L_0x0059:
            android.graphics.Bitmap r5 = r4.f22098f
            if (r5 == 0) goto L_0x005f
            goto L_0x014e
        L_0x005f:
            android.content.Context r5 = r1.f23342a
            if (r5 != 0) goto L_0x0065
            goto L_0x014d
        L_0x0065:
            android.graphics.BitmapFactory$Options r6 = new android.graphics.BitmapFactory$Options
            r6.<init>()
            r7 = 1
            r6.inScaled = r7
            r8 = 160(0xa0, float:2.24E-43)
            r6.inDensity = r8
            java.lang.String r8 = "data:"
            java.lang.String r9 = r4.f22096d
            boolean r8 = r9.startsWith(r8)
            java.lang.String r10 = "`."
            java.lang.String r11 = "Unable to decode image `"
            java.lang.String r12 = "` is null."
            java.lang.String r13 = "Decoded image `"
            int r14 = r4.f22094b
            int r4 = r4.f22093a
            if (r8 == 0) goto L_0x00ec
            java.lang.String r8 = "base64,"
            int r8 = r9.indexOf(r8)
            if (r8 <= 0) goto L_0x00ec
            r2 = 44
            int r2 = r9.indexOf(r2)     // Catch:{ IllegalArgumentException -> 0x00e5 }
            int r2 = r2 + r7
            java.lang.String r2 = r9.substring(r2)     // Catch:{ IllegalArgumentException -> 0x00e5 }
            r5 = 0
            byte[] r2 = android.util.Base64.decode(r2, r5)     // Catch:{ IllegalArgumentException -> 0x00e5 }
            int r7 = r2.length     // Catch:{ IllegalArgumentException -> 0x00d1 }
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeByteArray(r2, r5, r7, r6)     // Catch:{ IllegalArgumentException -> 0x00d1 }
            if (r2 != 0) goto L_0x00ba
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r13)
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = r1.toString()
            B1.c.b(r0)
            goto L_0x014d
        L_0x00ba:
            android.graphics.Bitmap r5 = B1.m.d(r2, r4, r14)
            java.lang.Object r2 = t1.a.f23341d
            monitor-enter(r2)
            java.util.Map r1 = r1.f23344c     // Catch:{ all -> 0x00ce }
            java.lang.Object r0 = r1.get(r0)     // Catch:{ all -> 0x00ce }
            p1.w r0 = (p1.w) r0     // Catch:{ all -> 0x00ce }
            r0.f22098f = r5     // Catch:{ all -> 0x00ce }
            monitor-exit(r2)     // Catch:{ all -> 0x00ce }
            goto L_0x014e
        L_0x00ce:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x00ce }
            throw r0
        L_0x00d1:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r11)
            r2.append(r0)
            r2.append(r10)
            java.lang.String r0 = r2.toString()
            B1.c.c(r0, r1)
            goto L_0x014d
        L_0x00e5:
            r0 = move-exception
            java.lang.String r1 = "data URL did not have correct base64 format."
            B1.c.c(r1, r0)
            goto L_0x014d
        L_0x00ec:
            boolean r7 = android.text.TextUtils.isEmpty(r2)     // Catch:{ IOException -> 0x013e }
            if (r7 != 0) goto L_0x0140
            android.content.res.AssetManager r5 = r5.getAssets()     // Catch:{ IOException -> 0x013e }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x013e }
            r7.<init>()     // Catch:{ IOException -> 0x013e }
            r7.append(r2)     // Catch:{ IOException -> 0x013e }
            r7.append(r9)     // Catch:{ IOException -> 0x013e }
            java.lang.String r2 = r7.toString()     // Catch:{ IOException -> 0x013e }
            java.io.InputStream r2 = r5.open(r2)     // Catch:{ IOException -> 0x013e }
            android.graphics.Bitmap r2 = android.graphics.BitmapFactory.decodeStream(r2, r3, r6)     // Catch:{ IllegalArgumentException -> 0x012a }
            if (r2 != 0) goto L_0x0122
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r13)
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = r1.toString()
            B1.c.b(r0)
            goto L_0x014d
        L_0x0122:
            android.graphics.Bitmap r5 = B1.m.d(r2, r4, r14)
            r1.a(r0, r5)
            goto L_0x014e
        L_0x012a:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r11)
            r2.append(r0)
            r2.append(r10)
            java.lang.String r0 = r2.toString()
            B1.c.c(r0, r1)
            goto L_0x014d
        L_0x013e:
            r0 = move-exception
            goto L_0x0148
        L_0x0140:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ IOException -> 0x013e }
            java.lang.String r1 = "You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder"
            r0.<init>(r1)     // Catch:{ IOException -> 0x013e }
            throw r0     // Catch:{ IOException -> 0x013e }
        L_0x0148:
            java.lang.String r1 = "Unable to open asset."
            B1.c.c(r1, r0)
        L_0x014d:
            r5 = r3
        L_0x014e:
            if (r5 == 0) goto L_0x0151
            return r5
        L_0x0151:
            p1.w r0 = r15.f24001H
            if (r0 == 0) goto L_0x0158
            android.graphics.Bitmap r0 = r0.f22098f
            return r0
        L_0x0158:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: x1.d.s():android.graphics.Bitmap");
    }
}
