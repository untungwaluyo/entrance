package com.facetec.sdk;

import K.e;
import android.app.Activity;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.os.Handler;
import android.os.HandlerThread;
import android.renderscript.Allocation;
import android.support.v4.media.session.h;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.facetec.sdk.am;
import com.facetec.sdk.bu;
import com.facetec.sdk.dv;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

final class ae extends ah {

    /* renamed from: J  reason: collision with root package name */
    private static Boolean f9587J = null;

    /* renamed from: M  reason: collision with root package name */
    private static Boolean f9588M = null;

    /* renamed from: N  reason: collision with root package name */
    private static Surface f9589N = null;
    private static /* synthetic */ boolean Q = true;

    /* renamed from: A  reason: collision with root package name */
    private int f9590A;

    /* renamed from: B  reason: collision with root package name */
    private CameraCaptureSession f9591B;

    /* renamed from: C  reason: collision with root package name */
    private CameraDevice f9592C;

    /* renamed from: D  reason: collision with root package name */
    private Handler f9593D;

    /* renamed from: E  reason: collision with root package name */
    private boolean f9594E = false;

    /* renamed from: F  reason: collision with root package name */
    private CaptureRequest.Builder f9595F;

    /* renamed from: G  reason: collision with root package name */
    private dv f9596G;

    /* renamed from: H  reason: collision with root package name */
    private boolean f9597H = false;

    /* renamed from: I  reason: collision with root package name */
    private boolean f9598I = false;

    /* renamed from: K  reason: collision with root package name */
    private boolean f9599K = false;

    /* renamed from: L  reason: collision with root package name */
    private boolean f9600L = false;

    /* renamed from: O  reason: collision with root package name */
    private CameraCaptureSession.StateCallback f9601O = new CameraCaptureSession.StateCallback() {
        public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            ae.c(ae.this, C0469c.CAMERA_CONFIGURE_FAILED_DEFAULT, "");
        }

