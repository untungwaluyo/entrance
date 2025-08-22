package com.facetec.sdk;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Handler;
import android.speech.tts.TextToSpeech;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.facetec.sdk.FaceTecVocalGuidanceCustomization;
import com.facetec.sdk.bf;
import java.util.HashMap;

final class du {

    /* renamed from: a  reason: collision with root package name */
    static boolean f10948a = false;

    /* renamed from: b  reason: collision with root package name */
    private static Handler f10949b = null;

    /* renamed from: c  reason: collision with root package name */
    private static MediaPlayer f10950c = null;

    /* renamed from: d  reason: collision with root package name */
    private static Object f10951d = new Object();

    /* renamed from: e  reason: collision with root package name */
    static SharedPreferences f10952e = null;

    /* renamed from: f  reason: collision with root package name */
    private static MediaPlayer f10953f = null;

    /* renamed from: g  reason: collision with root package name */
    private static MediaPlayer f10954g = null;

    /* renamed from: h  reason: collision with root package name */
    private static MediaPlayer f10955h = null;

    /* renamed from: i  reason: collision with root package name */
    private static MediaPlayer f10956i = null;
    private static MediaPlayer j = null;

    /* renamed from: k  reason: collision with root package name */
    private static TextToSpeech f10957k = null;

    /* renamed from: l  reason: collision with root package name */
    private static boolean f10958l = false;

    /* renamed from: m  reason: collision with root package name */
    private static int f10959m = 0;

    /* renamed from: n  reason: collision with root package name */
    private static boolean f10960n = false;

    /* renamed from: o  reason: collision with root package name */
    private static boolean f10961o = false;

    /* renamed from: q  reason: collision with root package name */
    private static String f10962q = "";

