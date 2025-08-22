package com.facetec.sdk;

import android.text.TextUtils;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;

abstract class an {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$f = null;
    private static final int $$g = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: a  reason: collision with root package name */
    private static boolean f9719a = true;

    /* renamed from: b  reason: collision with root package name */
    private static char[] f9720b = {3013, 3017, 3003, 2964, 2967, 3024, 2990, 2981, 2986, 2975, 2985, 2966, 2969, 2987, 2970, 2961, 2960, 2984, 2971, 2973, 3031, 2989, 2962, 2963, 3025, 2980, 2991, 2965, 3035, 3032, 2983, 2974, 2968, 2979, 3030, 3037, 2977, 3027, 2972};

    /* renamed from: c  reason: collision with root package name */
    private static char[] f9721c = {50113, 49203, 50055, 50166, 50173, 50072, 50123, 50125, 50117, 50137, 50122, 50131, 49201, 50139, 50052, 50120, 49202, 50141, 50114, 50140, 50115, 50143, 50138, 50074, 50124, 50112, 50127, 50128, 50126, 50118, 50116, 50142, 50121, 50119, 50054, 50129};

    /* renamed from: d  reason: collision with root package name */
    private static boolean f9722d = true;

    /* renamed from: e  reason: collision with root package name */
    private static int f9723e = 11143686;

    /* renamed from: g  reason: collision with root package name */
    private static int f9724g = 0;

    /* renamed from: h  reason: collision with root package name */
    private static char f9725h = 63029;

    /* renamed from: i  reason: collision with root package name */
    private static int f9726i = 1;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$h(short r6, int r7, int r8) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 1
            int r7 = r7 + 4
            int r6 = r6 + 65
            byte[] r0 = $$f
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L_0x0012
            r3 = r8
            r5 = 0
            goto L_0x0024
        L_0x0012:
            r3 = 0
        L_0x0013:
            int r7 = r7 + 1
            byte r4 = (byte) r6
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L_0x0022
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L_0x0022:
            byte r3 = r0[r7]
        L_0x0024:
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r5
            goto L_0x0013
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.an.$$h(short, int, int):java.lang.String");
    }

    static {
        init$1();
        init$0();
    }

    public static byte[] a(Cipher cipher, byte[] bArr) {
        int i6 = f9724g + 117;
        f9726i = i6 % 128;
        if (i6 % 2 != 0) {
            try {
                return cipher.doFinal(bArr);
            } catch (Exception e9) {
                C0493o.d(e9);
                return null;
            }
        } else {
            cipher.doFinal(bArr);
            throw null;
        }
    }

    public static byte[] c() {
        SecureRandom secureRandom = new SecureRandom();
        try {
            Object[] objArr = new Object[1];
            l((int[]) null, (String) null, TextUtils.indexOf("", '0', 0, 0) + 128, "", objArr);
            KeyGenerator instance = KeyGenerator.getInstance(((String) objArr[0]).intern());
            instance.init(128, secureRandom);
            byte[] encoded = instance.generateKey().getEncoded();
            f9724g = (f9726i + 7) % 128;
            return encoded;
        } catch (NoSuchAlgorithmException e9) {
            throw new Exception(ba.d(e9.getMessage()));
        }
    }

    public static byte[] e(Cipher cipher, byte[] bArr) {
        f9724g = (f9726i + 119) % 128;
        try {
            byte[] doFinal = cipher.doFinal(bArr);
            f9724g = (f9726i + 75) % 128;
            return doFinal;
        } catch (Exception e9) {
            C0493o.d(e9);
            return null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v0, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v115, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v85, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v165, resolved type: java.lang.Object[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v15, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v16, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v18, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v19, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v205, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v237, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v18, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v31, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v4, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v5, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v32, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v33, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v34, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v234, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v22, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v243, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v119, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v1, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v2, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r29v3, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v120, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v121, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v122, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v244, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v283, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v284, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v285, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v362, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v6, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r30v35, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r18v7, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v281, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v283, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v363, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v302, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v303, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v448, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r39v18, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r39v19, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r39v20, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r39v21, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r39v22, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v449, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r39v27, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v21, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r41v22, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v489, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r39v28, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v387, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v490, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r46v13, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r46v17, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r46v18, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v37, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v739, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r42v1, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v848, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v849, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v269, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v270, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r40v5, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v639, resolved type: long} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v161, resolved type: long} */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x1029, code lost:
        if ((r1 | (r2 & ((((~(r4 | -704661665)) | ((~(r5 | -1078931804)) | 4784385)) * 168) + (((~(-1074147419 | r4)) * 168) + ((((~(-1778809083 | r5)) | 1074147418) * 168) - 501357939))))) != 477111747) goto L_0x102b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x1132, code lost:
        if (((r1 & (r2 + (r6 + (((r2 | 1090850948) * 988) - 490752650)))) | (((int) r9) & ((((~(r3 | -1342424857)) | (~(r4 | 1515316029))) * 979) + (((1515316029 | r3) * -979) + (((~(-1342424857 | r4)) * 979) + 319507412))))) == 477111747) goto L_0x1134;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x1134, code lost:
        r1 = 0;
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x1138, code lost:
        if (r1 >= 28) goto L_0x1248;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:150:0x113a, code lost:
        r3 = r39[r1];
        r6 = new java.lang.Object[1];
        l((int[]) null, (java.lang.String) null, (android.view.ViewConfiguration.getKeyRepeatTimeout() >> 16) + 127, "", r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:152:?, code lost:
        r6 = new java.lang.Object[]{((java.lang.String) r6[0]).intern().concat(java.lang.String.valueOf(r3))};
        r3 = com.facetec.sdk.jf.c(438109553);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:153:0x1169, code lost:
        if (r3 != null) goto L_0x11ab;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:154:0x116b, code lost:
        r44 = (android.view.ViewConfiguration.getKeyRepeatTimeout() >> 16) + 23;
        r7 = (byte) 0;
        r9 = (byte) (r7 + 3);
        r12 = new java.lang.Object[1];
        m(r7, r9, (byte) (r9 - 3), r12);
        r3 = com.facetec.sdk.jf.c(r44, (char) ((android.widget.ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 24220), (android.os.Process.getElapsedCpuTime() > 0 ? 1 : (android.os.Process.getElapsedCpuTime() == 0 ? 0 : -1)) + 2018, -897171105, false, (java.lang.String) r12[0], new java.lang.Class[]{r38});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:155:0x11ab, code lost:
        r3 = ((java.lang.Long) ((java.lang.reflect.Method) r3).invoke((java.lang.Object) null, r6)).longValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x11b8, code lost:
        r5 = (long) 764945022;
        r9 = (long) -948;
        r14 = r5 ^ r36;
        r3 = r3 ^ r36;
        r7 = (long) ((int) java.lang.Runtime.getRuntime().maxMemory());
        r7 = ((((long) 948) * (r3 | r5)) + ((r9 * (((r7 ^ r36) | (r14 | r3)) ^ r36)) + (((r14 | ((r3 | r7) ^ r36)) * r9) + ((((long) 949) * r3) + (((long) -947) * r5))))) + ((long) -1063053650);
        r3 = (int) (r7 >> 32);
        r4 = ~android.support.v4.media.session.h.i(71013970);
        r4 = ((~(r4 | 2105913745)) | -751827140) * 160;
        r5 = ~((~android.os.Process.myPid()) | 1416654602);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:157:0x123e, code lost:
        if (((r3 & (r4 + ((((~(r4 | -751827140)) | 746958977) * -160) + 724836554))) | (((int) r7) & (((r5 | 1415588618) * 374) + (((1065984 | r5) * -374) + 2107253177)))) != 0) goto L_0x1242;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:158:0x1240, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:159:0x1242, code lost:
        r3 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:160:0x1243, code lost:
        r2 = r2 + r3;
        r1 = r1 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x1250, code lost:
        if (((double) r2) < 25.2d) goto L_0x1254;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:163:0x1252, code lost:
        r1 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:267:0x1b5a, code lost:
        if ((((r1 & ((((~(1495340053 | r3)) | 1361056789) * 433) + r4)) | (((int) r6) & (((~(r3 | 719363797)) * 713) + ((r4 * 1426) + (((((~(717862612 | r3)) | 2099201) | r4) * -713) + -366881506))))) == 0 ? 31 : 'Y') != 'Y') goto L_0x1b5c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0226, code lost:
        r5 = new java.lang.Object[1];
        l((int[]) null, (java.lang.String) null, 126 - android.text.TextUtils.lastIndexOf(r11, '0', r15, r15), "", r5);
        r1 = ((java.lang.String) r5[r15]).intern();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        r5 = new java.lang.Object[1];
        r5[r15] = r1;
        r4 = com.facetec.sdk.jf.c(-1951557535);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x024a, code lost:
        if (r4 != null) goto L_0x0290;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x024c, code lost:
        r37 = 24 - (android.view.ViewConfiguration.getEdgeSlop() >> 16);
        r39 = -16775293 - android.graphics.Color.rgb(r15, r15, r15);
        r7 = (byte) $$a.length;
        r10 = new java.lang.Object[1];
        m((byte) r15, r7, (byte) (r7 - 4), r10);
        r4 = new java.lang.Class[1];
        r4[r15] = r6;
        r4 = com.facetec.sdk.jf.c(r37, (char) (52430 - android.text.AndroidCharacter.getMirror('0')), r39, 1530321999, false, (java.lang.String) r10[r15], r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0290, code lost:
        r4 = ((java.lang.reflect.Method) r4).invoke((java.lang.Object) null, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0297, code lost:
        r8 = new java.lang.Object[1];
        l((int[]) null, (java.lang.String) null, 127 - (android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16), "", r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        r5 = new java.lang.Object[1];
        r5[r15] = ((java.lang.String) r8[r15]).intern();
        r7 = com.facetec.sdk.jf.c(-1951557535);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x02ba, code lost:
        if (r7 != null) goto L_0x0304;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x02bc, code lost:
        r37 = 24 - (android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r15) > 0.0d ? 1 : (android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r15) == 0.0d ? 0 : -1));
        r9 = (byte) $$a.length;
        r15 = new java.lang.Object[1];
        m((byte) r15, r9, (byte) (r9 - 4), r15);
        r7 = com.facetec.sdk.jf.c(r37, (char) (((android.os.Process.getThreadPriority(r15) + 20) >> 6) + 52382), 1922 - android.graphics.ImageFormat.getBitsPerPixel(r15), 1530321999, false, (java.lang.String) r15[0], new java.lang.Class[]{r6});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0304, code lost:
        r5 = ((java.lang.reflect.Method) r7).invoke((java.lang.Object) null, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x030b, code lost:
        if (r4 == null) goto L_0x041d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x030d, code lost:
        r7 = new java.lang.Object[2];
        r7[1] = 42;
        r7[0] = r4;
        r9 = com.facetec.sdk.jf.c(507135941);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:427:0x2332, code lost:
        if (r7 != null) goto L_0x231f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0323, code lost:
        if (r9 != null) goto L_0x036d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0325, code lost:
        r37 = 24 - android.view.View.getDefaultSize(0, 0);
        r8 = 690 - (android.os.SystemClock.elapsedRealtime() > 0 ? 1 : (android.os.SystemClock.elapsedRealtime() == 0 ? 0 : -1));
        r9 = (byte) $$a.length;
        r44 = r4;
        r4 = new java.lang.Object[1];
        m((byte) 0, r9, (byte) (r9 - 4), r4);
        r9 = com.facetec.sdk.jf.c(r37, (char) android.view.KeyEvent.keyCodeFromString(r11), r8, -828308501, false, (java.lang.String) r4[0], new java.lang.Class[]{r6, java.lang.Integer.TYPE});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x036d, code lost:
        r44 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x036f, code lost:
        r7 = ((java.lang.Long) ((java.lang.reflect.Method) r9).invoke((java.lang.Object) null, r7)).longValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x037c, code lost:
        r9 = (long) 1108885749;
        r37 = r12;
        r7 = r7 ^ r2;
        r43 = r5;
        r4 = (long) ((int) android.os.SystemClock.uptimeMillis());
        r41 = ((r7 | r9) | r4) ^ r2;
        r14 = ((((long) 476) * ((((r4 ^ r2) | r7) | r9) ^ r2)) + ((((long) 952) * r41) + ((((long) -476) * ((((r9 ^ r2) | r7) ^ r2) | r41)) + ((((long) -475) * r7) + (((long) 477) * r9))))) + ((long) 528761798);
        r1 = (int) (r14 >> 32);
        r4 = android.support.v4.media.session.h.h();
        r5 = ~r4;
        r4 = ((~(r4 | 48782152)) | (~(r5 | 1486008563))) * 333;
        r5 = (int) java.lang.Runtime.getRuntime().maxMemory();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:471:0x242a, code lost:
        if (r3 != null) goto L_0x2417;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x041a, code lost:
        if (((r1 & (r4 + ((((~(48782152 | r5)) | (~(1486008563 | r4))) * 333) + 1421426947))) | (((int) r14) & (((r5 | -27984337) * 744) + ((((~r5) | -1409242074) * 744) + (((((~(-33489361 | r5)) | 27984336) | (~(-1403737050 | r5))) * -744) - 1587633331))))) == 477111747) goto L_0x0740;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x041d, code lost:
        r44 = r4;
        r43 = r5;
        r37 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0423, code lost:
        if (r43 == null) goto L_0x052b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        r4 = new java.lang.Object[2];
        r4[1] = 42;
        r4[0] = r43;
        r7 = com.facetec.sdk.jf.c(507135941);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x043b, code lost:
        if (r7 != null) goto L_0x0481;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x043d, code lost:
        r45 = android.text.TextUtils.lastIndexOf(r11, '0', 0) + 25;
        r5 = (char) (android.text.TextUtils.indexOf(r11, '0') + 1);
        r1 = (byte) $$a.length;
        r12 = new java.lang.Object[1];
        m((byte) 0, r1, (byte) (r1 - 4), r12);
        r7 = com.facetec.sdk.jf.c(r45, r5, 689 - android.view.View.resolveSizeAndState(0, 0, 0), -828308501, false, (java.lang.String) r12[0], new java.lang.Class[]{r6, java.lang.Integer.TYPE});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0481, code lost:
        r4 = ((java.lang.Long) ((java.lang.reflect.Method) r7).invoke((java.lang.Object) null, r4)).longValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x048e, code lost:
        r7 = (long) 913072525;
        r9 = (((long) -97) * r4) + (r37 * r7);
        r14 = r4 ^ r2;
        r39 = r4;
        r4 = (long) java.lang.Thread.activeCount();
        r37 = r4 ^ r2;
        r12 = ((((long) 49) * (((r4 | r14) ^ r2) | ((r7 | r39) ^ r2))) + (((((((r7 ^ r2) | r37) ^ r2) | r14) | ((r7 | r4) ^ r2)) * r35) + ((((long) 98) * (((r14 | r37) ^ r2) | ((r14 | r7) ^ r2))) + r9))) + ((long) 724575022);
        r4 = android.os.Process.myUid();
        r1 = ((int) (r12 >> 32)) & ((((~(r4 | -1212719187)) | 66816) * 130) + (((~((~r4) | -1212719187)) * 130) - 1606131194));
        r4 = (int) r12;
        r5 = (int) android.os.Process.getElapsedCpuTime();
        r7 = ~r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0529, code lost:
        if ((r1 | (r4 & (((((~(r5 | -1199404154)) | -1658336733) | (~(r7 | 1199404153))) * 45) + ((((~(-1658336733 | r5)) | -1744664062) * -45) + ((((~(-1658336733 | r7)) | 1199404153) * -90) - 1687905466))))) == 477111747) goto L_0x0740;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x052b, code lost:
        if (r44 == null) goto L_0x062e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:613:0x335e, code lost:
        if (((r1 & (r3 + (((r4 | (~(-1409351681 | r5))) * 497) + 1806415621))) | (((int) r7) & ((((~(r4 | -521889388)) | -1959115798) * 160) + ((((~(r4 | -1959115798)) | 1623496724) * -160) + 550126741)))) != 0) goto L_0x3263;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:?, code lost:
        r4 = new java.lang.Object[2];
        r4[1] = 42;
        r4[0] = r44;
        r5 = com.facetec.sdk.jf.c(507135941);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0543, code lost:
        if (r5 != null) goto L_0x058a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0545, code lost:
        r35 = (android.os.SystemClock.elapsedRealtime() > 0 ? 1 : (android.os.SystemClock.elapsedRealtime() == 0 ? 0 : -1)) + 23;
        r7 = (byte) $$a.length;
        r12 = new java.lang.Object[1];
        m((byte) 0, r7, (byte) (r7 - 4), r12);
        r5 = com.facetec.sdk.jf.c(r35, (char) (android.view.ViewConfiguration.getKeyRepeatTimeout() >> 16), android.widget.ExpandableListView.getPackedPositionGroup(0) + 689, -828308501, false, (java.lang.String) r12[0], new java.lang.Class[]{r6, java.lang.Integer.TYPE});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x058a, code lost:
        r4 = ((java.lang.Long) ((java.lang.reflect.Method) r5).invoke((java.lang.Object) null, r4)).longValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x0597, code lost:
        r7 = (long) -97982767;
        r9 = (long) 979;
        r4 = r4 ^ r2;
        r14 = (long) android.os.Process.myPid();
        r35 = r14 ^ r2;
        r9 = ((r9 * (((r4 | r14) ^ r2) | ((r35 | r7) ^ r2))) + ((((long) -979) * (r7 | r14)) + ((((r4 | r35) ^ r2) * r9) + ((((long) -978) * r4) + (((long) 980) * r7))))) + ((long) 1735630314);
        r1 = (int) (r9 >> 32);
        r5 = (int) android.os.SystemClock.elapsedRealtime();
        r7 = (((~(1080241735 | r5)) | 352583968) * -318) + ((((~(-4400708 | r5)) | (~((~r5) | 1432825703))) * -318) - 925251982);
        r5 = android.os.Process.myTid();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x062c, code lost:
        if (((r1 & ((((~(-1080241736 | r5)) | -356984676) * 318) + r7)) | (((int) r9) & android.support.v4.media.session.h.k((~(r5 | 960237285)) | 71450624, 490, ((1031687909 | (~r5)) * -490) - 868828801, 1796436776))) == -1032769152) goto L_0x0740;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x062e, code lost:
        if (r43 == null) goto L_0x0903;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:?, code lost:
        r4 = new java.lang.Object[2];
        r4[1] = 42;
        r4[0] = r43;
        r7 = com.facetec.sdk.jf.c(507135941);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x0646, code lost:
        if (r7 != null) goto L_0x068c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0648, code lost:
        r35 = 24 - android.text.TextUtils.getOffsetBefore(r11, 0);
        r1 = (byte) $$a.length;
        r12 = new java.lang.Object[1];
        m((byte) 0, r1, (byte) (r1 - 4), r12);
        r7 = com.facetec.sdk.jf.c(r35, (char) android.view.View.resolveSizeAndState(0, 0, 0), (android.view.ViewConfiguration.getFadingEdgeLength() >> 16) + 689, -828308501, false, (java.lang.String) r12[0], new java.lang.Class[]{r6, java.lang.Integer.TYPE});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x068c, code lost:
        r4 = ((java.lang.Long) ((java.lang.reflect.Method) r7).invoke((java.lang.Object) null, r4)).longValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x0699, code lost:
        r7 = (long) 335920434;
        r14 = r7 ^ r2;
        r9 = (((long) -1182) * ((r14 | r4) ^ r2)) + ((((long) -590) * r4) + (((long) 592) * r7));
        r35 = r4 ^ r2;
        r37 = r14 | r35;
        r39 = r14;
        r14 = (long) ((int) android.os.SystemClock.elapsedRealtime());
        r4 = ((((long) 591) * ((r14 | r39) | r35)) + ((((long) -591) * (((r37 | (r14 ^ r2)) ^ r2) | ((r4 | r7) ^ r2))) + r9)) + ((long) 1301727113);
        r7 = android.support.v4.media.session.h.h();
        r8 = ~r7;
        r10 = ~(403648248 | r8);
        r12 = ~(-1840874660 | r7);
        r1 = ((int) (r4 >> 32)) & ((((~(r7 | 403648248)) | (~(r8 | -403648249))) * 575) + (((r12 | (~(1840874659 | r8))) * -575) + (((r10 | r12) * 1150) - 334238508)));
        r5 = (int) r4;
        r4 = (int) java.lang.Thread.currentThread().getId();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x073e, code lost:
        if ((r1 | (((((~(r4 | -1755144736)) | 1083719702) * 116) + (((1102596150 | r4) * 116) + (((~((~r4) | 1774021183)) * -116) + 2072280017))) & r5)) != 542074309) goto L_0x0903;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0744, code lost:
        if (android.os.Build.VERSION.SDK_INT <= 33) goto L_0x0862;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0746, code lost:
        r7 = new java.lang.Object[1];
        l((int[]) null, (java.lang.String) null, 127 - android.graphics.Color.alpha(0), "", r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:?, code lost:
        r7 = new java.lang.Object[]{((java.lang.String) r7[0]).intern()};
        r1 = com.facetec.sdk.jf.c(1072162292);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0769, code lost:
        if (r1 != null) goto L_0x07a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x076b, code lost:
        r35 = 23 - (android.view.ViewConfiguration.getMaximumFlingVelocity() >> 16);
        r8 = (byte) 0;
        r9 = (byte) r8;
        r13 = new java.lang.Object[1];
        m(r8, r9, (byte) r9, r13);
        r1 = com.facetec.sdk.jf.c(r35, (char) ((android.os.SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (android.os.SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 24218), 2018 - android.text.TextUtils.lastIndexOf(r11, '0'), -277044774, false, (java.lang.String) r13[0], new java.lang.Class[]{r6});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x07a7, code lost:
        r4 = ((java.lang.Long) ((java.lang.reflect.Method) r1).invoke((java.lang.Object) null, r7)).longValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x07b4, code lost:
        r7 = (long) 375321461;
        r14 = r7 ^ r2;
        r9 = (((long) -1182) * ((r14 | r4) ^ r2)) + ((((long) -590) * r4) + (((long) 592) * r7));
        r35 = r4 ^ r2;
        r37 = r14 | r35;
        r39 = r14;
        r14 = (long) ((int) android.os.Process.getElapsedCpuTime());
        r4 = ((((long) 591) * ((r14 | r39) | r35)) + ((((long) -591) * (((r37 | (r14 ^ r2)) ^ r2) | ((r4 | r7) ^ r2))) + r9)) + ((long) -1119374101);
        r7 = android.os.Process.myUid();
        r8 = ~r7;
        r9 = ~(-1023899302 | r8);
        r1 = ((int) (r4 >> 32)) & (((1833841583 | r9) * 712) + ((((~(r7 | -755380902)) | (~(r8 | -268518401))) * -712) + (((268518400 | r9) * -712) + 283939290)));
        r5 = (int) r4;
        r4 = android.support.v4.media.session.h.i(136221647);
        r7 = ~r4;
        r8 = ~(1090850997 | r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x085a, code lost:
        if ((r1 | (r5 & (((-1766889889 | r8) * 712) + ((((~(r4 | 1767217589)) | (~(r7 | -676366593))) * -712) + (((676366592 | r8) * -712) - 1133873171))))) != 1) goto L_0x085f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x085c, code lost:
        r1 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x085f, code lost:
        r1 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0862, code lost:
        r7 = new java.lang.Object[1];
        l((int[]) null, (java.lang.String) null, android.text.TextUtils.lastIndexOf(r11, '0', 0) + 128, "", r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:?, code lost:
        r7 = new java.lang.Object[]{((java.lang.String) r7[0]).intern()};
        r5 = com.facetec.sdk.jf.c(-1951557535);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0887, code lost:
        if (r5 != null) goto L_0x08cd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0889, code lost:
        r35 = (android.view.ViewConfiguration.getScrollBarSize() >> 8) + 24;
        r4 = (byte) $$a.length;
        r12 = new java.lang.Object[1];
        m((byte) 0, r4, (byte) (r4 - 4), r12);
        r5 = com.facetec.sdk.jf.c(r35, (char) (52382 - android.graphics.Color.green(0)), 1922 - ((byte) android.view.KeyEvent.getModifierMetaStateMask()), 1530321999, false, (java.lang.String) r12[0], new java.lang.Class[]{r6});
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x08cd, code lost:
        r4 = ((java.lang.reflect.Method) r5).invoke((java.lang.Object) null, r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x08d4, code lost:
        r9 = new java.lang.Object[1];
        n("㘥", (byte) (122 - android.graphics.Color.blue(0)), android.text.TextUtils.indexOf(r11, r11) + 1, r9);
        r1 = r4.equals(((java.lang.String) r9[0]).intern());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x08f5, code lost:
        if (r1 == false) goto L_0x0903;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x08f7, code lost:
        f9724g = (f9726i + 51) % 128;
        r7 = 1;
        r24 = true;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x14c9  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x14cc  */
    /* JADX WARNING: Removed duplicated region for block: B:193:0x14d2  */
    /* JADX WARNING: Removed duplicated region for block: B:323:0x1cb2  */
    /* JADX WARNING: Removed duplicated region for block: B:325:0x1d19  */
    /* JADX WARNING: Removed duplicated region for block: B:355:0x2054  */
    /* JADX WARNING: Removed duplicated region for block: B:357:0x20bc  */
    /* JADX WARNING: Removed duplicated region for block: B:422:0x232d A[SYNTHETIC, Splitter:B:422:0x232d] */
    /* JADX WARNING: Removed duplicated region for block: B:437:0x2354  */
    /* JADX WARNING: Removed duplicated region for block: B:439:0x23bb  */
    /* JADX WARNING: Removed duplicated region for block: B:466:0x2425 A[SYNTHETIC, Splitter:B:466:0x2425] */
    /* JADX WARNING: Removed duplicated region for block: B:474:0x2430  */
    /* JADX WARNING: Removed duplicated region for block: B:475:0x2432  */
    /* JADX WARNING: Removed duplicated region for block: B:477:0x2435  */
    /* JADX WARNING: Removed duplicated region for block: B:479:0x2491  */
    /* JADX WARNING: Removed duplicated region for block: B:539:0x2b7c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:540:0x2b7d A[SYNTHETIC, Splitter:B:540:0x2b7d] */
    /* JADX WARNING: Removed duplicated region for block: B:586:0x3107  */
    /* JADX WARNING: Removed duplicated region for block: B:588:0x315d  */
    /* JADX WARNING: Removed duplicated region for block: B:642:0x3663  */
    /* JADX WARNING: Removed duplicated region for block: B:660:0x2338 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object[] e$596e44df(java.lang.Object r72) {
        /*
            r1 = -1
            r11 = 2
            r15 = 0
            r2 = 1
            r17 = 179889082(0xab8e3ba, float:1.7804217E-32)
            java.lang.Object r17 = com.facetec.sdk.jf.c((int) r17)     // Catch:{ all -> 0x004d }
            r6 = 24
            r8 = 0
            r20 = 0
            java.lang.String r3 = ""
            if (r17 != 0) goto L_0x0051
            int r17 = android.widget.ExpandableListView.getPackedPositionType(r20)     // Catch:{ all -> 0x004d }
            int r22 = r17 + 24
            float r17 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x004d }
            int r17 = (r17 > r8 ? 1 : (r17 == r8 ? 0 : -1))
            int r8 = 1 - r17
            char r8 = (char) r8     // Catch:{ all -> 0x004d }
            int r4 = android.os.Process.getGidForName(r3)     // Catch:{ all -> 0x004d }
            int r4 = r4 + 1853
            byte r5 = (byte) r15     // Catch:{ all -> 0x004d }
            int r7 = r5 + 2
            byte r7 = (byte) r7     // Catch:{ all -> 0x004d }
            int r6 = r7 + -2
            byte r6 = (byte) r6     // Catch:{ all -> 0x004d }
            java.lang.Object[] r9 = new java.lang.Object[r2]     // Catch:{ all -> 0x004d }
            m(r5, r7, r6, r9)     // Catch:{ all -> 0x004d }
            r5 = r9[r15]     // Catch:{ all -> 0x004d }
            r27 = r5
            java.lang.String r27 = (java.lang.String) r27     // Catch:{ all -> 0x004d }
            java.lang.Class[] r5 = new java.lang.Class[r15]     // Catch:{ all -> 0x004d }
            r25 = -635197548(0xffffffffda23a794, float:-1.15161688E16)
            r26 = 0
            r23 = r8
            r24 = r4
            r28 = r5
            java.lang.Object r17 = com.facetec.sdk.jf.c(r22, r23, r24, r25, r26, r27, r28)     // Catch:{ all -> 0x004d }
            goto L_0x0051
        L_0x004d:
            r0 = move-exception
            r1 = r0
            goto L_0x36c6
        L_0x0051:
            r4 = r17
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x004d }
            r5 = 0
            java.lang.Object r4 = r4.invoke(r5, r5)     // Catch:{ all -> 0x004d }
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x004d }
            long r6 = r4.longValue()     // Catch:{ all -> 0x004d }
            r4 = -473293262(0xffffffffe3ca1e32, float:-7.456836E21)
            long r8 = (long) r4
            int r4 = android.os.Process.myUid()
            r12 = 51
            long r10 = (long) r12
            long r10 = r10 * r8
            r12 = -49
            r25 = r3
            long r2 = (long) r12
            long r26 = r2 * r6
            long r26 = r26 + r10
            r10 = -50
            long r10 = (long) r10
            long r13 = (long) r4
            long r33 = r8 | r13
            long r10 = r10 * r33
            long r10 = r10 + r26
            r4 = 50
            r33 = r13
            long r12 = (long) r4
            r35 = r2
            long r2 = (long) r1
            long r37 = r8 ^ r2
            long r6 = r6 ^ r2
            long r37 = r37 | r6
            long r37 = r37 | r33
            long r37 = r37 ^ r2
            long r33 = r33 ^ r2
            long r39 = r6 | r33
            long r41 = r39 | r8
            long r41 = r41 ^ r2
            long r37 = r37 | r41
            long r37 = r37 * r12
            long r37 = r37 + r10
            long r10 = r39 ^ r2
            long r6 = r6 | r8
            long r6 = r6 ^ r2
            long r6 = r6 | r10
            long r8 = r33 | r8
            long r8 = r8 ^ r2
            long r6 = r6 | r8
            long r6 = r6 * r12
            long r6 = r6 + r37
            r4 = -1522227472(0xffffffffa544a6f0, float:-1.7056851E-16)
            long r8 = (long) r4
            long r6 = r6 + r8
            r4 = 32
            long r8 = r6 >> r4
            int r9 = (int) r8
            int r8 = android.os.Process.myUid()
            r10 = 1976800723(0x75d395d3, float:5.3643234E32)
            r10 = r10 | r8
            int r10 = ~r10
            r11 = -880940162(0xffffffffcb7deb7e, float:-1.6640894E7)
            r11 = r11 | r8
            int r11 = ~r11
            r10 = r10 | r11
            int r10 = r10 * 69
            r11 = 1143091396(0x442230c4, float:648.76196)
            int r10 = r10 + r11
            r11 = 901911681(0x35c21481, float:1.4460094E-6)
            r11 = r11 | r8
            int r11 = ~r11
            r14 = 1074889042(0x40118152, float:2.273518)
            r11 = r11 | r14
            r14 = -1955829204(0xffffffff8b6c6a2c, float:-4.5531822E-32)
            r8 = r8 | r14
            int r8 = ~r8
            r8 = r8 | r11
            r11 = -69
            r14 = 1447034880(0x56400000, float:5.2776558E13)
            int r8 = android.support.v4.media.session.h.k(r8, r11, r10, r14)
            r8 = r8 & r9
            int r7 = (int) r6
            java.lang.Thread r6 = java.lang.Thread.currentThread()
            int r6 = r6.getPriority()
            r9 = -579378559(0xffffffffdd776281, float:-1.11412201E18)
            r10 = r9 | r6
            int r10 = ~r10
            int r10 = r10 * 420
            r11 = -995218019(0xffffffffc4ae2d9d, float:-1393.4254)
            int r10 = r10 + r11
            int r6 = ~r6
            r6 = r6 | r9
            int r6 = ~r6
            r9 = -866762112(0xffffffffcc564280, float:-5.6166912E7)
            r6 = r6 | r9
            int r6 = r6 * 420
            int r6 = r6 + r10
            r6 = r6 & r7
            r6 = r6 | r8
            if (r6 == 0) goto L_0x0159
            r6 = 4
            java.lang.Object[] r1 = new java.lang.Object[r6]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r3 = new int[r2]
            r4 = 2
            r1[r4] = r3
            int[] r4 = new int[r2]
            r2 = 3
            r1[r2] = r4
            int[] r4 = (int[]) r4
            r4[r15] = r15
            int[] r3 = (int[]) r3
            r2 = 271(0x10f, float:3.8E-43)
            r3[r15] = r2
            r1[r15] = r5
            int r2 = android.support.v4.media.session.h.h()
            int r2 = ~r2
            r3 = -67128209(0xfffffffffbffb46f, float:-2.6553907E36)
            r3 = r3 | r2
            int r3 = ~r3
            r4 = 320963592(0x13218408, float:2.0386153E-27)
            r3 = r3 | r4
            int r3 = r3 * -828
            r4 = -23864997(0xfffffffffe93d95b, float:-9.826254E37)
            int r3 = r3 + r4
            r4 = -67128209(0xfffffffffbffb46f, float:-2.6553907E36)
            r2 = r2 | r4
            r4 = -828(0xfffffffffffffcc4, float:NaN)
            r5 = -528197561(0xffffffffe0845847, float:-7.62916E19)
            int r2 = android.support.v4.media.session.h.k(r2, r4, r3, r5)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            r3 = 17
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            r3 = 5
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r6 = 1
            r3 = r1[r6]
            int[] r3 = (int[]) r3
            r3[r15] = r2
            return r1
        L_0x0159:
            r6 = 1
            long r8 = android.widget.ExpandableListView.getPackedPositionForGroup(r15)
            java.lang.String r10 = ""
            int r11 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            int r8 = 127 - r11
            java.lang.Object[] r9 = new java.lang.Object[r6]
            l(r5, r5, r8, r10, r9)
            r8 = r9[r15]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r8 = r8.intern()
            java.lang.Object[] r9 = new java.lang.Object[r6]     // Catch:{ all -> 0x004d }
            r9[r15] = r8     // Catch:{ all -> 0x004d }
            r6 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r8 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x004d }
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            r10 = 48
            if (r8 != 0) goto L_0x01ca
            int r8 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x004d }
            int r8 = r8 >> 16
            r11 = 24
            int r37 = r8 + 24
            int r8 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x004d }
            int r8 = r8 >> 8
            r11 = 52382(0xcc9e, float:7.3403E-41)
            int r8 = r11 - r8
            char r8 = (char) r8     // Catch:{ all -> 0x004d }
            r11 = r25
            int r14 = android.text.TextUtils.lastIndexOf(r11, r10, r15)     // Catch:{ all -> 0x004d }
            int r14 = r14 + 1924
            byte r7 = (byte) r15     // Catch:{ all -> 0x004d }
            byte[] r1 = $$a     // Catch:{ all -> 0x004d }
            int r1 = r1.length     // Catch:{ all -> 0x004d }
            byte r1 = (byte) r1     // Catch:{ all -> 0x004d }
            r27 = 4
            int r4 = r1 + -4
            byte r4 = (byte) r4     // Catch:{ all -> 0x004d }
            r10 = 1
            java.lang.Object[] r5 = new java.lang.Object[r10]     // Catch:{ all -> 0x004d }
            m(r7, r1, r4, r5)     // Catch:{ all -> 0x004d }
            r1 = r5[r15]     // Catch:{ all -> 0x004d }
            r42 = r1
            java.lang.String r42 = (java.lang.String) r42     // Catch:{ all -> 0x004d }
            java.lang.Class[] r1 = new java.lang.Class[r10]     // Catch:{ all -> 0x004d }
            r1[r15] = r6     // Catch:{ all -> 0x004d }
            r40 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r41 = 0
            r38 = r8
            r39 = r14
            r43 = r1
            java.lang.Object r8 = com.facetec.sdk.jf.c(r37, r38, r39, r40, r41, r42, r43)     // Catch:{ all -> 0x004d }
            goto L_0x01cc
        L_0x01ca:
            r11 = r25
        L_0x01cc:
            java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x004d }
            r1 = 0
            java.lang.Object r4 = r8.invoke(r1, r9)     // Catch:{ all -> 0x004d }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x004d }
            if (r4 == 0) goto L_0x0903
            long r7 = android.os.SystemClock.currentThreadTimeMillis()
            r9 = -1
            java.lang.String r1 = "\u000e\u0010\"\t\u0001\u0012"
            java.lang.String r5 = "\u001d\u0018\t\b\u001b\u001a\u0012\u0004"
            int r14 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            int r7 = 34 - r14
            byte r7 = (byte) r7
            int r8 = android.view.View.resolveSize(r15, r15)
            int r8 = 6 - r8
            r9 = 1
            java.lang.Object[] r10 = new java.lang.Object[r9]
            n(r1, r7, r8, r10)
            r1 = r10[r15]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            r7 = 48
            int r8 = android.text.TextUtils.indexOf(r11, r7)
            int r8 = r8 + 67
            byte r7 = (byte) r8
            int r8 = android.graphics.drawable.Drawable.resolveOpacity(r15, r15)
            int r8 = r8 + 8
            java.lang.Object[] r10 = new java.lang.Object[r9]
            n(r5, r7, r8, r10)
            r5 = r10[r15]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.intern()
            java.lang.String[] r1 = new java.lang.String[]{r1, r5}
            r5 = 0
            r7 = 2
        L_0x021c:
            if (r5 >= r7) goto L_0x0903
            r7 = r1[r5]
            boolean r7 = r4.contains(r7)
            if (r7 == 0) goto L_0x0905
            r7 = 48
            int r1 = android.text.TextUtils.lastIndexOf(r11, r7, r15, r15)
            int r1 = 126 - r1
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]
            java.lang.String r7 = ""
            r8 = 0
            l(r8, r8, r1, r7, r5)
            r1 = r5[r15]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x004d }
            r5[r15] = r1     // Catch:{ all -> 0x004d }
            r1 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r4 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r4 != 0) goto L_0x0290
            int r1 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x004d }
            int r1 = r1 >> 16
            r4 = 24
            int r37 = 24 - r1
            r1 = 48
            char r4 = android.text.AndroidCharacter.getMirror(r1)     // Catch:{ all -> 0x004d }
            r1 = 52430(0xccce, float:7.347E-41)
            int r1 = r1 - r4
            char r1 = (char) r1     // Catch:{ all -> 0x004d }
            int r4 = android.graphics.Color.rgb(r15, r15, r15)     // Catch:{ all -> 0x004d }
            r7 = -16775293(0xffffffffff000783, float:-1.7018019E38)
            int r39 = r7 - r4
            byte r4 = (byte) r15     // Catch:{ all -> 0x004d }
            byte[] r7 = $$a     // Catch:{ all -> 0x004d }
            int r7 = r7.length     // Catch:{ all -> 0x004d }
            byte r7 = (byte) r7     // Catch:{ all -> 0x004d }
            r8 = 4
            int r9 = r7 + -4
            byte r8 = (byte) r9     // Catch:{ all -> 0x004d }
            r9 = 1
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x004d }
            m(r4, r7, r8, r10)     // Catch:{ all -> 0x004d }
            r4 = r10[r15]     // Catch:{ all -> 0x004d }
            r42 = r4
            java.lang.String r42 = (java.lang.String) r42     // Catch:{ all -> 0x004d }
            java.lang.Class[] r4 = new java.lang.Class[r9]     // Catch:{ all -> 0x004d }
            r4[r15] = r6     // Catch:{ all -> 0x004d }
            r40 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r41 = 0
            r38 = r1
            r43 = r4
            java.lang.Object r4 = com.facetec.sdk.jf.c(r37, r38, r39, r40, r41, r42, r43)     // Catch:{ all -> 0x004d }
        L_0x0290:
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x004d }
            r1 = 0
            java.lang.Object r4 = r4.invoke(r1, r5)     // Catch:{ all -> 0x004d }
            int r5 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r5 = r5 >> 16
            int r5 = 127 - r5
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]
            java.lang.String r9 = ""
            l(r1, r1, r5, r9, r8)
            r1 = r8[r15]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.Object[] r5 = new java.lang.Object[r7]     // Catch:{ all -> 0x004d }
            r5[r15] = r1     // Catch:{ all -> 0x004d }
            r1 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r7 != 0) goto L_0x0304
            double r7 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r15)     // Catch:{ all -> 0x004d }
            r9 = 0
            int r1 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            r7 = 24
            int r37 = 24 - r1
            int r1 = android.os.Process.getThreadPriority(r15)     // Catch:{ all -> 0x004d }
            int r1 = r1 + 20
            int r1 = r1 >> 6
            r7 = 52382(0xcc9e, float:7.3403E-41)
            int r1 = r1 + r7
            char r1 = (char) r1     // Catch:{ all -> 0x004d }
            int r7 = android.graphics.ImageFormat.getBitsPerPixel(r15)     // Catch:{ all -> 0x004d }
            int r7 = 1922 - r7
            byte r8 = (byte) r15     // Catch:{ all -> 0x004d }
            byte[] r9 = $$a     // Catch:{ all -> 0x004d }
            int r9 = r9.length     // Catch:{ all -> 0x004d }
            byte r9 = (byte) r9     // Catch:{ all -> 0x004d }
            r10 = 4
            int r14 = r9 + -4
            byte r10 = (byte) r14     // Catch:{ all -> 0x004d }
            r14 = 1
            java.lang.Object[] r15 = new java.lang.Object[r14]     // Catch:{ all -> 0x004d }
            m(r8, r9, r10, r15)     // Catch:{ all -> 0x004d }
            r8 = 0
            r9 = r15[r8]     // Catch:{ all -> 0x004d }
            r42 = r9
            java.lang.String r42 = (java.lang.String) r42     // Catch:{ all -> 0x004d }
            java.lang.Class[] r9 = new java.lang.Class[r14]     // Catch:{ all -> 0x004d }
            r9[r8] = r6     // Catch:{ all -> 0x004d }
            r40 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r41 = 0
            r38 = r1
            r39 = r7
            r43 = r9
            java.lang.Object r7 = com.facetec.sdk.jf.c(r37, r38, r39, r40, r41, r42, r43)     // Catch:{ all -> 0x004d }
        L_0x0304:
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x004d }
            r1 = 0
            java.lang.Object r5 = r7.invoke(r1, r5)     // Catch:{ all -> 0x004d }
            if (r4 == 0) goto L_0x041d
            r1 = 2
            java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch:{ all -> 0x004d }
            r1 = 42
            java.lang.Integer r8 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004d }
            r1 = 1
            r7[r1] = r8     // Catch:{ all -> 0x004d }
            r1 = 0
            r7[r1] = r4     // Catch:{ all -> 0x004d }
            r8 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r9 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x004d }
            if (r9 != 0) goto L_0x036d
            int r8 = android.view.View.getDefaultSize(r1, r1)     // Catch:{ all -> 0x004d }
            r1 = 24
            int r37 = 24 - r8
            int r1 = android.view.KeyEvent.keyCodeFromString(r11)     // Catch:{ all -> 0x004d }
            char r1 = (char) r1     // Catch:{ all -> 0x004d }
            long r8 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x004d }
            int r10 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            int r8 = 690 - r10
            r9 = 0
            byte r10 = (byte) r9     // Catch:{ all -> 0x004d }
            byte[] r9 = $$a     // Catch:{ all -> 0x004d }
            int r9 = r9.length     // Catch:{ all -> 0x004d }
            byte r9 = (byte) r9     // Catch:{ all -> 0x004d }
            r14 = 4
            int r15 = r9 + -4
            byte r14 = (byte) r15     // Catch:{ all -> 0x004d }
            r44 = r4
            r15 = 1
            java.lang.Object[] r4 = new java.lang.Object[r15]     // Catch:{ all -> 0x004d }
            m(r10, r9, r14, r4)     // Catch:{ all -> 0x004d }
            r9 = 0
            r4 = r4[r9]     // Catch:{ all -> 0x004d }
            r42 = r4
            java.lang.String r42 = (java.lang.String) r42     // Catch:{ all -> 0x004d }
            r4 = 2
            java.lang.Class[] r10 = new java.lang.Class[r4]     // Catch:{ all -> 0x004d }
            r10[r9] = r6     // Catch:{ all -> 0x004d }
            java.lang.Class r4 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004d }
            r9 = 1
            r10[r9] = r4     // Catch:{ all -> 0x004d }
            r40 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r41 = 0
            r38 = r1
            r39 = r8
            r43 = r10
            java.lang.Object r9 = com.facetec.sdk.jf.c(r37, r38, r39, r40, r41, r42, r43)     // Catch:{ all -> 0x004d }
            goto L_0x036f
        L_0x036d:
            r44 = r4
        L_0x036f:
            java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x004d }
            r1 = 0
            java.lang.Object r4 = r9.invoke(r1, r7)     // Catch:{ all -> 0x004d }
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x004d }
            long r7 = r4.longValue()     // Catch:{ all -> 0x004d }
            r1 = 1108885749(0x421840f5, float:38.063435)
            long r9 = (long) r1
            long r14 = android.os.SystemClock.uptimeMillis()
            int r1 = (int) r14
            r4 = 477(0x1dd, float:6.68E-43)
            long r14 = (long) r4
            long r14 = r14 * r9
            r4 = -475(0xfffffffffffffe25, float:NaN)
            r37 = r12
            long r12 = (long) r4
            long r12 = r12 * r7
            long r12 = r12 + r14
            r4 = -476(0xfffffffffffffe24, float:NaN)
            long r14 = (long) r4
            long r39 = r9 ^ r2
            long r39 = r39 | r7
            long r39 = r39 ^ r2
            long r7 = r7 ^ r2
            long r41 = r7 | r9
            r43 = r5
            long r4 = (long) r1
            long r41 = r41 | r4
            long r41 = r41 ^ r2
            long r39 = r39 | r41
            long r14 = r14 * r39
            long r14 = r14 + r12
            r1 = 952(0x3b8, float:1.334E-42)
            long r12 = (long) r1
            long r12 = r12 * r41
            long r12 = r12 + r14
            r1 = 476(0x1dc, float:6.67E-43)
            long r14 = (long) r1
            long r4 = r4 ^ r2
            long r4 = r4 | r7
            long r4 = r4 | r9
            long r4 = r4 ^ r2
            long r14 = r14 * r4
            long r14 = r14 + r12
            r1 = 528761798(0x1f8443c6, float:5.6016296E-20)
            long r4 = (long) r1
            long r14 = r14 + r4
            r1 = 32
            long r4 = r14 >> r1
            int r1 = (int) r4
            int r4 = android.support.v4.media.session.h.h()
            int r5 = ~r4
            r7 = 48782152(0x2e85b48, float:3.414173E-37)
            r8 = r7 | r5
            int r8 = ~r8
            r9 = 1486008563(0x5892b0f3, float:1.29030951E15)
            r10 = r9 | r4
            int r10 = ~r10
            r8 = r8 | r10
            int r8 = r8 * 333
            r10 = 1421426947(0x54b94103, float:6.3652773E12)
            int r8 = r8 + r10
            r4 = r4 | r7
            int r4 = ~r4
            r5 = r5 | r9
            int r5 = ~r5
            r4 = r4 | r5
            int r4 = r4 * 333
            int r4 = r4 + r8
            r1 = r1 & r4
            int r4 = (int) r14
            java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
            long r7 = r5.maxMemory()
            int r5 = (int) r7
            r7 = -33489361(0xfffffffffe00fe2f, float:-4.2865245E37)
            r7 = r7 | r5
            int r7 = ~r7
            r8 = 27984336(0x1ab01d0, float:6.281808E-38)
            r7 = r7 | r8
            r8 = -1403737050(0xffffffffac54ac26, float:-3.0222574E-12)
            r8 = r8 | r5
            int r8 = ~r8
            r7 = r7 | r8
            int r7 = r7 * -744
            r8 = -1587633331(0xffffffffa15ea34d, float:-7.543265E-19)
            int r7 = r7 + r8
            int r8 = ~r5
            r9 = -1409242074(0xffffffffac00ac26, float:-1.8285456E-12)
            r8 = r8 | r9
            r9 = 744(0x2e8, float:1.043E-42)
            int r8 = r8 * 744
            int r8 = r8 + r7
            r7 = -27984337(0xfffffffffe54fe2f, float:-7.0779033E37)
            r5 = r5 | r7
            int r5 = r5 * 744
            int r5 = r5 + r8
            r4 = r4 & r5
            r1 = r1 | r4
            r4 = 477111747(0x1c7025c3, float:7.9458145E-22)
            if (r1 == r4) goto L_0x0740
            goto L_0x0423
        L_0x041d:
            r44 = r4
            r43 = r5
            r37 = r12
        L_0x0423:
            if (r43 == 0) goto L_0x052b
            r1 = 2
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ all -> 0x004d }
            r1 = 42
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004d }
            r1 = 1
            r4[r1] = r5     // Catch:{ all -> 0x004d }
            r1 = 0
            r4[r1] = r43     // Catch:{ all -> 0x004d }
            r5 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x004d }
            if (r7 != 0) goto L_0x0481
            r5 = 48
            int r7 = android.text.TextUtils.lastIndexOf(r11, r5, r1)     // Catch:{ all -> 0x004d }
            int r45 = r7 + 25
            int r7 = android.text.TextUtils.indexOf(r11, r5)     // Catch:{ all -> 0x004d }
            r5 = 1
            int r7 = r7 + r5
            char r5 = (char) r7     // Catch:{ all -> 0x004d }
            int r7 = android.view.View.resolveSizeAndState(r1, r1, r1)     // Catch:{ all -> 0x004d }
            int r7 = 689 - r7
            byte r8 = (byte) r1     // Catch:{ all -> 0x004d }
            byte[] r1 = $$a     // Catch:{ all -> 0x004d }
            int r1 = r1.length     // Catch:{ all -> 0x004d }
            byte r1 = (byte) r1     // Catch:{ all -> 0x004d }
            r9 = 4
            int r10 = r1 + -4
            byte r9 = (byte) r10     // Catch:{ all -> 0x004d }
            r10 = 1
            java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x004d }
            m(r8, r1, r9, r12)     // Catch:{ all -> 0x004d }
            r1 = 0
            r8 = r12[r1]     // Catch:{ all -> 0x004d }
            r50 = r8
            java.lang.String r50 = (java.lang.String) r50     // Catch:{ all -> 0x004d }
            r8 = 2
            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x004d }
            r9[r1] = r6     // Catch:{ all -> 0x004d }
            java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004d }
            r8 = 1
            r9[r8] = r1     // Catch:{ all -> 0x004d }
            r48 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r49 = 0
            r46 = r5
            r47 = r7
            r51 = r9
            java.lang.Object r7 = com.facetec.sdk.jf.c(r45, r46, r47, r48, r49, r50, r51)     // Catch:{ all -> 0x004d }
        L_0x0481:
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x004d }
            r1 = 0
            java.lang.Object r4 = r7.invoke(r1, r4)     // Catch:{ all -> 0x004d }
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x004d }
            long r4 = r4.longValue()     // Catch:{ all -> 0x004d }
            r1 = 913072525(0x366c618d, float:3.5223522E-6)
            long r7 = (long) r1
            int r1 = java.lang.Thread.activeCount()
            long r12 = r37 * r7
            r9 = -97
            long r9 = (long) r9
            long r9 = r9 * r4
            long r9 = r9 + r12
            r12 = 98
            long r12 = (long) r12
            long r14 = r4 ^ r2
            r39 = r4
            long r4 = (long) r1
            long r37 = r4 ^ r2
            long r41 = r14 | r37
            long r41 = r41 ^ r2
            long r45 = r14 | r7
            long r45 = r45 ^ r2
            long r41 = r41 | r45
            long r12 = r12 * r41
            long r12 = r12 + r9
            long r9 = r7 ^ r2
            long r9 = r9 | r37
            long r9 = r9 ^ r2
            long r9 = r9 | r14
            long r37 = r7 | r4
            long r37 = r37 ^ r2
            long r9 = r9 | r37
            long r9 = r9 * r35
            long r9 = r9 + r12
            r1 = 49
            long r12 = (long) r1
            long r4 = r4 | r14
            long r4 = r4 ^ r2
            long r7 = r7 | r39
            long r7 = r7 ^ r2
            long r4 = r4 | r7
            long r12 = r12 * r4
            long r12 = r12 + r9
            r1 = 724575022(0x2b30232e, float:6.257658E-13)
            long r4 = (long) r1
            long r12 = r12 + r4
            r1 = 32
            long r4 = r12 >> r1
            int r1 = (int) r4
            int r4 = android.os.Process.myUid()
            int r5 = ~r4
            r7 = -1212719187(0xffffffffb7b75fad, float:-2.1859852E-5)
            r5 = r5 | r7
            int r5 = ~r5
            int r5 = r5 * 130
            r7 = -1606131194(0xffffffffa0446206, float:-1.6634279E-19)
            int r5 = r5 + r7
            r7 = -1212719187(0xffffffffb7b75fad, float:-2.1859852E-5)
            r4 = r4 | r7
            int r4 = ~r4
            r7 = 66816(0x10500, float:9.3629E-41)
            r4 = r4 | r7
            int r4 = r4 * 130
            int r4 = r4 + r5
            r1 = r1 & r4
            int r4 = (int) r12
            long r7 = android.os.Process.getElapsedCpuTime()
            int r5 = (int) r7
            int r7 = ~r5
            r8 = -1658336733(0xffffffff9d27ca23, float:-2.2206768E-21)
            r9 = r8 | r7
            int r9 = ~r9
            r10 = 1199404153(0x477d7479, float:64884.473)
            r9 = r9 | r10
            int r9 = r9 * -90
            r12 = -1687905466(0xffffffff9b649b46, float:-1.890989E-22)
            int r9 = r9 + r12
            r12 = r8 | r5
            int r12 = ~r12
            r13 = -1744664062(0xffffffff98028a02, float:-1.6871782E-24)
            r12 = r12 | r13
            int r12 = r12 * -45
            int r12 = r12 + r9
            r9 = -1199404154(0xffffffffb8828b86, float:-6.224871E-5)
            r5 = r5 | r9
            int r5 = ~r5
            r5 = r5 | r8
            r7 = r7 | r10
            int r7 = ~r7
            r5 = r5 | r7
            int r5 = r5 * 45
            int r5 = r5 + r12
            r4 = r4 & r5
            r1 = r1 | r4
            r4 = 477111747(0x1c7025c3, float:7.9458145E-22)
            if (r1 == r4) goto L_0x0740
        L_0x052b:
            if (r44 == 0) goto L_0x062e
            r1 = 2
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ all -> 0x004d }
            r1 = 42
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004d }
            r1 = 1
            r4[r1] = r5     // Catch:{ all -> 0x004d }
            r1 = 0
            r4[r1] = r44     // Catch:{ all -> 0x004d }
            r1 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r5 != 0) goto L_0x058a
            long r7 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x004d }
            int r1 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
            int r35 = r1 + 23
            int r1 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x004d }
            int r1 = r1 >> 16
            char r1 = (char) r1     // Catch:{ all -> 0x004d }
            int r5 = android.widget.ExpandableListView.getPackedPositionGroup(r20)     // Catch:{ all -> 0x004d }
            int r5 = r5 + 689
            r7 = 0
            byte r8 = (byte) r7     // Catch:{ all -> 0x004d }
            byte[] r7 = $$a     // Catch:{ all -> 0x004d }
            int r7 = r7.length     // Catch:{ all -> 0x004d }
            byte r7 = (byte) r7     // Catch:{ all -> 0x004d }
            r9 = 4
            int r10 = r7 + -4
            byte r9 = (byte) r10     // Catch:{ all -> 0x004d }
            r10 = 1
            java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x004d }
            m(r8, r7, r9, r12)     // Catch:{ all -> 0x004d }
            r7 = 0
            r8 = r12[r7]     // Catch:{ all -> 0x004d }
            r40 = r8
            java.lang.String r40 = (java.lang.String) r40     // Catch:{ all -> 0x004d }
            r8 = 2
            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x004d }
            r9[r7] = r6     // Catch:{ all -> 0x004d }
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004d }
            r8 = 1
            r9[r8] = r7     // Catch:{ all -> 0x004d }
            r38 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r39 = 0
            r36 = r1
            r37 = r5
            r41 = r9
            java.lang.Object r5 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)     // Catch:{ all -> 0x004d }
        L_0x058a:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x004d }
            r1 = 0
            java.lang.Object r4 = r5.invoke(r1, r4)     // Catch:{ all -> 0x004d }
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x004d }
            long r4 = r4.longValue()     // Catch:{ all -> 0x004d }
            r1 = -97982767(0xfffffffffa28e6d1, float:-2.1924685E35)
            long r7 = (long) r1
            int r1 = android.os.Process.myPid()
            r9 = 980(0x3d4, float:1.373E-42)
            long r9 = (long) r9
            long r9 = r9 * r7
            r12 = -978(0xfffffffffffffc2e, float:NaN)
            long r12 = (long) r12
            long r12 = r12 * r4
            long r12 = r12 + r9
            r9 = 979(0x3d3, float:1.372E-42)
            long r9 = (long) r9
            long r4 = r4 ^ r2
            long r14 = (long) r1
            long r35 = r14 ^ r2
            long r37 = r4 | r35
            long r37 = r37 ^ r2
            long r37 = r37 * r9
            long r37 = r37 + r12
            r1 = -979(0xfffffffffffffc2d, float:NaN)
            long r12 = (long) r1
            long r39 = r7 | r14
            long r12 = r12 * r39
            long r12 = r12 + r37
            long r4 = r4 | r14
            long r4 = r4 ^ r2
            long r7 = r35 | r7
            long r7 = r7 ^ r2
            long r4 = r4 | r7
            long r9 = r9 * r4
            long r9 = r9 + r12
            r1 = 1735630314(0x67739dea, float:1.15044806E24)
            long r4 = (long) r1
            long r9 = r9 + r4
            r1 = 32
            long r4 = r9 >> r1
            int r1 = (int) r4
            long r4 = android.os.SystemClock.elapsedRealtime()
            int r5 = (int) r4
            r4 = -4400708(0xffffffffffbcd9bc, float:NaN)
            r4 = r4 | r5
            int r4 = ~r4
            int r7 = ~r5
            r8 = 1432825703(0x55672f67, float:1.58869236E13)
            r7 = r7 | r8
            int r7 = ~r7
            r4 = r4 | r7
            int r4 = r4 * -318
            r7 = -925251982(0xffffffffc8d9c672, float:-446003.56)
            int r4 = r4 + r7
            r7 = 1080241735(0x40632e47, float:3.5496995)
            r7 = r7 | r5
            int r7 = ~r7
            r8 = 352583968(0x15040120, float:2.6658075E-26)
            r7 = r7 | r8
            int r7 = r7 * -318
            int r7 = r7 + r4
            r4 = -1080241736(0xffffffffbf9cd1b8, float:-1.2251501)
            r4 = r4 | r5
            int r4 = ~r4
            r5 = -356984676(0xffffffffeab8d89c, float:-1.1173263E26)
            r4 = r4 | r5
            int r4 = r4 * 318
            int r4 = r4 + r7
            r1 = r1 & r4
            int r4 = (int) r9
            int r5 = android.os.Process.myTid()
            r7 = 1031687909(0x3d7e4ee5, float:0.06208696)
            int r8 = ~r5
            r7 = r7 | r8
            int r7 = r7 * -490
            r8 = -868828801(0xffffffffcc36b97f, float:-4.7900156E7)
            int r7 = r7 + r8
            r8 = 960237285(0x393c0ee5, float:1.7934626E-4)
            r5 = r5 | r8
            int r5 = ~r5
            r8 = 71450624(0x4424000, float:2.2833978E-36)
            r5 = r5 | r8
            r8 = 490(0x1ea, float:6.87E-43)
            r9 = 1796436776(0x6b137328, float:1.782559E26)
            int r5 = android.support.v4.media.session.h.k(r5, r8, r7, r9)
            r4 = r4 & r5
            r1 = r1 | r4
            r4 = -1032769152(0xffffffffc2713180, float:-60.29834)
            if (r1 == r4) goto L_0x0740
        L_0x062e:
            if (r43 == 0) goto L_0x0903
            r1 = 2
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ all -> 0x004d }
            r1 = 42
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004d }
            r1 = 1
            r4[r1] = r5     // Catch:{ all -> 0x004d }
            r1 = 0
            r4[r1] = r43     // Catch:{ all -> 0x004d }
            r5 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r7 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x004d }
            if (r7 != 0) goto L_0x068c
            int r5 = android.text.TextUtils.getOffsetBefore(r11, r1)     // Catch:{ all -> 0x004d }
            r7 = 24
            int r35 = 24 - r5
            int r5 = android.view.View.resolveSizeAndState(r1, r1, r1)     // Catch:{ all -> 0x004d }
            char r5 = (char) r5     // Catch:{ all -> 0x004d }
            int r7 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x004d }
            int r7 = r7 >> 16
            int r7 = r7 + 689
            byte r8 = (byte) r1     // Catch:{ all -> 0x004d }
            byte[] r1 = $$a     // Catch:{ all -> 0x004d }
            int r1 = r1.length     // Catch:{ all -> 0x004d }
            byte r1 = (byte) r1     // Catch:{ all -> 0x004d }
            r9 = 4
            int r10 = r1 + -4
            byte r9 = (byte) r10     // Catch:{ all -> 0x004d }
            r10 = 1
            java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x004d }
            m(r8, r1, r9, r12)     // Catch:{ all -> 0x004d }
            r1 = 0
            r8 = r12[r1]     // Catch:{ all -> 0x004d }
            r40 = r8
            java.lang.String r40 = (java.lang.String) r40     // Catch:{ all -> 0x004d }
            r8 = 2
            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x004d }
            r9[r1] = r6     // Catch:{ all -> 0x004d }
            java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004d }
            r8 = 1
            r9[r8] = r1     // Catch:{ all -> 0x004d }
            r38 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r39 = 0
            r36 = r5
            r37 = r7
            r41 = r9
            java.lang.Object r7 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)     // Catch:{ all -> 0x004d }
        L_0x068c:
            java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x004d }
            r1 = 0
            java.lang.Object r4 = r7.invoke(r1, r4)     // Catch:{ all -> 0x004d }
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x004d }
            long r4 = r4.longValue()     // Catch:{ all -> 0x004d }
            r1 = 335920434(0x1405bd32, float:6.752096E-27)
            long r7 = (long) r1
            long r9 = android.os.SystemClock.elapsedRealtime()
            int r1 = (int) r9
            r9 = 592(0x250, float:8.3E-43)
            long r9 = (long) r9
            long r9 = r9 * r7
            r12 = -590(0xfffffffffffffdb2, float:NaN)
            long r12 = (long) r12
            long r12 = r12 * r4
            long r12 = r12 + r9
            r9 = -1182(0xfffffffffffffb62, float:NaN)
            long r9 = (long) r9
            long r14 = r7 ^ r2
            long r35 = r14 | r4
            long r35 = r35 ^ r2
            long r9 = r9 * r35
            long r9 = r9 + r12
            r12 = -591(0xfffffffffffffdb1, float:NaN)
            long r12 = (long) r12
            long r35 = r4 ^ r2
            long r37 = r14 | r35
            r39 = r14
            long r14 = (long) r1
            long r41 = r14 ^ r2
            long r37 = r37 | r41
            long r37 = r37 ^ r2
            long r4 = r4 | r7
            long r4 = r4 ^ r2
            long r4 = r37 | r4
            long r12 = r12 * r4
            long r12 = r12 + r9
            r1 = 591(0x24f, float:8.28E-43)
            long r4 = (long) r1
            long r7 = r14 | r39
            long r7 = r7 | r35
            long r4 = r4 * r7
            long r4 = r4 + r12
            r1 = 1301727113(0x4d96c789, float:3.16207392E8)
            long r7 = (long) r1
            long r4 = r4 + r7
            r1 = 32
            long r7 = r4 >> r1
            int r1 = (int) r7
            int r7 = android.support.v4.media.session.h.h()
            int r8 = ~r7
            r9 = 403648248(0x180f2ef8, float:1.850603E-24)
            r10 = r9 | r8
            int r10 = ~r10
            r12 = -1840874660(0xffffffff92467b5c, float:-6.2629836E-28)
            r12 = r12 | r7
            int r12 = ~r12
            r10 = r10 | r12
            int r10 = r10 * 1150
            r13 = -334238508(0xffffffffec13ecd4, float:-7.1532194E26)
            int r10 = r10 + r13
            r13 = 1840874659(0x6db984a3, float:7.1768843E27)
            r13 = r13 | r8
            int r13 = ~r13
            r12 = r12 | r13
            int r12 = r12 * -575
            int r12 = r12 + r10
            r7 = r7 | r9
            int r7 = ~r7
            r9 = -403648249(0xffffffffe7f0d107, float:-2.2744477E24)
            r8 = r8 | r9
            int r8 = ~r8
            r7 = r7 | r8
            int r7 = r7 * 575
            int r7 = r7 + r12
            r1 = r1 & r7
            int r5 = (int) r4
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            long r7 = r4.getId()
            int r4 = (int) r7
            int r7 = ~r4
            r8 = 1774021183(0x69bd6a3f, float:2.862359E25)
            r7 = r7 | r8
            int r7 = ~r7
            int r7 = r7 * -116
            r8 = 2072280017(0x7b847bd1, float:1.375789E36)
            int r7 = r7 + r8
            r8 = 1102596150(0x41b84836, float:23.03526)
            r8 = r8 | r4
            int r8 = r8 * 116
            int r8 = r8 + r7
            r7 = -1755144736(0xffffffff97629de0, float:-7.3223805E-25)
            r4 = r4 | r7
            int r4 = ~r4
            r7 = 1083719702(0x40984016, float:4.757823)
            r4 = r4 | r7
            int r4 = r4 * 116
            int r4 = r4 + r8
            r4 = r4 & r5
            r1 = r1 | r4
            r4 = 542074309(0x204f65c5, float:1.7567255E-19)
            if (r1 != r4) goto L_0x0903
        L_0x0740:
            int r1 = android.os.Build.VERSION.SDK_INT
            r4 = 33
            if (r1 <= r4) goto L_0x0862
            r1 = 0
            int r4 = android.graphics.Color.alpha(r1)
            int r4 = 127 - r4
            r5 = 1
            java.lang.Object[] r7 = new java.lang.Object[r5]
            java.lang.String r8 = ""
            r9 = 0
            l(r9, r9, r4, r8, r7)
            r4 = r7[r1]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.intern()
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x004d }
            r7[r1] = r4     // Catch:{ all -> 0x004d }
            r1 = 1072162292(0x3fe7e5f4, float:1.8117051)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r1 != 0) goto L_0x07a7
            int r1 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x004d }
            int r1 = r1 >> 16
            int r35 = 23 - r1
            long r4 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x004d }
            int r1 = (r4 > r20 ? 1 : (r4 == r20 ? 0 : -1))
            int r1 = r1 + 24218
            char r1 = (char) r1     // Catch:{ all -> 0x004d }
            r4 = 48
            int r5 = android.text.TextUtils.lastIndexOf(r11, r4)     // Catch:{ all -> 0x004d }
            int r4 = 2018 - r5
            r5 = 0
            byte r8 = (byte) r5     // Catch:{ all -> 0x004d }
            byte r9 = (byte) r8     // Catch:{ all -> 0x004d }
            byte r10 = (byte) r9     // Catch:{ all -> 0x004d }
            r12 = 1
            java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x004d }
            m(r8, r9, r10, r13)     // Catch:{ all -> 0x004d }
            r8 = r13[r5]     // Catch:{ all -> 0x004d }
            r40 = r8
            java.lang.String r40 = (java.lang.String) r40     // Catch:{ all -> 0x004d }
            java.lang.Class[] r8 = new java.lang.Class[r12]     // Catch:{ all -> 0x004d }
            r8[r5] = r6     // Catch:{ all -> 0x004d }
            r38 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
            r39 = 0
            r36 = r1
            r37 = r4
            r41 = r8
            java.lang.Object r1 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)     // Catch:{ all -> 0x004d }
        L_0x07a7:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004d }
            r4 = 0
            java.lang.Object r1 = r1.invoke(r4, r7)     // Catch:{ all -> 0x004d }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004d }
            long r4 = r1.longValue()     // Catch:{ all -> 0x004d }
            r1 = 375321461(0x165ef375, float:1.8009839E-25)
            long r7 = (long) r1
            long r9 = android.os.Process.getElapsedCpuTime()
            int r1 = (int) r9
            r9 = 592(0x250, float:8.3E-43)
            long r9 = (long) r9
            long r9 = r9 * r7
            r12 = -590(0xfffffffffffffdb2, float:NaN)
            long r12 = (long) r12
            long r12 = r12 * r4
            long r12 = r12 + r9
            r9 = -1182(0xfffffffffffffb62, float:NaN)
            long r9 = (long) r9
            long r14 = r7 ^ r2
            long r35 = r14 | r4
            long r35 = r35 ^ r2
            long r9 = r9 * r35
            long r9 = r9 + r12
            r12 = -591(0xfffffffffffffdb1, float:NaN)
            long r12 = (long) r12
            long r35 = r4 ^ r2
            long r37 = r14 | r35
            r39 = r14
            long r14 = (long) r1
            long r41 = r14 ^ r2
            long r37 = r37 | r41
            long r37 = r37 ^ r2
            long r4 = r4 | r7
            long r4 = r4 ^ r2
            long r4 = r37 | r4
            long r12 = r12 * r4
            long r12 = r12 + r9
            r1 = 591(0x24f, float:8.28E-43)
            long r4 = (long) r1
            long r7 = r14 | r39
            long r7 = r7 | r35
            long r4 = r4 * r7
            long r4 = r4 + r12
            r1 = -1119374101(0xffffffffbd47b4eb, float:-0.04875652)
            long r7 = (long) r1
            long r4 = r4 + r7
            r1 = 32
            long r7 = r4 >> r1
            int r1 = (int) r7
            int r7 = android.os.Process.myUid()
            int r8 = ~r7
            r9 = -1023899302(0xffffffffc2f8895a, float:-124.268265)
            r9 = r9 | r8
            int r9 = ~r9
            r10 = 268518400(0x10014400, float:2.549315E-29)
            r10 = r10 | r9
            int r10 = r10 * -712
            r12 = 283939290(0x10ec91da, float:9.3310307E-29)
            int r10 = r10 + r12
            r12 = -268518401(0xffffffffeffebbff, float:-1.5767293E29)
            r8 = r8 | r12
            int r8 = ~r8
            r12 = -755380902(0xffffffffd2f9cd5a, float:-5.36446042E11)
            r7 = r7 | r12
            int r7 = ~r7
            r7 = r7 | r8
            int r7 = r7 * -712
            int r7 = r7 + r10
            r8 = 1833841583(0x6d4e33af, float:3.9885246E27)
            r8 = r8 | r9
            int r8 = r8 * 712
            int r8 = r8 + r7
            r1 = r1 & r8
            int r5 = (int) r4
            r4 = 136221647(0x81e93cf, float:4.7720144E-34)
            int r4 = android.support.v4.media.session.h.i(r4)
            int r7 = ~r4
            r8 = 1090850997(0x410510b5, float:8.316579)
            r8 = r8 | r7
            int r8 = ~r8
            r9 = 676366592(0x28508900, float:1.1576027E-14)
            r9 = r9 | r8
            int r9 = r9 * -712
            r10 = -1133873171(0xffffffffbc6a77ed, float:-0.014310819)
            int r9 = r9 + r10
            r10 = -676366593(0xffffffffd7af76ff, float:-3.85851238E14)
            r7 = r7 | r10
            int r7 = ~r7
            r10 = 1767217589(0x695599b5, float:1.6139191E25)
            r4 = r4 | r10
            int r4 = ~r4
            r4 = r4 | r7
            int r4 = r4 * -712
            int r4 = r4 + r9
            r7 = -1766889889(0xffffffff96af665f, float:-2.833738E-25)
            r7 = r7 | r8
            int r7 = r7 * 712
            int r7 = r7 + r4
            r4 = r5 & r7
            r1 = r1 | r4
            r4 = 1
            if (r1 != r4) goto L_0x085f
            r1 = 1
            goto L_0x08f5
        L_0x085f:
            r1 = 0
            goto L_0x08f5
        L_0x0862:
            r1 = 48
            r4 = 0
            int r5 = android.text.TextUtils.lastIndexOf(r11, r1, r4)
            int r5 = r5 + 128
            r1 = 1
            java.lang.Object[] r7 = new java.lang.Object[r1]
            java.lang.String r8 = ""
            r9 = 0
            l(r9, r9, r5, r8, r7)
            r5 = r7[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.intern()
            java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch:{ all -> 0x004d }
            r7[r4] = r5     // Catch:{ all -> 0x004d }
            r1 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r5 != 0) goto L_0x08cd
            int r1 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x004d }
            int r1 = r1 >> 8
            r5 = 24
            int r35 = r1 + 24
            int r1 = android.graphics.Color.green(r4)     // Catch:{ all -> 0x004d }
            r5 = 52382(0xcc9e, float:7.3403E-41)
            int r1 = r5 - r1
            char r1 = (char) r1     // Catch:{ all -> 0x004d }
            int r5 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x004d }
            byte r5 = (byte) r5     // Catch:{ all -> 0x004d }
            int r5 = 1922 - r5
            byte r8 = (byte) r4     // Catch:{ all -> 0x004d }
            byte[] r4 = $$a     // Catch:{ all -> 0x004d }
            int r4 = r4.length     // Catch:{ all -> 0x004d }
            byte r4 = (byte) r4     // Catch:{ all -> 0x004d }
            r9 = 4
            int r10 = r4 + -4
            byte r9 = (byte) r10     // Catch:{ all -> 0x004d }
            r10 = 1
            java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x004d }
            m(r8, r4, r9, r12)     // Catch:{ all -> 0x004d }
            r4 = 0
            r8 = r12[r4]     // Catch:{ all -> 0x004d }
            r40 = r8
            java.lang.String r40 = (java.lang.String) r40     // Catch:{ all -> 0x004d }
            java.lang.Class[] r8 = new java.lang.Class[r10]     // Catch:{ all -> 0x004d }
            r8[r4] = r6     // Catch:{ all -> 0x004d }
            r38 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r39 = 0
            r36 = r1
            r37 = r5
            r41 = r8
            java.lang.Object r5 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)     // Catch:{ all -> 0x004d }
        L_0x08cd:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x004d }
            r1 = 0
            java.lang.Object r4 = r5.invoke(r1, r7)     // Catch:{ all -> 0x004d }
            r1 = 0
            int r5 = android.graphics.Color.blue(r1)
            int r5 = 122 - r5
            byte r5 = (byte) r5
            int r7 = android.text.TextUtils.indexOf(r11, r11)
            r8 = 1
            int r7 = r7 + r8
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.String r8 = "㘥"
            n(r8, r5, r7, r9)
            r5 = r9[r1]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r1 = r5.intern()
            boolean r1 = r4.equals(r1)
        L_0x08f5:
            if (r1 == 0) goto L_0x0903
            int r1 = f9726i
            int r1 = r1 + 51
            int r1 = r1 % 128
            f9724g = r1
            r7 = 1
            r24 = 1
            goto L_0x090f
        L_0x0903:
            r7 = 1
            goto L_0x090d
        L_0x0905:
            r37 = r12
            r7 = 1
            int r5 = r5 + r7
            r7 = 2
            r15 = 0
            goto L_0x021c
        L_0x090d:
            r24 = 0
        L_0x090f:
            r1 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            if (r24 == 0) goto L_0x0974
            r4 = 4
            java.lang.Object[] r2 = new java.lang.Object[r4]
            int[] r3 = new int[r7]
            r2[r7] = r3
            int[] r3 = new int[r7]
            r4 = 2
            r2[r4] = r3
            int[] r4 = new int[r7]
            r5 = 3
            r2[r5] = r4
            int[] r4 = (int[]) r4
            r5 = 0
            r4[r5] = r5
            int[] r3 = (int[]) r3
            r4 = 260(0x104, float:3.64E-43)
            r3[r5] = r4
            r3 = 0
            r2[r5] = r3
            long r3 = android.os.Process.getElapsedCpuTime()
            int r4 = (int) r3
            int r3 = ~r4
            r5 = 312026032(0x129923b0, float:9.664455E-28)
            r5 = r5 | r3
            int r5 = ~r5
            r6 = -867925945(0xffffffffcc448047, float:-5.151158E7)
            r5 = r5 | r6
            r7 = 565861416(0x21ba5c28, float:1.2628244E-18)
            r3 = r3 | r7
            int r3 = ~r3
            r3 = r3 | r5
            int r3 = r3 * 464
            r5 = -428281401(0xffffffffe678f1c7, float:-2.9390172E23)
            int r3 = r3 + r5
            r5 = -555899913(0xffffffffdedda3f7, float:-7.9854401E18)
            r5 = r5 | r4
            int r5 = r5 * -464
            int r5 = r5 + r3
            r3 = r4 | r7
            int r3 = ~r3
            r3 = r3 | r6
            r4 = 464(0x1d0, float:6.5E-43)
            int r1 = android.support.v4.media.session.h.k(r3, r4, r5, r1)
            int r3 = r1 << 13
            r1 = r1 ^ r3
            r3 = 17
            int r3 = r1 >>> 17
            r1 = r1 ^ r3
            r3 = 5
            int r3 = r1 << 5
            r1 = r1 ^ r3
            r4 = 1
            r3 = r2[r4]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r1
            return r2
        L_0x0974:
            r4 = 1
            int r5 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r5 = (byte) r5
            int r5 = 40 - r5
            byte r5 = (byte) r5
            int r7 = android.text.TextUtils.indexOf(r11, r11)
            int r7 = 8 - r7
            java.lang.Object[] r8 = new java.lang.Object[r4]
            java.lang.String r4 = "\r\t\t\u0000\u0018\u001e\u001c\u0015"
            n(r4, r5, r7, r8)
            r4 = 0
            r5 = r8[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r44 = r5.intern()
            int r5 = android.view.View.MeasureSpec.getSize(r4)
            int r5 = r5 + 81
            byte r5 = (byte) r5
            r7 = 48
            int r8 = android.text.TextUtils.lastIndexOf(r11, r7, r4)
            r7 = 5
            int r8 = 5 - r8
            r7 = 1
            java.lang.Object[] r9 = new java.lang.Object[r7]
            java.lang.String r7 = "\u0010\u000e\u0007\u001b\"\u001b"
            n(r7, r5, r8, r9)
            r5 = r9[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r45 = r5.intern()
            int r4 = android.view.ViewConfiguration.getLongPressTimeout()
            int r4 = r4 >> 16
            int r4 = 79 - r4
            byte r4 = (byte) r4
            r5 = 48
            char r7 = android.text.AndroidCharacter.getMirror(r5)
            int r7 = 55 - r7
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.String r8 = "\u0006\u001f\u0014\u0017\u0019\f㙍"
            n(r8, r4, r7, r9)
            r4 = 0
            r7 = r9[r4]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r46 = r7.intern()
            int r4 = android.text.TextUtils.lastIndexOf(r11, r5)
            int r4 = 73 - r4
            byte r4 = (byte) r4
            int r5 = android.view.ViewConfiguration.getLongPressTimeout()
            int r5 = r5 >> 16
            int r5 = r5 + 9
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]
            java.lang.String r7 = "\u0019\n\n\u0012\u0019\f\u0012\u001b㘲"
            n(r7, r4, r5, r8)
            r4 = 0
            r5 = r8[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r47 = r5.intern()
            int r5 = android.view.View.resolveSize(r4, r4)
            int r5 = r5 + 44
            byte r5 = (byte) r5
            int r7 = android.text.TextUtils.getOffsetBefore(r11, r4)
            int r7 = r7 + 6
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.String r10 = "\u001f\r\t\u000b\u0007\u001a"
            n(r10, r5, r7, r9)
            r5 = r9[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r48 = r5.intern()
            int r5 = android.view.View.MeasureSpec.getSize(r4)
            int r5 = 127 - r5
            java.lang.Object[] r7 = new java.lang.Object[r8]
            java.lang.String r9 = ""
            r10 = 0
            l(r10, r10, r5, r9, r7)
            r5 = r7[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r49 = r5.intern()
            int r5 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r5 = r5 >> 16
            int r5 = r5 + 127
            java.lang.Object[] r7 = new java.lang.Object[r8]
            java.lang.String r8 = ""
            l(r10, r10, r5, r8, r7)
            r5 = r7[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r50 = r5.intern()
            int r4 = android.widget.ExpandableListView.getPackedPositionType(r20)
            int r4 = 121 - r4
            byte r4 = (byte) r4
            int r5 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r5 = r5 >> 8
            int r5 = 6 - r5
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]
            java.lang.String r7 = "\u001b\u0007\u0019\f\u001d\u0014"
            n(r7, r4, r5, r8)
            r4 = 0
            r5 = r8[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r51 = r5.intern()
            int r5 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            int r5 = r5 >> 16
            int r5 = r5 + 56
            byte r5 = (byte) r5
            int r7 = android.graphics.Color.red(r4)
            r8 = 2
            int r7 = r7 + r8
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.String r8 = "\u001f\u0001"
            n(r8, r5, r7, r9)
            r5 = r9[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r52 = r5.intern()
            int r4 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r4 = r4 >> 16
            int r4 = 86 - r4
            byte r4 = (byte) r4
            int r5 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            int r5 = r5 >> 16
            int r5 = r5 + 16
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]
            java.lang.String r9 = "\u000b\u001a\u001b\n\u0019\f\u0013\u001c\u0017\u0010\u0004\u0014\f\u0010\u000e\f"
            n(r9, r4, r5, r8)
            r4 = 0
            r5 = r8[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r53 = r5.intern()
            int r5 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r5 = (byte) r5
            int r5 = 126 - r5
            java.lang.Object[] r8 = new java.lang.Object[r7]
            java.lang.String r7 = ""
            r9 = 0
            l(r9, r9, r5, r7, r8)
            r5 = r8[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r54 = r5.intern()
            int r5 = android.view.View.MeasureSpec.getSize(r4)
            int r5 = 124 - r5
            byte r5 = (byte) r5
            int r7 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r7 = (byte) r7
            int r7 = 7 - r7
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]
            java.lang.String r10 = "\u0007\u000f\u001c\u000b\u000e\u0010\u001e\u0015"
            n(r10, r5, r7, r9)
            r5 = r9[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r55 = r5.intern()
            int r5 = android.widget.ExpandableListView.getPackedPositionType(r20)
            int r5 = r5 + 127
            java.lang.Object[] r7 = new java.lang.Object[r8]
            java.lang.String r8 = ""
            r9 = 0
            l(r9, r9, r5, r8, r7)
            r5 = r7[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r56 = r5.intern()
            int r4 = android.view.ViewConfiguration.getTouchSlop()
            int r4 = r4 >> 8
            int r4 = r4 + 71
            byte r4 = (byte) r4
            float r5 = android.media.AudioTrack.getMinVolume()
            java.lang.String r7 = "\u0007\u000f\u0018\u001b\u000b\u001c㘽㘽\u001c\u0006\u0010\u000b\u000e\u000b"
            java.lang.String r8 = ""
            java.lang.String r9 = ""
            java.lang.String r10 = ""
            java.lang.String r13 = "㗯㗯"
            java.lang.String r14 = "\u0017\u0010\u0010\u000e\u000f\u0005\u0001\u001f\f\u0005\u0002\t\u001c\u000b\u0015\f\u001d\u0019#\u000f"
            java.lang.String r15 = ""
            java.lang.String r12 = ""
            java.lang.String r1 = "\u0015\u0010\u001f\u001b\r\u001d\u0006\u001d\u000e\u000f\u0017\u0010\u0010\f\u0014\u0017"
            r36 = r2
            java.lang.String r2 = "\f\u000e\u0010\t\u001b\u0006\u0010\f㙓"
            java.lang.String r3 = ""
            r38 = r6
            java.lang.String r6 = ""
            r39 = r6
            java.lang.String r6 = ""
            r40 = r6
            java.lang.String r6 = ""
            r41 = r6
            java.lang.String r6 = ""
            r42 = r6
            java.lang.String r6 = ""
            r29 = 0
            int r5 = (r5 > r29 ? 1 : (r5 == r29 ? 0 : -1))
            int r5 = r5 + 14
            r67 = r3
            r43 = r6
            r6 = 1
            java.lang.Object[] r3 = new java.lang.Object[r6]
            n(r7, r4, r5, r3)
            r4 = 0
            r3 = r3[r4]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r57 = r3.intern()
            int r3 = android.widget.ExpandableListView.getPackedPositionChild(r20)
            int r3 = r3 + 128
            java.lang.Object[] r5 = new java.lang.Object[r6]
            r7 = 0
            l(r7, r7, r3, r8, r5)
            r3 = r5[r4]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r58 = r3.intern()
            int r3 = android.view.KeyEvent.getDeadChar(r4, r4)
            int r3 = 127 - r3
            java.lang.Object[] r5 = new java.lang.Object[r6]
            l(r7, r7, r3, r9, r5)
            r3 = r5[r4]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r59 = r3.intern()
            int r3 = android.os.Process.myPid()
            int r3 = r3 >> 22
            int r3 = r3 + 127
            java.lang.Object[] r5 = new java.lang.Object[r6]
            l(r7, r7, r3, r10, r5)
            r3 = r5[r4]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r60 = r3.intern()
            int r3 = android.view.View.resolveSizeAndState(r4, r4, r4)
            int r3 = r3 + 6
            byte r3 = (byte) r3
            int r5 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r5 = r5 >> 8
            r6 = 2
            int r5 = r5 + r6
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]
            n(r13, r3, r5, r7)
            r3 = r7[r4]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r61 = r3.intern()
            long r5 = android.widget.ExpandableListView.getPackedPositionForGroup(r4)
            int r3 = (r5 > r20 ? 1 : (r5 == r20 ? 0 : -1))
            r5 = 24
            int r3 = r3 + r5
            byte r3 = (byte) r3
            int r5 = android.widget.ExpandableListView.getPackedPositionChild(r20)
            int r5 = r5 + 21
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]
            n(r14, r3, r5, r7)
            r3 = r7[r4]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r62 = r3.intern()
            long r7 = android.os.Process.getElapsedCpuTime()
            int r3 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
            int r3 = r3 + 126
            java.lang.Object[] r5 = new java.lang.Object[r6]
            r7 = 0
            l(r7, r7, r3, r15, r5)
            r3 = r5[r4]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r63 = r3.intern()
            long r8 = android.os.Process.getElapsedCpuTime()
            int r3 = (r8 > r20 ? 1 : (r8 == r20 ? 0 : -1))
            int r3 = r3 + 126
            java.lang.Object[] r5 = new java.lang.Object[r6]
            l(r7, r7, r3, r12, r5)
            r3 = r5[r4]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r64 = r3.intern()
            int r3 = android.os.Process.myTid()
            int r3 = r3 >> 22
            int r3 = 39 - r3
            byte r3 = (byte) r3
            int r5 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)
            int r5 = 16 - r5
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]
            n(r1, r3, r5, r7)
            r1 = r7[r4]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r65 = r1.intern()
            int r1 = android.text.TextUtils.getOffsetBefore(r11, r4)
            int r1 = r1 + 97
            byte r1 = (byte) r1
            long r5 = android.view.ViewConfiguration.getZoomControlsTimeout()
            int r3 = (r5 > r20 ? 1 : (r5 == r20 ? 0 : -1))
            int r3 = 10 - r3
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            n(r2, r1, r3, r6)
            r1 = r6[r4]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r66 = r1.intern()
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r20)
            int r1 = 126 - r1
            java.lang.Object[] r2 = new java.lang.Object[r5]
            r6 = r67
            r3 = 0
            l(r3, r3, r1, r6, r2)
            r1 = r2[r4]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r67 = r1.intern()
            int r1 = android.view.View.getDefaultSize(r4, r4)
            int r1 = r1 + 127
            java.lang.Object[] r2 = new java.lang.Object[r5]
            r6 = r39
            l(r3, r3, r1, r6, r2)
            r1 = r2[r4]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r68 = r1.intern()
            int r1 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r1 = r1 >> 16
            int r1 = 127 - r1
            java.lang.Object[] r2 = new java.lang.Object[r5]
            r6 = r40
            l(r3, r3, r1, r6, r2)
            r1 = r2[r4]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r69 = r1.intern()
            r1 = -16777089(0xffffffffff00007f, float:-1.7014376E38)
            int r2 = android.graphics.Color.rgb(r4, r4, r4)
            int r1 = r1 - r2
            java.lang.Object[] r2 = new java.lang.Object[r5]
            r6 = r41
            l(r3, r3, r1, r6, r2)
            r1 = r2[r4]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r70 = r1.intern()
            r1 = 48
            int r2 = android.text.TextUtils.lastIndexOf(r11, r1, r4, r4)
            int r1 = 126 - r2
            java.lang.Object[] r2 = new java.lang.Object[r5]
            r6 = r42
            l(r3, r3, r1, r6, r2)
            r1 = r2[r4]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r71 = r1.intern()
            java.lang.String[] r1 = new java.lang.String[]{r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71}
            int r2 = android.os.Process.getGidForName(r11)
            int r2 = 126 - r2
            java.lang.Object[] r6 = new java.lang.Object[r5]
            r7 = r43
            l(r3, r3, r2, r7, r6)
            r2 = r6[r4]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            java.lang.Object[] r3 = new java.lang.Object[r5]     // Catch:{ all -> 0x004d }
            r3[r4] = r2     // Catch:{ all -> 0x004d }
            r2 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x004d }
            if (r5 != 0) goto L_0x0cf6
            int r2 = android.os.Process.getThreadPriority(r4)     // Catch:{ all -> 0x004d }
            int r2 = r2 + 20
            int r2 = r2 >> 6
            r4 = 24
            int r44 = 24 - r2
            int r2 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x004d }
            int r2 = r2 >> 8
            r4 = 52382(0xcc9e, float:7.3403E-41)
            int r2 = r2 + r4
            char r2 = (char) r2     // Catch:{ all -> 0x004d }
            int r4 = android.text.TextUtils.getTrimmedLength(r11)     // Catch:{ all -> 0x004d }
            int r4 = 1923 - r4
            r5 = 0
            byte r6 = (byte) r5     // Catch:{ all -> 0x004d }
            byte[] r5 = $$a     // Catch:{ all -> 0x004d }
            int r5 = r5.length     // Catch:{ all -> 0x004d }
            byte r5 = (byte) r5     // Catch:{ all -> 0x004d }
            r7 = 4
            int r8 = r5 + -4
            byte r7 = (byte) r8     // Catch:{ all -> 0x004d }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004d }
            m(r6, r5, r7, r9)     // Catch:{ all -> 0x004d }
            r5 = 0
            r6 = r9[r5]     // Catch:{ all -> 0x004d }
            r49 = r6
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            java.lang.Class[] r6 = new java.lang.Class[r8]     // Catch:{ all -> 0x004d }
            r6[r5] = r38     // Catch:{ all -> 0x004d }
            r47 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r48 = 0
            r45 = r2
            r46 = r4
            r50 = r6
            java.lang.Object r5 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x0cf6:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x004d }
            r2 = 0
            java.lang.Object r3 = r5.invoke(r2, r3)     // Catch:{ all -> 0x004d }
            if (r3 == 0) goto L_0x1254
            r2 = 0
            int r4 = android.text.TextUtils.indexOf(r11, r11, r2)
            int r4 = 33 - r4
            byte r4 = (byte) r4
            int r5 = android.graphics.drawable.Drawable.resolveOpacity(r2, r2)
            int r5 = 6 - r5
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]
            java.lang.String r6 = "\u000e\u0010\"\t\u0001\u0012"
            n(r6, r4, r5, r7)
            r4 = r7[r2]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r2 = r4.intern()
            int r4 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r4 = r4 >> 8
            int r4 = r4 + 66
            byte r4 = (byte) r4
            int r5 = android.text.TextUtils.getTrimmedLength(r11)
            int r5 = r5 + 8
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]
            java.lang.String r8 = "\u001d\u0018\t\b\u001b\u001a\u0012\u0004"
            n(r8, r4, r5, r7)
            r4 = 0
            r5 = r7[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.intern()
            java.lang.String[] r2 = new java.lang.String[]{r2, r5}
            r5 = 2
            java.lang.Object[] r7 = new java.lang.Object[r5]     // Catch:{ all -> 0x004d }
            r7[r6] = r2     // Catch:{ all -> 0x004d }
            r7[r4] = r3     // Catch:{ all -> 0x004d }
            r2 = 1111658202(0x42428eda, float:48.639503)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x004d }
            if (r2 != 0) goto L_0x0d92
            r3 = 48
            int r2 = android.text.TextUtils.lastIndexOf(r11, r3, r4)     // Catch:{ all -> 0x004d }
            int r44 = r2 + 25
            int r2 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x004d }
            int r2 = r2 >> 8
            char r2 = (char) r2     // Catch:{ all -> 0x004d }
            double r5 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r4)     // Catch:{ all -> 0x004d }
            r8 = 0
            int r3 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            int r3 = 831 - r3
            byte r5 = (byte) r4     // Catch:{ all -> 0x004d }
            byte r6 = (byte) r5     // Catch:{ all -> 0x004d }
            byte r8 = (byte) r6     // Catch:{ all -> 0x004d }
            r9 = 1
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x004d }
            m(r5, r6, r8, r10)     // Catch:{ all -> 0x004d }
            r5 = r10[r4]     // Catch:{ all -> 0x004d }
            r49 = r5
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            r5 = 2
            java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch:{ all -> 0x004d }
            r6[r4] = r38     // Catch:{ all -> 0x004d }
            java.lang.Class<java.lang.String[]> r4 = java.lang.String[].class
            r5 = 1
            r6[r5] = r4     // Catch:{ all -> 0x004d }
            r47 = -1831220492(0xffffffff92d9caf4, float:-1.3744657E-27)
            r48 = 0
            r45 = r2
            r46 = r3
            r50 = r6
            java.lang.Object r2 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x0d92:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x004d }
            r3 = 0
            java.lang.Object r2 = r2.invoke(r3, r7)     // Catch:{ all -> 0x004d }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x004d }
            long r2 = r2.longValue()     // Catch:{ all -> 0x004d }
            r4 = 369869564(0x160bc2fc, float:1.1289857E-25)
            long r4 = (long) r4
            r6 = 1617066613(0x60627a75, float:6.527794E19)
            int r6 = android.support.v4.media.session.h.i(r6)
            r7 = -813(0xfffffffffffffcd3, float:NaN)
            long r7 = (long) r7
            long r7 = r7 * r4
            r9 = 408(0x198, float:5.72E-43)
            long r9 = (long) r9
            long r9 = r9 * r2
            long r9 = r9 + r7
            r7 = -814(0xfffffffffffffcd2, float:NaN)
            long r7 = (long) r7
            long r12 = r2 ^ r36
            long r14 = r12 | r4
            long r14 = r14 ^ r36
            r39 = r1
            r40 = r2
            long r1 = (long) r6
            long r42 = r4 | r1
            long r42 = r42 ^ r36
            long r14 = r14 | r42
            long r7 = r7 * r14
            long r7 = r7 + r9
            r3 = 407(0x197, float:5.7E-43)
            long r9 = (long) r3
            long r14 = r1 ^ r36
            long r12 = r12 | r14
            long r12 = r12 ^ r36
            long r3 = r4 ^ r36
            long r5 = r3 | r40
            long r5 = r5 ^ r36
            long r12 = r12 | r5
            long r12 = r12 | r42
            long r12 = r12 * r9
            long r12 = r12 + r7
            long r3 = r3 | r1
            long r3 = r3 ^ r36
            long r3 = r3 | r5
            long r1 = r40 | r1
            long r1 = r1 ^ r36
            long r1 = r1 | r3
            long r9 = r9 * r1
            long r9 = r9 + r12
            r1 = -922955921(0xffffffffc8fccf6f, float:-517755.47)
            long r1 = (long) r1
            long r9 = r9 + r1
            r1 = 32
            long r2 = r9 >> r1
            int r1 = (int) r2
            int r2 = android.os.Process.myPid()
            r3 = 1252727286(0x4aab19f6, float:5606651.0)
            r3 = r3 | r2
            int r3 = ~r3
            r4 = 352354312(0x15008008, float:2.5950393E-26)
            r3 = r3 | r4
            int r3 = r3 * -283
            r4 = -1925718398(0xffffffff8d37de82, float:-5.6659063E-31)
            int r3 = r3 + r4
            r4 = 1605081598(0x5fab99fe, float:2.4730387E19)
            r2 = r2 | r4
            int r2 = ~r2
            int r2 = r2 * 283
            int r2 = r2 + r3
            r1 = r1 & r2
            int r2 = (int) r9
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
            long r3 = r3.totalMemory()
            int r4 = (int) r3
            r3 = 1030214489(0x3d67d359, float:0.05659804)
            r3 = r3 | r4
            int r3 = ~r3
            int r5 = ~r4
            r6 = -67371010(0xfffffffffbfbfffe, float:-2.6169173E36)
            r6 = r6 | r5
            int r6 = ~r6
            r3 = r3 | r6
            r6 = 497(0x1f1, float:6.96E-43)
            int r3 = r3 * 497
            r6 = -1015764586(0xffffffffc374a996, float:-244.66245)
            int r3 = r3 + r6
            r6 = 474382929(0x1c468251, float:6.5681135E-22)
            r5 = r5 | r6
            int r5 = ~r5
            r6 = 555831560(0x21215108, float:5.4656166E-19)
            r5 = r5 | r6
            r6 = -67371010(0xfffffffffbfbfffe, float:-2.6169173E36)
            r4 = r4 | r6
            int r4 = ~r4
            r4 = r4 | r5
            r5 = 497(0x1f1, float:6.96E-43)
            int r4 = r4 * 497
            int r4 = r4 + r3
            r2 = r2 & r4
            r1 = r1 | r2
            if (r1 == 0) goto L_0x1254
            int r1 = android.view.KeyEvent.keyCodeFromString(r11)
            int r1 = r1 + 127
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.String r4 = ""
            r5 = 0
            l(r5, r5, r1, r4, r3)
            r1 = 0
            r3 = r3[r1]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = r3.intern()
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch:{ all -> 0x004d }
            r4[r1] = r3     // Catch:{ all -> 0x004d }
            r2 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x004d }
            if (r3 != 0) goto L_0x0eb4
            long r2 = android.widget.ExpandableListView.getPackedPositionForGroup(r1)     // Catch:{ all -> 0x004d }
            int r5 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            r2 = 24
            int r44 = r5 + 24
            float r2 = android.util.TypedValue.complexToFloat(r1)     // Catch:{ all -> 0x004d }
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            r5 = 52382(0xcc9e, float:7.3403E-41)
            int r2 = r2 + r5
            char r2 = (char) r2     // Catch:{ all -> 0x004d }
            float r5 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x004d }
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            int r3 = 1923 - r5
            byte r5 = (byte) r1     // Catch:{ all -> 0x004d }
            byte[] r1 = $$a     // Catch:{ all -> 0x004d }
            int r1 = r1.length     // Catch:{ all -> 0x004d }
            byte r1 = (byte) r1     // Catch:{ all -> 0x004d }
            r6 = 4
            int r7 = r1 + -4
            byte r6 = (byte) r7     // Catch:{ all -> 0x004d }
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x004d }
            m(r5, r1, r6, r8)     // Catch:{ all -> 0x004d }
            r1 = 0
            r5 = r8[r1]     // Catch:{ all -> 0x004d }
            r49 = r5
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            java.lang.Class[] r5 = new java.lang.Class[r7]     // Catch:{ all -> 0x004d }
            r5[r1] = r38     // Catch:{ all -> 0x004d }
            r47 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r48 = 0
            r45 = r2
            r46 = r3
            r50 = r5
            java.lang.Object r3 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x0eb4:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x004d }
            r1 = 0
            java.lang.Object r2 = r3.invoke(r1, r4)     // Catch:{ all -> 0x004d }
            int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()
            int r3 = r3 >> 16
            int r3 = 127 - r3
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]
            java.lang.String r6 = ""
            l(r1, r1, r3, r6, r5)
            r1 = 0
            r3 = r5[r1]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = r3.intern()
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x004d }
            r5[r1] = r3     // Catch:{ all -> 0x004d }
            r1 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r3 != 0) goto L_0x0f24
            r1 = 48
            int r3 = android.text.TextUtils.indexOf(r11, r1)     // Catch:{ all -> 0x004d }
            int r44 = 23 - r3
            int r1 = android.os.Process.myTid()     // Catch:{ all -> 0x004d }
            int r1 = r1 >> 22
            r3 = 52382(0xcc9e, float:7.3403E-41)
            int r1 = r1 + r3
            char r1 = (char) r1     // Catch:{ all -> 0x004d }
            r3 = 0
            int r4 = android.graphics.ImageFormat.getBitsPerPixel(r3)     // Catch:{ all -> 0x004d }
            int r4 = r4 + 1924
            byte r6 = (byte) r3     // Catch:{ all -> 0x004d }
            byte[] r3 = $$a     // Catch:{ all -> 0x004d }
            int r3 = r3.length     // Catch:{ all -> 0x004d }
            byte r3 = (byte) r3     // Catch:{ all -> 0x004d }
            r7 = 4
            int r8 = r3 + -4
            byte r7 = (byte) r8     // Catch:{ all -> 0x004d }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004d }
            m(r6, r3, r7, r9)     // Catch:{ all -> 0x004d }
            r3 = 0
            r6 = r9[r3]     // Catch:{ all -> 0x004d }
            r49 = r6
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            java.lang.Class[] r6 = new java.lang.Class[r8]     // Catch:{ all -> 0x004d }
            r6[r3] = r38     // Catch:{ all -> 0x004d }
            r47 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r48 = 0
            r45 = r1
            r46 = r4
            r50 = r6
            java.lang.Object r3 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x0f24:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x004d }
            r1 = 0
            java.lang.Object r3 = r3.invoke(r1, r5)     // Catch:{ all -> 0x004d }
            if (r2 == 0) goto L_0x102b
            r1 = 2
            java.lang.Object[] r4 = new java.lang.Object[r1]     // Catch:{ all -> 0x004d }
            r1 = 42
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004d }
            r1 = 1
            r4[r1] = r5     // Catch:{ all -> 0x004d }
            r1 = 0
            r4[r1] = r2     // Catch:{ all -> 0x004d }
            r2 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x004d }
            if (r5 != 0) goto L_0x0f89
            int r2 = android.view.View.MeasureSpec.getSize(r1)     // Catch:{ all -> 0x004d }
            r5 = 24
            int r44 = 24 - r2
            int r2 = android.view.View.MeasureSpec.getMode(r1)     // Catch:{ all -> 0x004d }
            char r2 = (char) r2     // Catch:{ all -> 0x004d }
            int r5 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x004d }
            int r5 = r5 >> 8
            int r5 = r5 + 689
            byte r6 = (byte) r1     // Catch:{ all -> 0x004d }
            byte[] r1 = $$a     // Catch:{ all -> 0x004d }
            int r1 = r1.length     // Catch:{ all -> 0x004d }
            byte r1 = (byte) r1     // Catch:{ all -> 0x004d }
            r7 = 4
            int r8 = r1 + -4
            byte r7 = (byte) r8     // Catch:{ all -> 0x004d }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004d }
            m(r6, r1, r7, r9)     // Catch:{ all -> 0x004d }
            r1 = 0
            r6 = r9[r1]     // Catch:{ all -> 0x004d }
            r49 = r6
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            r6 = 2
            java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch:{ all -> 0x004d }
            r7[r1] = r38     // Catch:{ all -> 0x004d }
            java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004d }
            r6 = 1
            r7[r6] = r1     // Catch:{ all -> 0x004d }
            r47 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r48 = 0
            r45 = r2
            r46 = r5
            r50 = r7
            java.lang.Object r5 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x0f89:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x004d }
            r1 = 0
            java.lang.Object r2 = r5.invoke(r1, r4)     // Catch:{ all -> 0x004d }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x004d }
            long r1 = r2.longValue()     // Catch:{ all -> 0x004d }
            r4 = 518684822(0x1eea8096, float:2.4828896E-20)
            long r4 = (long) r4
            int r6 = android.support.v4.media.session.h.h()
            r7 = 610(0x262, float:8.55E-43)
            long r7 = (long) r7
            r9 = 306(0x132, float:4.29E-43)
            long r9 = (long) r9
            long r12 = r9 * r4
            long r12 = r12 + r7
            long r9 = r9 * r1
            long r9 = r9 + r12
            r7 = 305(0x131, float:4.27E-43)
            long r7 = (long) r7
            long r12 = r4 | r1
            long r12 = r12 ^ r36
            long r14 = (long) r6
            long r40 = r4 | r14
            long r40 = r40 ^ r36
            long r12 = r12 | r40
            long r12 = r12 * r7
            long r12 = r12 + r9
            long r1 = r1 ^ r36
            long r9 = r14 ^ r36
            long r4 = r4 | r9
            long r4 = r4 ^ r36
            long r1 = r1 | r4
            long r7 = r7 * r1
            long r7 = r7 + r12
            r1 = 1118962725(0x42b20425, float:89.008095)
            long r1 = (long) r1
            long r7 = r7 + r1
            r1 = 32
            long r4 = r7 >> r1
            int r1 = (int) r4
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r4 = r2.freeMemory()
            int r2 = (int) r4
            int r2 = ~r2
            r4 = 844474335(0x3255a7df, float:1.2436401E-8)
            r2 = r2 | r4
            int r2 = ~r2
            r4 = 268501524(0x10010214, float:2.5442365E-29)
            r4 = r4 | r2
            int r4 = r4 * -970
            r5 = -457178556(0xffffffffe4c00244, float:-2.8335505E22)
            int r4 = r4 + r5
            r5 = 575972811(0x2254a5cb, float:2.8819128E-18)
            r2 = r2 | r5
            int r2 = r2 * 970
            int r2 = r2 + r4
            r1 = r1 & r2
            int r2 = (int) r7
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            int r4 = r4.getPriority()
            int r5 = ~r4
            r6 = -1778809083(0xffffffff95f98705, float:-1.0078332E-25)
            r6 = r6 | r5
            int r6 = ~r6
            r7 = 1074147418(0x4006305a, float:2.0967011)
            r6 = r6 | r7
            int r6 = r6 * 168
            r7 = -501357939(0xffffffffe21de28d, float:-7.281159E20)
            int r6 = r6 + r7
            r7 = -1074147419(0xffffffffbff9cfa5, float:-1.9516493)
            r7 = r7 | r4
            int r7 = ~r7
            int r7 = r7 * 168
            int r7 = r7 + r6
            r6 = -1078931804(0xffffffffbfb0cea4, float:-1.3813062)
            r5 = r5 | r6
            int r5 = ~r5
            r6 = 4784385(0x490101, float:6.704351E-39)
            r5 = r5 | r6
            r6 = -704661665(0xffffffffd5ffb75f, float:-3.51453797E13)
            r4 = r4 | r6
            int r4 = ~r4
            r4 = r4 | r5
            int r4 = r4 * 168
            int r4 = r4 + r7
            r2 = r2 & r4
            r1 = r1 | r2
            r2 = 477111747(0x1c7025c3, float:7.9458145E-22)
            if (r1 == r2) goto L_0x1134
        L_0x102b:
            if (r3 == 0) goto L_0x1254
            r1 = 2
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x004d }
            r1 = 42
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004d }
            r4 = 1
            r2[r4] = r1     // Catch:{ all -> 0x004d }
            r1 = 0
            r2[r1] = r3     // Catch:{ all -> 0x004d }
            r3 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x004d }
            if (r3 != 0) goto L_0x1089
            r4 = 48
            int r3 = android.text.TextUtils.lastIndexOf(r11, r4, r1, r1)     // Catch:{ all -> 0x004d }
            int r44 = r3 + 25
            int r3 = android.text.TextUtils.indexOf(r11, r11, r1)     // Catch:{ all -> 0x004d }
            char r3 = (char) r3     // Catch:{ all -> 0x004d }
            int r4 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x004d }
            int r4 = r4 >> 16
            int r4 = r4 + 689
            byte r5 = (byte) r1     // Catch:{ all -> 0x004d }
            byte[] r1 = $$a     // Catch:{ all -> 0x004d }
            int r1 = r1.length     // Catch:{ all -> 0x004d }
            byte r1 = (byte) r1     // Catch:{ all -> 0x004d }
            r6 = 4
            int r7 = r1 + -4
            byte r6 = (byte) r7     // Catch:{ all -> 0x004d }
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x004d }
            m(r5, r1, r6, r8)     // Catch:{ all -> 0x004d }
            r1 = 0
            r5 = r8[r1]     // Catch:{ all -> 0x004d }
            r49 = r5
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            r5 = 2
            java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch:{ all -> 0x004d }
            r6[r1] = r38     // Catch:{ all -> 0x004d }
            java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004d }
            r5 = 1
            r6[r5] = r1     // Catch:{ all -> 0x004d }
            r47 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r48 = 0
            r45 = r3
            r46 = r4
            r50 = r6
            java.lang.Object r3 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x1089:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x004d }
            r1 = 0
            java.lang.Object r2 = r3.invoke(r1, r2)     // Catch:{ all -> 0x004d }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x004d }
            long r1 = r2.longValue()     // Catch:{ all -> 0x004d }
            r3 = 352851697(0x150816f1, float:2.748308E-26)
            long r3 = (long) r3
            java.lang.Thread r5 = java.lang.Thread.currentThread()
            long r5 = r5.getId()
            int r6 = (int) r5
            r5 = -575(0xfffffffffffffdc1, float:NaN)
            long r7 = (long) r5
            long r9 = r7 * r3
            long r7 = r7 * r1
            long r7 = r7 + r9
            r5 = 576(0x240, float:8.07E-43)
            long r9 = (long) r5
            long r12 = r3 ^ r36
            long r14 = r1 ^ r36
            long r30 = r12 | r14
            long r30 = r30 ^ r36
            long r5 = (long) r6
            long r40 = r14 | r5
            long r40 = r40 ^ r36
            long r40 = r30 | r40
            long r40 = r40 * r9
            long r40 = r40 + r7
            long r1 = r1 | r12
            long r1 = r1 ^ r36
            long r5 = r5 ^ r36
            long r5 = r5 | r14
            long r3 = r3 | r5
            long r3 = r3 ^ r36
            long r1 = r1 | r3
            long r1 = r1 * r9
            long r1 = r1 + r40
            long r9 = r9 * r30
            long r9 = r9 + r1
            r1 = 1284795850(0x4c946dca, float:7.7819472E7)
            long r1 = (long) r1
            long r9 = r9 + r1
            r1 = 32
            long r2 = r9 >> r1
            int r1 = (int) r2
            int r2 = android.support.v4.media.session.h.h()
            r3 = 1090850948(0x41051084, float:8.316532)
            r4 = r2 | r3
            int r4 = r4 * 988
            r5 = -490752650(0xffffffffe2bfb576, float:-1.7682019E21)
            int r4 = r4 + r5
            int r5 = ~r2
            r6 = -888171881(0xffffffffcb0f9297, float:-9409175.0)
            r6 = r6 | r5
            int r6 = ~r6
            r7 = 9453824(0x904100, float:1.3247629E-38)
            r6 = r6 | r7
            int r6 = r6 * -1976
            int r6 = r6 + r4
            r4 = 1969569004(0x75653cec, float:2.9059366E32)
            r2 = r2 | r4
            int r2 = ~r2
            r2 = r2 | r3
            r3 = -1969569005(0xffffffff8a9ac313, float:-1.490304E-32)
            r3 = r3 | r5
            int r3 = ~r3
            r2 = r2 | r3
            int r2 = r2 * 988
            int r2 = r2 + r6
            r1 = r1 & r2
            int r2 = (int) r9
            r3 = 1209109178(0x48118aba, float:149034.9)
            int r3 = android.support.v4.media.session.h.i(r3)
            int r4 = ~r3
            r5 = -1342424857(0xffffffffaffc38e7, float:-4.5878965E-10)
            r6 = r5 | r4
            int r6 = ~r6
            int r6 = r6 * 979
            r7 = 319507412(0x130b4bd4, float:1.7581653E-27)
            int r6 = r6 + r7
            r7 = 1515316029(0x5a51e33d, float:1.47695303E16)
            r8 = r7 | r3
            int r8 = r8 * -979
            int r8 = r8 + r6
            r3 = r3 | r5
            int r3 = ~r3
            r4 = r4 | r7
            int r4 = ~r4
            r3 = r3 | r4
            int r3 = r3 * 979
            int r3 = r3 + r8
            r2 = r2 & r3
            r1 = r1 | r2
            r2 = 477111747(0x1c7025c3, float:7.9458145E-22)
            if (r1 != r2) goto L_0x1254
        L_0x1134:
            r1 = 0
            r2 = 0
        L_0x1136:
            r3 = 28
            if (r1 >= r3) goto L_0x1248
            r3 = r39[r1]
            int r4 = android.view.ViewConfiguration.getKeyRepeatTimeout()
            int r4 = r4 >> 16
            int r4 = r4 + 127
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            java.lang.String r7 = ""
            r8 = 0
            l(r8, r8, r4, r7, r6)
            r4 = 0
            r6 = r6[r4]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r6 = r6.intern()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            java.lang.String r3 = r6.concat(r3)
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x004d }
            r6[r4] = r3     // Catch:{ all -> 0x004d }
            r3 = 438109553(0x1a1d0571, float:3.2471235E-23)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x004d }
            if (r3 != 0) goto L_0x11ab
            int r3 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x004d }
            int r3 = r3 >> 16
            int r44 = r3 + 23
            long r7 = android.widget.ExpandableListView.getPackedPositionForChild(r4, r4)     // Catch:{ all -> 0x004d }
            int r3 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
            int r3 = r3 + 24220
            char r3 = (char) r3     // Catch:{ all -> 0x004d }
            long r7 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x004d }
            int r5 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
            int r5 = r5 + 2018
            byte r7 = (byte) r4     // Catch:{ all -> 0x004d }
            r8 = 3
            int r10 = r7 + 3
            byte r9 = (byte) r10     // Catch:{ all -> 0x004d }
            int r10 = r9 + -3
            byte r8 = (byte) r10     // Catch:{ all -> 0x004d }
            r10 = 1
            java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x004d }
            m(r7, r9, r8, r12)     // Catch:{ all -> 0x004d }
            r7 = r12[r4]     // Catch:{ all -> 0x004d }
            r49 = r7
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            java.lang.Class[] r7 = new java.lang.Class[r10]     // Catch:{ all -> 0x004d }
            r7[r4] = r38     // Catch:{ all -> 0x004d }
            r47 = -897171105(0xffffffffca86415f, float:-4399279.5)
            r48 = 0
            r45 = r3
            r46 = r5
            r50 = r7
            java.lang.Object r3 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x11ab:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x004d }
            r4 = 0
            java.lang.Object r3 = r3.invoke(r4, r6)     // Catch:{ all -> 0x004d }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x004d }
            long r3 = r3.longValue()     // Catch:{ all -> 0x004d }
            r5 = 764945022(0x2d98227e, float:1.7295717E-11)
            long r5 = (long) r5
            java.lang.Runtime r7 = java.lang.Runtime.getRuntime()
            long r7 = r7.maxMemory()
            int r8 = (int) r7
            r7 = -947(0xfffffffffffffc4d, float:NaN)
            long r9 = (long) r7
            long r9 = r9 * r5
            r7 = 949(0x3b5, float:1.33E-42)
            long r12 = (long) r7
            long r12 = r12 * r3
            long r12 = r12 + r9
            r7 = -948(0xfffffffffffffc4c, float:NaN)
            long r9 = (long) r7
            long r14 = r5 ^ r36
            long r3 = r3 ^ r36
            long r7 = (long) r8
            long r30 = r3 | r7
            long r30 = r30 ^ r36
            long r30 = r14 | r30
            long r30 = r30 * r9
            long r30 = r30 + r12
            long r12 = r14 | r3
            long r7 = r7 ^ r36
            long r7 = r7 | r12
            long r7 = r7 ^ r36
            long r9 = r9 * r7
            long r9 = r9 + r30
            r7 = 948(0x3b4, float:1.328E-42)
            long r7 = (long) r7
            long r3 = r3 | r5
            long r7 = r7 * r3
            long r7 = r7 + r9
            r3 = -1063053650(0xffffffffc0a316ae, float:-5.0965185)
            long r3 = (long) r3
            long r7 = r7 + r3
            r3 = 32
            long r4 = r7 >> r3
            int r3 = (int) r4
            r4 = 71013970(0x43b9652, float:2.2050768E-36)
            int r4 = android.support.v4.media.session.h.i(r4)
            int r4 = ~r4
            r5 = -751827140(0xffffffffd330073c, float:-7.5603562E11)
            r6 = r4 | r5
            int r6 = ~r6
            r9 = 746958977(0x2c85b081, float:3.7996832E-12)
            r6 = r6 | r9
            int r6 = r6 * -160
            r9 = 724836554(0x2b3420ca, float:6.399435E-13)
            int r6 = r6 + r9
            r9 = 2105913745(0x7d85b191, float:2.2213663E37)
            r4 = r4 | r9
            int r4 = ~r4
            r4 = r4 | r5
            int r4 = r4 * 160
            int r4 = r4 + r6
            r3 = r3 & r4
            int r4 = (int) r7
            int r5 = android.os.Process.myPid()
            int r5 = ~r5
            r6 = 1416654602(0x54706f0a, float:4.13062031E12)
            r5 = r5 | r6
            int r5 = ~r5
            r6 = 1065984(0x104400, float:1.493762E-39)
            r6 = r6 | r5
            int r6 = r6 * -374
            r7 = 2107253177(0x7d9a21b9, float:2.5609526E37)
            int r6 = r6 + r7
            r7 = 1415588618(0x54602b0a, float:3.851179E12)
            r5 = r5 | r7
            int r5 = r5 * 374
            int r5 = r5 + r6
            r4 = r4 & r5
            r3 = r3 | r4
            if (r3 != 0) goto L_0x1242
            r3 = 0
            goto L_0x1243
        L_0x1242:
            r3 = 1
        L_0x1243:
            int r2 = r2 + r3
            r3 = 1
            int r1 = r1 + r3
            goto L_0x1136
        L_0x1248:
            double r1 = (double) r2
            r3 = 4627786387095237427(0x4039333333333333, double:25.2)
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 < 0) goto L_0x1254
            r1 = 1
            goto L_0x1255
        L_0x1254:
            r1 = 0
        L_0x1255:
            if (r1 == 0) goto L_0x12b2
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r3 = new int[r2]
            r4 = 2
            r1[r4] = r3
            int[] r4 = new int[r2]
            r2 = 3
            r1[r2] = r4
            int[] r4 = (int[]) r4
            r2 = 0
            r4[r2] = r2
            int[] r3 = (int[]) r3
            r4 = 261(0x105, float:3.66E-43)
            r3[r2] = r4
            r3 = 0
            r1[r2] = r3
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r2 = r2.maxMemory()
            int r3 = (int) r2
            int r2 = ~r3
            r3 = 995923599(0x3b5c968f, float:0.0033659076)
            r2 = r2 | r3
            int r2 = ~r2
            r3 = 672667143(0x28181607, float:8.442471E-15)
            r3 = r3 | r2
            int r3 = r3 * -374
            r4 = 2084413441(0x7c3da001, float:3.9383575E36)
            int r3 = r3 + r4
            r4 = 323256456(0x13448088, float:2.4802049E-27)
            r2 = r2 | r4
            r4 = 374(0x176, float:5.24E-43)
            r5 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            int r2 = android.support.v4.media.session.h.k(r2, r4, r3, r5)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            r3 = 17
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            r3 = 5
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r3 = 1
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x12b2:
            r3 = 1
            r4 = 0
            int r1 = android.view.KeyEvent.getDeadChar(r4, r4)
            int r1 = 127 - r1
            java.lang.Object[] r2 = new java.lang.Object[r3]
            java.lang.String r5 = " "
            r6 = 0
            l(r6, r6, r1, r5, r2)
            r1 = r2[r4]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch:{ all -> 0x004d }
            r2[r4] = r1     // Catch:{ all -> 0x004d }
            r1 = -310384837(0xffffffffed7fe73b, float:-4.9498886E27)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r1 != 0) goto L_0x1312
            int r1 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x004d }
            int r1 = r1 >> 16
            r3 = 24
            int r44 = r1 + 24
            int r1 = android.os.Process.getThreadPriority(r4)     // Catch:{ all -> 0x004d }
            int r1 = r1 + 20
            int r1 = r1 >> 6
            char r1 = (char) r1     // Catch:{ all -> 0x004d }
            int r3 = android.graphics.ImageFormat.getBitsPerPixel(r4)     // Catch:{ all -> 0x004d }
            int r3 = 592 - r3
            byte r5 = (byte) r4     // Catch:{ all -> 0x004d }
            byte r6 = (byte) r5     // Catch:{ all -> 0x004d }
            byte r7 = (byte) r6     // Catch:{ all -> 0x004d }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004d }
            m(r5, r6, r7, r9)     // Catch:{ all -> 0x004d }
            r5 = r9[r4]     // Catch:{ all -> 0x004d }
            r49 = r5
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            java.lang.Class[] r5 = new java.lang.Class[r8]     // Catch:{ all -> 0x004d }
            r5[r4] = r38     // Catch:{ all -> 0x004d }
            r47 = 1038394133(0x3de4a315, float:0.11163918)
            r48 = 0
            r45 = r1
            r46 = r3
            r50 = r5
            java.lang.Object r1 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x1312:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004d }
            r3 = 0
            java.lang.Object r1 = r1.invoke(r3, r2)     // Catch:{ all -> 0x004d }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004d }
            long r1 = r1.longValue()     // Catch:{ all -> 0x004d }
            r3 = -1248157293(0xffffffffb59aa193, float:-1.1520918E-6)
            long r3 = (long) r3
            java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
            long r5 = r5.maxMemory()
            int r6 = (int) r5
            r5 = -129(0xffffffffffffff7f, float:NaN)
            long r7 = (long) r5
            long r7 = r7 * r3
            r5 = 131(0x83, float:1.84E-43)
            long r9 = (long) r5
            long r9 = r9 * r1
            long r9 = r9 + r7
            r5 = 130(0x82, float:1.82E-43)
            long r7 = (long) r5
            long r13 = r1 ^ r36
            long r5 = (long) r6
            long r30 = r5 ^ r36
            long r30 = r13 | r30
            long r30 = r30 | r3
            long r30 = r30 ^ r36
            long r30 = r30 * r7
            long r30 = r30 + r9
            r9 = -260(0xfffffffffffffefc, float:NaN)
            long r9 = (long) r9
            long r13 = r13 | r3
            long r39 = r13 ^ r36
            long r9 = r9 * r39
            long r9 = r9 + r30
            long r3 = r3 ^ r36
            long r1 = r1 | r3
            long r1 = r1 ^ r36
            long r3 = r13 | r5
            long r3 = r3 ^ r36
            long r1 = r1 | r3
            long r7 = r7 * r1
            long r7 = r7 + r9
            r1 = 1415086153(0x54588049, float:3.71946081E12)
            long r1 = (long) r1
            long r7 = r7 + r1
            r1 = 32
            long r2 = r7 >> r1
            int r1 = (int) r2
            long r2 = android.os.Process.getElapsedCpuTime()
            int r3 = (int) r2
            r2 = -1003985677(0xffffffffc42864f3, float:-673.57733)
            r4 = r2 | r3
            int r4 = ~r4
            r5 = 433232396(0x19d29a0c, float:2.177571E-23)
            r4 = r4 | r5
            int r4 = r4 * 336
            r5 = 501358106(0x1de21e1a, float:5.9852826E-21)
            int r4 = r4 + r5
            r5 = 433240734(0x19d2ba9e, float:2.1788865E-23)
            r6 = r5 | r3
            int r6 = ~r6
            r9 = -1003994015(0xffffffffc4284461, float:-673.0684)
            r6 = r6 | r9
            int r6 = r6 * -168
            int r6 = r6 + r4
            int r3 = ~r3
            r3 = r3 | r5
            int r3 = ~r3
            r2 = r2 | r3
            int r2 = r2 * 168
            int r2 = r2 + r6
            r1 = r1 & r2
            int r2 = (int) r7
            int r3 = android.os.Process.myTid()
            int r3 = ~r3
            r4 = -89279188(0xfffffffffaadb52c, float:-4.5097098E35)
            r3 = r3 | r4
            int r4 = r3 * 495
            r5 = -1276353556(0xffffffffb3ec63ec, float:-1.1007782E-7)
            int r4 = r4 + r5
            r5 = -1431980760(0xffffffffaaa5b528, float:-2.943559E-13)
            int r3 = ~r3
            r3 = r3 | r5
            int r3 = r3 * 495
            int r3 = r3 + r4
            r2 = r2 & r3
            r1 = r1 | r2
            long r1 = (long) r1
            r3 = 0
            int r4 = android.view.Gravity.getAbsoluteGravity(r3, r3)
            int r4 = r4 + 127
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            java.lang.String r7 = ""
            r8 = 0
            l(r8, r8, r4, r7, r6)
            r4 = r6[r3]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.intern()
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x004d }
            r6[r3] = r4     // Catch:{ all -> 0x004d }
            r4 = -310384837(0xffffffffed7fe73b, float:-4.9498886E27)
            java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x004d }
            if (r4 != 0) goto L_0x140c
            long r4 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x004d }
            r7 = -1
            int r9 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            int r44 = 25 - r9
            int r4 = android.view.View.getDefaultSize(r3, r3)     // Catch:{ all -> 0x004d }
            char r4 = (char) r4     // Catch:{ all -> 0x004d }
            int r5 = android.graphics.Color.rgb(r3, r3, r3)     // Catch:{ all -> 0x004d }
            r7 = -16776623(0xffffffffff000251, float:-1.7015321E38)
            int r46 = r7 - r5
            byte r5 = (byte) r3     // Catch:{ all -> 0x004d }
            byte r7 = (byte) r5     // Catch:{ all -> 0x004d }
            byte r8 = (byte) r7     // Catch:{ all -> 0x004d }
            r9 = 1
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x004d }
            m(r5, r7, r8, r10)     // Catch:{ all -> 0x004d }
            r5 = r10[r3]     // Catch:{ all -> 0x004d }
            r49 = r5
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            java.lang.Class[] r5 = new java.lang.Class[r9]     // Catch:{ all -> 0x004d }
            r5[r3] = r38     // Catch:{ all -> 0x004d }
            r47 = 1038394133(0x3de4a315, float:0.11163918)
            r48 = 0
            r45 = r4
            r50 = r5
            java.lang.Object r4 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x140c:
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x004d }
            r3 = 0
            java.lang.Object r4 = r4.invoke(r3, r6)     // Catch:{ all -> 0x004d }
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x004d }
            long r3 = r4.longValue()     // Catch:{ all -> 0x004d }
            r5 = -1130256922(0xffffffffbca1a5e6, float:-0.019732427)
            long r5 = (long) r5
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            int r7 = r7.getPriority()
            r8 = 221(0xdd, float:3.1E-43)
            long r8 = (long) r8
            long r8 = r8 * r5
            r10 = -219(0xffffffffffffff25, float:NaN)
            long r13 = (long) r10
            long r13 = r13 * r3
            long r13 = r13 + r8
            r8 = 220(0xdc, float:3.08E-43)
            long r8 = (long) r8
            long r30 = r5 ^ r36
            long r39 = r3 ^ r36
            long r30 = r30 | r39
            long r30 = r30 ^ r36
            r39 = r13
            long r12 = (long) r7
            long r14 = r12 ^ r36
            long r41 = r14 | r5
            long r41 = r41 | r3
            long r41 = r41 ^ r36
            long r30 = r30 | r41
            long r30 = r30 * r8
            long r30 = r30 + r39
            r7 = -440(0xfffffffffffffe48, float:NaN)
            r39 = r11
            long r10 = (long) r7
            long r14 = r14 | r3
            long r14 = r14 ^ r36
            long r14 = r14 | r5
            long r10 = r10 * r14
            long r10 = r10 + r30
            long r3 = r3 | r5
            long r3 = r3 | r12
            long r8 = r8 * r3
            long r8 = r8 + r10
            r3 = 1297185782(0x4d517bf6, float:2.19660128E8)
            long r3 = (long) r3
            long r8 = r8 + r3
            r3 = 32
            long r4 = r8 >> r3
            int r3 = (int) r4
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            long r4 = r4.getId()
            int r5 = (int) r4
            int r4 = ~r5
            r5 = 225748145(0xd74a4b1, float:7.5386545E-31)
            r6 = r4 | r5
            int r6 = ~r6
            r7 = -1299559674(0xffffffffb28a4b06, float:-1.6099431E-8)
            r6 = r6 | r7
            int r6 = r6 * -160
            r7 = -2093856054(0xffffffff83324aca, float:-5.2395352E-37)
            int r6 = r6 + r7
            r7 = -1211478266(0xffffffffb7ca4f06, float:-2.4117075E-5)
            r4 = r4 | r7
            int r4 = ~r4
            r4 = r4 | r5
            int r4 = r4 * 160
            int r4 = r4 + r6
            r3 = r3 & r4
            int r4 = (int) r8
            int r5 = java.lang.Thread.activeCount()
            int r6 = ~r5
            r7 = 854075341(0x32e827cd, float:2.7026454E-8)
            r6 = r6 | r7
            int r6 = ~r6
            r8 = -2012063694(0xffffffff88125832, float:-4.403895E-34)
            r6 = r6 | r8
            int r6 = r6 * 529
            r8 = -1520785380(0xffffffffa55aa81c, float:-1.8965444E-16)
            int r6 = r6 + r8
            r5 = r5 | r7
            int r5 = ~r5
            r7 = -2003665545(0xffffffff88927d77, float:-8.816552E-34)
            r5 = r5 | r7
            int r5 = r5 * 529
            int r5 = r5 + r6
            r4 = r4 & r5
            r3 = r3 | r4
            long r3 = (long) r3
            int r5 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            if (r5 <= 0) goto L_0x14c6
            int r5 = (r3 > r20 ? 1 : (r3 == r20 ? 0 : -1))
            if (r5 <= 0) goto L_0x14c6
            int r5 = f9726i
            int r5 = r5 + 101
            int r5 = r5 % 128
            f9724g = r5
            r5 = 3
            long r3 = r3 - r5
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 >= 0) goto L_0x14c6
            r1 = 1
            goto L_0x14c7
        L_0x14c6:
            r1 = 0
        L_0x14c7:
            if (r1 == 0) goto L_0x14cc
            r1 = 93
            goto L_0x14ce
        L_0x14cc:
            r1 = 95
        L_0x14ce:
            r2 = 93
            if (r1 == r2) goto L_0x3663
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r20)
            int r1 = 126 - r1
            r2 = 1
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.String r4 = " "
            r5 = 0
            l(r5, r5, r1, r4, r3)
            r1 = 0
            r3 = r3[r1]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = r3.intern()
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch:{ all -> 0x004d }
            r4[r1] = r3     // Catch:{ all -> 0x004d }
            r1 = -310384837(0xffffffffed7fe73b, float:-4.9498886E27)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r1 != 0) goto L_0x152a
            float r1 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x004d }
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            int r5 = r1 + 23
            long r1 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x004d }
            int r3 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            r1 = 1
            int r2 = 1 - r3
            char r6 = (char) r2     // Catch:{ all -> 0x004d }
            r2 = 0
            int r3 = android.graphics.Color.argb(r2, r2, r2, r2)     // Catch:{ all -> 0x004d }
            int r7 = 593 - r3
            byte r3 = (byte) r2     // Catch:{ all -> 0x004d }
            byte r8 = (byte) r3     // Catch:{ all -> 0x004d }
            byte r9 = (byte) r8     // Catch:{ all -> 0x004d }
            java.lang.Object[] r10 = new java.lang.Object[r1]     // Catch:{ all -> 0x004d }
            m(r3, r8, r9, r10)     // Catch:{ all -> 0x004d }
            r3 = r10[r2]     // Catch:{ all -> 0x004d }
            r10 = r3
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x004d }
            java.lang.Class[] r11 = new java.lang.Class[r1]     // Catch:{ all -> 0x004d }
            r11[r2] = r38     // Catch:{ all -> 0x004d }
            r8 = 1038394133(0x3de4a315, float:0.11163918)
            r9 = 0
            java.lang.Object r1 = com.facetec.sdk.jf.c(r5, r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x004d }
        L_0x152a:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004d }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r4)     // Catch:{ all -> 0x004d }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004d }
            long r1 = r1.longValue()     // Catch:{ all -> 0x004d }
            r3 = -119736458(0xfffffffff8dcf776, float:-3.5853888E34)
            long r3 = (long) r3
            int r5 = android.os.Process.myUid()
            r6 = -115(0xffffffffffffff8d, float:NaN)
            long r6 = (long) r6
            long r8 = r6 * r3
            long r6 = r6 * r1
            long r6 = r6 + r8
            r8 = -116(0xffffffffffffff8c, float:NaN)
            long r8 = (long) r8
            long r10 = (long) r5
            long r12 = r10 ^ r36
            long r12 = r12 | r3
            long r12 = r12 | r1
            long r12 = r12 ^ r36
            long r8 = r8 * r12
            long r8 = r8 + r6
            r5 = 116(0x74, float:1.63E-43)
            long r5 = (long) r5
            long r12 = r3 | r10
            long r12 = r12 * r5
            long r12 = r12 + r8
            long r3 = r3 ^ r36
            long r1 = r1 ^ r36
            long r3 = r3 | r1
            long r3 = r3 ^ r36
            long r1 = r1 | r10
            long r1 = r1 ^ r36
            long r1 = r1 | r3
            long r5 = r5 * r1
            long r5 = r5 + r12
            r1 = 286665318(0x11162a66, float:1.1845979E-28)
            long r1 = (long) r1
            long r5 = r5 + r1
            r1 = 32
            long r2 = r5 >> r1
            int r1 = (int) r2
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r2 = r2.totalMemory()
            int r3 = (int) r2
            int r2 = ~r3
            r4 = -1436828245(0xffffffffaa5bbdab, float:-1.9516912E-13)
            r2 = r2 | r4
            int r2 = r2 * 1444
            r4 = -1153123274(0xffffffffbb44bc36, float:-0.003001941)
            int r2 = r2 + r4
            r4 = 1157827007(0x450309bf, float:2096.6091)
            r4 = r4 | r3
            int r4 = ~r4
            r7 = -1437027328(0xffffffffaa58b400, float:-1.9247104E-13)
            r4 = r4 | r7
            r7 = 279399403(0x10a74beb, float:6.5986856E-29)
            r3 = r3 | r7
            int r3 = ~r3
            r3 = r3 | r4
            r4 = -1444(0xfffffffffffffa5c, float:NaN)
            r7 = -1992093464(0xffffffff894310e8, float:-2.348022E-33)
            int r2 = android.support.v4.media.session.h.k(r3, r4, r2, r7)
            r1 = r1 & r2
            int r2 = (int) r5
            int r3 = android.support.v4.media.session.h.h()
            r4 = -39170217(0xfffffffffdaa4f57, float:-2.829759E37)
            r4 = r4 | r3
            int r4 = ~r4
            int r5 = ~r3
            r6 = -17449221(0xfffffffffef5befb, float:-1.6332624E38)
            r6 = r6 | r5
            int r6 = ~r6
            r4 = r4 | r6
            r6 = 497(0x1f1, float:6.96E-43)
            int r4 = r4 * 497
            r6 = -2107510408(0xffffffff8261f178, float:-1.6599687E-37)
            int r4 = r4 + r6
            r6 = 1493845846(0x590a4756, float:2.43262384E15)
            r5 = r5 | r6
            int r5 = ~r5
            r6 = -1533016063(0xffffffffa4a00801, float:-6.94025E-17)
            r5 = r5 | r6
            r6 = -17449221(0xfffffffffef5befb, float:-1.6332624E38)
            r3 = r3 | r6
            int r3 = ~r3
            r3 = r3 | r5
            r5 = 497(0x1f1, float:6.96E-43)
            int r3 = r3 * 497
            int r3 = r3 + r4
            r2 = r2 & r3
            r1 = r1 | r2
            long r1 = (long) r1
            int r3 = android.view.KeyEvent.keyCodeFromString(r39)
            int r3 = r3 + 127
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]
            java.lang.String r6 = "¡"
            r7 = 0
            l(r7, r7, r3, r6, r5)
            r3 = 0
            r5 = r5[r3]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r5 = r5.intern()
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x004d }
            r6[r3] = r5     // Catch:{ all -> 0x004d }
            r3 = -310384837(0xffffffffed7fe73b, float:-4.9498886E27)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x004d }
            if (r3 != 0) goto L_0x1624
            int r3 = android.view.MotionEvent.axisFromString(r39)     // Catch:{ all -> 0x004d }
            int r7 = 23 - r3
            int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x004d }
            int r3 = r3 >> 16
            char r8 = (char) r3     // Catch:{ all -> 0x004d }
            int r3 = android.os.Process.getGidForName(r39)     // Catch:{ all -> 0x004d }
            int r9 = r3 + 594
            r3 = 0
            byte r4 = (byte) r3     // Catch:{ all -> 0x004d }
            byte r5 = (byte) r4     // Catch:{ all -> 0x004d }
            byte r10 = (byte) r5     // Catch:{ all -> 0x004d }
            r11 = 1
            java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x004d }
            m(r4, r5, r10, r12)     // Catch:{ all -> 0x004d }
            r4 = r12[r3]     // Catch:{ all -> 0x004d }
            r12 = r4
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x004d }
            java.lang.Class[] r13 = new java.lang.Class[r11]     // Catch:{ all -> 0x004d }
            r13[r3] = r38     // Catch:{ all -> 0x004d }
            r10 = 1038394133(0x3de4a315, float:0.11163918)
            r11 = 0
            java.lang.Object r3 = com.facetec.sdk.jf.c(r7, r8, r9, r10, r11, r12, r13)     // Catch:{ all -> 0x004d }
        L_0x1624:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x004d }
            r4 = 0
            java.lang.Object r3 = r3.invoke(r4, r6)     // Catch:{ all -> 0x004d }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x004d }
            long r3 = r3.longValue()     // Catch:{ all -> 0x004d }
            r5 = -1313957219(0xffffffffb1ae9a9d, float:-5.081644E-9)
            long r5 = (long) r5
            int r7 = android.os.Process.myPid()
            r8 = -1965(0xfffffffffffff853, float:NaN)
            long r8 = (long) r8
            long r8 = r8 * r5
            r10 = 984(0x3d8, float:1.379E-42)
            long r10 = (long) r10
            long r10 = r10 * r3
            long r10 = r10 + r8
            r8 = 983(0x3d7, float:1.377E-42)
            long r8 = (long) r8
            long r12 = r3 ^ r36
            long r14 = r5 | r12
            long r14 = r14 * r8
            long r14 = r14 + r10
            r10 = -983(0xfffffffffffffc29, float:NaN)
            long r10 = (long) r10
            long r5 = r5 ^ r36
            r30 = r1
            long r1 = (long) r7
            long r1 = r1 ^ r36
            long r12 = r12 | r1
            long r12 = r12 ^ r36
            long r12 = r12 | r5
            long r10 = r10 * r12
            long r10 = r10 + r14
            long r1 = r1 | r5
            long r1 = r1 ^ r36
            long r3 = r3 | r5
            long r3 = r3 ^ r36
            long r1 = r1 | r3
            long r8 = r8 * r1
            long r8 = r8 + r10
            r1 = 1480886079(0x5844873f, float:8.6434063E14)
            long r1 = (long) r1
            long r8 = r8 + r1
            r1 = 32
            long r2 = r8 >> r1
            int r1 = (int) r2
            int r2 = android.support.v4.media.session.h.h()
            r3 = -1111753761(0xffffffffbdbbfbdf, float:-0.091789)
            r3 = r3 | r2
            int r3 = ~r3
            int r3 = r3 * 521
            r4 = 269030264(0x10091378, float:2.7033484E-29)
            int r3 = r3 + r4
            int r2 = ~r2
            r4 = -1111753761(0xffffffffbdbbfbdf, float:-0.091789)
            r2 = r2 | r4
            int r2 = ~r2
            r4 = 135287042(0x8105102, float:4.342865E-34)
            r2 = r2 | r4
            int r2 = r2 * 521
            int r2 = r2 + r3
            r1 = r1 & r2
            int r2 = (int) r8
            int r3 = android.support.v4.media.session.h.h()
            r4 = 1902207091(0x71616073, float:1.1160116E30)
            r4 = r4 | r3
            int r4 = ~r4
            r5 = 464980681(0x1bb70ac9, float:3.028178E-22)
            r4 = r4 | r5
            int r4 = r4 * -366
            r5 = -858212155(0xffffffffccd8b8c5, float:-1.13624616E8)
            int r4 = r4 + r5
            r5 = 2079812347(0x7bf76afb, float:2.5693343E36)
            r3 = r3 | r5
            int r3 = ~r3
            r5 = 287375425(0x11210041, float:1.2700739E-28)
            r3 = r3 | r5
            int r3 = r3 * 366
            int r3 = r3 + r4
            r2 = r2 & r3
            r1 = r1 | r2
            long r1 = (long) r1
            int r3 = (r30 > r20 ? 1 : (r30 == r20 ? 0 : -1))
            if (r3 <= 0) goto L_0x16c4
            int r3 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            if (r3 <= 0) goto L_0x16c4
            r3 = 100
            long r1 = r1 + r3
            int r3 = (r1 > r30 ? 1 : (r1 == r30 ? 0 : -1))
            if (r3 >= 0) goto L_0x16c4
            r1 = 1
            goto L_0x16c5
        L_0x16c4:
            r1 = 0
        L_0x16c5:
            if (r1 == 0) goto L_0x172f
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r3 = new int[r2]
            r4 = 2
            r1[r4] = r3
            int[] r4 = new int[r2]
            r2 = 3
            r1[r2] = r4
            int[] r4 = (int[]) r4
            r2 = 0
            r4[r2] = r2
            int[] r3 = (int[]) r3
            r4 = 248(0xf8, float:3.48E-43)
            r3[r2] = r4
            r3 = 0
            r1[r2] = r3
            int r2 = android.os.Process.myUid()
            r3 = 922222574(0x36f7ffee, float:7.3909678E-6)
            r3 = r3 | r2
            int r3 = r3 * -676
            r4 = 1243934955(0x4a24f0eb, float:2702394.8)
            int r3 = r3 + r4
            int r4 = ~r2
            r5 = 639106918(0x2617ff66, float:5.273478E-16)
            r5 = r5 | r4
            int r5 = ~r5
            r6 = -922222575(0xffffffffc9080011, float:-557057.06)
            r5 = r5 | r6
            int r5 = r5 * 676
            int r5 = r5 + r3
            r3 = 385271534(0x16f6c6ee, float:3.9868986E-25)
            r3 = r3 | r4
            int r3 = ~r3
            r4 = 536951040(0x20013900, float:1.0945585E-19)
            r3 = r3 | r4
            r4 = -283115657(0xffffffffef1fff77, float:-4.9516955E28)
            r2 = r2 | r4
            int r2 = ~r2
            r2 = r2 | r3
            r3 = 676(0x2a4, float:9.47E-43)
            r4 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            int r2 = android.support.v4.media.session.h.k(r2, r3, r5, r4)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            r3 = 17
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            r3 = 5
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r3 = 1
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x172f:
            r1 = r39
            r2 = 48
            r3 = 1
            r4 = 0
            int r5 = android.text.TextUtils.indexOf(r1, r2, r4)
            int r2 = 126 - r5
            java.lang.Object[] r5 = new java.lang.Object[r3]
            java.lang.String r3 = ""
            r6 = 0
            l(r6, r6, r2, r3, r5)
            r2 = r5[r4]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r5 = r2.intern()
            int r2 = android.view.MotionEvent.axisFromString(r1)
            int r2 = r2 + 19
            byte r2 = (byte) r2
            r3 = 48
            int r6 = android.text.TextUtils.indexOf(r1, r3, r4, r4)
            int r6 = r6 + 12
            r3 = 1
            java.lang.Object[] r7 = new java.lang.Object[r3]
            java.lang.String r3 = "\u0004\u001c\u001c\u0015\f\u001d\u001f#\u0007\u0018㘆"
            n(r3, r2, r6, r7)
            r2 = r7[r4]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r6 = r2.intern()
            int r2 = android.view.KeyEvent.normalizeMetaState(r4)
            int r2 = 35 - r2
            byte r2 = (byte) r2
            int r3 = android.view.MotionEvent.axisFromString(r1)
            int r3 = 11 - r3
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]
            java.lang.String r9 = "\u0004\u001c\u001c\u0015\f\u001d\u001f#\u0012\n\u001b\u001f"
            n(r9, r2, r3, r8)
            r2 = r8[r4]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            int r3 = android.view.ViewConfiguration.getScrollDefaultDelay()
            int r3 = r3 >> 16
            int r3 = r3 + 127
            java.lang.Object[] r8 = new java.lang.Object[r7]
            java.lang.String r7 = " "
            r9 = 0
            l(r9, r9, r3, r7, r8)
            r3 = r8[r4]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r8 = r3.intern()
            r3 = 0
            float r4 = android.graphics.PointF.length(r3, r3)
            java.lang.String r7 = "!\u0016\u001b\u001e\u000b\u0019\u0010\u001f\u0007\u0018㙦"
            java.lang.String r9 = ""
            java.lang.String r10 = ""
            int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            int r4 = r4 + 114
            byte r3 = (byte) r4
            r4 = 0
            int r11 = android.text.TextUtils.indexOf(r1, r1, r4, r4)
            int r11 = r11 + 11
            r13 = 1
            java.lang.Object[] r14 = new java.lang.Object[r13]
            n(r7, r3, r11, r14)
            r3 = r14[r4]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r3 = r3.intern()
            long r14 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            int r7 = (r14 > r20 ? 1 : (r14 == r20 ? 0 : -1))
            int r7 = 128 - r7
            java.lang.Object[] r11 = new java.lang.Object[r13]
            r14 = 0
            l(r14, r14, r7, r9, r11)
            r7 = r11[r4]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r11 = r7.intern()
            int r7 = android.view.ViewConfiguration.getEdgeSlop()
            int r7 = r7 >> 16
            int r7 = 127 - r7
            java.lang.Object[] r9 = new java.lang.Object[r13]
            l(r14, r14, r7, r10, r9)
            r7 = r9[r4]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r4 = r7.intern()
            r7 = r2
            r9 = r3
            r10 = r11
            r11 = r4
            java.lang.String[] r2 = new java.lang.String[]{r5, r6, r7, r8, r9, r10, r11}
            r3 = 0
        L_0x17f8:
            r4 = 7
            if (r3 >= r4) goto L_0x1925
            r4 = r2[r3]
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x004d }
            r5 = 0
            r6[r5] = r4     // Catch:{ all -> 0x004d }
            r4 = -1797641616(0xffffffff94da2a70, float:-2.2029113E-26)
            java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x004d }
            if (r4 != 0) goto L_0x1852
            r5 = 0
            float r4 = android.graphics.PointF.length(r5, r5)     // Catch:{ all -> 0x004d }
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            r7 = 24
            int r44 = 24 - r4
            float r4 = android.graphics.PointF.length(r5, r5)     // Catch:{ all -> 0x004d }
            r7 = 65173(0xfe95, float:9.1327E-41)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            int r4 = r4 + r7
            char r4 = (char) r4     // Catch:{ all -> 0x004d }
            r5 = 0
            int r7 = android.graphics.Color.argb(r5, r5, r5, r5)     // Catch:{ all -> 0x004d }
            int r7 = r7 + 713
            byte r8 = (byte) r5     // Catch:{ all -> 0x004d }
            byte[] r5 = $$a     // Catch:{ all -> 0x004d }
            int r5 = r5.length     // Catch:{ all -> 0x004d }
            byte r5 = (byte) r5     // Catch:{ all -> 0x004d }
            r9 = 4
            int r10 = r5 + -4
            byte r9 = (byte) r10     // Catch:{ all -> 0x004d }
            r10 = 1
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x004d }
            m(r8, r5, r9, r11)     // Catch:{ all -> 0x004d }
            r5 = 0
            r8 = r11[r5]     // Catch:{ all -> 0x004d }
            r49 = r8
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            java.lang.Class[] r8 = new java.lang.Class[r10]     // Catch:{ all -> 0x004d }
            r8[r5] = r38     // Catch:{ all -> 0x004d }
            r47 = 1145138782(0x44416e5e, float:773.7245)
            r48 = 0
            r45 = r4
            r46 = r7
            r50 = r8
            java.lang.Object r4 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x1852:
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x004d }
            r5 = 0
            java.lang.Object r4 = r4.invoke(r5, r6)     // Catch:{ all -> 0x004d }
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x004d }
            long r4 = r4.longValue()     // Catch:{ all -> 0x004d }
            r6 = -341426550(0xffffffffeba63e8a, float:-4.0195404E26)
            long r6 = (long) r6
            java.lang.Thread r8 = java.lang.Thread.currentThread()
            int r8 = r8.getPriority()
            r9 = -563(0xfffffffffffffdcd, float:NaN)
            long r9 = (long) r9
            long r9 = r9 * r6
            r11 = 565(0x235, float:7.92E-43)
            long r13 = (long) r11
            long r13 = r13 * r4
            long r13 = r13 + r9
            r9 = -564(0xfffffffffffffdcc, float:NaN)
            long r9 = (long) r9
            long r30 = r6 ^ r36
            long r39 = r4 ^ r36
            r41 = r13
            long r12 = (long) r8
            long r14 = r12 ^ r36
            long r39 = r39 | r14
            long r39 = r39 ^ r36
            long r39 = r30 | r39
            long r44 = r4 | r12
            long r44 = r44 ^ r36
            long r39 = r39 | r44
            long r9 = r9 * r39
            long r9 = r9 + r41
            r8 = 1128(0x468, float:1.58E-42)
            r11 = r1
            r39 = r2
            long r1 = (long) r8
            long r40 = r30 | r4
            long r12 = r40 | r12
            long r12 = r12 ^ r36
            long r1 = r1 * r12
            long r1 = r1 + r9
            r8 = 564(0x234, float:7.9E-43)
            long r8 = (long) r8
            long r12 = r30 | r14
            long r12 = r12 ^ r36
            long r4 = r4 | r6
            long r4 = r4 ^ r36
            long r4 = r4 | r12
            long r8 = r8 * r4
            long r8 = r8 + r1
            r1 = 761144519(0x2d5e24c7, float:1.2627405E-11)
            long r1 = (long) r1
            long r8 = r8 + r1
            r1 = 32
            long r4 = r8 >> r1
            int r1 = (int) r4
            int r2 = android.os.Process.myUid()
            r4 = 1019068121(0x3cbdbed9, float:0.023162292)
            r4 = r4 | r2
            int r4 = ~r4
            r5 = 1090666786(0x41024122, float:8.140902)
            r5 = r5 | r4
            int r5 = r5 * -280
            r6 = 217759298(0xcfabe42, float:3.8633106E-31)
            int r5 = r5 + r6
            r6 = 1838672763(0x6d97eb7b, float:5.8771144E27)
            r6 = r6 | r2
            int r6 = ~r6
            r4 = r4 | r6
            int r4 = r4 * 140
            int r4 = r4 + r5
            r5 = 2109734907(0x7dbffffb, float:3.190146E37)
            r5 = r5 | r2
            int r5 = ~r5
            int r2 = ~r2
            r6 = -1090666787(0xffffffffbefdbedd, float:-0.4955968)
            r6 = r6 | r2
            int r6 = ~r6
            r5 = r5 | r6
            r6 = -271062145(0xffffffffefd7eb7f, float:-1.3364795E29)
            r2 = r2 | r6
            int r2 = ~r2
            r2 = r2 | r5
            int r2 = r2 * 140
            int r2 = r2 + r4
            r1 = r1 & r2
            int r2 = (int) r8
            int r4 = java.lang.Thread.activeCount()
            r5 = -553715527(0xffffffffdefef8b9, float:-9.186319E18)
            r5 = r5 | r4
            int r5 = ~r5
            r6 = -883510884(0xffffffffcb56b19c, float:-1.4070172E7)
            r5 = r5 | r6
            int r5 = r5 * 672
            r7 = -2139218699(0xffffffff807e1cf5, float:-1.158166E-38)
            int r5 = r5 + r7
            int r7 = ~r4
            r8 = 553715526(0x21010746, float:4.3716526E-19)
            r8 = r8 | r7
            int r8 = ~r8
            r4 = r4 | r6
            int r4 = ~r4
            r4 = r4 | r8
            int r4 = r4 * -672
            int r4 = r4 + r5
            r5 = 883510883(0x34a94e63, float:3.1535737E-7)
            r5 = r5 | r7
            int r5 = ~r5
            r6 = 16777476(0x1000104, float:2.3510616E-38)
            r5 = r5 | r6
            int r5 = r5 * 672
            int r5 = r5 + r4
            r2 = r2 & r5
            r1 = r1 | r2
            if (r1 == 0) goto L_0x191e
            int r1 = r3 + 90
            goto L_0x1927
        L_0x191e:
            r1 = 1
            int r3 = r3 + r1
            r1 = r11
            r2 = r39
            goto L_0x17f8
        L_0x1925:
            r11 = r1
            r1 = 0
        L_0x1927:
            if (r1 == 0) goto L_0x1986
            r2 = 4
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 1
            int[] r4 = new int[r3]
            r2[r3] = r4
            int[] r4 = new int[r3]
            r5 = 2
            r2[r5] = r4
            int[] r5 = new int[r3]
            r3 = 3
            r2[r3] = r5
            int[] r5 = (int[]) r5
            r3 = 0
            r5[r3] = r3
            int[] r4 = (int[]) r4
            r4[r3] = r1
            r1 = 0
            r2[r3] = r1
            int r1 = android.os.Process.myPid()
            int r3 = ~r1
            r4 = 19245607(0x125aa27, float:3.0427792E-38)
            r5 = r4 | r3
            int r5 = ~r5
            r6 = -273080992(0xffffffffefb91d60, float:-1.1458048E29)
            r7 = r6 | r1
            int r7 = ~r7
            r5 = r5 | r7
            int r5 = r5 * -370
            r7 = -316353419(0xffffffffed24d475, float:-3.1882742E27)
            int r5 = r5 + r7
            r3 = r3 | r6
            int r3 = ~r3
            r1 = r1 | r4
            int r1 = ~r1
            r1 = r1 | r3
            r3 = 18941984(0x1210820, float:2.957686E-38)
            r1 = r1 | r3
            r3 = -370(0xfffffffffffffe8e, float:NaN)
            r4 = -1857179449(0xffffffff914db0c7, float:-1.6226122E-28)
            int r1 = android.support.v4.media.session.h.k(r1, r3, r5, r4)
            int r3 = r1 << 13
            r1 = r1 ^ r3
            r3 = 17
            int r3 = r1 >>> 17
            r1 = r1 ^ r3
            r3 = 5
            int r3 = r1 << 5
            r1 = r1 ^ r3
            r3 = 1
            r3 = r2[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r1
            return r2
        L_0x1986:
            r4 = 0
            java.lang.String r1 = "\u0011\u0019\u0000\b\u0019\u001f\t\b\u0003\u0001\u001c\u0017㘬"
            int r2 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ Exception -> 0x1c8d }
            int r2 = r2 >> 16
            int r2 = r2 + 62
            byte r2 = (byte) r2     // Catch:{ Exception -> 0x1c8d }
            r3 = 48
            int r5 = android.text.TextUtils.lastIndexOf(r11, r3, r4, r4)     // Catch:{ Exception -> 0x1c8d }
            int r5 = r5 + 14
            r3 = 1
            java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch:{ Exception -> 0x1c8d }
            n(r1, r2, r5, r6)     // Catch:{ Exception -> 0x1c8d }
            r1 = r6[r4]     // Catch:{ Exception -> 0x1c8d }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x1c8d }
            java.lang.String r1 = r1.intern()     // Catch:{ Exception -> 0x1c8d }
            java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch:{ all -> 0x19f5 }
            r2[r4] = r1     // Catch:{ all -> 0x19f5 }
            r1 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x19f5 }
            if (r3 != 0) goto L_0x19f9
            int r1 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x19f5 }
            byte r1 = (byte) r1     // Catch:{ all -> 0x19f5 }
            int r44 = 23 - r1
            int r1 = android.graphics.Color.red(r4)     // Catch:{ all -> 0x19f5 }
            r3 = 52382(0xcc9e, float:7.3403E-41)
            int r1 = r1 + r3
            char r1 = (char) r1     // Catch:{ all -> 0x19f5 }
            int r3 = android.view.KeyEvent.keyCodeFromString(r11)     // Catch:{ all -> 0x19f5 }
            int r3 = 1923 - r3
            byte r5 = (byte) r4     // Catch:{ all -> 0x19f5 }
            byte[] r4 = $$a     // Catch:{ all -> 0x19f5 }
            int r4 = r4.length     // Catch:{ all -> 0x19f5 }
            byte r4 = (byte) r4     // Catch:{ all -> 0x19f5 }
            r6 = 4
            int r7 = r4 + -4
            byte r6 = (byte) r7     // Catch:{ all -> 0x19f5 }
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x19f5 }
            m(r5, r4, r6, r8)     // Catch:{ all -> 0x19f5 }
            r4 = 0
            r5 = r8[r4]     // Catch:{ all -> 0x19f5 }
            r49 = r5
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x19f5 }
            java.lang.Class[] r5 = new java.lang.Class[r7]     // Catch:{ all -> 0x19f5 }
            r5[r4] = r38     // Catch:{ all -> 0x19f5 }
            r47 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r48 = 0
            r45 = r1
            r46 = r3
            r50 = r5
            java.lang.Object r3 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x19f5 }
            goto L_0x19f9
        L_0x19f5:
            r0 = move-exception
            r1 = r0
            goto L_0x1ca8
        L_0x19f9:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x19f5 }
            r1 = 0
            java.lang.Object r2 = r3.invoke(r1, r2)     // Catch:{ all -> 0x19f5 }
            if (r2 == 0) goto L_0x1a05
            r1 = 29
            goto L_0x1a07
        L_0x1a05:
            r1 = 47
        L_0x1a07:
            r3 = 29
            if (r1 == r3) goto L_0x1a0e
        L_0x1a0b:
            r1 = 0
            goto L_0x1b5f
        L_0x1a0e:
            java.lang.String r1 = "\t\u001c\u0015\u0003\u0018\u001d\u001b\u001e#\u0018㘟"
            int r3 = android.view.MotionEvent.axisFromString(r11)     // Catch:{ Exception -> 0x1c8d }
            r4 = 32
            int r3 = 32 - r3
            byte r3 = (byte) r3     // Catch:{ Exception -> 0x1c8d }
            int r4 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ Exception -> 0x1c8d }
            int r4 = r4 >> 16
            int r4 = 11 - r4
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x1c8d }
            n(r1, r3, r4, r6)     // Catch:{ Exception -> 0x1c8d }
            r1 = 0
            r3 = r6[r1]     // Catch:{ Exception -> 0x1c8d }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x1c8d }
            java.lang.String r1 = r3.intern()     // Catch:{ Exception -> 0x1c8d }
            java.lang.String[] r1 = new java.lang.String[]{r1}     // Catch:{ Exception -> 0x1c8d }
            r3 = 2
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x1a89 }
            r3 = 1
            r4[r3] = r1     // Catch:{ all -> 0x1a89 }
            r1 = 0
            r4[r1] = r2     // Catch:{ all -> 0x1a89 }
            r1 = 1111658202(0x42428eda, float:48.639503)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x1a89 }
            if (r1 != 0) goto L_0x1a8d
            int r1 = android.os.Process.myPid()     // Catch:{ all -> 0x1a89 }
            int r1 = r1 >> 22
            r2 = 24
            int r44 = r1 + 24
            long r1 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x1a89 }
            int r3 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            r1 = 1
            int r2 = 1 - r3
            char r2 = (char) r2     // Catch:{ all -> 0x1a89 }
            int r3 = android.os.Process.getGidForName(r11)     // Catch:{ all -> 0x1a89 }
            int r3 = 830 - r3
            r5 = 0
            byte r6 = (byte) r5     // Catch:{ all -> 0x1a89 }
            byte r7 = (byte) r6     // Catch:{ all -> 0x1a89 }
            byte r8 = (byte) r7     // Catch:{ all -> 0x1a89 }
            java.lang.Object[] r9 = new java.lang.Object[r1]     // Catch:{ all -> 0x1a89 }
            m(r6, r7, r8, r9)     // Catch:{ all -> 0x1a89 }
            r1 = r9[r5]     // Catch:{ all -> 0x1a89 }
            r49 = r1
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x1a89 }
            r1 = 2
            java.lang.Class[] r6 = new java.lang.Class[r1]     // Catch:{ all -> 0x1a89 }
            r6[r5] = r38     // Catch:{ all -> 0x1a89 }
            java.lang.Class<java.lang.String[]> r1 = java.lang.String[].class
            r5 = 1
            r6[r5] = r1     // Catch:{ all -> 0x1a89 }
            r47 = -1831220492(0xffffffff92d9caf4, float:-1.3744657E-27)
            r48 = 0
            r45 = r2
            r46 = r3
            r50 = r6
            java.lang.Object r1 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x1a89 }
            goto L_0x1a8d
        L_0x1a89:
            r0 = move-exception
            r1 = r0
            goto L_0x1ca0
        L_0x1a8d:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x1a89 }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r4)     // Catch:{ all -> 0x1a89 }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x1a89 }
            long r1 = r1.longValue()     // Catch:{ all -> 0x1a89 }
            r3 = 694106212(0x295f3864, float:4.9564858E-14)
            long r3 = (long) r3
            java.util.Random r5 = new java.util.Random     // Catch:{ Exception -> 0x1c8d }
            r5.<init>()     // Catch:{ Exception -> 0x1c8d }
            int r5 = r5.nextInt()     // Catch:{ Exception -> 0x1c8d }
            r6 = 615(0x267, float:8.62E-43)
            long r6 = (long) r6     // Catch:{ Exception -> 0x1c8d }
            long r6 = r6 * r3
            r8 = -613(0xfffffffffffffd9b, float:NaN)
            long r8 = (long) r8     // Catch:{ Exception -> 0x1c8d }
            long r8 = r8 * r1
            long r8 = r8 + r6
            r6 = 614(0x266, float:8.6E-43)
            long r6 = (long) r6     // Catch:{ Exception -> 0x1c8d }
            long r13 = (long) r5     // Catch:{ Exception -> 0x1c8d }
            long r30 = r3 ^ r36
            long r39 = r30 | r1
            long r39 = r39 ^ r36
            long r41 = r13 | r39
            long r44 = r1 ^ r36
            long r46 = r44 | r3
            long r46 = r46 ^ r36
            long r41 = r41 | r46
            long r41 = r41 * r6
            long r41 = r41 + r8
            r5 = -1228(0xfffffffffffffb34, float:NaN)
            long r8 = (long) r5     // Catch:{ Exception -> 0x1c8d }
            long r13 = r13 ^ r36
            long r46 = r30 | r13
            long r46 = r46 ^ r36
            long r39 = r46 | r39
            long r46 = r13 | r1
            long r46 = r46 ^ r36
            long r39 = r39 | r46
            long r8 = r8 * r39
            long r8 = r8 + r41
            long r30 = r30 | r44
            long r30 = r30 | r13
            long r30 = r30 ^ r36
            long r3 = r3 | r13
            long r1 = r1 | r3
            long r1 = r1 ^ r36
            long r1 = r30 | r1
            long r6 = r6 * r1
            long r6 = r6 + r8
            r1 = -1247192569(0xffffffffb5a95a07, float:-1.2617683E-6)
            long r1 = (long) r1     // Catch:{ Exception -> 0x1c8d }
            long r6 = r6 + r1
            r1 = 32
            long r2 = r6 >> r1
            int r1 = (int) r2     // Catch:{ Exception -> 0x1c8d }
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch:{ Exception -> 0x1c8d }
            long r2 = r2.freeMemory()     // Catch:{ Exception -> 0x1c8d }
            int r3 = (int) r2     // Catch:{ Exception -> 0x1c8d }
            int r2 = ~r3     // Catch:{ Exception -> 0x1c8d }
            r4 = -1344043(0xffffffffffeb7dd5, float:NaN)
            r2 = r2 | r4
            int r2 = ~r2     // Catch:{ Exception -> 0x1c8d }
            int r2 = r2 * 433
            r4 = -1129632608(0xffffffffbcab2ca0, float:-0.020895302)
            int r2 = r2 + r4
            r4 = 1362400831(0x5134963f, float:4.8475927E10)
            r4 = r4 | r3
            int r4 = ~r4     // Catch:{ Exception -> 0x1c8d }
            r5 = 1495340053(0x59211415, float:2.83372198E15)
            r4 = r4 | r5
            int r4 = r4 * -433
            int r4 = r4 + r2
            r2 = r5 | r3
            int r2 = ~r2     // Catch:{ Exception -> 0x1c8d }
            r3 = 1361056789(0x51201415, float:4.297073E10)
            r2 = r2 | r3
            int r2 = r2 * 433
            int r2 = r2 + r4
            r1 = r1 & r2
            int r2 = (int) r6     // Catch:{ Exception -> 0x1c8d }
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()     // Catch:{ Exception -> 0x1c8d }
            long r3 = r3.freeMemory()     // Catch:{ Exception -> 0x1c8d }
            int r4 = (int) r3     // Catch:{ Exception -> 0x1c8d }
            int r3 = ~r4     // Catch:{ Exception -> 0x1c8d }
            r5 = 717862612(0x2ac9b6d4, float:3.5831635E-13)
            r5 = r5 | r3
            int r5 = ~r5     // Catch:{ Exception -> 0x1c8d }
            r6 = 2099201(0x200801, float:2.941607E-39)
            r5 = r5 | r6
            r6 = -598017(0xfffffffffff6dfff, float:NaN)
            r4 = r4 | r6
            int r4 = ~r4     // Catch:{ Exception -> 0x1c8d }
            r5 = r5 | r4
            int r5 = r5 * -713
            r6 = -366881506(0xffffffffea21d51e, float:-4.891087E25)
            int r5 = r5 + r6
            int r4 = r4 * 1426
            int r4 = r4 + r5
            r5 = 719363797(0x2ae09ed5, float:3.9900605E-13)
            r3 = r3 | r5
            int r3 = ~r3     // Catch:{ Exception -> 0x1c8d }
            int r3 = r3 * 713
            int r3 = r3 + r4
            r2 = r2 & r3
            r1 = r1 | r2
            if (r1 != 0) goto L_0x1b56
            r1 = 31
            goto L_0x1b58
        L_0x1b56:
            r1 = 89
        L_0x1b58:
            r2 = 89
            if (r1 == r2) goto L_0x1a0b
        L_0x1b5c:
            r1 = 0
            goto L_0x1cb0
        L_0x1b5f:
            int r2 = android.graphics.ImageFormat.getBitsPerPixel(r1)     // Catch:{ Exception -> 0x1c8d }
            int r2 = 126 - r2
            java.lang.String r3 = "¡"
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x1c8d }
            r6 = 0
            l(r6, r6, r2, r3, r5)     // Catch:{ Exception -> 0x1c8d }
            r2 = r5[r1]     // Catch:{ Exception -> 0x1c8d }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x1c8d }
            java.lang.String r2 = r2.intern()     // Catch:{ Exception -> 0x1c8d }
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ all -> 0x1bc1 }
            r3[r1] = r2     // Catch:{ all -> 0x1bc1 }
            r1 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x1bc1 }
            if (r2 != 0) goto L_0x1bc5
            int r1 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x1bc1 }
            int r1 = r1 >> 16
            r2 = 24
            int r4 = r1 + 24
            int r1 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x1bc1 }
            int r1 = r1 >> 16
            r2 = 52382(0xcc9e, float:7.3403E-41)
            int r1 = r1 + r2
            char r5 = (char) r1     // Catch:{ all -> 0x1bc1 }
            int r1 = android.view.MotionEvent.axisFromString(r11)     // Catch:{ all -> 0x1bc1 }
            int r6 = 1922 - r1
            r1 = 0
            byte r2 = (byte) r1     // Catch:{ all -> 0x1bc1 }
            byte[] r1 = $$a     // Catch:{ all -> 0x1bc1 }
            int r1 = r1.length     // Catch:{ all -> 0x1bc1 }
            byte r1 = (byte) r1     // Catch:{ all -> 0x1bc1 }
            r7 = 4
            int r8 = r1 + -4
            byte r7 = (byte) r8     // Catch:{ all -> 0x1bc1 }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x1bc1 }
            m(r2, r1, r7, r9)     // Catch:{ all -> 0x1bc1 }
            r1 = 0
            r2 = r9[r1]     // Catch:{ all -> 0x1bc1 }
            r9 = r2
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x1bc1 }
            java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x1bc1 }
            r10[r1] = r38     // Catch:{ all -> 0x1bc1 }
            r7 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r8 = 0
            java.lang.Object r2 = com.facetec.sdk.jf.c(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x1bc1 }
            goto L_0x1bc5
        L_0x1bc1:
            r0 = move-exception
            r1 = r0
            goto L_0x1c98
        L_0x1bc5:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x1bc1 }
            r1 = 0
            java.lang.Object r2 = r2.invoke(r1, r3)     // Catch:{ all -> 0x1bc1 }
            if (r2 == 0) goto L_0x1b5c
            r3 = 48
            int r4 = android.text.TextUtils.lastIndexOf(r11, r3)     // Catch:{ Exception -> 0x1c8d }
            int r3 = 126 - r4
            java.lang.String r4 = ""
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x1c8d }
            l(r1, r1, r3, r4, r6)     // Catch:{ Exception -> 0x1c8d }
            r1 = 0
            r3 = r6[r1]     // Catch:{ Exception -> 0x1c8d }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ Exception -> 0x1c8d }
            java.lang.String r1 = r3.intern()     // Catch:{ Exception -> 0x1c8d }
            boolean r1 = r2.equals(r1)     // Catch:{ Exception -> 0x1c8d }
            if (r1 != 0) goto L_0x1bf0
            r1 = 79
            goto L_0x1bf2
        L_0x1bf0:
            r1 = 46
        L_0x1bf2:
            r2 = 46
            if (r1 == r2) goto L_0x1bf8
            goto L_0x1b5c
        L_0x1bf8:
            java.lang.String r1 = "\u0006\u001b\u0010\u0013\u001c\u0013\u000e\u0005\u0015\u001c\u0014\u0004\u0011\u0019#\u0017\t\u0015㘖㘖\u001c\u0012㘆"
            int r2 = android.os.Process.myTid()     // Catch:{ Exception -> 0x1c8d }
            int r2 = r2 >> 22
            int r2 = 29 - r2
            byte r2 = (byte) r2     // Catch:{ Exception -> 0x1c8d }
            int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ Exception -> 0x1c8d }
            int r3 = r3 >> 16
            int r3 = r3 + 23
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x1c8d }
            n(r1, r2, r3, r5)     // Catch:{ Exception -> 0x1c8d }
            r1 = 0
            r2 = r5[r1]     // Catch:{ Exception -> 0x1c8d }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x1c8d }
            java.lang.String r2 = r2.intern()     // Catch:{ Exception -> 0x1c8d }
            java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ all -> 0x1c6b }
            r3[r1] = r2     // Catch:{ all -> 0x1c6b }
            r1 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x1c6b }
            if (r2 != 0) goto L_0x1c6e
            long r1 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x1c6b }
            int r4 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            int r44 = r4 + 23
            int r1 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x1c6b }
            int r1 = r1 >> 16
            r2 = 52382(0xcc9e, float:7.3403E-41)
            int r1 = r1 + r2
            char r1 = (char) r1     // Catch:{ all -> 0x1c6b }
            r2 = 0
            int r4 = android.view.View.MeasureSpec.getMode(r2)     // Catch:{ all -> 0x1c6b }
            int r4 = r4 + 1923
            byte r5 = (byte) r2     // Catch:{ all -> 0x1c6b }
            byte[] r2 = $$a     // Catch:{ all -> 0x1c6b }
            int r2 = r2.length     // Catch:{ all -> 0x1c6b }
            byte r2 = (byte) r2     // Catch:{ all -> 0x1c6b }
            r6 = 4
            int r7 = r2 + -4
            byte r6 = (byte) r7     // Catch:{ all -> 0x1c6b }
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x1c6b }
            m(r5, r2, r6, r8)     // Catch:{ all -> 0x1c6b }
            r2 = 0
            r5 = r8[r2]     // Catch:{ all -> 0x1c6b }
            r49 = r5
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x1c6b }
            java.lang.Class[] r5 = new java.lang.Class[r7]     // Catch:{ all -> 0x1c6b }
            r5[r2] = r38     // Catch:{ all -> 0x1c6b }
            r47 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r48 = 0
            r45 = r1
            r46 = r4
            r50 = r5
            java.lang.Object r2 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x1c6b }
            goto L_0x1c6e
        L_0x1c6b:
            r0 = move-exception
            r1 = r0
            goto L_0x1c90
        L_0x1c6e:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x1c6b }
            r1 = 0
            java.lang.Object r2 = r2.invoke(r1, r3)     // Catch:{ all -> 0x1c6b }
            java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x1c6b }
            if (r2 == 0) goto L_0x1c7c
            r1 = 79
            goto L_0x1c7e
        L_0x1c7c:
            r1 = 17
        L_0x1c7e:
            r3 = 79
            if (r1 == r3) goto L_0x1c84
            goto L_0x1b5c
        L_0x1c84:
            int r1 = java.lang.Integer.parseInt(r2)     // Catch:{ Exception -> 0x1c8d }
            if (r1 == 0) goto L_0x1b5c
            int r1 = r1 + 170
            goto L_0x1cb0
        L_0x1c8d:
            goto L_0x1b5c
        L_0x1c90:
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x1c8d }
            if (r2 == 0) goto L_0x1c97
            throw r2     // Catch:{ Exception -> 0x1c8d }
        L_0x1c97:
            throw r1     // Catch:{ Exception -> 0x1c8d }
        L_0x1c98:
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x1c8d }
            if (r2 == 0) goto L_0x1c9f
            throw r2     // Catch:{ Exception -> 0x1c8d }
        L_0x1c9f:
            throw r1     // Catch:{ Exception -> 0x1c8d }
        L_0x1ca0:
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x1c8d }
            if (r2 == 0) goto L_0x1ca7
            throw r2     // Catch:{ Exception -> 0x1c8d }
        L_0x1ca7:
            throw r1     // Catch:{ Exception -> 0x1c8d }
        L_0x1ca8:
            java.lang.Throwable r2 = r1.getCause()     // Catch:{ Exception -> 0x1c8d }
            if (r2 == 0) goto L_0x1caf
            throw r2     // Catch:{ Exception -> 0x1c8d }
        L_0x1caf:
            throw r1     // Catch:{ Exception -> 0x1c8d }
        L_0x1cb0:
            if (r1 == 0) goto L_0x1d19
            int r2 = f9726i
            int r2 = r2 + 125
            int r2 = r2 % 128
            f9724g = r2
            r2 = 4
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 1
            int[] r4 = new int[r3]
            r2[r3] = r4
            int[] r4 = new int[r3]
            r5 = 2
            r2[r5] = r4
            int[] r5 = new int[r3]
            r3 = 3
            r2[r3] = r5
            int[] r5 = (int[]) r5
            r3 = 0
            r5[r3] = r3
            int[] r4 = (int[]) r4
            r4[r3] = r1
            r1 = 0
            r2[r3] = r1
            long r3 = android.os.Process.getElapsedCpuTime()
            int r1 = (int) r3
            int r1 = ~r1
            r3 = 567914919(0x21d9b1a7, float:1.4751516E-18)
            r3 = r3 | r1
            int r3 = ~r3
            r4 = -314079536(0xffffffffed4786d0, float:-3.859406E27)
            r5 = r3 | r4
            int r5 = r5 * 764
            r6 = -773669541(0xffffffffd1e2bd5b, float:-1.21729933E11)
            int r5 = r5 + r6
            r1 = r1 | r4
            int r1 = ~r1
            r4 = 9974055(0x983127, float:1.3976628E-38)
            r1 = r1 | r4
            int r1 = r1 * -1528
            int r1 = r1 + r5
            r4 = -862046345(0xffffffffcc9e3777, float:-8.2951096E7)
            r3 = r3 | r4
            r4 = 764(0x2fc, float:1.07E-42)
            r5 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            int r1 = android.support.v4.media.session.h.k(r3, r4, r1, r5)
            int r3 = r1 << 13
            r1 = r1 ^ r3
            r3 = 17
            int r3 = r1 >>> 17
            r1 = r1 ^ r3
            r3 = 5
            int r3 = r1 << 5
            r1 = r1 ^ r3
            r3 = 1
            r3 = r2[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r1
            return r2
        L_0x1d19:
            r3 = 1
            r4 = 0
            int r1 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r1 = r1 >> 16
            int r1 = 62 - r1
            byte r1 = (byte) r1
            int r2 = android.view.KeyEvent.getDeadChar(r4, r4)
            int r2 = 13 - r2
            java.lang.Object[] r5 = new java.lang.Object[r3]
            java.lang.String r6 = "\u0011\u0019\u0000\b\u0019\u001f\t\b\u0003\u0001\u001c\u0017㘬"
            n(r6, r1, r2, r5)
            r1 = r5[r4]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch:{ all -> 0x004d }
            r2[r4] = r1     // Catch:{ all -> 0x004d }
            r1 = -1951557535(0xffffffff8bad9861, float:-6.686645E-32)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r1 != 0) goto L_0x1d85
            int r1 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x004d }
            int r1 = r1 >> 16
            r3 = 24
            int r4 = r1 + 24
            long r5 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x004d }
            r7 = -1
            r1 = 52383(0xcc9f, float:7.3404E-41)
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            int r1 = r1 - r3
            char r5 = (char) r1     // Catch:{ all -> 0x004d }
            int r1 = android.widget.ExpandableListView.getPackedPositionType(r20)     // Catch:{ all -> 0x004d }
            int r6 = 1923 - r1
            r1 = 0
            byte r3 = (byte) r1     // Catch:{ all -> 0x004d }
            byte[] r1 = $$a     // Catch:{ all -> 0x004d }
            int r1 = r1.length     // Catch:{ all -> 0x004d }
            byte r1 = (byte) r1     // Catch:{ all -> 0x004d }
            r7 = 4
            int r8 = r1 + -4
            byte r7 = (byte) r8     // Catch:{ all -> 0x004d }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004d }
            m(r3, r1, r7, r9)     // Catch:{ all -> 0x004d }
            r1 = 0
            r3 = r9[r1]     // Catch:{ all -> 0x004d }
            r9 = r3
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x004d }
            java.lang.Class[] r10 = new java.lang.Class[r8]     // Catch:{ all -> 0x004d }
            r10[r1] = r38     // Catch:{ all -> 0x004d }
            r7 = 1530321999(0x5b36dc4f, float:5.1470678E16)
            r8 = 0
            java.lang.Object r1 = com.facetec.sdk.jf.c(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x004d }
        L_0x1d85:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004d }
            r3 = 0
            java.lang.Object r1 = r1.invoke(r3, r2)     // Catch:{ all -> 0x004d }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x004d }
            if (r1 == 0) goto L_0x2051
            r2 = 48
            char r3 = android.text.AndroidCharacter.getMirror(r2)
            int r3 = r3 + -15
            byte r3 = (byte) r3
            r4 = 0
            int r5 = android.text.TextUtils.lastIndexOf(r11, r2, r4, r4)
            int r2 = 10 - r5
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            java.lang.String r5 = "\t\u001c\u0015\u0003\u0018\u001d\u001b\u001e#\u0018㘟"
            n(r5, r3, r2, r6)
            r2 = r6[r4]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            java.lang.String[] r2 = new java.lang.String[]{r2}
            r3 = 0
        L_0x1db5:
            if (r3 > 0) goto L_0x1dc5
            r4 = r2[r3]
            boolean r4 = r1.contains(r4)
            if (r4 == 0) goto L_0x1dc2
            r1 = 1
            r4 = 1
            goto L_0x1dc7
        L_0x1dc2:
            r4 = 1
            int r3 = r3 + r4
            goto L_0x1db5
        L_0x1dc5:
            r4 = 1
            r1 = 0
        L_0x1dc7:
            if (r1 == r4) goto L_0x2051
            r1 = 0
            int r2 = android.graphics.Color.red(r1)
            int r2 = r2 + 127
            java.lang.Object[] r3 = new java.lang.Object[r4]
            java.lang.String r4 = ""
            r5 = 0
            l(r5, r5, r2, r4, r3)
            r2 = r3[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r44 = r2.intern()
            int r2 = android.view.ViewConfiguration.getScrollBarSize()
            int r2 = r2 >> 8
            int r2 = r2 + 40
            byte r2 = (byte) r2
            r3 = 0
            float r4 = android.util.TypedValue.complexToFraction(r1, r3, r3)
            java.lang.String r1 = "\u001f\n\u0010\f\u0010!\u000b\u001a\t\u0010\n \u0007\u0018\"#"
            java.lang.String r3 = " "
            java.lang.String r5 = "\u0004\u001c\u0007\u0018\"#"
            java.lang.String r6 = ""
            java.lang.String r7 = "\u0004\u001c\u001c\u0015\f\u001d\u001f#\u0007\u0018\"#\u0000\u001a\u0005\u0017㗺"
            java.lang.String r8 = ""
            java.lang.String r9 = " "
            java.lang.String r10 = "\u0004\u001c\u001c\u0015\f\u001d\u001f#\u0014\u0017\u0010\u001f\u001e\u0019\u000f 㙭㙭\b\r\u0011\u0019#\u0017㘣"
            java.lang.String r13 = "\u0004\u001c\u001c\u0015\f\u001d\u001f#\u001e\u000b\u001b\u001f㘦"
            java.lang.String r14 = ""
            java.lang.String r15 = ""
            r26 = 0
            int r4 = (r4 > r26 ? 1 : (r4 == r26 ? 0 : -1))
            int r4 = 16 - r4
            r30 = r15
            r12 = 1
            java.lang.Object[] r15 = new java.lang.Object[r12]
            n(r1, r2, r4, r15)
            r1 = 0
            r2 = r15[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r45 = r2.intern()
            long r31 = android.os.Process.getElapsedCpuTime()
            int r2 = (r31 > r20 ? 1 : (r31 == r20 ? 0 : -1))
            int r2 = 128 - r2
            java.lang.Object[] r4 = new java.lang.Object[r12]
            r15 = 0
            l(r15, r15, r2, r3, r4)
            r2 = r4[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r46 = r2.intern()
            int r2 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            r3 = 24
            int r2 = r2 >> r3
            r3 = 5
            int r2 = 5 - r2
            byte r2 = (byte) r2
            int r4 = android.widget.ExpandableListView.getPackedPositionChild(r20)
            int r4 = 5 - r4
            java.lang.Object[] r3 = new java.lang.Object[r12]
            n(r5, r2, r4, r3)
            r2 = r3[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r47 = r2.intern()
            int r2 = android.view.ViewConfiguration.getDoubleTapTimeout()
            int r2 = r2 >> 16
            int r2 = r2 + 127
            java.lang.Object[] r3 = new java.lang.Object[r12]
            r4 = 0
            l(r4, r4, r2, r6, r3)
            r2 = r3[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r48 = r2.intern()
            float r2 = android.util.TypedValue.complexToFloat(r1)
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            int r2 = 69 - r2
            byte r2 = (byte) r2
            long r3 = android.os.SystemClock.elapsedRealtime()
            int r5 = (r3 > r20 ? 1 : (r3 == r20 ? 0 : -1))
            int r3 = 18 - r5
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]
            n(r7, r2, r3, r5)
            r2 = r5[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r49 = r2.intern()
            long r2 = android.os.Process.getElapsedCpuTime()
            int r5 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            int r2 = 128 - r5
            java.lang.Object[] r3 = new java.lang.Object[r4]
            r5 = 0
            l(r5, r5, r2, r8, r3)
            r2 = r3[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r50 = r2.intern()
            int r2 = android.text.TextUtils.getCapsMode(r11, r1, r1)
            int r2 = r2 + 127
            java.lang.Object[] r3 = new java.lang.Object[r4]
            l(r5, r5, r2, r9, r3)
            r2 = r3[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r51 = r2.intern()
            r2 = 48
            int r3 = android.text.TextUtils.indexOf(r11, r2)
            int r3 = r3 + 111
            byte r2 = (byte) r3
            int r3 = android.view.View.combineMeasuredStates(r1, r1)
            int r3 = r3 + 25
            java.lang.Object[] r5 = new java.lang.Object[r4]
            n(r10, r2, r3, r5)
            r2 = r5[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r52 = r2.intern()
            int r2 = android.view.MotionEvent.axisFromString(r11)
            int r2 = r2 + 114
            byte r2 = (byte) r2
            r3 = 48
            int r4 = android.text.TextUtils.lastIndexOf(r11, r3, r1, r1)
            int r3 = 12 - r4
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]
            n(r13, r2, r3, r5)
            r2 = r5[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r53 = r2.intern()
            int r2 = android.text.TextUtils.getTrimmedLength(r11)
            int r2 = 127 - r2
            java.lang.Object[] r3 = new java.lang.Object[r4]
            r5 = 0
            l(r5, r5, r2, r14, r3)
            r2 = r3[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r54 = r2.intern()
            int r2 = android.view.Gravity.getAbsoluteGravity(r1, r1)
            int r2 = r2 + 127
            java.lang.Object[] r3 = new java.lang.Object[r4]
            r4 = r30
            l(r5, r5, r2, r4, r3)
            r2 = r3[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r55 = r2.intern()
            java.lang.String[] r1 = new java.lang.String[]{r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55}
            r2 = 0
        L_0x1f15:
            r3 = 12
            if (r2 >= r3) goto L_0x2051
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r4 = r1[r2]
            r3.append(r4)
            r4 = 48
            int r5 = android.text.TextUtils.indexOf(r11, r4)
            int r4 = 126 - r5
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            java.lang.String r7 = ""
            r8 = 0
            l(r8, r8, r4, r7, r6)
            r4 = 0
            r6 = r6[r4]
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r6 = r6.intern()
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x004d }
            r6[r4] = r3     // Catch:{ all -> 0x004d }
            r3 = 649460466(0x26b5faf2, float:1.2627417E-15)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x004d }
            if (r3 != 0) goto L_0x1f8e
            int r3 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x004d }
            int r3 = r3 >> 16
            int r44 = r3 + 23
            int r3 = android.widget.ExpandableListView.getPackedPositionChild(r20)     // Catch:{ all -> 0x004d }
            int r3 = 24218 - r3
            char r3 = (char) r3     // Catch:{ all -> 0x004d }
            r4 = 0
            int r5 = android.view.KeyEvent.getDeadChar(r4, r4)     // Catch:{ all -> 0x004d }
            int r5 = 2019 - r5
            byte r7 = (byte) r4     // Catch:{ all -> 0x004d }
            r8 = 2
            int r9 = r7 + 2
            byte r9 = (byte) r9     // Catch:{ all -> 0x004d }
            int r10 = r9 + -2
            byte r8 = (byte) r10     // Catch:{ all -> 0x004d }
            r10 = 1
            java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x004d }
            m(r7, r9, r8, r12)     // Catch:{ all -> 0x004d }
            r7 = r12[r4]     // Catch:{ all -> 0x004d }
            r49 = r7
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            java.lang.Class[] r7 = new java.lang.Class[r10]     // Catch:{ all -> 0x004d }
            r7[r4] = r38     // Catch:{ all -> 0x004d }
            r47 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
            r48 = 0
            r45 = r3
            r46 = r5
            r50 = r7
            java.lang.Object r3 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x1f8e:
            java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x004d }
            r4 = 0
            java.lang.Object r3 = r3.invoke(r4, r6)     // Catch:{ all -> 0x004d }
            java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x004d }
            long r3 = r3.longValue()     // Catch:{ all -> 0x004d }
            r5 = 125007207(0x7737567, float:1.831579E-34)
            long r5 = (long) r5
            int r7 = android.os.Process.myTid()
            r8 = 141(0x8d, float:1.98E-43)
            long r8 = (long) r8
            long r8 = r8 * r5
            r10 = -279(0xfffffffffffffee9, float:NaN)
            long r12 = (long) r10
            long r12 = r12 * r3
            long r12 = r12 + r8
            r8 = 140(0x8c, float:1.96E-43)
            long r8 = (long) r8
            long r14 = (long) r7
            long r30 = r3 | r14
            long r30 = r30 * r8
            long r30 = r30 + r12
            r7 = -280(0xfffffffffffffee8, float:NaN)
            long r12 = (long) r7
            long r39 = r5 ^ r36
            long r39 = r39 | r3
            long r41 = r39 ^ r36
            long r44 = r14 ^ r36
            long r46 = r44 | r3
            long r46 = r46 ^ r36
            long r41 = r41 | r46
            long r12 = r12 * r41
            long r12 = r12 + r30
            long r3 = r3 ^ r36
            long r3 = r3 | r5
            long r3 = r3 ^ r36
            long r5 = r44 | r5
            long r5 = r5 ^ r36
            long r3 = r3 | r5
            long r5 = r39 | r14
            long r5 = r5 ^ r36
            long r3 = r3 | r5
            long r8 = r8 * r3
            long r8 = r8 + r12
            r3 = -991508187(0xffffffffc4e6c925, float:-1846.2858)
            long r3 = (long) r3
            long r8 = r8 + r3
            r3 = 32
            long r4 = r8 >> r3
            int r3 = (int) r4
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            long r4 = r4.getId()
            int r5 = (int) r4
            int r4 = ~r5
            r6 = -1937022528(0xffffffff8c8b61c0, float:-2.1475172E-31)
            r6 = r6 | r4
            int r6 = ~r6
            r7 = 289409044(0x11400814, float:1.5148619E-28)
            r6 = r6 | r7
            r7 = -499796117(0xffffffffe235b76b, float:-8.380193E20)
            r7 = r7 | r4
            int r7 = ~r7
            r6 = r6 | r7
            r7 = 2147409599(0x7ffedebf, float:NaN)
            r5 = r5 | r7
            int r5 = ~r5
            r5 = r5 | r6
            int r5 = r5 * 590
            r7 = 346182210(0x14a25242, float:1.6390265E-26)
            int r5 = r5 + r7
            int r6 = r6 * -1180
            int r6 = r6 + r5
            r5 = 499796116(0x1dca4894, float:5.3544E-21)
            r5 = r5 | r4
            int r5 = ~r5
            r7 = 1937022527(0x73749e3f, float:1.9380646E31)
            r4 = r4 | r7
            int r4 = ~r4
            r4 = r4 | r5
            int r4 = r4 * 590
            int r4 = r4 + r6
            r3 = r3 & r4
            int r4 = (int) r8
            long r5 = android.os.SystemClock.uptimeMillis()
            int r6 = (int) r5
            int r5 = ~r6
            r7 = 1828280489(0x6cf958a9, float:2.4115297E27)
            r7 = r7 | r5
            int r7 = ~r7
            int r7 = r7 * -560
            r8 = -2099879707(0xffffffff82d660e5, float:-3.1500089E-37)
            int r7 = r7 + r8
            r8 = -285475077(0xffffffffeefbfefb, float:-3.8994495E28)
            r6 = r6 | r8
            int r6 = ~r6
            int r6 = r6 * -560
            int r6 = r6 + r7
            r7 = 1029460396(0x3d5c51ac, float:0.053788826)
            r5 = r5 | r7
            int r5 = ~r5
            r7 = 1084295169(0x40a10801, float:5.032227)
            r5 = r5 | r7
            int r5 = r5 * 560
            int r5 = r5 + r6
            r4 = r4 & r5
            r3 = r3 | r4
            if (r3 == 0) goto L_0x204d
            int r1 = r2 + 110
            goto L_0x2052
        L_0x204d:
            r3 = 1
            int r2 = r2 + r3
            goto L_0x1f15
        L_0x2051:
            r1 = 0
        L_0x2052:
            if (r1 == 0) goto L_0x20bc
            r2 = 4
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r3 = 1
            int[] r4 = new int[r3]
            r2[r3] = r4
            int[] r4 = new int[r3]
            r5 = 2
            r2[r5] = r4
            int[] r5 = new int[r3]
            r3 = 3
            r2[r3] = r5
            int[] r5 = (int[]) r5
            r3 = 0
            r5[r3] = r3
            int[] r4 = (int[]) r4
            r4[r3] = r1
            r1 = 0
            r2[r3] = r1
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
            long r3 = r1.freeMemory()
            int r1 = (int) r3
            int r3 = ~r1
            r4 = -967348716(0xffffffffc6576e14, float:-13787.52)
            r5 = r4 | r3
            int r5 = ~r5
            r6 = 713513331(0x2a875973, float:2.4042885E-13)
            r7 = r6 | r1
            int r7 = ~r7
            r5 = r5 | r7
            r7 = 217(0xd9, float:3.04E-43)
            int r5 = r5 * 217
            r8 = 1544858469(0x5c14ab65, float:1.67386987E17)
            int r5 = r5 + r8
            r1 = r1 | r4
            int r1 = ~r1
            r4 = 287867016(0x11288088, float:1.329247E-28)
            r1 = r1 | r4
            int r1 = r1 * 217
            int r1 = r1 + r5
            r3 = r3 | r6
            int r3 = ~r3
            r4 = 967348715(0x39a891eb, float:3.2152174E-4)
            r3 = r3 | r4
            r4 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            int r1 = android.support.v4.media.session.h.k(r3, r7, r1, r4)
            int r3 = r1 << 13
            r1 = r1 ^ r3
            r3 = 17
            int r3 = r1 >>> 17
            r1 = r1 ^ r3
            r3 = 5
            int r3 = r1 << 5
            r1 = r1 ^ r3
            r3 = 1
            r3 = r2[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r1
            return r2
        L_0x20bc:
            r3 = 1
            r4 = 0
            long[] r1 = new long[r3]
            r5 = 472001035(0x1c222a0b, double:2.33199496E-315)
            r1[r4] = r5
            int r2 = android.view.MotionEvent.axisFromString(r11)
            r5 = 3
            int r10 = 3 - r2
            byte r2 = (byte) r10
            int r5 = android.text.TextUtils.getOffsetBefore(r11, r4)
            r6 = 17
            int r13 = 17 - r5
            java.lang.Object[] r5 = new java.lang.Object[r3]
            java.lang.String r3 = "!\n\u0011\u0019\u0010\u0004\u0012\u001c\u000e #\u001f\u0019\u0017#\u000f㗭"
            n(r3, r2, r13, r5)
            r2 = r5[r4]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            r3 = 4
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x004d }
            r3 = 3
            r4[r3] = r1     // Catch:{ all -> 0x004d }
            r5 = 1073741823(0x3fffffff, double:5.304989472E-315)
            java.lang.Long r3 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x004d }
            r5 = 2
            r4[r5] = r3     // Catch:{ all -> 0x004d }
            r3 = 5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x004d }
            r3 = 1
            r4[r3] = r5     // Catch:{ all -> 0x004d }
            r3 = 0
            r4[r3] = r2     // Catch:{ all -> 0x004d }
            r2 = 1378049443(0x52235da3, float:1.75412658E11)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x004d }
            if (r2 != 0) goto L_0x215d
            int r2 = android.graphics.drawable.Drawable.resolveOpacity(r3, r3)     // Catch:{ all -> 0x004d }
            r3 = 24
            int r44 = r2 + 24
            long r2 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x004d }
            r5 = 34241(0x85c1, float:4.7982E-41)
            int r6 = (r2 > r20 ? 1 : (r2 == r20 ? 0 : -1))
            int r5 = r5 - r6
            char r2 = (char) r5     // Catch:{ all -> 0x004d }
            long r5 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x004d }
            r7 = -1
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            int r3 = r3 + 664
            r5 = 0
            byte r6 = (byte) r5     // Catch:{ all -> 0x004d }
            r7 = 3
            int r10 = r6 + 3
            byte r8 = (byte) r10     // Catch:{ all -> 0x004d }
            int r9 = r8 + -3
            byte r7 = (byte) r9     // Catch:{ all -> 0x004d }
            r9 = 1
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x004d }
            m(r6, r8, r7, r10)     // Catch:{ all -> 0x004d }
            r6 = r10[r5]     // Catch:{ all -> 0x004d }
            r49 = r6
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            r6 = 4
            java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch:{ all -> 0x004d }
            r7[r5] = r38     // Catch:{ all -> 0x004d }
            java.lang.Class r5 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004d }
            r6 = 1
            r7[r6] = r5     // Catch:{ all -> 0x004d }
            java.lang.Class r5 = java.lang.Long.TYPE     // Catch:{ all -> 0x004d }
            r6 = 2
            r7[r6] = r5     // Catch:{ all -> 0x004d }
            java.lang.Class<long[]> r5 = long[].class
            r6 = 3
            r7[r6] = r5     // Catch:{ all -> 0x004d }
            r47 = -2101864051(0xffffffff82b8198d, float:-2.7051035E-37)
            r48 = 0
            r45 = r2
            r46 = r3
            r50 = r7
            java.lang.Object r2 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x215d:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x004d }
            r3 = 0
            java.lang.Object r2 = r2.invoke(r3, r4)     // Catch:{ all -> 0x004d }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x004d }
            long r2 = r2.longValue()     // Catch:{ all -> 0x004d }
            r4 = 961973298(0x39568c32, float:2.0460857E-4)
            long r4 = (long) r4
            long r6 = android.os.SystemClock.elapsedRealtime()
            int r7 = (int) r6
            r6 = 628(0x274, float:8.8E-43)
            long r8 = (long) r6
            long r13 = r8 * r4
            long r8 = r8 * r2
            long r8 = r8 + r13
            r6 = -627(0xfffffffffffffd8d, float:NaN)
            long r13 = (long) r6
            long r6 = (long) r7
            long r30 = r2 | r6
            long r39 = r4 ^ r36
            long r30 = r30 | r39
            long r30 = r30 * r13
            long r30 = r30 + r8
            long r8 = r2 ^ r36
            long r8 = r8 | r6
            long r8 = r8 ^ r36
            long r8 = r8 | r4
            long r13 = r13 * r8
            long r13 = r13 + r30
            r8 = 627(0x273, float:8.79E-43)
            long r8 = (long) r8
            long r30 = r6 ^ r36
            long r2 = r30 | r2
            long r2 = r2 ^ r36
            long r4 = r4 | r6
            long r4 = r4 ^ r36
            long r2 = r2 | r4
            long r8 = r8 * r2
            long r8 = r8 + r13
            r2 = 385925978(0x1700c35a, float:4.16056E-25)
            long r2 = (long) r2
            long r8 = r8 + r2
            r2 = 32
            long r3 = r8 >> r2
            int r2 = (int) r3
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            int r3 = r3.getPriority()
            int r4 = ~r3
            r5 = 311536757(0x1291ac75, float:9.1933E-28)
            r5 = r5 | r4
            int r5 = ~r5
            r6 = -2059251318(0xffffffff8542518a, float:-9.1368125E-36)
            r5 = r5 | r6
            r6 = 1748763168(0x683c0220, float:3.5513764E24)
            r6 = r6 | r4
            int r6 = ~r6
            r5 = r5 | r6
            r6 = -1048609(0xffffffffffefffdf, float:NaN)
            r3 = r3 | r6
            int r3 = ~r3
            r3 = r3 | r5
            int r3 = r3 * 590
            r6 = 1336014838(0x4fa1f7f6, float:5.4347643E9)
            int r3 = r3 + r6
            int r5 = r5 * -1180
            int r5 = r5 + r3
            r3 = -1748763169(0xffffffff97c3fddf, float:-1.2665666E-24)
            r3 = r3 | r4
            int r3 = ~r3
            r6 = -311536758(0xffffffffed6e538a, float:-4.6099016E27)
            r4 = r4 | r6
            int r4 = ~r4
            r3 = r3 | r4
            int r3 = r3 * 590
            int r3 = r3 + r5
            r2 = r2 & r3
            int r3 = (int) r8
            int r4 = android.os.Process.myUid()
            int r5 = ~r4
            r6 = 320857096(0x131fe408, float:2.018105E-27)
            r7 = r6 | r5
            int r7 = ~r7
            r8 = 1116369313(0x428a71a1, float:69.22193)
            r9 = r8 | r4
            int r9 = ~r9
            r7 = r7 | r9
            r9 = 217(0xd9, float:3.04E-43)
            int r7 = r7 * 217
            r10 = 2109772777(0x7dc093e9, float:3.199747E37)
            int r7 = r7 + r10
            r4 = r4 | r6
            int r4 = ~r4
            r6 = -1402992042(0xffffffffac600a56, float:-3.1838052E-12)
            r4 = r4 | r6
            int r4 = r4 * 217
            int r4 = r4 + r7
            r5 = r5 | r8
            int r5 = ~r5
            r6 = -320857097(0xffffffffece01bf7, float:-2.1674516E27)
            r5 = r5 | r6
            int r5 = r5 * 217
            int r5 = r5 + r4
            r3 = r3 & r5
            r2 = r2 | r3
            if (r2 == 0) goto L_0x2219
            r1 = 240(0xf0, float:3.36E-43)
        L_0x2216:
            r6 = 1
            goto L_0x2352
        L_0x2219:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 24
            if (r2 < r3) goto L_0x2221
            r1 = 0
            goto L_0x2216
        L_0x2221:
            r2 = 0
            int r3 = android.text.TextUtils.indexOf(r11, r11, r2, r2)
            int r3 = 127 - r3
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]
            java.lang.String r4 = "¦¥¤£¢"
            r6 = 0
            l(r6, r6, r3, r4, r5)
            r3 = r5[r2]
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r2 = r3.intern()
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.util.regex.Matcher r2 = r2.matcher(r11)
            java.io.File r3 = new java.io.File
            long r4 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            java.lang.String r6 = ""
            int r7 = (r4 > r20 ? 1 : (r4 == r20 ? 0 : -1))
            int r7 = r7 + 126
            r4 = 1
            java.lang.Object[] r5 = new java.lang.Object[r4]
            r4 = 0
            l(r4, r4, r7, r6, r5)
            r4 = 0
            r5 = r5[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r4 = r5.intern()
            r3.<init>(r4)
            java.io.File[] r3 = r3.listFiles()
            if (r3 == 0) goto L_0x2350
            r4 = 0
            r5 = 0
        L_0x2268:
            int r6 = r3.length
            if (r4 >= r6) goto L_0x2350
            int r6 = f9726i
            int r6 = r6 + 27
            int r6 = r6 % 128
            f9724g = r6
            r6 = 3
            if (r5 >= r6) goto L_0x2350
            r6 = r3[r4]
            if (r6 == 0) goto L_0x227d
            r7 = 1
        L_0x227b:
            r8 = 1
            goto L_0x227f
        L_0x227d:
            r7 = 0
            goto L_0x227b
        L_0x227f:
            if (r7 == r8) goto L_0x2283
            goto L_0x233c
        L_0x2283:
            boolean r6 = r6.isDirectory()
            if (r6 == 0) goto L_0x233c
            int r6 = f9724g
            int r6 = r6 + 87
            int r7 = r6 % 128
            f9726i = r7
            r7 = 2
            int r6 = r6 % r7
            if (r6 == 0) goto L_0x233e
            r6 = r3[r4]
            java.lang.String r6 = r6.getName()
            java.util.regex.Matcher r6 = r2.reset(r6)
            boolean r6 = r6.matches()
            if (r6 == 0) goto L_0x233c
            r6 = 1
            int r5 = r5 + r6
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r8 = r3[r4]
            java.lang.String r8 = r8.getAbsolutePath()
            r7.append(r8)
            int r8 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()
            r9 = 24
            int r8 = r8 >> r9
            int r8 = r8 + 127
            java.lang.Object[] r9 = new java.lang.Object[r6]
            java.lang.String r6 = ""
            r10 = 0
            l(r10, r10, r8, r6, r9)
            r6 = 0
            r8 = r9[r6]
            java.lang.String r8 = (java.lang.String) r8
            java.lang.String r6 = r8.intern()
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            java.io.BufferedInputStream r7 = new java.io.BufferedInputStream     // Catch:{ IOException -> 0x2329, all -> 0x2325 }
            java.io.FileInputStream r8 = new java.io.FileInputStream     // Catch:{ IOException -> 0x2329, all -> 0x2325 }
            r8.<init>(r6)     // Catch:{ IOException -> 0x2329, all -> 0x2325 }
            r7.<init>(r8)     // Catch:{ IOException -> 0x2329, all -> 0x2325 }
            r8 = r20
        L_0x22e2:
            int r6 = r7.read()     // Catch:{ IOException -> 0x231d, all -> 0x2319 }
            r10 = -1
            if (r6 == r10) goto L_0x231f
            r10 = 5
            long r8 = r8 << r10
            long r13 = (long) r6     // Catch:{ IOException -> 0x231d, all -> 0x2319 }
            long r8 = r8 ^ r13
            r13 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r8 = r8 & r13
            r6 = 0
            r10 = 1
        L_0x22f3:
            if (r6 >= r10) goto L_0x22e2
            r13 = r1[r6]     // Catch:{ IOException -> 0x231d, all -> 0x2319 }
            int r10 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r10 != 0) goto L_0x2316
            int r8 = f9724g
            int r8 = r8 + 115
            int r9 = r8 % 128
            f9726i = r9
            r9 = 2
            int r8 = r8 % r9
            if (r8 != 0) goto L_0x230e
            r7.close()     // Catch:{ Exception -> 0x230b }
            goto L_0x230c
        L_0x230b:
        L_0x230c:
            r10 = 1
            goto L_0x2336
        L_0x230e:
            r10 = 1
            int r6 = r6 + r10
            r7.close()     // Catch:{ Exception -> 0x2314 }
            goto L_0x2336
        L_0x2314:
            goto L_0x2336
        L_0x2316:
            r10 = 1
            int r6 = r6 + r10
            goto L_0x22f3
        L_0x2319:
            r0 = move-exception
            r1 = r0
            r5 = r7
            goto L_0x232b
        L_0x231d:
            goto L_0x2332
        L_0x231f:
            r7.close()     // Catch:{ Exception -> 0x2323 }
            goto L_0x2335
        L_0x2323:
            goto L_0x2335
        L_0x2325:
            r0 = move-exception
            r1 = r0
            r5 = 0
            goto L_0x232b
        L_0x2329:
            goto L_0x2331
        L_0x232b:
            if (r5 == 0) goto L_0x2330
            r5.close()     // Catch:{ Exception -> 0x2330 }
        L_0x2330:
            throw r1
        L_0x2331:
            r7 = 0
        L_0x2332:
            if (r7 == 0) goto L_0x2335
            goto L_0x231f
        L_0x2335:
            r6 = 0
        L_0x2336:
            if (r6 == 0) goto L_0x233c
            r1 = 241(0xf1, float:3.38E-43)
            goto L_0x2216
        L_0x233c:
            r6 = 1
            goto L_0x234d
        L_0x233e:
            r1 = r3[r4]
            java.lang.String r1 = r1.getName()
            java.util.regex.Matcher r1 = r2.reset(r1)
            r1.matches()
            r1 = 0
            throw r1
        L_0x234d:
            int r4 = r4 + r6
            goto L_0x2268
        L_0x2350:
            r6 = 1
            r1 = 0
        L_0x2352:
            if (r1 == 0) goto L_0x23bb
            r2 = 4
            java.lang.Object[] r2 = new java.lang.Object[r2]
            int[] r3 = new int[r6]
            r2[r6] = r3
            int[] r3 = new int[r6]
            r4 = 2
            r2[r4] = r3
            int[] r4 = new int[r6]
            r5 = 3
            r2[r5] = r4
            int[] r4 = (int[]) r4
            r5 = 0
            r4[r5] = r5
            int[] r3 = (int[]) r3
            r3[r5] = r1
            r1 = 0
            r2[r5] = r1
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            long r3 = r1.getId()
            int r1 = (int) r3
            r3 = -270614785(0xffffffffefdebeff, float:-1.3787314E29)
            r3 = r3 | r1
            int r3 = ~r3
            int r4 = ~r1
            r5 = 502626751(0x1df579bf, float:6.4976843E-21)
            r5 = r5 | r4
            int r5 = ~r5
            r3 = r3 | r5
            r5 = 497(0x1f1, float:6.96E-43)
            int r3 = r3 * 497
            r5 = 3263088(0x31ca70, float:4.57256E-39)
            int r3 = r3 + r5
            r5 = -485847352(0xffffffffe30a8ec8, float:-2.5559392E21)
            r4 = r4 | r5
            int r4 = ~r4
            r5 = 215232567(0xcd43037, float:3.269279E-31)
            r4 = r4 | r5
            r5 = 502626751(0x1df579bf, float:6.4976843E-21)
            r1 = r1 | r5
            int r1 = ~r1
            r1 = r1 | r4
            r4 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            r5 = 497(0x1f1, float:6.96E-43)
            int r1 = android.support.v4.media.session.h.k(r1, r5, r3, r4)
            int r3 = r1 << 13
            r1 = r1 ^ r3
            r3 = 17
            int r3 = r1 >>> 17
            r1 = r1 ^ r3
            r3 = 5
            int r3 = r1 << 5
            r1 = r1 ^ r3
            r3 = 1
            r3 = r2[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r1
            return r2
        L_0x23bb:
            r3 = 1
            r4 = 0
            long[] r1 = new long[r3]
            r5 = 472001035(0x1c222a0b, double:2.33199496E-315)
            r1[r4] = r5
            int r2 = android.view.KeyEvent.normalizeMetaState(r4)
            int r2 = r2 + 15
            byte r2 = (byte) r2
            long r5 = android.widget.ExpandableListView.getPackedPositionForChild(r4, r4)
            java.lang.String r7 = "\u0004\u001c\u001c\u0015 \u001c\u001c\u0004\u0012\u001c\u0007\u001a\u001f\u0015\u001e#\u000b\u001b\u0007\u001a\t\u001c"
            int r8 = (r5 > r20 ? 1 : (r5 == r20 ? 0 : -1))
            int r8 = r8 + 23
            java.lang.Object[] r5 = new java.lang.Object[r3]
            n(r7, r2, r8, r5)
            r2 = r5[r4]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream     // Catch:{ IOException -> 0x2421, all -> 0x241d }
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch:{ IOException -> 0x2421, all -> 0x241d }
            r4.<init>(r2)     // Catch:{ IOException -> 0x2421, all -> 0x241d }
            r3.<init>(r4)     // Catch:{ IOException -> 0x2421, all -> 0x241d }
            r4 = r20
        L_0x23ee:
            int r2 = r3.read()     // Catch:{ IOException -> 0x2415, all -> 0x2411 }
            r6 = -1
            if (r2 == r6) goto L_0x2417
            r6 = 5
            long r4 = r4 << r6
            long r6 = (long) r2     // Catch:{ IOException -> 0x2415, all -> 0x2411 }
            long r4 = r4 ^ r6
            r6 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r4 = r4 & r6
            r2 = 0
            r6 = 1
        L_0x23ff:
            if (r2 >= r6) goto L_0x23ee
            r7 = r1[r2]     // Catch:{ IOException -> 0x2415, all -> 0x2411 }
            int r9 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r9 != 0) goto L_0x240f
            int r1 = r2 + 1
            r3.close()     // Catch:{ Exception -> 0x240d }
            goto L_0x242e
        L_0x240d:
            goto L_0x242e
        L_0x240f:
            int r2 = r2 + r6
            goto L_0x23ff
        L_0x2411:
            r0 = move-exception
            r1 = r0
            r5 = r3
            goto L_0x2423
        L_0x2415:
            goto L_0x242a
        L_0x2417:
            r3.close()     // Catch:{ Exception -> 0x241b }
            goto L_0x242d
        L_0x241b:
            goto L_0x242d
        L_0x241d:
            r0 = move-exception
            r1 = r0
            r5 = 0
            goto L_0x2423
        L_0x2421:
            goto L_0x2429
        L_0x2423:
            if (r5 == 0) goto L_0x2428
            r5.close()     // Catch:{ Exception -> 0x2428 }
        L_0x2428:
            throw r1
        L_0x2429:
            r3 = 0
        L_0x242a:
            if (r3 == 0) goto L_0x242d
            goto L_0x2417
        L_0x242d:
            r1 = 0
        L_0x242e:
            if (r1 == 0) goto L_0x2432
            r1 = 1
            goto L_0x2433
        L_0x2432:
            r1 = 0
        L_0x2433:
            if (r1 == 0) goto L_0x2491
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r3 = new int[r2]
            r4 = 2
            r1[r4] = r3
            int[] r4 = new int[r2]
            r2 = 3
            r1[r2] = r4
            int[] r4 = (int[]) r4
            r2 = 0
            r4[r2] = r2
            int[] r3 = (int[]) r3
            r4 = 242(0xf2, float:3.39E-43)
            r3[r2] = r4
            r3 = 0
            r1[r2] = r3
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r2 = r2.freeMemory()
            int r3 = (int) r2
            int r2 = ~r3
            r4 = 526903801(0x1f67e9f9, float:4.910969E-20)
            r2 = r2 | r4
            int r2 = ~r2
            int r2 = r2 * 130
            r4 = -1059910135(0xffffffffc0d30e09, float:-6.5954633)
            int r2 = r2 + r4
            r4 = 526903801(0x1f67e9f9, float:4.910969E-20)
            r3 = r3 | r4
            int r3 = ~r3
            r4 = 272703857(0x10412171, float:3.80883E-29)
            r3 = r3 | r4
            r4 = 130(0x82, float:1.82E-43)
            r5 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            int r2 = android.support.v4.media.session.h.k(r3, r4, r2, r5)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            r3 = 17
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            r3 = 5
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r3 = 1
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x2491:
            r4 = 0
            r1 = -2135537705(0xffffffff80b647d7, float:-1.6739832E-38)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r1 != 0) goto L_0x24d7
            int r1 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x004d }
            int r1 = r1 >> 16
            r2 = 24
            int r44 = 24 - r1
            int r1 = android.view.View.MeasureSpec.getMode(r4)     // Catch:{ all -> 0x004d }
            char r1 = (char) r1     // Catch:{ all -> 0x004d }
            int r2 = android.graphics.Color.blue(r4)     // Catch:{ all -> 0x004d }
            int r2 = 1804 - r2
            byte r3 = (byte) r4     // Catch:{ all -> 0x004d }
            byte[] r4 = $$a     // Catch:{ all -> 0x004d }
            int r4 = r4.length     // Catch:{ all -> 0x004d }
            byte r4 = (byte) r4     // Catch:{ all -> 0x004d }
            r5 = 4
            int r6 = r4 + -4
            byte r5 = (byte) r6     // Catch:{ all -> 0x004d }
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x004d }
            m(r3, r4, r5, r7)     // Catch:{ all -> 0x004d }
            r3 = 0
            r4 = r7[r3]     // Catch:{ all -> 0x004d }
            r49 = r4
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch:{ all -> 0x004d }
            r47 = 1345127417(0x502d03f9, float:1.16108749E10)
            r48 = 0
            r45 = r1
            r46 = r2
            r50 = r4
            java.lang.Object r1 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x24d7:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004d }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r2)     // Catch:{ all -> 0x004d }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004d }
            long r1 = r1.longValue()     // Catch:{ all -> 0x004d }
            r3 = 721577276(0x2b02653c, float:4.632577E-13)
            long r3 = (long) r3
            long r5 = android.os.Process.getElapsedCpuTime()
            int r6 = (int) r5
            r5 = -209(0xffffffffffffff2f, float:NaN)
            long r7 = (long) r5
            long r9 = r7 * r3
            long r7 = r7 * r1
            long r7 = r7 + r9
            r5 = 210(0xd2, float:2.94E-43)
            long r9 = (long) r5
            long r13 = r3 ^ r36
            long r30 = r1 ^ r36
            long r39 = r13 | r30
            long r39 = r39 ^ r36
            long r39 = r39 * r9
            long r39 = r39 + r7
            long r5 = (long) r6
            long r7 = r5 ^ r36
            long r41 = r30 | r7
            long r41 = r41 ^ r36
            long r44 = r13 | r5
            long r44 = r44 ^ r36
            long r41 = r41 | r44
            long r41 = r41 * r9
            long r41 = r41 + r39
            long r7 = r7 | r13
            long r1 = r1 | r7
            long r1 = r1 ^ r36
            long r3 = r30 | r3
            long r3 = r3 | r5
            long r3 = r3 ^ r36
            long r1 = r1 | r3
            long r9 = r9 * r1
            long r9 = r9 + r41
            r1 = 1236730591(0x49b702df, float:1499227.9)
            long r1 = (long) r1
            long r9 = r9 + r1
            r1 = 32
            long r2 = r9 >> r1
            int r1 = (int) r2
            int r2 = java.lang.Thread.activeCount()
            int r3 = ~r2
            r4 = 1222510160(0x48de0650, float:454706.5)
            r5 = r4 | r3
            int r5 = ~r5
            r6 = 1635230724(0x6177a404, float:2.8551027E20)
            r7 = r6 | r2
            int r7 = ~r7
            r5 = r5 | r7
            r7 = 217(0xd9, float:3.04E-43)
            int r5 = r5 * 217
            r8 = 2088440633(0x7c7b1339, float:5.2146256E36)
            int r5 = r5 + r8
            r2 = r2 | r4
            int r2 = ~r2
            r4 = -1778361941(0xffffffff960059ab, float:-1.0368052E-25)
            r2 = r2 | r4
            int r2 = r2 * 217
            int r2 = r2 + r5
            r3 = r3 | r6
            int r3 = ~r3
            r4 = -1222510161(0xffffffffb721f9af, float:-9.654482E-6)
            r3 = r3 | r4
            int r3 = r3 * 217
            int r3 = r3 + r2
            r1 = r1 & r3
            int r2 = (int) r9
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
            long r3 = r3.maxMemory()
            int r4 = (int) r3
            r3 = -1079427163(0xffffffffbfa93fa5, float:-1.3222548)
            r3 = r3 | r4
            int r3 = ~r3
            int r5 = ~r4
            r6 = -673720738(0xffffffffd7d7d65e, float:-4.746314E14)
            r6 = r6 | r5
            int r6 = ~r6
            r3 = r3 | r6
            r6 = 497(0x1f1, float:6.96E-43)
            int r3 = r3 * 497
            r6 = -495883766(0xffffffffe2716a0a, float:-1.11332656E21)
            int r3 = r3 + r6
            r6 = -1104592987(0xffffffffbe293fa5, float:-0.16528185)
            r5 = r5 | r6
            int r5 = ~r5
            r6 = 25165824(0x1800000, float:4.7019774E-38)
            r5 = r5 | r6
            r6 = -673720738(0xffffffffd7d7d65e, float:-4.746314E14)
            r4 = r4 | r6
            int r4 = ~r4
            r4 = r4 | r5
            r5 = 497(0x1f1, float:6.96E-43)
            int r4 = r4 * 497
            int r4 = r4 + r3
            r2 = r2 & r4
            r1 = r1 | r2
            if (r1 == 0) goto L_0x2591
            r1 = 1
            goto L_0x2592
        L_0x2591:
            r1 = 0
        L_0x2592:
            if (r1 == 0) goto L_0x25fd
            r1 = 4
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r1 = 1
            int[] r3 = new int[r1]
            r2[r1] = r3
            int[] r3 = new int[r1]
            r4 = 2
            r2[r4] = r3
            int[] r4 = new int[r1]
            r1 = 3
            r2[r1] = r4
            int[] r4 = (int[]) r4
            r1 = 0
            r4[r1] = r1
            int[] r3 = (int[]) r3
            r4 = 264(0x108, float:3.7E-43)
            r3[r1] = r4
            r3 = 0
            r2[r1] = r3
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            int r1 = r1.getPriority()
            r3 = 196539747(0xbb6f563, float:7.0473067E-32)
            r3 = r3 | r1
            int r3 = ~r3
            r4 = -201258872(0xfffffffff4010888, float:-4.0892293E31)
            r3 = r3 | r4
            r4 = 57295636(0x36a4314, float:6.884342E-37)
            r4 = r4 | r1
            int r4 = ~r4
            r3 = r3 | r4
            int r3 = r3 * -744
            r4 = 378871455(0x16951e9f, float:2.4091573E-25)
            int r3 = r3 + r4
            int r4 = ~r1
            r5 = 52576512(0x3224100, float:4.7682138E-37)
            r4 = r4 | r5
            r5 = 744(0x2e8, float:1.043E-42)
            int r4 = r4 * 744
            int r4 = r4 + r3
            r3 = 201258871(0xbfef777, float:9.8209585E-32)
            r1 = r1 | r3
            r3 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            int r1 = android.support.v4.media.session.h.k(r1, r5, r4, r3)
            int r3 = r1 << 13
            r1 = r1 ^ r3
            r3 = 17
            int r4 = r1 >>> 17
            r1 = r1 ^ r4
            r3 = 5
            int r4 = r1 << 5
            r1 = r1 ^ r4
            r3 = 1
            r4 = r2[r3]
            int[] r4 = (int[]) r4
            r3 = 0
            r4[r3] = r1
        L_0x25fa:
            r1 = 3
            goto L_0x2b6d
        L_0x25fd:
            r3 = 0
            r1 = -49596118(0xfffffffffd0b392a, float:-1.1566219E37)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r1 != 0) goto L_0x2632
            r2 = 48
            int r1 = android.text.TextUtils.indexOf(r11, r2, r3)     // Catch:{ all -> 0x004d }
            int r4 = r1 + 25
            int r1 = android.text.TextUtils.indexOf(r11, r11, r3)     // Catch:{ all -> 0x004d }
            char r5 = (char) r1     // Catch:{ all -> 0x004d }
            int r1 = android.view.KeyEvent.normalizeMetaState(r3)     // Catch:{ all -> 0x004d }
            int r6 = 855 - r1
            byte r1 = (byte) r3     // Catch:{ all -> 0x004d }
            byte r2 = (byte) r1     // Catch:{ all -> 0x004d }
            byte r7 = (byte) r2     // Catch:{ all -> 0x004d }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004d }
            m(r1, r2, r7, r9)     // Catch:{ all -> 0x004d }
            r1 = r9[r3]     // Catch:{ all -> 0x004d }
            r9 = r1
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x004d }
            java.lang.Class[] r10 = new java.lang.Class[r3]     // Catch:{ all -> 0x004d }
            r7 = 764443908(0x2d907d04, float:1.6426423E-11)
            r8 = 0
            java.lang.Object r1 = com.facetec.sdk.jf.c(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x004d }
        L_0x2632:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004d }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r2)     // Catch:{ all -> 0x004d }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004d }
            long r1 = r1.longValue()     // Catch:{ all -> 0x004d }
            r3 = 1552237725(0x5c85449d, float:3.00092904E17)
            long r3 = (long) r3
            java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
            long r5 = r5.totalMemory()
            int r6 = (int) r5
            r5 = -949(0xfffffffffffffc4b, float:NaN)
            long r7 = (long) r5
            long r9 = r7 * r3
            long r7 = r7 * r1
            long r7 = r7 + r9
            r5 = 1900(0x76c, float:2.662E-42)
            long r9 = (long) r5
            long r13 = r1 ^ r36
            long r5 = (long) r6
            long r30 = r5 ^ r36
            long r13 = r13 | r30
            long r13 = r13 ^ r36
            long r39 = r3 ^ r36
            long r39 = r39 | r5
            long r39 = r39 ^ r36
            long r13 = r13 | r39
            long r9 = r9 * r13
            long r9 = r9 + r7
            r7 = -950(0xfffffffffffffc4a, float:NaN)
            long r7 = (long) r7
            long r13 = r30 | r3
            long r13 = r13 ^ r36
            long r39 = r1 | r5
            long r39 = r39 ^ r36
            long r13 = r13 | r39
            long r7 = r7 * r13
            long r7 = r7 + r9
            r9 = 950(0x3b6, float:1.331E-42)
            long r9 = (long) r9
            long r1 = r30 | r1
            long r1 = r1 ^ r36
            long r3 = r3 | r5
            long r3 = r3 ^ r36
            long r1 = r1 | r3
            long r9 = r9 * r1
            long r9 = r9 + r7
            r1 = 251831641(0xf02a559, float:6.44134E-30)
            long r1 = (long) r1
            long r9 = r9 + r1
            r1 = 32
            long r2 = r9 >> r1
            int r1 = (int) r2
            long r2 = android.os.SystemClock.uptimeMillis()
            int r3 = (int) r2
            int r2 = ~r3
            r3 = 2055139253(0x7a7eefb5, float:3.309263E35)
            r3 = r3 | r2
            r4 = 494(0x1ee, float:6.92E-43)
            int r3 = r3 * 494
            r5 = -218937262(0xfffffffff2f34852, float:-9.637413E30)
            int r3 = r3 + r5
            r5 = 2015675056(0x7824c2b0, float:1.336696E34)
            r2 = r2 | r5
            int r2 = ~r2
            r5 = 1516154805(0x5a5eafb5, float:1.56701592E16)
            r2 = r2 | r5
            int r2 = r2 * 494
            int r2 = r2 + r3
            r1 = r1 & r2
            int r2 = (int) r9
            java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
            long r3 = r3.totalMemory()
            int r4 = (int) r3
            int r3 = ~r4
            r5 = 1853773242(0x6e7e55ba, float:1.9678207E28)
            r3 = r3 | r5
            int r3 = r3 * 1444
            r5 = 1153123995(0x44bb469b, float:1498.2064)
            int r3 = r3 + r5
            r5 = -1645598136(0xffffffff9dea2a48, float:-6.1983002E-21)
            r5 = r5 | r4
            int r5 = ~r5
            r6 = 1645499826(0x621455b2, float:6.840733E20)
            r5 = r5 | r6
            r6 = 208371725(0xc6b800d, float:1.8142275E-31)
            r4 = r4 | r6
            int r4 = ~r4
            r4 = r4 | r5
            r5 = -1444(0xfffffffffffffa5c, float:NaN)
            r6 = 1605514906(0x5fb2369a, float:2.5683241E19)
            int r3 = android.support.v4.media.session.h.k(r4, r5, r3, r6)
            r2 = r2 & r3
            r1 = r1 | r2
            if (r1 == 0) goto L_0x26e6
            r1 = 79
            goto L_0x26e8
        L_0x26e6:
            r1 = 20
        L_0x26e8:
            r2 = 20
            if (r1 == r2) goto L_0x26ef
            r1 = 281(0x119, float:3.94E-43)
            goto L_0x26f0
        L_0x26ef:
            r1 = 0
        L_0x26f0:
            if (r1 == 0) goto L_0x274a
            r2 = 4
            java.lang.Object[] r3 = new java.lang.Object[r2]
            r2 = 1
            int[] r4 = new int[r2]
            r3[r2] = r4
            int[] r4 = new int[r2]
            r5 = 2
            r3[r5] = r4
            int[] r5 = new int[r2]
            r2 = 3
            r3[r2] = r5
            int[] r5 = (int[]) r5
            r2 = 0
            r5[r2] = r2
            int[] r4 = (int[]) r4
            r4[r2] = r1
            r1 = 0
            r3[r2] = r1
            int r1 = java.lang.Thread.activeCount()
            int r1 = ~r1
            r2 = -202146821(0xfffffffff3f37bfb, float:-3.8581627E31)
            r2 = r2 | r1
            r4 = 494(0x1ee, float:6.92E-43)
            int r2 = r2 * 494
            r5 = -1907866347(0xffffffff8e484515, float:-2.4685165E-30)
            int r2 = r2 + r5
            r5 = -225219605(0xfffffffff2936beb, float:-5.8399694E30)
            r1 = r1 | r5
            int r1 = ~r1
            r5 = 299980952(0x11e15898, float:3.555334E-28)
            r1 = r1 | r5
            r5 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            int r1 = android.support.v4.media.session.h.k(r1, r4, r2, r5)
            int r2 = r1 << 13
            r1 = r1 ^ r2
            r2 = 17
            int r4 = r1 >>> 17
            r1 = r1 ^ r4
            r2 = 5
            int r4 = r1 << 5
            r1 = r1 ^ r4
            r2 = 1
            r4 = r3[r2]
            int[] r4 = (int[]) r4
            r2 = 0
            r4[r2] = r1
            r2 = r3
        L_0x2746:
            r1 = 3
            r3 = 0
            goto L_0x2b6d
        L_0x274a:
            r1 = 651076159(0x26cea23f, float:1.4338098E-15)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r1 != 0) goto L_0x2786
            float r1 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x004d }
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            int r3 = r1 + 23
            int r1 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x004d }
            int r1 = r1 >> 16
            int r1 = 32492 - r1
            char r4 = (char) r1     // Catch:{ all -> 0x004d }
            int r1 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x004d }
            int r1 = r1 >> 16
            int r5 = r1 + 2042
            r1 = 0
            byte r2 = (byte) r1     // Catch:{ all -> 0x004d }
            byte r6 = (byte) r2     // Catch:{ all -> 0x004d }
            byte r7 = (byte) r6     // Catch:{ all -> 0x004d }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004d }
            m(r2, r6, r7, r9)     // Catch:{ all -> 0x004d }
            r2 = r9[r1]     // Catch:{ all -> 0x004d }
            r8 = r2
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x004d }
            java.lang.Class[] r9 = new java.lang.Class[r1]     // Catch:{ all -> 0x004d }
            r6 = -162142703(0xfffffffff655e611, float:-1.08459525E33)
            r7 = 0
            java.lang.Object r1 = com.facetec.sdk.jf.c(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x004d }
        L_0x2786:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004d }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r2)     // Catch:{ all -> 0x004d }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004d }
            long r1 = r1.longValue()     // Catch:{ all -> 0x004d }
            r3 = -864801649(0xffffffffcc742c8f, float:-6.4008764E7)
            long r3 = (long) r3
            java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
            long r5 = r5.freeMemory()
            int r6 = (int) r5
            r5 = 860(0x35c, float:1.205E-42)
            long r7 = (long) r5
            long r7 = r7 * r3
            r5 = -858(0xfffffffffffffca6, float:NaN)
            long r9 = (long) r5
            long r9 = r9 * r1
            long r9 = r9 + r7
            r5 = -859(0xfffffffffffffca5, float:NaN)
            long r7 = (long) r5
            long r5 = (long) r6
            long r13 = r3 | r5
            long r7 = r7 * r13
            long r7 = r7 + r9
            r9 = 859(0x35b, float:1.204E-42)
            long r9 = (long) r9
            long r13 = r5 ^ r36
            long r30 = r13 | r3
            long r30 = r30 ^ r36
            long r39 = r3 ^ r36
            long r1 = r1 ^ r36
            long r39 = r39 | r1
            long r5 = r39 | r5
            long r5 = r5 ^ r36
            long r5 = r30 | r5
            long r5 = r5 * r9
            long r5 = r5 + r7
            long r7 = r1 | r13
            long r7 = r7 ^ r36
            long r1 = r1 | r3
            long r1 = r1 ^ r36
            long r1 = r1 | r7
            long r9 = r9 * r1
            long r9 = r9 + r5
            r1 = 1672856057(0x63b5c1f9, float:6.705676E21)
            long r1 = (long) r1
            long r9 = r9 + r1
            r1 = 32
            long r2 = r9 >> r1
            int r1 = (int) r2
            long r2 = android.os.Process.getElapsedCpuTime()
            int r3 = (int) r2
            r2 = 1202903277(0x47b2d8ed, float:91569.85)
            r4 = r2 | r3
            int r4 = ~r4
            r5 = 1654837607(0x62a2d167, float:1.5017308E21)
            r4 = r4 | r5
            int r4 = r4 * -964
            r5 = -984744626(0xffffffffc54dfd4e, float:-3295.8315)
            int r4 = r4 + r5
            int r3 = ~r3
            r2 = r2 | r3
            int r2 = ~r2
            r3 = 536871170(0x20000102, float:1.0842355E-19)
            r2 = r2 | r3
            int r2 = r2 * -964
            int r2 = r2 + r4
            r1 = r1 & r2
            int r2 = (int) r9
            int r3 = java.lang.Thread.activeCount()
            r4 = -1013228505(0xffffffffc39b5c27, float:-310.71994)
            r5 = r4 | r3
            int r5 = ~r5
            r6 = 1368761765(0x5195a5a5, float:8.0341148E10)
            r5 = r5 | r6
            int r5 = r5 * 262
            r6 = 1103378057(0x41c43689, float:24.526628)
            int r5 = r5 + r6
            int r3 = ~r3
            r3 = r3 | r4
            int r3 = ~r3
            r4 = 1368761765(0x5195a5a5, float:8.0341148E10)
            r3 = r3 | r4
            int r3 = r3 * 262
            int r3 = r3 + r5
            r2 = r2 & r3
            r1 = r1 | r2
            if (r1 == 0) goto L_0x2887
            r1 = 4
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r1 = 1
            int[] r3 = new int[r1]
            r2[r1] = r3
            int[] r3 = new int[r1]
            r4 = 2
            r2[r4] = r3
            int[] r4 = new int[r1]
            r1 = 3
            r2[r1] = r4
            int[] r4 = (int[]) r4
            r1 = 0
            r4[r1] = r1
            int[] r3 = (int[]) r3
            r4 = 268(0x10c, float:3.76E-43)
            r3[r1] = r4
            r3 = 0
            r2[r1] = r3
            r1 = 1625551833(0x60e3f3d9, float:1.3140569E20)
            int r1 = android.support.v4.media.session.h.i(r1)
            r3 = -960868606(0xffffffffc6ba4f02, float:-23847.504)
            r3 = r3 | r1
            int r3 = ~r3
            r4 = 289505400(0x11418078, float:1.5264603E-28)
            r3 = r3 | r4
            int r4 = r3 * 992
            r5 = -1094463001(0xffffffffbec3d1e7, float:-0.3824608)
            int r4 = r4 + r5
            int r5 = ~r1
            r6 = -35670017(0xfffffffffddfb7ff, float:-3.717165E37)
            r5 = r5 | r6
            int r5 = ~r5
            r3 = r3 | r5
            int r3 = r3 * -496
            int r3 = r3 + r4
            r4 = 496(0x1f0, float:6.95E-43)
            r5 = -707033222(0xffffffffd5db877a, float:-3.01718642E13)
            r1 = r1 | r5
            r5 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            int r1 = android.support.v4.media.session.h.k(r1, r4, r3, r5)
            int r3 = r1 << 13
            r1 = r1 ^ r3
            r3 = 17
            int r4 = r1 >>> 17
            r1 = r1 ^ r4
            r3 = 5
            int r4 = r1 << 5
            r1 = r1 ^ r4
            r3 = 1
            r4 = r2[r3]
            int[] r4 = (int[]) r4
            r3 = 0
            r4[r3] = r1
            goto L_0x25fa
        L_0x2887:
            r1 = 651075198(0x26ce9e7e, float:1.4337081E-15)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r1 != 0) goto L_0x28c4
            int r1 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x004d }
            int r1 = r1 >> 16
            int r2 = 23 - r1
            r1 = 48
            int r3 = android.text.TextUtils.indexOf(r11, r1)     // Catch:{ all -> 0x004d }
            int r3 = 32491 - r3
            char r3 = (char) r3     // Catch:{ all -> 0x004d }
            int r4 = android.text.TextUtils.lastIndexOf(r11, r1)     // Catch:{ all -> 0x004d }
            int r4 = r4 + 2043
            r1 = 0
            byte r5 = (byte) r1     // Catch:{ all -> 0x004d }
            r6 = 1
            int r7 = r5 + 1
            byte r7 = (byte) r7     // Catch:{ all -> 0x004d }
            int r8 = r7 + -1
            byte r8 = (byte) r8     // Catch:{ all -> 0x004d }
            java.lang.Object[] r9 = new java.lang.Object[r6]     // Catch:{ all -> 0x004d }
            m(r5, r7, r8, r9)     // Catch:{ all -> 0x004d }
            r5 = r9[r1]     // Catch:{ all -> 0x004d }
            r7 = r5
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x004d }
            java.lang.Class[] r8 = new java.lang.Class[r1]     // Catch:{ all -> 0x004d }
            r5 = -162145712(0xfffffffff655da50, float:-1.0843624E33)
            r6 = 0
            java.lang.Object r1 = com.facetec.sdk.jf.c(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x004d }
        L_0x28c4:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004d }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r2)     // Catch:{ all -> 0x004d }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004d }
            long r1 = r1.longValue()     // Catch:{ all -> 0x004d }
            r3 = -662457511(0xffffffffd883b359, float:-1.15845052E15)
            long r3 = (long) r3
            int r5 = android.os.Process.myPid()
            r6 = -159(0xffffffffffffff61, float:NaN)
            long r6 = (long) r6
            long r8 = r6 * r3
            long r6 = r6 * r1
            long r6 = r6 + r8
            r8 = 160(0xa0, float:2.24E-43)
            long r8 = (long) r8
            long r13 = r3 ^ r36
            long r13 = r13 | r1
            long r13 = r13 * r8
            long r13 = r13 + r6
            r6 = -160(0xffffffffffffff60, float:NaN)
            long r6 = (long) r6
            r30 = r13
            long r12 = (long) r5
            long r12 = r12 ^ r36
            long r14 = r12 | r3
            long r14 = r14 ^ r36
            long r39 = r3 | r1
            long r39 = r39 ^ r36
            long r14 = r14 | r39
            long r6 = r6 * r14
            long r6 = r6 + r30
            long r1 = r1 ^ r36
            long r1 = r1 | r12
            long r1 = r1 ^ r36
            long r1 = r1 | r3
            long r8 = r8 * r1
            long r8 = r8 + r6
            r1 = 1455203676(0x56bca55c, float:1.037092E14)
            long r1 = (long) r1
            long r8 = r8 + r1
            r1 = 32
            long r2 = r8 >> r1
            int r1 = (int) r2
            int r2 = java.lang.Thread.activeCount()
            r3 = -161632814(0xfffffffff65dadd2, float:-1.124046E33)
            r4 = r3 | r2
            int r4 = ~r4
            r5 = 1168789840(0x45aa5150, float:5450.164)
            r4 = r4 | r5
            int r4 = r4 * 398
            r5 = 1209147124(0x48121ef4, float:149627.81)
            int r4 = r4 + r5
            int r2 = ~r2
            r2 = r2 | r3
            int r2 = ~r2
            r3 = 1168789840(0x45aa5150, float:5450.164)
            r2 = r2 | r3
            int r2 = r2 * 398
            int r2 = r2 + r4
            r1 = r1 & r2
            int r2 = (int) r8
            long r3 = android.os.Process.getElapsedCpuTime()
            int r4 = (int) r3
            int r3 = ~r4
            r5 = 1302855079(0x4da7fda7, float:3.52302304E8)
            r5 = r5 | r3
            int r5 = ~r5
            r6 = 134371330(0x8025802, float:3.9223905E-34)
            r5 = r5 | r6
            r6 = -1286044675(0xffffffffb35883fd, float:-5.041146E-8)
            r4 = r4 | r6
            int r4 = ~r4
            r4 = r4 | r5
            int r4 = r4 * -68
            r5 = -1575957887(0xffffffffa210ca81, float:-1.9622844E-18)
            int r4 = r4 + r5
            r5 = -1151673345(0xffffffffbb5adbff, float:-0.0033395288)
            r5 = r5 | r3
            int r5 = ~r5
            int r5 = r5 * -68
            int r5 = r5 + r4
            r4 = 1286044674(0x4ca77c02, float:8.7810064E7)
            r3 = r3 | r4
            int r3 = ~r3
            r4 = 151181735(0x902d9a7, float:1.575052E-33)
            r3 = r3 | r4
            int r3 = r3 * 68
            int r3 = r3 + r5
            r2 = r2 & r3
            r1 = r1 | r2
            if (r1 == 0) goto L_0x29bd
            r1 = 4
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r1 = 1
            int[] r3 = new int[r1]
            r2[r1] = r3
            int[] r3 = new int[r1]
            r4 = 2
            r2[r4] = r3
            int[] r4 = new int[r1]
            r1 = 3
            r2[r1] = r4
            int[] r4 = (int[]) r4
            r1 = 0
            r4[r1] = r1
            int[] r3 = (int[]) r3
            r4 = 266(0x10a, float:3.73E-43)
            r3[r1] = r4
            r3 = 0
            r2[r1] = r3
            long r3 = android.os.SystemClock.elapsedRealtime()
            int r1 = (int) r3
            r3 = -676094764(0xffffffffd7b39cd4, float:-3.94972306E14)
            r1 = r1 | r3
            int r1 = ~r1
            r3 = -1064172460(0xffffffffc0920454, float:-4.5630283)
            r3 = r3 | r1
            int r3 = r3 * -196
            r4 = -919353657(0xffffffffc933c6c7, float:-736364.44)
            int r3 = r3 + r4
            r4 = 388077696(0x17219880, float:5.221439E-25)
            r1 = r1 | r4
            r4 = 196(0xc4, float:2.75E-43)
            r5 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            int r1 = android.support.v4.media.session.h.k(r1, r4, r3, r5)
            int r3 = r1 << 13
            r1 = r1 ^ r3
            r3 = 17
            int r4 = r1 >>> 17
            r1 = r1 ^ r4
            r3 = 5
            int r4 = r1 << 5
            r1 = r1 ^ r4
            r3 = 1
            r4 = r2[r3]
            int[] r4 = (int[]) r4
            r3 = 0
            r4[r3] = r1
            goto L_0x25fa
        L_0x29bd:
            r3 = 0
            r1 = -2136815869(0xffffffff80a2c703, float:-1.4948742E-38)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r1 != 0) goto L_0x2a09
            long r1 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x004d }
            int r4 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            int r44 = 25 - r4
            long r1 = android.widget.ExpandableListView.getPackedPositionForChild(r3, r3)     // Catch:{ all -> 0x004d }
            r4 = 41500(0xa21c, float:5.8154E-41)
            int r5 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            int r4 = r4 - r5
            char r1 = (char) r4     // Catch:{ all -> 0x004d }
            int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x004d }
            int r2 = r2 >> 16
            int r2 = r2 + 1394
            byte r4 = (byte) r3     // Catch:{ all -> 0x004d }
            byte[] r3 = $$a     // Catch:{ all -> 0x004d }
            int r3 = r3.length     // Catch:{ all -> 0x004d }
            byte r3 = (byte) r3     // Catch:{ all -> 0x004d }
            r5 = 4
            int r6 = r3 + -4
            byte r5 = (byte) r6     // Catch:{ all -> 0x004d }
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x004d }
            m(r4, r3, r5, r7)     // Catch:{ all -> 0x004d }
            r3 = 0
            r4 = r7[r3]     // Catch:{ all -> 0x004d }
            r49 = r4
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            java.lang.Class[] r4 = new java.lang.Class[r3]     // Catch:{ all -> 0x004d }
            r47 = 1345946413(0x5039832d, float:1.24495268E10)
            r48 = 0
            r45 = r1
            r46 = r2
            r50 = r4
            java.lang.Object r1 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x2a09:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004d }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r2)     // Catch:{ all -> 0x004d }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004d }
            long r1 = r1.longValue()     // Catch:{ all -> 0x004d }
            r3 = 55423840(0x34db360, float:6.045E-37)
            long r3 = (long) r3
            long r5 = android.os.SystemClock.uptimeMillis()
            int r6 = (int) r5
            r5 = 905(0x389, float:1.268E-42)
            long r7 = (long) r5
            long r7 = r7 * r3
            r5 = -903(0xfffffffffffffc79, float:NaN)
            long r9 = (long) r5
            long r9 = r9 * r1
            long r9 = r9 + r7
            r5 = -1808(0xfffffffffffff8f0, float:NaN)
            long r7 = (long) r5
            long r13 = r3 ^ r36
            long r5 = (long) r6
            long r30 = r13 | r5
            long r30 = r30 ^ r36
            long r39 = r5 ^ r36
            long r41 = r39 | r1
            long r41 = r41 ^ r36
            long r30 = r30 | r41
            long r7 = r7 * r30
            long r7 = r7 + r9
            r9 = 904(0x388, float:1.267E-42)
            long r9 = (long) r9
            long r30 = r1 ^ r36
            long r41 = r13 | r30
            long r41 = r41 | r5
            long r41 = r41 ^ r36
            long r3 = r39 | r3
            long r39 = r3 | r1
            long r39 = r39 ^ r36
            long r39 = r41 | r39
            long r39 = r39 * r9
            long r39 = r39 + r7
            long r1 = r1 | r13
            long r1 = r1 ^ r36
            long r5 = r30 | r5
            long r5 = r5 ^ r36
            long r1 = r1 | r5
            long r3 = r3 ^ r36
            long r1 = r1 | r3
            long r9 = r9 * r1
            long r9 = r9 + r39
            r1 = 391179431(0x1750eca7, float:6.750712E-25)
            long r1 = (long) r1
            long r9 = r9 + r1
            r1 = 32
            long r2 = r9 >> r1
            int r1 = (int) r2
            int r2 = android.support.v4.media.session.h.h()
            int r2 = ~r2
            r3 = -539074561(0xffffffffdfde5fff, float:-3.2047613E19)
            r3 = r3 | r2
            r4 = 494(0x1ee, float:6.92E-43)
            int r3 = r3 * 494
            r5 = -1264805642(0xffffffffb49c98f6, float:-2.9168558E-7)
            int r3 = r3 + r5
            r5 = 524574425(0x1f445ed9, float:4.158307E-20)
            r2 = r2 | r5
            int r2 = ~r2
            r5 = -690071561(0xffffffffd6de57f7, float:-1.22234694E14)
            r2 = r2 | r5
            int r2 = r2 * 494
            int r2 = r2 + r3
            r1 = r1 & r2
            int r2 = (int) r9
            int r3 = android.support.v4.media.session.h.h()
            r4 = 496870475(0x1d9da44b, float:4.172743E-21)
            r5 = r4 | r3
            int r5 = ~r5
            r6 = -1033745760(0xffffffffc2624aa0, float:-56.572876)
            r5 = r5 | r6
            int r5 = r5 * 336
            r6 = -501357939(0xffffffffe21de28d, float:-7.281159E20)
            int r5 = r5 + r6
            r6 = -940355935(0xffffffffc7f34ea1, float:-124573.26)
            r7 = r6 | r3
            int r7 = ~r7
            r8 = 403480650(0x180ca04a, float:1.8175501E-24)
            r7 = r7 | r8
            int r7 = r7 * -168
            int r7 = r7 + r5
            int r3 = ~r3
            r3 = r3 | r6
            int r3 = ~r3
            r3 = r3 | r4
            int r3 = r3 * 168
            int r3 = r3 + r7
            r2 = r2 & r3
            r1 = r1 | r2
            if (r1 == 0) goto L_0x2b13
            r1 = 4
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r1 = 1
            int[] r3 = new int[r1]
            r2[r1] = r3
            int[] r3 = new int[r1]
            r4 = 2
            r2[r4] = r3
            int[] r4 = new int[r1]
            r1 = 3
            r2[r1] = r4
            int[] r4 = (int[]) r4
            r1 = 0
            r4[r1] = r1
            int[] r3 = (int[]) r3
            r4 = 280(0x118, float:3.92E-43)
            r3[r1] = r4
            r3 = 0
            r2[r1] = r3
            int r1 = android.os.Process.myPid()
            int r1 = ~r1
            r3 = -864400722(0xffffffffcc7a4aae, float:-6.5612472E7)
            r3 = r3 | r1
            int r3 = ~r3
            r4 = 610565337(0x24647cd9, float:4.954537E-17)
            r3 = r3 | r4
            int r3 = r3 * -933
            r5 = 2007633710(0x77aa0f2e, float:6.8984246E33)
            int r3 = r3 + r5
            r1 = r1 | r4
            int r1 = ~r1
            r4 = -937819610(0xffffffffc81a0226, float:-157704.6)
            r1 = r1 | r4
            r4 = 933(0x3a5, float:1.307E-42)
            r5 = -495433169(0xffffffffe2784a2f, float:-1.1450345E21)
            int r1 = android.support.v4.media.session.h.k(r1, r4, r3, r5)
            int r3 = r1 << 13
            r1 = r1 ^ r3
            r3 = 17
            int r4 = r1 >>> 17
            r1 = r1 ^ r4
            r3 = 5
            int r4 = r1 << 5
            r1 = r1 ^ r4
            r3 = 1
            r4 = r2[r3]
            int[] r4 = (int[]) r4
            r5 = 0
            r4[r5] = r1
            goto L_0x2746
        L_0x2b13:
            r1 = 4
            r3 = 1
            r5 = 0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            int[] r1 = new int[r3]
            r2[r3] = r1
            int[] r1 = new int[r3]
            r4 = 2
            r2[r4] = r1
            int[] r4 = new int[r3]
            r3 = 3
            r2[r3] = r4
            int[] r4 = (int[]) r4
            r4[r5] = r5
            int[] r1 = (int[]) r1
            r1[r5] = r5
            r1 = 0
            r2[r5] = r1
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
            long r3 = r1.freeMemory()
            int r1 = (int) r3
            int r1 = ~r1
            r3 = 429687445(0x199c8295, float:1.6182764E-23)
            r1 = r1 | r3
            int r1 = ~r1
            r3 = 135791125(0x8180215, float:4.5743284E-34)
            r3 = r3 | r1
            int r3 = r3 * -374
            r4 = 1252034597(0x4aa08825, float:5260306.5)
            int r3 = r3 + r4
            r4 = 293896320(0x11848080, float:2.0905122E-28)
            r1 = r1 | r4
            r4 = 374(0x176, float:5.24E-43)
            r5 = -275778953(0xffffffffef8ff277, float:-8.909896E28)
            int r1 = android.support.v4.media.session.h.k(r1, r4, r3, r5)
            int r3 = r1 << 13
            r1 = r1 ^ r3
            r3 = 17
            int r4 = r1 >>> 17
            r1 = r1 ^ r4
            r3 = 5
            int r4 = r1 << 5
            r1 = r1 ^ r4
            r3 = 1
            r4 = r2[r3]
            int[] r4 = (int[]) r4
            r3 = 0
            r4[r3] = r1
            goto L_0x25fa
        L_0x2b6d:
            r4 = r2[r1]
            int[] r4 = (int[]) r4
            r1 = r4[r3]
            r4 = 2
            r5 = r2[r4]
            int[] r5 = (int[]) r5
            r5 = r5[r3]
            if (r1 == r5) goto L_0x2b7d
            return r2
        L_0x2b7d:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x004d }
            r2 = 1
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch:{ all -> 0x004d }
            r4[r3] = r1     // Catch:{ all -> 0x004d }
            r1 = -1061919337(0xffffffffc0b46597, float:-5.637401)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r1 != 0) goto L_0x2bcf
            double r1 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r3)     // Catch:{ all -> 0x004d }
            r5 = 0
            int r7 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            r1 = 24
            int r44 = r7 + 24
            int r1 = android.graphics.Color.red(r3)     // Catch:{ all -> 0x004d }
            char r1 = (char) r1     // Catch:{ all -> 0x004d }
            int r2 = android.text.TextUtils.indexOf(r11, r11, r3, r3)     // Catch:{ all -> 0x004d }
            int r2 = r2 + 1178
            byte r5 = (byte) r3     // Catch:{ all -> 0x004d }
            r6 = 3
            int r10 = r5 + 3
            byte r7 = (byte) r10     // Catch:{ all -> 0x004d }
            int r8 = r7 + -3
            byte r6 = (byte) r8     // Catch:{ all -> 0x004d }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004d }
            m(r5, r7, r6, r9)     // Catch:{ all -> 0x004d }
            r5 = r9[r3]     // Catch:{ all -> 0x004d }
            r49 = r5
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            java.lang.Class[] r5 = new java.lang.Class[r8]     // Catch:{ all -> 0x004d }
            java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004d }
            r5[r3] = r6     // Catch:{ all -> 0x004d }
            r47 = 271524281(0x102f21b9, float:3.4538644E-29)
            r48 = 0
            r45 = r1
            r46 = r2
            r50 = r5
            java.lang.Object r1 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x2bcf:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004d }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r4)     // Catch:{ all -> 0x004d }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004d }
            long r1 = r1.longValue()     // Catch:{ all -> 0x004d }
            r3 = -870710839(0xffffffffcc1a01c9, float:-4.0372004E7)
            long r3 = (long) r3
            int r5 = android.os.Process.myPid()
            r6 = 610(0x262, float:8.55E-43)
            long r6 = (long) r6
            r8 = 306(0x132, float:4.29E-43)
            long r8 = (long) r8
            long r13 = r8 * r3
            long r13 = r13 + r6
            long r8 = r8 * r1
            long r8 = r8 + r13
            r6 = 305(0x131, float:4.27E-43)
            long r6 = (long) r6
            long r13 = r3 | r1
            long r13 = r13 ^ r36
            r15 = r13
            long r12 = (long) r5
            long r30 = r3 | r12
            long r30 = r30 ^ r36
            long r14 = r15 | r30
            long r14 = r14 * r6
            long r14 = r14 + r8
            long r1 = r1 ^ r36
            long r8 = r12 ^ r36
            long r3 = r3 | r8
            long r3 = r3 ^ r36
            long r1 = r1 | r3
            long r6 = r6 * r1
            long r6 = r6 + r14
            r1 = -395331942(0xffffffffe86fb69a, float:-4.528056E24)
            long r1 = (long) r1
            long r6 = r6 + r1
            r1 = 32
            long r2 = r6 >> r1
            int r1 = (int) r2
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r2 = r2.totalMemory()
            int r3 = (int) r2
            r2 = -1974941498(0xffffffff8a48c8c6, float:-9.667411E-33)
            r2 = r2 | r3
            int r2 = ~r2
            r3 = 882799387(0x349e731b, float:2.9513544E-7)
            r3 = r3 | r2
            int r3 = r3 * -220
            r4 = 1560678598(0x5d0610c6, float:6.0377743E17)
            int r3 = r3 + r4
            r4 = 882258713(0x34963319, float:2.7976856E-7)
            r2 = r2 | r4
            r4 = 220(0xdc, float:3.08E-43)
            r5 = -4503908(0xffffffffffbb469c, float:NaN)
            int r2 = android.support.v4.media.session.h.k(r2, r4, r3, r5)
            r1 = r1 & r2
            int r2 = (int) r6
            int r3 = android.support.v4.media.session.h.h()
            int r3 = ~r3
            r4 = 1844444595(0x6deffdb3, float:9.2842026E27)
            r3 = r3 | r4
            int r3 = ~r3
            r4 = 1099583761(0x418a5111, float:17.289583)
            r4 = r4 | r3
            int r4 = r4 * -970
            r5 = -953370901(0xffffffffc72cb6eb, float:-44214.918)
            int r4 = r4 + r5
            r5 = 744860834(0x2c65aca2, float:3.2638688E-12)
            r3 = r3 | r5
            int r3 = r3 * 970
            int r3 = r3 + r4
            r2 = r2 & r3
            r1 = r1 | r2
            r2 = 2
            if (r1 != r2) goto L_0x2cc4
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r3 = 1
            int[] r4 = new int[r3]
            r1[r3] = r4
            int[] r4 = new int[r3]
            r1[r2] = r4
            int[] r2 = new int[r3]
            r3 = 3
            r1[r3] = r2
            int[] r2 = (int[]) r2
            r3 = 0
            r2[r3] = r3
            int[] r4 = (int[]) r4
            r2 = 270(0x10e, float:3.78E-43)
            r4[r3] = r2
            r2 = 0
            r1[r3] = r2
            int r2 = android.support.v4.media.session.h.h()
            int r3 = ~r2
            r4 = -277103617(0xffffffffef7bbbff, float:-7.790801E28)
            r4 = r4 | r3
            int r4 = ~r4
            r5 = 23268232(0x1630b88, float:4.1701589E-38)
            r4 = r4 | r5
            r5 = -23280542(0xfffffffffe9cc462, float:-1.0418962E38)
            r2 = r2 | r5
            int r2 = ~r2
            r2 = r2 | r4
            int r2 = r2 * -68
            r4 = -794041341(0xffffffffd0abe403, float:-2.30707753E10)
            int r2 = r2 + r4
            r4 = r3 | -12310(0xffffffffffffcfea, float:NaN)
            int r4 = ~r4
            int r4 = r4 * -68
            int r4 = r4 + r2
            r2 = 23280541(0x1633b9d, float:4.1736086E-38)
            r2 = r2 | r3
            int r2 = ~r2
            r3 = -277115926(0xffffffffef7b8bea, float:-7.7849883E28)
            r2 = r2 | r3
            r3 = 68
            r5 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            int r2 = android.support.v4.media.session.h.k(r2, r3, r4, r5)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            r3 = 17
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            r3 = 5
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r3 = 1
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x2cc4:
            r4 = 0
            r1 = 338797758(0x1431a4be, float:8.968706E-27)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r1 != 0) goto L_0x2d08
            float r1 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x004d }
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            int r44 = 25 - r1
            int r1 = android.graphics.Color.red(r4)     // Catch:{ all -> 0x004d }
            int r1 = 10111 - r1
            char r1 = (char) r1     // Catch:{ all -> 0x004d }
            int r2 = android.graphics.ImageFormat.getBitsPerPixel(r4)     // Catch:{ all -> 0x004d }
            int r2 = 1249 - r2
            byte r3 = (byte) r4     // Catch:{ all -> 0x004d }
            r5 = 1
            int r6 = r3 + 1
            byte r6 = (byte) r6     // Catch:{ all -> 0x004d }
            int r7 = r6 + -1
            byte r7 = (byte) r7     // Catch:{ all -> 0x004d }
            java.lang.Object[] r8 = new java.lang.Object[r5]     // Catch:{ all -> 0x004d }
            m(r3, r6, r7, r8)     // Catch:{ all -> 0x004d }
            r3 = r8[r4]     // Catch:{ all -> 0x004d }
            r49 = r3
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            java.lang.Class[] r3 = new java.lang.Class[r4]     // Catch:{ all -> 0x004d }
            r47 = -995434352(0xffffffffc4aae090, float:-1367.0176)
            r48 = 0
            r45 = r1
            r46 = r2
            r50 = r3
            java.lang.Object r1 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x2d08:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004d }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r2)     // Catch:{ all -> 0x004d }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004d }
            long r1 = r1.longValue()     // Catch:{ all -> 0x004d }
            r3 = -427028433(0xffffffffe68c102f, float:-3.3071492E23)
            long r3 = (long) r3
            java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
            long r5 = r5.freeMemory()
            int r6 = (int) r5
            r5 = 399(0x18f, float:5.59E-43)
            long r7 = (long) r5
            long r9 = r7 * r3
            long r7 = r7 * r1
            long r7 = r7 + r9
            r5 = 398(0x18e, float:5.58E-43)
            long r9 = (long) r5
            long r13 = r3 ^ r36
            long r13 = r13 | r1
            long r13 = r13 ^ r36
            long r15 = r1 ^ r36
            long r30 = r15 | r3
            long r30 = r30 ^ r36
            long r39 = r13 | r30
            long r5 = (long) r6
            long r41 = r15 | r5
            long r41 = r41 ^ r36
            long r39 = r39 | r41
            long r39 = r39 * r9
            long r39 = r39 + r7
            r7 = -1194(0xfffffffffffffb56, float:NaN)
            long r7 = (long) r7
            long r1 = r1 | r3
            long r7 = r7 * r1
            long r7 = r7 + r39
            long r1 = r5 ^ r36
            long r1 = r1 | r15
            long r1 = r1 ^ r36
            long r1 = r1 | r13
            long r1 = r1 | r30
            long r9 = r9 * r1
            long r9 = r9 + r7
            r1 = 739240727(0x2c0feb17, float:2.0452023E-12)
            long r1 = (long) r1
            long r9 = r9 + r1
            r1 = 32
            long r2 = r9 >> r1
            int r1 = (int) r2
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r2 = r2.freeMemory()
            int r3 = (int) r2
            r2 = 419879151(0x1906d8ef, float:6.971447E-24)
            r4 = r2 | r3
            int r4 = ~r4
            r5 = 1722885648(0x66b12610, float:4.182805E23)
            r4 = r4 | r5
            int r4 = r4 * 345
            r5 = -484646000(0xffffffffe31ce390, float:-2.8940897E21)
            int r4 = r4 + r5
            int r5 = ~r3
            r2 = r2 | r5
            int r2 = ~r2
            r5 = 134219914(0x800088a, float:3.8528637E-34)
            r2 = r2 | r5
            int r2 = r2 * 345
            int r2 = r2 + r4
            r4 = -1722885649(0xffffffff994ed9ef, float:-1.0693962E-23)
            r3 = r3 | r4
            int r3 = ~r3
            int r3 = r3 * 345
            int r3 = r3 + r2
            r1 = r1 & r3
            int r2 = (int) r9
            long r3 = android.os.Process.getElapsedCpuTime()
            int r4 = (int) r3
            r3 = -1486600509(0xffffffffa76446c3, float:-3.1679716E-15)
            r3 = r3 | r4
            int r3 = ~r3
            r5 = 134350884(0x8020824, float:3.913002E-34)
            r3 = r3 | r5
            int r3 = r3 * -566
            r5 = 1590929901(0x5ed3a9ed, float:7.6259911E18)
            int r3 = r3 + r5
            r5 = -1352249625(0xffffffffaf664ee7, float:-2.094641E-10)
            r4 = r4 | r5
            int r4 = ~r4
            int r4 = r4 * 566
            int r4 = r4 + r3
            r2 = r2 & r4
            r1 = r1 | r2
            if (r1 == 0) goto L_0x2e0b
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r3 = new int[r2]
            r4 = 2
            r1[r4] = r3
            int[] r4 = new int[r2]
            r2 = 3
            r1[r2] = r4
            int[] r4 = (int[]) r4
            r2 = 0
            r4[r2] = r2
            int[] r3 = (int[]) r3
            r4 = 272(0x110, float:3.81E-43)
            r3[r2] = r4
            r3 = 0
            r1[r2] = r3
            long r2 = android.os.SystemClock.uptimeMillis()
            int r3 = (int) r2
            int r2 = ~r3
            r4 = -1057930567(0xffffffffc0f142b9, float:-7.539395)
            r5 = r4 | r2
            int r5 = ~r5
            r6 = -804095183(0xffffffffd0127b31, float:-9.830188E9)
            r7 = r3 | r6
            int r7 = ~r7
            r5 = r5 | r7
            int r5 = r5 * 333
            r7 = -1325448077(0xffffffffb0ff4473, float:-1.8573146E-9)
            int r5 = r5 + r7
            r3 = r3 | r4
            int r3 = ~r3
            r2 = r2 | r6
            int r2 = ~r2
            r2 = r2 | r3
            r3 = 333(0x14d, float:4.67E-43)
            r4 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            int r2 = android.support.v4.media.session.h.k(r2, r3, r5, r4)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            r3 = 17
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            r3 = 5
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r3 = 1
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x2e0b:
            r3 = 1
            r4 = 0
            long[] r1 = new long[r3]
            r5 = 624887784092251(0x238550665325b, double:3.087355866258434E-309)
            r1[r4] = r5
            int r2 = android.view.View.MeasureSpec.getSize(r4)
            r5 = 4
            int r14 = 4 - r2
            byte r2 = (byte) r14
            int r5 = android.view.KeyEvent.getMaxKeyCode()
            int r5 = r5 >> 16
            r6 = 17
            int r5 = r5 + r6
            java.lang.Object[] r6 = new java.lang.Object[r3]
            java.lang.String r3 = "!\n\u0011\u0019\u0010\u0004\u0012\u001c\u000e #\u001f\u0019\u0017#\u000f㗭"
            n(r3, r2, r5, r6)
            r2 = r6[r4]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            r3 = 4
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x004d }
            r3 = 3
            r4[r3] = r1     // Catch:{ all -> 0x004d }
            r5 = 2251799813685247(0x7ffffffffffff, double:1.1125369292536E-308)
            java.lang.Long r1 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x004d }
            r5 = 2
            r4[r5] = r1     // Catch:{ all -> 0x004d }
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)     // Catch:{ all -> 0x004d }
            r3 = 1
            r4[r3] = r1     // Catch:{ all -> 0x004d }
            r1 = 0
            r4[r1] = r2     // Catch:{ all -> 0x004d }
            r2 = 1378049443(0x52235da3, float:1.75412658E11)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x004d }
            if (r2 != 0) goto L_0x2eac
            int r2 = android.widget.ExpandableListView.getPackedPositionType(r20)     // Catch:{ all -> 0x004d }
            r3 = 24
            int r44 = 24 - r2
            int r2 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)     // Catch:{ all -> 0x004d }
            r3 = 34240(0x85c0, float:4.798E-41)
            int r2 = r2 + r3
            char r2 = (char) r2     // Catch:{ all -> 0x004d }
            r3 = 0
            float r5 = android.graphics.PointF.length(r3, r3)     // Catch:{ all -> 0x004d }
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            int r3 = 665 - r5
            byte r5 = (byte) r1     // Catch:{ all -> 0x004d }
            r6 = 3
            int r10 = r5 + 3
            byte r7 = (byte) r10     // Catch:{ all -> 0x004d }
            int r8 = r7 + -3
            byte r6 = (byte) r8     // Catch:{ all -> 0x004d }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004d }
            m(r5, r7, r6, r9)     // Catch:{ all -> 0x004d }
            r5 = r9[r1]     // Catch:{ all -> 0x004d }
            r49 = r5
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            r5 = 4
            java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch:{ all -> 0x004d }
            r6[r1] = r38     // Catch:{ all -> 0x004d }
            java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004d }
            r5 = 1
            r6[r5] = r1     // Catch:{ all -> 0x004d }
            java.lang.Class r1 = java.lang.Long.TYPE     // Catch:{ all -> 0x004d }
            r5 = 2
            r6[r5] = r1     // Catch:{ all -> 0x004d }
            java.lang.Class<long[]> r1 = long[].class
            r5 = 3
            r6[r5] = r1     // Catch:{ all -> 0x004d }
            r47 = -2101864051(0xffffffff82b8198d, float:-2.7051035E-37)
            r48 = 0
            r45 = r2
            r46 = r3
            r50 = r6
            java.lang.Object r2 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x2eac:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x004d }
            r1 = 0
            java.lang.Object r2 = r2.invoke(r1, r4)     // Catch:{ all -> 0x004d }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x004d }
            long r1 = r2.longValue()     // Catch:{ all -> 0x004d }
            r3 = -318910540(0xffffffffecfdcfb4, float:-2.4547127E27)
            long r3 = (long) r3
            java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
            long r5 = r5.totalMemory()
            int r6 = (int) r5
            r5 = -1529(0xfffffffffffffa07, float:NaN)
            long r7 = (long) r5
            long r7 = r7 * r3
            r5 = -764(0xfffffffffffffd04, float:NaN)
            long r9 = (long) r5
            long r9 = r9 * r1
            long r9 = r9 + r7
            r5 = 765(0x2fd, float:1.072E-42)
            long r7 = (long) r5
            long r13 = r3 ^ r36
            long r15 = r1 ^ r36
            long r30 = r13 | r15
            long r5 = (long) r6
            long r39 = r5 ^ r36
            long r41 = r30 | r39
            long r41 = r41 ^ r36
            long r1 = r1 | r13
            long r1 = r1 | r5
            long r1 = r1 ^ r36
            long r1 = r41 | r1
            long r41 = r15 | r3
            long r41 = r41 | r5
            long r41 = r41 ^ r36
            long r1 = r1 | r41
            long r1 = r1 * r7
            long r1 = r1 + r9
            r9 = 1530(0x5fa, float:2.144E-42)
            long r9 = (long) r9
            long r30 = r30 ^ r36
            long r41 = r13 | r39
            long r41 = r41 ^ r36
            long r30 = r30 | r41
            long r9 = r9 * r30
            long r9 = r9 + r1
            long r1 = r13 | r5
            long r1 = r1 ^ r36
            long r5 = r15 | r39
            long r3 = r3 | r5
            long r3 = r3 ^ r36
            long r1 = r1 | r3
            long r7 = r7 * r1
            long r7 = r7 + r9
            r1 = 1666809816(0x63597fd8, float:4.0121556E21)
            long r1 = (long) r1
            long r7 = r7 + r1
            r1 = 32
            long r2 = r7 >> r1
            int r1 = (int) r2
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r2 = r2.maxMemory()
            int r3 = (int) r2
            r2 = 2101181004(0x7d3d7a4c, float:1.5741193E37)
            int r4 = ~r3
            r2 = r2 | r4
            int r2 = ~r2
            r4 = 756559880(0x2d183008, float:8.650865E-12)
            r2 = r2 | r4
            int r2 = r2 * -591
            r4 = 1335091886(0x4f93e2ae, float:4.9622129E9)
            int r2 = r2 + r4
            r4 = 2101181004(0x7d3d7a4c, float:1.5741193E37)
            r3 = r3 | r4
            int r3 = r3 * 591
            int r3 = r3 + r2
            r1 = r1 & r3
            int r2 = (int) r7
            long r3 = android.os.SystemClock.uptimeMillis()
            int r4 = (int) r3
            r3 = -1093145703(0xffffffffbed7eb99, float:-0.42171934)
            r3 = r3 | r4
            int r3 = ~r3
            r5 = 1764595183(0x692d95ef, float:1.3115763E25)
            r5 = r5 | r4
            int r5 = ~r5
            r3 = r3 | r5
            int r3 = r3 * 69
            r5 = 864832242(0x338c4af2, float:6.5328905E-8)
            int r3 = r3 + r5
            r5 = -1227691368(0xffffffffb6d2ea98, float:-6.285798E-6)
            r5 = r5 | r4
            int r5 = ~r5
            r6 = 134545665(0x8050101, float:4.002441E-34)
            r5 = r5 | r6
            r6 = 1630049518(0x612894ee, float:1.9436153E20)
            r4 = r4 | r6
            int r4 = ~r4
            r4 = r4 | r5
            r5 = -69
            r6 = -1608342360(0xffffffffa022a4a8, float:-1.3776414E-19)
            int r3 = android.support.v4.media.session.h.k(r4, r5, r3, r6)
            r2 = r2 & r3
            r1 = r1 | r2
            if (r1 == 0) goto L_0x2f75
            int r1 = f9726i
            int r1 = r1 + 85
            int r1 = r1 % 128
            f9724g = r1
            r1 = 1
            goto L_0x2f76
        L_0x2f75:
            r1 = 0
        L_0x2f76:
            if (r1 == 0) goto L_0x2ff0
            int r1 = f9726i
            r2 = 3
            int r1 = r1 + r2
            int r1 = r1 % 128
            f9724g = r1
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r3 = 1
            int[] r4 = new int[r3]
            r1[r3] = r4
            int[] r4 = new int[r3]
            r5 = 2
            r1[r5] = r4
            int[] r5 = new int[r3]
            r1[r2] = r5
            int[] r5 = (int[]) r5
            r2 = 0
            r5[r2] = r2
            int[] r4 = (int[]) r4
            r3 = 275(0x113, float:3.85E-43)
            r4[r2] = r3
            r3 = 0
            r1[r2] = r3
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r2 = r2.freeMemory()
            int r3 = (int) r2
            r2 = -362812288(0xffffffffea5fec80, float:-6.7676824E25)
            r2 = r2 | r3
            int r2 = ~r2
            r4 = 69210887(0x4201307, float:1.8816647E-36)
            r4 = r4 | r2
            int r4 = r4 * -280
            r5 = 1879812683(0x700baa4b, float:1.7289715E29)
            int r4 = r4 + r5
            r5 = 108976903(0x67edb07, float:4.7933006E-35)
            r5 = r5 | r3
            int r5 = ~r5
            r2 = r2 | r5
            int r2 = r2 * 140
            int r2 = r2 + r4
            r4 = -293601401(0xffffffffee7fff87, float:-1.9806898E28)
            r4 = r4 | r3
            int r4 = ~r4
            int r3 = ~r3
            r5 = -69210888(0xfffffffffbdfecf8, float:-2.325377E36)
            r5 = r5 | r3
            int r5 = ~r5
            r4 = r4 | r5
            r5 = 402578303(0x17fedb7f, float:1.6469774E-24)
            r3 = r3 | r5
            int r3 = ~r3
            r3 = r3 | r4
            r4 = 140(0x8c, float:1.96E-43)
            r5 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            int r2 = android.support.v4.media.session.h.k(r3, r4, r2, r5)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            r3 = 17
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            r3 = 5
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r3 = 1
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x2ff0:
            r3 = 1
            r4 = 0
            long r1 = android.os.Process.getElapsedCpuTime()
            java.lang.String r5 = "§¡"
            int r6 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            int r6 = r6 + 126
            java.lang.Object[] r1 = new java.lang.Object[r3]
            r2 = 0
            l(r2, r2, r6, r5, r1)
            r1 = r1[r4]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch:{ all -> 0x004d }
            r2[r4] = r1     // Catch:{ all -> 0x004d }
            r1 = 1072162292(0x3fe7e5f4, float:1.8117051)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r1 != 0) goto L_0x304d
            int r1 = android.graphics.Color.red(r4)     // Catch:{ all -> 0x004d }
            int r44 = r1 + 23
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r20)     // Catch:{ all -> 0x004d }
            int r1 = r1 + 24220
            char r1 = (char) r1     // Catch:{ all -> 0x004d }
            int r3 = android.view.MotionEvent.axisFromString(r11)     // Catch:{ all -> 0x004d }
            int r3 = r3 + 2020
            r4 = 0
            byte r5 = (byte) r4     // Catch:{ all -> 0x004d }
            byte r6 = (byte) r5     // Catch:{ all -> 0x004d }
            byte r7 = (byte) r6     // Catch:{ all -> 0x004d }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004d }
            m(r5, r6, r7, r9)     // Catch:{ all -> 0x004d }
            r5 = r9[r4]     // Catch:{ all -> 0x004d }
            r49 = r5
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            java.lang.Class[] r5 = new java.lang.Class[r8]     // Catch:{ all -> 0x004d }
            r5[r4] = r38     // Catch:{ all -> 0x004d }
            r47 = -277044774(0xffffffffef7ca1da, float:-7.818589E28)
            r48 = 0
            r45 = r1
            r46 = r3
            r50 = r5
            java.lang.Object r1 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x304d:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004d }
            r3 = 0
            java.lang.Object r1 = r1.invoke(r3, r2)     // Catch:{ all -> 0x004d }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004d }
            long r1 = r1.longValue()     // Catch:{ all -> 0x004d }
            r3 = -438064201(0xffffffffe5e3abb7, float:-1.343931E23)
            long r3 = (long) r3
            int r5 = java.lang.Thread.activeCount()
            r6 = -500(0xfffffffffffffe0c, float:NaN)
            long r6 = (long) r6
            long r8 = r6 * r3
            long r13 = r6 * r1
            long r13 = r13 + r8
            r8 = 501(0x1f5, float:7.02E-43)
            long r8 = (long) r8
            long r15 = r1 ^ r36
            long r30 = r15 | r3
            long r30 = r30 ^ r36
            long r3 = r3 ^ r36
            long r38 = r3 | r1
            r40 = r13
            long r12 = (long) r5
            long r38 = r38 | r12
            long r38 = r38 ^ r36
            long r30 = r30 | r38
            long r30 = r30 * r8
            long r30 = r30 + r40
            r5 = 1002(0x3ea, float:1.404E-42)
            r39 = r11
            long r10 = (long) r5
            long r14 = r3 | r15
            long r14 = r14 ^ r36
            long r14 = r14 * r10
            long r14 = r14 + r30
            long r12 = r12 ^ r36
            long r3 = r3 | r12
            long r1 = r1 | r3
            long r1 = r1 ^ r36
            long r1 = r1 * r8
            long r1 = r1 + r14
            r3 = -305988439(0xffffffffedc2fca9, float:-7.5431924E27)
            long r3 = (long) r3
            long r1 = r1 + r3
            r3 = 32
            long r4 = r1 >> r3
            int r3 = (int) r4
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()
            long r4 = r4.maxMemory()
            int r5 = (int) r4
            int r4 = ~r5
            r5 = -809261356(0xffffffffcfc3a6d4, float:-6.5649807E9)
            r4 = r4 | r5
            int r4 = ~r4
            r5 = 1241579520(0x4a010000, float:2113536.0)
            r5 = r5 | r4
            int r5 = r5 * -374
            r12 = 146840562(0x8c09bf2, float:1.1592242E-33)
            int r5 = r5 + r12
            r12 = -2050840876(0xffffffff85c2a6d4, float:-1.8304955E-35)
            r4 = r4 | r12
            int r4 = r4 * 374
            int r4 = r4 + r5
            r3 = r3 & r4
            int r2 = (int) r1
            int r1 = java.lang.Thread.activeCount()
            r4 = 503747984(0x1e069590, float:7.12483E-21)
            r4 = r4 | r1
            int r4 = ~r4
            r5 = 1638951466(0x61b06a2a, float:4.067846E20)
            r4 = r4 | r5
            r5 = -1940974395(0xffffffff8c4f14c5, float:-1.595295E-31)
            r5 = r5 | r1
            int r5 = ~r5
            r4 = r4 | r5
            int r4 = r4 * -744
            r5 = -1587633331(0xffffffffa15ea34d, float:-7.543265E-19)
            int r4 = r4 + r5
            int r5 = ~r1
            r12 = 201725056(0xc061480, float:1.0329153E-31)
            r5 = r5 | r12
            r12 = 744(0x2e8, float:1.043E-42)
            int r5 = r5 * 744
            int r5 = r5 + r4
            r4 = -1638951467(0xffffffff9e4f95d5, float:-1.0989473E-20)
            r1 = r1 | r4
            int r1 = r1 * 744
            int r1 = r1 + r5
            r1 = r1 & r2
            r1 = r1 | r3
            if (r1 == 0) goto L_0x3103
            int r1 = f9724g
            int r1 = r1 + 113
            int r2 = r1 % 128
            f9726i = r2
            r2 = 2
            int r1 = r1 % r2
            if (r1 != 0) goto L_0x3101
        L_0x30ff:
            r1 = 0
            goto L_0x3105
        L_0x3101:
            r1 = 1
            goto L_0x3105
        L_0x3103:
            r2 = 2
            goto L_0x30ff
        L_0x3105:
            if (r1 == 0) goto L_0x315d
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r3 = 1
            int[] r4 = new int[r3]
            r1[r3] = r4
            int[] r4 = new int[r3]
            r1[r2] = r4
            int[] r2 = new int[r3]
            r3 = 3
            r1[r3] = r2
            int[] r2 = (int[]) r2
            r3 = 0
            r2[r3] = r3
            int[] r4 = (int[]) r4
            r2 = 276(0x114, float:3.87E-43)
            r4[r3] = r2
            r2 = 0
            r1[r3] = r2
            r2 = 1186434481(0x46b78db1, float:23494.846)
            int r2 = android.support.v4.media.session.h.i(r2)
            r3 = -14682121(0xffffffffff1ff7f7, float:-2.1263476E38)
            r4 = r3 | r2
            int r4 = ~r4
            r5 = 268517504(0x10014080, float:2.5490453E-29)
            r4 = r4 | r5
            int r4 = r4 * -756
            r5 = -395612917(0xffffffffe86b6d0b, float:-4.4470704E24)
            int r4 = r4 + r5
            int r2 = ~r2
            r2 = r2 | r3
            r3 = 756(0x2f4, float:1.06E-42)
            r5 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            int r2 = android.support.v4.media.session.h.k(r2, r3, r4, r5)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            r3 = 17
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            r3 = 5
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r3 = 1
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x315d:
            int r1 = f9726i
            int r1 = r1 + 45
            int r2 = r1 % 128
            f9724g = r2
            r2 = 2
            int r1 = r1 % r2
            if (r1 == 0) goto L_0x316c
            r1 = 1
        L_0x316a:
            r2 = 1
            goto L_0x316e
        L_0x316c:
            r1 = 0
            goto L_0x316a
        L_0x316e:
            if (r1 == r2) goto L_0x326b
            r1 = 1686235882(0x6481eaea, float:1.9172459E22)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r1 != 0) goto L_0x31b8
            r2 = 0
            int r1 = android.view.Gravity.getAbsoluteGravity(r2, r2)     // Catch:{ all -> 0x004d }
            int r44 = 23 - r1
            int r1 = android.widget.ExpandableListView.getPackedPositionChild(r20)     // Catch:{ all -> 0x004d }
            r3 = -1
            int r1 = -1 - r1
            char r1 = (char) r1     // Catch:{ all -> 0x004d }
            float r3 = android.util.TypedValue.complexToFloat(r2)     // Catch:{ all -> 0x004d }
            r4 = 0
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            int r3 = 1757 - r3
            byte r4 = (byte) r2     // Catch:{ all -> 0x004d }
            byte[] r2 = $$a     // Catch:{ all -> 0x004d }
            int r2 = r2.length     // Catch:{ all -> 0x004d }
            byte r2 = (byte) r2     // Catch:{ all -> 0x004d }
            r5 = 4
            int r13 = r2 + -4
            byte r5 = (byte) r13     // Catch:{ all -> 0x004d }
            r13 = 1
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x004d }
            m(r4, r2, r5, r14)     // Catch:{ all -> 0x004d }
            r2 = 0
            r4 = r14[r2]     // Catch:{ all -> 0x004d }
            r49 = r4
            java.lang.String r49 = (java.lang.String) r49     // Catch:{ all -> 0x004d }
            java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch:{ all -> 0x004d }
            r47 = -1273319740(0xffffffffb41aaec4, float:-1.4405947E-7)
            r48 = 0
            r45 = r1
            r46 = r3
            r50 = r4
            java.lang.Object r1 = com.facetec.sdk.jf.c(r44, r45, r46, r47, r48, r49, r50)     // Catch:{ all -> 0x004d }
        L_0x31b8:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004d }
            r2 = 0
            java.lang.Object r1 = r1.invoke(r2, r2)     // Catch:{ all -> 0x004d }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004d }
            long r1 = r1.longValue()     // Catch:{ all -> 0x004d }
            r3 = -902936631(0xffffffffca2e47c9, float:-2855410.2)
            long r3 = (long) r3
            java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
            long r13 = r5.freeMemory()
            int r5 = (int) r13
            long r13 = r6 * r3
            long r6 = r6 * r1
            long r6 = r6 + r13
            long r13 = r1 ^ r36
            long r15 = r13 | r3
            long r15 = r15 ^ r36
            long r3 = r3 ^ r36
            long r18 = r3 | r1
            r30 = r13
            long r12 = (long) r5
            long r18 = r18 | r12
            long r18 = r18 ^ r36
            long r14 = r15 | r18
            long r14 = r14 * r8
            long r14 = r14 + r6
            long r5 = r3 | r30
            long r5 = r5 ^ r36
            long r10 = r10 * r5
            long r10 = r10 + r14
            long r5 = r12 ^ r36
            long r3 = r3 | r5
            long r1 = r1 | r3
            long r1 = r1 ^ r36
            long r8 = r8 * r1
            long r8 = r8 + r10
            r1 = 1412156975(0x542bce2f, float:2.95159438E12)
            long r1 = (long) r1
            long r8 = r8 + r1
            r1 = 32
            long r2 = r8 >> r1
            int r1 = (int) r2
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            long r2 = r2.getId()
            int r3 = (int) r2
            r2 = 203230654(0xc1d0dbe, float:1.2098975E-31)
            r4 = r2 | r3
            int r4 = ~r4
            r5 = -1233995757(0xffffffffb672b813, float:-3.6167955E-6)
            r4 = r4 | r5
            int r4 = r4 * -465
            r6 = -1166096958(0xffffffffba7ec5c2, float:-9.718799E-4)
            int r4 = r4 + r6
            r5 = r5 | r3
            int r5 = ~r5
            r2 = r2 | r5
            int r2 = r2 * 930
            int r2 = r2 + r4
            r4 = -1098924609(0xffffffffbe7fbdbf, float:-0.24974726)
            r3 = r3 | r4
            int r3 = r3 * 465
            int r3 = r3 + r2
            r1 = r1 & r3
            int r2 = (int) r8
            int r3 = android.os.Process.myUid()
            r4 = -1764973503(0xffffffff96cca441, float:-3.3061636E-25)
            r4 = r4 | r3
            int r4 = ~r4
            r5 = 16843284(0x1010214, float:2.369505E-38)
            r5 = r5 | r4
            int r5 = r5 * -814
            r6 = 981208435(0x3a7c0d73, float:9.615041E-4)
            int r5 = r5 + r6
            int r6 = ~r3
            r7 = -327747093(0xffffffffec76f9eb, float:-1.1943038E27)
            r6 = r6 | r7
            int r6 = ~r6
            r7 = -2075877311(0xffffffff8444a041, float:-2.3113274E-36)
            r6 = r6 | r7
            r4 = r4 | r6
            int r4 = r4 * 407
            int r4 = r4 + r5
            r5 = 1764973502(0x69335bbe, float:1.3551935E25)
            r5 = r5 | r3
            int r5 = ~r5
            r5 = r5 | r7
            r6 = 327747092(0x13890614, float:3.4589656E-27)
            r3 = r3 | r6
            int r3 = ~r3
            r3 = r3 | r5
            int r3 = r3 * 407
            int r3 = r3 + r4
            r2 = r2 & r3
            r1 = r1 | r2
            if (r1 == 0) goto L_0x3266
        L_0x3263:
            r1 = 4
            goto L_0x3362
        L_0x3266:
            r2 = r39
        L_0x3268:
            r4 = 0
            goto L_0x33c8
        L_0x326b:
            r1 = 1686235882(0x6481eaea, float:1.9172459E22)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r1 != 0) goto L_0x32ae
            long r1 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x004d }
            int r3 = (r1 > r20 ? 1 : (r1 == r20 ? 0 : -1))
            int r4 = r3 + 22
            int r1 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x004d }
            int r1 = r1 >> 16
            char r5 = (char) r1     // Catch:{ all -> 0x004d }
            r2 = r39
            r1 = 48
            int r3 = android.text.TextUtils.lastIndexOf(r2, r1)     // Catch:{ all -> 0x004d }
            int r6 = 1756 - r3
            r1 = 0
            byte r3 = (byte) r1     // Catch:{ all -> 0x004d }
            byte[] r1 = $$a     // Catch:{ all -> 0x004d }
            int r1 = r1.length     // Catch:{ all -> 0x004d }
            byte r1 = (byte) r1     // Catch:{ all -> 0x004d }
            r7 = 4
            int r8 = r1 + -4
            byte r7 = (byte) r8     // Catch:{ all -> 0x004d }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x004d }
            m(r3, r1, r7, r9)     // Catch:{ all -> 0x004d }
            r1 = 0
            r3 = r9[r1]     // Catch:{ all -> 0x004d }
            r9 = r3
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x004d }
            java.lang.Class[] r10 = new java.lang.Class[r1]     // Catch:{ all -> 0x004d }
            r7 = -1273319740(0xffffffffb41aaec4, float:-1.4405947E-7)
            r8 = 0
            java.lang.Object r1 = com.facetec.sdk.jf.c(r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x004d }
            goto L_0x32b0
        L_0x32ae:
            r2 = r39
        L_0x32b0:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004d }
            r3 = 0
            java.lang.Object r1 = r1.invoke(r3, r3)     // Catch:{ all -> 0x004d }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004d }
            long r3 = r1.longValue()     // Catch:{ all -> 0x004d }
            r1 = -1509070290(0xffffffffa60d6a2e, float:-4.90631E-16)
            long r5 = (long) r1
            int r1 = java.lang.Thread.activeCount()
            r7 = -51
            long r7 = (long) r7
            long r7 = r7 * r5
            r9 = 53
            long r9 = (long) r9
            long r9 = r9 * r3
            long r9 = r9 + r7
            r7 = 52
            long r7 = (long) r7
            long r11 = (long) r1
            long r11 = r11 ^ r36
            long r13 = r11 | r5
            long r15 = r13 | r3
            long r15 = r15 ^ r36
            long r15 = r15 * r7
            long r15 = r15 + r9
            r1 = -52
            long r9 = (long) r1
            long r30 = r3 ^ r36
            long r38 = r30 | r11
            long r38 = r38 ^ r36
            long r30 = r30 | r5
            long r30 = r30 ^ r36
            long r30 = r38 | r30
            long r13 = r13 ^ r36
            long r13 = r30 | r13
            long r9 = r9 * r13
            long r9 = r9 + r15
            long r5 = r5 ^ r36
            long r11 = r11 | r5
            long r11 = r11 ^ r36
            long r3 = r3 | r5
            long r3 = r3 ^ r36
            long r3 = r3 | r11
            long r7 = r7 * r3
            long r7 = r7 + r9
            r1 = 2018290634(0x784cabca, float:1.6604888E34)
            long r3 = (long) r1
            long r7 = r7 + r3
            r1 = 48
            long r3 = r7 << r1
            int r1 = (int) r3
            int r3 = java.lang.Thread.activeCount()
            r4 = -3432886(0xffffffffffcb9e4a, float:NaN)
            r4 = r4 | r3
            int r4 = ~r4
            int r5 = ~r3
            r6 = -1409351681(0xffffffffabfeffff, float:-1.8118839E-12)
            r6 = r6 | r5
            int r6 = ~r6
            r4 = r4 | r6
            r6 = 497(0x1f1, float:6.96E-43)
            int r4 = r4 * 497
            r6 = 1806415621(0x6babb705, float:4.151812E26)
            int r4 = r4 + r6
            r6 = -24441846(0xfffffffffe8b0c0a, float:-9.24126E37)
            r5 = r5 | r6
            int r5 = ~r5
            r6 = 21008960(0x1409240, float:3.536976E-38)
            r5 = r5 | r6
            r6 = -1409351681(0xffffffffabfeffff, float:-1.8118839E-12)
            r3 = r3 | r6
            int r3 = ~r3
            r3 = r3 | r5
            r5 = 497(0x1f1, float:6.96E-43)
            int r3 = r3 * 497
            int r3 = r3 + r4
            r1 = r1 & r3
            int r3 = (int) r7
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()
            long r4 = r4.freeMemory()
            int r5 = (int) r4
            int r4 = ~r5
            r5 = -1959115798(0xffffffff8b3a43ea, float:-3.587339E-32)
            r6 = r4 | r5
            int r6 = ~r6
            r7 = 1623496724(0x60c49814, float:1.1332876E20)
            r6 = r6 | r7
            int r6 = r6 * -160
            r7 = 550126741(0x20ca4495, float:3.4265515E-19)
            int r6 = r6 + r7
            r7 = -521889388(0xffffffffe0e49994, float:-1.3177888E20)
            r4 = r4 | r7
            int r4 = ~r4
            r4 = r4 | r5
            int r4 = r4 * 160
            int r4 = r4 + r6
            r3 = r3 & r4
            r1 = r1 | r3
            if (r1 == 0) goto L_0x3268
            goto L_0x3263
        L_0x3362:
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r3 = new int[r2]
            r4 = 2
            r1[r4] = r3
            int[] r4 = new int[r2]
            r2 = 3
            r1[r2] = r4
            int[] r4 = (int[]) r4
            r2 = 0
            r4[r2] = r2
            int[] r3 = (int[]) r3
            r4 = 273(0x111, float:3.83E-43)
            r3[r2] = r4
            r3 = 0
            r1[r2] = r3
            int r2 = android.support.v4.media.session.h.h()
            r3 = -154290814(0xfffffffff6cdb582, float:-2.0861372E33)
            r3 = r3 | r2
            int r3 = ~r3
            r4 = 19023992(0x1224878, float:2.9806695E-38)
            r3 = r3 | r4
            int r2 = ~r2
            r4 = 99544570(0x5eeedfa, float:2.2468831E-35)
            r5 = r2 | r4
            r6 = 234811391(0xdfeefff, float:1.5711736E-30)
            r6 = r6 | r2
            int r6 = ~r6
            r3 = r3 | r6
            int r3 = r3 * 886
            r6 = 1290447441(0x4ceaaa51, float:1.230322E8)
            int r3 = r3 + r6
            r6 = 154290813(0x9324a7d, float:2.1460995E-33)
            r2 = r2 | r6
            int r2 = ~r2
            r2 = r2 | r4
            int r2 = r2 * -1772
            int r2 = r2 + r3
            r3 = 886(0x376, float:1.242E-42)
            int r4 = ~r5
            r5 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            int r2 = android.support.v4.media.session.h.k(r4, r3, r2, r5)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            r3 = 17
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            r3 = 5
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r3 = 1
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x33c8:
            r1 = -1973610220(0xffffffff8a5d1914, float:-1.06454796E-32)
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x004d }
            if (r1 != 0) goto L_0x340b
            int r1 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x004d }
            int r1 = r1 >> 8
            int r5 = 23 - r1
            float r1 = android.util.TypedValue.complexToFloat(r4)     // Catch:{ all -> 0x004d }
            r3 = 36277(0x8db5, float:5.0835E-41)
            r6 = 0
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            int r1 = r1 + r3
            char r1 = (char) r1     // Catch:{ all -> 0x004d }
            float r3 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x004d }
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            int r7 = r3 + 1465
            byte r3 = (byte) r4     // Catch:{ all -> 0x004d }
            r6 = 2
            int r11 = r3 + 2
            byte r8 = (byte) r11     // Catch:{ all -> 0x004d }
            int r9 = r8 + -2
            byte r6 = (byte) r9     // Catch:{ all -> 0x004d }
            r9 = 1
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x004d }
            m(r3, r8, r6, r10)     // Catch:{ all -> 0x004d }
            r3 = r10[r4]     // Catch:{ all -> 0x004d }
            r10 = r3
            java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x004d }
            java.lang.Class[] r11 = new java.lang.Class[r4]     // Catch:{ all -> 0x004d }
            r8 = 1522949434(0x5ac65d3a, float:2.79172745E16)
            r9 = 0
            r6 = r1
            java.lang.Object r1 = com.facetec.sdk.jf.c(r5, r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x004d }
        L_0x340b:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x004d }
            r3 = 0
            java.lang.Object r1 = r1.invoke(r3, r3)     // Catch:{ all -> 0x004d }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x004d }
            long r3 = r1.longValue()     // Catch:{ all -> 0x004d }
            r1 = -786676959(0xffffffffd11c4321, float:-4.1946321E10)
            long r5 = (long) r1
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            int r1 = r1.getPriority()
            r7 = 522(0x20a, float:7.31E-43)
            long r7 = (long) r7
            long r7 = r7 * r5
            r9 = -520(0xfffffffffffffdf8, float:NaN)
            long r9 = (long) r9
            long r9 = r9 * r3
            long r9 = r9 + r7
            r7 = -1042(0xfffffffffffffbee, float:NaN)
            long r7 = (long) r7
            long r13 = (long) r1
            long r15 = r13 ^ r36
            long r18 = r15 | r3
            long r18 = r18 ^ r36
            long r18 = r5 | r18
            long r7 = r7 * r18
            long r7 = r7 + r9
            r1 = 521(0x209, float:7.3E-43)
            long r9 = (long) r1
            long r18 = r3 | r13
            long r18 = r18 * r9
            long r18 = r18 + r7
            long r7 = r5 ^ r36
            long r29 = r3 ^ r36
            long r29 = r7 | r29
            long r29 = r29 ^ r36
            long r7 = r7 | r13
            long r7 = r7 ^ r36
            long r7 = r29 | r7
            long r5 = r5 | r15
            long r3 = r3 | r5
            long r3 = r3 ^ r36
            long r3 = r3 | r7
            long r9 = r9 * r3
            long r9 = r9 + r18
            r1 = -819272456(0xffffffffcf2ae4f8, float:-2.86713242E9)
            long r3 = (long) r1
            long r9 = r9 + r3
            r1 = 32
            long r3 = r9 >> r1
            int r1 = (int) r3
            long r3 = android.os.SystemClock.elapsedRealtime()
            int r4 = (int) r3
            r3 = 622340009(0x251827a9, float:1.3197336E-16)
            r5 = r3 | r4
            int r5 = ~r5
            r6 = -2059566421(0xffffffff853d82ab, float:-8.910737E-36)
            r5 = r5 | r6
            int r5 = r5 * -964
            r6 = 1649739118(0x6255056e, float:9.823869E20)
            int r5 = r5 + r6
            int r4 = ~r4
            r3 = r3 | r4
            int r3 = ~r3
            r4 = -2145026046(0xffffffff80258002, float:-3.443834E-39)
            r3 = r3 | r4
            int r3 = r3 * -964
            int r3 = r3 + r5
            r1 = r1 & r3
            int r3 = (int) r9
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            long r4 = r4.getId()
            int r5 = (int) r4
            r4 = 54913070(0x345e82e, float:5.8159626E-37)
            r6 = r4 | r5
            int r6 = ~r6
            r7 = 1361151317(0x51218555, float:4.3357917E10)
            r6 = r6 | r7
            int r6 = r6 * 262
            r7 = -200683175(0xfffffffff409d159, float:-4.3676193E31)
            int r6 = r6 + r7
            int r5 = ~r5
            r4 = r4 | r5
            int r4 = ~r4
            r5 = 1361151317(0x51218555, float:4.3357917E10)
            r4 = r4 | r5
            int r4 = r4 * 262
            int r4 = r4 + r6
            r3 = r3 & r4
            r1 = r1 | r3
            if (r1 == 0) goto L_0x350d
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r3 = new int[r2]
            r4 = 2
            r1[r4] = r3
            int[] r4 = new int[r2]
            r2 = 3
            r1[r2] = r4
            int[] r4 = (int[]) r4
            r2 = 0
            r4[r2] = r2
            int[] r3 = (int[]) r3
            r4 = 279(0x117, float:3.91E-43)
            r3[r2] = r4
            r3 = 0
            r1[r2] = r3
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r2 = r2.totalMemory()
            int r3 = (int) r2
            r2 = 276705137(0x107e2f71, float:5.0129215E-29)
            r4 = r2 | r3
            int r4 = ~r4
            r5 = -266422425(0xfffffffff01eb767, float:-1.964814E29)
            r4 = r4 | r5
            int r4 = r4 * 398
            r5 = 1420599491(0x54aca0c3, float:5.9314521E12)
            int r4 = r4 + r5
            int r3 = ~r3
            r2 = r2 | r3
            int r2 = ~r2
            r3 = -266422425(0xfffffffff01eb767, float:-1.964814E29)
            r2 = r2 | r3
            r3 = 398(0x18e, float:5.58E-43)
            r5 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            int r2 = android.support.v4.media.session.h.k(r2, r3, r4, r5)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            r3 = 17
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            r3 = 5
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r3 = 1
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x350d:
            r1 = 4
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch:{ all -> 0x004d }
            r1 = 16777216(0x1000000, float:2.3509887E-38)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004d }
            r4 = 3
            r3[r4] = r1     // Catch:{ all -> 0x004d }
            r1 = -275778953(0xffffffffef8ff277, float:-8.909896E28)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004d }
            r4 = 2
            r3[r4] = r1     // Catch:{ all -> 0x004d }
            r1 = 1
            r3[r1] = r72     // Catch:{ all -> 0x004d }
            r1 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)     // Catch:{ all -> 0x004d }
            r3[r1] = r4     // Catch:{ all -> 0x004d }
            r4 = 2007935931(0x77aeabbb, float:7.0854903E33)
            java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x004d }
            if (r4 != 0) goto L_0x358f
            int r4 = android.graphics.Color.rgb(r1, r1, r1)     // Catch:{ all -> 0x004d }
            r5 = -16777192(0xffffffffff000018, float:-1.7014167E38)
            int r35 = r5 - r4
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r1)     // Catch:{ all -> 0x004d }
            r5 = 35514(0x8aba, float:4.9766E-41)
            int r4 = r4 + r5
            char r4 = (char) r4     // Catch:{ all -> 0x004d }
            int r5 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x004d }
            int r5 = r5 >> 16
            int r5 = 2089 - r5
            int r6 = android.text.TextUtils.indexOf(r2, r2, r1, r1)     // Catch:{ all -> 0x004d }
            r1 = 24
            int r6 = 24 - r6
            long r7 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x004d }
            int r1 = (r7 > r20 ? 1 : (r7 == r20 ? 0 : -1))
            r7 = -1
            int r1 = r1 + r7
            char r1 = (char) r1     // Catch:{ all -> 0x004d }
            int r7 = android.view.KeyEvent.keyCodeFromString(r2)     // Catch:{ all -> 0x004d }
            int r7 = r7 + 2065
            java.lang.Object r1 = com.facetec.sdk.jf.e(r6, r1, r7)     // Catch:{ all -> 0x004d }
            java.lang.Class r1 = (java.lang.Class) r1     // Catch:{ all -> 0x004d }
            r6 = 4
            java.lang.Class[] r7 = new java.lang.Class[r6]     // Catch:{ all -> 0x004d }
            java.lang.Class r6 = java.lang.Integer.TYPE     // Catch:{ all -> 0x004d }
            r8 = 0
            r7[r8] = r6     // Catch:{ all -> 0x004d }
            r8 = 1
            r7[r8] = r1     // Catch:{ all -> 0x004d }
            r1 = 2
            r7[r1] = r6     // Catch:{ all -> 0x004d }
            r1 = 3
            r7[r1] = r6     // Catch:{ all -> 0x004d }
            r38 = -1489637483(0xffffffffa735ef95, float:-2.5248674E-15)
            r39 = 0
            r40 = 0
            r36 = r4
            r37 = r5
            r41 = r7
            java.lang.Object r4 = com.facetec.sdk.jf.c(r35, r36, r37, r38, r39, r40, r41)     // Catch:{ all -> 0x004d }
        L_0x358f:
            java.lang.reflect.Constructor r4 = (java.lang.reflect.Constructor) r4     // Catch:{ all -> 0x004d }
            java.lang.Object r1 = r4.newInstance(r3)     // Catch:{ all -> 0x004d }
            java.lang.String r3 = "\u0015\u000e\u001b\u0015\b\u000e\u0015\u0003\u001a\u0004\u0005\u0001\f\u0019\r\t"
            int r4 = android.os.Process.getGidForName(r2)     // Catch:{ all -> 0x3659 }
            int r4 = r4 + 7
            byte r4 = (byte) r4     // Catch:{ all -> 0x3659 }
            r5 = 48
            r6 = 0
            int r5 = android.text.TextUtils.lastIndexOf(r2, r5, r6)     // Catch:{ all -> 0x3659 }
            int r5 = 15 - r5
            r7 = 1
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x3659 }
            n(r3, r4, r5, r8)     // Catch:{ all -> 0x3659 }
            r3 = r8[r6]     // Catch:{ all -> 0x3659 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x3659 }
            java.lang.String r3 = r3.intern()     // Catch:{ all -> 0x3659 }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x3659 }
            java.lang.String r4 = "\u0017\u0010\u0010\u000e㘣"
            int r2 = android.text.TextUtils.indexOf(r2, r2, r6)     // Catch:{ all -> 0x3659 }
            int r2 = 53 - r2
            byte r2 = (byte) r2     // Catch:{ all -> 0x3659 }
            int r5 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x3659 }
            int r5 = r5 >> 16
            r6 = 5
            int r5 = r5 + r6
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x3659 }
            n(r4, r2, r5, r7)     // Catch:{ all -> 0x3659 }
            r2 = 0
            r4 = r7[r2]     // Catch:{ all -> 0x3659 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x3659 }
            java.lang.String r2 = r4.intern()     // Catch:{ all -> 0x3659 }
            r4 = 0
            java.lang.reflect.Method r2 = r3.getMethod(r2, r4)     // Catch:{ all -> 0x3659 }
            r2.invoke(r1, r4)     // Catch:{ all -> 0x3659 }
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r3 = new int[r2]
            r4 = 2
            r1[r4] = r3
            int[] r4 = new int[r2]
            r2 = 3
            r1[r2] = r4
            int[] r4 = (int[]) r4
            r2 = 0
            r4[r2] = r2
            int[] r3 = (int[]) r3
            r3[r2] = r2
            r3 = 0
            r1[r2] = r3
            long r2 = android.os.SystemClock.uptimeMillis()
            int r3 = (int) r2
            int r2 = ~r3
            r4 = -736663216(0xffffffffd4176950, float:-2.60122765E12)
            r5 = r4 | r2
            int r5 = ~r5
            r6 = 589856904(0x23288088, float:9.134516E-18)
            r5 = r5 | r6
            r6 = 482827831(0x1cc75e37, float:1.3193069E-21)
            r7 = r6 | r2
            int r7 = ~r7
            r5 = r5 | r7
            int r5 = r5 * -1136
            r7 = -1596555137(0xffffffffa0d6807f, float:-3.6338042E-19)
            int r5 = r5 + r7
            r4 = r4 | r3
            int r4 = ~r4
            r6 = r6 | r3
            int r6 = ~r6
            r4 = r4 | r6
            r6 = 736663215(0x2be896af, float:1.6526415E-12)
            r6 = r6 | r2
            r7 = -336021521(0xffffffffebf8b7ef, float:-6.013644E26)
            r7 = r7 | r2
            int r7 = ~r7
            r4 = r4 | r7
            int r4 = r4 * -568
            int r4 = r4 + r5
            int r5 = ~r6
            r6 = -482827832(0xffffffffe338a1c8, float:-3.4058585E21)
            r2 = r2 | r6
            int r2 = ~r2
            r2 = r2 | r5
            r5 = -589856905(0xffffffffdcd77f77, float:-4.85258153E17)
            r3 = r3 | r5
            int r3 = ~r3
            r2 = r2 | r3
            r3 = 568(0x238, float:7.96E-43)
            r5 = -275778953(0xffffffffef8ff277, float:-8.909896E28)
            int r2 = android.support.v4.media.session.h.k(r2, r3, r4, r5)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            r3 = 17
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            r3 = 5
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r3 = 1
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x3659:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x3662
            throw r2
        L_0x3662:
            throw r1
        L_0x3663:
            r1 = 4
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r2 = 1
            int[] r3 = new int[r2]
            r1[r2] = r3
            int[] r3 = new int[r2]
            r4 = 2
            r1[r4] = r3
            int[] r4 = new int[r2]
            r2 = 3
            r1[r2] = r4
            int[] r4 = (int[]) r4
            r2 = 0
            r4[r2] = r2
            int[] r3 = (int[]) r3
            r4 = 247(0xf7, float:3.46E-43)
            r3[r2] = r4
            r3 = 0
            r1[r2] = r3
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            long r2 = r2.getId()
            int r3 = (int) r2
            int r2 = ~r3
            r4 = -337838089(0xffffffffebdcfff7, float:-5.3434488E26)
            r2 = r2 | r4
            int r2 = ~r2
            int r2 = r2 * -116
            r4 = 873702027(0x3413a28b, float:1.3749575E-7)
            int r2 = r2 + r4
            r4 = 726432503(0x2b4c7af7, float:7.2646007E-13)
            r4 = r4 | r3
            int r4 = r4 * 116
            int r4 = r4 + r2
            r2 = 472597119(0x1c2b427f, float:5.66651E-22)
            r2 = r2 | r3
            int r2 = ~r2
            r3 = 591673472(0x23443880, float:1.0637146E-17)
            r2 = r2 | r3
            r3 = 116(0x74, float:1.63E-43)
            r5 = -275778937(0xffffffffef8ff287, float:-8.909911E28)
            int r2 = android.support.v4.media.session.h.k(r2, r3, r4, r5)
            int r3 = r2 << 13
            r2 = r2 ^ r3
            r3 = 17
            int r3 = r2 >>> 17
            r2 = r2 ^ r3
            r3 = 5
            int r3 = r2 << 5
            r2 = r2 ^ r3
            r3 = 1
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x36c6:
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x36cd
            throw r2
        L_0x36cd:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.an.e$596e44df(java.lang.Object):java.lang.Object[]");
    }

    public static void init$0() {
        $$a = new byte[]{99, -17, 25, -36};
        $$b = 164;
    }

    public static void init$1() {
        $$f = new byte[]{30, 46, 82, 10};
        $$g = 24;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v22, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v23, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void l(int[] r25, java.lang.String r26, int r27, java.lang.String r28, java.lang.Object[] r29) {
        /*
            r0 = r25
            r1 = r28
            r2 = 2
            r3 = 0
            r4 = 1
            int r5 = $11
            int r5 = r5 + 59
            int r5 = r5 % 128
            $10 = r5
            if (r1 == 0) goto L_0x001d
            int r5 = r5 + 61
            int r5 = r5 % 128
            $11 = r5
            java.lang.String r5 = "ISO-8859-1"
            byte[] r1 = r1.getBytes(r5)
        L_0x001d:
            byte[] r1 = (byte[]) r1
            r5 = 0
            if (r26 == 0) goto L_0x0036
            int r6 = $10
            int r6 = r6 + 107
            int r7 = r6 % 128
            $11 = r7
            int r6 = r6 % r2
            if (r6 == 0) goto L_0x0032
            char[] r6 = r26.toCharArray()
            goto L_0x0038
        L_0x0032:
            r26.toCharArray()
            throw r5
        L_0x0036:
            r6 = r26
        L_0x0038:
            char[] r6 = (char[]) r6
            com.facetec.sdk.hj r7 = new com.facetec.sdk.hj
            r7.<init>()
            char[] r8 = f9720b
            r9 = 0
            if (r8 == 0) goto L_0x00ce
            int r11 = $11
            int r11 = r11 + 57
            int r12 = r11 % 128
            $10 = r12
            int r11 = r11 % r2
            if (r11 == 0) goto L_0x0055
            int r11 = r8.length
            char[] r12 = new char[r11]
        L_0x0053:
            r13 = 0
            goto L_0x0059
        L_0x0055:
            int r11 = r8.length
            char[] r12 = new char[r11]
            goto L_0x0053
        L_0x0059:
            if (r13 >= r11) goto L_0x00c5
            int r14 = $11
            int r14 = r14 + 59
            int r14 = r14 % 128
            $10 = r14
            char r14 = r8[r13]
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ all -> 0x00ad }
            java.lang.Object[] r15 = new java.lang.Object[r4]     // Catch:{ all -> 0x00ad }
            r15[r3] = r14     // Catch:{ all -> 0x00ad }
            r14 = -1021532692(0xffffffffc31ca5ec, float:-156.64813)
            java.lang.Object r14 = com.facetec.sdk.jf.c((int) r14)     // Catch:{ all -> 0x00ad }
            if (r14 != 0) goto L_0x00b0
            int r14 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x00ad }
            int r14 = r14 >> 16
            int r16 = 23 - r14
            int r14 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)     // Catch:{ all -> 0x00ad }
            int r14 = 7054 - r14
            char r14 = (char) r14     // Catch:{ all -> 0x00ad }
            long r17 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x00ad }
            int r2 = (r17 > r9 ? 1 : (r17 == r9 ? 0 : -1))
            int r2 = r2 + 1709
            byte r9 = (byte) r4     // Catch:{ all -> 0x00ad }
            int r10 = -r9
            byte r10 = (byte) r10     // Catch:{ all -> 0x00ad }
            int r5 = r10 + 1
            byte r5 = (byte) r5     // Catch:{ all -> 0x00ad }
            java.lang.String r21 = $$h(r9, r10, r5)     // Catch:{ all -> 0x00ad }
            java.lang.Class[] r5 = new java.lang.Class[r4]     // Catch:{ all -> 0x00ad }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00ad }
            r5[r3] = r9     // Catch:{ all -> 0x00ad }
            r19 = 327672258(0x1387e1c2, float:3.4301405E-27)
            r20 = 0
            r17 = r14
            r18 = r2
            r22 = r5
            java.lang.Object r14 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x00ad }
            goto L_0x00b0
        L_0x00ad:
            r0 = move-exception
            goto L_0x02c8
        L_0x00b0:
            java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14     // Catch:{ all -> 0x00ad }
            r2 = 0
            java.lang.Object r5 = r14.invoke(r2, r15)     // Catch:{ all -> 0x00ad }
            java.lang.Character r5 = (java.lang.Character) r5     // Catch:{ all -> 0x00ad }
            char r2 = r5.charValue()     // Catch:{ all -> 0x00ad }
            r12[r13] = r2
            int r13 = r13 + r4
            r2 = 2
            r5 = 0
            r9 = 0
            goto L_0x0059
        L_0x00c5:
            int r2 = $11
            int r2 = r2 + 17
            int r2 = r2 % 128
            $10 = r2
            r8 = r12
        L_0x00ce:
            int r2 = f9723e
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x00ad }
            java.lang.Object[] r5 = new java.lang.Object[r4]     // Catch:{ all -> 0x00ad }
            r5[r3] = r2     // Catch:{ all -> 0x00ad }
            r2 = 1780075504(0x6a19cbf0, float:4.648218E25)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x00ad }
            r9 = 48
            java.lang.String r10 = ""
            if (r2 != 0) goto L_0x010e
            int r2 = android.text.TextUtils.lastIndexOf(r10, r9)     // Catch:{ all -> 0x00ad }
            int r11 = 23 - r2
            int r2 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x00ad }
            int r2 = r2 >> 16
            int r2 = 10665 - r2
            char r12 = (char) r2     // Catch:{ all -> 0x00ad }
            int r2 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x00ad }
            int r2 = r2 >> 16
            int r13 = r2 + 237
            java.lang.String r16 = "D"
            java.lang.Class[] r2 = new java.lang.Class[r4]     // Catch:{ all -> 0x00ad }
            java.lang.Class r14 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00ad }
            r2[r3] = r14     // Catch:{ all -> 0x00ad }
            r14 = -1165848610(0xffffffffba828fde, float:-9.961089E-4)
            r15 = 0
            r17 = r2
            java.lang.Object r2 = com.facetec.sdk.jf.c(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x00ad }
        L_0x010e:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x00ad }
            r11 = 0
            java.lang.Object r2 = r2.invoke(r11, r5)     // Catch:{ all -> 0x00ad }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ all -> 0x00ad }
            int r2 = r2.intValue()     // Catch:{ all -> 0x00ad }
            boolean r5 = f9722d
            r11 = 2077780618(0x7bd86a8a, float:2.247394E36)
            r12 = -1
            java.lang.Class<java.lang.Object> r13 = java.lang.Object.class
            if (r5 == 0) goto L_0x01ad
            int r0 = $10
            int r0 = r0 + 71
            int r5 = r0 % 128
            $11 = r5
            r5 = 2
            int r0 = r0 % r5
            if (r0 != 0) goto L_0x0139
            int r0 = r1.length
            r7.f11812c = r0
            char[] r0 = new char[r0]
            r7.f11811a = r4
            goto L_0x0140
        L_0x0139:
            int r0 = r1.length
            r7.f11812c = r0
            char[] r0 = new char[r0]
            r7.f11811a = r3
        L_0x0140:
            int r5 = r7.f11811a
            int r6 = r7.f11812c
            if (r5 >= r6) goto L_0x01a5
            int r6 = r6 - r4
            int r6 = r6 - r5
            byte r6 = r1[r6]
            int r6 = r6 + r27
            char r6 = r8[r6]
            int r6 = r6 - r2
            char r6 = (char) r6
            r0[r5] = r6
            r5 = 2
            java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x00ad }
            r6[r4] = r7     // Catch:{ all -> 0x00ad }
            r6[r3] = r7     // Catch:{ all -> 0x00ad }
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r11)     // Catch:{ all -> 0x00ad }
            if (r5 != 0) goto L_0x0198
            int r5 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x00ad }
            int r5 = r5 >> 16
            int r14 = 24 - r5
            int r5 = android.text.TextUtils.lastIndexOf(r10, r9)     // Catch:{ all -> 0x00ad }
            int r5 = -1 - r5
            char r15 = (char) r5     // Catch:{ all -> 0x00ad }
            r5 = 0
            float r16 = android.graphics.PointF.length(r5, r5)     // Catch:{ all -> 0x00ad }
            int r5 = (r16 > r5 ? 1 : (r16 == r5 ? 0 : -1))
            int r5 = r5 + 1489
            int r16 = $$g     // Catch:{ all -> 0x00ad }
            r9 = r16 & 46
            byte r9 = (byte) r9     // Catch:{ all -> 0x00ad }
            byte r11 = (byte) r12     // Catch:{ all -> 0x00ad }
            int r12 = r11 + 1
            byte r12 = (byte) r12     // Catch:{ all -> 0x00ad }
            java.lang.String r19 = $$h(r9, r11, r12)     // Catch:{ all -> 0x00ad }
            r9 = 2
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x00ad }
            r11[r3] = r13     // Catch:{ all -> 0x00ad }
            r11[r4] = r13     // Catch:{ all -> 0x00ad }
            r17 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r18 = 0
            r16 = r5
            r20 = r11
            java.lang.Object r5 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x00ad }
        L_0x0198:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x00ad }
            r9 = 0
            r5.invoke(r9, r6)     // Catch:{ all -> 0x00ad }
            r9 = 48
            r11 = 2077780618(0x7bd86a8a, float:2.247394E36)
            r12 = -1
            goto L_0x0140
        L_0x01a5:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r29[r3] = r1
            return
        L_0x01ad:
            boolean r1 = f9719a
            if (r1 != 0) goto L_0x01d6
            int r1 = r0.length
            r7.f11812c = r1
            char[] r1 = new char[r1]
            r7.f11811a = r3
        L_0x01b8:
            int r5 = r7.f11811a
            int r6 = r7.f11812c
            if (r5 >= r6) goto L_0x01ce
            int r6 = r6 - r4
            int r6 = r6 - r5
            r6 = r0[r6]
            int r6 = r6 - r27
            char r6 = r8[r6]
            int r6 = r6 - r2
            char r6 = (char) r6
            r1[r5] = r6
            int r5 = r5 + r4
            r7.f11811a = r5
            goto L_0x01b8
        L_0x01ce:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            r29[r3] = r0
            return
        L_0x01d6:
            int r0 = $10
            int r0 = r0 + 115
            int r1 = r0 % 128
            $11 = r1
            r1 = 2
            int r0 = r0 % r1
            if (r0 != 0) goto L_0x01ea
            int r0 = r6.length
            r7.f11812c = r0
            char[] r0 = new char[r0]
            r7.f11811a = r4
            goto L_0x01f1
        L_0x01ea:
            int r0 = r6.length
            r7.f11812c = r0
            char[] r0 = new char[r0]
            r7.f11811a = r3
        L_0x01f1:
            int r1 = r7.f11811a
            int r5 = r7.f11812c
            if (r1 >= r5) goto L_0x02c0
            int r9 = $11
            int r9 = r9 + 73
            int r11 = r9 % 128
            $10 = r11
            r11 = 2
            int r9 = r9 % r11
            if (r9 == 0) goto L_0x0261
            int r5 = r5 + r1
            char r5 = r6[r5]
            int r5 = r5 >>> r27
            char r5 = r8[r5]
            int r5 = r5 >> r2
            char r5 = (char) r5
            r0[r1] = r5
            java.lang.Object[] r1 = new java.lang.Object[r11]     // Catch:{ all -> 0x00ad }
            r1[r4] = r7     // Catch:{ all -> 0x00ad }
            r1[r3] = r7     // Catch:{ all -> 0x00ad }
            r5 = 2077780618(0x7bd86a8a, float:2.247394E36)
            java.lang.Object r9 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x00ad }
            if (r9 != 0) goto L_0x0256
            int r5 = android.graphics.Color.green(r3)     // Catch:{ all -> 0x00ad }
            int r14 = r5 + 24
            long r11 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x00ad }
            r23 = 0
            int r5 = (r11 > r23 ? 1 : (r11 == r23 ? 0 : -1))
            r9 = -1
            int r5 = r5 + r9
            char r15 = (char) r5     // Catch:{ all -> 0x00ad }
            int r5 = android.view.Gravity.getAbsoluteGravity(r3, r3)     // Catch:{ all -> 0x00ad }
            int r5 = r5 + 1489
            int r11 = $$g     // Catch:{ all -> 0x00ad }
            r11 = r11 & 46
            byte r11 = (byte) r11     // Catch:{ all -> 0x00ad }
            byte r12 = (byte) r9     // Catch:{ all -> 0x00ad }
            int r9 = r12 + 1
            byte r9 = (byte) r9     // Catch:{ all -> 0x00ad }
            java.lang.String r19 = $$h(r11, r12, r9)     // Catch:{ all -> 0x00ad }
            r9 = 2
            java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x00ad }
            r11[r3] = r13     // Catch:{ all -> 0x00ad }
            r11[r4] = r13     // Catch:{ all -> 0x00ad }
            r17 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r18 = 0
            r16 = r5
            r20 = r11
            java.lang.Object r9 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x00ad }
            goto L_0x0258
        L_0x0256:
            r23 = 0
        L_0x0258:
            java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x00ad }
            r5 = 0
            r9.invoke(r5, r1)     // Catch:{ all -> 0x00ad }
            r1 = 2
            r11 = 0
            goto L_0x01f1
        L_0x0261:
            r23 = 0
            int r5 = r5 - r4
            int r5 = r5 - r1
            char r5 = r6[r5]
            int r5 = r5 - r27
            char r5 = r8[r5]
            int r5 = r5 - r2
            char r5 = (char) r5
            r0[r1] = r5
            r1 = 2
            java.lang.Object[] r5 = new java.lang.Object[r1]     // Catch:{ all -> 0x00ad }
            r5[r4] = r7     // Catch:{ all -> 0x00ad }
            r5[r3] = r7     // Catch:{ all -> 0x00ad }
            r1 = 2077780618(0x7bd86a8a, float:2.247394E36)
            java.lang.Object r9 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x00ad }
            if (r9 != 0) goto L_0x02b7
            r11 = 48
            int r9 = android.text.TextUtils.lastIndexOf(r10, r11)     // Catch:{ all -> 0x00ad }
            int r14 = 23 - r9
            int r9 = android.view.KeyEvent.keyCodeFromString(r10)     // Catch:{ all -> 0x00ad }
            char r15 = (char) r9     // Catch:{ all -> 0x00ad }
            int r9 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x00ad }
            int r9 = r9 >> 16
            int r9 = r9 + 1489
            int r12 = $$g     // Catch:{ all -> 0x00ad }
            r12 = r12 & 46
            byte r12 = (byte) r12     // Catch:{ all -> 0x00ad }
            r1 = -1
            byte r11 = (byte) r1     // Catch:{ all -> 0x00ad }
            int r1 = r11 + 1
            byte r1 = (byte) r1     // Catch:{ all -> 0x00ad }
            java.lang.String r19 = $$h(r12, r11, r1)     // Catch:{ all -> 0x00ad }
            r1 = 2
            java.lang.Class[] r11 = new java.lang.Class[r1]     // Catch:{ all -> 0x00ad }
            r11[r3] = r13     // Catch:{ all -> 0x00ad }
            r11[r4] = r13     // Catch:{ all -> 0x00ad }
            r17 = -1421660508(0xffffffffab432ea4, float:-6.9342644E-13)
            r18 = 0
            r16 = r9
            r20 = r11
            java.lang.Object r9 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x00ad }
            goto L_0x02b8
        L_0x02b7:
            r1 = 2
        L_0x02b8:
            java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x00ad }
            r11 = 0
            r9.invoke(r11, r5)     // Catch:{ all -> 0x00ad }
            goto L_0x01f1
        L_0x02c0:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            r29[r3] = r1
            return
        L_0x02c8:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x02cf
            throw r1
        L_0x02cf:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.an.l(int[], java.lang.String, int, java.lang.String, java.lang.Object[]):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void m(short r7, byte r8, byte r9, java.lang.Object[] r10) {
        /*
            int r7 = r7 * 2
            int r7 = 1 - r7
            int r9 = r9 * 3
            int r9 = 3 - r9
            int r8 = 101 - r8
            byte[] r0 = $$a
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L_0x0015
            r3 = r0
            r4 = 0
            r0 = r9
            goto L_0x0031
        L_0x0015:
            r3 = 0
        L_0x0016:
            r6 = r9
            r9 = r8
            r8 = r6
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r7) goto L_0x0028
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L_0x0028:
            int r8 = r8 + 1
            byte r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r0
            r0 = r6
        L_0x0031:
            int r8 = r8 + r0
            r0 = r3
            r3 = r4
            goto L_0x0016
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.an.m(short, byte, byte, java.lang.Object[]):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:52:0x01ad, code lost:
        if (r8 == r10) goto L_0x01bf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x01bd, code lost:
        if (r8 == r10) goto L_0x01bf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x01bf, code lost:
        $10 = (r9 + 99) % 128;
        r3[r7] = (char) (r12.f11796e - r37);
        r3[r7 + 1] = (char) (r12.f11795d - r37);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void n(java.lang.String r36, byte r37, int r38, java.lang.Object[] r39) {
        /*
            r0 = r38
            java.lang.Class<java.lang.Object> r1 = java.lang.Object.class
            r10 = 8
            r13 = 2
            r14 = 0
            r15 = 1
            r4 = 0
            if (r36 == 0) goto L_0x0020
            int r17 = $11
            int r11 = r17 + 81
            int r12 = r11 % 128
            $10 = r12
            int r11 = r11 % r13
            if (r11 != 0) goto L_0x001c
            char[] r11 = r36.toCharArray()
            goto L_0x0022
        L_0x001c:
            r36.toCharArray()
            throw r4
        L_0x0020:
            r11 = r36
        L_0x0022:
            char[] r11 = (char[]) r11
            com.facetec.sdk.hc r12 = new com.facetec.sdk.hc
            r12.<init>()
            char[] r5 = f9721c
            java.lang.String r6 = ""
            r21 = -1292548554(0xffffffffb2f54636, float:-2.8553682E-8)
            r7 = 0
            r23 = 0
            if (r5 == 0) goto L_0x0107
            int r8 = r5.length
            char[] r2 = new char[r8]
            r3 = 0
        L_0x0039:
            if (r3 >= r8) goto L_0x0106
            int r28 = $11
            int r9 = r28 + 49
            int r4 = r9 % 128
            $10 = r4
            int r9 = r9 % r13
            if (r9 == 0) goto L_0x00aa
            char r4 = r5[r3]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0091 }
            java.lang.Object[] r9 = new java.lang.Object[r15]     // Catch:{ all -> 0x0091 }
            r9[r14] = r4     // Catch:{ all -> 0x0091 }
            java.lang.Object r4 = com.facetec.sdk.jf.c((int) r21)     // Catch:{ all -> 0x0091 }
            if (r4 != 0) goto L_0x0094
            long r29 = android.widget.ExpandableListView.getPackedPositionForChild(r14, r14)     // Catch:{ all -> 0x0091 }
            int r4 = (r29 > r23 ? 1 : (r29 == r23 ? 0 : -1))
            int r29 = r4 + 24
            float r4 = android.util.TypedValue.complexToFloat(r14)     // Catch:{ all -> 0x0091 }
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            int r4 = 32492 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x0091 }
            int r30 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0091 }
            int r7 = r30 >> 8
            int r7 = 2042 - r7
            byte r13 = (byte) r14     // Catch:{ all -> 0x0091 }
            int r10 = r13 + -1
            byte r10 = (byte) r10     // Catch:{ all -> 0x0091 }
            int r14 = r10 + 1
            byte r14 = (byte) r14     // Catch:{ all -> 0x0091 }
            java.lang.String r34 = $$h(r13, r10, r14)     // Catch:{ all -> 0x0091 }
            java.lang.Class[] r10 = new java.lang.Class[r15]     // Catch:{ all -> 0x0091 }
            java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0091 }
            r14 = 0
            r10[r14] = r13     // Catch:{ all -> 0x0091 }
            r32 = 1651376664(0x626e0218, float:1.097619E21)
            r33 = 0
            r30 = r4
            r31 = r7
            r35 = r10
            java.lang.Object r4 = com.facetec.sdk.jf.c(r29, r30, r31, r32, r33, r34, r35)     // Catch:{ all -> 0x0091 }
            goto L_0x0094
        L_0x0091:
            r0 = move-exception
            goto L_0x03ea
        L_0x0094:
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0091 }
            r7 = 0
            java.lang.Object r4 = r4.invoke(r7, r9)     // Catch:{ all -> 0x0091 }
            java.lang.Character r4 = (java.lang.Character) r4     // Catch:{ all -> 0x0091 }
            char r4 = r4.charValue()     // Catch:{ all -> 0x0091 }
            r2[r3] = r4
        L_0x00a3:
            r4 = 0
            r7 = 0
            r10 = 8
            r13 = 2
            r14 = 0
            goto L_0x0039
        L_0x00aa:
            char r4 = r5[r3]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x0091 }
            java.lang.Object[] r7 = new java.lang.Object[r15]     // Catch:{ all -> 0x0091 }
            r9 = 0
            r7[r9] = r4     // Catch:{ all -> 0x0091 }
            java.lang.Object r4 = com.facetec.sdk.jf.c((int) r21)     // Catch:{ all -> 0x0091 }
            if (r4 != 0) goto L_0x00f5
            int r4 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0091 }
            r9 = 8
            int r4 = r4 >> r9
            int r29 = 23 - r4
            int r4 = android.view.KeyEvent.keyCodeFromString(r6)     // Catch:{ all -> 0x0091 }
            int r4 = 32492 - r4
            char r4 = (char) r4     // Catch:{ all -> 0x0091 }
            int r9 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0091 }
            int r9 = r9 >> 16
            int r9 = 2042 - r9
            r10 = 0
            byte r13 = (byte) r10     // Catch:{ all -> 0x0091 }
            int r14 = r13 + -1
            byte r14 = (byte) r14     // Catch:{ all -> 0x0091 }
            int r10 = r14 + 1
            byte r10 = (byte) r10     // Catch:{ all -> 0x0091 }
            java.lang.String r34 = $$h(r13, r14, r10)     // Catch:{ all -> 0x0091 }
            java.lang.Class[] r10 = new java.lang.Class[r15]     // Catch:{ all -> 0x0091 }
            java.lang.Class r13 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0091 }
            r14 = 0
            r10[r14] = r13     // Catch:{ all -> 0x0091 }
            r32 = 1651376664(0x626e0218, float:1.097619E21)
            r33 = 0
            r30 = r4
            r31 = r9
            r35 = r10
            java.lang.Object r4 = com.facetec.sdk.jf.c(r29, r30, r31, r32, r33, r34, r35)     // Catch:{ all -> 0x0091 }
        L_0x00f5:
            java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x0091 }
            r9 = 0
            java.lang.Object r4 = r4.invoke(r9, r7)     // Catch:{ all -> 0x0091 }
            java.lang.Character r4 = (java.lang.Character) r4     // Catch:{ all -> 0x0091 }
            char r4 = r4.charValue()     // Catch:{ all -> 0x0091 }
            r2[r3] = r4
            int r3 = r3 + r15
            goto L_0x00a3
        L_0x0106:
            r5 = r2
        L_0x0107:
            char r2 = f9725h
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0091 }
            java.lang.Object[] r3 = new java.lang.Object[r15]     // Catch:{ all -> 0x0091 }
            r4 = 0
            r3[r4] = r2     // Catch:{ all -> 0x0091 }
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r21)     // Catch:{ all -> 0x0091 }
            if (r2 != 0) goto L_0x0152
            int r2 = android.widget.ExpandableListView.getPackedPositionChild(r23)     // Catch:{ all -> 0x0091 }
            int r29 = 22 - r2
            long r7 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0091 }
            int r2 = (r7 > r23 ? 1 : (r7 == r23 ? 0 : -1))
            int r2 = 32493 - r2
            char r2 = (char) r2     // Catch:{ all -> 0x0091 }
            long r7 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0091 }
            r9 = -1
            int r4 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            int r4 = 2043 - r4
            r7 = 0
            byte r8 = (byte) r7     // Catch:{ all -> 0x0091 }
            int r9 = r8 + -1
            byte r9 = (byte) r9     // Catch:{ all -> 0x0091 }
            int r10 = r9 + 1
            byte r10 = (byte) r10     // Catch:{ all -> 0x0091 }
            java.lang.String r34 = $$h(r8, r9, r10)     // Catch:{ all -> 0x0091 }
            java.lang.Class[] r8 = new java.lang.Class[r15]     // Catch:{ all -> 0x0091 }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0091 }
            r8[r7] = r9     // Catch:{ all -> 0x0091 }
            r32 = 1651376664(0x626e0218, float:1.097619E21)
            r33 = 0
            r30 = r2
            r31 = r4
            r35 = r8
            java.lang.Object r2 = com.facetec.sdk.jf.c(r29, r30, r31, r32, r33, r34, r35)     // Catch:{ all -> 0x0091 }
        L_0x0152:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0091 }
            r4 = 0
            java.lang.Object r2 = r2.invoke(r4, r3)     // Catch:{ all -> 0x0091 }
            java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0091 }
            char r2 = r2.charValue()     // Catch:{ all -> 0x0091 }
            char[] r3 = new char[r0]
            r4 = 2
            int r7 = r0 % 2
            if (r7 == 0) goto L_0x0185
            int r7 = $11
            int r7 = r7 + 89
            int r8 = r7 % 128
            $10 = r8
            int r7 = r7 % r4
            if (r7 == 0) goto L_0x017b
            int r4 = r0 + 112
            char r7 = r11[r4]
            int r7 = r7 >>> r37
            char r7 = (char) r7
            r3[r4] = r7
            goto L_0x0186
        L_0x017b:
            int r4 = r0 + -1
            char r7 = r11[r4]
            int r7 = r7 - r37
            char r7 = (char) r7
            r3[r4] = r7
            goto L_0x0186
        L_0x0185:
            r4 = r0
        L_0x0186:
            if (r4 <= r15) goto L_0x03d5
            r7 = 0
            r12.f11792a = r7
            int r7 = $10
            int r7 = r7 + 53
        L_0x018f:
            int r7 = r7 % 128
            $11 = r7
            int r7 = r12.f11792a
            if (r7 >= r4) goto L_0x03d5
            int r8 = $10
            r9 = 5
            int r8 = r8 + r9
            int r9 = r8 % 128
            $11 = r9
            r10 = 2
            int r8 = r8 % r10
            if (r8 != 0) goto L_0x01b3
            char r8 = r11[r7]
            r12.f11796e = r8
            int r10 = r7 % 1
            char r10 = r11[r10]
            r12.f11795d = r10
            if (r8 != r10) goto L_0x01b0
            goto L_0x01bf
        L_0x01b0:
            r7 = 13
            goto L_0x01e9
        L_0x01b3:
            char r8 = r11[r7]
            r12.f11796e = r8
            int r10 = r7 + 1
            char r10 = r11[r10]
            r12.f11795d = r10
            if (r8 != r10) goto L_0x01b0
        L_0x01bf:
            int r9 = r9 + 99
            int r9 = r9 % 128
            $10 = r9
            char r8 = r12.f11796e
            int r8 = r8 - r37
            char r8 = (char) r8
            r3[r7] = r8
            int r7 = r7 + r15
            char r8 = r12.f11795d
            int r8 = r8 - r37
            char r8 = (char) r8
            r3[r7] = r8
            r8 = 0
            r13 = 13
            r16 = 3
            r17 = 6
            r18 = 4
            r19 = 7
            r20 = 9
            r21 = 10
            r25 = 5
            r27 = 8
            goto L_0x03c9
        L_0x01e9:
            java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x0091 }
            r7 = 12
            r8[r7] = r12     // Catch:{ all -> 0x0091 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0091 }
            r9 = 11
            r8[r9] = r7     // Catch:{ all -> 0x0091 }
            r7 = 10
            r8[r7] = r12     // Catch:{ all -> 0x0091 }
            r7 = 9
            r8[r7] = r12     // Catch:{ all -> 0x0091 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0091 }
            r9 = 8
            r8[r9] = r7     // Catch:{ all -> 0x0091 }
            r7 = 7
            r8[r7] = r12     // Catch:{ all -> 0x0091 }
            r7 = 6
            r8[r7] = r12     // Catch:{ all -> 0x0091 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0091 }
            r9 = 5
            r8[r9] = r7     // Catch:{ all -> 0x0091 }
            r7 = 4
            r8[r7] = r12     // Catch:{ all -> 0x0091 }
            r7 = 3
            r8[r7] = r12     // Catch:{ all -> 0x0091 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0091 }
            r9 = 2
            r8[r9] = r7     // Catch:{ all -> 0x0091 }
            r8[r15] = r12     // Catch:{ all -> 0x0091 }
            r7 = 0
            r8[r7] = r12     // Catch:{ all -> 0x0091 }
            r9 = -732887385(0xffffffffd45106a7, float:-3.59103909E12)
            java.lang.Object r9 = com.facetec.sdk.jf.c((int) r9)     // Catch:{ all -> 0x0091 }
            if (r9 != 0) goto L_0x028d
            r9 = 48
            int r9 = android.text.TextUtils.indexOf(r6, r9, r7)     // Catch:{ all -> 0x0091 }
            int r29 = 23 - r9
            int r9 = android.view.KeyEvent.getDeadChar(r7, r7)     // Catch:{ all -> 0x0091 }
            int r9 = r9 + 6432
            char r9 = (char) r9     // Catch:{ all -> 0x0091 }
            r10 = 0
            float r13 = android.util.TypedValue.complexToFraction(r7, r10, r10)     // Catch:{ all -> 0x0091 }
            int r13 = (r13 > r10 ? 1 : (r13 == r10 ? 0 : -1))
            int r31 = r13 + 24
            java.lang.String r34 = "C"
            r13 = 13
            java.lang.Class[] r14 = new java.lang.Class[r13]     // Catch:{ all -> 0x0091 }
            r14[r7] = r1     // Catch:{ all -> 0x0091 }
            r14[r15] = r1     // Catch:{ all -> 0x0091 }
            java.lang.Class r7 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0091 }
            r21 = 2
            r14[r21] = r7     // Catch:{ all -> 0x0091 }
            r16 = 3
            r14[r16] = r1     // Catch:{ all -> 0x0091 }
            r18 = 4
            r14[r18] = r1     // Catch:{ all -> 0x0091 }
            r21 = 5
            r14[r21] = r7     // Catch:{ all -> 0x0091 }
            r17 = 6
            r14[r17] = r1     // Catch:{ all -> 0x0091 }
            r19 = 7
            r14[r19] = r1     // Catch:{ all -> 0x0091 }
            r21 = 8
            r14[r21] = r7     // Catch:{ all -> 0x0091 }
            r20 = 9
            r14[r20] = r1     // Catch:{ all -> 0x0091 }
            r21 = 10
            r14[r21] = r1     // Catch:{ all -> 0x0091 }
            r21 = 11
            r14[r21] = r7     // Catch:{ all -> 0x0091 }
            r7 = 12
            r14[r7] = r1     // Catch:{ all -> 0x0091 }
            r32 = 80364169(0x4ca4289, float:4.7551075E-36)
            r33 = 0
            r30 = r9
            r35 = r14
            java.lang.Object r9 = com.facetec.sdk.jf.c(r29, r30, r31, r32, r33, r34, r35)     // Catch:{ all -> 0x0091 }
            goto L_0x0292
        L_0x028d:
            r7 = 12
            r10 = 0
            r13 = 13
        L_0x0292:
            java.lang.reflect.Method r9 = (java.lang.reflect.Method) r9     // Catch:{ all -> 0x0091 }
            r14 = 0
            java.lang.Object r8 = r9.invoke(r14, r8)     // Catch:{ all -> 0x0091 }
            java.lang.Integer r8 = (java.lang.Integer) r8     // Catch:{ all -> 0x0091 }
            int r8 = r8.intValue()     // Catch:{ all -> 0x0091 }
            int r9 = r12.f11797h
            if (r8 != r9) goto L_0x0375
            r8 = 11
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0091 }
            r8 = 10
            r9[r8] = r12     // Catch:{ all -> 0x0091 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0091 }
            r14 = 9
            r9[r14] = r8     // Catch:{ all -> 0x0091 }
            r8 = 8
            r9[r8] = r12     // Catch:{ all -> 0x0091 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0091 }
            r14 = 7
            r9[r14] = r8     // Catch:{ all -> 0x0091 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0091 }
            r14 = 6
            r9[r14] = r8     // Catch:{ all -> 0x0091 }
            r8 = 5
            r9[r8] = r12     // Catch:{ all -> 0x0091 }
            r8 = 4
            r9[r8] = r12     // Catch:{ all -> 0x0091 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0091 }
            r14 = 3
            r9[r14] = r8     // Catch:{ all -> 0x0091 }
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0091 }
            r14 = 2
            r9[r14] = r8     // Catch:{ all -> 0x0091 }
            r9[r15] = r12     // Catch:{ all -> 0x0091 }
            r8 = 0
            r9[r8] = r12     // Catch:{ all -> 0x0091 }
            r14 = -2060413198(0xffffffff853096f2, float:-8.3032045E-36)
            java.lang.Object r14 = com.facetec.sdk.jf.c((int) r14)     // Catch:{ all -> 0x0091 }
            if (r14 != 0) goto L_0x0343
            long r26 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0091 }
            int r14 = (r26 > r23 ? 1 : (r26 == r23 ? 0 : -1))
            int r29 = r14 + 22
            long r26 = android.widget.ExpandableListView.getPackedPositionForGroup(r8)     // Catch:{ all -> 0x0091 }
            r8 = 61572(0xf084, float:8.6281E-41)
            int r14 = (r26 > r23 ? 1 : (r26 == r23 ? 0 : -1))
            int r14 = r14 + r8
            char r8 = (char) r14     // Catch:{ all -> 0x0091 }
            int r14 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0091 }
            byte r14 = (byte) r14     // Catch:{ all -> 0x0091 }
            int r14 = r14 + 3374
            java.lang.String r34 = "z"
            r7 = 11
            java.lang.Class[] r10 = new java.lang.Class[r7]     // Catch:{ all -> 0x0091 }
            r21 = 0
            r10[r21] = r1     // Catch:{ all -> 0x0091 }
            r10[r15] = r1     // Catch:{ all -> 0x0091 }
            java.lang.Class r21 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0091 }
            r25 = 2
            r10[r25] = r21     // Catch:{ all -> 0x0091 }
            r16 = 3
            r10[r16] = r21     // Catch:{ all -> 0x0091 }
            r18 = 4
            r10[r18] = r1     // Catch:{ all -> 0x0091 }
            r25 = 5
            r10[r25] = r1     // Catch:{ all -> 0x0091 }
            r17 = 6
            r10[r17] = r21     // Catch:{ all -> 0x0091 }
            r19 = 7
            r10[r19] = r21     // Catch:{ all -> 0x0091 }
            r27 = 8
            r10[r27] = r1     // Catch:{ all -> 0x0091 }
            r20 = 9
            r10[r20] = r21     // Catch:{ all -> 0x0091 }
            r21 = 10
            r10[r21] = r1     // Catch:{ all -> 0x0091 }
            r32 = 1437323996(0x55abd2dc, float:2.36152653E13)
            r33 = 0
            r30 = r8
            r31 = r14
            r35 = r10
            java.lang.Object r14 = com.facetec.sdk.jf.c(r29, r30, r31, r32, r33, r34, r35)     // Catch:{ all -> 0x0091 }
            goto L_0x0353
        L_0x0343:
            r7 = 11
            r17 = 6
            r18 = 4
            r19 = 7
            r20 = 9
            r21 = 10
            r25 = 5
            r27 = 8
        L_0x0353:
            java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14     // Catch:{ all -> 0x0091 }
            r8 = 0
            java.lang.Object r9 = r14.invoke(r8, r9)     // Catch:{ all -> 0x0091 }
            java.lang.Integer r9 = (java.lang.Integer) r9     // Catch:{ all -> 0x0091 }
            int r9 = r9.intValue()     // Catch:{ all -> 0x0091 }
            int r10 = r12.f11794c
            int r10 = r10 * r2
            int r14 = r12.f11797h
            int r10 = r10 + r14
            int r14 = r12.f11792a
            char r9 = r5[r9]
            r3[r14] = r9
            int r14 = r14 + r15
            char r9 = r5[r10]
            r3[r14] = r9
            r16 = 3
            goto L_0x03c9
        L_0x0375:
            r7 = 11
            r8 = 0
            r17 = 6
            r18 = 4
            r19 = 7
            r20 = 9
            r21 = 10
            r25 = 5
            r27 = 8
            int r10 = r12.f11793b
            int r14 = r12.f11794c
            if (r10 != r14) goto L_0x03b4
            int r22 = $10
            r16 = 3
            int r7 = r22 + 3
            int r7 = r7 % 128
            $11 = r7
            int r7 = r12.f11798i
            int r7 = r7 + r2
            int r7 = r7 - r15
            int r7 = r7 % r2
            r12.f11798i = r7
            int r9 = r9 + r2
            int r9 = r9 - r15
            int r9 = r9 % r2
            r12.f11797h = r9
            int r10 = r10 * r2
            int r10 = r10 + r7
            int r14 = r14 * r2
            int r14 = r14 + r9
            int r7 = r12.f11792a
            char r9 = r5[r10]
            r3[r7] = r9
            int r7 = r7 + r15
            char r9 = r5[r14]
            r3[r7] = r9
            goto L_0x03c9
        L_0x03b4:
            r16 = 3
            int r10 = r10 * r2
            int r10 = r10 + r9
            int r14 = r14 * r2
            int r7 = r12.f11798i
            int r14 = r14 + r7
            int r7 = r12.f11792a
            char r9 = r5[r10]
            r3[r7] = r9
            int r7 = r7 + r15
            char r9 = r5[r14]
            r3[r7] = r9
        L_0x03c9:
            int r7 = r12.f11792a
            r9 = 2
            int r7 = r7 + r9
            r12.f11792a = r7
            int r7 = $10
            int r7 = r7 + 81
            goto L_0x018f
        L_0x03d5:
            r14 = 0
        L_0x03d6:
            if (r14 >= r0) goto L_0x03e1
            char r1 = r3[r14]
            r1 = r1 ^ 13722(0x359a, float:1.9229E-41)
            char r1 = (char) r1
            r3[r14] = r1
            int r14 = r14 + r15
            goto L_0x03d6
        L_0x03e1:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r3)
            r1 = 0
            r39[r1] = r0
            return
        L_0x03ea:
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L_0x03f1
            throw r1
        L_0x03f1:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.an.n(java.lang.String, byte, int, java.lang.Object[]):void");
    }
}
