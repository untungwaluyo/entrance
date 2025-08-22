package com.facetec.sdk;

import K.e;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.stetho.server.http.HttpStatus;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.fa;
import com.facetec.sdk.fu;
import com.facetec.sdk.gd;
import com.facetec.sdk.ox;
import com.facetec.sdk.qj;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$DisplayCommand;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

final class di {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: a  reason: collision with root package name */
    private static final C0483j<Float> f10808a = new C0483j<>();

    /* renamed from: b  reason: collision with root package name */
    private static char f10809b;

    /* renamed from: c  reason: collision with root package name */
    private static final C0483j<Float> f10810c = new C0483j<>();

    /* renamed from: d  reason: collision with root package name */
    private static final C0483j<Float> f10811d = new C0483j<>();

    /* renamed from: e  reason: collision with root package name */
    private static char f10812e;

    /* renamed from: f  reason: collision with root package name */
    private static char f10813f;

    /* renamed from: g  reason: collision with root package name */
    private static int f10814g = 1;

    /* renamed from: h  reason: collision with root package name */
    private static int f10815h = 0;

    /* renamed from: i  reason: collision with root package name */
    private static int f10816i = 0;
    private static char j;

    /* renamed from: n  reason: collision with root package name */
    private static int f10817n;

    /* renamed from: com.facetec.sdk.di$4  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f10818b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f10819c;

        /* renamed from: d  reason: collision with root package name */
        static final /* synthetic */ int[] f10820d;