    /* renamed from: com.facetec.sdk.du$4  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f10963c;

        /* JADX WARNING: Can't wrap try/catch for region: R(32:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|(3:31|32|34)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(34:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|34) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0084 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0090 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x009c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x00a8 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x00b4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.facetec.sdk.du$d[] r0 = com.facetec.sdk.du.d.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10963c = r0
                com.facetec.sdk.du$d r1 = com.facetec.sdk.du.d.GET_READY_PRESS_BUTTON_TAPPING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10963c     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.du$d r1 = com.facetec.sdk.du.d.GET_READY_PRESS_BUTTON_DELAYED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10963c     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.du$d r1 = com.facetec.sdk.du.d.RETRY_PRESS_BUTTON_TAPPING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10963c     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.du$d r1 = com.facetec.sdk.du.d.GET_READY_FRAME_YOUR_FACE_TAPPING     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f10963c     // Catch:{ NoSuchFieldError -> 0x003e }
                com.facetec.sdk.du$d r1 = com.facetec.sdk.du.d.GET_READY_FRAME_YOUR_FACE_AUTOMATIC     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f10963c     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.facetec.sdk.du$d r1 = com.facetec.sdk.du.d.FACE_CAPTURE_UNZOOMED_FRAME_YOUR_FACE_TAPPING     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f10963c     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.facetec.sdk.du$d r1 = com.facetec.sdk.du.d.FACE_CAPTURE_FRAME_YOUR_FACE_DELAYED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f10963c     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.facetec.sdk.du$d r1 = com.facetec.sdk.du.d.FACE_CAPTURE_ZOOMED_PLEASE_FRAME_YOUR_FACE_TAPPING     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f10963c     // Catch:{ NoSuchFieldError -> 0x006c }
                com.facetec.sdk.du$d r1 = com.facetec.sdk.du.d.FACE_CAPTURE_ZOOMED_MOVE_CLOSER_TAPPING     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f10963c     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.facetec.sdk.du$d r1 = com.facetec.sdk.du.d.FACE_CAPTURE_MOVE_CLOSER_AUTOMATIC     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f10963c     // Catch:{ NoSuchFieldError -> 0x0084 }
                com.facetec.sdk.du$d r1 = com.facetec.sdk.du.d.FACE_CAPTURE_MOVE_CLOSER_DELAYED     // Catch:{ NoSuchFieldError -> 0x0084 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0084 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0084 }
            L_0x0084:
                int[] r0 = f10963c     // Catch:{ NoSuchFieldError -> 0x0090 }
                com.facetec.sdk.du$d r1 = com.facetec.sdk.du.d.SUCCESS     // Catch:{ NoSuchFieldError -> 0x0090 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0090 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0090 }
            L_0x0090:
                int[] r0 = f10963c     // Catch:{ NoSuchFieldError -> 0x009c }
                com.facetec.sdk.du$d r1 = com.facetec.sdk.du.d.UPLOADING     // Catch:{ NoSuchFieldError -> 0x009c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                int[] r0 = f10963c     // Catch:{ NoSuchFieldError -> 0x00a8 }
                com.facetec.sdk.du$d r1 = com.facetec.sdk.du.d.RETRY     // Catch:{ NoSuchFieldError -> 0x00a8 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a8 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00a8 }
            L_0x00a8:
                int[] r0 = f10963c     // Catch:{ NoSuchFieldError -> 0x00b4 }
                com.facetec.sdk.du$d r1 = com.facetec.sdk.du.d.BLIND_USER_ASSIST_TAP_PROMPT     // Catch:{ NoSuchFieldError -> 0x00b4 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b4 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00b4 }
            L_0x00b4:
                int[] r0 = f10963c     // Catch:{ NoSuchFieldError -> 0x00c0 }
                com.facetec.sdk.du$d r1 = com.facetec.sdk.du.d.BLIND_USER_ASSIST_FACESCAN_FEEDBACK     // Catch:{ NoSuchFieldError -> 0x00c0 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c0 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00c0 }
            L_0x00c0:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.du.AnonymousClass4.<clinit>():void");
        }
    }

    public enum d {
        GET_READY_PRESS_BUTTON_TAPPING("GET_READY_PRESS_BUTTON_TAPPING"),
        GET_READY_FRAME_YOUR_FACE_TAPPING("GET_READY_FRAME_YOUR_FACE_TAPPING"),
        GET_READY_PRESS_BUTTON_DELAYED("GET_READY_PRESS_BUTTON_DELAYED"),
        GET_READY_FRAME_YOUR_FACE_AUTOMATIC("GET_READY_FRAME_YOUR_FACE_AUTOMATIC"),
        RETRY_PRESS_BUTTON_TAPPING("RETRY_PRESS_BUTTON_TAPPING"),
        FACE_CAPTURE_UNZOOMED_FRAME_YOUR_FACE_TAPPING("FACE_CAPTURE_UNZOOMED_FRAME_YOUR_FACE_TAPPING"),
        FACE_CAPTURE_FRAME_YOUR_FACE_DELAYED("FACE_CAPTURE_FRAME_YOUR_FACE_DELAYED"),
        FACE_CAPTURE_ZOOMED_MOVE_CLOSER_TAPPING("FACE_CAPTURE_ZOOMED_MOVE_CLOSER_TAPPING"),
        FACE_CAPTURE_ZOOMED_PLEASE_FRAME_YOUR_FACE_TAPPING("FACE_CAPTURE_ZOOMED_PLEASE_FRAME_YOUR_FACE_TAPPING"),
        FACE_CAPTURE_MOVE_CLOSER_AUTOMATIC("FACE_CAPTURE_MOVE_CLOSER_AUTOMATIC"),
        FACE_CAPTURE_MOVE_CLOSER_DELAYED("FACE_CAPTURE_MOVE_CLOSER_DELAYED"),
        BLIND_USER_ASSIST_TAP_PROMPT("BLIND_USER_ASSIST_TAP_PROMPT"),
        BLIND_USER_ASSIST_FACESCAN_FEEDBACK("BLIND_USER_ASSIST_FACESCAN_FEEDBACK"),
        SUCCESS("SUCCESS"),
        UPLOADING("UPLOADING"),
        RETRY("RETRY");
        

        /* renamed from: q  reason: collision with root package name */
        final String f10980q;