        public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
            av.b("CTCCST");
            ae.e(ae.this, cameraCaptureSession);
        }
    };

    /* renamed from: P  reason: collision with root package name */
    private final TextureView.SurfaceTextureListener f9602P;

    /* renamed from: R  reason: collision with root package name */
    private final CameraDevice.StateCallback f9603R = new CameraDevice.StateCallback() {
        public final void onClosed(CameraDevice cameraDevice) {
            ae.b(ae.this);
        }

        public final void onDisconnected(CameraDevice cameraDevice) {
            ae.e(ae.this, cameraDevice);
        }

        public final void onError(CameraDevice cameraDevice, int i6) {
            ae.b(ae.this, cameraDevice, i6);
        }

        public final void onOpened(CameraDevice cameraDevice) {
            av.b("CTOT");
            ae.a(ae.this, cameraDevice);
        }
    };

    /* renamed from: S  reason: collision with root package name */
    private CameraCaptureSession.CaptureCallback f9604S = new CameraCaptureSession.CaptureCallback() {
        public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
            ae aeVar = ae.this;
            if (!aeVar.f9606m) {
                aeVar.f9606m = true;
            }
            if (aeVar.f9608q > 1) {
                C0469c cVar = C0469c.CAMERA_CAPTURE_FAILED_DEFAULT;
                StringBuilder sb = new StringBuilder("Capture Complete After No Data Consec. Fails:  ");
                sb.append(ae.this.f9607p);
                ae.c(aeVar, cVar, sb.toString());
            }
            ae aeVar2 = ae.this;
            aeVar2.f9607p = 0;
            aeVar2.f9608q = 0;
            aeVar2.f9610s = 0;
        }

        public final void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
            if (captureFailure.getReason() != 1) {
                ae aeVar = ae.this;
                if (aeVar.f9605k == 0) {
                    if (!aeVar.f9606m && !captureFailure.wasImageCaptured()) {
                        ae.c(ae.this, C0469c.CAMERA_CAPTURE_FAILED_DEFAULT, "Fallback To Legacy Camera");
                        ae.c(ae.this, C0469c.CAMERA_CAPTURE_FAILED_ATTEMPT_FALLBACK, ah.l());
                    }
                } else if (aeVar.f9608q != 1 || captureFailure.wasImageCaptured()) {
                    ae aeVar2 = ae.this;
                    if (aeVar2.f9607p == 20) {
                        C0469c cVar = C0469c.CAMERA_CAPTURE_FAILED_DEFAULT;
                        StringBuilder sb = new StringBuilder("Camera Capture Hang Detected -- Consec. Fails:  ");
                        sb.append(ae.this.f9607p + 1);
                        sb.append(" | Captured: ");
                        sb.append(captureFailure.wasImageCaptured());
                        ae.c(aeVar2, cVar, sb.toString());
                    }
                } else {
                    ae aeVar3 = ae.this;
                    C0469c cVar2 = C0469c.CAMERA_CAPTURE_FAILED_DEFAULT;
                    StringBuilder sb2 = new StringBuilder("Detected No Data Consec. Fails:  ");
                    sb2.append(ae.this.f9608q + 1);
                    sb2.append(" | Consec. Fails:  ");
                    sb2.append(ae.this.f9607p + 1);
                    sb2.append(" | Captured: ");
                    sb2.append(captureFailure.wasImageCaptured());
                    ae.c(aeVar3, cVar2, sb2.toString());
                }
                if (!captureFailure.wasImageCaptured()) {
                    ae.this.f9608q++;
                }
                ae aeVar4 = ae.this;
                aeVar4.f9605k++;
                int i6 = aeVar4.f9607p + 1;
                aeVar4.f9607p = i6;
                C0485k.f11943e = Math.max(i6, C0485k.f11943e);
                C0485k.f11947i = Math.max(ae.this.f9608q, C0485k.f11947i);
            }
        }
    };

    /* renamed from: k  reason: collision with root package name */
    int f9605k = 0;

    /* renamed from: m  reason: collision with root package name */
    boolean f9606m = false;

    /* renamed from: p  reason: collision with root package name */
    int f9607p = 0;

    /* renamed from: q  reason: collision with root package name */
    int f9608q = 0;

    /* renamed from: r  reason: collision with root package name */
    private final C0479h f9609r;

    /* renamed from: s  reason: collision with root package name */
    int f9610s = 0;

    /* renamed from: t  reason: collision with root package name */
    private final WeakReference<bg> f9611t;

    /* renamed from: u  reason: collision with root package name */
    private String f9612u;

    /* renamed from: v  reason: collision with root package name */
    private CameraCharacteristics f9613v;

    /* renamed from: w  reason: collision with root package name */
    private final dv.d f9614w = new F(this, 0);
    private final al x;

    /* renamed from: y  reason: collision with root package name */
    private final Semaphore f9615y = new Semaphore(1);

    /* renamed from: z  reason: collision with root package name */
    private HandlerThread f9616z;

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static int f9621a;

        /* renamed from: h  reason: collision with root package name */
        public static int f9622h;

        /* renamed from: b  reason: collision with root package name */
        boolean f9623b = false;

        /* renamed from: c  reason: collision with root package name */
        StreamConfigurationMap f9624c;

        /* renamed from: d  reason: collision with root package name */
        String f9625d;

        /* renamed from: e  reason: collision with root package name */
        CameraCharacteristics f9626e;

        public static int a() {
            int i6 = f9621a;
            int i9 = i6 % 6156175;
            f9621a = i6 + 1;
            if (i9 != 0) {
                return f9622h;
            }
            int i10 = h.i(1591150182);
            f9622h = i10;
            return i10;
        }
    }

    public ae(Activity activity) {
        AnonymousClass3 r02 = new TextureView.SurfaceTextureListener() {
            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i6, int i9) {
                ae.d(ae.this, i6, i9);
            }

            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                try {
                    ae.this.o();
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            }

            public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i6, int i9) {
                ae.this.b(i6, i9);
            }

            public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }
        };
        this.f9602P = r02;
        this.f9611t = new WeakReference<>((bg) activity);
        if (!bd.f9994h) {
            this.x = ah.j();
        } else {
            this.x = ah.h();
        }
        C0479h hVar = new C0479h(activity);
        this.f9609r = hVar;
        HandlerThread handlerThread = new HandlerThread("CameraBackground");
        this.f9616z = handlerThread;
        handlerThread.start();
        this.f9593D = new Handler(this.f9616z.getLooper());
        if (hVar.isAvailable()) {
            b(activity, hVar.getWidth(), hVar.getHeight());
        } else {
            hVar.setSurfaceTextureListener(r02);
        }
    }

    /* access modifiers changed from: private */
    public void c(byte[] bArr, Size size) {
        ch chVar;
        if (this.j) {
            av.b("CTFFT");
        }
        this.f9649i = true;
        ah.i();
        bf bfVar = (bf) this.f9611t.get();
        if (bfVar != null && (chVar = bfVar.f10051c) != null) {
            chVar.a(bArr, size.getWidth(), size.getHeight(), this.f9590A, Boolean.TRUE);
            this.j = false;
        }
    }

    private static a d(Context context, int i6) {
        StreamConfigurationMap streamConfigurationMap;
        CameraManager f9 = f(context);
        try {
            String[] cameraIdList = f9.getCameraIdList();
            CameraAccessException e9 = null;
            for (String str : cameraIdList) {
                try {
                    CameraCharacteristics cameraCharacteristics = f9.getCameraCharacteristics(str);
                    Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
                    if ((num == null || num.intValue() == i6 || aj.b(cameraIdList)) && (streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)) != null) {
                        a aVar = new a();
                        aVar.f9625d = str;
                        aVar.f9626e = cameraCharacteristics;
                        aVar.f9624c = streamConfigurationMap;
                        if (((Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue() != 2) {
                            aVar.f9623b = true;
                        }
                        return aVar;
                    }
                } catch (CameraAccessException e10) {
                    e9 = e10;
                    e9.getMessage();
                }
            }
            if (e9 == null) {
                return null;
            }
            throw new am(am.c.ACCESS_ERROR, (Throwable) e9);
        } catch (CameraAccessException e11) {
            throw new am((Throwable) e11);
        }
    }

    private static CameraManager f(Context context) {
        return (CameraManager) context.getApplicationContext().getSystemService("camera");
    }

    public static al g(Context context) {
        return a(context, j(context));
    }

    public static al h(Context context) {
        return a(context, i(context));
    }

    private static a i(Context context) {
        return d(context, 0);
    }

    private static a j(Context context) {
        return d(context, 1);
    }

    public final void a(Camera.PictureCallback pictureCallback) {
    }

    public final void b(ViewGroup viewGroup) {
    }

    public final void e(boolean z9, ViewGroup viewGroup) {
    }

    private void n() {
        if (this.f9600L) {
            int i6 = this.f9610s;
            if (i6 > 0) {
                c(as.ap);
                return;
            }
            this.f9600L = false;
            this.f9610s = i6 + 1;
            if (this.f9609r.isAvailable()) {
                try {
                    bg bgVar = this.f9611t.get();
                    if (bgVar != null) {
                        b((Activity) bgVar, this.f9609r.getWidth(), this.f9609r.getHeight());
                    }
                } catch (am unused) {
                    c(as.an);
                }
            } else {
                c(as.aw);
            }
        }
    }

    /* access modifiers changed from: private */
    public void o() {
        boolean z9;
        try {
            z9 = this.f9615y.tryAcquire(10, TimeUnit.SECONDS);
        } catch (InterruptedException e9) {
            C0493o.d(e9);
            z9 = false;
        }
        try {
            CameraCaptureSession cameraCaptureSession = this.f9591B;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.close();
                this.f9591B = null;
            }
            CameraDevice cameraDevice = this.f9592C;
            if (cameraDevice != null) {
                cameraDevice.close();
                this.f9592C = null;
            }
            if (z9) {
                this.f9615y.release();
            }
        } catch (Exception e10) {
            throw new am(am.c.CLOSE_ERROR, (Throwable) e10);
        } catch (Throwable th) {
            if (z9) {
                this.f9615y.release();
            }
            throw th;
        }
    }

    public final void a(boolean z9) {
    }

    public final void b(boolean z9) {
    }

    public final void f() {
        this.f9596G.f10982b.set(true);
    }

    private void b(Context context, StreamConfigurationMap streamConfigurationMap) {
        boolean z9;
        Size size;
        int i6;
        Size[] outputSizes = streamConfigurationMap.getOutputSizes(Allocation.class);
        if (outputSizes == null || outputSizes.length == 0) {
            throw new am(am.c.NO_OUTPUT_SIZES);
        }
        HashMap hashMap = new HashMap();
        int i9 = 0;
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            z9 = true;
            if (i10 >= outputSizes.length) {
                break;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(outputSizes[i10].getWidth());
            sb.append("x");
            sb.append(outputSizes[i10].getHeight());
            String obj = sb.toString();
            Integer num = (Integer) hashMap.get(obj);
            if (num == null) {
                i6 = 1;
            } else {
                i6 = num.intValue() + 1;
            }
            hashMap.put(obj, Integer.valueOf(i6));
            if (i6 > 2) {
                z10 = true;
            }
            i10++;
        }
        if (hashMap.size() >= 2 && !z10) {
            z9 = false;
        }
        bu.e(bu.b.InvalidCamera2OutputSizesDetected, z9);
        if (!bd.f9988b) {
            Arrays.sort(outputSizes, new E(1));
            size = new Size(640, 360);
            al alVar = this.x;
            float f9 = ((float) alVar.f9706b) / ((float) alVar.f9707c);
            int height = size.getHeight() * size.getWidth();
            int i11 = height << 2;
            int length = outputSizes.length;
            Size size2 = null;
            while (true) {
                if (i9 >= length) {
                    break;
                }
                Size size3 = outputSizes[i9];
                int width = size3.getWidth() * size3.getHeight();
                if (width >= height && width <= i11) {
                    float width2 = ((float) size3.getWidth()) / ((float) size3.getHeight());
                    if (width2 <= 3.0f) {
                        if (width2 == f9) {
                            size2 = size3;
                            break;
                        }
                        size2 = size3;
                    } else {
                        continue;
                    }
                }
                i9++;
            }
            if (size2 != null) {
                size = size2;
            }
        } else {
            al c9 = bo.c(outputSizes);
            size = new Size(c9.f9706b, c9.f9707c);
        }
        ah.f9637e = new al(size.getWidth(), size.getHeight());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(size.getWidth());
        sb2.append("x");
        sb2.append(size.getHeight());
        C0485k.f11944f = sb2.toString();
        try {
            dv dvVar = new dv(context, size);
            this.f9596G = dvVar;
            if (this.f9594E) {
                dvVar.a(this.f9614w);
            }
        } catch (Throwable th) {
            C0493o.d(th);
            ba.d(th.getMessage());
            throw new RuntimeException(th);
        }
    }

    public final void e() {
        if (!this.f9594E) {
            this.f9594E = true;
            dv dvVar = this.f9596G;
            if (dvVar != null) {
                dvVar.a(this.f9614w);
            }
        }
    }

    public final View a() {
        return this.f9609r;
    }

    private void a(Activity activity, a aVar) {
        if (aVar != null) {
            String str = aVar.f9625d;
            CameraCharacteristics cameraCharacteristics = aVar.f9626e;
            StreamConfigurationMap streamConfigurationMap = aVar.f9624c;
            int intValue = ((Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
            this.f9590A = intValue;
            ah.f9638f = intValue;
            activity.getWindowManager().getDefaultDisplay().getSize(new Point());
            activity.getWindowManager().getDefaultDisplay().getRealSize(new Point());
            if (dm.b(activity).getConfiguration().orientation == 2) {
                C0479h hVar = this.f9609r;
                al alVar = this.x;
                hVar.setAspectRatio(alVar.f9706b, alVar.f9707c);
            } else {
                C0479h hVar2 = this.f9609r;
                al alVar2 = this.x;
                hVar2.setAspectRatio(alVar2.f9707c, alVar2.f9706b);
            }
            b((Context) activity, streamConfigurationMap);
            this.f9612u = str;
            this.f9613v = cameraCharacteristics;
            return;
        }
        throw new am(am.c.FRONT_FACING_NOT_FOUND);
    }

    private void e(Activity activity) {
        a(activity, i(activity));
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void e(com.facetec.sdk.ae r6, android.hardware.camera2.CameraCaptureSession r7) {
        /*
            java.lang.String r0 = "CTPRT"
            r1 = 0
            java.util.concurrent.Semaphore r2 = r6.f9615y     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            r4 = 2
            boolean r1 = r2.tryAcquire(r4, r3)     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            android.hardware.camera2.CameraDevice r2 = r6.f9592C     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            if (r2 != 0) goto L_0x0019
            if (r1 == 0) goto L_0x0018
            java.util.concurrent.Semaphore r6 = r6.f9615y
            r6.release()
        L_0x0018:
            return
        L_0x0019:
            r6.f9591B = r7     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            boolean r7 = com.facetec.sdk.bd.f9994h     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            if (r7 != 0) goto L_0x003a
            android.hardware.camera2.CameraCharacteristics$Key r7 = android.hardware.camera2.CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            r2 = 4
            boolean r7 = r6.d((android.hardware.camera2.CameraCharacteristics.Key<int[]>) r7, (int) r2)     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            if (r7 == 0) goto L_0x004e
            android.hardware.camera2.CaptureRequest$Builder r7 = r6.f9595F     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            android.hardware.camera2.CaptureRequest$Key r3 = android.hardware.camera2.CaptureRequest.CONTROL_AF_MODE     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            r7.set(r3, r2)     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            goto L_0x004e
        L_0x0034:
            r7 = move-exception
            goto L_0x0085
        L_0x0036:
            r7 = move-exception
            goto L_0x007e
        L_0x0038:
            r7 = move-exception
            goto L_0x007e
        L_0x003a:
            android.hardware.camera2.CameraCharacteristics$Key r7 = android.hardware.camera2.CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            r2 = 3
            boolean r7 = r6.d((android.hardware.camera2.CameraCharacteristics.Key<int[]>) r7, (int) r2)     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            if (r7 == 0) goto L_0x004e
            android.hardware.camera2.CaptureRequest$Builder r7 = r6.f9595F     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            android.hardware.camera2.CaptureRequest$Key r3 = android.hardware.camera2.CaptureRequest.CONTROL_AF_MODE     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            r7.set(r3, r2)     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
        L_0x004e:
            android.hardware.camera2.CameraCharacteristics$Key r7 = android.hardware.camera2.CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            r2 = 1
            boolean r7 = r6.d((android.hardware.camera2.CameraCharacteristics.Key<int[]>) r7, (int) r2)     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            if (r7 == 0) goto L_0x0062
            android.hardware.camera2.CaptureRequest$Builder r7 = r6.f9595F     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            android.hardware.camera2.CaptureRequest$Key r3 = android.hardware.camera2.CaptureRequest.CONTROL_AE_MODE     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            r7.set(r3, r2)     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
        L_0x0062:
            com.facetec.sdk.av.c(r0)     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            android.hardware.camera2.CaptureRequest$Builder r7 = r6.f9595F     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            android.hardware.camera2.CaptureRequest r7 = r7.build()     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            android.hardware.camera2.CameraCaptureSession r2 = r6.f9591B     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            android.hardware.camera2.CameraCaptureSession$CaptureCallback r3 = r6.f9604S     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            r4 = 0
            r2.setRepeatingRequest(r7, r3, r4)     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            com.facetec.sdk.av.b(r0)     // Catch:{ CameraAccessException -> 0x0038, InterruptedException -> 0x0036 }
            if (r1 == 0) goto L_0x0084
        L_0x0078:
            java.util.concurrent.Semaphore r6 = r6.f9615y
            r6.release()
            return
        L_0x007e:
            com.facetec.sdk.C0493o.d(r7)     // Catch:{ all -> 0x0034 }
            if (r1 == 0) goto L_0x0084
            goto L_0x0078
        L_0x0084:
            return
        L_0x0085:
            if (r1 == 0) goto L_0x008c
            java.util.concurrent.Semaphore r6 = r6.f9615y
            r6.release()
        L_0x008c:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ae.e(com.facetec.sdk.ae, android.hardware.camera2.CameraCaptureSession):void");
    }

    public static synchronized boolean c(Context context) {
        synchronized (ae.class) {
            if (f9588M == null) {
                a i6 = i(context);
                if (i6 == null) {
                    return false;
                }
                f9588M = Boolean.valueOf(i6.f9623b);
            }
            boolean booleanValue = f9588M.booleanValue();
            return booleanValue;
        }
    }

    private void c(String str) {
        bg bgVar = this.f9611t.get();
        if (bgVar != null) {
            bgVar.b("Camera2 device error: UNRECOVERABLE");
            C0469c cVar = C0469c.CAMERA2_ERROR;
            StringBuilder s3 = h.s("Camera2 device error: UNRECOVERABLE | ", str, " | ");
            s3.append(ah.l());
            C0497q.d((Context) bgVar, cVar, s3.toString(), (Throwable) null);
        }
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [android.hardware.camera2.CameraCharacteristics$Key<int[]>, android.hardware.camera2.CameraCharacteristics$Key] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean d(android.hardware.camera2.CameraCharacteristics.Key<int[]> r5, int r6) {
        /*
            r4 = this;
            android.hardware.camera2.CameraCharacteristics r0 = r4.f9613v
            java.lang.Object r5 = r0.get(r5)
            int[] r5 = (int[]) r5
            r0 = 0
            if (r5 == 0) goto L_0x0018
            int r1 = r5.length
            r2 = 0
        L_0x000d:
            if (r2 >= r1) goto L_0x0018
            r3 = r5[r2]
            if (r3 != r6) goto L_0x0015
            r5 = 1
            return r5
        L_0x0015:
            int r2 = r2 + 1
            goto L_0x000d
        L_0x0018:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ae.d(android.hardware.camera2.CameraCharacteristics$Key, int):boolean");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int d(Size size, Size size2) {
        return (size2.getHeight() * size2.getWidth()) - (size.getHeight() * size.getWidth());
    }

    public final void d() {
        HandlerThread handlerThread = this.f9616z;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            try {
                this.f9616z.join();
                this.f9616z = null;
                this.f9593D.removeCallbacksAndMessages((Object) null);
                this.f9593D = null;
            } catch (InterruptedException e9) {
                C0493o.d(e9);
            }
        }
        try {
            o();
        } catch (Exception unused) {
        }
        dv dvVar = this.f9596G;
        if (dvVar != null) {
            dvVar.f10984d = null;
            this.f9596G = null;
        }
        this.f9598I = true;
    }

    private void a(CameraDevice cameraDevice) {
        this.f9615y.release();
        cameraDevice.close();
        this.f9592C = null;
    }

    public final void c() {
        CaptureRequest.Builder builder;
        boolean z9;
        try {
            builder = this.f9592C.createCaptureRequest(2);
        } catch (Exception e9) {
            bu.c(this.f9611t.get(), as.au, e9);
            builder = null;
        }
        if (builder != null) {
            try {
                builder.addTarget(this.f9596G.b());
                this.f9591B.capture(builder.build(), (CameraCaptureSession.CaptureCallback) null, this.f9593D);
            } catch (IllegalArgumentException unused) {
                z9 = true;
            } catch (Exception e10) {
                bu.c(this.f9611t.get(), as.at, e10);
            }
        }
        z9 = false;
        bu.e(bu.b.UnConfiguredCamera2CaptureRequestSurfaceDetected, z9);
    }

    private static al a(Context context, a aVar) {
        float[] fArr = {1.7f, 1.6f, 1.5f, 1.4f, 1.3f};
        ArrayList arrayList = new ArrayList();
        if (aVar != null) {
            Size[] outputSizes = aVar.f9624c.getOutputSizes(SurfaceTexture.class);
            if (outputSizes.length != 0) {
                Arrays.sort(outputSizes, new E(0));
                StringBuilder sb = new StringBuilder();
                sb.append(outputSizes[0].getWidth());
                sb.append("x");
                sb.append(outputSizes[0].getHeight());
                ah.f9636d = sb.toString();
                C0485k.e(outputSizes);
                Point point = new Point();
                ba.b(context).getDefaultDisplay().getRealSize(point);
                for (int i6 = 0; i6 < 5; i6++) {
                    float f9 = fArr[i6];
                    for (Size size : outputSizes) {
                        float width = (float) size.getWidth();
                        float height = (float) size.getHeight();
                        if (width <= 1920.0f && height <= 1080.0f) {
                            float f10 = width / height;
                            if (f10 >= f9 && f10 <= 1.9f && width >= 640.0f && width <= ((float) point.y) && height <= ((float) point.x)) {
                                arrayList.add(size);
                            }
                        }
                    }
                    if (arrayList.size() > 0) {
                        break;
                    }
                }
                if (arrayList.size() > 0) {
                    return new al(((Size) arrayList.get(0)).getWidth(), ((Size) arrayList.get(0)).getHeight());
                }
                return new al(outputSizes[0].getWidth(), outputSizes[0].getHeight());
            }
            throw new am(am.c.NO_OUTPUT_SIZES);
        }
        throw new am(am.c.FRONT_FACING_NOT_FOUND);
    }

    public static /* synthetic */ void e(ae aeVar, CameraDevice cameraDevice) {
        aeVar.a(cameraDevice);
        if (!ah.f9644o) {
            aeVar.f9600L = true;
        }
    }

    public static /* synthetic */ void c(ae aeVar, C0469c cVar, String str) {
        bg bgVar = aeVar.f9611t.get();
        if (bgVar != null) {
            C0497q.d((Context) bgVar, cVar, str, (Throwable) null);
        }
    }

    private void b(Activity activity) {
        a(activity, j(activity));
    }

    public static /* synthetic */ void d(ae aeVar, int i6, int i9) {
        bg bgVar = aeVar.f9611t.get();
        if (bgVar != null) {
            try {
                aeVar.b((Activity) bgVar, i6, i9);
            } catch (Throwable th) {
                C0469c cVar = C0469c.CAMERA2_ERROR;
                StringBuilder sb = new StringBuilder("Camera2 SurfaceTexture error: ");
                sb.append(th.getMessage());
                C0497q.d((Context) bgVar, cVar, sb.toString(), th);
                StringBuilder sb2 = new StringBuilder("Camera 2 SurfaceTexture error: ");
                sb2.append(th.getMessage());
                bgVar.b(sb2.toString());
            }
        }
    }

    public static synchronized boolean b(Context context) {
        synchronized (ae.class) {
            if (f9587J == null) {
                a j = j(context);
                if (j == null) {
                    return false;
                }
                f9587J = Boolean.valueOf(j.f9623b);
            }
            boolean booleanValue = f9587J.booleanValue();
            return booleanValue;
        }
    }

    private void b(Activity activity, int i6, int i9) {
        if (!this.f9598I) {
            if (e.a(activity, "android.permission.CAMERA") == 0) {
                try {
                    if (!bd.f9994h) {
                        e(activity);
                    } else {
                        b(activity);
                    }
                    b(i6, i9);
                    CameraManager f9 = f(activity);
                    if (f9 != null) {
                        try {
                            if (this.f9615y.tryAcquire(2500, TimeUnit.MILLISECONDS)) {
                                av.c("CTOT");
                                av.c("CTFFT");
                                try {
                                    C0497q.d((Context) activity, C0469c.OPEN_FRONT_CAMERA2, (String) null, (Throwable) null);
                                    f9.openCamera(this.f9612u, this.f9603R, (Handler) null);
                                } catch (Exception e9) {
                                    this.f9615y.release();
                                    throw new am(am.c.UNKNOWN, e9.getMessage());
                                }
                            } else {
                                throw new am(am.c.OPEN_TIMEOUT);
                            }
                        } catch (InterruptedException e10) {
                            C0493o.d(e10);
                            throw new am(am.c.LOCK_OPEN_TIMEOUT, (Throwable) e10);
                        }
                    } else {
                        throw new am(am.c.PERMISSION_DENIED);
                    }
                } catch (CameraAccessException e11) {
                    throw new am(am.c.UNKNOWN, e11.getMessage());
                }
            } else {
                throw new am(am.c.PERMISSION_DENIED);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v15, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r21v2, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v13, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r20v2, resolved type: java.lang.Integer} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private org.json.JSONObject a(android.hardware.camera2.CaptureRequest.Builder r25) {
        /*
            r24 = this;
            r0 = r25
            android.hardware.camera2.CaptureRequest$Key r1 = android.hardware.camera2.CaptureRequest.EDGE_MODE
            java.lang.Object r1 = r0.get(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            android.hardware.camera2.CaptureRequest$Key r2 = android.hardware.camera2.CaptureRequest.NOISE_REDUCTION_MODE
            java.lang.Object r2 = r0.get(r2)
            java.lang.Integer r2 = (java.lang.Integer) r2
            android.hardware.camera2.CaptureRequest$Key r3 = android.hardware.camera2.CaptureRequest.TONEMAP_MODE
            java.lang.Object r3 = r0.get(r3)
            java.lang.Integer r3 = (java.lang.Integer) r3
            android.hardware.camera2.CaptureRequest$Key r4 = android.hardware.camera2.CaptureRequest.SHADING_MODE
            java.lang.Object r4 = r0.get(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            android.hardware.camera2.CaptureRequest$Key r5 = android.hardware.camera2.CaptureRequest.COLOR_CORRECTION_ABERRATION_MODE
            java.lang.Object r5 = r0.get(r5)
            java.lang.Integer r5 = (java.lang.Integer) r5
            android.hardware.camera2.CaptureRequest$Key r6 = android.hardware.camera2.CaptureRequest.COLOR_CORRECTION_MODE
            java.lang.Object r6 = r0.get(r6)
            java.lang.Integer r6 = (java.lang.Integer) r6
            android.hardware.camera2.CaptureRequest$Key r7 = android.hardware.camera2.CaptureRequest.CONTROL_AF_MODE
            java.lang.Object r7 = r0.get(r7)
            java.lang.Integer r7 = (java.lang.Integer) r7
            android.hardware.camera2.CaptureRequest$Key r8 = android.hardware.camera2.CaptureRequest.CONTROL_AE_MODE
            java.lang.Object r8 = r0.get(r8)
            java.lang.Integer r8 = (java.lang.Integer) r8
            android.hardware.camera2.CaptureRequest$Key r9 = android.hardware.camera2.CaptureRequest.CONTROL_AE_ANTIBANDING_MODE
            java.lang.Object r9 = r0.get(r9)
            java.lang.Integer r9 = (java.lang.Integer) r9
            android.hardware.camera2.CaptureRequest$Key r10 = android.hardware.camera2.CaptureRequest.CONTROL_AWB_MODE
            java.lang.Object r10 = r0.get(r10)
            java.lang.Integer r10 = (java.lang.Integer) r10
            android.hardware.camera2.CaptureRequest$Key r11 = android.hardware.camera2.CaptureRequest.CONTROL_MODE
            java.lang.Object r11 = r0.get(r11)
            java.lang.Integer r11 = (java.lang.Integer) r11
            android.hardware.camera2.CaptureRequest$Key r12 = android.hardware.camera2.CaptureRequest.CONTROL_SCENE_MODE
            java.lang.Object r12 = r0.get(r12)
            java.lang.Integer r12 = (java.lang.Integer) r12
            android.hardware.camera2.CaptureRequest$Key r13 = android.hardware.camera2.CaptureRequest.CONTROL_EFFECT_MODE
            java.lang.Object r13 = r0.get(r13)
            java.lang.Integer r13 = (java.lang.Integer) r13
            android.hardware.camera2.CaptureRequest$Key r14 = android.hardware.camera2.CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE
            java.lang.Object r14 = r0.get(r14)
            java.lang.Integer r14 = (java.lang.Integer) r14
            android.hardware.camera2.CaptureRequest$Key r15 = android.hardware.camera2.CaptureRequest.HOT_PIXEL_MODE
            java.lang.Object r15 = r0.get(r15)
            java.lang.Integer r15 = (java.lang.Integer) r15
            r16 = r15
            android.hardware.camera2.CaptureRequest$Key r15 = android.hardware.camera2.CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE
            java.lang.Object r15 = r0.get(r15)
            java.lang.Integer r15 = (java.lang.Integer) r15
            r17 = r15
            android.hardware.camera2.CaptureRequest$Key r15 = android.hardware.camera2.CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE
            java.lang.Object r15 = r0.get(r15)
            android.util.Range r15 = (android.util.Range) r15
            r19 = r14
            r18 = r15
            r15 = r24
            android.hardware.camera2.CameraCharacteristics r14 = r15.f9613v
            if (r14 == 0) goto L_0x00a1
            android.hardware.camera2.CameraCharacteristics$Key r15 = android.hardware.camera2.CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES
            java.lang.Object r14 = r14.get(r15)
            android.util.Range[] r14 = (android.util.Range[]) r14
            goto L_0x00a2
        L_0x00a1:
            r14 = 0
        L_0x00a2:
            r15 = -1
            java.lang.Integer r20 = java.lang.Integer.valueOf(r15)
            java.lang.Integer r21 = java.lang.Integer.valueOf(r15)
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            r22 = r15
            int r15 = android.os.Build.VERSION.SDK_INT
            r23 = r14
            r14 = 31
            if (r15 < r14) goto L_0x00c5
            android.hardware.camera2.CaptureRequest$Key r14 = android.hardware.camera2.CaptureRequest.SENSOR_PIXEL_MODE
            java.lang.Object r14 = r0.get(r14)
            r20 = r14
            java.lang.Integer r20 = (java.lang.Integer) r20
        L_0x00c5:
            r14 = 30
            if (r15 < r14) goto L_0x00d5
            android.hardware.camera2.CaptureRequest$Key r14 = android.hardware.camera2.CaptureRequest.CONTROL_EXTENDED_SCENE_MODE
            java.lang.Object r14 = r0.get(r14)
            r21 = r14
            java.lang.Integer r21 = (java.lang.Integer) r21
        L_0x00d5:
            r14 = 28
            if (r15 < r14) goto L_0x00e5
            android.hardware.camera2.CaptureRequest$Key r14 = android.hardware.camera2.CaptureRequest.DISTORTION_CORRECTION_MODE
            java.lang.Object r0 = r0.get(r14)
            r15 = r0
            java.lang.Integer r15 = (java.lang.Integer) r15
            goto L_0x00e7
        L_0x00e5:
            r15 = r22
        L_0x00e7:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r14 = "edgeMode"
            int r1 = a((java.lang.Integer) r1)     // Catch:{ JSONException -> 0x01bb }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ JSONException -> 0x01bb }
            r0.putOpt(r14, r1)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "noiseReductionMode"
            int r2 = a((java.lang.Integer) r2)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "toneMapMode"
            int r2 = a((java.lang.Integer) r3)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "shaderMode"
            int r2 = a((java.lang.Integer) r4)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "colorCorrectionAberrationMode"
            int r2 = a((java.lang.Integer) r5)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "colorCorrectionMode"
            int r2 = a((java.lang.Integer) r6)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "afMode"
            int r2 = a((java.lang.Integer) r7)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "aeMode"
            int r2 = a((java.lang.Integer) r8)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "aeAntiBandingMode"
            int r2 = a((java.lang.Integer) r9)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "awbMode"
            int r2 = a((java.lang.Integer) r10)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "controlMode"
            int r2 = a((java.lang.Integer) r11)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "controlSceneMode"
            int r2 = a((java.lang.Integer) r12)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "controlEffectMode"
            int r2 = a((java.lang.Integer) r13)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "videoStabilizationMode"
            int r2 = a((java.lang.Integer) r19)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "hotPixelMode"
            int r2 = a((java.lang.Integer) r16)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "lensOpticalStabilizationMode"
            int r2 = a((java.lang.Integer) r17)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "sensorPixelMode"
            int r2 = a((java.lang.Integer) r20)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "controlExtendedSceneMode"
            int r2 = a((java.lang.Integer) r21)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r1 = "distortionCorrectionMode"
            int r2 = a((java.lang.Integer) r15)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
            if (r23 == 0) goto L_0x01ab
            java.lang.String r1 = "availableAETargetFPSRange"
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r3 = java.util.Arrays.toString(r23)     // Catch:{ JSONException -> 0x01bb }
            r2.<init>(r3)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
        L_0x01ab:
            if (r18 == 0) goto L_0x01bb
            java.lang.String r1 = "aeTargetFPSRange"
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x01bb }
            java.lang.String r3 = java.lang.String.valueOf(r18)     // Catch:{ JSONException -> 0x01bb }
            r2.<init>(r3)     // Catch:{ JSONException -> 0x01bb }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x01bb }
        L_0x01bb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ae.a(android.hardware.camera2.CaptureRequest$Builder):org.json.JSONObject");
    }

    public final void b() {
        if (!this.f9600L) {
            return;
        }
        if (this.f9599K) {
            n();
            return;
        }
        CameraDevice cameraDevice = this.f9592C;
        if (cameraDevice != null) {
            a(cameraDevice);
        } else {
            c(as.av);
        }
    }

    /* access modifiers changed from: private */
    public void b(int i6, int i9) {
        bg bgVar = this.f9611t.get();
        if (this.f9609r != null && bgVar != null) {
            int rotation = bgVar.getWindowManager().getDefaultDisplay().getRotation();
            Matrix matrix = new Matrix();
            float f9 = (float) i6;
            float f10 = (float) i9;
            RectF rectF = new RectF(0.0f, 0.0f, f9, f10);
            al alVar = this.x;
            RectF rectF2 = new RectF(0.0f, 0.0f, (float) alVar.f9707c, (float) alVar.f9706b);
            float centerX = rectF.centerX();
            float centerY = rectF.centerY();
            if (1 == rotation || 3 == rotation) {
                rectF2.offset(centerX - rectF2.centerX(), centerY - rectF2.centerY());
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
                al alVar2 = this.x;
                float max = Math.max(f10 / ((float) alVar2.f9707c), f9 / ((float) alVar2.f9706b));
                matrix.postScale(max, max, centerX, centerY);
                matrix.postRotate((float) ((rotation - 2) * 90), centerX, centerY);
            } else if (2 == rotation) {
                matrix.postRotate(180.0f, centerX, centerY);
            }
            this.f9609r.setTransform(matrix);
        }
    }

    public static /* synthetic */ void b(ae aeVar, CameraDevice cameraDevice, int i6) {
        aeVar.a(cameraDevice);
        bg bgVar = aeVar.f9611t.get();
        if (bgVar != null) {
            if (ah.f9644o) {
                bgVar.b("Camera2 device error: ".concat(String.valueOf(i6)));
            } else {
                aeVar.f9600L = true;
            }
            C0497q.d((Context) bgVar, C0469c.CAMERA2_ERROR, "Camera2 device error: ".concat(String.valueOf(i6)), (Throwable) null);
        }
    }

    public static /* synthetic */ void b(ae aeVar) {
        aeVar.f9599K = true;
        if (ah.f9644o && aeVar.f9600L) {
            aeVar.n();
        }
    }

    private static int a(Integer num) {
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:50:0x0116 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static /* synthetic */ void a(com.facetec.sdk.ae r10, android.hardware.camera2.CameraDevice r11) {
        /*
            r0 = 2
            r1 = 1
            java.lang.String r2 = "CTCPT"
            com.facetec.sdk.av.c(r2)
            r10.f9592C = r11
            r11 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r11)
            r10.f9599K = r11
            r4 = 0
            com.facetec.sdk.dv r5 = r10.f9596G     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            if (r5 != 0) goto L_0x0017
            goto L_0x013e
        L_0x0017:
            com.facetec.sdk.h r5 = r10.f9609r     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            android.graphics.SurfaceTexture r5 = r5.getSurfaceTexture()     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            boolean r6 = Q     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            if (r6 != 0) goto L_0x0030
            if (r5 == 0) goto L_0x0024
            goto L_0x0030
        L_0x0024:
            java.lang.AssertionError r11 = new java.lang.AssertionError     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r11.<init>()     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            throw r11     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
        L_0x002a:
            r11 = move-exception
            goto L_0x0147
        L_0x002d:
            r11 = move-exception
            goto L_0x013b
        L_0x0030:
            com.facetec.sdk.al r6 = r10.x     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            int r7 = r6.f9706b     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            int r6 = r6.f9707c     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r5.setDefaultBufferSize(r7, r6)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            android.view.Surface r6 = new android.view.Surface     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r6.<init>(r5)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            com.facetec.sdk.dv r5 = r10.f9596G     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            android.view.Surface r5 = r5.b()     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            android.hardware.camera2.CameraDevice r7 = r10.f9592C     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            android.hardware.camera2.CaptureRequest$Builder r7 = r7.createCaptureRequest(r1)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            android.hardware.camera2.CaptureRequest$Key r8 = android.hardware.camera2.CaptureRequest.CONTROL_MODE     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r1)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r7.set(r8, r9)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            android.hardware.camera2.CaptureRequest$Key r8 = android.hardware.camera2.CaptureRequest.CONTROL_AWB_LOCK     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            java.lang.Boolean r9 = java.lang.Boolean.FALSE     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r7.set(r8, r9)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            android.hardware.camera2.CaptureRequest$Key r8 = android.hardware.camera2.CaptureRequest.CONTROL_AE_LOCK     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r7.set(r8, r9)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            android.hardware.camera2.CaptureRequest$Key r8 = android.hardware.camera2.CaptureRequest.STATISTICS_FACE_DETECT_MODE     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r7.set(r8, r3)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            java.lang.String[] r8 = com.facetec.sdk.ah.e.C0001e.f9664b     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            boolean r8 = com.facetec.sdk.ba.c((java.lang.String[]) r8)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            if (r8 == 0) goto L_0x0072
            android.hardware.camera2.CaptureRequest$Key r8 = android.hardware.camera2.CaptureRequest.CONTROL_SCENE_MODE     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r7.set(r8, r3)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            goto L_0x0085
        L_0x0072:
            android.hardware.camera2.CameraCharacteristics$Key r8 = android.hardware.camera2.CameraCharacteristics.CONTROL_AVAILABLE_SCENE_MODES     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r9 = 11
            boolean r8 = r10.d((android.hardware.camera2.CameraCharacteristics.Key<int[]>) r8, (int) r9)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            if (r8 == 0) goto L_0x0085
            android.hardware.camera2.CaptureRequest$Key r8 = android.hardware.camera2.CaptureRequest.CONTROL_SCENE_MODE     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r7.set(r8, r9)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
        L_0x0085:
            java.lang.String[] r8 = com.facetec.sdk.ah.e.C0001e.f9668g     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            boolean r8 = com.facetec.sdk.ba.c((java.lang.String[]) r8)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            if (r8 == 0) goto L_0x00a8
            android.hardware.camera2.CaptureRequest$Key r8 = android.hardware.camera2.CaptureRequest.CONTROL_CAPTURE_INTENT     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            java.lang.Object r9 = r7.get(r8)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            if (r9 == 0) goto L_0x009d
            r9 = 4
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r7.set(r8, r9)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
        L_0x009d:
            android.hardware.camera2.CaptureRequest$Key r8 = android.hardware.camera2.CaptureRequest.CONTROL_AWB_MODE     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            java.lang.Object r9 = r7.get(r8)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            if (r9 == 0) goto L_0x00a8
            r7.set(r8, r3)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
        L_0x00a8:
            java.lang.String[] r8 = com.facetec.sdk.ah.e.C0001e.f9667e     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            boolean r8 = com.facetec.sdk.ba.c((java.lang.String[]) r8)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            if (r8 == 0) goto L_0x00c6
            android.hardware.camera2.CaptureRequest$Key r8 = android.hardware.camera2.CaptureRequest.EDGE_MODE     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            java.lang.Object r9 = r7.get(r8)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            if (r9 == 0) goto L_0x00bb
            r7.set(r8, r3)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
        L_0x00bb:
            android.hardware.camera2.CaptureRequest$Key r8 = android.hardware.camera2.CaptureRequest.NOISE_REDUCTION_MODE     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            java.lang.Object r9 = r7.get(r8)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            if (r9 == 0) goto L_0x00c6
            r7.set(r8, r3)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
        L_0x00c6:
            r10.f9595F = r7     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r7.addTarget(r6)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            android.hardware.camera2.CaptureRequest$Builder r3 = r10.f9595F     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r3.addTarget(r5)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            android.view.Surface r3 = f9589N     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            if (r3 == 0) goto L_0x00d9
            android.hardware.camera2.CaptureRequest$Builder r7 = r10.f9595F     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r7.addTarget(r3)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
        L_0x00d9:
            boolean r3 = r10.f9597H     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            if (r3 != 0) goto L_0x00ed
            boolean r3 = com.facetec.sdk.bh.c()     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            if (r3 == 0) goto L_0x00ed
            r10.f9597H = r1     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            android.hardware.camera2.CaptureRequest$Builder r3 = r10.f9595F     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            org.json.JSONObject r3 = r10.a((android.hardware.camera2.CaptureRequest.Builder) r3)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            com.facetec.sdk.C0485k.f11939a = r3     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
        L_0x00ed:
            java.lang.String r3 = "CTCCST"
            com.facetec.sdk.av.c(r3)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            android.view.Surface r3 = f9589N     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            if (r3 != 0) goto L_0x0101
            android.view.Surface[] r0 = new android.view.Surface[r0]     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r0[r11] = r6     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r0[r1] = r5     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            java.util.List r11 = java.util.Arrays.asList(r0)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            goto L_0x010e
        L_0x0101:
            r7 = 3
            android.view.Surface[] r7 = new android.view.Surface[r7]     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r7[r11] = r6     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r7[r1] = r5     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r7[r0] = r3     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            java.util.List r11 = java.util.Arrays.asList(r7)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
        L_0x010e:
            android.hardware.camera2.CameraDevice r0 = r10.f9592C     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            android.hardware.camera2.CameraCaptureSession$StateCallback r1 = r10.f9601O     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            r0.createCaptureSession(r11, r1, r4)     // Catch:{ CameraAccessException -> 0x002d, IllegalStateException -> 0x0116 }
            goto L_0x013e
        L_0x0116:
            java.lang.ref.WeakReference<com.facetec.sdk.bg> r11 = r10.f9611t     // Catch:{ all -> 0x002a }
            java.lang.Object r11 = r11.get()     // Catch:{ all -> 0x002a }
            if (r11 == 0) goto L_0x013e
            java.lang.ref.WeakReference<com.facetec.sdk.bg> r11 = r10.f9611t     // Catch:{ all -> 0x002a }
            java.lang.Object r11 = r11.get()     // Catch:{ all -> 0x002a }
            com.facetec.sdk.bg r11 = (com.facetec.sdk.bg) r11     // Catch:{ all -> 0x002a }
            com.facetec.sdk.c r0 = com.facetec.sdk.C0469c.CAMERA_ALREADY_CLOSED     // Catch:{ all -> 0x002a }
            java.lang.String r1 = r0.toString()     // Catch:{ all -> 0x002a }
            r11.b(r1)     // Catch:{ all -> 0x002a }
            java.lang.ref.WeakReference<com.facetec.sdk.bg> r11 = r10.f9611t     // Catch:{ all -> 0x002a }
            java.lang.Object r11 = r11.get()     // Catch:{ all -> 0x002a }
            android.content.Context r11 = (android.content.Context) r11     // Catch:{ all -> 0x002a }
            com.facetec.sdk.C0497q.d((android.content.Context) r11, (com.facetec.sdk.C0469c) r0, (java.lang.String) r4, (java.lang.Throwable) r4)     // Catch:{ all -> 0x002a }
            goto L_0x013e
        L_0x013b:
            com.facetec.sdk.C0493o.d(r11)     // Catch:{ all -> 0x002a }
        L_0x013e:
            java.util.concurrent.Semaphore r10 = r10.f9615y
            r10.release()
            com.facetec.sdk.av.b(r2)
            return
        L_0x0147:
            java.util.concurrent.Semaphore r10 = r10.f9615y
            r10.release()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ae.a(com.facetec.sdk.ae, android.hardware.camera2.CameraDevice):void");
    }
}