        /* JADX WARNING: Can't wrap try/catch for region: R(58:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|21|22|23|(2:25|26)|27|(2:29|30)|31|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|71|72|(3:73|74|76)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(59:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|21|22|23|(2:25|26)|27|(2:29|30)|31|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|71|72|(3:73|74|76)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(60:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|17|18|19|21|22|23|(2:25|26)|27|(2:29|30)|31|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|71|72|(3:73|74|76)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(61:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|21|22|23|(2:25|26)|27|(2:29|30)|31|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|71|72|(3:73|74|76)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(63:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|(2:25|26)|27|29|30|31|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|71|72|(3:73|74|76)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(65:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|36|37|38|39|40|41|42|43|44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|71|72|(3:73|74|76)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0071 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:37:0x007b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:39:0x0085 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x008f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x0099 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:45:0x00a3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:47:0x00ad */
        /* JADX WARNING: Missing exception handler attribute for start block: B:49:0x00b7 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x00c3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:53:0x00cf */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x00db */
        /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x00e7 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x00f3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x00ff */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x010b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:65:0x0117 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x0123 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:73:0x0140 */
        static {
            /*
                com.facetec.sdk.cf[] r0 = com.facetec.sdk.cf.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10820d = r0
                r1 = 1
                com.facetec.sdk.cf r2 = com.facetec.sdk.cf.UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f10820d     // Catch:{ NoSuchFieldError -> 0x001d }
                com.facetec.sdk.cf r3 = com.facetec.sdk.cf.STARTING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f10820d     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.facetec.sdk.cf r4 = com.facetec.sdk.cf.SCANNING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f10820d     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.facetec.sdk.cf r5 = com.facetec.sdk.cf.WEAK_CONNECTION     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                r4 = 5
                int[] r5 = f10820d     // Catch:{ NoSuchFieldError -> 0x003e }
                com.facetec.sdk.cf r6 = com.facetec.sdk.cf.FINISHED_WITH_SUCCESS     // Catch:{ NoSuchFieldError -> 0x003e }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r5[r6] = r4     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                r5 = 6
                int[] r6 = f10820d     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.facetec.sdk.cf r7 = com.facetec.sdk.cf.FINISHED_WITH_ERROR     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r6[r7] = r5     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                r6 = 7
                int[] r7 = f10820d     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.facetec.sdk.cf r8 = com.facetec.sdk.cf.SKIPPED     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r7[r8] = r6     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                r7 = 8
                int[] r8 = f10820d     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.facetec.sdk.cf r9 = com.facetec.sdk.cf.DISABLED     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r9 = r9.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r8[r9] = r7     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                com.facetec.sdk.ct[] r8 = com.facetec.sdk.ct.values()
                int r8 = r8.length
                int[] r8 = new int[r8]
                f10818b = r8
                com.facetec.sdk.ct r9 = com.facetec.sdk.ct.UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0071 }
                int r9 = r9.ordinal()     // Catch:{ NoSuchFieldError -> 0x0071 }
                r8[r9] = r1     // Catch:{ NoSuchFieldError -> 0x0071 }
            L_0x0071:
                int[] r8 = f10818b     // Catch:{ NoSuchFieldError -> 0x007b }
                com.facetec.sdk.ct r9 = com.facetec.sdk.ct.IDSCAN_RETRY_FACE_DID_NOT_MATCH     // Catch:{ NoSuchFieldError -> 0x007b }
                int r9 = r9.ordinal()     // Catch:{ NoSuchFieldError -> 0x007b }
                r8[r9] = r0     // Catch:{ NoSuchFieldError -> 0x007b }
            L_0x007b:
                int[] r8 = f10818b     // Catch:{ NoSuchFieldError -> 0x0085 }
                com.facetec.sdk.ct r9 = com.facetec.sdk.ct.IDSCAN_RETRY_ID_NOT_FULLY_VISIBLE     // Catch:{ NoSuchFieldError -> 0x0085 }
                int r9 = r9.ordinal()     // Catch:{ NoSuchFieldError -> 0x0085 }
                r8[r9] = r2     // Catch:{ NoSuchFieldError -> 0x0085 }
            L_0x0085:
                int[] r2 = f10818b     // Catch:{ NoSuchFieldError -> 0x008f }
                com.facetec.sdk.ct r8 = com.facetec.sdk.ct.IDSCAN_RETRY_OCR_RESULTS_NOT_GOOD_ENOUGH     // Catch:{ NoSuchFieldError -> 0x008f }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x008f }
                r2[r8] = r3     // Catch:{ NoSuchFieldError -> 0x008f }
            L_0x008f:
                int[] r2 = f10818b     // Catch:{ NoSuchFieldError -> 0x0099 }
                com.facetec.sdk.ct r3 = com.facetec.sdk.ct.IDSCAN_RETRY_ID_TYPE_NOT_SUPPORTED     // Catch:{ NoSuchFieldError -> 0x0099 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0099 }
                r2[r3] = r4     // Catch:{ NoSuchFieldError -> 0x0099 }
            L_0x0099:
                int[] r2 = f10818b     // Catch:{ NoSuchFieldError -> 0x00a3 }
                com.facetec.sdk.ct r3 = com.facetec.sdk.ct.IDSCAN_RETRY_BARCODE_NOT_READ     // Catch:{ NoSuchFieldError -> 0x00a3 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a3 }
                r2[r3] = r5     // Catch:{ NoSuchFieldError -> 0x00a3 }
            L_0x00a3:
                int[] r2 = f10818b     // Catch:{ NoSuchFieldError -> 0x00ad }
                com.facetec.sdk.ct r3 = com.facetec.sdk.ct.IDSCAN_RETRY_USER_CONFIRMATION     // Catch:{ NoSuchFieldError -> 0x00ad }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ad }
                r2[r3] = r6     // Catch:{ NoSuchFieldError -> 0x00ad }
            L_0x00ad:
                int[] r2 = f10818b     // Catch:{ NoSuchFieldError -> 0x00b7 }
                com.facetec.sdk.ct r3 = com.facetec.sdk.ct.IDSCAN_SKIP_OR_ERROR_NFC     // Catch:{ NoSuchFieldError -> 0x00b7 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b7 }
                r2[r3] = r7     // Catch:{ NoSuchFieldError -> 0x00b7 }
            L_0x00b7:
                int[] r2 = f10818b     // Catch:{ NoSuchFieldError -> 0x00c3 }
                com.facetec.sdk.ct r3 = com.facetec.sdk.ct.IDSCAN_SUCCESS_FRONT_SIDE     // Catch:{ NoSuchFieldError -> 0x00c3 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c3 }
                r4 = 9
                r2[r3] = r4     // Catch:{ NoSuchFieldError -> 0x00c3 }
            L_0x00c3:
                int[] r2 = f10818b     // Catch:{ NoSuchFieldError -> 0x00cf }
                com.facetec.sdk.ct r3 = com.facetec.sdk.ct.IDSCAN_SUCCESS_FRONT_SIDE_BACK_NEXT     // Catch:{ NoSuchFieldError -> 0x00cf }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cf }
                r4 = 10
                r2[r3] = r4     // Catch:{ NoSuchFieldError -> 0x00cf }
            L_0x00cf:
                int[] r2 = f10818b     // Catch:{ NoSuchFieldError -> 0x00db }
                com.facetec.sdk.ct r3 = com.facetec.sdk.ct.IDSCAN_SUCCESS_FRONT_SIDE_NFC_NEXT     // Catch:{ NoSuchFieldError -> 0x00db }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x00db }
                r4 = 11
                r2[r3] = r4     // Catch:{ NoSuchFieldError -> 0x00db }
            L_0x00db:
                int[] r2 = f10818b     // Catch:{ NoSuchFieldError -> 0x00e7 }
                com.facetec.sdk.ct r3 = com.facetec.sdk.ct.IDSCAN_SUCCESS_BACK_SIDE     // Catch:{ NoSuchFieldError -> 0x00e7 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e7 }
                r4 = 12
                r2[r3] = r4     // Catch:{ NoSuchFieldError -> 0x00e7 }
            L_0x00e7:
                int[] r2 = f10818b     // Catch:{ NoSuchFieldError -> 0x00f3 }
                com.facetec.sdk.ct r3 = com.facetec.sdk.ct.IDSCAN_SUCCESS_BACK_SIDE_NFC_NEXT     // Catch:{ NoSuchFieldError -> 0x00f3 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f3 }
                r4 = 13
                r2[r3] = r4     // Catch:{ NoSuchFieldError -> 0x00f3 }
            L_0x00f3:
                int[] r2 = f10818b     // Catch:{ NoSuchFieldError -> 0x00ff }
                com.facetec.sdk.ct r3 = com.facetec.sdk.ct.IDSCAN_SUCCESS_PASSPORT     // Catch:{ NoSuchFieldError -> 0x00ff }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ff }
                r4 = 14
                r2[r3] = r4     // Catch:{ NoSuchFieldError -> 0x00ff }
            L_0x00ff:
                int[] r2 = f10818b     // Catch:{ NoSuchFieldError -> 0x010b }
                com.facetec.sdk.ct r3 = com.facetec.sdk.ct.IDSCAN_SUCCESS_PASSPORT_NFC_NEXT     // Catch:{ NoSuchFieldError -> 0x010b }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x010b }
                r4 = 15
                r2[r3] = r4     // Catch:{ NoSuchFieldError -> 0x010b }
            L_0x010b:
                int[] r2 = f10818b     // Catch:{ NoSuchFieldError -> 0x0117 }
                com.facetec.sdk.ct r3 = com.facetec.sdk.ct.IDSCAN_SUCCESS_USER_CONFIRMATION     // Catch:{ NoSuchFieldError -> 0x0117 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0117 }
                r4 = 16
                r2[r3] = r4     // Catch:{ NoSuchFieldError -> 0x0117 }
            L_0x0117:
                int[] r2 = f10818b     // Catch:{ NoSuchFieldError -> 0x0123 }
                com.facetec.sdk.ct r3 = com.facetec.sdk.ct.IDSCAN_SUCCESS_NFC     // Catch:{ NoSuchFieldError -> 0x0123 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0123 }
                r4 = 17
                r2[r3] = r4     // Catch:{ NoSuchFieldError -> 0x0123 }
            L_0x0123:
                int[] r2 = f10818b     // Catch:{ NoSuchFieldError -> 0x012f }
                com.facetec.sdk.ct r3 = com.facetec.sdk.ct.IDSCAN_SUCCESS_ADDITIONAL_REVIEW     // Catch:{ NoSuchFieldError -> 0x012f }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x012f }
                r4 = 18
                r2[r3] = r4     // Catch:{ NoSuchFieldError -> 0x012f }
            L_0x012f:
                com.facetec.sdk.dm$b[] r2 = com.facetec.sdk.dm.b.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f10819c = r2
                com.facetec.sdk.dm$b r3 = com.facetec.sdk.dm.b.RESOURCE     // Catch:{ NoSuchFieldError -> 0x0140 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0140 }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x0140 }
            L_0x0140:
                int[] r1 = f10819c     // Catch:{ NoSuchFieldError -> 0x014a }
                com.facetec.sdk.dm$b r2 = com.facetec.sdk.dm.b.COLOR     // Catch:{ NoSuchFieldError -> 0x014a }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x014a }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x014a }
            L_0x014a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.di.AnonymousClass4.<clinit>():void");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(byte r6, byte r7, short r8) {
        /*
            int r6 = r6 + 4
            int r8 = r8 * 4
            int r8 = 117 - r8
            byte[] r0 = $$a
            int r7 = r7 * 2
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L_0x0017
            r3 = r0
            r4 = 0
            r0 = r7
            goto L_0x002e
        L_0x0017:
            r3 = 0
        L_0x0018:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r7) goto L_0x0023
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0023:
            int r6 = r6 + 1
            byte r4 = r0[r6]
            int r3 = r3 + 1
            r5 = r0
            r0 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L_0x002e:
            int r8 = -r8
            int r8 = r8 + r0
            r0 = r3
            r3 = r4
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.di.$$c(byte, byte, short):java.lang.String");
    }

    static {
        init$0();
        f10817n = 1;
        bm();
        int i6 = f10815h + 19;
        f10817n = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    public static int A() {
        int i6;
        int i9;
        int i10 = f10816i + 71;
        f10814g = i10 % 128;
        if (i10 % 2 == 0) {
            i6 = FaceTecSDK.f9398a.f9364m.progressStrokeWidth;
            i9 = 120;
        } else {
            i6 = FaceTecSDK.f9398a.f9364m.progressStrokeWidth;
            i9 = 6;
        }
        int a3 = a(i6, i9);
        int i11 = f10816i + 23;
        f10814g = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 67 / 0;
        }
        return a3;
    }

    public static int B() {
        f10816i = (f10814g + 45) % 128;
        int a3 = a(FaceTecSDK.f9398a.f9366o.cornerRadius, 20);
        f10816i = (f10814g + 3) % 128;
        return a3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x004b, code lost:
        r7.setBackgroundColor(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x004e, code lost:
        return null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x002c, code lost:
        if (r5 != 2) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0045, code lost:
        if (r5 != 2) goto L_0x0047;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ java.lang.Object C(java.lang.Object[] r7) {
        /*
            r0 = 0
            r7 = r7[r0]
            android.view.View r7 = (android.view.View) r7
            int r1 = f10816i
            int r1 = r1 + 51
            int r2 = r1 % 128
            f10814g = r2
            r2 = 2
            int r1 = r1 % r2
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L_0x002f
            int r1 = br()
            int[] r5 = com.facetec.sdk.di.AnonymousClass4.f10819c
            android.content.Context r6 = r7.getContext()
            com.facetec.sdk.dm$b r6 = com.facetec.sdk.dm.a((android.content.Context) r6, (int) r1)
            int r6 = r6.ordinal()
            r5 = r5[r6]
            r6 = 97
            int r6 = r6 / r0
            if (r5 == r3) goto L_0x004f
            if (r5 == r2) goto L_0x004b
            goto L_0x0047
        L_0x002f:
            int r1 = br()
            int[] r5 = com.facetec.sdk.di.AnonymousClass4.f10819c
            android.content.Context r6 = r7.getContext()
            com.facetec.sdk.dm$b r6 = com.facetec.sdk.dm.a((android.content.Context) r6, (int) r1)
            int r6 = r6.ordinal()
            r5 = r5[r6]
            if (r5 == r3) goto L_0x004f
            if (r5 == r2) goto L_0x004b
        L_0x0047:
            r7.setBackgroundColor(r0)
            return r4
        L_0x004b:
            r7.setBackgroundColor(r1)
            return r4
        L_0x004f:
            r7.setBackgroundResource(r1)
            int r7 = f10816i
            int r7 = r7 + 41
            int r7 = r7 % 128
            f10814g = r7
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.di.C(java.lang.Object[]):java.lang.Object");
    }

    public static int D() {
        int c9 = fu.e.c();
        int e9 = qj.a.e();
        return ((Integer) c(gd.AnonymousClass8.d(), -749436894, c9, 749436907, new Object[0], hk.d(), e9)).intValue();
    }

    public static int E() {
        int i6;
        int i9;
        int i10 = f10814g + 33;
        f10816i = i10 % 128;
        if (i10 % 2 != 0) {
            i6 = FaceTecSDK.f9398a.f9359g.reviewScreenTextBackgroundCornerRadius;
            i9 = 43;
        } else {
            i6 = FaceTecSDK.f9398a.f9359g.reviewScreenTextBackgroundCornerRadius;
            i9 = 6;
        }
        int a3 = a(i6, i9);
        f10816i = (f10814g + 125) % 128;
        return a3;
    }

    public static int F() {
        f10816i = (f10814g + 115) % 128;
        int a3 = a(FaceTecSDK.f9398a.f9359g.buttonCornerRadius, 8);
        int i6 = f10816i + 1;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return a3;
        }
        throw null;
    }

    public static int G() {
        int i6;
        int i9;
        int i10 = f10816i + 49;
        f10814g = i10 % 128;
        if (i10 % 2 == 0) {
            i6 = FaceTecSDK.f9398a.f9359g.captureScreenTextBackgroundCornerRadius;
            i9 = 32;
        } else {
            i6 = FaceTecSDK.f9398a.f9359g.captureScreenTextBackgroundCornerRadius;
            i9 = 6;
        }
        int a3 = a(i6, i9);
        int i11 = f10816i + 49;
        f10814g = i11 % 128;
        if (i11 % 2 != 0) {
            return a3;
        }
        throw null;
    }

    public static int H() {
        int i6;
        int i9;
        int i10 = f10816i + 13;
        f10814g = i10 % 128;
        if (i10 % 2 == 0) {
            i6 = FaceTecSDK.f9398a.f9360h.buttonCornerRadius;
            i9 = 125;
        } else {
            i6 = FaceTecSDK.f9398a.f9360h.buttonCornerRadius;
            i9 = 8;
        }
        return a(i6, i9);
    }

    public static int I() {
        f10816i = (f10814g + 59) % 128;
        int a3 = a(FaceTecSDK.f9398a.j.buttonCornerRadius, 8);
        int i6 = f10816i + 41;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return a3;
        }
        throw null;
    }

    public static int J() {
        f10814g = (f10816i + 21) % 128;
        int a3 = a(FaceTecSDK.f9398a.f9360h.inputFieldCornerRadius, 3);
        f10814g = (f10816i + HttpStatus.HTTP_SWITCHING_PROTOCOLS) % 128;
        return a3;
    }

    public static Typeface K() {
        int i6 = f10816i + 77;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            FaceTecGuidanceCustomization faceTecGuidanceCustomization = FaceTecSDK.f9398a.j;
            return (Typeface) c(faceTecGuidanceCustomization.readyScreenSubtextFont, faceTecGuidanceCustomization.subtextFont);
        }
        FaceTecGuidanceCustomization faceTecGuidanceCustomization2 = FaceTecSDK.f9398a.j;
        Typeface typeface = (Typeface) c(faceTecGuidanceCustomization2.readyScreenSubtextFont, faceTecGuidanceCustomization2.subtextFont);
        throw null;
    }

    public static int L() {
        int i6;
        int i9;
        int i10 = f10814g + 99;
        f10816i = i10 % 128;
        if (i10 % 2 != 0) {
            i6 = FaceTecSDK.f9398a.f9359g.captureFrameCornerRadius;
            i9 = 80;
        } else {
            i6 = FaceTecSDK.f9398a.f9359g.captureFrameCornerRadius;
            i9 = 12;
        }
        return a(i6, i9);
    }

    public static Typeface M() {
        int i6 = f10814g + 61;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            FaceTecGuidanceCustomization faceTecGuidanceCustomization = FaceTecSDK.f9398a.j;
            return (Typeface) c(faceTecGuidanceCustomization.retryScreenHeaderFont, faceTecGuidanceCustomization.headerFont);
        }
        FaceTecGuidanceCustomization faceTecGuidanceCustomization2 = FaceTecSDK.f9398a.j;
        Typeface typeface = (Typeface) c(faceTecGuidanceCustomization2.retryScreenHeaderFont, faceTecGuidanceCustomization2.headerFont);
        throw null;
    }

    public static Typeface N() {
        int i6 = f10814g + 123;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            FaceTecGuidanceCustomization faceTecGuidanceCustomization = FaceTecSDK.f9398a.j;
            return (Typeface) c(faceTecGuidanceCustomization.readyScreenHeaderFont, faceTecGuidanceCustomization.headerFont);
        }
        FaceTecGuidanceCustomization faceTecGuidanceCustomization2 = FaceTecSDK.f9398a.j;
        Typeface typeface = (Typeface) c(faceTecGuidanceCustomization2.readyScreenHeaderFont, faceTecGuidanceCustomization2.headerFont);
        throw null;
    }

    public static int O() {
        int i6 = f10814g + 23;
        f10816i = i6 % 128;
        if (i6 % 2 != 0) {
            cc();
            throw null;
        } else if (cc()) {
            return c(FaceTecSDK.f9398a.f9361i.backgroundColors);
        } else {
            int c9 = c(FaceTecSDK.f9398a.f9359g.idFeedbackScreenBackgroundColors);
            f10816i = (f10814g + 11) % 128;
            return c9;
        }
    }

    public static Typeface P() {
        int i6 = f10816i + 25;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            FaceTecGuidanceCustomization faceTecGuidanceCustomization = FaceTecSDK.f9398a.j;
            return (Typeface) c(faceTecGuidanceCustomization.retryScreenSubtextFont, faceTecGuidanceCustomization.subtextFont);
        }
        FaceTecGuidanceCustomization faceTecGuidanceCustomization2 = FaceTecSDK.f9398a.j;
        Typeface typeface = (Typeface) c(faceTecGuidanceCustomization2.retryScreenSubtextFont, faceTecGuidanceCustomization2.subtextFont);
        throw null;
    }

    public static int Q() {
        f10814g = (f10816i + 27) % 128;
        int i6 = bl().f9359g.additionalReviewScreenForegroundColor;
        int i9 = f10816i + 105;
        f10814g = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 59 / 0;
        }
        return i6;
    }

    public static int R() {
        int c9 = qn.c();
        int a3 = ga.a();
        return ((Integer) c(gd.AnonymousClass9.d(), 1105826103, c9, -1105826074, new Object[0], qj.a.e(), a3)).intValue();
    }

    public static int S() {
        f10816i = (f10814g + 23) % 128;
        int i6 = bl().f9361i.foregroundColor;
        int i9 = f10816i + 35;
        f10814g = i9 % 128;
        if (i9 % 2 != 0) {
            return i6;
        }
        throw null;
    }

    public static int T() {
        f10814g = (f10816i + 95) % 128;
        int c9 = c(FaceTecSDK.f9398a.j.backgroundColors);
        int i6 = f10814g + 21;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return c9;
        }
        throw null;
    }

    public static int U() {
        f10816i = (f10814g + 75) % 128;
        int i6 = bl().f9361i.activityIndicatorColor;
        int i9 = f10814g + 61;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 16 / 0;
        }
        return i6;
    }

    public static int V() {
        int d9 = ox.e.d();
        int d10 = gd.AnonymousClass8.d();
        return ((Integer) c(qn.c(), 393240151, d9, -393240150, new Object[0], gd.AnonymousClass8.d(), d10)).intValue();
    }

    public static int W() {
        int i6 = f10814g + 91;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = bl().j.readyScreenTextBackgroundColor;
            f10816i = (f10814g + 19) % 128;
            return i9;
        }
        int i10 = bl().j.readyScreenTextBackgroundColor;
        throw null;
    }

    public static int X() {
        f10814g = (f10816i + 31) % 128;
        int c9 = c(FaceTecSDK.f9398a.f9358f.backgroundColor);
        int i6 = f10816i + 47;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return c9;
        }
        throw null;
    }

    public static int Y() {
        int i6 = f10814g + 3;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return bl().j.buttonTextDisabledColor;
        }
        int i9 = 85 / 0;
        return bl().j.buttonTextDisabledColor;
    }

    public static int Z() {
        int i6 = f10816i + 11;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return bl().j.buttonTextHighlightColor;
        }
        int i9 = bl().j.buttonTextHighlightColor;
        throw null;
    }

    public static synchronized float a() {
        float floatValue;
        synchronized (di.class) {
            try {
                int i6 = f10816i + 77;
                f10814g = i6 % 128;
                if (i6 % 2 != 0) {
                    floatValue = f10810c.e(new C0488l0(3)).floatValue();
                    int i9 = f10814g + 105;
                    f10816i = i9 % 128;
                    if (i9 % 2 != 0) {
                        throw null;
                    }
                } else {
                    f10810c.e(new C0488l0(3)).floatValue();
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return floatValue;
    }

    public static int aA() {
        f10816i = (f10814g + 71) % 128;
        int i6 = bl().f9360h.inputFieldBorderColor;
        f10816i = (f10814g + 63) % 128;
        return i6;
    }

    public static int aB() {
        int i6 = f10816i + 51;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return bl().f9360h.scrollIndicatorBorderColor;
        }
        int i9 = 22 / 0;
        return bl().f9360h.scrollIndicatorBorderColor;
    }

    public static int aC() {
        int i6 = f10814g + 105;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = bl().f9359g.captureScreenTextBackgroundColor;
            int i10 = f10814g + 117;
            f10816i = i10 % 128;
            if (i10 % 2 == 0) {
                return i9;
            }
            throw null;
        }
        int i11 = bl().f9359g.captureScreenTextBackgroundColor;
        throw null;
    }

    public static int aD() {
        int i6 = f10816i + 3;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return bl().f9359g.reviewScreenTextBackgroundBorderColor;
        }
        int i9 = 98 / 0;
        return bl().f9359g.reviewScreenTextBackgroundBorderColor;
    }

    public static int aE() {
        f10814g = (f10816i + 75) % 128;
        int i6 = bl().f9360h.scrollIndicatorForegroundHighlightColor;
        int i9 = f10816i + 65;
        f10814g = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 7 / 0;
        }
        return i6;
    }

    public static int aF() {
        int i6;
        int i9 = f10816i + 53;
        f10814g = i9 % 128;
        if (i9 % 2 == 0) {
            i6 = bl().f9360h.scrollIndicatorForegroundNormalColor;
            int i10 = 33 / 0;
        } else {
            i6 = bl().f9360h.scrollIndicatorForegroundNormalColor;
        }
        f10814g = (f10816i + 99) % 128;
        return i6;
    }

    public static int aG() {
        f10816i = (f10814g + 41) % 128;
        int i6 = bl().f9359g.reviewScreenTextBackgroundColor;
        f10814g = (f10816i + 13) % 128;
        return i6;
    }

    public static int aH() {
        int i6;
        int i9 = f10814g + 25;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            i6 = b(bl().f9358f.brandingImage, FaceTecSDK.f9398a.f9358f.brandingImage);
            int i10 = 81 / 0;
        } else {
            i6 = b(bl().f9358f.brandingImage, FaceTecSDK.f9398a.f9358f.brandingImage);
        }
        int i11 = f10816i + 105;
        f10814g = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 95 / 0;
        }
        return i6;
    }

    public static int aI() {
        f10814g = (f10816i + 95) % 128;
        int i6 = bl().f9359g.captureScreenTextBackgroundBorderColor;
        int i9 = f10814g + 1;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 61 / 0;
        }
        return i6;
    }

    public static int aJ() {
        f10816i = (f10814g + 115) % 128;
        int b9 = b(bl().f9359g.selectionScreenDocumentImage, FaceTecSDK.f9398a.f9359g.selectionScreenDocumentImage);
        f10816i = (f10814g + 93) % 128;
        return b9;
    }

    public static int aK() {
        int i6 = f10814g + 43;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return b(bl().f9359g.activeTorchButtonImage, FaceTecSDK.f9398a.f9359g.activeTorchButtonImage);
        }
        int i9 = 87 / 0;
        return b(bl().f9359g.activeTorchButtonImage, FaceTecSDK.f9398a.f9359g.activeTorchButtonImage);
    }

    public static int aL() {
        f10816i = (f10814g + 3) % 128;
        int b9 = b(bl().f9359g.inactiveTorchButtonImage, FaceTecSDK.f9398a.f9359g.inactiveTorchButtonImage);
        int i6 = f10816i + 35;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return b9;
        }
        throw null;
    }

    public static int aM() {
        int i6 = f10814g + 89;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return d(bl().f9365n.customAnimation, FaceTecSDK.f9398a.f9365n.customAnimation);
        }
        int i9 = 5 / 0;
        return d(bl().f9365n.customAnimation, FaceTecSDK.f9398a.f9365n.customAnimation);
    }

    public static int aN() {
        int i6 = f10816i + 97;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            int b9 = b(bl().f9360h.customScrollIndicatorAnimation, FaceTecSDK.f9398a.f9360h.customScrollIndicatorAnimation);
            int i9 = f10814g + 23;
            f10816i = i9 % 128;
            if (i9 % 2 == 0) {
                return b9;
            }
            throw null;
        }
        b(bl().f9360h.customScrollIndicatorAnimation, FaceTecSDK.f9398a.f9360h.customScrollIndicatorAnimation);
        throw null;
    }

    public static int aO() {
        int d9 = ox.e.d();
        int d10 = hl.d();
        return ((Integer) c(fa.AnonymousClass11.e(), -1476736468, d9, 1476736476, new Object[0], qj.a.e(), d10)).intValue();
    }

    public static int aP() {
        f10816i = (f10814g + 69) % 128;
        int b9 = b(bl().f9362k.customImage, FaceTecSDK.f9398a.f9362k.customImage);
        f10814g = (f10816i + 29) % 128;
        return b9;
    }

    public static int aQ() {
        f10816i = (f10814g + 5) % 128;
        int d9 = d(bl().f9365n.customAnimationImage, FaceTecSDK.f9398a.f9365n.customAnimationImage);
        f10816i = (f10814g + 97) % 128;
        return d9;
    }

    public static int[] aR() {
        f10814g = (f10816i + 109) % 128;
        int[] iArr = bl().j.retryScreenSlideshowImages;
        if (iArr.length != 0) {
            return iArr;
        }
        int i6 = f10814g + 73;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return FaceTecSDK.f9398a.j.retryScreenSlideshowImages;
        }
        int[] iArr2 = FaceTecSDK.f9398a.j.retryScreenSlideshowImages;
        throw null;
    }

    public static int aS() {
        int i6 = f10816i + 87;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            int b9 = b(bl().f9361i.resultAnimationSuccessBackgroundImage, FaceTecSDK.f9398a.f9361i.resultAnimationSuccessBackgroundImage);
            f10816i = (f10814g + 65) % 128;
            return b9;
        }
        b(bl().f9361i.resultAnimationSuccessBackgroundImage, FaceTecSDK.f9398a.f9361i.resultAnimationSuccessBackgroundImage);
        throw null;
    }

    public static int aT() {
        int d9 = gd.AnonymousClass9.d();
        int d10 = gd.AnonymousClass8.d();
        return ((Integer) c(hq.c(), 1784347203, d9, -1784347167, new Object[0], hq.c(), d10)).intValue();
    }

    public static int aU() {
        int e9 = qj.a.e();
        int d9 = gd.AnonymousClass8.d();
        return ((Integer) c(hl.d(), -643129085, e9, 643129127, new Object[0], eh.f(), d9)).intValue();
    }

    public static int aV() {
        f10814g = (f10816i + 77) % 128;
        int b9 = b(FaceTecSDK.f9398a.j.cameraPermissionsScreenImage, R.drawable.facetec_camera);
        int i6 = f10814g + 1;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return b9;
        }
        throw null;
    }

    public static int aW() {
        int i6 = f10816i + 11;
        f10814g = i6 % 128;
        if (i6 % 2 == 0) {
            return 12859;
        }
        return 255;
    }

    public static int aX() {
        f10814g = (f10816i + 69) % 128;
        int b9 = b(bl().f9359g.idFeedbackScreenFlipIDBackImage, R.drawable.facetec_internal_id_card_back);
        f10816i = (f10814g + 49) % 128;
        return b9;
    }

    public static int aY() {
        int i6 = f10814g + 17;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return b(bl().f9359g.idFeedbackScreenFlipIDFrontImage, R.drawable.facetec_internal_id_card_front);
        }
        b(bl().f9359g.idFeedbackScreenFlipIDFrontImage, R.drawable.facetec_internal_id_card_front);
        throw null;
    }

    public static int aZ() {
        int i6 = f10814g + 125;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = bl().f9359g.idFeedbackScreenFlipIDToBackAnimation;
            f10814g = (f10816i + 73) % 128;
            return i9;
        }
        int i10 = bl().f9359g.idFeedbackScreenFlipIDToBackAnimation;
        throw null;
    }

    public static int aa() {
        int e9 = fa.AnonymousClass11.e();
        int e10 = fa.AnonymousClass11.e();
        return ((Integer) c(fa.AnonymousClass11.e(), 550563233, e9, -550563202, new Object[0], hk.d(), e10)).intValue();
    }

    public static int ab() {
        int i6 = f10814g + 41;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = bl().j.buttonBackgroundDisabledColor;
            f10814g = (f10816i + 103) % 128;
            return i9;
        }
        int i10 = bl().j.buttonBackgroundDisabledColor;
        throw null;
    }

    public static int ac() {
        int i6 = f10816i + 117;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = bl().j.buttonBackgroundNormalColor;
            f10816i = (f10814g + 111) % 128;
            return i9;
        }
        int i10 = bl().j.buttonBackgroundNormalColor;
        throw null;
    }

    public static int ad() {
        f10814g = (f10816i + 77) % 128;
        int i6 = bl().f9359g.buttonTextNormalColor;
        int i9 = f10816i + 87;
        f10814g = i9 % 128;
        if (i9 % 2 != 0) {
            return i6;
        }
        throw null;
    }

    public static int ae() {
        int d9 = hl.d();
        int a3 = rg.a();
        return ((Integer) c(gd.AnonymousClass9.d(), 799622447, d9, -799622429, new Object[0], gd.AnonymousClass9.d(), a3)).intValue();
    }

    public static int af() {
        f10816i = (f10814g + 91) % 128;
        int i6 = bl().f9359g.buttonBackgroundNormalColor;
        f10814g = (f10816i + 33) % 128;
        return i6;
    }

    public static int ag() {
        int d9 = gd.AnonymousClass9.d();
        int d10 = gd.AnonymousClass8.d();
        return ((Integer) c(ga.a(), 390847419, d9, -390847419, new Object[0], ga.a(), d10)).intValue();
    }

    public static int ah() {
        int d9 = ox.e.d();
        int a3 = rg.a();
        return ((Integer) c(hk.d(), -254265719, d9, 254265753, new Object[0], gd.AnonymousClass8.d(), a3)).intValue();
    }

    public static int ai() {
        f10814g = (f10816i + 55) % 128;
        int i6 = bl().f9359g.buttonBorderColor;
        int i9 = f10816i + 105;
        f10814g = i9 % 128;
        if (i9 % 2 != 0) {
            return i6;
        }
        throw null;
    }

    public static int aj() {
        int i6;
        int i9 = f10814g + 69;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            i6 = bl().f9360h.buttonTextNormalColor;
            int i10 = 29 / 0;
        } else {
            i6 = bl().f9360h.buttonTextNormalColor;
        }
        f10816i = (f10814g + 3) % 128;
        return i6;
    }

    public static int ak() {
        int i6 = f10816i + 57;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return bl().f9359g.buttonBackgroundDisabledColor;
        }
        int i9 = bl().f9359g.buttonBackgroundDisabledColor;
        throw null;
    }

    public static int al() {
        int i6 = f10814g + 117;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return bl().f9360h.buttonTextHighlightColor;
        }
        int i9 = bl().f9360h.buttonTextHighlightColor;
        throw null;
    }

    public static int am() {
        int d9 = ox.e.d();
        int d10 = hl.d();
        return ((Integer) c(fu.e.c(), 1309003535, d9, -1309003524, new Object[0], ga.a(), d10)).intValue();
    }

    public static int an() {
        int i6 = f10816i + 61;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return bl().f9360h.buttonBackgroundHighlightColor;
        }
        int i9 = bl().f9360h.buttonBackgroundHighlightColor;
        throw null;
    }

    public static int ao() {
        f10814g = (f10816i + 107) % 128;
        int i6 = bl().f9360h.buttonBackgroundDisabledColor;
        f10816i = (f10814g + 81) % 128;
        return i6;
    }

    public static int ap() {
        int i6 = f10816i + 13;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return bl().f9360h.buttonTextDisabledColor;
        }
        int i9 = bl().f9360h.buttonTextDisabledColor;
        throw null;
    }

    public static int aq() {
        f10814g = (f10816i + 61) % 128;
        int i6 = bl().f9360h.buttonBackgroundNormalColor;
        int i9 = f10816i + 15;
        f10814g = i9 % 128;
        if (i9 % 2 != 0) {
            return i6;
        }
        throw null;
    }

    public static int ar() {
        f10816i = (f10814g + 83) % 128;
        int i6 = bl().f9360h.buttonBorderColor;
        int i9 = f10814g + 35;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 61 / 0;
        }
        return i6;
    }

    public static int as() {
        int c9 = hq.c();
        int f9 = eh.f();
        return ((Integer) c(fa.AnonymousClass11.e(), 669514337, c9, -669514304, new Object[0], pl.j(), f9)).intValue();
    }

    public static int at() {
        int d9 = hl.d();
        int a3 = ga.a();
        return ((Integer) c(rg.a(), -1711397322, d9, 1711397337, new Object[0], qn.c(), a3)).intValue();
    }

    public static int au() {
        f10814g = (f10816i + 35) % 128;
        int i6 = bl().f9360h.fieldLabelTextColor;
        f10816i = (f10814g + 55) % 128;
        return i6;
    }

    public static int av() {
        int i6;
        int i9 = f10814g + 69;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            i6 = bl().f9360h.mainHeaderDividerLineColor;
            int i10 = 6 / 0;
        } else {
            i6 = bl().f9360h.mainHeaderDividerLineColor;
        }
        int i11 = f10816i + 51;
        f10814g = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 48 / 0;
        }
        return i6;
    }

    public static int aw() {
        f10814g = (f10816i + 3) % 128;
        int b9 = b(bl().f9360h.inputFieldTextColor, bP());
        int i6 = f10816i + 53;
        f10814g = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = 42 / 0;
        }
        return b9;
    }

    public static int ax() {
        int i6 = f10816i + 99;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = bl().f9360h.inputFieldBackgroundColor;
            f10814g = (f10816i + 49) % 128;
            return i9;
        }
        int i10 = bl().f9360h.inputFieldBackgroundColor;
        throw null;
    }

    public static int ay() {
        int i6 = f10814g + 115;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = bl().f9360h.scrollIndicatorBackgroundHighlightColor;
            int i10 = f10816i + 23;
            f10814g = i10 % 128;
            if (i10 % 2 != 0) {
                return i9;
            }
            throw null;
        }
        int i11 = bl().f9360h.scrollIndicatorBackgroundHighlightColor;
        throw null;
    }

    public static int az() {
        int c9 = qn.c();
        int d9 = ox.e.d();
        return ((Integer) c(fu.e.c(), -2133187066, c9, 2133187088, new Object[0], qj.a.e(), d9)).intValue();
    }

    public static void b() {
        int i6 = f10816i + 33;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            FaceTecCustomization faceTecCustomization = FaceTecSDK.f9398a;
            FaceTecOvalCustomization faceTecOvalCustomization = faceTecCustomization.f9364m;
            if (faceTecOvalCustomization.progressRadialOffset == -1) {
                faceTecOvalCustomization.progressRadialOffset = bq();
            }
            FaceTecSDK.f9398a = faceTecCustomization;
            f10816i = (f10814g + 43) % 128;
            return;
        }
        int i9 = FaceTecSDK.f9398a.f9364m.progressRadialOffset;
        throw null;
    }

    private static int bA() {
        int i6 = f10814g + 125;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return bl().j.readyScreenOvalFillColor;
        }
        int i9 = bl().j.readyScreenOvalFillColor;
        throw null;
    }

    private static int bB() {
        int e9 = fa.AnonymousClass11.e();
        int f9 = eh.f();
        return ((Integer) c(ox.e.d(), -1737357584, e9, 1737357587, new Object[0], fu.e.c(), f9)).intValue();
    }

    private static int bC() {
        int i6 = f10816i + 75;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return bl().j.retryScreenSubtextTextColor;
        }
        int i9 = 68 / 0;
        return bl().j.retryScreenSubtextTextColor;
    }

    private static int bD() {
        f10814g = (f10816i + 15) % 128;
        int i6 = bl().f9366o.borderColor;
        f10816i = (f10814g + 29) % 128;
        return i6;
    }

    private static int bE() {
        int d9 = hl.d();
        int d10 = hl.d();
        return ((Integer) c(hl.d(), -1440329922, d9, 1440329931, new Object[0], hq.c(), d10)).intValue();
    }

    private static int bF() {
        int d9 = gd.AnonymousClass8.d();
        int f9 = eh.f();
        return ((Integer) c(ox.e.d(), 959104418, d9, -959104390, new Object[0], hl.d(), f9)).intValue();
    }

    private static int bG() {
        int i6 = f10816i + 107;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = bl().f9361i.resultAnimationBackgroundColor;
            f10816i = (f10814g + 109) % 128;
            return i9;
        }
        int i10 = bl().f9361i.resultAnimationBackgroundColor;
        throw null;
    }

    private static int bH() {
        int e9 = fa.AnonymousClass11.e();
        int c9 = qn.c();
        return ((Integer) c(rg.a(), -436272688, e9, 436272702, new Object[0], ox.e.d(), c9)).intValue();
    }

    private static int bI() {
        f10814g = (f10816i + 43) % 128;
        int i6 = bl().f9361i.resultAnimationForegroundColor;
        int i9 = f10816i + 55;
        f10814g = i9 % 128;
        if (i9 % 2 != 0) {
            return i6;
        }
        throw null;
    }

    private static int bJ() {
        f10816i = (f10814g + 93) % 128;
        int i6 = bl().f9365n.defaultAnimationForegroundColor;
        f10816i = (f10814g + 17) % 128;
        return i6;
    }

    private static int bK() {
        f10814g = (f10816i + 91) % 128;
        int i6 = bl().f9363l.backgroundColors;
        f10814g = (f10816i + 73) % 128;
        return i6;
    }

    private static int bL() {
        f10814g = (f10816i + 45) % 128;
        int i6 = bl().j.retryScreenImageBorderColor;
        int i9 = f10814g + 67;
        f10816i = i9 % 128;
        if (i9 % 2 == 0) {
            return i6;
        }
        throw null;
    }

    private static int bM() {
        int d9 = gd.AnonymousClass8.d();
        int c9 = qn.c();
        return ((Integer) c(qj.a.e(), -305190009, d9, 305190013, new Object[0], fa.AnonymousClass11.e(), c9)).intValue();
    }

    private static int bN() {
        int i6;
        int i9 = f10814g + 43;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            i6 = bl().f9361i.uploadProgressFillColor;
            int i10 = 60 / 0;
        } else {
            i6 = bl().f9361i.uploadProgressFillColor;
        }
        int i11 = f10816i + 123;
        f10814g = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 47 / 0;
        }
        return i6;
    }

    private static int bO() {
        int d9 = ox.e.d();
        int d10 = gd.AnonymousClass8.d();
        return ((Integer) c(pl.j(), -938969905, d9, 938969942, new Object[0], hq.c(), d10)).intValue();
    }

    private static int bP() {
        int i6 = f10814g + 31;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return bl().f9360h.fieldValueTextColor;
        }
        int i9 = bl().f9360h.fieldValueTextColor;
        throw null;
    }

    private static int bQ() {
        int a3 = rg.a();
        int c9 = qn.c();
        return ((Integer) c(gd.AnonymousClass9.d(), 1740640761, a3, -1740640754, new Object[0], gd.AnonymousClass9.d(), c9)).intValue();
    }

    private static int bR() {
        f10816i = (f10814g + 29) % 128;
        int c9 = c(FaceTecSDK.f9398a.f9359g.selectionScreenBackgroundColors);
        int i6 = f10814g + 3;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return c9;
        }
        throw null;
    }

    private static int bS() {
        int i6 = f10814g + 63;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            int c9 = c(FaceTecSDK.f9398a.f9360h.backgroundColors);
            int i9 = f10814g + 13;
            f10816i = i9 % 128;
            if (i9 % 2 == 0) {
                return c9;
            }
            throw null;
        }
        c(FaceTecSDK.f9398a.f9360h.backgroundColors);
        throw null;
    }

    private static int bT() {
        int i6 = f10816i + 65;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return bl().f9359g.selectionScreenForegroundColor;
        }
        int i9 = 91 / 0;
        return bl().f9359g.selectionScreenForegroundColor;
    }

    private static int bU() {
        int i6;
        int i9 = f10816i + 79;
        f10814g = i9 % 128;
        if (i9 % 2 == 0) {
            i6 = bl().f9359g.captureFrameStrokeColor;
            int i10 = 9 / 0;
        } else {
            i6 = bl().f9359g.captureFrameStrokeColor;
        }
        f10814g = (f10816i + 97) % 128;
        return i6;
    }

    private static int bV() {
        int d9 = gd.AnonymousClass9.d();
        int d10 = gd.AnonymousClass8.d();
        return ((Integer) c(rg.a(), 2014309739, d9, -2014309709, new Object[0], fu.e.c(), d10)).intValue();
    }

    private static int bW() {
        int i6;
        int i9 = f10814g + 103;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            i6 = c(FaceTecSDK.f9398a.f9359g.captureScreenBackgroundColor);
            int i10 = 67 / 0;
        } else {
            i6 = c(FaceTecSDK.f9398a.f9359g.captureScreenBackgroundColor);
        }
        int i11 = f10816i + 111;
        f10814g = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 26 / 0;
        }
        return i6;
    }

    private static void bX() {
        String d9 = d(false);
        String c9 = c(false);
        String b9 = b(false);
        if (d9 != null && d9.length() > 40) {
            f10816i = (f10814g + 11) % 128;
            int d10 = gd.AnonymousClass9.d();
            c(rg.a(), -151103184, d10, 151103190, new Object[]{"Retry Screen Instruction Message 1"}, eh.f(), hk.d());
            f10816i = (f10814g + 85) % 128;
        }
        if (c9 != null && c9.length() > 40) {
            int i6 = f10814g + 65;
            f10816i = i6 % 128;
            if (i6 % 2 == 0) {
                int d11 = gd.AnonymousClass9.d();
                c(rg.a(), -151103184, d11, 151103190, new Object[]{"Retry Screen Instruction Message 2"}, eh.f(), hk.d());
            } else {
                Object[] objArr = {"Retry Screen Instruction Message 2"};
                c(rg.a(), -151103184, gd.AnonymousClass9.d(), 151103190, objArr, eh.f(), hk.d());
                throw null;
            }
        }
        if (b9 != null && b9.length() > 40) {
            int d12 = gd.AnonymousClass9.d();
            c(rg.a(), -151103184, d12, 151103190, new Object[]{"Retry Screen Instruction Message 3"}, eh.f(), hk.d());
        }
    }

    private static int bY() {
        f10814g = (f10816i + 55) % 128;
        int i6 = bl().f9359g.captureScreenForegroundColor;
        int i9 = f10814g + 53;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 95 / 0;
        }
        return i6;
    }

    private static void bZ(String str, int i6, Object[] objArr) {
        Object obj;
        CharSequence charSequence;
        int i9 = 1;
        if (str != null) {
            obj = str.toCharArray();
        } else {
            obj = str;
        }
        char[] cArr = (char[]) obj;
        hi hiVar = new hi();
        char[] cArr2 = new char[cArr.length];
        hiVar.f11810a = 0;
        char[] cArr3 = new char[2];
        while (true) {
            int i10 = hiVar.f11810a;
            if (i10 < cArr.length) {
                cArr3[0] = cArr[i10];
                cArr3[i9] = cArr[i10 + i9];
                int i11 = 58224;
                int i12 = 0;
                while (i12 < 16) {
                    char c9 = cArr3[i9];
                    char c10 = cArr3[0];
                    CharSequence charSequence2 = "";
                    int i13 = (c10 + i11) ^ ((c10 << 4) + ((char) ((int) (((long) j) ^ -3091661611424409753L))));
                    int i14 = c10 >>> 5;
                    try {
                        Object[] objArr2 = new Object[4];
                        objArr2[3] = Integer.valueOf(f10813f);
                        objArr2[2] = Integer.valueOf(i14);
                        objArr2[i9] = Integer.valueOf(i13);
                        objArr2[0] = Integer.valueOf(c9);
                        Object c11 = jf.c(1517008257);
                        if (c11 == null) {
                            int i15 = 24 - (ExpandableListView.getPackedPositionForGroup(0) > 0 ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0 ? 0 : -1));
                            charSequence = charSequence2;
                            int indexOf = 95 - TextUtils.indexOf(charSequence, '0');
                            Class[] clsArr = new Class[4];
                            Class cls = Integer.TYPE;
                            clsArr[0] = cls;
                            clsArr[i9] = cls;
                            clsArr[2] = cls;
                            clsArr[3] = cls;
                            c11 = jf.c(i15, (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 637), indexOf, -1963920977, false, "x", clsArr);
                        } else {
                            charSequence = charSequence2;
                        }
                        char charValue = ((Character) ((Method) c11).invoke((Object) null, objArr2)).charValue();
                        cArr3[i9] = charValue;
                        char c12 = cArr3[0];
                        char[] cArr4 = cArr;
                        int i16 = (charValue + i11) ^ ((charValue << 4) + ((char) ((int) (((long) f10812e) ^ -3091661611424409753L))));
                        int i17 = charValue >>> 5;
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(f10809b);
                        objArr3[2] = Integer.valueOf(i17);
                        objArr3[1] = Integer.valueOf(i16);
                        objArr3[0] = Integer.valueOf(c12);
                        Object c13 = jf.c(1517008257);
                        if (c13 == null) {
                            int bitsPerPixel = 95 - ImageFormat.getBitsPerPixel(0);
                            Class cls2 = Integer.TYPE;
                            c13 = jf.c(TextUtils.indexOf(charSequence, '0') + 25, (char) (TextUtils.getCapsMode(charSequence, 0, 0) + 636), bitsPerPixel, -1963920977, false, "x", new Class[]{cls2, cls2, cls2, cls2});
                        }
                        cArr3[0] = ((Character) ((Method) c13).invoke((Object) null, objArr3)).charValue();
                        i11 -= 40503;
                        i12++;
                        $11 = ($10 + 65) % 128;
                        cArr = cArr4;
                        i9 = 1;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th;
                    }
                }
                char[] cArr5 = cArr;
                int i18 = hiVar.f11810a;
                cArr2[i18] = cArr3[0];
                cArr2[i18 + 1] = cArr3[1];
                Object[] objArr4 = new Object[2];
                objArr4[1] = hiVar;
                objArr4[0] = hiVar;
                Object c14 = jf.c(-1573561634);
                if (c14 == null) {
                    byte b9 = (byte) -1;
                    byte b10 = (byte) (b9 + 1);
                    String $$c = $$c(b9, b10, (byte) b10);
                    Class<Object> cls3 = Object.class;
                    c14 = jf.c(AndroidCharacter.getMirror('0') - 24, (char) (11927 - (ViewConfiguration.getPressedStateDuration() >> 16)), TextUtils.indexOf("", "", 0, 0) + 1971, 1924013808, false, $$c, new Class[]{cls3, cls3});
                }
                ((Method) c14).invoke((Object) null, objArr4);
                $10 = ($11 + 125) % 128;
                cArr = cArr5;
                i9 = 1;
            } else {
                objArr[0] = new String(cArr2, 0, i6);
                return;
            }
        }
    }

    public static int ba() {
        int i6 = f10816i + 65;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            int b9 = b(bl().f9359g.additionalReviewScreenImage, R.drawable.facetec_review);
            f10816i = (f10814g + 45) % 128;
            return b9;
        }
        b(bl().f9359g.additionalReviewScreenImage, R.drawable.facetec_review);
        throw null;
    }

    public static int bb() {
        f10814g = (f10816i + 3) % 128;
        int i6 = bl().f9359g.additionalReviewScreenAnimation;
        f10814g = (f10816i + 19) % 128;
        return i6;
    }

    public static int bc() {
        int c9 = fu.e.c();
        int a3 = rg.a();
        return ((Integer) c(gd.AnonymousClass9.d(), -631119403, c9, 631119441, new Object[0], gd.AnonymousClass8.d(), a3)).intValue();
    }

    public static int bd() {
        int f9 = eh.f();
        int c9 = fu.e.c();
        return ((Integer) c(hq.c(), 2004500, f9, -2004481, new Object[0], pl.j(), c9)).intValue();
    }

    public static int be() {
        int i6 = f10816i + 123;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return bl().f9359g.customNFCCardScanningAnimation;
        }
        int i9 = 77 / 0;
        return bl().f9359g.customNFCCardScanningAnimation;
    }

    public static int bf() {
        int i6 = f10814g + 65;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return bl().f9359g.customNFCScanningAnimation;
        }
        int i9 = bl().f9359g.customNFCScanningAnimation;
        throw null;
    }

    public static int bg() {
        f10816i = (f10814g + 75) % 128;
        int i6 = bl().f9361i.customResultAnimationUnsuccess;
        int i9 = f10816i + 57;
        f10814g = i9 % 128;
        if (i9 % 2 == 0) {
            int i10 = 77 / 0;
        }
        return i6;
    }

    public static float bh() {
        f10816i = (f10814g + 9) % 128;
        float min = Math.min(Math.max(FaceTecSDK.f9398a.f9361i.animationRelativeScale, 0.5f), 2.0f);
        int i6 = f10816i + 119;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return min;
        }
        throw null;
    }

    public static int bi() {
        f10814g = (f10816i + 13) % 128;
        int i6 = bl().f9361i.customActivityIndicatorAnimation;
        f10816i = (f10814g + 95) % 128;
        return i6;
    }

    public static int bj() {
        f10814g = (f10816i + 29) % 128;
        int i6 = bl().f9359g.customNFCSkipOrErrorAnimation;
        f10814g = (f10816i + 21) % 128;
        return i6;
    }

    public static int bk() {
        int a3 = rg.a();
        int d9 = ox.e.d();
        return ((Integer) c(ox.e.d(), 734205496, a3, -734205494, new Object[0], pl.j(), d9)).intValue();
    }

    private static FaceTecCustomization bl() {
        int i6 = f10814g + 77;
        f10816i = i6 % 128;
        if (i6 % 2 != 0) {
            FaceTecSDK.e();
            throw null;
        } else if (FaceTecSDK.e()) {
            return FaceTecSDK.f9402e;
        } else {
            if (!FaceTecSDK.b()) {
                return FaceTecSDK.f9398a;
            }
            f10816i = (f10814g + 79) % 128;
            FaceTecCustomization faceTecCustomization = FaceTecSDK.f9400c;
            int i9 = f10814g + 59;
            f10816i = i9 % 128;
            if (i9 % 2 == 0) {
                return faceTecCustomization;
            }
            throw null;
        }
    }

    public static void bm() {
        f10812e = 34341;
        f10809b = 21102;
        j = 10886;
        f10813f = 14589;
    }

    /* access modifiers changed from: private */
    public static float bn() {
        f10814g = (f10816i + 109) % 128;
        al j5 = ah.j();
        if (j5 == null) {
            f10814g = (f10816i + 15) % 128;
            return 1.7777778f;
        }
        float f9 = ((float) j5.f9706b) / ((float) j5.f9707c);
        int i6 = f10814g + 89;
        f10816i = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 63 / 0;
        }
        return f9;
    }