        private d(String str) {
            this.f10980q = str;
        }
    }

    public static void a() {
        TextToSpeech textToSpeech = f10957k;
        if (textToSpeech != null) {
            textToSpeech.shutdown();
            f10957k = null;
        }
    }

    public static void b(Context context, String str) {
        try {
            TextToSpeech textToSpeech = f10957k;
            if (textToSpeech != null) {
                textToSpeech.speak(str, 0, (HashMap) null);
            }
        } catch (Throwable th) {
            C0497q.d(context, C0469c.VG_PLAY_SOUND_ERROR, th.getMessage(), th);
        }
    }

    public static void e() {
        TextToSpeech textToSpeech = f10957k;
        if (textToSpeech != null && textToSpeech.isSpeaking()) {
            f10957k.stop();
        }
    }

    private static boolean g() {
        if (f10950c == null || j == null || f10956i == null || f10954g == null || f10953f == null || f10955h == null) {
            return true;
        }
        return false;
    }

    public static void h() {
        synchronized (f10951d) {
            try {
                Handler handler = f10949b;
                if (handler != null) {
                    handler.removeCallbacksAndMessages((Object) null);
                    f10949b = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c(int i6) {
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [android.speech.tts.TextToSpeech$OnInitListener, java.lang.Object] */
    private static synchronized void d(Context context) {
        synchronized (du.class) {
            try {
                AccessibilityManager accessibilityManager = (AccessibilityManager) context.getApplicationContext().getSystemService("accessibility");
                if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                    for (AccessibilityServiceInfo id2 : accessibilityManager.getEnabledAccessibilityServiceList(1)) {
                        if (id2.getId().contains("TalkBackService")) {
                            f10961o = true;
                        }
                    }
                }
                if (f10961o) {
                    cp.S();
                    if (f10957k == null) {
                        f10957k = new TextToSpeech(context, new Object());
                    }
                }
            } finally {
                while (true) {
                }
            }
        }
    }

    public static void c() {
        cp.M("acced", f10958l);
        cp.H("accen", f10962q);
    }

    public static void e(int i6) {
        f10959m = i6;
    }

    public static void a(String str) {
        if (!f10958l && f10960n) {
            f10958l = true;
            f10962q = str;
            c();
        }
    }

    public static void b() {
        MediaPlayer mediaPlayer = f10950c;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            f10950c = null;
        }
        MediaPlayer mediaPlayer2 = j;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
            j = null;
        }
        MediaPlayer mediaPlayer3 = f10956i;
        if (mediaPlayer3 != null) {
            mediaPlayer3.release();
            f10956i = null;
        }
        MediaPlayer mediaPlayer4 = f10955h;
        if (mediaPlayer4 != null) {
            mediaPlayer4.release();
            f10955h = null;
        }
        MediaPlayer mediaPlayer5 = f10954g;
        if (mediaPlayer5 != null) {
            mediaPlayer5.release();
            f10954g = null;
        }
        MediaPlayer mediaPlayer6 = f10953f;
        if (mediaPlayer6 != null) {
            mediaPlayer6.release();
            f10953f = null;
        }
        if (f10952e != null) {
            f10953f = null;
        }
    }

    public static void e(Context context) {
        Context applicationContext = context.getApplicationContext();
        FaceTecVocalGuidanceCustomization faceTecVocalGuidanceCustomization = FaceTecSDK.f9398a.vocalGuidanceCustomization;
        d(applicationContext);
        f10950c = e(applicationContext, faceTecVocalGuidanceCustomization.pleaseFrameYourFaceInTheOvalSoundFile);
        j = e(applicationContext, faceTecVocalGuidanceCustomization.pleaseMoveCloserSoundFile);
        f10956i = e(applicationContext, faceTecVocalGuidanceCustomization.pleaseRetrySoundFile);
        f10954g = e(applicationContext, faceTecVocalGuidanceCustomization.uploadingSoundFile);
        f10953f = e(applicationContext, faceTecVocalGuidanceCustomization.facescanSuccessfulSoundFile);
        f10955h = e(applicationContext, faceTecVocalGuidanceCustomization.pleasePressTheButtonToStartSoundFile);
        if (g()) {
            FaceTecSDK.f9398a.vocalGuidanceCustomization.mode = FaceTecVocalGuidanceCustomization.VocalGuidanceMode.NO_VOCAL_GUIDANCE;
        }
        SharedPreferences j5 = bh.j(applicationContext);
        f10952e = j5;
        f10948a = j5.getBoolean("facetecMoveCloserSoundHasBeenPlayed", false);
        f10960n = true;
    }

    private static void c(Context context, MediaPlayer mediaPlayer) {
        if (!d()) {
            try {
                mediaPlayer.start();
            } catch (Throwable th) {
                C0497q.d(context, C0469c.VG_PLAY_SOUND_ERROR, th.getMessage(), th);
            }
        }
    }

    public static void a(Context context, d dVar) {
        if (f10961o || (!ah.f9633a && !g() && !f10950c.isPlaying() && !j.isPlaying() && !f10956i.isPlaying() && !f10954g.isPlaying() && !f10953f.isPlaying() && !f10955h.isPlaying() && FaceTecSDK.f9398a.vocalGuidanceCustomization.mode != FaceTecVocalGuidanceCustomization.VocalGuidanceMode.NO_VOCAL_GUIDANCE)) {
            switch (AnonymousClass4.f10963c[dVar.ordinal()]) {
                case 1:
                case 2:
                case 3:
                    c(context, f10955h);
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    c(context, f10950c);
                    break;
                case 9:
                case 10:
                case 11:
                    c(context, j);
                    break;
                case 12:
                    c(context, f10953f);
                    break;
                case 13:
                    c(context, f10954g);
                    break;
                case 14:
                    c(context, f10956i);
                    break;
                case 15:
                    b(context, context.getString(R.string.FaceTec_accessibility_tap_guidance));
                    break;
                case 16:
                    b(context, context.getString(f10959m));
                    break;
            }
            C0497q.d(context, dVar);
        }
    }

    public static boolean d() {
        return f10961o;
    }

    private static MediaPlayer e(Context context, int i6) {
        if (i6 == -1) {
            return null;
        }
        return MediaPlayer.create(context, i6);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean e(bf bfVar, Context context, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (bfVar.getFragmentManager().findFragmentByTag("PreEnroll") != null) {
                C0467b bVar = ((bc) bfVar.getFragmentManager().findFragmentByTag("PreEnroll")).f9960b;
                if (bVar == null || bt.f10243l) {
                    return true;
                }
                if (bVar.isEnabled()) {
                    a(context, d.GET_READY_PRESS_BUTTON_TAPPING);
                } else {
                    a(context, d.FACE_CAPTURE_UNZOOMED_FRAME_YOUR_FACE_TAPPING);
                }
            } else if (bfVar.getFragmentManager().findFragmentByTag("RetryFaceScan") != null) {
                bc bcVar = (bc) bfVar.getFragmentManager().findFragmentByTag("RetryFaceScan");
                C0467b bVar2 = bcVar.f9960b;
                if (bVar2 == null || cw.f10690l) {
                    return true;
                }
                if (bVar2.isEnabled()) {
                    a(context, d.GET_READY_PRESS_BUTTON_TAPPING);
                } else if (((cw) bcVar).f10691m == 1) {
                    a(context, d.FACE_CAPTURE_UNZOOMED_FRAME_YOUR_FACE_TAPPING);
                }
            } else if (bfVar.getFragmentManager().findFragmentByTag("FaceScan") != null) {
                if (bfVar.f10004G != bf.e.FACESCAN_SESSION_STARTED) {
                    if (((ay) bfVar.getFragmentManager().findFragmentByTag("FaceScan")).f9884c == co.FRAME_YOUR_FACE) {
                        a(context, d.FACE_CAPTURE_ZOOMED_PLEASE_FRAME_YOUR_FACE_TAPPING);
                    }
                } else if (cp.i() == cm.ZOOM_CLOSE) {
                    if (cp.s() == ci.MOVE_FACE_CLOSER) {
                        a(context, d.FACE_CAPTURE_ZOOMED_MOVE_CLOSER_TAPPING);
                    } else if (cp.s() != ci.HOLD_STEADY) {
                        a(context, d.FACE_CAPTURE_ZOOMED_PLEASE_FRAME_YOUR_FACE_TAPPING);
                    }
                } else if (cp.i() == cm.ZOOM_FAR && cp.s() != ci.HOLD_STEADY) {
                    a(context, d.FACE_CAPTURE_UNZOOMED_FRAME_YOUR_FACE_TAPPING);
                }
            }
        }
        return true;
    }

    public static void b(Context context) {
        f10949b = new Handler();
        L l5 = new L(context, 11);
        if (FaceTecSDK.f9398a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.FULL_VOCAL_GUIDANCE) {
            f10949b.postDelayed(l5, 4500);
        } else if (FaceTecSDK.f9398a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.MINIMAL_VOCAL_GUIDANCE) {
            f10949b.postDelayed(l5, 15000);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(Context context) {
        if (cp.i() == cm.ZOOM_FAR) {
            a(context, d.FACE_CAPTURE_FRAME_YOUR_FACE_DELAYED);
        }
    }

    public static void a(bf bfVar) {
        if (FaceTecSDK.f9398a.vocalGuidanceCustomization.mode != FaceTecVocalGuidanceCustomization.VocalGuidanceMode.NO_VOCAL_GUIDANCE) {
            bfVar.f10008K.setOnTouchListener(new o1(bfVar, bfVar));
        }
    }
}
