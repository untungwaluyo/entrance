package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.media.session.h;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facebook.stetho.server.http.HttpStatus;
import com.facetec.sdk.C0477g;
import com.facetec.sdk.ah;
import com.facetec.sdk.au;
import com.facetec.sdk.fa;
import com.facetec.sdk.gd;
import com.facetec.sdk.oa;
import com.facetec.sdk.or;
import com.facetec.sdk.qc;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Semaphore;

class ao {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: a  reason: collision with root package name */
    private static volatile boolean f9727a = false;

    /* renamed from: b  reason: collision with root package name */
    private static /* synthetic */ boolean f9728b = true;

    /* renamed from: c  reason: collision with root package name */
    private static long f9729c;

    /* renamed from: d  reason: collision with root package name */
    private static long f9730d;

    /* renamed from: e  reason: collision with root package name */
    private static final Semaphore f9731e = new Semaphore(1);

    /* renamed from: f  reason: collision with root package name */
    private static int f9732f = 0;

    /* renamed from: g  reason: collision with root package name */
    private static int f9733g = 1;

    /* renamed from: h  reason: collision with root package name */
    private static int f9734h = 0;
    private static int j;

    /* renamed from: com.facetec.sdk.ao$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9743a;

        /* renamed from: e  reason: collision with root package name */
        static final /* synthetic */ int[] f9744e;