    public static void bo() {
        f10816i = (f10814g + 105) % 128;
        j(false);
        g(false);
        f(false);
        h(false);
        bX();
        ca();
        f10814g = (f10816i + 115) % 128;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002a, code lost:
        if (com.facetec.sdk.FaceTecSDK.f9398a.f9362k.f9347c != com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) goto L_0x0037;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0035, code lost:
        if (com.facetec.sdk.FaceTecSDK.f9398a.f9362k.f9347c != com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) goto L_0x0037;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean bp() {
        /*
            int r0 = f10814g
            int r0 = r0 + 113
            int r0 = r0 % 128
            f10816i = r0
            com.facetec.sdk.FaceTecCustomization r0 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecCancelButtonCustomization r0 = r0.f9362k
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r0 = r0.f9347c
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r1 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.DISABLED
            r2 = 0
            if (r0 == r1) goto L_0x0046
            int r0 = f10814g
            int r0 = r0 + 35
            int r1 = r0 % 128
            f10816i = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x002d
            com.facetec.sdk.FaceTecCustomization r0 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecCancelButtonCustomization r0 = r0.f9362k
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r0 = r0.f9347c
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r1 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM
            r3 = 66
            int r3 = r3 / r2
            if (r0 == r1) goto L_0x0046
            goto L_0x0037
        L_0x002d:
            com.facetec.sdk.FaceTecCustomization r0 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecCancelButtonCustomization r0 = r0.f9362k
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r0 = r0.f9347c
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r1 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM
            if (r0 == r1) goto L_0x0046
        L_0x0037:
            int r0 = f10814g
            int r0 = r0 + 113
            int r1 = r0 % 128
            f10816i = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0044
            return r2
        L_0x0044:
            r0 = 1
            return r0
        L_0x0046:
            int r0 = f10814g
            int r0 = r0 + 35
            int r1 = r0 % 128
            f10816i = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0053
            return r2
        L_0x0053:
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.di.bp():boolean");
    }

    private static int bq() {
        f10814g = (f10816i + 121) % 128;
        int z9 = z() + A();
        int i6 = f10814g + 17;
        f10816i = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 84 / 0;
        }
        return z9;
    }

    private static int br() {
        f10814g = (f10816i + 23) % 128;
        int c9 = c(FaceTecSDK.f9398a.f9359g.additionalReviewScreenBackgroundColors);
        int i6 = f10816i + 13;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return c9;
        }
        throw null;
    }

    private static int bs() {
        f10816i = (f10814g + 103) % 128;
        int a3 = a(FaceTecSDK.f9398a.f9363l.cornerRadius, 3);
        int i6 = f10816i + HttpStatus.HTTP_SWITCHING_PROTOCOLS;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return a3;
        }
        throw null;
    }

    /* access modifiers changed from: private */
    public static float bt() {
        f10814g = (f10816i + 25) % 128;
        float d9 = (((float) dm.e().width) / ba.d(340)) * (c() / 1.7777778f);
        int i6 = f10814g + 29;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return d9;
        }
        throw null;
    }

    /* access modifiers changed from: private */
    public static float bu() {
        int d9 = gd.AnonymousClass9.d();
        int c9 = hq.c();
        return ((Float) c(hk.d(), 1897224767, d9, -1897224747, new Object[0], fu.e.c(), c9)).floatValue();
    }

    private static int bv() {
        int i6 = f10816i + 103;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return bl().j.retryScreenHeaderTextColor;
        }
        int i9 = bl().j.retryScreenHeaderTextColor;
        throw null;
    }

    private static int bw() {
        f10814g = (f10816i + 77) % 128;
        int c9 = c(FaceTecSDK.f9398a.f9361i.backgroundColors);
        int i6 = f10816i + 87;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return c9;
        }
        throw null;
    }

    private static int bx() {
        f10816i = (f10814g + 11) % 128;
        int i6 = bl().j.readyScreenSubtextTextColor;
        int i9 = f10814g + 3;
        f10816i = i9 % 128;
        if (i9 % 2 == 0) {
            return i6;
        }
        throw null;
    }

    private static int by() {
        int i6 = f10816i + 57;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = bl().j.foregroundColor;
            int i10 = f10814g + 89;
            f10816i = i10 % 128;
            if (i10 % 2 == 0) {
                return i9;
            }
            throw null;
        }
        int i11 = bl().j.foregroundColor;
        throw null;
    }

    private static int bz() {
        int i6;
        int i9 = f10814g + 95;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            i6 = bl().j.readyScreenHeaderTextColor;
            int i10 = 34 / 0;
        } else {
            i6 = bl().j.readyScreenHeaderTextColor;
        }
        int i11 = f10814g + 11;
        f10816i = i11 % 128;
        if (i11 % 2 == 0) {
            return i6;
        }
        throw null;
    }

    public static synchronized float c() {
        float floatValue;
        synchronized (di.class) {
            int i6 = f10814g + 21;
            f10816i = i6 % 128;
            if (i6 % 2 == 0) {
                floatValue = f10808a.e(new C0488l0(2)).floatValue();
            } else {
                f10808a.e(new C0488l0(2)).floatValue();
                throw null;
            }
        }
        return floatValue;
    }

    private static void ca() {
        String a3 = a(false);
        String e9 = e(false);
        if (a3 != null && a3.length() > 21) {
            int d9 = gd.AnonymousClass9.d();
            c(rg.a(), -151103184, d9, 151103190, new Object[]{"Retry Screen Your Image Label"}, eh.f(), hk.d());
            f10816i = (f10814g + 45) % 128;
        }
        if (e9 != null && e9.length() > 21) {
            int i6 = f10814g + 31;
            f10816i = i6 % 128;
            if (i6 % 2 == 0) {
                int d10 = gd.AnonymousClass9.d();
                c(rg.a(), -151103184, d10, 151103190, new Object[]{"Retry Screen Ideal Image Label"}, eh.f(), hk.d());
                return;
            }
            int d11 = gd.AnonymousClass9.d();
            c(rg.a(), -151103184, d11, 151103190, new Object[]{"Retry Screen Ideal Image Label"}, eh.f(), hk.d());
            throw null;
        }
    }

    private static boolean cc() {
        if (new FaceTecIDScanCustomization().idFeedbackScreenForegroundColor == FaceTecSDK.f9398a.f9359g.idFeedbackScreenForegroundColor) {
            f10814g = (f10816i + 23) % 128;
            return true;
        }
        f10814g = (f10816i + 75) % 128;
        return false;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        int i6 = f10814g + 23;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = bl().f9364m.strokeColor;
            f10816i = (f10814g + 1) % 128;
            return Integer.valueOf(i9);
        }
        int i10 = bl().f9364m.strokeColor;
        throw null;
    }

    public static synchronized float e() {
        float f9;
        synchronized (di.class) {
            try {
                int i6 = f10816i + 103;
                f10814g = i6 % 128;
                if (i6 % 2 == 0) {
                    f9 = f10811d.e(new C0488l0(1)).floatValue();
                    int i9 = 96 / 0;
                } else {
                    f9 = f10811d.e(new C0488l0(1)).floatValue();
                }
                f10814g = (f10816i + 121) % 128;
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return f9;
    }

    public static int f() {
        int i6 = f10816i + 7;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return -1;
        }
        int i9 = 72 / 0;
        return -1;
    }

    private static /* synthetic */ Object g(Object[] objArr) {
        f10816i = (f10814g + 61) % 128;
        int i6 = bl().f9365n.defaultAnimationBackgroundColor;
        int i9 = f10816i + 51;
        f10814g = i9 % 128;
        if (i9 % 2 != 0) {
            return Integer.valueOf(i6);
        }
        throw null;
    }

    public static FaceTecSize h() {
        FaceTecSize faceTecSize = new FaceTecSize(Math.round(ba.a(dm.e().width) - (a() * 20.0f)), Math.round(a() * 60.0f));
        int i6 = f10814g + 109;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return faceTecSize;
        }
        throw null;
    }

    public static int i() {
        int i6 = f10816i + 15;
        f10814g = i6 % 128;
        int min = (int) (i6 % 2 == 0 ? Math.min(Math.max(FaceTecSDK.f9398a.f9361i.resultAnimationDisplayTime, 1.5d), 3.0d) % 1000.0d : Math.min(Math.max(FaceTecSDK.f9398a.f9361i.resultAnimationDisplayTime, 1.5d), 3.0d) * 1000.0d);
        int i9 = f10814g + 123;
        f10816i = i9 % 128;
        if (i9 % 2 == 0) {
            return min;
        }
        throw null;
    }

    public static void init$0() {
        $$a = new byte[]{39, 35, 28, 80};
        $$b = 232;
    }

    public static int j() {
        int i6;
        f10814g = (f10816i + 59) % 128;
        float a3 = a() * e();
        if (dg.b(R.string.FaceTec_idscan_type_selection_header).length() > 36) {
            f10814g = (f10816i + 95) % 128;
            i6 = -4;
        } else {
            i6 = 0;
        }
        return Math.round(((float) (i6 + 28)) * a3);
    }

    public static int k() {
        int i6 = f10816i + 79;
        f10814g = i6 % 128;
        int i9 = i6 % 2;
        int min = (int) (Math.min(Math.max(FaceTecSDK.f9398a.f9359g.idFeedbackScreenAnimationDisplayTime, 1.5d), 3.0d) * 1000.0d);
        int i10 = f10814g + 53;
        f10816i = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 81 / 0;
        }
        return min;
    }

    public static int l() {
        int i6 = f10816i + 13;
        f10814g = i6 % 128;
        int min = (int) (i6 % 2 == 0 ? Math.min(Math.max(FaceTecSDK.f9398a.f9359g.additionalReviewScreenAnimationDisplayTime, 1.5d), 3.0d) + 1000.0d : Math.min(Math.max(FaceTecSDK.f9398a.f9359g.additionalReviewScreenAnimationDisplayTime, 1.5d), 3.0d) * 1000.0d);
        f10814g = (f10816i + 49) % 128;
        return min;
    }

    public static int m() {
        int i6 = f10814g + 7;
        f10816i = i6 % 128;
        int i9 = i6 % 2;
        int a3 = a(FaceTecSDK.f9398a.j.retryScreenImageBorderWidth, 1);
        f10816i = (f10814g + 67) % 128;
        return a3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0031, code lost:
        if (((double) c()) < 1.4d) goto L_0x004f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x004d, code lost:
        if (((double) c()) < 1.4d) goto L_0x004f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ java.lang.Object n(java.lang.Object[] r11) {
        /*
            int r11 = f10816i
            int r11 = r11 + 121
            int r0 = r11 % 128
            f10814g = r0
            int r11 = r11 % 2
            r0 = 4608983858650965606(0x3ff6666666666666, double:1.4)
            r2 = 1063339950(0x3f6147ae, float:0.88)
            r3 = 0
            if (r11 != 0) goto L_0x0034
            android.util.DisplayMetrics r11 = com.facetec.sdk.dm.b()
            com.facetec.sdk.FaceTecSize r4 = com.facetec.sdk.dm.e()
            int r4 = r4.width
            float r4 = (float) r4
            com.facetec.sdk.FaceTecSize r5 = com.facetec.sdk.dm.e()
            int r5 = r5.height
            float r5 = (float) r5
            float r6 = c()
            double r6 = (double) r6
            int r8 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r0 = 39
            int r0 = r0 / r3
            if (r8 >= 0) goto L_0x0052
            goto L_0x004f
        L_0x0034:
            android.util.DisplayMetrics r11 = com.facetec.sdk.dm.b()
            com.facetec.sdk.FaceTecSize r4 = com.facetec.sdk.dm.e()
            int r4 = r4.width
            float r4 = (float) r4
            com.facetec.sdk.FaceTecSize r5 = com.facetec.sdk.dm.e()
            int r5 = r5.height
            float r5 = (float) r5
            float r6 = c()
            double r6 = (double) r6
            int r8 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r8 >= 0) goto L_0x0052
        L_0x004f:
            r2 = 1064346583(0x3f70a3d7, float:0.94)
        L_0x0052:
            float r0 = r4 * r2
            float r1 = r11.density
            r6 = 1135214592(0x43aa0000, float:340.0)
            float r1 = r1 * r6
            int r6 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r6 <= 0) goto L_0x0061
            float r2 = r1 / r4
            r0 = r1
        L_0x0061:
            android.content.res.Resources r1 = com.facetec.sdk.dm.a()
            int r6 = android.view.View.MeasureSpec.getMode(r3)
            int r6 = r6 + 7
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]
            java.lang.String r9 = "䘄䱷폗ᯚ冟硾䑋"
            bZ(r9, r6, r8)
            r6 = r8[r3]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r6 = r6.intern()
            java.lang.String r8 = "status_bar_height"
            java.lang.String r10 = "dimen"
            int r1 = r1.getIdentifier(r8, r10, r6)
            if (r1 <= 0) goto L_0x008e
            android.content.res.Resources r6 = android.content.res.Resources.getSystem()
            int r1 = r6.getDimensionPixelSize(r1)
            goto L_0x008f
        L_0x008e:
            r1 = 0
        L_0x008f:
            android.content.res.Resources r6 = com.facetec.sdk.dm.a()
            int r8 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r8 = (byte) r8
            int r8 = 6 - r8
            java.lang.Object[] r7 = new java.lang.Object[r7]
            bZ(r9, r8, r7)
            r7 = r7[r3]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r7 = r7.intern()
            java.lang.String r8 = "navigation_bar_height"
            int r6 = r6.getIdentifier(r8, r10, r7)
            if (r6 <= 0) goto L_0x00bf
            android.content.res.Resources r3 = com.facetec.sdk.dm.a()
            int r3 = r3.getDimensionPixelSize(r6)
            int r6 = f10816i
            int r6 = r6 + 63
            int r6 = r6 % 128
            f10814g = r6
        L_0x00bf:
            float r6 = c()
            float r6 = r6 * r0
            float r11 = r11.density
            r0 = 1092616192(0x41200000, float:10.0)
            float r11 = r11 * r0
            r7 = 1077936128(0x40400000, float:3.0)
            float r11 = r11 * r7
            float r5 = r5 - r11
            float r5 = r5 - r0
            float r11 = (float) r3
            float r5 = r5 - r11
            float r11 = (float) r1
            float r5 = r5 - r11
            int r11 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
            if (r11 <= 0) goto L_0x00e1
            float r11 = c()
            float r11 = r11 * r4
            float r2 = r5 / r11
        L_0x00e1:
            java.lang.Float r11 = java.lang.Float.valueOf(r2)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.di.n(java.lang.Object[]):java.lang.Object");
    }

    public static int o() {
        int i6;
        int i9 = f10814g + 59;
        f10816i = i9 % 128;
        int i10 = 2;
        if (i9 % 2 != 0) {
            i6 = FaceTecSDK.f9398a.f9366o.borderWidth;
            i10 = 4;
        } else {
            i6 = FaceTecSDK.f9398a.f9366o.borderWidth;
        }
        return a(i6, i10);
    }

    public static int p() {
        int i6;
        int i9;
        int i10 = f10816i + 107;
        f10814g = i10 % 128;
        if (i10 % 2 == 0) {
            i6 = FaceTecSDK.f9398a.f9360h.buttonBorderWidth;
            i9 = 1;
        } else {
            i6 = FaceTecSDK.f9398a.f9360h.buttonBorderWidth;
            i9 = 0;
        }
        return a(i6, i9);
    }

    public static int q() {
        int i6 = f10816i + HttpStatus.HTTP_SWITCHING_PROTOCOLS;
        f10814g = i6 % 128;
        int i9 = i6 % 2;
        return a(FaceTecSDK.f9398a.f9359g.buttonBorderWidth, 0);
    }

    private static /* synthetic */ Object r(Object[] objArr) {
        int i6;
        Context context = objArr[0];
        int i9 = f10814g + 41;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            i6 = dm.e(context, bG());
            int i10 = 25 / 0;
        } else {
            i6 = dm.e(context, bG());
        }
        return Integer.valueOf(i6);
    }

    public static int s() {
        f10814g = (f10816i + 5) % 128;
        int a3 = a(FaceTecSDK.f9398a.j.buttonBorderWidth, 0);
        int i6 = f10816i + 27;
        f10814g = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = 80 / 0;
        }
        return a3;
    }

    public static int t() {
        int i6;
        int i9;
        int i10 = f10814g + 97;
        f10816i = i10 % 128;
        if (i10 % 2 != 0) {
            i6 = FaceTecSDK.f9398a.f9360h.inputFieldBorderWidth;
            i9 = 0;
        } else {
            i6 = FaceTecSDK.f9398a.f9360h.inputFieldBorderWidth;
            i9 = 1;
        }
        int a3 = a(i6, i9);
        f10816i = (f10814g + 61) % 128;
        return a3;
    }

    /* JADX WARNING: type inference failed for: r6v12, types: [android.graphics.drawable.Drawable] */
    /* JADX WARNING: type inference failed for: r6v13, types: [android.graphics.drawable.Drawable] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static /* synthetic */ java.lang.Object u(java.lang.Object[] r6) {
        /*
            r0 = 0
            r6 = r6[r0]
            android.content.Context r6 = (android.content.Context) r6
            android.graphics.drawable.GradientDrawable r1 = new android.graphics.drawable.GradientDrawable
            r1.<init>()
            int r2 = bK()
            int[] r3 = com.facetec.sdk.di.AnonymousClass4.f10819c
            com.facetec.sdk.dm$b r4 = com.facetec.sdk.dm.a((android.content.Context) r6, (int) r2)
            int r4 = r4.ordinal()
            r3 = r3[r4]
            r4 = 1
            r5 = 2
            if (r3 == r4) goto L_0x0025
            if (r3 == r5) goto L_0x0021
            goto L_0x0052
        L_0x0021:
            r1.setColor(r2)
            goto L_0x0052
        L_0x0025:
            android.graphics.drawable.Drawable r3 = K.e.e(r6, r2)
            boolean r3 = r3 instanceof android.graphics.drawable.GradientDrawable
            if (r3 == 0) goto L_0x004b
            int r1 = f10816i
            int r1 = r1 + 29
            int r3 = r1 % 128
            f10814g = r3
            int r1 = r1 % r5
            if (r1 != 0) goto L_0x0043
            android.graphics.drawable.Drawable r6 = K.e.e(r6, r2)
            r1 = r6
            android.graphics.drawable.GradientDrawable r1 = (android.graphics.drawable.GradientDrawable) r1
            r6 = 88
            int r6 = r6 / r0
            goto L_0x0052
        L_0x0043:
            android.graphics.drawable.Drawable r6 = K.e.e(r6, r2)
            r1 = r6
            android.graphics.drawable.GradientDrawable r1 = (android.graphics.drawable.GradientDrawable) r1
            goto L_0x0052
        L_0x004b:
            int r6 = K.e.c(r6, r2)
            r1.setColor(r6)
        L_0x0052:
            if (r1 == 0) goto L_0x006f
            int r6 = bs()
            float r6 = (float) r6
            float r0 = e()
            float r6 = r6 * r0
            int r6 = (int) r6
            float r6 = com.facetec.sdk.ba.d((int) r6)
            r1.setCornerRadius(r6)
            int r6 = f10816i
            int r6 = r6 + 83
            int r6 = r6 % 128
            f10814g = r6
        L_0x006f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.di.u(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object v(Object[] objArr) {
        int i6 = f10816i + 119;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return Integer.valueOf(bl().f9359g.buttonTextDisabledColor);
        }
        int i9 = bl().f9359g.buttonTextDisabledColor;
        throw null;
    }

    public static int w() {
        int i6 = FaceTecSDK.f9398a.f9360h.scrollIndicatorCornerRadius;
        if (i6 == -1) {
            i6 = -1;
        } else {
            f10814g = (f10816i + 93) % 128;
        }
        if (i6 == -1) {
            return i6;
        }
        int round = Math.round(((float) i6) * a());
        f10814g = (f10816i + 83) % 128;
        return round;
    }

    public static int x() {
        int i6;
        int i9;
        int i10 = f10814g + 13;
        f10816i = i10 % 128;
        if (i10 % 2 != 0) {
            i6 = FaceTecSDK.f9398a.f9359g.captureScreenTextBackgroundBorderWidth;
            i9 = 1;
        } else {
            i6 = FaceTecSDK.f9398a.f9359g.captureScreenTextBackgroundBorderWidth;
            i9 = 0;
        }
        int a3 = a(i6, i9);
        f10816i = (f10814g + 121) % 128;
        return a3;
    }

    public static int y() {
        int i6 = f10814g + 37;
        f10816i = i6 % 128;
        int i9 = i6 % 2;
        return a(FaceTecSDK.f9398a.f9359g.reviewScreenTextBackgroundBorderWidth, 0);
    }

    public static int z() {
        int i6;
        int i9;
        int i10 = f10816i + 75;
        f10814g = i10 % 128;
        if (i10 % 2 == 0) {
            i6 = FaceTecSDK.f9398a.f9364m.strokeWidth;
            i9 = 105;
        } else {
            i6 = FaceTecSDK.f9398a.f9364m.strokeWidth;
            i9 = 6;
        }
        return a(i6, i9);
    }

    private static /* synthetic */ Object A(Object[] objArr) {
        int i6 = f10816i + 27;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            int b9 = b(bl().j.retryScreenIdealImage, FaceTecSDK.f9398a.j.retryScreenIdealImage);
            if (b9 == 0) {
                int i9 = f10816i;
                int i10 = R.drawable.facetec_ideal_pose_image;
                f10814g = (i9 + 21) % 128;
                b9 = i10;
            }
            return Integer.valueOf(b9);
        }
        b(bl().j.retryScreenIdealImage, FaceTecSDK.f9398a.j.retryScreenIdealImage);
        throw null;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        int i6 = f10816i + 47;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = bl().f9363l.textColor;
            int i10 = f10816i + 51;
            f10814g = i10 % 128;
            if (i10 % 2 != 0) {
                return Integer.valueOf(i9);
            }
            throw null;
        }
        int i11 = bl().f9363l.textColor;
        throw null;
    }

    private static int c(int i6) {
        if (FaceTecSDK.c()) {
            return -1;
        }
        if (FaceTecSDK.f9399b != FaceTecSDK.c.BRIGHT_LIGHT) {
            return i6;
        }
        int i9 = (f10814g + 93) % 128;
        f10816i = i9;
        int i10 = i9 + 13;
        f10814g = i10 % 128;
        if (i10 % 2 != 0) {
            return -16777216;
        }
        throw null;
    }

    public static int d(Context context) {
        f10814g = (f10816i + 55) % 128;
        int b9 = b(bl().f9360h.inputFieldPlaceholderTextColor, dm.a(dm.e(context, aw()), 102));
        f10816i = (f10814g + 59) % 128;
        return b9;
    }

    public static FaceTecCustomization e(FaceTecCustomization faceTecCustomization) {
        Typeface typeface = Typeface.DEFAULT_BOLD;
        Typeface typeface2 = Typeface.DEFAULT;
        FaceTecFeedbackCustomization faceTecFeedbackCustomization = faceTecCustomization.f9363l;
        if (faceTecFeedbackCustomization.textFont == null) {
            faceTecFeedbackCustomization.textFont = typeface2;
        }
        FaceTecGuidanceCustomization faceTecGuidanceCustomization = faceTecCustomization.j;
        if (faceTecGuidanceCustomization.headerFont == null) {
            faceTecGuidanceCustomization.headerFont = typeface;
        }
        if (faceTecGuidanceCustomization.subtextFont == null) {
            faceTecGuidanceCustomization.subtextFont = typeface2;
        }
        if (faceTecGuidanceCustomization.buttonFont == null) {
            f10816i = (f10814g + 119) % 128;
            faceTecGuidanceCustomization.buttonFont = typeface2;
        }
        FaceTecResultScreenCustomization faceTecResultScreenCustomization = faceTecCustomization.f9361i;
        if (faceTecResultScreenCustomization.messageFont == null) {
            f10816i = (f10814g + 49) % 128;
            faceTecResultScreenCustomization.messageFont = typeface2;
        }
        FaceTecIDScanCustomization faceTecIDScanCustomization = faceTecCustomization.f9359g;
        if (faceTecIDScanCustomization.headerFont == null) {
            faceTecIDScanCustomization.headerFont = typeface;
        }
        if (faceTecIDScanCustomization.subtextFont == null) {
            faceTecIDScanCustomization.subtextFont = typeface2;
        }
        if (faceTecIDScanCustomization.buttonFont == null) {
            faceTecIDScanCustomization.buttonFont = typeface2;
        }
        if (faceTecIDScanCustomization.captureScreenFocusMessageFont == null) {
            f10814g = (f10816i + 41) % 128;
            faceTecIDScanCustomization.captureScreenFocusMessageFont = typeface2;
        }
        FaceTecOCRConfirmationCustomization faceTecOCRConfirmationCustomization = faceTecCustomization.f9360h;
        if (faceTecOCRConfirmationCustomization.buttonFont == null) {
            int i6 = f10814g + 35;
            f10816i = i6 % 128;
            if (i6 % 2 == 0) {
                faceTecOCRConfirmationCustomization.buttonFont = typeface2;
            } else {
                faceTecOCRConfirmationCustomization.buttonFont = typeface2;
                throw null;
            }
        }
        if (faceTecOCRConfirmationCustomization.mainHeaderFont == null) {
            int i9 = (f10814g + 19) % 128;
            f10816i = i9;
            faceTecOCRConfirmationCustomization.mainHeaderFont = typeface;
            f10814g = (i9 + 33) % 128;
        }
        if (faceTecOCRConfirmationCustomization.sectionHeaderFont == null) {
            faceTecOCRConfirmationCustomization.sectionHeaderFont = typeface;
        }
        if (faceTecOCRConfirmationCustomization.fieldLabelFont == null) {
            faceTecOCRConfirmationCustomization.fieldLabelFont = typeface2;
        }
        if (faceTecOCRConfirmationCustomization.fieldValueFont == null) {
            faceTecOCRConfirmationCustomization.fieldValueFont = typeface2;
            f10816i = (f10814g + 65) % 128;
        }
        if (faceTecOCRConfirmationCustomization.inputFieldFont == null) {
            faceTecOCRConfirmationCustomization.inputFieldFont = faceTecOCRConfirmationCustomization.fieldValueFont;
        }
        if (faceTecOCRConfirmationCustomization.inputFieldPlaceholderFont == null) {
            faceTecOCRConfirmationCustomization.inputFieldPlaceholderFont = faceTecOCRConfirmationCustomization.inputFieldFont;
        }
        if (faceTecOCRConfirmationCustomization.scrollIndicatorFont == null) {
            faceTecOCRConfirmationCustomization.scrollIndicatorFont = typeface2;
        }
        return faceTecCustomization;
    }

    public static int f(Context context) {
        int i6 = f10814g + 87;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return dm.e(context, bD());
        }
        int i9 = 0 / 0;
        return dm.e(context, bD());
    }

    public static int g(Context context) {
        f10816i = (f10814g + 39) % 128;
        int e9 = qj.a.e();
        int b9 = b(dm.e(context, bC()), ((Integer) c(gd.AnonymousClass8.d(), -1650033531, e9, 1650033536, new Object[]{context}, gd.AnonymousClass8.d(), hk.d())).intValue());
        int i6 = f10816i + 79;
        f10814g = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = 38 / 0;
        }
        return b9;
    }

    public static int i(Context context) {
        f10816i = (f10814g + 115) % 128;
        int e9 = qj.a.e();
        int b9 = b(dm.e(context, bv()), ((Integer) c(gd.AnonymousClass8.d(), -1650033531, e9, 1650033536, new Object[]{context}, gd.AnonymousClass8.d(), hk.d())).intValue());
        int i6 = f10814g + 97;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return b9;
        }
        throw null;
    }

    public static int k(Context context) {
        f10816i = (f10814g + 39) % 128;
        int e9 = dm.e(context, bA());
        f10814g = (f10816i + 105) % 128;
        return e9;
    }

    private static /* synthetic */ Object l(Object[] objArr) {
        f10816i = (f10814g + 103) % 128;
        int i6 = bl().f9359g.customNFCStartingAnimation;
        int i9 = f10814g + 123;
        f10816i = i9 % 128;
        if (i9 % 2 == 0) {
            return Integer.valueOf(i6);
        }
        throw null;
    }

    private static /* synthetic */ Object m(Object[] objArr) {
        int i6 = f10814g + 75;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = bl().f9360h.scrollIndicatorBackgroundNormalColor;
            int i10 = f10814g + 3;
            f10816i = i10 % 128;
            if (i10 % 2 == 0) {
                return Integer.valueOf(i9);
            }
            int i11 = 38 / 0;
            return Integer.valueOf(i9);
        }
        int i12 = bl().f9360h.scrollIndicatorBackgroundNormalColor;
        throw null;
    }

    private static /* synthetic */ Object o(Object[] objArr) {
        int i6 = f10814g + 115;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return Integer.valueOf(bl().j.buttonBorderColor);
        }
        int i9 = bl().j.buttonBorderColor;
        throw null;
    }

    private static /* synthetic */ Object p(Object[] objArr) {
        f10814g = (f10816i + 65) % 128;
        int i6 = bl().j.buttonBackgroundHighlightColor;
        int i9 = f10816i + 115;
        f10814g = i9 % 128;
        if (i9 % 2 != 0) {
            return Integer.valueOf(i6);
        }
        int i10 = 64 / 0;
        return Integer.valueOf(i6);
    }

    private static /* synthetic */ Object q(Object[] objArr) {
        int i6 = f10814g + 79;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return Integer.valueOf(bl().f9359g.captureScreenFocusMessageTextColor);
        }
        int i9 = bl().f9359g.captureScreenFocusMessageTextColor;
        throw null;
    }

    public static int r(Context context) {
        Object[] objArr = {context};
        return ((Integer) c(gd.AnonymousClass8.d(), -1884758766, gd.AnonymousClass9.d(), 1884758782, objArr, gd.AnonymousClass8.d(), qn.c())).intValue();
    }

    private static /* synthetic */ Object s(Object[] objArr) {
        int i6;
        int i9 = f10814g + 103;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            i6 = bl().f9360h.sectionHeaderTextColor;
            int i10 = 99 / 0;
        } else {
            i6 = bl().f9360h.sectionHeaderTextColor;
        }
        return Integer.valueOf(i6);
    }

    private static /* synthetic */ Object t(Object[] objArr) {
        int i6;
        int i9 = f10814g + 83;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            i6 = bl().f9361i.uploadProgressTrackColor;
            int i10 = 36 / 0;
        } else {
            i6 = bl().f9361i.uploadProgressTrackColor;
        }
        return Integer.valueOf(i6);
    }

    public static int v() {
        int e9 = qj.a.e();
        int j5 = pl.j();
        return ((Integer) c(fa.AnonymousClass11.e(), 2073139359, e9, -2073139318, new Object[0], hl.d(), j5)).intValue();
    }

    private static /* synthetic */ Object x(Object[] objArr) {
        f10814g = (f10816i + 109) % 128;
        int i6 = bl().j.retryScreenOvalStrokeColor;
        int i9 = f10814g + 61;
        f10816i = i9 % 128;
        if (i9 % 2 == 0) {
            return Integer.valueOf(i6);
        }
        int i10 = 5 / 0;
        return Integer.valueOf(i6);
    }

    private static /* synthetic */ Object y(Object[] objArr) {
        int i6;
        int i9 = f10814g + HttpStatus.HTTP_SWITCHING_PROTOCOLS;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            i6 = bl().f9359g.customNFCCardStartingAnimation;
            int i10 = 54 / 0;
        } else {
            i6 = bl().f9359g.customNFCCardStartingAnimation;
        }
        f10816i = (f10814g + 107) % 128;
        return Integer.valueOf(i6);
    }

    public static int a(Context context) {
        int i6;
        int i9 = f10814g + 7;
        f10816i = i9 % 128;
        if (i9 % 2 == 0) {
            int b9 = b(bl().f9359g.faceMatchToIDBrandingImage, FaceTecSDK.f9398a.f9359g.faceMatchToIDBrandingImage);
            if (b9 == 0) {
                b9 = dm.b(context).getIdentifier("facetec_face_match_to_id_branding_logo", "drawable", context.getPackageName());
            }
            if (b9 == 0) {
                int i10 = f10816i + 75;
                f10814g = i10 % 128;
                if (i10 % 2 == 0) {
                    i6 = R.drawable.facetec_internal_id_scan_watermark;
                    int i11 = 46 / 0;
                } else {
                    i6 = R.drawable.facetec_internal_id_scan_watermark;
                }
                b9 = i6;
            }
            f10816i = (f10814g + 35) % 128;
            return b9;
        }
        b(bl().f9359g.faceMatchToIDBrandingImage, FaceTecSDK.f9398a.f9359g.faceMatchToIDBrandingImage);
        throw null;
    }

    private static int d(int i6, int i9) {
        if (i6 != 0) {
            f10814g = (f10816i + 23) % 128;
            return i6;
        }
        f10814g = (f10816i + 49) % 128;
        return i9;
    }

    private static /* synthetic */ Object f(Object[] objArr) {
        Context context = objArr[0];
        int i6 = f10814g + 25;
        f10816i = i6 % 128;
        int i9 = i6 % 2;
        Object[] objArr2 = new Object[0];
        int d9 = ox.e.d();
        int d10 = gd.AnonymousClass8.d();
        int j5 = pl.j();
        int c9 = hq.c();
        if (i9 == 0) {
            int e9 = dm.e(context, ((Integer) c(j5, -938969905, d9, 938969942, objArr2, c9, d10)).intValue());
            int i10 = f10816i + 23;
            f10814g = i10 % 128;
            if (i10 % 2 != 0) {
                return Integer.valueOf(e9);
            }
            throw null;
        }
        dm.e(context, ((Integer) c(j5, -938969905, d9, 938969942, objArr2, c9, d10)).intValue());
        throw null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String g(boolean r2, boolean r3) {
        /*
            com.facetec.sdk.FaceTecCustomization r0 = com.facetec.sdk.FaceTecSDK.f9398a
            com.facetec.sdk.FaceTecGuidanceCustomization r0 = r0.j
            java.lang.String r0 = r0.retryScreenSubtextAttributedString
            if (r3 != 0) goto L_0x002e
            int r3 = f10816i
            int r3 = r3 + 27
            int r1 = r3 % 128
            f10814g = r1
            int r3 = r3 % 2
            if (r3 == 0) goto L_0x0029
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L_0x002e
            int r3 = com.facetec.sdk.R.string.FaceTec_retry_subheader_message
            java.lang.String r0 = com.facetec.sdk.dg.b(r3)
            int r3 = f10816i
            int r3 = r3 + 97
            int r3 = r3 % 128
            f10814g = r3
            goto L_0x002e
        L_0x0029:
            r0.isEmpty()
            r2 = 0
            throw r2
        L_0x002e:
            r3 = 0
            r1 = 40
            if (r2 != 0) goto L_0x0034
            goto L_0x004a
        L_0x0034:
            int r2 = f10814g
            int r2 = r2 + 57
            int r2 = r2 % 128
            f10816i = r2
            com.facetec.sdk.FaceTecCustomization r2 = com.facetec.sdk.FaceTecSDK.f9398a
            boolean r2 = r2.f9355c
            if (r2 != 0) goto L_0x004a
            int r2 = r0.length()
            if (r2 <= r1) goto L_0x004a
            r2 = 1
            goto L_0x004b
        L_0x004a:
            r2 = 0
        L_0x004b:
            if (r2 != 0) goto L_0x004e
            goto L_0x0052
        L_0x004e:
            java.lang.String r0 = r0.substring(r3, r1)
        L_0x0052:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.di.g(boolean, boolean):java.lang.String");
    }

    private static /* synthetic */ Object i(Object[] objArr) {
        TextView textView = objArr[0];
        int i6 = f10814g + 19;
        f10816i = i6 % 128;
        if (i6 % 2 != 0) {
            dm.a(textView, bY());
            int i9 = 73 / 0;
            return null;
        }
        dm.a(textView, bY());
        return null;
    }

    private static /* synthetic */ Object k(Object[] objArr) {
        boolean booleanValue = objArr[0].booleanValue();
        boolean booleanValue2 = objArr[1].booleanValue();
        f10814g = (f10816i + 35) % 128;
        String str = FaceTecSDK.f9398a.j.readyScreenSubtextAttributedString;
        if (!str.isEmpty() && str.contains("\n")) {
            int i6 = f10814g + 95;
            f10816i = i6 % 128;
            str = str.substring(i6 % 2 != 0 ? str.indexOf("\n") >>> 1 : str.indexOf("\n") + 1);
        }
        if (!booleanValue2 && str.isEmpty()) {
            int i9 = f10816i + 99;
            f10814g = i9 % 128;
            if (i9 % 2 != 0) {
                str = dg.b(R.string.FaceTec_instructions_message_ready_2);
                if (str.contains("\n")) {
                    str = str.substring(str.indexOf("\n") + 1);
                    f10816i = (f10814g + 49) % 128;
                }
            } else {
                dg.b(R.string.FaceTec_instructions_message_ready_2).contains("\n");
                throw null;
            }
        }
        if (!booleanValue || FaceTecSDK.f9398a.f9355c || str.length() <= 50) {
            return str;
        }
        f10816i = (f10814g + 73) % 128;
        return str.substring(0, 50);
    }

    public static int l(Context context) {
        Object[] objArr = {context};
        return ((Integer) c(ox.e.d(), 124075417, hq.c(), -124075393, objArr, gd.AnonymousClass8.d(), hq.c())).intValue();
    }

    public static int m(Context context) {
        f10814g = (f10816i + 47) % 128;
        int e9 = dm.e(context, bI());
        int i6 = f10816i + 41;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            return e9;
        }
        throw null;
    }

    public static int o(Context context) {
        int e9;
        int i6;
        int i9 = f10814g + 63;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            int d9 = hl.d();
            int d10 = hl.d();
            e9 = dm.e(context, ((Integer) c(hl.d(), -1440329922, d9, 1440329931, new Object[0], hq.c(), d10)).intValue());
            i6 = 26486;
        } else {
            int d11 = hl.d();
            int d12 = hl.d();
            e9 = dm.e(context, ((Integer) c(hl.d(), -1440329922, d11, 1440329931, new Object[0], hq.c(), d12)).intValue());
            i6 = 255;
        }
        int a3 = dm.a(e9, i6);
        f10816i = (f10814g + 97) % 128;
        return a3;
    }

    public static int p(Context context) {
        f10814g = (f10816i + 99) % 128;
        int e9 = dm.e(context, bJ());
        int i6 = f10814g + 83;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return e9;
        }
        throw null;
    }

    public static int q(Context context) {
        int i6 = f10814g + 5;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return dm.e(context, bL());
        }
        dm.e(context, bL());
        throw null;
    }

    public static int r() {
        int c9 = fu.e.c();
        int e9 = fa.AnonymousClass11.e();
        return ((Integer) c(eh.f(), 1066413070, c9, -1066413060, new Object[0], fa.AnonymousClass11.e(), e9)).intValue();
    }

    public static Drawable s(Context context) {
        f10814g = (f10816i + 113) % 128;
        int T7 = T();
        if (AnonymousClass4.f10819c[dm.a(context, T7).ordinal()] == 1) {
            if (e.e(context, T7) != null) {
                Drawable mutate = e.e(context, T7).mutate();
                if (mutate instanceof ShapeDrawable) {
                    ((ShapeDrawable) mutate).getPaint().setAlpha(255);
                    return mutate;
                } else if (mutate instanceof GradientDrawable) {
                    int i6 = f10814g + 7;
                    f10816i = i6 % 128;
                    if (i6 % 2 == 0) {
                        return b(context, (GradientDrawable) mutate);
                    }
                    int i9 = 36 / 0;
                    return b(context, (GradientDrawable) mutate);
                } else if (mutate instanceof ColorDrawable) {
                    mutate.setAlpha(255);
                    return mutate;
                }
            } else {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(dm.a(e.c(context, T7), 255));
                return gradientDrawable;
            }
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(dm.a(T7, 255));
        return gradientDrawable2;
    }

    public static int t(Context context) {
        f10814g = (f10816i + 49) % 128;
        int e9 = fa.AnonymousClass11.e();
        int c9 = qn.c();
        int e10 = dm.e(context, ((Integer) c(rg.a(), -436272688, e9, 436272702, new Object[0], ox.e.d(), c9)).intValue());
        int i6 = f10814g + 115;
        f10816i = i6 % 128;
        if (i6 % 2 != 0) {
            int i9 = 3 / 0;
        }
        return e10;
    }

    private static /* synthetic */ Object w(Object[] objArr) {
        int i6;
        int i9 = f10816i + 91;
        f10814g = i9 % 128;
        if (i9 % 2 == 0) {
            i6 = b(bl().f9361i.resultAnimationUnsuccessBackgroundImage, FaceTecSDK.f9398a.f9361i.resultAnimationUnsuccessBackgroundImage);
            int i10 = 42 / 0;
        } else {
            i6 = b(bl().f9361i.resultAnimationUnsuccessBackgroundImage, FaceTecSDK.f9398a.f9361i.resultAnimationUnsuccessBackgroundImage);
        }
        int i11 = f10816i + 105;
        f10814g = i11 % 128;
        if (i11 % 2 != 0) {
            return Integer.valueOf(i6);
        }
        int i12 = 37 / 0;
        return Integer.valueOf(i6);
    }

    public static GradientDrawable y(Context context) {
        Object[] objArr = {context};
        return (GradientDrawable) c(qj.a.e(), 1083736972, fa.AnonymousClass11.e(), -1083736937, objArr, ox.e.d(), ga.a());
    }

    public static void d(ProgressBar progressBar, Drawable drawable) {
        f10816i = (f10814g + 21) % 128;
        int d9 = gd.AnonymousClass8.d();
        int f9 = eh.f();
        int intValue = ((Integer) c(ox.e.d(), 959104418, d9, -959104390, new Object[0], hl.d(), f9)).intValue();
        int i6 = AnonymousClass4.f10819c[dm.a(progressBar.getContext(), intValue).ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                ((GradientDrawable) drawable).setColor(intValue);
                f10814g = (f10816i + 35) % 128;
            }
            f10814g = (f10816i + 29) % 128;
            return;
        }
        ((GradientDrawable) drawable).setColor(e.c(progressBar.getContext(), intValue));
    }

    public static void f(boolean z9) {
        f10814g = (f10816i + 67) % 128;
        Object[] objArr = {Boolean.FALSE, Boolean.valueOf(z9)};
        String str = (String) c(hl.d(), 1861954654, gd.AnonymousClass8.d(), -1861954633, objArr, ga.a(), gd.AnonymousClass9.d());
        if (str.length() > 30) {
            int i6 = f10816i + 33;
            f10814g = i6 % 128;
            if (i6 % 2 != 0) {
                int d9 = gd.AnonymousClass9.d();
                c(rg.a(), -151103184, d9, 151103190, new Object[]{"Retry Screen Header"}, eh.f(), hk.d());
                return;
            }
            int d10 = gd.AnonymousClass9.d();
            c(rg.a(), -151103184, d10, 151103190, new Object[]{"Retry Screen Header"}, eh.f(), hk.d());
            throw null;
        } else if (str.length() > 20) {
            a("Retry Screen Header");
        }
    }

    private static /* synthetic */ Object h(Object[] objArr) {
        f10816i = (f10814g + 3) % 128;
        int i6 = bl().f9360h.mainHeaderTextColor;
        int i9 = f10816i + 113;
        f10814g = i9 % 128;
        if (i9 % 2 != 0) {
            return Integer.valueOf(i6);
        }
        throw null;
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        f10816i = (f10814g + 23) % 128;
        int i6 = bl().f9359g.reviewScreenForegroundColor;
        int i9 = f10814g + 65;
        f10816i = i9 % 128;
        if (i9 % 2 == 0) {
            return Integer.valueOf(i6);
        }
        int i10 = 45 / 0;
        return Integer.valueOf(i6);
    }

    public static int h(Context context) {
        int i6 = f10816i + 53;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            int e9 = qj.a.e();
            int b9 = b(dm.e(context, bz()), ((Integer) c(gd.AnonymousClass8.d(), -1650033531, e9, 1650033536, new Object[]{context}, gd.AnonymousClass8.d(), hk.d())).intValue());
            f10814g = (f10816i + 9) % 128;
            return b9;
        }
        int e10 = qj.a.e();
        b(dm.e(context, bz()), ((Integer) c(gd.AnonymousClass8.d(), -1650033531, e10, 1650033536, new Object[]{context}, gd.AnonymousClass8.d(), hk.d())).intValue());
        throw null;
    }

    public static int c(Context context) {
        int i6 = f10816i + 3;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            int e9 = dm.e(context, bU());
            int i9 = f10816i + 37;
            f10814g = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 43 / 0;
            }
            return e9;
        }
        dm.e(context, bU());
        throw null;
    }

    public static void h(View view) {
        int i6 = f10814g + 75;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            d(view, bR());
        } else {
            d(view, bR());
            throw null;
        }
    }

    private static /* synthetic */ Object j(Object[] objArr) {
        int i6;
        int i9 = f10814g + 75;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            i6 = bl().f9359g.buttonBackgroundHighlightColor;
            int i10 = 51 / 0;
        } else {
            i6 = bl().f9359g.buttonBackgroundHighlightColor;
        }
        return Integer.valueOf(i6);
    }

    public static void c(View view) {
        int i6 = f10814g + 75;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            int T7 = T();
            int i9 = AnonymousClass4.f10819c[dm.a(view.getContext(), T7).ordinal()];
            if (i9 == 1) {
                view.setBackgroundResource(T7);
                int i10 = f10816i + 13;
                f10814g = i10 % 128;
                if (i10 % 2 == 0) {
                    throw null;
                }
            } else if (i9 != 2) {
                view.setBackgroundColor(0);
            } else {
                view.setBackgroundColor(T7);
            }
        } else {
            int i11 = AnonymousClass4.f10819c[dm.a(view.getContext(), T()).ordinal()];
            throw null;
        }
    }

    public static int j(Context context) {
        int i6 = f10816i + 77;
        f10814g = i6 % 128;
        if (i6 % 2 == 0) {
            Object[] objArr = {context};
            int i9 = 81 / 0;
            return b(dm.e(context, bx()), ((Integer) c(gd.AnonymousClass8.d(), -1650033531, qj.a.e(), 1650033536, objArr, gd.AnonymousClass8.d(), hk.d())).intValue());
        }
        Object[] objArr2 = {context};
        return b(dm.e(context, bx()), ((Integer) c(gd.AnonymousClass8.d(), -1650033531, qj.a.e(), 1650033536, objArr2, gd.AnonymousClass8.d(), hk.d())).intValue());
    }

    public static void j(boolean z9) {
        boolean z10 = z9;
        String d9 = d(false, z10);
        String e9 = e(false, z10);
        if (d9.length() > 30) {
            int i6 = f10814g + 3;
            f10816i = i6 % 128;
            if (i6 % 2 == 0) {
                int d10 = gd.AnonymousClass9.d();
                c(rg.a(), -151103184, d10, 151103190, new Object[]{"Ready Screen Header Line 1"}, eh.f(), hk.d());
            } else {
                Object[] objArr = {"Ready Screen Header Line 1"};
                c(rg.a(), -151103184, gd.AnonymousClass9.d(), 151103190, objArr, eh.f(), hk.d());
                throw null;
            }
        }
        if (e9.length() > 30) {
            f10814g = (f10816i + 63) % 128;
            int d11 = gd.AnonymousClass9.d();
            c(rg.a(), -151103184, d11, 151103190, new Object[]{"Ready Screen Header Line 2"}, eh.f(), hk.d());
        }
    }

    public static int b(Context context) {
        int i6 = f10814g + 123;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return dm.e(context, bW());
        }
        dm.e(context, bW());
        throw null;
    }

    public static void h(boolean z9) {
        f10814g = (f10816i + 53) % 128;
        if (g(false, z9).length() > 40) {
            int i6 = f10816i + 111;
            f10814g = i6 % 128;
            if (i6 % 2 != 0) {
                int d9 = gd.AnonymousClass9.d();
                c(rg.a(), -151103184, d9, 151103190, new Object[]{"Retry Screen Sub-Header Message"}, eh.f(), hk.d());
                return;
            }
            int d10 = gd.AnonymousClass9.d();
            c(rg.a(), -151103184, d10, 151103190, new Object[]{"Retry Screen Sub-Header Message"}, eh.f(), hk.d());
            throw null;
        }
    }

    public static void i(TextView textView) {
        f10814g = (f10816i + 29) % 128;
        int d9 = gd.AnonymousClass9.d();
        int d10 = gd.AnonymousClass8.d();
        dm.a(textView, ((Integer) c(rg.a(), 2014309739, d9, -2014309709, new Object[0], fu.e.c(), d10)).intValue());
        int i6 = f10816i + 115;
        f10814g = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    public static int C() {
        int e9 = fa.AnonymousClass11.e();
        int d9 = ox.e.d();
        return ((Integer) c(hl.d(), 1911211816, e9, -1911211799, new Object[0], hl.d(), d9)).intValue();
    }

    public static void b(View view) {
        f10814g = (f10816i + 17) % 128;
        int X2 = X();
        int i6 = AnonymousClass4.f10819c[dm.a(view.getContext(), X2).ordinal()];
        if (i6 == 1) {
            view.setBackgroundColor(e.c(view.getContext(), X2));
        } else if (i6 != 2) {
            view.setBackgroundColor(0);
            int i9 = f10816i + 49;
            f10814g = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            }
        } else {
            view.setBackgroundColor(X2);
        }
    }

    public static void d(TextView textView) {
        int i6 = f10816i + 109;
        f10814g = i6 % 128;
        if (i6 % 2 == 0) {
            dm.a(textView, bT());
            int i9 = 16 / 0;
            return;
        }
        dm.a(textView, bT());
    }

    public static void g(boolean z9) {
        String a3 = a(false, z9);
        Object[] objArr = {Boolean.FALSE, Boolean.valueOf(z9)};
        String str = (String) c(hl.d(), -430187921, hl.d(), 430187944, objArr, eh.f(), gd.AnonymousClass8.d());
        if (a3.length() > 50) {
            f10816i = (f10814g + 3) % 128;
            int d9 = gd.AnonymousClass9.d();
            c(rg.a(), -151103184, d9, 151103190, new Object[]{"Ready Screen Subtext Line 1"}, eh.f(), hk.d());
        }
        if (str.length() > 50) {
            f10816i = (f10814g + 9) % 128;
            int d10 = gd.AnonymousClass9.d();
            c(rg.a(), -151103184, d10, 151103190, new Object[]{"Ready Screen Subtext Line 2"}, eh.f(), hk.d());
        }
        int i6 = f10816i + 41;
        f10814g = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    private static int u(Context context) {
        Object[] objArr = {context};
        return ((Integer) c(gd.AnonymousClass8.d(), -1650033531, qj.a.e(), 1650033536, objArr, gd.AnonymousClass8.d(), hk.d())).intValue();
    }

    public static int u() {
        int d9 = gd.AnonymousClass9.d();
        int d10 = gd.AnonymousClass9.d();
        return ((Integer) c(gd.AnonymousClass9.d(), -1823672063, d9, 1823672088, new Object[0], qn.c(), d10)).intValue();
    }

    public static void a(View view) {
        f10814g = (f10816i + 113) % 128;
        int e9 = fa.AnonymousClass11.e();
        int f9 = eh.f();
        int intValue = ((Integer) c(ox.e.d(), -1737357584, e9, 1737357587, new Object[0], fu.e.c(), f9)).intValue();
        int i6 = AnonymousClass4.f10819c[dm.a(view.getContext(), intValue).ordinal()];
        if (i6 == 1) {
            view.setBackgroundResource(intValue);
        } else if (i6 == 2) {
            view.setBackgroundColor(intValue);
            f10816i = (f10814g + 77) % 128;
        }
    }

    public static void i(View view) {
        int f9 = eh.f();
        c(rg.a(), 824739903, f9, -824739860, new Object[]{view}, hl.d(), ga.a());
    }

    public static void c(TextView textView) {
        int i6 = f10816i + 51;
        f10814g = i6 % 128;
        if (i6 % 2 == 0) {
            dm.a(textView, S());
            int i9 = 27 / 0;
            return;
        }
        dm.a(textView, S());
    }

    public static String d(boolean z9, boolean z10) {
        String str = FaceTecSDK.f9398a.j.readyScreenHeaderAttributedString;
        if (!str.isEmpty()) {
            f10816i = (f10814g + 121) % 128;
            if (str.contains("\n")) {
                str = str.substring(0, str.indexOf("\n"));
            }
        }
        if (!z10 && str.isEmpty()) {
            str = dg.b(R.string.FaceTec_instructions_header_ready_1);
            if (str.contains("\n")) {
                int i6 = f10816i + 123;
                f10814g = i6 % 128;
                str = i6 % 2 == 0 ? str.substring(1, str.indexOf("\n")) : str.substring(0, str.indexOf("\n"));
            }
        }
        if (!z9 || FaceTecSDK.f9398a.f9355c) {
            return str;
        }
        f10816i = (f10814g + 27) % 128;
        return str.length() > 30 ? str.substring(0, 30) : str;
    }

    public static void j(TextView textView) {
        int c9 = fu.e.c();
        c(pl.j(), -86710362, c9, 86710374, new Object[]{textView}, fu.e.c(), fa.AnonymousClass11.e());
    }

    public static void b(TextView textView) {
        int i6 = f10816i + 115;
        f10814g = i6 % 128;
        if (i6 % 2 != 0) {
            int d9 = gd.AnonymousClass8.d();
            int c9 = qn.c();
            dm.a(textView, ((Integer) c(qj.a.e(), -305190009, d9, 305190013, new Object[0], fa.AnonymousClass11.e(), c9)).intValue());
            int i9 = f10816i + 37;
            f10814g = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 56 / 0;
                return;
            }
            return;
        }
        int d10 = gd.AnonymousClass8.d();
        int c10 = qn.c();
        dm.a(textView, ((Integer) c(qj.a.e(), -305190009, d10, 305190013, new Object[0], fa.AnonymousClass11.e(), c10)).intValue());
        throw null;
    }

    public static void a(TextView textView) {
        int i6 = f10814g + 95;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            textView.getContext();
            dm.a(textView, by());
            int i9 = f10816i + 15;
            f10814g = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            }
            return;
        }
        textView.getContext();
        dm.a(textView, by());
        throw null;
    }

    public static int g() {
        int d9 = hk.d();
        int e9 = qj.a.e();
        return ((Integer) c(rg.a(), 2127029000, d9, -2127028968, new Object[0], gd.AnonymousClass9.d(), e9)).intValue();
    }

    public static int n() {
        int i6 = f10814g + 13;
        f10816i = i6 % 128;
        int min = (int) (i6 % 2 != 0 ? Math.min(Math.max(FaceTecSDK.f9398a.f9359g.nfcScreenAnimationDisplayTime, 1.5d), 3.0d) - 1000.0d : Math.min(Math.max(FaceTecSDK.f9398a.f9359g.nfcScreenAnimationDisplayTime, 1.5d), 3.0d) * 1000.0d);
        f10816i = (f10814g + 47) % 128;
        return min;
    }

    public static int n(Context context) {
        int e9;
        int i6;
        int i9 = f10814g + 17;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            int e10 = fa.AnonymousClass11.e();
            int f9 = eh.f();
            e9 = dm.e(context, ((Integer) c(ox.e.d(), -1737357584, e10, 1737357587, new Object[0], fu.e.c(), f9)).intValue());
            i6 = 8719;
        } else {
            int e11 = fa.AnonymousClass11.e();
            int f10 = eh.f();
            e9 = dm.e(context, ((Integer) c(ox.e.d(), -1737357584, e11, 1737357587, new Object[0], fu.e.c(), f10)).intValue());
            i6 = 255;
        }
        int a3 = dm.a(e9, i6);
        f10816i = (f10814g + 47) % 128;
        return a3;
    }

    public static void c(ProgressBar progressBar, Drawable drawable, Drawable drawable2) {
        f10816i = (f10814g + 25) % 128;
        int bN = bN();
        int i6 = AnonymousClass4.f10819c[dm.a(progressBar.getContext(), bN).ordinal()];
        if (i6 == 1) {
            ((GradientDrawable) drawable).setColor(e.c(progressBar.getContext(), bN));
            ((GradientDrawable) drawable2).setColor(dm.a(e.c(progressBar.getContext(), bN)));
            f10816i = (f10814g + 57) % 128;
        } else if (i6 == 2) {
            ((GradientDrawable) drawable).setColor(bN);
            ((GradientDrawable) drawable2).setColor(dm.a(bN));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002b, code lost:
        if (com.facetec.sdk.FaceTecSDK.f9398a.f9355c != true) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0032, code lost:
        if (com.facetec.sdk.FaceTecSDK.f9398a.f9355c == false) goto L_0x0034;
     */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String b(boolean r5) {
        /*
            int r0 = f10816i
            int r0 = r0 + 11
            int r1 = r0 % 128
            f10814g = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x006a
            int r0 = com.facetec.sdk.R.string.FaceTec_retry_instruction_message_3
            java.lang.String r0 = com.facetec.sdk.dg.b(r0)
            r1 = 40
            r2 = 0
            r3 = 1
            if (r5 == 0) goto L_0x0051
            int r5 = f10814g
            int r5 = r5 + 115
            int r4 = r5 % 128
            f10816i = r4
            int r5 = r5 % 2
            if (r5 == 0) goto L_0x002e
            com.facetec.sdk.FaceTecCustomization r5 = com.facetec.sdk.FaceTecSDK.f9398a
            boolean r5 = r5.f9355c
            r4 = 10
            int r4 = r4 / r2
            if (r5 == r3) goto L_0x0051
            goto L_0x0034
        L_0x002e:
            com.facetec.sdk.FaceTecCustomization r5 = com.facetec.sdk.FaceTecSDK.f9398a
            boolean r5 = r5.f9355c
            if (r5 != 0) goto L_0x0051
        L_0x0034:
            int r5 = f10816i
            int r5 = r5 + 87
            int r4 = r5 % 128
            f10814g = r4
            int r5 = r5 % 2
            if (r5 != 0) goto L_0x0049
            int r5 = r0.length()
            r4 = 22
            if (r5 <= r4) goto L_0x0051
            goto L_0x004f
        L_0x0049:
            int r5 = r0.length()
            if (r5 <= r1) goto L_0x0051
        L_0x004f:
            r5 = 1
            goto L_0x0052
        L_0x0051:
            r5 = 0
        L_0x0052:
            r5 = r5 ^ r3
            if (r5 == r3) goto L_0x0069
            int r5 = f10814g
            int r5 = r5 + 81
            int r5 = r5 % 128
            f10816i = r5
            java.lang.String r0 = r0.substring(r2, r1)
            int r5 = f10814g
            int r5 = r5 + 51
            int r5 = r5 % 128
            f10816i = r5
        L_0x0069:
            return r0
        L_0x006a:
            int r5 = com.facetec.sdk.R.string.FaceTec_retry_instruction_message_3
            com.facetec.sdk.dg.b(r5)
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.di.b(boolean):java.lang.String");
    }

    public static String a(boolean z9, boolean z10) {
        String str = FaceTecSDK.f9398a.j.readyScreenSubtextAttributedString;
        if (!str.isEmpty() && str.contains("\n")) {
            str = str.substring(0, str.indexOf("\n"));
        }
        if (!z10) {
            int i6 = f10814g + 117;
            f10816i = i6 % 128;
            if (i6 % 2 != 0) {
                str.isEmpty();
                throw null;
            } else if (str.isEmpty()) {
                str = dg.b(R.string.FaceTec_instructions_message_ready_1);
                if (str.contains("\n")) {
                    int i9 = f10816i + 83;
                    f10814g = i9 % 128;
                    int i10 = i9 % 2;
                    str = str.substring(0, str.indexOf("\n"));
                }
            }
        }
        if (!z9 || FaceTecSDK.f9398a.f9355c) {
            return str;
        }
        f10814g = (f10816i + 15) % 128;
        if (str.length() <= 50) {
            return str;
        }
        f10814g = (f10816i + 33) % 128;
        return str.substring(0, 50);
    }

    public static String d(boolean z9) {
        f10814g = (f10816i + 41) % 128;
        String b9 = dg.b(R.string.FaceTec_retry_instruction_message_1);
        if (!z9 || !(!FaceTecSDK.f9398a.f9355c)) {
            return b9;
        }
        f10814g = (f10816i + 123) % 128;
        if (b9.length() <= 40) {
            return b9;
        }
        f10816i = (f10814g + 65) % 128;
        return b9.substring(0, 40);
    }

    public static String c(boolean z9) {
        String b9 = dg.b(R.string.FaceTec_retry_instruction_message_2);
        if (!z9 || FaceTecSDK.f9398a.f9355c) {
            return b9;
        }
        int i6 = f10814g + 33;
        f10816i = i6 % 128;
        if (i6 % 2 != 0) {
            if (b9.length() <= 52) {
                return b9;
            }
        } else if (b9.length() <= 40) {
            return b9;
        }
        int i9 = (f10814g + 41) % 128;
        f10816i = i9;
        int i10 = i9 + 15;
        f10814g = i10 % 128;
        return i10 % 2 == 0 ? b9.substring(1, 5) : b9.substring(0, 40);
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        int i6 = f10814g + 49;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            int i9 = bl().f9361i.customResultAnimationSuccess;
            f10814g = (f10816i + 5) % 128;
            return Integer.valueOf(i9);
        }
        int i10 = bl().f9361i.customResultAnimationSuccess;
        throw null;
    }

    public static String b(cf cfVar, boolean z9) {
        switch (AnonymousClass4.f10820d[cfVar.ordinal()]) {
            case 1:
                return "";
            case 2:
                if (!z9) {
                    return dg.b(R.string.FaceTec_idscan_nfc_status_starting_message);
                }
                String b9 = dg.b(R.string.FaceTec_idscan_nfc_card_status_starting_message);
                f10814g = (f10816i + 73) % 128;
                return b9;
            case 3:
                return dg.b(R.string.FaceTec_idscan_nfc_status_scanning_message);
            case 4:
                return dg.b(R.string.FaceTec_idscan_nfc_status_weak_connection_message);
            case 5:
                String b10 = dg.b(R.string.FaceTec_idscan_nfc_status_finished_with_success_message);
                f10816i = (f10814g + 123) % 128;
                return b10;
            case 6:
                if (z9) {
                    return dg.b(R.string.FaceTec_idscan_nfc_card_status_finished_with_error_message);
                }
                return dg.b(R.string.FaceTec_idscan_nfc_status_finished_with_error_message);
            case 7:
                return dg.b(R.string.FaceTec_idscan_nfc_status_skipped_message);
            case 8:
                return dg.b(R.string.FaceTec_idscan_nfc_status_disabled_message);
            default:
                return null;
        }
    }

    public static void d(View view, int i6) {
        int i9 = f10814g + 73;
        f10816i = i9 % 128;
        if (i9 % 2 == 0) {
            dm.a(view, i6, n(view.getContext()));
            f10816i = (f10814g + 125) % 128;
            return;
        }
        dm.a(view, i6, n(view.getContext()));
        throw null;
    }

    public static String c(ct ctVar) {
        HashMap<ct, String> hashMap = FaceTecCustomization.f9351q;
        String str = null;
        if (hashMap != null) {
            int i6 = f10814g + 119;
            f10816i = i6 % 128;
            if (i6 % 2 == 0) {
                str = hashMap.get(ctVar);
            } else {
                String str2 = hashMap.get(ctVar);
                throw null;
            }
        }
        if (str != null) {
            return str;
        }
        switch (AnonymousClass4.f10818b[ctVar.ordinal()]) {
            case 1:
                return dg.b(R.string.FaceTec_result_idscan_unsuccess_message);
            case 2:
                return dg.b(R.string.FaceTec_result_idscan_retry_face_did_not_match_message);
            case 3:
                return dg.b(R.string.FaceTec_result_idscan_retry_id_not_fully_visible_message);
            case 4:
                return dg.b(R.string.FaceTec_result_idscan_retry_ocr_results_not_good_enough_message);
            case 5:
                return dg.b(R.string.FaceTec_result_idscan_retry_id_type_not_supported_message);
            case 6:
                return dg.b(R.string.FaceTec_result_idscan_retry_barcode_not_read_message);
            case 8:
                return dg.b(R.string.FaceTec_result_idscan_skip_or_error_nfc_message);
            case 9:
                return dg.b(R.string.FaceTec_result_idscan_success_front_side_message);
            case 10:
                return dg.b(R.string.FaceTec_result_idscan_success_front_side_back_next_message);
            case 11:
                return dg.b(R.string.FaceTec_result_idscan_success_front_side_nfc_next_message);
            case 12:
                return dg.b(R.string.FaceTec_result_idscan_success_back_side_message);
            case 13:
                return dg.b(R.string.FaceTec_result_idscan_success_back_side_nfc_next_message);
            case 14:
                String b9 = dg.b(R.string.FaceTec_result_idscan_success_passport_message);
                f10814g = (f10816i + 51) % 128;
                return b9;
            case 15:
                return dg.b(R.string.FaceTec_result_idscan_success_passport_nfc_next_message);
            case 16:
                return dg.b(R.string.FaceTec_result_idscan_success_user_confirmation_message);
            case 17:
                return dg.b(R.string.FaceTec_result_idscan_success_nfc_message);
            case 18:
                return dg.b(R.string.FaceTec_result_idscan_success_additional_review_message);
            default:
                return str;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0061 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0062  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(boolean r4) {
        /*
            int r0 = f10814g
            int r0 = r0 + 75
            int r1 = r0 % 128
            f10816i = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L_0x0063
            int r0 = com.facetec.sdk.R.string.FaceTec_retry_your_image_label
            java.lang.String r0 = com.facetec.sdk.dg.b(r0)
            if (r4 == 0) goto L_0x004d
            int r4 = f10816i
            r2 = 21
            int r4 = r4 + r2
            int r4 = r4 % 128
            f10814g = r4
            com.facetec.sdk.FaceTecCustomization r4 = com.facetec.sdk.FaceTecSDK.f9398a
            boolean r4 = r4.f9355c
            if (r4 != 0) goto L_0x004d
            int r4 = f10816i
            int r4 = r4 + 97
            int r3 = r4 % 128
            f10814g = r3
            int r4 = r4 % 2
            if (r4 != 0) goto L_0x0039
            int r4 = r0.length()
            r3 = 87
            if (r4 <= r3) goto L_0x004d
            goto L_0x003f
        L_0x0039:
            int r4 = r0.length()
            if (r4 <= r2) goto L_0x004d
        L_0x003f:
            r4 = 0
            java.lang.String r0 = r0.substring(r4, r2)
            int r4 = f10814g
            int r4 = r4 + 61
            int r4 = r4 % 128
            f10816i = r4
            goto L_0x0055
        L_0x004d:
            int r4 = f10816i
            int r4 = r4 + 49
            int r4 = r4 % 128
            f10814g = r4
        L_0x0055:
            int r4 = f10816i
            int r4 = r4 + 23
            int r2 = r4 % 128
            f10814g = r2
            int r4 = r4 % 2
            if (r4 == 0) goto L_0x0062
            return r0
        L_0x0062:
            throw r1
        L_0x0063:
            int r4 = com.facetec.sdk.R.string.FaceTec_retry_your_image_label
            com.facetec.sdk.dg.b(r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.di.a(boolean):java.lang.String");
    }

    public static void d(View view) {
        int c9 = fu.e.c();
        c(hk.d(), -51359945, c9, 51359984, new Object[]{view}, fu.e.c(), hk.d());
    }

    public static int d() {
        int j5 = pl.j();
        int d9 = gd.AnonymousClass9.d();
        return ((Integer) c(pl.j(), -522567958, j5, 522567998, new Object[0], qj.a.e(), d9)).intValue();
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        int i6 = f10814g + 115;
        f10816i = i6 % 128;
        if (i6 % 2 == 0) {
            return Integer.valueOf(bl().j.buttonTextNormalColor);
        }
        int i9 = bl().j.buttonTextNormalColor;
        throw null;
    }

    public static int e(Context context) {
        int i6 = f10814g + 3;
        f10816i = i6 % 128;
        int i9 = 0;
        if (i6 % 2 == 0 ? !(!FaceTecSDK.f9398a.f9356d) : FaceTecSDK.f9398a.f9356d) {
            i9 = b(bl().f9359g.standaloneIDScanWatermark, FaceTecSDK.f9398a.f9359g.standaloneIDScanWatermark);
            if (i9 == 0) {
                int i10 = f10814g + 47;
                f10816i = i10 % 128;
                if (i10 % 2 == 0) {
                    i9 = dm.b(context).getIdentifier("facetec_standalone_id_scan_watermark", "drawable", context.getPackageName());
                    f10814g = (f10816i + 37) % 128;
                } else {
                    dm.b(context).getIdentifier("facetec_standalone_id_scan_watermark", "drawable", context.getPackageName());
                    throw null;
                }
            }
        }
        if (i9 != 0) {
            return i9;
        }
        int i11 = R.drawable.facetec_internal_id_scan_watermark;
        f10814g = (f10816i + 109) % 128;
        return i11;
    }

    private static GradientDrawable b(Context context, GradientDrawable gradientDrawable) {
        f10814g = (f10816i + 7) % 128;
        GradientDrawable c9 = dm.c(context, gradientDrawable, n(context));
        f10814g = (f10816i + 51) % 128;
        return c9;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0022, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0010, code lost:
        if (r2 == 0) goto L_0x0015;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0013, code lost:
        if (r2 == 0) goto L_0x0015;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static int b(int r2, int r3) {
        /*
            int r0 = f10816i
            int r0 = r0 + 75
            int r1 = r0 % 128
            f10814g = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L_0x0013
            r0 = 27
            int r0 = r0 / 0
            if (r2 != 0) goto L_0x0022
            goto L_0x0015
        L_0x0013:
            if (r2 != 0) goto L_0x0022
        L_0x0015:
            int r1 = r1 + 37
            int r2 = r1 % 128
            f10816i = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L_0x0020
            return r3
        L_0x0020:
            r2 = 0
            throw r2
        L_0x0022:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.di.b(int, int):int");
    }

    private static void a(String str) {
        String format;
        int i6 = f10814g + 21;
        f10816i = i6 % 128;
        if (i6 % 2 != 0) {
            Locale locale = Locale.getDefault();
            Object[] objArr = new Object[2];
            objArr[1] = str;
            objArr[0] = 99;
            objArr[3] = 19;
            format = String.format(locale, "Your %s text has been configured to use more than %d characters.  %d or less characters is recommended for this text in order to render well on all devices and OS versions.", objArr);
        } else {
            format = String.format(Locale.getDefault(), "Your %s text has been configured to use more than %d characters.  %d or less characters is recommended for this text in order to render well on all devices and OS versions.", new Object[]{str, 20, 20});
        }
        aw.c(format);
    }

    public static int a(Context context, int i6) {
        int i9;
        int i10 = f10816i + 45;
        f10814g = i10 % 128;
        if (i10 % 2 == 0) {
            i9 = dm.e(context, i6, n(context));
            int i11 = 96 / 0;
        } else {
            i9 = dm.e(context, i6, n(context));
        }
        f10814g = (f10816i + 27) % 128;
        return i9;
    }

    public static boolean b(Context context, List<Integer> list) {
        f10814g = (f10816i + 31) % 128;
        if (list.size() < 2) {
            int i6 = f10816i + 111;
            f10814g = i6 % 128;
            return i6 % 2 == 0;
        }
        for (int i9 = 1; i9 < list.size(); i9++) {
            int e9 = dm.e(context, list.get(i9 - 1).intValue());
            int e10 = dm.e(context, list.get(i9).intValue());
            if (Math.abs(Color.blue(e9) - Color.blue(e10)) + Math.abs(Color.green(e9) - Color.green(e10)) + Math.abs(Color.red(e9) - Color.red(e10)) > 30) {
                f10816i = (f10814g + 115) % 128;
                return false;
            }
        }
        return true;
    }

    private static int a(int i6, int i9) {
        int i10 = 1;
        if (i6 == -1) {
            f10816i = (f10814g + 39) % 128;
            i6 = i9;
        } else {
            f10816i = (f10814g + 1) % 128;
        }
        if (i6 == 0) {
            f10816i = (f10814g + 117) % 128;
            i10 = 0;
        }
        return Math.max(i10, Math.round(((float) i6) * a()));
    }

    public static void e(TextView textView) {
        f10814g = (f10816i + 113) % 128;
        int a3 = rg.a();
        int c9 = qn.c();
        dm.a(textView, ((Integer) c(gd.AnonymousClass9.d(), 1740640761, a3, -1740640754, new Object[0], gd.AnonymousClass9.d(), c9)).intValue());
        int i6 = f10814g + 99;
        f10816i = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public static String e(boolean z9, boolean z10) {
        String str = FaceTecSDK.f9398a.j.readyScreenHeaderAttributedString;
        if (!str.isEmpty()) {
            f10816i = (f10814g + 59) % 128;
            if (str.contains("\n")) {
                str = str.substring(str.indexOf("\n") + 1);
            }
        }
        if (!z10) {
            f10814g = (f10816i + 21) % 128;
            if (str.isEmpty()) {
                str = dg.b(R.string.FaceTec_instructions_header_ready_2);
                if (str.contains("\n")) {
                    int i6 = f10816i + 15;
                    f10814g = i6 % 128;
                    str = str.substring(i6 % 2 == 0 ? str.indexOf("\n") >> 1 : str.indexOf("\n") + 1);
                }
            }
        }
        if (!z9 || !(!FaceTecSDK.f9398a.f9355c)) {
            return str;
        }
        f10814g = (f10816i + 69) % 128;
        if (str.length() <= 30) {
            return str;
        }
        int i9 = f10814g + 11;
        f10816i = i9 % 128;
        return i9 % 2 != 0 ? str.substring(0, 76) : str.substring(0, 30);
    }

    private static <T> T c(T t2, T t4) {
        int i6 = f10814g;
        int i9 = i6 + 29;
        f10816i = i9 % 128;
        if (i9 % 2 != 0) {
            throw null;
        } else if (t2 == null) {
            return t4;
        } else {
            int i10 = i6 + 91;
            f10816i = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 22 / 0;
            }
            return t2;
        }
    }

    public static String b(boolean z9, boolean z10) {
        Object[] objArr = {Boolean.valueOf(z9), Boolean.valueOf(z10)};
        return (String) c(hl.d(), 1861954654, gd.AnonymousClass8.d(), -1861954633, objArr, ga.a(), gd.AnonymousClass9.d());
    }

    public static /* synthetic */ Object c(int i6, int i9, int i10, int i11, Object[] objArr, int i12, int i13) {
        int i14;
        int i15;
        Object substring;
        int i16;
        int i17 = i9 | i10;
        int i18 = (-1543273332 * i17) + (862422157 * i11) + (-345998475 * i9) + 1335230464;
        int i19 = ~i11;
        int i20 = ~i10;
        int i21 = ~(i19 | i20);
        int i22 = (~(i10 | i19)) | (~(i20 | i9));
        int i23 = -1889271808 * i13;
        int i24 = 1607991296 * i6;
        int i25 = (-548405248 * i12) + i24 + i23 + (1543273332 * i22) + (i21 * 1543273332) + i18;
        int i26 = (-1243605516 * i12) + (1389894630 * i6) + i9 + i11 + i13;
        int i27 = i26 * i26;
        int i28 = i17 * -12;
        int i29 = i21 * 12;
        int i30 = i22 * 12;
        int i31 = i13 * -88671137;
        int i32 = i6 * -349388198;
        int i33 = i12 * -147040884;
        int i34 = i27 * 182059008;
        int i35 = i34 + i33 + i32 + i31 + i30 + i29 + i28 + (i11 * -88671149) + ((i9 * -88671125) - 261777699);
        int i36 = 10;
        boolean z9 = true;
        switch ((i35 * i35 * -132513792) + (-1553596416 * i27) + i25) {
            case 1:
                return e(objArr);
            case 2:
                return b(objArr);
            case 3:
                f10814g = (f10816i + 5) % 128;
                int c9 = c(FaceTecSDK.f9398a.f9366o.backgroundColor);
                f10816i = (f10814g + 87) % 128;
                return Integer.valueOf(c9);
            case 4:
                return a(objArr);
            case 5:
                f10814g = (f10816i + 19) % 128;
                int e9 = dm.e(objArr[0], by());
                f10816i = (f10814g + 61) % 128;
                return Integer.valueOf(e9);
            case 6:
                f10814g = (f10816i + 85) % 128;
                Locale.getDefault();
                aw.c("FaceTec SDK Text Customization Alert: Your text is too long for the " + objArr[0] + " text element to render correctly on a significant portion of supported devices. Please update this text string to short, concise text, based on our default text element for optimal User Experience and Success Rates. If you continue with too many characters, the FaceTec SDK will not show the excess characters, and this will likely impact User Experience and Success Rates. These character limitations must be in place to ensure compatibility with the 1,000,000+ Device/Model/Platform/Version/Screen Size/Camera Res combinations that FaceTec supports.");
                f10814g = (f10816i + 77) % 128;
                return null;
            case 7:
                return c(objArr);
            case 8:
                f10816i = (f10814g + 49) % 128;
                int b9 = b(bl().f9361i.customActivityIndicatorImage, FaceTecSDK.f9398a.f9361i.customActivityIndicatorImage);
                f10814g = (f10816i + 11) % 128;
                return Integer.valueOf(b9);
            case 9:
                return d(objArr);
            case 10:
                int i37 = f10816i + 119;
                f10814g = i37 % 128;
                int i38 = i37 % 2;
                return Integer.valueOf(a(FaceTecSDK.f9398a.f9360h.mainHeaderDividerLineWidth, 2));
            case 11:
                return j(objArr);
            case 12:
                return i(objArr);
            case 13:
                int i39 = f10814g + 125;
                f10816i = i39 % 128;
                if (i39 % 2 != 0) {
                    i14 = FaceTecSDK.f9398a.j.readyScreenTextBackgroundCornerRadius;
                    i15 = HttpStatus.HTTP_SWITCHING_PROTOCOLS;
                } else {
                    i14 = FaceTecSDK.f9398a.j.readyScreenTextBackgroundCornerRadius;
                    i15 = 6;
                }
                int a3 = a(i14, i15);
                f10814g = (f10816i + 47) % 128;
                return Integer.valueOf(a3);
            case 14:
                return g(objArr);
            case 15:
                return h(objArr);
            case 16:
                return f(objArr);
            case 17:
                f10816i = (f10814g + 43) % 128;
                int a7 = a(FaceTecSDK.f9398a.j.retryScreenImageCornerRadius, 10);
                f10816i = (f10814g + 67) % 128;
                return Integer.valueOf(a7);
            case 18:
                return o(objArr);
            case 19:
                return l(objArr);
            case 20:
                return n(objArr);
            case 21:
                boolean booleanValue = objArr[0].booleanValue();
                boolean booleanValue2 = objArr[1].booleanValue();
                String str = FaceTecSDK.f9398a.j.retryScreenHeaderAttributedString;
                if (!booleanValue2 && str.isEmpty()) {
                    str = dg.b(R.string.FaceTec_retry_header);
                    f10816i = (f10814g + 125) % 128;
                }
                if (!booleanValue || FaceTecSDK.f9398a.f9355c || str.length() <= 30) {
                    z9 = false;
                } else {
                    f10816i = (f10814g + 1) % 128;
                }
                if (z9) {
                    substring = str.substring(0, 30);
                    break;
                } else {
                    return str;
                }
            case 22:
                return m(objArr);
            case 23:
                return k(objArr);
            case 24:
                return r(objArr);
            case 25:
                f10814g = (f10816i + 37) % 128;
                int a9 = a(FaceTecSDK.f9398a.f9360h.scrollIndicatorBorderWidth, 0);
                f10816i = (f10814g + 17) % 128;
                return Integer.valueOf(a9);
            case 26:
                View view = objArr[0];
                f10816i = (f10814g + 99) % 128;
                int bS = bS();
                int i40 = AnonymousClass4.f10819c[dm.a(view.getContext(), bS).ordinal()];
                if (i40 == 1) {
                    view.setBackgroundResource(bS);
                    return null;
                } else if (i40 != 2) {
                    view.setBackgroundColor(0);
                    f10814g = (f10816i + 57) % 128;
                    return null;
                } else {
                    view.setBackgroundColor(bS);
                    return null;
                }
            case 27:
                dp dpVar = objArr[0];
                HashMap<dp, String> hashMap = FaceTecCustomization.f9352t;
                if (hashMap == null) {
                    return null;
                }
                f10814g = (f10816i + 9) % 128;
                String str2 = hashMap.get(dpVar);
                f10814g = (f10816i + 53) % 128;
                return str2;
            case 28:
                return t(objArr);
            case 29:
                f10816i = (f10814g + 5) % 128;
                if (!cc()) {
                    i16 = bl().f9359g.idFeedbackScreenForegroundColor;
                } else {
                    i16 = bl().f9361i.foregroundColor;
                    f10816i = (f10814g + 11) % 128;
                }
                substring = Integer.valueOf(i16);
                break;
            case 30:
                return q(objArr);
            case 31:
                return p(objArr);
            case 32:
                int i41 = f10816i + 3;
                f10814g = i41 % 128;
                if (i41 % 2 == 0) {
                    i36 = 0;
                }
                return Integer.valueOf(i36);
            case 33:
                return s(objArr);
            case 34:
                return v(objArr);
            case MutationPayload$DisplayCommand.FLAGS_FIELD_NUMBER /*35*/:
                return u(objArr);
            case MutationPayload$DisplayCommand.SUBSET_FIELD_NUMBER /*36*/:
                return w(objArr);
            case MutationPayload$DisplayCommand.BOUNDS_FIELD_NUMBER /*37*/:
                return x(objArr);
            case MutationPayload$DisplayCommand.IMAGE_FILTER_PAINT_FIELD_NUMBER /*38*/:
                return y(objArr);
            case MutationPayload$DisplayCommand.SX_FIELD_NUMBER /*39*/:
                return C(objArr);
            case MutationPayload$DisplayCommand.SY_FIELD_NUMBER /*40*/:
                f10814g = (f10816i + 3) % 128;
                int round = Math.round(ba.d(15) * a() * e());
                f10816i = (f10814g + 35) % 128;
                return Integer.valueOf(round);
            case MutationPayload$DisplayCommand.LEFT_FIELD_NUMBER /*41*/:
                f10814g = (f10816i + 91) % 128;
                int a10 = a(FaceTecSDK.f9398a.f9359g.captureFrameStrokeWidth, 2);
                f10814g = (f10816i + 57) % 128;
                return Integer.valueOf(a10);
            case MutationPayload$DisplayCommand.TOP_FIELD_NUMBER /*42*/:
                return A(objArr);
            case MutationPayload$DisplayCommand.TYPEENUM_FIELD_NUMBER /*43*/:
                f10814g = (f10816i + 97) % 128;
                d(objArr[0], bw());
                f10814g = (f10816i + 121) % 128;
                return null;
            default:
                f10814g = (f10816i + 87) % 128;
                int i42 = bl().f9359g.buttonTextHighlightColor;
                f10816i = (f10814g + 121) % 128;
                return Integer.valueOf(i42);
        }
        return substring;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String e(boolean r5) {
        /*
            int r0 = com.facetec.sdk.R.string.FaceTec_retry_ideal_image_label
            java.lang.String r0 = com.facetec.sdk.dg.b(r0)
            r1 = 0
            r2 = 21
            r3 = 1
            if (r5 != 0) goto L_0x000d
            goto L_0x0038
        L_0x000d:
            int r5 = f10816i
            int r5 = r5 + 111
            int r5 = r5 % 128
            f10814g = r5
            com.facetec.sdk.FaceTecCustomization r5 = com.facetec.sdk.FaceTecSDK.f9398a
            boolean r5 = r5.f9355c
            if (r5 != 0) goto L_0x0038
            int r5 = f10816i
            int r5 = r5 + 125
            int r4 = r5 % 128
            f10814g = r4
            int r5 = r5 % 2
            if (r5 != 0) goto L_0x0030
            int r5 = r0.length()
            r4 = 95
            if (r5 <= r4) goto L_0x0038
            goto L_0x0036
        L_0x0030:
            int r5 = r0.length()
            if (r5 <= r2) goto L_0x0038
        L_0x0036:
            r5 = 1
            goto L_0x0039
        L_0x0038:
            r5 = 0
        L_0x0039:
            r5 = r5 ^ r3
            if (r5 == r3) goto L_0x0048
            int r5 = f10814g
            int r5 = r5 + 103
            int r5 = r5 % 128
            f10816i = r5
            java.lang.String r0 = r0.substring(r1, r2)
        L_0x0048:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.di.e(boolean):java.lang.String");
    }

    private static void e(String str) {
        int d9 = gd.AnonymousClass9.d();
        c(rg.a(), -151103184, d9, 151103190, new Object[]{str}, eh.f(), hk.d());
    }

    public static void e(View view) {
        int a3 = rg.a();
        c(hk.d(), -1108524839, a3, 1108524865, new Object[]{view}, fa.AnonymousClass11.e(), eh.f());
    }

    public static String c(dp dpVar) {
        Object[] objArr = {dpVar};
        return (String) c(pl.j(), -133887489, qj.a.e(), 133887516, objArr, gd.AnonymousClass8.d(), gd.AnonymousClass8.d());
    }

    public static String c(boolean z9, boolean z10) {
        Object[] objArr = {Boolean.valueOf(z9), Boolean.valueOf(z10)};
        return (String) c(hl.d(), -430187921, hl.d(), 430187944, objArr, eh.f(), gd.AnonymousClass8.d());
    }
}