        /* JADX WARNING: Can't wrap try/catch for region: R(55:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|21|22|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|72) */
        /* JADX WARNING: Can't wrap try/catch for region: R(56:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|21|22|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|72) */
        /* JADX WARNING: Can't wrap try/catch for region: R(57:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|17|18|19|21|22|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|72) */
        /* JADX WARNING: Can't wrap try/catch for region: R(58:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|17|18|19|21|22|23|(2:25|26)|27|(2:29|30)|31|33|34|35|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|72) */
        /* JADX WARNING: Can't wrap try/catch for region: R(59:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|21|22|23|(2:25|26)|27|(2:29|30)|31|33|34|35|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|72) */
        /* JADX WARNING: Can't wrap try/catch for region: R(60:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|21|22|23|(2:25|26)|27|29|30|31|33|34|35|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|72) */
        /* JADX WARNING: Can't wrap try/catch for region: R(61:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|(2:25|26)|27|29|30|31|33|34|35|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|72) */
        /* JADX WARNING: Can't wrap try/catch for region: R(63:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|72) */
        /* JADX WARNING: Code restructure failed: missing block: B:73:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x007d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x0087 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x0091 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x009b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x00a5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x00af */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x00b9 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x00c3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x00cd */
        /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x00d9 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x00e5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x00f1 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x00fd */
        /* JADX WARNING: Missing exception handler attribute for start block: B:65:0x0109 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x0115 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x0121 */
        static {
            /*
                com.facetec.sdk.FaceTecSessionStatus[] r0 = com.facetec.sdk.FaceTecSessionStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f9744e = r0
                r1 = 1
                com.facetec.sdk.FaceTecSessionStatus r2 = com.facetec.sdk.FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f9744e     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.FaceTecSessionStatus r3 = com.facetec.sdk.FaceTecSessionStatus.TIMEOUT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f9744e     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.FaceTecSessionStatus r4 = com.facetec.sdk.FaceTecSessionStatus.CONTEXT_SWITCH     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f9744e     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.FaceTecSessionStatus r5 = com.facetec.sdk.FaceTecSessionStatus.REVERSE_PORTRAIT_NOT_ALLOWED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                r4 = 5
                int[] r5 = f9744e     // Catch:{ NoSuchFieldError -> 0x003e }
                com.facetec.sdk.FaceTecSessionStatus r6 = com.facetec.sdk.FaceTecSessionStatus.LANDSCAPE_MODE_NOT_ALLOWED     // Catch:{ NoSuchFieldError -> 0x003e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5[r6] = r4     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                r5 = 6
                int[] r6 = f9744e     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.facetec.sdk.FaceTecSessionStatus r7 = com.facetec.sdk.FaceTecSessionStatus.NON_PRODUCTION_MODE_KEY_INVALID     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r6[r7] = r5     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                r6 = 7
                int[] r7 = f9744e     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.facetec.sdk.FaceTecSessionStatus r8 = com.facetec.sdk.FaceTecSessionStatus.USER_CANCELLED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r7[r8] = r6     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                r7 = 8
                int[] r8 = f9744e     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.facetec.sdk.FaceTecSessionStatus r9 = com.facetec.sdk.FaceTecSessionStatus.CAMERA_PERMISSION_DENIED     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r9 = r9.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r8[r9] = r7     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                r8 = 9
                int[] r9 = f9744e     // Catch:{ NoSuchFieldError -> 0x006c }
                com.facetec.sdk.FaceTecSessionStatus r10 = com.facetec.sdk.FaceTecSessionStatus.SESSION_UNSUCCESSFUL     // Catch:{ NoSuchFieldError -> 0x006c }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r9[r10] = r8     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                com.facetec.sdk.ar[] r9 = com.facetec.sdk.ar.values()
                int r9 = r9.length
                int[] r9 = new int[r9]
                f9743a = r9
                com.facetec.sdk.ar r10 = com.facetec.sdk.ar.FT_EVENT_ENROLL_SESSION_START     // Catch:{ NoSuchFieldError -> 0x007d }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x007d }
                r9[r10] = r1     // Catch:{ NoSuchFieldError -> 0x007d }
            L_0x007d:
                int[] r1 = f9743a     // Catch:{ NoSuchFieldError -> 0x0087 }
                com.facetec.sdk.ar r9 = com.facetec.sdk.ar.FT_EVENT_MID_ENROLL_SESSION_GLASSES_SUCCESS     // Catch:{ NoSuchFieldError -> 0x0087 }
                int r9 = r9.ordinal()     // Catch:{ NoSuchFieldError -> 0x0087 }
                r1[r9] = r0     // Catch:{ NoSuchFieldError -> 0x0087 }
            L_0x0087:
                int[] r0 = f9743a     // Catch:{ NoSuchFieldError -> 0x0091 }
                com.facetec.sdk.ar r1 = com.facetec.sdk.ar.FT_EVENT_ENROLL_SESSION_SUCCESS     // Catch:{ NoSuchFieldError -> 0x0091 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0091 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0091 }
            L_0x0091:
                int[] r0 = f9743a     // Catch:{ NoSuchFieldError -> 0x009b }
                com.facetec.sdk.ar r1 = com.facetec.sdk.ar.FT_EVENT_ENROLL_SESSION_FAIL     // Catch:{ NoSuchFieldError -> 0x009b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x009b }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x009b }
            L_0x009b:
                int[] r0 = f9743a     // Catch:{ NoSuchFieldError -> 0x00a5 }
                com.facetec.sdk.ar r1 = com.facetec.sdk.ar.FT_EVENT_ENROLL_SESSION_CANCEL     // Catch:{ NoSuchFieldError -> 0x00a5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a5 }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x00a5 }
            L_0x00a5:
                int[] r0 = f9743a     // Catch:{ NoSuchFieldError -> 0x00af }
                com.facetec.sdk.ar r1 = com.facetec.sdk.ar.FT_EVENT_VERIFY_SESSION_START     // Catch:{ NoSuchFieldError -> 0x00af }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00af }
                r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x00af }
            L_0x00af:
                int[] r0 = f9743a     // Catch:{ NoSuchFieldError -> 0x00b9 }
                com.facetec.sdk.ar r1 = com.facetec.sdk.ar.FT_EVENT_VERIFY_SESSION_SUCCESS     // Catch:{ NoSuchFieldError -> 0x00b9 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b9 }
                r0[r1] = r6     // Catch:{ NoSuchFieldError -> 0x00b9 }
            L_0x00b9:
                int[] r0 = f9743a     // Catch:{ NoSuchFieldError -> 0x00c3 }
                com.facetec.sdk.ar r1 = com.facetec.sdk.ar.FT_EVENT_VERIFY_SESSION_FAIL     // Catch:{ NoSuchFieldError -> 0x00c3 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c3 }
                r0[r1] = r7     // Catch:{ NoSuchFieldError -> 0x00c3 }
            L_0x00c3:
                int[] r0 = f9743a     // Catch:{ NoSuchFieldError -> 0x00cd }
                com.facetec.sdk.ar r1 = com.facetec.sdk.ar.FT_EVENT_VERIFY_SESSION_CANCEL     // Catch:{ NoSuchFieldError -> 0x00cd }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cd }
                r0[r1] = r8     // Catch:{ NoSuchFieldError -> 0x00cd }
            L_0x00cd:
                int[] r0 = f9743a     // Catch:{ NoSuchFieldError -> 0x00d9 }
                com.facetec.sdk.ar r1 = com.facetec.sdk.ar.FT_EVENT_AUTH_SESSION_START     // Catch:{ NoSuchFieldError -> 0x00d9 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d9 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00d9 }
            L_0x00d9:
                int[] r0 = f9743a     // Catch:{ NoSuchFieldError -> 0x00e5 }
                com.facetec.sdk.ar r1 = com.facetec.sdk.ar.FT_EVENT_AUTH_SESSION_SUCCESS     // Catch:{ NoSuchFieldError -> 0x00e5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e5 }
                r2 = 11
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00e5 }
            L_0x00e5:
                int[] r0 = f9743a     // Catch:{ NoSuchFieldError -> 0x00f1 }
                com.facetec.sdk.ar r1 = com.facetec.sdk.ar.FT_EVENT_AUTH_SESSION_FAIL     // Catch:{ NoSuchFieldError -> 0x00f1 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f1 }
                r2 = 12
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00f1 }
            L_0x00f1:
                int[] r0 = f9743a     // Catch:{ NoSuchFieldError -> 0x00fd }
                com.facetec.sdk.ar r1 = com.facetec.sdk.ar.FT_EVENT_AUTH_SESSION_CANCEL     // Catch:{ NoSuchFieldError -> 0x00fd }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x00fd }
                r2 = 13
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x00fd }
            L_0x00fd:
                int[] r0 = f9743a     // Catch:{ NoSuchFieldError -> 0x0109 }
                com.facetec.sdk.ar r1 = com.facetec.sdk.ar.FT_EVENT_DIAGNOSTIC_UPLOAD_FAIL     // Catch:{ NoSuchFieldError -> 0x0109 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0109 }
                r2 = 14
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0109 }
            L_0x0109:
                int[] r0 = f9743a     // Catch:{ NoSuchFieldError -> 0x0115 }
                com.facetec.sdk.ar r1 = com.facetec.sdk.ar.FT_EVENT_FACESCAN_SESSION_SUCCESS     // Catch:{ NoSuchFieldError -> 0x0115 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0115 }
                r2 = 15
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0115 }
            L_0x0115:
                int[] r0 = f9743a     // Catch:{ NoSuchFieldError -> 0x0121 }
                com.facetec.sdk.ar r1 = com.facetec.sdk.ar.FT_EVENT_PHOENIX_SESSION_FAIL     // Catch:{ NoSuchFieldError -> 0x0121 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0121 }
                r2 = 16
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0121 }
            L_0x0121:
                int[] r0 = f9743a     // Catch:{ NoSuchFieldError -> 0x012d }
                com.facetec.sdk.ar r1 = com.facetec.sdk.ar.FT_EVENT_FACESCAN_SESSION_FAIL     // Catch:{ NoSuchFieldError -> 0x012d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x012d }
                r2 = 17
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x012d }
            L_0x012d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ao.AnonymousClass3.<clinit>():void");
        }
    }

    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public static int f9747a;

        /* renamed from: c  reason: collision with root package name */
        public static int f9748c;
        @ew(c = "diagnosticSessionId")

        /* renamed from: b  reason: collision with root package name */
        private String f9749b;
        @ew(c = "event")

        /* renamed from: d  reason: collision with root package name */
        private String f9750d;
        @ew(c = "time")

        /* renamed from: e  reason: collision with root package name */
        private long f9751e;
        @ew(c = "diagnosticId")

        /* renamed from: h  reason: collision with root package name */
        private String f9752h;

        public d(String str, long j, String str2, String str3) {
            this.f9750d = str;
            this.f9751e = j;
            this.f9749b = str2;
            this.f9752h = str3;
        }

        public static int a() {
            int i6 = f9747a;
            int i9 = i6 % 8088692;
            f9747a = i6 + 1;
            if (i9 != 0) {
                return f9748c;
            }
            int i10 = h.i(450254086);
            f9748c = i10;
            return i10;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(short r5, short r6, int r7) {
        /*
            int r7 = r7 * 2
            int r7 = r7 + 4
            byte[] r0 = $$a
            int r5 = r5 * 48
            int r5 = 118 - r5
            int r6 = r6 * 2
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L_0x0016
            r4 = r6
            r3 = 0
            goto L_0x0026
        L_0x0016:
            r3 = 0
        L_0x0017:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r6) goto L_0x0022
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L_0x0022:
            int r3 = r3 + 1
            byte r4 = r0[r7]
        L_0x0026:
            int r4 = -r4
            int r5 = r5 + r4
            int r7 = r7 + 1
            goto L_0x0017
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ao.$$c(short, short, int):java.lang.String");
    }

    static {
        init$0();
        j = 1;
        b();
        j = (f9734h + 33) % 128;
        int i6 = f9734h + 43;
        j = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        f9733g = (f9732f + 53) % 128;
        e(objArr[0], objArr[1], objArr[2].longValue(), objArr[3], objArr[4]);
        int i6 = f9733g + 125;
        f9732f = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 67 / 0;
        }
        return null;
    }

    public static void d(Context context, ar arVar) {
        int i6 = f9732f + 55;
        f9733g = i6 % 128;
        if (i6 % 2 != 0) {
            e(context, arVar, (Runnable) null);
            int i9 = f9732f + 87;
            f9733g = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            }
            return;
        }
        e(context, arVar, (Runnable) null);
        throw null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void e(Context context, String str, String str2, String str3, boolean z9, long j5, Runnable runnable) {
        String str4 = str3;
        of d9 = au.d(context);
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        i("漃몙꨾潫ڵ틺?鸐᜛쀁켻趢◱ﺚ뭙⪎ꫢ㬴鑺᎜?짂藁˹읬?誾㑝롟⟻ﶮꧡ⤙ፌ艒彋塧ʰ部䰡䯚「", 1 - (SystemClock.elapsedRealtime() > 0 ? 1 : (SystemClock.elapsedRealtime() == 0 ? 0 : -1)), objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(bh.f10063d);
        String obj = sb.toString();
        oa.b bVar = new oa.b();
        Object[] objArr2 = new Object[1];
        i("撀췊擥댐", View.combineMeasuredStates(0, 0), objArr2);
        oa.b e9 = bVar.e(((String) objArr2[0]).intern(), str);
        Object[] objArr3 = new Object[1];
        i("┤䫃翯╀嘅ܾ捪퐪ᖌ瀙잍햸Ⓦ䆨?㍖彂쭒䆻", TextUtils.indexOf("", ""), objArr3);
        e9.e(((String) objArr3[0]).intern(), str2);
        if (str4 != null) {
            f9732f = (f9733g + 69) % 128;
            Object[] objArr4 = new Object[1];
            k("顂オ즍拮㯜퐰洋ؑ?案?", (ViewConfiguration.getLongPressTimeout() >> 16) + 43237, objArr4);
            e9.e(((String) objArr4[0]).intern(), str4);
            f9732f = (f9733g + 115) % 128;
        }
        Context context2 = context;
        try {
            no b9 = d9.b(C0477g.c(context, obj).e(e9.d()).a());
            final boolean z10 = z9;
            final Context context3 = context;
            final String str5 = str;
            final long j9 = j5;
            final String str6 = str2;
            final String str7 = str3;
            final Runnable runnable2 = runnable;
            b9.d(new nu() {

                /* renamed from: a  reason: collision with root package name */
                public static int f9735a;

                /* renamed from: e  reason: collision with root package name */
                public static int f9736e;

                public static int c() {
                    int i6 = f9736e;
                    int i9 = i6 % 8820191;
                    f9736e = i6 + 1;
                    if (i9 != 0) {
                        return f9735a;
                    }
                    int myUid = Process.myUid();
                    f9735a = myUid;
                    return myUid;
                }

                public final void b(IOException iOException) {
                    if (z10) {
                        Context context = context3;
                        String str = str5;
                        long j5 = j9;
                        String str2 = str6;
                        String str3 = str7;
                        int c9 = C0507v.c();
                        int a3 = gd.AnonymousClass33.a();
                        int d9 = or.AnonymousClass2.d();
                        ao.e(c9, 1772408993, fa.AnonymousClass4.c(), d9, new Object[]{context, str, Long.valueOf(j5), str2, str3}, a3, -1772408991);
                    }
                    Runnable runnable = runnable2;
                    if (runnable != null) {
                        runnable.run();
                    }
                }

                public final void b(oo ooVar) {
                    if (ao.c()) {
                        ao.d(context3);
                    }
                }
            });
        } catch (C0477g.b unused) {
            e(context, str, j5, str2, str3);
        }
    }

    private static void i(String str, int i6, Object[] objArr) {
        Object obj;
        if (str != null) {
            int i9 = $11 + 123;
            $10 = i9 % 128;
            if (i9 % 2 != 0) {
                obj = str.toCharArray();
                int i10 = 77 / 0;
            } else {
                obj = str.toCharArray();
            }
        } else {
            obj = str;
        }
        hg hgVar = new hg();
        char[] b9 = hg.b(f9729c ^ -2999983094288759713L, (char[]) obj, i6);
        hgVar.f11805e = 4;
        while (true) {
            int i11 = hgVar.f11805e;
            if (i11 >= b9.length) {
                break;
            }
            $10 = ($11 + 99) % 128;
            int i12 = i11 - 4;
            hgVar.f11804d = i12;
            long j5 = (long) (b9[i11] ^ b9[i11 % 4]);
            long j9 = (long) i12;
            try {
                Object[] objArr2 = new Object[3];
                objArr2[2] = Long.valueOf(f9729c);
                objArr2[1] = Long.valueOf(j9);
                objArr2[0] = Long.valueOf(j5);
                Object c9 = jf.c(-797244403);
                if (c9 == null) {
                    int i13 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)) + 24;
                    byte b10 = (byte) 0;
                    byte b11 = (byte) b10;
                    String $$c = $$c(b10, b11, (byte) b11);
                    Class cls = Long.TYPE;
                    c9 = jf.c(i13, (char) (ViewConfiguration.getTouchSlop() >> 8), 364 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 14696483, false, $$c, new Class[]{cls, cls, cls});
                }
                b9[i11] = ((Character) ((Method) c9).invoke((Object) null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = hgVar;
                objArr3[0] = hgVar;
                Object c10 = jf.c(789480839);
                if (c10 == null) {
                    Class<Object> cls2 = Object.class;
                    c10 = jf.c(23 - (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), (char) (61294 - View.combineMeasuredStates(0, 0)), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 191, -6962775, false, "y", new Class[]{cls2, cls2});
                }
                ((Method) c10).invoke((Object) null, objArr3);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        String str2 = new String(b9, 4, b9.length - 4);
        int i14 = $11 + 69;
        $10 = i14 % 128;
        if (i14 % 2 != 0) {
            int i15 = 8 / 0;
            objArr[0] = str2;
            return;
        }
        objArr[0] = str2;
    }

    public static void init$0() {
        $$a = new byte[]{Framer.STDIN_FRAME_PREFIX, -103, 37, 21};
        $$b = 206;
    }

    private static void k(String str, int i6, Object[] objArr) {
        Object obj;
        Class<Object> cls;
        int i9 = ($10 + 73) % 128;
        $11 = i9;
        if (str != null) {
            int i10 = i9 + 83;
            $10 = i10 % 128;
            if (i10 % 2 == 0) {
                obj = str.toCharArray();
            } else {
                str.toCharArray();
                throw null;
            }
        } else {
            obj = str;
        }
        char[] cArr = (char[]) obj;
        hf hfVar = new hf();
        hfVar.f11803d = i6;
        int length = cArr.length;
        long[] jArr = new long[length];
        hfVar.f11802a = 0;
        while (true) {
            int i11 = hfVar.f11802a;
            cls = Object.class;
            if (i11 >= cArr.length) {
                break;
            }
            char c9 = cArr[i11];
            try {
                Object[] objArr2 = new Object[3];
                objArr2[2] = hfVar;
                objArr2[1] = hfVar;
                objArr2[0] = Integer.valueOf(c9);
                Object c10 = jf.c(-1044989401);
                if (c10 == null) {
                    byte b9 = (byte) 1;
                    byte b10 = (byte) (b9 - 1);
                    c10 = jf.c(TextUtils.lastIndexOf("", '0', 0, 0) + 25, (char) (62215 - (ViewConfiguration.getMinimumFlingVelocity() >> 16)), 1590 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), 288226825, false, $$c(b9, b10, (byte) b10), new Class[]{Integer.TYPE, cls, cls});
                }
                jArr[i11] = ((Long) ((Method) c10).invoke((Object) null, objArr2)).longValue() ^ (f9730d ^ 4993223195589676842L);
                Object[] objArr3 = new Object[2];
                objArr3[1] = hfVar;
                objArr3[0] = hfVar;
                Object c11 = jf.c(263167737);
                if (c11 == null) {
                    c11 = jf.c((SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 23, (char) (10665 - KeyEvent.getDeadChar(0, 0)), (ViewConfiguration.getLongPressTimeout() >> 16) + 237, -550184233, false, "H", new Class[]{cls, cls});
                }
                ((Method) c11).invoke((Object) null, objArr3);
                $10 = ($11 + 97) % 128;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        char[] cArr2 = new char[length];
        hfVar.f11802a = 0;
        while (true) {
            int i12 = hfVar.f11802a;
            if (i12 < cArr.length) {
                cArr2[i12] = (char) ((int) jArr[i12]);
                Object[] objArr4 = new Object[2];
                objArr4[1] = hfVar;
                objArr4[0] = hfVar;
                Object c12 = jf.c(263167737);
                if (c12 == null) {
                    c12 = jf.c((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 24, (char) (10666 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 237 - (ViewConfiguration.getScrollDefaultDelay() >> 16), -550184233, false, "H", new Class[]{cls, cls});
                }
                ((Method) c12).invoke((Object) null, objArr4);
            } else {
                objArr[0] = new String(cArr2);
                return;
            }
        }
    }

    private static void a(Context context, List<d> list) {
        Object[] objArr = new Object[1];
        i("ꡰ쟍펳ꠘ篡᜝ꭷ≥奣橏릌ㅚ䫑墥袪û簪埚鼌Ṙ涑䙠Ế뒖ﱌﲘ\u001fꌴ쨼ㇿ鉃쇒?⌊胺크흸퐿＆⛆ꘆ엃㖬떻?Ѕ荓쭼᫭鋰", -1 - TextUtils.lastIndexOf("", '0', 0), objArr);
        try {
            au.d(context).b(C0477g.a(context, ((String) objArr[0]).intern(), list)).d(new nu() {

                /* renamed from: a  reason: collision with root package name */
                public static int f9745a;

                /* renamed from: b  reason: collision with root package name */
                public static int f9746b;

                public final void b(oo ooVar) {
                }

                public final void b(IOException iOException) {
                }

                public static int b() {
                    int i6 = f9746b;
                    int i9 = i6 % 6962327;
                    f9746b = i6 + 1;
                    if (i9 != 0) {
                        return f9745a;
                    }
                    int myTid = Process.myTid();
                    f9745a = myTid;
                    return myTid;
                }
            });
            f9733g = (f9732f + 43) % 128;
        } catch (C0477g.b e9) {
            SystemClock.elapsedRealtimeNanos();
            e9.getMessage();
        }
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        switch (AnonymousClass3.f9743a[objArr[0].ordinal()]) {
            case 1:
                Object[] objArr2 = new Object[1];
                i("裱㉩饇袛蝆", ViewConfiguration.getMinimumFlingVelocity() >> 16, objArr2);
                return ((String) objArr2[0]).intern();
            case 2:
                Object[] objArr3 = new Object[1];
                i("쥙㛵?줴剗", ViewConfiguration.getMaximumFlingVelocity() >> 16, objArr3);
                return ((String) objArr3[0]).intern();
            case 3:
                Object[] objArr4 = new Object[1];
                k("顈", 15439 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr4);
                return ((String) objArr4[0]).intern();
            case 4:
                Object[] objArr5 = new Object[1];
                i("帞뗸墺幱ꡨ", (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) - 1, objArr5);
                return ((String) objArr5[0]).intern();
            case 5:
                Object[] objArr6 = new Object[1];
                k("顖", 49459 - (ViewConfiguration.getFadingEdgeLength() >> 16), objArr6);
                return ((String) objArr6[0]).intern();
            case 6:
                Object[] objArr7 = new Object[1];
                k("顕", 2741 - (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr7);
                return ((String) objArr7[0]).intern();
            case 7:
                Object[] objArr8 = new Object[1];
                i("蓽狇쓘蒉퉌", TextUtils.getCapsMode("", 0, 0), objArr8);
                return ((String) objArr8[0]).intern();
            case 8:
                Object[] objArr9 = new Object[1];
                i("ꗐ綒", ViewConfiguration.getFadingEdgeLength() >> 16, objArr9);
                return ((String) objArr9[0]).intern();
            case 9:
                Object[] objArr10 = new Object[1];
                k("顐", (ViewConfiguration.getJumpTapTimeout() >> 16) + 27983, objArr10);
                return ((String) objArr10[0]).intern();
            case 10:
                Object[] objArr11 = new Object[1];
                k("顇", Color.red(0) + 17467, objArr11);
                return ((String) objArr11[0]).intern();
            case 11:
                Object[] objArr12 = new Object[1];
                k("顄", 58699 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr12);
                return ((String) objArr12[0]).intern();
            case 12:
                Object[] objArr13 = new Object[1];
                i("鳧ᖚੳ", KeyEvent.getMaxKeyCode() >> 16, objArr13);
                return ((String) objArr13[0]).intern();
            case 13:
                Object[] objArr14 = new Object[1];
                k("顂", (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 55672, objArr14);
                String intern = ((String) objArr14[0]).intern();
                int i6 = f9733g + 109;
                f9732f = i6 % 128;
                if (i6 % 2 != 0) {
                    int i9 = 73 / 0;
                }
                return intern;
            case 14:
                Object[] objArr15 = new Object[1];
                i("笌窎ᐃ筵Ⱪ", ViewConfiguration.getKeyRepeatDelay() >> 16, objArr15);
                String intern2 = ((String) objArr15[0]).intern();
                int i10 = f9732f + 25;
                f9733g = i10 % 128;
                if (i10 % 2 == 0) {
                    int i11 = 77 / 0;
                }
                return intern2;
            case 15:
                Object[] objArr16 = new Object[1];
                i("\\淪㮀$▙", -16777216 - Color.rgb(0, 0, 0), objArr16);
                return ((String) objArr16[0]).intern();
            case 16:
                Object[] objArr17 = new Object[1];
                k("顔", 29027 - KeyEvent.keyCodeFromString(""), objArr17);
                return ((String) objArr17[0]).intern();
            case 17:
                Object[] objArr18 = new Object[1];
                i("⁲Ἆ㒂 슽", ViewConfiguration.getPressedStateDuration() >> 16, objArr18);
                return ((String) objArr18[0]).intern();
            default:
                if (f9728b) {
                    Object[] objArr19 = new Object[1];
                    i("‍ꋗ뙮⁣Ữ䴄", (SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) - 1, objArr19);
                    return ((String) objArr19[0]).intern();
                }
                throw new AssertionError();
        }
    }

    public static /* synthetic */ boolean c() {
        int i6 = f9733g + 27;
        f9732f = i6 % 128;
        if (i6 % 2 == 0) {
            return f9727a;
        }
        int i9 = 36 / 0;
        return f9727a;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void c(Context context) {
        Semaphore semaphore;
        int i6 = f9733g + 123;
        f9732f = i6 % 128;
        List<d> list = null;
        if (i6 % 2 == 0) {
            try {
                semaphore = f9731e;
                semaphore.acquire();
                list = d(context, Boolean.TRUE);
            } catch (Exception e9) {
                e9.printStackTrace();
                semaphore = f9731e;
            } catch (Throwable th) {
                f9731e.release();
                throw th;
            }
            semaphore.release();
            if (list != null && !list.isEmpty()) {
                f9733g = (f9732f + 55) % 128;
                a(context, list);
                f9732f = (f9733g + 95) % 128;
                return;
            }
            return;
        }
        Semaphore semaphore2 = f9731e;
        semaphore2.acquire();
        d(context, Boolean.TRUE);
        semaphore2.release();
        throw null;
    }

    public static void d(Context context) {
        int i6 = f9732f + 113;
        f9733g = i6 % 128;
        if (i6 % 2 != 0) {
            db.e(new L(context.getApplicationContext(), 0));
        } else {
            db.e(new L(context.getApplicationContext(), 0));
            throw null;
        }
    }

    public static void a(Context context, FaceTecSessionStatus faceTecSessionStatus) {
        f9732f = (f9733g + 73) % 128;
        ap.e(faceTecSessionStatus, context);
        switch (AnonymousClass3.f9744e[faceTecSessionStatus.ordinal()]) {
            case 1:
                d(context, ar.FT_EVENT_VERIFY_SESSION_SUCCESS);
                return;
            case 2:
            case 3:
            case 4:
            case 5:
                d(context, ar.FT_EVENT_VERIFY_SESSION_FAIL);
                f9732f = (f9733g + 19) % 128;
                return;
            case 7:
            case 8:
            case 9:
                d(context, ar.FT_EVENT_VERIFY_SESSION_CANCEL);
                return;
            default:
                return;
        }
    }

    private static List<d> d(Context context, Boolean bool) {
        File cacheDir = context.getCacheDir();
        int c9 = fa.AnonymousClass4.c();
        int b9 = ah.e.b();
        int c10 = fa.AnonymousClass4.c();
        File file = new File(cacheDir, (String) e(c9, -63615760, ah.e.b(), c10, new Object[0], b9, 63615760));
        if (file.exists()) {
            d[] dVarArr = (d[]) new ea().e(new String(bi.d(file, e(context)), StandardCharsets.UTF_8), d[].class);
            if (bool.booleanValue()) {
                f9732f = (f9733g + 53) % 128;
                file.delete();
                f9727a = false;
            }
            return new ArrayList(Arrays.asList(dVarArr));
        }
        ArrayList arrayList = new ArrayList();
        f9733g = (f9732f + 119) % 128;
        return arrayList;
    }

    public static void e(Context context, ar arVar, Runnable runnable) {
        int i6 = f9733g + 121;
        f9732f = i6 % 128;
        String str = null;
        if (i6 % 2 != 0) {
            bh.c();
            throw null;
        } else if (bh.c()) {
            int c9 = fa.AnonymousClass4.c();
            int d9 = qc.b.AnonymousClass2.d();
            int e9 = au.c.e();
            String c10 = cd.c((String) e(c9, -540198330, gd.AnonymousClass33.a(), e9, new Object[]{arVar}, d9, 540198331));
            long time = new Date().getTime();
            if (arVar.c()) {
                int i9 = f9732f + 75;
                f9733g = i9 % 128;
                if (i9 % 2 != 0) {
                    str = ch.f10491d;
                } else {
                    String str2 = ch.f10490c;
                    throw null;
                }
            }
            String str3 = ch.f10490c;
            if (bh.f10063d == null) {
                e(context, c10, time, str3, str);
            }
            db.e(new K(context, c10, str3, str, time, runnable));
        }
    }

    private static String a(ar arVar) {
        Object[] objArr = {arVar};
        int c9 = fa.AnonymousClass4.c();
        int d9 = qc.b.AnonymousClass2.d();
        return (String) e(c9, -540198330, gd.AnonymousClass33.a(), au.c.e(), objArr, d9, 540198331);
    }

    private static void c(Context context, List<d> list) {
        f9732f = (f9733g + 125) % 128;
        try {
            Semaphore semaphore = f9731e;
            semaphore.acquire();
            List<d> d9 = d(context, Boolean.FALSE);
            d9.addAll(list);
            e(context, d9);
            f9727a = true;
            semaphore.release();
            f9732f = (f9733g + 33) % 128;
        } catch (Exception e9) {
            e9.printStackTrace();
            f9731e.release();
        } catch (Throwable th) {
            f9731e.release();
            throw th;
        }
    }

    public static void b() {
        f9729c = 6695313915780560903L;
        f9730d = -8842071927693732084L;
    }

    private static void e(Context context, String str, long j5, String str2, String str3) {
        c(context, Collections.singletonList(new d(str, j5, str2, str3)));
        f9732f = (f9733g + 43) % 128;
    }

    public static /* synthetic */ void b(Context context, String str, long j5, String str2, String str3) {
        int c9 = C0507v.c();
        int a3 = gd.AnonymousClass33.a();
        int d9 = or.AnonymousClass2.d();
        e(c9, 1772408993, fa.AnonymousClass4.c(), d9, new Object[]{context, str, Long.valueOf(j5), str2, str3}, a3, -1772408991);
    }

    private static void e(Context context, List<d> list) {
        String c9 = new ea().c((Object) list);
        byte[] e9 = e(context);
        File cacheDir = context.getCacheDir();
        int c10 = fa.AnonymousClass4.c();
        int b9 = ah.e.b();
        int c11 = fa.AnonymousClass4.c();
        bi.b(new File(cacheDir, (String) e(c10, -63615760, ah.e.b(), c11, new Object[0], b9, 63615760)), e9, c9.getBytes(StandardCharsets.UTF_8));
        f9733g = (f9732f + 17) % 128;
    }

    private static byte[] e(Context context) {
        int i6 = f9733g + 77;
        f9732f = i6 % 128;
        if (i6 % 2 != 0) {
            byte[] c9 = C0473e.c(context);
            Object[] objArr = new Object[1];
            i("䣔㳟招䢑胱ᅜᨎ␺맀酇ࢨ㝕꩷ꎯ㧎ڴ鲇곂⹨᠆贱뵳", View.MeasureSpec.makeMeasureSpec(0, 0), objArr);
            return bk.d(c9, ((String) objArr[0]).intern());
        }
        byte[] c10 = C0473e.c(context);
        Object[] objArr2 = new Object[1];
        i("䣔㳟招䢑胱ᅜᨎ␺맀酇ࢨ㝕꩷ꎯ㧎ڴ鲇곂⹨᠆贱뵳", View.MeasureSpec.makeMeasureSpec(0, 0), objArr2);
        return bk.d(c10, ((String) objArr2[0]).intern());
    }

    public static /* synthetic */ Object e(int i6, int i9, int i10, int i11, Object[] objArr, int i12, int i13) {
        int i14 = ~((~i6) | i9);
        int i15 = (-1465650404 * i14) + (1339426419 * i13) + (-126223985 * i9) + 43253760;
        int i16 = ~((~i9) | i13);
        int i17 = i16 | i14;
        int i18 = (1465650404 * i17) + i15;
        int i19 = (~((~i13) | i9)) | i16;
        int i20 = (1514143744 * i10) + (1302855680 * i11) + (-1540882432 * i12) + (1414658446 * i19) + i18;
        int i21 = (1201824936 * i10) + (762724209 * i11) + i9 + i13 + i12;
        int i22 = i21 * i21;
        int i23 = i14 * 1956;
        int i24 = i17 * -1956;
        int i25 = i19 * 978;
        int i26 = i12 * 162560975;
        int i27 = i11 * 701011807;
        int i28 = i10 * 237771736;
        int i29 = i22 * -223608832;
        int i30 = i29 + i28 + i27 + i26 + i25 + i24 + i23 + (i13 * 162559997) + ((i9 * 162561953) - 555857873);
        int i31 = (i30 * i30 * 703332352) + (1905524736 * i22) + i20;
        if (i31 == 1) {
            return b(objArr);
        }
        if (i31 == 2) {
            return c(objArr);
        }
        f9733g = (f9732f + 1) % 128;
        Object[] objArr2 = new Object[1];
        i("懇毡Ŝ憡ퟍ駗禳경邖옿歼뿹荊婏蹑떥ﮡ䶻邱ꐲ㼎", TextUtils.indexOf("", ""), objArr2);
        String intern = ((String) objArr2[0]).intern();
        f9732f = (f9733g + HttpStatus.HTTP_SWITCHING_PROTOCOLS) % 128;
        return intern;
    }

    private static String e() {
        int c9 = fa.AnonymousClass4.c();
        int b9 = ah.e.b();
        int c10 = fa.AnonymousClass4.c();
        return (String) e(c9, -63615760, ah.e.b(), c10, new Object[0], b9, 63615760);
    }
}
