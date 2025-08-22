package com.facetec.sdk;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.media.session.h;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.lang.reflect.Method;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public final class fs<T extends Date> extends ey<T> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10 = 0;
    private static int $11 = 1;

    /* renamed from: a  reason: collision with root package name */
    private static int[] f11384a = {-2033229938, -1226393201, 1772092599, 689258978, -233816456, 984781220, -1856840456, -261001046, 1508719377, 786514162, 1696879550, -1667071186, -106335867, -519169814, -643779784, 1029679857, 1491575190, -2109528552};

    /* renamed from: c  reason: collision with root package name */
    private static int f11385c = 0;

    /* renamed from: e  reason: collision with root package name */
    private static int f11386e = -697709198;

    /* renamed from: i  reason: collision with root package name */
    private static int f11387i = 1;

    /* renamed from: b  reason: collision with root package name */
    private final List<DateFormat> f11388b;

    /* renamed from: d  reason: collision with root package name */
    private final a<T> f11389d;

    /* renamed from: com.facetec.sdk.fs$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10 = 0;
        private static int $11 = 1;

        /* renamed from: a  reason: collision with root package name */
        private static short[] f11390a;

        /* renamed from: b  reason: collision with root package name */
        private static int f11391b = 1171865518;

        /* renamed from: c  reason: collision with root package name */
        private static int f11392c = -376236291;

        /* renamed from: d  reason: collision with root package name */
        private static int f11393d = -1412573757;

        /* renamed from: e  reason: collision with root package name */
        private static byte[] f11394e = {108, -64, Framer.STDOUT_FRAME_PREFIX, -20, 63, -51, 18, -56, -57, 57, -57, -15, 116, 36, -38, 52, -52, 37, -60, 57, -114, 2, Framer.STDERR_FRAME_PREFIX, 51, 52, -57, 63, -60, -6, Byte.MAX_VALUE, -64, -60, Framer.STDERR_FRAME_PREFIX, -16, 8, 55, -59, -3, 7, 36, -38, 52, -4, 7, 36, -38, 52, -4, 10, 62, -114, 3, -53, -53, 56, 52, -116, 11, -62, 37, -40, -1, 3, Framer.STDERR_FRAME_PREFIX, 51, 52, -57, 63, -60, -6, 0, 62, 54, -54, -64, -4, 8, 55, -59, -3, 7, 36, -38, 52, -4, 7, 36, -38, 52, -4, 121, 53, -38, 56, -49, 54, -27, -36, 115, -49, -64, 56, -49, 54, -59, -4, 3, Framer.STDERR_FRAME_PREFIX, 51, 52, -57, 63, -60, 110, Framer.STDOUT_FRAME_PREFIX, -59, -38, 32, 55, -49, 63, -63, -53, -40, 21, -58, 55, 83, 96, -57, 55, -49, 63, -63, -53, 56, -103, 101, -56, -61, 52, -123, 122, 52, 96, -54, 53, 58, -61, -35, -17, 14, 48, -60, 60, -9, 4, 34, -36, 62, 87, -53, -40, 36, -56, 101, 0, 48, -52, Framer.STDOUT_FRAME_PREFIX, -55, -63, -16, 8, 55, -59, -32, 28, 55, -49, 63, -63, -53, 56, 100, 3, Framer.STDERR_FRAME_PREFIX, 51, 52, -57, 63, -60, -6, 8, 55, -59, -32, 28, 55, -49, 63, -63, -53, 56, 111, -33, 51, 52, 52, 54, -40, 51, -53, 51, 58, -40, -56, 96, -53, 51, 58, -51, -60, -37, 47, -63, 56, -56, 51, -17, 22, -58, 55, 119, -60, 55, -49, 58, -60, -35, 29, -33, 51, 52, 52, -42, 34, -53, 51, 58, -40, -24, -33, 9, -52, 53, -64, -54, -6, 119, -55, -58, -6, 3, Framer.STDERR_FRAME_PREFIX, 51, 52, -57, 63, -60, 97, -52, -52, 53, -64, -22, 21, 38, -60, 60, -40, -21, 4, -58, 55, Byte.MAX_VALUE, Framer.STDOUT_FRAME_PREFIX, -59, -38, 19, -49, -64, 62, 54, 54, -54, 55, -27, -36, 115, -49, -64, 56, -49, 54, -59, -4, 3, Framer.STDERR_FRAME_PREFIX, 51, 52, -57, 63, -60, 99, -55, -26, 6, -60, 62, 62, -31, 35, 48, -54, -54, 62, 52, -21, 20, -61};

        /* renamed from: i  reason: collision with root package name */
        private static int f11395i = -697709130;

        /* JADX WARNING: Removed duplicated region for block: B:7:0x0024  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String $$e(byte r5, byte r6, int r7) {
            /*
                int r5 = 76 - r5
                int r7 = r7 + 4
                int r6 = r6 * 3
                int r0 = r6 + 1
                byte[] r1 = $$c
                byte[] r0 = new byte[r0]
                r2 = -1
                if (r1 != 0) goto L_0x0014
                r2 = r1
                r3 = -1
                r1 = r7
                r7 = r6
                goto L_0x002c
            L_0x0014:
                int r2 = r2 + 1
                byte r3 = (byte) r5
                r0[r2] = r3
                int r7 = r7 + 1
                if (r2 != r6) goto L_0x0024
                java.lang.String r5 = new java.lang.String
                r6 = 0
                r5.<init>(r0, r6)
                return r5
            L_0x0024:
                byte r3 = r1[r7]
                r4 = r7
                r7 = r5
                r5 = r3
                r3 = r2
                r2 = r1
                r1 = r4
            L_0x002c:
                int r5 = -r5
                int r5 = r5 + r7
                r7 = r1
                r1 = r2
                r2 = r3
                goto L_0x0014
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fs.AnonymousClass3.$$e(byte, byte, int):java.lang.String");
        }

        static {
            init$1();
            init$0();
        }

        /* JADX INFO: finally extract failed */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v22, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v16, resolved type: java.lang.Object[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v20, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v74, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v20, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v21, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v75, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v22, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v23, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v28, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v76, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v77, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v24, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v25, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v78, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v30, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v31, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v26, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v27, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v28, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v19, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v33, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v24, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v51, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v92, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v95, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v108, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v109, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v119, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v105, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v109, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v131, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v132, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v133, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v133, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v134, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v132, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v68, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v69, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v133, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v70, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v71, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v134, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v144, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v145, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v72, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v73, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v74, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v136, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v146, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v147, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v75, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v76, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v128, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v151, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v114, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v153, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v81, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v82, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v161, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v83, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v149, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v167, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v90, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v139, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v90, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v149, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v150, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v91, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v151, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v152, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v181, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v91, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v92, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v93, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v94, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v95, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v96, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v97, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v190, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v148, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v122, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v123, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v192, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v124, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v206, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v201, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v215, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v216, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v181, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v105, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v188, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v241, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v242, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v189, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v243, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v173, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v174, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v244, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v245, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v190, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v246, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v175, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v192, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v193, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v247, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v248, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v249, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v50, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v254, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v86, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v255, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v196, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v113, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v199, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v200, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v261, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v201, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v262, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v185, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v186, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v202, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v263, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v264, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v203, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v187, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v188, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v265, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v266, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v189, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v125, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v126, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v267, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v268, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v128, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v224, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v273, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v252, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v228, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v50, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v253, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v276, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v277, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v282, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v278, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v279, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v236, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v237, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v300, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v276, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v309, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v285, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v287, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v269, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v284, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v145, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v296, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v297, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v298, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v299, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v300, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v146, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v147, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v148, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v149, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v150, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v151, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v309, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v315, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v111, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v28, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v20, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v13, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v21, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r34v14, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r33v22, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v312, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v313, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v314, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v47, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v112, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v113, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v114, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v295, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v20, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v18, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v323, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v297, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v324, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v298, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v21, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v23, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v27, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v30, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v29, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v328, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v302, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v33, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v36, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v331, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v38, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v309, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v318, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v343, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v36, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v43, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v20, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r39v7, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v111, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v112, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v113, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v164, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v93, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v165, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v166, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v107, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v108, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v109, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v110, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v111, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v319, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v370, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v320, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v321, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v322, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v283, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v325, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v326, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v95, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v180, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v181, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v182, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v183, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v184, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v185, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v186, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v187, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v323, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v324, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v325, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v188, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v331, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v332, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v333, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v334, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v304, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v335, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v336, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r46v7, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v398, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v399, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v368, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v198, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v371, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v373, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v372, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v180, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v379, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v447, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v380, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v448, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v51, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v383, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v452, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v388, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v242, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v469, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v470, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v243, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v406, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v390, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v411, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v412, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v424, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v422, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v423, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v424, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v425, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v426, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v427, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v496, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v497, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v498, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v436, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v404, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v406, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v436, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v437, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v438, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v439, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v440, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v438, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v449, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v453, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v384, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v501, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v63, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v512, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v294, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v559, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v560, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v561, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v562, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v563, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v426, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v427, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v472, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v428, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v523, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v571, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v296, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v234, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v156, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v254, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v255, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v591, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v258, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v592, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v593, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v488, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v64, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v489, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v490, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v298, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v435, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v436, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v437, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v438, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v439, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v440, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v441, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v442, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v443, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v556, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v557, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v238, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v558, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v262, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v573, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v574, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v575, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v576, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v577, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v578, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v579, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v71, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v668, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v66, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v72, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v73, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v74, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v75, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v76, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v77, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v67, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v68, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v69, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v70, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v71, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v72, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v78, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v79, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v73, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v80, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v81, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v82, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v83, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v581, resolved type: short} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v74, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v75, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v669, resolved type: java.lang.reflect.Method} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v670, resolved type: java.lang.Class<?>} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v582, resolved type: short} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v76, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r36v79, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v86, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v671, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v583, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v673, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v585, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v417, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v420, resolved type: long} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r35v90, resolved type: java.lang.String} */
        /* JADX WARNING: type inference failed for: r6v304 */
        /* JADX WARNING: type inference failed for: r6v306 */
        /* JADX WARNING: type inference failed for: r6v307 */
        /* JADX WARNING: type inference failed for: r6v542 */
        /* JADX WARNING: type inference failed for: r6v543 */
        /* JADX WARNING: Can't wrap try/catch for region: R(20:188|190|191|192|193|194|195|196|199|200|(0)|205|(0)|208|209|(4:210|211|(0)|440)|230|316|318|320) */
        /* JADX WARNING: Can't wrap try/catch for region: R(5:204|203|309|310|311) */
        /* JADX WARNING: Can't wrap try/catch for region: R(6:163|164|257|258|259|260) */
        /* JADX WARNING: Code restructure failed: missing block: B:187:?, code lost:
            r6.close();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:197:0x1648, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:202:0x165a, code lost:
            r43 = 23 - (android.view.ViewConfiguration.getJumpTapTimeout() >> 16);
            r6 = 1131 - (android.view.KeyEvent.getMaxKeyCode() >> 16);
            r7 = (byte) 0;
            r11 = (byte) (r7 + 1);
            r13 = new java.lang.Object[1];
            h(r7, r11, (byte) (r11 - 1), r13);
            r4 = com.facetec.sdk.jf.c(r43, (char) android.text.TextUtils.indexOf("", "", 0), r6, -810722503, false, (java.lang.String) r13[0], (java.lang.Class[]) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:207:0x16b7, code lost:
            r43 = 23 - (android.os.Process.myTid() >> 22);
            r7 = (byte) 0;
            r10 = (byte) (r7 + 1);
            r12 = new java.lang.Object[1];
            h(r7, r10, (byte) (r10 - 1), r12);
            r2 = com.facetec.sdk.jf.c(r43, (char) (-1 - ((byte) android.view.KeyEvent.getModifierMetaStateMask())), android.text.TextUtils.indexOf("", '0', 0) + 1132, -810722503, false, (java.lang.String) r12[0], (java.lang.Class[]) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:213:0x173b, code lost:
            r5 = r2[r4];
            r7 = new java.lang.Object[1];
            g((byte) android.text.TextUtils.indexOf("", ""), 300619366 - android.text.TextUtils.getOffsetBefore("", 0), (short) (android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16), -105 - (~(-android.widget.ExpandableListView.getPackedPositionGroup(0))), 1404426096 - android.view.MotionEvent.axisFromString(""), r7);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:214:0x177d, code lost:
            if (r5.startsWith((java.lang.String) r7[0]) == false) goto L_0x177f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:215:0x177f, code lost:
            r7 = -android.text.AndroidCharacter.getMirror('0');
            r10 = new java.lang.Object[1];
            g((byte) ((r7 & 48) + (r7 | 48)), 300619365 - (~(-android.graphics.drawable.Drawable.resolveOpacity(0, 0))), (short) (-1 - android.view.MotionEvent.axisFromString("")), -105 - (~(-(-android.view.View.resolveSize(0, 0)))), 1404426115 - (~(android.view.KeyEvent.getMaxKeyCode() >> 16)), r10);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:216:0x17cd, code lost:
            if (r5.startsWith((java.lang.String) r10[0]) == false) goto L_0x17cf;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:217:0x17cf, code lost:
            r43 = 2 - android.view.View.resolveSizeAndState(0, 0, 0);
            r6 = -(-android.graphics.Color.green(0));
            r45 = (r6 ^ 8) + ((r6 & 8) << 1);
            r6 = -(android.media.AudioTrack.getMaxVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
            r46 = (r6 ^ 163) + ((r6 & 163) << 1);
            r6 = new java.lang.Object[1];
            f(r43, true, r45, r46, "\u0001\u0010ￚ\u0005\u0007\u0001\u000b\u0003", r6);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:218:0x1807, code lost:
            if (r5.startsWith((java.lang.String) r6[0]) != false) goto L_0x1809;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:219:0x1809, code lost:
            r9 = -android.widget.ExpandableListView.getPackedPositionChild(0);
            r6 = android.view.ViewConfiguration.getKeyRepeatTimeout() >> 16;
            r11 = (r6 & 1) + (r6 | 1);
            r6 = (android.os.Process.getElapsedCpuTime() > 0 ? 1 : (android.os.Process.getElapsedCpuTime() == 0 ? 0 : -1));
            r12 = (r6 ^ 123) + ((r6 & 123) << 1);
            r6 = new java.lang.Object[1];
            f(r9, false, r11, r12, "\u0000", r6);
            r5 = r5.split((java.lang.String) r6[0]);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:220:0x183c, code lost:
            if (r5.length > 1) goto L_0x183e;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:221:0x183e, code lost:
            r11 = r38;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:222:0x1846, code lost:
            if (r5[1].equalsIgnoreCase(r11) != false) goto L_0x1848;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:225:0x1849, code lost:
            r2 = new java.lang.Object[5];
            r2[0] = new int[1];
            r2[1] = new int[1];
            r2[2] = new int[1];
            r1 = (~(r8 & 20)) & (r8 | 20);
            ((int[]) r2[0])[0] = r8;
            ((int[]) r2[1])[0] = r1;
            r2[4] = null;
            r2[3] = (java.lang.String) android.support.v4.media.session.h.l(r37, r35, r36);
            r1 = ~(-608176201 | r8);
            r3 = ((~(-608176201 | r15)) * 476) + ((r1 * 952) + (((414746385 | r1) * -476) - 787714719));
            r1 = -(-((r3 & 16) + (r3 | 16)));
            r3 = (r54 & r1) + (r54 | r1);
            r1 = r3 << 13;
            r1 = (r1 & (~r3)) | ((~r1) & r3);
            r3 = r1 >>> 17;
            r1 = ((~r1) & r3) | ((~r3) & r1);
            r4 = r1 << 5;
            ((int[]) r2[2])[0] = (r1 | r4) & (~(r1 & r4));
            r3 = r54;
            r4 = r2;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:226:0x18ca, code lost:
            r5 = r35;
            r6 = r36;
            r9 = r37;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:228:0x18d2, code lost:
            r5 = r35;
            r6 = r36;
            r9 = r37;
            r11 = r38;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:229:0x18db, code lost:
            r4 = r4 + 1;
            r35 = r5;
            r36 = r6;
            r37 = r9;
            r38 = r11;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:315:0x1a27, code lost:
            throw r0;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:317:?, code lost:
            r36 = r36;
            r35 = r35;
            r4 = r4;
            r3 = r3;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:92:0x0fa4, code lost:
            r1 = 1;
         */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:199:0x164c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:259:0x1947 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:309:0x19dd */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:202:0x165a A[Catch:{ Exception -> 0x1697 }] */
        /* JADX WARNING: Removed duplicated region for block: B:207:0x16b7 A[Catch:{ Exception -> 0x1697 }] */
        /* JADX WARNING: Removed duplicated region for block: B:213:0x173b A[Catch:{ IOException -> 0x18e6 }] */
        /* JADX WARNING: Removed duplicated region for block: B:268:0x1963 A[Catch:{ Exception -> 0x19dd }] */
        /* JADX WARNING: Removed duplicated region for block: B:269:0x1964 A[Catch:{ Exception -> 0x19dd }] */
        /* JADX WARNING: Removed duplicated region for block: B:280:0x1987 A[Catch:{ Exception -> 0x19dd }] */
        /* JADX WARNING: Removed duplicated region for block: B:281:0x1988 A[Catch:{ Exception -> 0x19dd }] */
        /* JADX WARNING: Removed duplicated region for block: B:291:0x19aa A[Catch:{ Exception -> 0x19dd }] */
        /* JADX WARNING: Removed duplicated region for block: B:292:0x19ab A[Catch:{ Exception -> 0x19dd }] */
        /* JADX WARNING: Removed duplicated region for block: B:305:0x19d2 A[Catch:{ Exception -> 0x19dd }] */
        /* JADX WARNING: Removed duplicated region for block: B:306:0x19d3 A[Catch:{ Exception -> 0x19dd }] */
        /* JADX WARNING: Removed duplicated region for block: B:327:0x1ab7 A[RETURN] */
        /* JADX WARNING: Removed duplicated region for block: B:328:0x1ab8  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object[] b(android.content.Context r51, int r52, int r53, int r54) {
            /*
                r1 = r51
                r2 = r52
                r3 = r54
                r10 = 0
                int r11 = android.view.View.resolveSize(r10, r10)
                int r11 = -r11
                r12 = r11 & 10
                r11 = r11 | 10
                int r13 = r12 + r11
                int r11 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                r12 = 16
                int r11 = r11 >> r12
                int r11 = -r11
                r14 = r11 ^ 34
                r11 = r11 & 34
                r15 = 1
                int r11 = r11 << r15
                int r11 = r11 + r14
                int r14 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r14 = (byte) r14
                int r14 = -r14
                int r4 = com.facetec.sdk.fg.a()
                int r7 = r14 * -520
                r16 = 85608(0x14e68, float:1.19962E-40)
                r17 = r7 & r16
                r7 = r7 | r16
                int r17 = r17 + r7
                int r7 = ~r14
                r9 = r7 ^ 164(0xa4, float:2.3E-43)
                r5 = r7 & 164(0xa4, float:2.3E-43)
                r5 = r5 | r9
                r5 = r5 | r4
                int r5 = ~r5
                r6 = 521(0x209, float:7.3E-43)
                int r5 = r5 * 521
                int r5 = ~r5
                int r17 = r17 - r5
                int r17 = r17 + -1
                r5 = -165(0xffffffffffffff5b, float:NaN)
                r9 = r5 | r14
                int r9 = ~r9
                int r9 = r9 * -1042
                int r9 = -r9
                int r9 = -r9
                r16 = r17 | r9
                int r16 = r16 << 1
                r9 = r17 ^ r9
                int r16 = r16 - r9
                r9 = r5 ^ r14
                r5 = r5 & r14
                r5 = r5 | r9
                int r5 = ~r5
                int r4 = ~r4
                r9 = r7 ^ r4
                r4 = r4 & r7
                r4 = r4 | r9
                r7 = r4 ^ 164(0xa4, float:2.3E-43)
                r4 = r4 & 164(0xa4, float:2.3E-43)
                r4 = r4 | r7
                int r4 = ~r4
                r7 = r5 ^ r4
                r4 = r4 & r5
                r4 = r4 | r7
                int r4 = r4 * 521
                int r4 = -r4
                int r4 = -r4
                r5 = r16 ^ r4
                r4 = r16 & r4
                int r4 = r4 << r15
                int r16 = r5 + r4
                java.lang.String r17 = "\u0000￾\u0011\u0006\f\u000b￦\u000b\u0003\f￾\u000b\u0001\u000f\f\u0006\u0001ￋ\u0000\f\u000b\u0011\u0002\u000b\u0011ￋ\r\nￋ￞\r\r\t\u0006"
                java.lang.Object[] r4 = new java.lang.Object[r15]
                r14 = 0
                r5 = 1
                r15 = r11
                r18 = r4
                f(r13, r14, r15, r16, r17, r18)
                r4 = r4[r10]
                java.lang.String r4 = (java.lang.String) r4
                int r7 = android.view.ViewConfiguration.getTapTimeout()
                int r7 = r7 >> r12
                int r7 = -r7
                r9 = 5
                r11 = r7 | 5
                int r11 = r11 << r5
                r7 = r7 ^ r9
                int r13 = r11 - r7
                int r7 = android.view.View.MeasureSpec.getSize(r10)
                r11 = r7 | 7
                int r11 = r11 << r5
                r7 = r7 ^ 7
                int r15 = r11 - r7
                java.lang.String r7 = ""
                java.lang.String r11 = ""
                int r7 = android.text.TextUtils.indexOf(r7, r11, r10)
                int r7 = -r7
                r11 = r7 & 165(0xa5, float:2.31E-43)
                r7 = r7 | 165(0xa5, float:2.31E-43)
                int r16 = r11 + r7
                java.lang.String r17 = "￡￾\u0011￾\u0001\u000f\u0006"
                java.lang.Object[] r7 = new java.lang.Object[r5]
                r14 = 1
                r18 = r7
                f(r13, r14, r15, r16, r17, r18)
                r7 = r7[r10]
                java.lang.String r7 = (java.lang.String) r7
                java.lang.String r11 = ""
                int r11 = android.view.KeyEvent.keyCodeFromString(r11)
                byte r13 = (byte) r11
                int r11 = android.view.ViewConfiguration.getEdgeSlop()
                int r11 = r11 >> r12
                r14 = 300619360(0x11eb1660, float:3.7090252E-28)
                int r14 = r14 - r11
                r23 = 0
                int r11 = android.widget.ExpandableListView.getPackedPositionGroup(r23)
                short r15 = (short) r11
                int r11 = android.view.View.resolveSizeAndState(r10, r10, r10)
                int r11 = -r11
                int r11 = -r11
                r16 = r11 & -104(0xffffffffffffff98, float:NaN)
                r11 = r11 | -104(0xffffffffffffff98, float:NaN)
                int r16 = r16 + r11
                float r11 = android.media.AudioTrack.getMinVolume()
                r27 = 32
                r6 = -1
                r30 = 3
                r31 = 4
                r8 = 0
                r17 = 1404426076(0x53b5d75c, float:1.56200442E12)
                r9 = 0
                int r11 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
                int r11 = -r11
                int r11 = -r11
                r18 = r11 & r17
                r11 = r11 | r17
                int r17 = r18 + r11
                java.lang.Object[] r11 = new java.lang.Object[r5]
                r18 = r11
                g(r13, r14, r15, r16, r17, r18)
                r11 = r11[r10]
                java.lang.String r11 = (java.lang.String) r11
                if (r1 != 0) goto L_0x0a11
                int r1 = android.graphics.ImageFormat.getBitsPerPixel(r10)
                int r1 = -r1
                r4 = r1 ^ -1
                int r1 = r1 << r5
                int r4 = r4 + r1
                byte r13 = (byte) r4
                long r14 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
                r1 = 300619300(0x11eb1624, float:3.7090108E-28)
                r4 = 1404425932(0x53b5d6cc, float:1.56198555E12)
                int r7 = (r14 > r23 ? 1 : (r14 == r23 ? 0 : -1))
                int r7 = -r7
                int r7 = -r7
                r11 = r7 | r1
                int r11 = r11 << r5
                r1 = r1 ^ r7
                int r14 = r11 - r1
                int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()
                int r1 = r1 >> r12
                short r15 = (short) r1
                double r16 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r10)
                r18 = 0
                int r1 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
                int r1 = -r1
                r7 = r1 & -104(0xffffffffffffff98, float:NaN)
                r1 = r1 | -104(0xffffffffffffff98, float:NaN)
                int r16 = r7 + r1
                long r17 = android.widget.ExpandableListView.getPackedPositionForGroup(r10)
                int r1 = (r17 > r23 ? 1 : (r17 == r23 ? 0 : -1))
                int r1 = -r1
                int r1 = -r1
                r7 = r1 & r4
                r1 = r1 | r4
                int r17 = r7 + r1
                java.lang.Object[] r1 = new java.lang.Object[r5]
                r18 = r1
                g(r13, r14, r15, r16, r17, r18)
                r1 = r1[r10]
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch:{ all -> 0x0198 }
                r4[r10] = r1     // Catch:{ all -> 0x0198 }
                r1 = 438109553(0x1a1d0571, float:3.2471235E-23)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x0198 }
                if (r1 != 0) goto L_0x019c
                int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0198 }
                int r1 = r1 >> r12
                int r13 = r1 + 23
                int r1 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x0198 }
                int r1 = r1 >> 8
                int r1 = 24219 - r1
                char r14 = (char) r1     // Catch:{ all -> 0x0198 }
                int r1 = android.widget.ExpandableListView.getPackedPositionType(r23)     // Catch:{ all -> 0x0198 }
                int r15 = r1 + 2019
                byte r1 = (byte) r10     // Catch:{ all -> 0x0198 }
                int r7 = r1 + 1
                byte r7 = (byte) r7     // Catch:{ all -> 0x0198 }
                int r11 = r7 + -1
                byte r11 = (byte) r11     // Catch:{ all -> 0x0198 }
                java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x0198 }
                h(r1, r7, r11, r9)     // Catch:{ all -> 0x0198 }
                r1 = r9[r10]     // Catch:{ all -> 0x0198 }
                r18 = r1
                java.lang.String r18 = (java.lang.String) r18     // Catch:{ all -> 0x0198 }
                java.lang.Class[] r1 = new java.lang.Class[r5]     // Catch:{ all -> 0x0198 }
                java.lang.Class<java.lang.String> r7 = java.lang.String.class
                r1[r10] = r7     // Catch:{ all -> 0x0198 }
                r16 = -897171105(0xffffffffca86415f, float:-4399279.5)
                r17 = 0
                r19 = r1
                java.lang.Object r1 = com.facetec.sdk.jf.c(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x0198 }
                goto L_0x019c
            L_0x0198:
                r0 = move-exception
                r1 = r0
                goto L_0x2ab6
            L_0x019c:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x0198 }
                java.lang.Object r1 = r1.invoke(r8, r4)     // Catch:{ all -> 0x0198 }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x0198 }
                long r13 = r1.longValue()     // Catch:{ all -> 0x0198 }
                r1 = 1721608760(0x669daa38, float:3.7227576E23)
                long r8 = (long) r1
                r1 = -501(0xfffffffffffffe0b, float:NaN)
                long r10 = (long) r1
                long r10 = r10 * r8
                r1 = 503(0x1f7, float:7.05E-43)
                long r5 = (long) r1
                long r5 = r5 * r13
                long r5 = r5 + r10
                r1 = -502(0xfffffffffffffe0a, float:NaN)
                long r10 = (long) r1
                r1 = -1
                long r3 = (long) r1
                long r18 = r13 ^ r3
                r33 = r13
                long r12 = (long) r2
                long r35 = r18 | r12
                long r35 = r35 ^ r3
                long r33 = r8 | r33
                long r33 = r33 ^ r3
                long r33 = r35 | r33
                long r33 = r33 * r10
                long r33 = r33 + r5
                long r5 = r12 ^ r3
                long r35 = r18 | r5
                long r35 = r35 | r8
                long r35 = r35 ^ r3
                long r10 = r10 * r35
                long r10 = r10 + r33
                r1 = 502(0x1f6, float:7.03E-43)
                long r14 = (long) r1
                long r7 = r8 ^ r3
                long r7 = r7 | r12
                long r7 = r7 ^ r3
                long r7 = r18 | r7
                long r14 = r14 * r7
                long r14 = r14 + r10
                r1 = -2019717388(0xffffffff879d8ef4, float:-2.3706755E-34)
                long r7 = (long) r1
                long r14 = r14 + r7
                long r7 = r14 >> r27
                int r1 = (int) r7
                java.lang.Thread r7 = java.lang.Thread.currentThread()
                int r7 = r7.getPriority()
                r8 = 182810954(0xae5794a, float:2.2097522E-32)
                r8 = r8 | r7
                int r8 = ~r8
                r9 = 1611302581(0x600a86b5, float:3.992746E19)
                r8 = r8 | r9
                int r9 = ~r7
                r10 = -174076171(0xfffffffff59fcef5, float:-4.051625E32)
                r9 = r9 | r10
                int r9 = ~r9
                r8 = r8 | r9
                int r8 = r8 * -470
                r10 = -1459771912(0xffffffffa8fda5f8, float:-2.816062E-14)
                int r8 = r8 + r10
                r10 = 1794113535(0x6aefffff, float:1.4507109E26)
                r7 = r7 | r10
                int r7 = ~r7
                r7 = r7 | r9
                int r7 = r7 * 470
                int r7 = r7 + r8
                r1 = r1 & r7
                int r7 = (int) r14
                java.lang.Runtime r8 = java.lang.Runtime.getRuntime()
                long r8 = r8.freeMemory()
                int r9 = (int) r8
                int r8 = ~r9
                r10 = -471587022(0xffffffffe3e42732, float:-8.417364E21)
                r10 = r10 | r8
                int r10 = ~r10
                r11 = 1908813431(0x71c62e77, float:1.9626945E30)
                r11 = r11 | r9
                int r11 = ~r11
                r10 = r10 | r11
                int r10 = r10 * 1900
                r11 = -1871736089(0xffffffff906f92e7, float:-4.724761E-29)
                int r10 = r10 + r11
                r11 = -1908813432(0xffffffff8e39d188, float:-2.2903896E-30)
                r14 = r8 | r11
                int r14 = ~r14
                r15 = 471587021(0x1c1bd8cd, float:5.1565406E-22)
                r11 = r15 | r9
                int r11 = ~r11
                r11 = r11 | r14
                int r11 = r11 * -950
                int r11 = r11 + r10
                r8 = r8 | r15
                int r8 = ~r8
                r10 = -1908813432(0xffffffff8e39d188, float:-2.2903896E-30)
                r9 = r9 | r10
                int r9 = ~r9
                r8 = r8 | r9
                int r8 = r8 * 950
                int r8 = r8 + r11
                r7 = r7 & r8
                r1 = r1 | r7
                if (r1 == 0) goto L_0x02bc
                r1 = 5
                java.lang.Object[] r7 = new java.lang.Object[r1]
                r1 = 1
                int[] r8 = new int[r1]
                r9 = 0
                r7[r9] = r8
                int[] r10 = new int[r1]
                r7[r1] = r10
                int[] r11 = new int[r1]
                r1 = 2
                r7[r1] = r11
                r1 = r2 & 50
                int r1 = ~r1
                r11 = r2 | 50
                r1 = r1 & r11
                int[] r8 = (int[]) r8
                r8[r9] = r2
                int[] r10 = (int[]) r10
                r10[r9] = r1
                r1 = 0
                r7[r31] = r1
                r7[r30] = r1
                r1 = 687044688(0x28f37850, float:2.7030597E-14)
                int r1 = android.support.v4.media.session.h.i(r1)
                r8 = -1024877478(0xffffffffc2e99c5a, float:-116.805374)
                r8 = r8 | r1
                int r8 = ~r8
                r9 = 1007952805(0x3c1423a5, float:0.009041701)
                r8 = r8 | r9
                int r8 = r8 * -566
                r9 = 361201267(0x15877e73, float:5.472557E-26)
                int r8 = r8 + r9
                r9 = -16924673(0xfffffffffefdbfff, float:-1.6864579E38)
                r1 = r1 | r9
                int r1 = ~r1
                int r1 = r1 * 566
                int r1 = r1 + r8
                r8 = 16
                r9 = r1 & 16
                r1 = r1 | r8
                int r9 = r9 + r1
                r10 = r3
                r3 = r54
                r1 = r3 & r9
                r4 = r3 | r9
                int r1 = r1 + r4
                int r4 = r1 << 13
                r1 = r1 ^ r4
                int r4 = r1 >>> 17
                r8 = r1 & r4
                int r8 = ~r8
                r1 = r1 | r4
                r1 = r1 & r8
                r4 = 5
                int r8 = r1 << 5
                r1 = r1 ^ r8
                r8 = 2
                r9 = r7[r8]
                int[] r9 = (int[]) r9
                r14 = 0
                r9[r14] = r1
                r4 = 1
                r8 = 0
                goto L_0x0316
            L_0x02bc:
                r10 = r3
                r4 = 5
                r8 = 2
                r14 = 0
                r3 = r54
                java.lang.Object[] r7 = new java.lang.Object[r4]
                r1 = 1
                int[] r4 = new int[r1]
                r7[r14] = r4
                int[] r9 = new int[r1]
                r7[r1] = r9
                int[] r15 = new int[r1]
                r7[r8] = r15
                int[] r4 = (int[]) r4
                r4[r14] = r2
                int[] r9 = (int[]) r9
                r9[r14] = r2
                r1 = 0
                r7[r31] = r1
                r7[r30] = r1
                r4 = -968561053(0xffffffffc644ee63, float:-12603.597)
                r4 = r4 | r2
                int r4 = ~r4
                r8 = 122002953(0x7459e09, float:1.4867075E-34)
                r4 = r4 | r8
                int r4 = r4 * -366
                r8 = -1333421291(0xffffffffb0859b15, float:-9.721101E-10)
                int r4 = r4 + r8
                r8 = -951714197(0xffffffffc745fe6b, float:-50686.418)
                r8 = r8 | r2
                int r8 = ~r8
                r9 = 105156097(0x6448e01, float:3.696783E-35)
                r8 = r8 | r9
                int r8 = r8 * 366
                int r8 = r8 + r4
                int r4 = ~r8
                int r4 = r3 - r4
                r8 = 1
                int r4 = r4 - r8
                int r8 = r4 << 13
                r9 = r4 & r8
                int r9 = ~r9
                r4 = r4 | r8
                r4 = r4 & r9
                int r8 = r4 >>> 17
                r4 = r4 ^ r8
                r8 = 5
                int r9 = r4 << 5
                r8 = r4 & r9
                int r8 = ~r8
                r4 = r4 | r9
                r4 = r4 & r8
                int[] r15 = (int[]) r15
                r8 = 0
                r15[r8] = r4
                r4 = 1
            L_0x0316:
                r9 = r7[r4]
                int[] r9 = (int[]) r9
                r4 = r9[r8]
                if (r4 == r2) goto L_0x031f
                return r7
            L_0x031f:
                long r14 = android.widget.ExpandableListView.getPackedPositionForChild(r8, r8)
                r34 = 0
                int r4 = (r14 > r23 ? 1 : (r14 == r23 ? 0 : -1))
                int r4 = -r4
                int r4 = -r4
                r7 = r4 & 21
                r4 = r4 | 21
                int r33 = r7 + r4
                java.lang.String r4 = ""
                r7 = 48
                int r4 = android.text.TextUtils.lastIndexOf(r4, r7)
                r7 = r4 | 21
                r8 = 1
                int r7 = r7 << r8
                r4 = r4 ^ 21
                int r35 = r7 - r4
                r4 = 0
                long r14 = android.widget.ExpandableListView.getPackedPositionForChild(r4, r4)
                int r4 = (r14 > r23 ? 1 : (r14 == r23 ? 0 : -1))
                int r4 = ~r4
                int r4 = 168 - r4
                java.lang.String r37 = "￉\r\u0013\r\u000e￿\u0007￉\u0010\n\u0002\t\b￿￹\r\n￻�￿"
                java.lang.Object[] r7 = new java.lang.Object[r8]
                r36 = r4
                r38 = r7
                f(r33, r34, r35, r36, r37, r38)
                r4 = 0
                r7 = r7[r4]
                java.lang.String r7 = (java.lang.String) r7
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x0198 }
                r9[r4] = r7     // Catch:{ all -> 0x0198 }
                r7 = 438109553(0x1a1d0571, float:3.2471235E-23)
                java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0198 }
                if (r7 != 0) goto L_0x03ac
                int r7 = android.graphics.Color.alpha(r4)     // Catch:{ all -> 0x0198 }
                int r33 = 23 - r7
                int r4 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0198 }
                r7 = 16
                int r4 = r4 >> r7
                int r4 = 24219 - r4
                char r4 = (char) r4     // Catch:{ all -> 0x0198 }
                float r7 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0198 }
                r8 = 0
                int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
                int r7 = r7 + 2018
                r8 = 0
                byte r14 = (byte) r8     // Catch:{ all -> 0x0198 }
                r15 = 1
                int r1 = r14 + 1
                byte r1 = (byte) r1     // Catch:{ all -> 0x0198 }
                int r8 = r1 + -1
                byte r8 = (byte) r8     // Catch:{ all -> 0x0198 }
                r18 = r5
                java.lang.Object[] r5 = new java.lang.Object[r15]     // Catch:{ all -> 0x0198 }
                h(r14, r1, r8, r5)     // Catch:{ all -> 0x0198 }
                r1 = 0
                r5 = r5[r1]     // Catch:{ all -> 0x0198 }
                r38 = r5
                java.lang.String r38 = (java.lang.String) r38     // Catch:{ all -> 0x0198 }
                java.lang.Class[] r5 = new java.lang.Class[r15]     // Catch:{ all -> 0x0198 }
                java.lang.Class<java.lang.String> r6 = java.lang.String.class
                r5[r1] = r6     // Catch:{ all -> 0x0198 }
                r36 = -897171105(0xffffffffca86415f, float:-4399279.5)
                r37 = 0
                r34 = r4
                r35 = r7
                r39 = r5
                java.lang.Object r7 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)     // Catch:{ all -> 0x0198 }
                goto L_0x03ae
            L_0x03ac:
                r18 = r5
            L_0x03ae:
                java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0198 }
                r1 = 0
                java.lang.Object r4 = r7.invoke(r1, r9)     // Catch:{ all -> 0x0198 }
                java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0198 }
                long r4 = r4.longValue()     // Catch:{ all -> 0x0198 }
                r1 = 76802662(0x493ea66, float:3.4774795E-36)
                long r6 = (long) r1
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                long r8 = r1.getId()
                int r1 = (int) r8
                r8 = -496(0xfffffffffffffe10, float:NaN)
                long r8 = (long) r8
                long r33 = r8 * r6
                long r8 = r8 * r4
                long r8 = r8 + r33
                r14 = 497(0x1f1, float:6.96E-43)
                long r14 = (long) r14
                long r33 = r6 ^ r10
                long r35 = r4 ^ r10
                long r37 = r33 | r35
                long r39 = r37 ^ r10
                long r39 = r39 * r14
                long r39 = r39 + r8
                long r8 = (long) r1
                long r37 = r37 | r8
                long r37 = r37 ^ r10
                long r41 = r8 ^ r10
                long r43 = r35 | r41
                long r43 = r43 | r6
                long r43 = r43 ^ r10
                long r37 = r37 | r43
                long r37 = r37 * r14
                long r37 = r37 + r39
                long r39 = r33 | r41
                long r39 = r39 ^ r10
                long r4 = r33 | r4
                long r4 = r4 ^ r10
                long r4 = r39 | r4
                long r6 = r35 | r6
                long r6 = r6 | r8
                long r6 = r6 ^ r10
                long r4 = r4 | r6
                long r14 = r14 * r4
                long r14 = r14 + r37
                r1 = -374911290(0xffffffffe9a74ec6, float:-2.5282826E25)
                long r4 = (long) r1
                long r14 = r14 + r4
                long r4 = r14 >> r27
                int r1 = (int) r4
                int r4 = ~r2
                r5 = -2785281(0xffffffffffd57fff, float:NaN)
                r5 = r5 | r4
                int r5 = ~r5
                r6 = 1082048904(0x407ec188, float:3.9805622)
                r6 = r6 | r2
                int r6 = ~r6
                r5 = r5 | r6
                int r5 = r5 * 520
                r6 = 1453231322(0x569e8cda, float:8.7163895E13)
                int r5 = r5 + r6
                r6 = -1082048905(0xffffffffbf813e77, float:-1.0097188)
                r6 = r6 | r4
                int r6 = ~r6
                r7 = 355177506(0x152b9422, float:3.465003E-26)
                r7 = r7 | r2
                int r7 = ~r7
                r6 = r6 | r7
                int r6 = r6 * -1040
                int r6 = r6 + r5
                r5 = -355177507(0xffffffffead46bdd, float:-1.2840082E26)
                r5 = r5 | r4
                int r5 = ~r5
                r8 = 1079263624(0x40544188, float:3.3164997)
                r5 = r5 | r8
                r5 = r5 | r7
                int r5 = r5 * 520
                int r5 = r5 + r6
                r1 = r1 & r5
                int r5 = (int) r14
                r6 = -743141669(0xffffffffd3b48edb, float:-1.55098166E12)
                r7 = r6 | r4
                int r7 = ~r7
                r8 = 4276228(0x414004, float:5.992272E-39)
                r7 = r7 | r8
                int r7 = r7 * 98
                r8 = -714519314(0xffffffffd5694cee, float:-1.60322887E13)
                int r7 = r7 + r8
                r8 = -2114599218(0xffffffff81f5c6ce, float:-9.0284057E-38)
                r8 = r8 | r4
                int r8 = ~r8
                r8 = r8 | r6
                r9 = 2114599217(0x7e0a3931, float:4.5932605E37)
                r9 = r9 | r2
                int r9 = ~r9
                r8 = r8 | r9
                int r8 = r8 * -49
                int r8 = r8 + r7
                r6 = r6 | r2
                int r6 = ~r6
                r7 = -2118875446(0xffffffff81b486ca, float:-6.631497E-38)
                r6 = r6 | r7
                int r6 = r6 * 49
                int r6 = r6 + r8
                r5 = r5 & r6
                r6 = r1 ^ r5
                r1 = r1 & r5
                r1 = r1 | r6
                if (r1 == 0) goto L_0x04d7
                r1 = 5
                java.lang.Object[] r5 = new java.lang.Object[r1]
                r1 = 1
                int[] r6 = new int[r1]
                r7 = 0
                r5[r7] = r6
                int[] r7 = new int[r1]
                r5[r1] = r7
                int[] r8 = new int[r1]
                r1 = 2
                r5[r1] = r8
                r1 = r2 & 60
                int r1 = ~r1
                r9 = r2 | 60
                r1 = r1 & r9
                int[] r6 = (int[]) r6
                r9 = 0
                r6[r9] = r2
                int[] r7 = (int[]) r7
                r7[r9] = r1
                r1 = 0
                r5[r31] = r1
                r5[r30] = r1
                r1 = -819031529(0xffffffffcf2e9217, float:-2.92880973E9)
                r1 = r1 | r4
                int r1 = ~r1
                r6 = 550513728(0x20d02c40, float:3.5265853E-19)
                r1 = r1 | r6
                r7 = 271532477(0x102f41bd, float:3.4563308E-29)
                r9 = r4 | r7
                int r9 = ~r9
                r1 = r1 | r9
                int r1 = r1 * 464
                r9 = 454074805(0x1b10a1b5, float:1.1963651E-22)
                int r1 = r1 + r9
                r9 = -268517801(0xffffffffeffebe57, float:-1.576786E29)
                r9 = r9 | r2
                int r9 = r9 * -464
                int r9 = r9 + r1
                r1 = r2 | r7
                int r1 = ~r1
                r1 = r1 | r6
                int r1 = r1 * 464
                int r1 = r1 + r9
                r6 = 16
                int r1 = r1 + r6
                int r1 = r1 + r3
                int r6 = r1 << 13
                r7 = r1 & r6
                int r7 = ~r7
                r1 = r1 | r6
                r1 = r1 & r7
                int r6 = r1 >>> 17
                int r7 = ~r6
                r7 = r7 & r1
                int r1 = ~r1
                r1 = r1 & r6
                r1 = r1 | r7
                r6 = 5
                int r7 = r1 << 5
                int r9 = ~r7
                r9 = r9 & r1
                int r1 = ~r1
                r1 = r1 & r7
                r1 = r1 | r9
                int[] r8 = (int[]) r8
                r7 = 0
                r8[r7] = r1
                r1 = 1
                r6 = 0
                goto L_0x053a
            L_0x04d7:
                r6 = 5
                r7 = 0
                java.lang.Object[] r5 = new java.lang.Object[r6]
                r1 = 1
                int[] r6 = new int[r1]
                r5[r7] = r6
                int[] r8 = new int[r1]
                r5[r1] = r8
                int[] r9 = new int[r1]
                r1 = 2
                r5[r1] = r9
                int[] r6 = (int[]) r6
                r6[r7] = r2
                int[] r8 = (int[]) r8
                r8[r7] = r2
                r1 = 0
                r5[r31] = r1
                r5[r30] = r1
                r1 = -199114149(0xfffffffff421c25b, float:-5.1263537E31)
                r6 = r1 | r2
                int r6 = ~r6
                r7 = 16920576(0x1023000, float:2.3911667E-38)
                r6 = r6 | r7
                int r6 = r6 * 336
                r7 = -1735562403(0xffffffff988d6b5d, float:-3.6556055E-24)
                int r6 = r6 + r7
                r7 = 891449857(0x35227201, float:6.05156E-7)
                r8 = r2 | r7
                int r8 = ~r8
                r14 = -1073643430(0xffffffffc001805a, float:-2.023459)
                r8 = r8 | r14
                int r8 = r8 * -168
                int r8 = r8 + r6
                r6 = r4 | r7
                int r6 = ~r6
                r1 = r1 | r6
                int r1 = r1 * 168
                int r1 = r1 + r8
                r6 = r3 & r1
                r1 = r1 | r3
                int r6 = r6 + r1
                int r1 = r6 << 13
                r7 = r6 & r1
                int r7 = ~r7
                r1 = r1 | r6
                r1 = r1 & r7
                int r6 = r1 >>> 17
                int r7 = ~r6
                r7 = r7 & r1
                int r1 = ~r1
                r1 = r1 & r6
                r1 = r1 | r7
                r6 = 5
                int r7 = r1 << 5
                r6 = r1 & r7
                int r6 = ~r6
                r1 = r1 | r7
                r1 = r1 & r6
                int[] r9 = (int[]) r9
                r6 = 0
                r9[r6] = r1
                r1 = 1
            L_0x053a:
                r7 = r5[r1]
                int[] r7 = (int[]) r7
                r1 = r7[r6]
                if (r1 == r2) goto L_0x0543
                return r5
            L_0x0543:
                float r1 = android.view.ViewConfiguration.getScrollFriction()
                r5 = 300619301(0x11eb1625, float:3.709011E-28)
                r6 = 1404425944(0x53b5d6d8, float:1.56198712E12)
                r7 = 0
                int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
                int r1 = -r1
                int r7 = com.facetec.sdk.fa.AnonymousClass20.e()
                int r8 = r1 * 934
                r9 = r8 | -932(0xfffffffffffffc5c, float:NaN)
                r14 = 1
                int r9 = r9 << r14
                r8 = r8 ^ -932(0xfffffffffffffc5c, float:NaN)
                int r9 = r9 - r8
                int r8 = ~r1
                int r14 = ~r7
                r25 = r8 ^ r14
                r8 = r8 & r14
                r8 = r25 | r8
                int r8 = ~r8
                r14 = -2
                r25 = r14 ^ r8
                r8 = r8 & r14
                r8 = r25 | r8
                int r8 = r8 * -933
                int r8 = -r8
                int r8 = -r8
                int r8 = ~r8
                int r9 = r9 - r8
                r8 = 1
                int r9 = r9 - r8
                int r7 = ~r7
                r7 = r7 | r14
                int r7 = ~r7
                r8 = r14 ^ r1
                r14 = r14 & r1
                r8 = r8 | r14
                int r8 = ~r8
                r7 = r7 | r8
                int r7 = r7 * 933
                r8 = r9 ^ r7
                r7 = r7 & r9
                r9 = 1
                int r7 = r7 << r9
                int r8 = r8 + r7
                r7 = r1 ^ 1
                r1 = r1 & r9
                r1 = r1 | r7
                int r1 = ~r1
                int r1 = r1 * 933
                int r1 = -r1
                int r1 = -r1
                r7 = r8 ^ r1
                r1 = r1 & r8
                int r1 = r1 << r9
                int r7 = r7 + r1
                byte r1 = (byte) r7
                java.lang.String r7 = ""
                r8 = 0
                int r7 = android.text.TextUtils.getCapsMode(r7, r8, r8)
                int r7 = -r7
                r8 = r7 | r5
                int r8 = r8 << r9
                r5 = r5 ^ r7
                int r34 = r8 - r5
                int r5 = android.view.ViewConfiguration.getTapTimeout()
                r7 = 16
                int r5 = r5 >> r7
                short r5 = (short) r5
                r7 = 48
                char r7 = android.text.AndroidCharacter.getMirror(r7)
                int r36 = -56 - r7
                r7 = 0
                int r8 = android.view.View.MeasureSpec.getSize(r7)
                r7 = r8 & r6
                r6 = r6 | r8
                int r37 = r7 + r6
                r6 = 1
                java.lang.Object[] r7 = new java.lang.Object[r6]
                r33 = r1
                r35 = r5
                r38 = r7
                g(r33, r34, r35, r36, r37, r38)
                r1 = 0
                r5 = r7[r1]
                java.lang.String r5 = (java.lang.String) r5
                java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x0198 }
                r7[r1] = r5     // Catch:{ all -> 0x0198 }
                r1 = 649460466(0x26b5faf2, float:1.2627417E-15)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x0198 }
                if (r1 != 0) goto L_0x0620
                long r5 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x0198 }
                r8 = -1
                int r1 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
                int r33 = r1 + 22
                java.lang.String r1 = ""
                r5 = 0
                int r1 = android.text.TextUtils.getCapsMode(r1, r5, r5)     // Catch:{ all -> 0x0198 }
                int r1 = r1 + 24219
                char r1 = (char) r1     // Catch:{ all -> 0x0198 }
                long r8 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x0198 }
                int r6 = (r8 > r23 ? 1 : (r8 == r23 ? 0 : -1))
                int r6 = 2020 - r6
                byte r8 = (byte) r5     // Catch:{ all -> 0x0198 }
                r9 = 2
                int r14 = r8 + 2
                byte r14 = (byte) r14     // Catch:{ all -> 0x0198 }
                int r15 = r14 + -2
                byte r9 = (byte) r15     // Catch:{ all -> 0x0198 }
                r15 = 1
                java.lang.Object[] r5 = new java.lang.Object[r15]     // Catch:{ all -> 0x0198 }
                h(r8, r14, r9, r5)     // Catch:{ all -> 0x0198 }
                r8 = 0
                r5 = r5[r8]     // Catch:{ all -> 0x0198 }
                r38 = r5
                java.lang.String r38 = (java.lang.String) r38     // Catch:{ all -> 0x0198 }
                java.lang.Class[] r5 = new java.lang.Class[r15]     // Catch:{ all -> 0x0198 }
                java.lang.Class<java.lang.String> r9 = java.lang.String.class
                r5[r8] = r9     // Catch:{ all -> 0x0198 }
                r36 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                r37 = 0
                r34 = r1
                r35 = r6
                r39 = r5
                java.lang.Object r1 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)     // Catch:{ all -> 0x0198 }
            L_0x0620:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x0198 }
                r5 = 0
                java.lang.Object r1 = r1.invoke(r5, r7)     // Catch:{ all -> 0x0198 }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x0198 }
                long r5 = r1.longValue()     // Catch:{ all -> 0x0198 }
                r1 = 426041048(0x1964ded8, float:1.1832327E-23)
                long r7 = (long) r1
                r1 = 755(0x2f3, float:1.058E-42)
                long r14 = (long) r1
                long r14 = r14 * r7
                r1 = -753(0xfffffffffffffd0f, float:NaN)
                r9 = r4
                long r3 = (long) r1
                long r3 = r3 * r5
                long r3 = r3 + r14
                r1 = -754(0xfffffffffffffd0e, float:NaN)
                long r14 = (long) r1
                long r21 = r7 ^ r10
                long r23 = r21 | r5
                long r33 = r23 ^ r10
                long r35 = r21 | r12
                long r35 = r35 ^ r10
                long r33 = r33 | r35
                long r35 = r5 | r12
                long r35 = r35 ^ r10
                long r33 = r33 | r35
                long r33 = r33 * r14
                long r33 = r33 + r3
                long r3 = r23 | r12
                long r3 = r3 ^ r10
                long r7 = r18 | r7
                long r5 = r5 | r7
                long r5 = r5 ^ r10
                long r3 = r3 | r5
                long r14 = r14 * r3
                long r14 = r14 + r33
                r1 = 754(0x2f2, float:1.057E-42)
                long r3 = (long) r1
                long r5 = r21 | r18
                long r3 = r3 * r5
                long r3 = r3 + r14
                r1 = -1292542028(0xffffffffb2f55fb4, float:-2.8565275E-8)
                long r5 = (long) r1
                long r3 = r3 + r5
                long r5 = r3 >> r27
                int r1 = (int) r5
                java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
                long r5 = r5.maxMemory()
                int r6 = (int) r5
                r5 = 1963713025(0x750be201, float:1.7732255E32)
                r5 = r5 | r6
                int r5 = ~r5
                r7 = -526486615(0xffffffffe09e73a9, float:-9.134124E19)
                r5 = r5 | r7
                int r5 = r5 * 672
                r8 = 1425826058(0x54fc610a, float:8.6716784E12)
                int r5 = r5 + r8
                int r8 = ~r6
                r14 = -1963713026(0xffffffff8af41dfe, float:-2.3507627E-32)
                r14 = r14 | r8
                int r14 = ~r14
                r6 = r6 | r7
                int r6 = ~r6
                r6 = r6 | r14
                int r6 = r6 * -672
                int r6 = r6 + r5
                r5 = 526486614(0x1f618c56, float:4.7761686E-20)
                r5 = r5 | r8
                int r5 = ~r5
                r7 = -2137779800(0xffffffff809411a8, float:-1.3597987E-38)
                r5 = r5 | r7
                int r5 = r5 * 672
                int r5 = r5 + r6
                r1 = r1 & r5
                int r4 = (int) r3
                r3 = -2121982604(0xffffffff81851d74, float:-4.8898747E-38)
                r3 = r3 | r2
                int r3 = ~r3
                r5 = 710591114(0x2a5ac28a, float:1.9429784E-13)
                r3 = r3 | r5
                int r3 = r3 * 104
                r5 = 2005432269(0x778877cd, float:5.5357986E33)
                int r3 = r3 + r5
                r5 = 2147149771(0x7ffae7cb, float:NaN)
                r5 = r5 | r9
                int r5 = ~r5
                int r5 = r5 * -104
                int r5 = r5 + r3
                r3 = 735758282(0x2bdac7ca, float:1.5545284E-12)
                r3 = r3 | r2
                int r3 = r3 * 104
                int r3 = r3 + r5
                r3 = r3 & r4
                r1 = r1 | r3
                if (r1 == 0) goto L_0x072f
                r1 = 5
                java.lang.Object[] r3 = new java.lang.Object[r1]
                r1 = 1
                int[] r4 = new int[r1]
                r5 = 0
                r3[r5] = r4
                int[] r6 = new int[r1]
                r3[r1] = r6
                int[] r7 = new int[r1]
                r1 = 2
                r3[r1] = r7
                r1 = r2 ^ 80
                int[] r4 = (int[]) r4
                r4[r5] = r2
                int[] r6 = (int[]) r6
                r6[r5] = r1
                r1 = 0
                r3[r31] = r1
                r3[r30] = r1
                int r1 = android.os.Process.myTid()
                r4 = -948994834(0xffffffffc76f7cee, float:-61308.93)
                r4 = r4 | r1
                int r4 = ~r4
                r5 = 6294596(0x600c44, float:8.820608E-39)
                r4 = r4 | r5
                int r4 = r4 * 449
                r6 = -1163933620(0xffffffffba9fc84c, float:-0.001219043)
                int r4 = r4 + r6
                int r1 = ~r1
                r6 = -948994834(0xffffffffc76f7cee, float:-61308.93)
                r1 = r1 | r6
                int r1 = ~r1
                r1 = r1 | r5
                r5 = 449(0x1c1, float:6.29E-43)
                r6 = -16
                int r1 = android.support.v4.media.session.h.z(r1, r5, r4, r6)
                int r1 = -r1
                int r1 = -r1
                int r1 = ~r1
                r5 = r54
                int r1 = r5 - r1
                r4 = 1
                int r1 = r1 - r4
                int r4 = r1 << 13
                int r6 = ~r4
                r6 = r6 & r1
                int r1 = ~r1
                r1 = r1 & r4
                r1 = r1 | r6
                int r4 = r1 >>> 17
                r6 = r1 & r4
                int r6 = ~r6
                r1 = r1 | r4
                r1 = r1 & r6
                r4 = 5
                int r6 = r1 << 5
                r1 = r1 ^ r6
                r6 = 2
                r7 = r3[r6]
                int[] r7 = (int[]) r7
                r8 = 0
                r7[r8] = r1
                r1 = 1
                r4 = 0
                goto L_0x0798
            L_0x072f:
                r5 = r54
                r4 = 5
                r6 = 2
                r8 = 0
                java.lang.Object[] r3 = new java.lang.Object[r4]
                r1 = 1
                int[] r4 = new int[r1]
                r3[r8] = r4
                int[] r7 = new int[r1]
                r3[r1] = r7
                int[] r14 = new int[r1]
                r3[r6] = r14
                int[] r4 = (int[]) r4
                r4[r8] = r2
                int[] r7 = (int[]) r7
                r7[r8] = r2
                r1 = 0
                r3[r31] = r1
                r3[r30] = r1
                int r1 = android.support.v4.media.session.h.h()
                int r4 = ~r1
                r6 = -352047367(0xffffffffeb042ef9, float:-1.5980003E26)
                r7 = r6 | r4
                int r7 = ~r7
                r8 = -738516640(0xffffffffd3fb2160, float:-2.15719346E12)
                r14 = r8 | r1
                int r14 = ~r14
                r7 = r7 | r14
                r14 = 738516639(0x2c04de9f, float:1.8881908E-12)
                r15 = r4 | r14
                int r15 = ~r15
                r7 = r7 | r15
                int r7 = r7 * 959
                r15 = 1106603242(0x41f56cea, float:30.67818)
                int r7 = r7 + r15
                r4 = r4 | r8
                int r4 = ~r4
                r6 = r6 | r1
                int r6 = ~r6
                r4 = r4 | r6
                r1 = r1 | r14
                int r1 = ~r1
                r1 = r1 | r4
                r4 = 959(0x3bf, float:1.344E-42)
                int r1 = android.support.v4.media.session.h.k(r1, r4, r7, r5)
                int r4 = r1 << 13
                r1 = r1 ^ r4
                int r4 = r1 >>> 17
                int r6 = ~r4
                r6 = r6 & r1
                int r1 = ~r1
                r1 = r1 & r4
                r1 = r1 | r6
                r4 = 5
                int r6 = r1 << 5
                int r4 = ~r6
                r4 = r4 & r1
                int r1 = ~r1
                r1 = r1 & r6
                r1 = r1 | r4
                r4 = 2
                r6 = r3[r4]
                int[] r6 = (int[]) r6
                r4 = 0
                r6[r4] = r1
                r1 = 1
            L_0x0798:
                r6 = r3[r1]
                int[] r6 = (int[]) r6
                r1 = r6[r4]
                if (r1 == r2) goto L_0x07a1
                return r3
            L_0x07a1:
                int r1 = android.view.View.resolveSize(r4, r4)
                byte r1 = (byte) r1
                int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()
                r4 = 16
                int r3 = r3 >> r4
                int r3 = -r3
                r4 = 300619301(0x11eb1625, float:3.709011E-28)
                r6 = r3 & r4
                r3 = r3 | r4
                int r21 = r6 + r3
                int r3 = android.os.Process.myTid()
                int r3 = r3 >> 22
                short r3 = (short) r3
                r4 = 0
                int r6 = android.os.Process.getThreadPriority(r4)
                r4 = 20
                r7 = r6 & 20
                r4 = r4 | r6
                int r7 = r7 + r4
                r4 = 6
                int r4 = r7 >> 6
                int r4 = -r4
                r6 = r4 & -104(0xffffffffffffff98, float:NaN)
                r4 = r4 | -104(0xffffffffffffff98, float:NaN)
                int r23 = r6 + r4
                int r4 = android.view.ViewConfiguration.getFadingEdgeLength()
                r6 = 16
                int r4 = r4 >> r6
                int r4 = -r4
                int r4 = -r4
                int r4 = ~r4
                r6 = 1404425979(0x53b5d6fb, float:1.56199171E12)
                int r24 = r6 - r4
                r4 = 1
                java.lang.Object[] r6 = new java.lang.Object[r4]
                r20 = r1
                r22 = r3
                r25 = r6
                g(r20, r21, r22, r23, r24, r25)
                r1 = 0
                r3 = r6[r1]
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x0198 }
                r6[r1] = r3     // Catch:{ all -> 0x0198 }
                r3 = 649460466(0x26b5faf2, float:1.2627417E-15)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0198 }
                if (r3 != 0) goto L_0x0841
                int r3 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0198 }
                int r3 = r3 >> 8
                int r20 = r3 + 23
                int r3 = android.graphics.Color.red(r1)     // Catch:{ all -> 0x0198 }
                int r3 = 24219 - r3
                char r3 = (char) r3     // Catch:{ all -> 0x0198 }
                r4 = 0
                float r7 = android.graphics.PointF.length(r4, r4)     // Catch:{ all -> 0x0198 }
                int r4 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
                int r4 = 2019 - r4
                byte r7 = (byte) r1     // Catch:{ all -> 0x0198 }
                r8 = 2
                int r14 = r7 + 2
                byte r14 = (byte) r14     // Catch:{ all -> 0x0198 }
                int r15 = r14 + -2
                byte r8 = (byte) r15     // Catch:{ all -> 0x0198 }
                r15 = 1
                java.lang.Object[] r1 = new java.lang.Object[r15]     // Catch:{ all -> 0x0198 }
                h(r7, r14, r8, r1)     // Catch:{ all -> 0x0198 }
                r7 = 0
                r1 = r1[r7]     // Catch:{ all -> 0x0198 }
                r25 = r1
                java.lang.String r25 = (java.lang.String) r25     // Catch:{ all -> 0x0198 }
                java.lang.Class[] r1 = new java.lang.Class[r15]     // Catch:{ all -> 0x0198 }
                java.lang.Class<java.lang.String> r8 = java.lang.String.class
                r1[r7] = r8     // Catch:{ all -> 0x0198 }
                r23 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                r24 = 0
                r21 = r3
                r22 = r4
                r26 = r1
                java.lang.Object r3 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x0198 }
            L_0x0841:
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0198 }
                r1 = 0
                java.lang.Object r3 = r3.invoke(r1, r6)     // Catch:{ all -> 0x0198 }
                java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0198 }
                long r3 = r3.longValue()     // Catch:{ all -> 0x0198 }
                r1 = 395993147(0x179a603b, float:9.976309E-25)
                long r6 = (long) r1
                r1 = 46
                long r14 = (long) r1
                long r20 = r14 * r6
                long r14 = r14 * r3
                long r14 = r14 + r20
                r1 = -90
                long r1 = (long) r1
                long r20 = r3 ^ r10
                long r22 = r20 | r18
                long r22 = r22 ^ r10
                long r22 = r6 | r22
                long r1 = r1 * r22
                long r1 = r1 + r14
                r8 = -45
                long r14 = (long) r8
                long r22 = r20 | r12
                long r22 = r22 ^ r10
                long r3 = r3 | r6
                long r3 = r3 ^ r10
                long r3 = r22 | r3
                long r14 = r14 * r3
                long r14 = r14 + r1
                r1 = 45
                long r1 = (long) r1
                long r3 = r6 ^ r10
                long r3 = r3 | r12
                long r3 = r3 ^ r10
                long r3 = r20 | r3
                long r6 = r18 | r6
                long r6 = r6 ^ r10
                long r3 = r3 | r6
                long r1 = r1 * r3
                long r1 = r1 + r14
                r3 = -1262494127(0xffffffffb4bfde51, float:-3.573828E-7)
                long r3 = (long) r3
                long r1 = r1 + r3
                long r3 = r1 >> r27
                int r4 = (int) r3
                r3 = -1189045210(0xffffffffb9209c26, float:-1.5316959E-4)
                r6 = r3 | r9
                int r6 = ~r6
                r7 = -248181202(0xfffffffff1350e2e, float:-8.965429E29)
                r8 = r52
                r10 = r7 | r8
                int r10 = ~r10
                r6 = r6 | r10
                int r6 = r6 * -370
                r10 = 635053406(0x25da255e, float:3.7842293E-16)
                int r6 = r6 + r10
                r7 = r7 | r9
                int r7 = ~r7
                r3 = r3 | r8
                int r3 = ~r3
                r3 = r3 | r7
                r7 = -1323299802(0xffffffffb1200c26, float:-2.328997E-9)
                r3 = r3 | r7
                r7 = -370(0xfffffffffffffe8e, float:NaN)
                r10 = 5345004(0x518eec, float:7.489946E-39)
                int r3 = android.support.v4.media.session.h.k(r3, r7, r6, r10)
                r3 = r3 & r4
                int r2 = (int) r1
                r1 = 1721410612(0x669aa434, float:3.6513673E23)
                int r1 = android.support.v4.media.session.h.i(r1)
                int r1 = ~r1
                r4 = 1566717738(0x5d62372a, float:1.01878397E18)
                r1 = r1 | r4
                int r1 = ~r1
                r4 = 285213696(0x11000400, float:1.0098652E-28)
                r4 = r4 | r1
                int r4 = r4 * -374
                r6 = -387661063(0xffffffffe8e4c2f9, float:-8.6423694E24)
                int r4 = r4 + r6
                r6 = 1281504042(0x4c62332a, float:5.9296936E7)
                r1 = r1 | r6
                int r1 = r1 * 374
                int r1 = r1 + r4
                r1 = r1 & r2
                r2 = r3 ^ r1
                r1 = r1 & r3
                r1 = r1 | r2
                if (r1 == 0) goto L_0x09c2
                r1 = 5
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r1 = 1
                int[] r3 = new int[r1]
                r4 = 0
                r2[r4] = r3
                int[] r4 = new int[r1]
                r2[r1] = r4
                int[] r6 = new int[r1]
                r1 = 2
                r2[r1] = r6
                r1 = r8 & 90
                int r1 = ~r1
                r6 = r8 | 90
                r1 = r1 & r6
                int[] r3 = (int[]) r3
                r6 = 0
                r3[r6] = r8
                int[] r4 = (int[]) r4
                r4[r6] = r1
                r1 = 0
                r2[r31] = r1
                r2[r30] = r1
                int r1 = android.os.Process.myTid()
                r3 = -692427724(0xffffffffd6ba6434, float:-1.02469766E14)
                r4 = r3 | r1
                int r4 = ~r4
                r6 = 16847818(0x10113ca, float:2.3707756E-38)
                r4 = r4 | r6
                r6 = -398136283(0xffffffffe844ec25, float:-3.7197597E24)
                r6 = r6 | r1
                int r6 = ~r6
                r4 = r4 | r6
                int r4 = r4 * -880
                r6 = -1285785899(0xffffffffb35c76d5, float:-5.133082E-8)
                int r4 = r4 + r6
                int r6 = ~r1
                r3 = r3 | r6
                int r3 = ~r3
                r6 = 398136282(0x17bb13da, float:1.2089603E-24)
                r3 = r3 | r6
                r6 = 692427723(0x29459bcb, float:4.3877916E-14)
                r1 = r1 | r6
                int r1 = ~r1
                r3 = r3 | r1
                int r3 = r3 * -880
                int r3 = r3 + r4
                int r1 = r1 * 880
                int r1 = r1 + r3
                int r3 = r1 * -613
                int r3 = -r3
                int r3 = -r3
                r4 = 9840(0x2670, float:1.3789E-41)
                r6 = r4 ^ r3
                r3 = r3 & r4
                r4 = 1
                int r3 = r3 << r4
                int r6 = r6 + r3
                r3 = -17
                r4 = r3 ^ r1
                r7 = r3 & r1
                r3 = r4 | r7
                int r4 = ~r3
                r4 = r4 | r8
                int r7 = ~r1
                r10 = 16
                r11 = r7 ^ 16
                r12 = r7 & 16
                r10 = r11 | r12
                int r10 = ~r10
                r11 = r4 ^ r10
                r4 = r4 & r10
                r4 = r4 | r11
                int r4 = r4 * 614
                int r4 = ~r4
                int r6 = r6 - r4
                r4 = 1
                int r6 = r6 - r4
                r4 = -17
                r10 = r4 ^ r9
                r11 = r4 & r9
                r4 = r10 | r11
                int r4 = ~r4
                int r3 = ~r3
                r10 = r4 ^ r3
                r3 = r3 & r4
                r3 = r3 | r10
                r4 = r9 ^ r1
                r10 = r9 & r1
                r4 = r4 | r10
                int r4 = ~r4
                r10 = r3 ^ r4
                r3 = r3 & r4
                r3 = r3 | r10
                int r3 = r3 * -1228
                int r3 = -r3
                int r3 = -r3
                r4 = r6 ^ r3
                r3 = r3 & r6
                r6 = 1
                int r3 = r3 << r6
                int r4 = r4 + r3
                r3 = -17
                r6 = r3 ^ r7
                r3 = r3 & r7
                r3 = r3 | r6
                r3 = r3 | r9
                int r3 = ~r3
                int r6 = ~r8
                r7 = 16
                r8 = r6 ^ 16
                r6 = r6 & r7
                r6 = r6 | r8
                r7 = r6 ^ r1
                r1 = r1 & r6
                r1 = r1 | r7
                int r1 = ~r1
                r6 = r3 ^ r1
                r1 = r1 & r3
                r1 = r1 | r6
                int r1 = r1 * 614
                int r1 = -r1
                int r1 = -r1
                r3 = r4 | r1
                r6 = 1
                int r3 = r3 << r6
                r1 = r1 ^ r4
                int r3 = r3 - r1
                r1 = r5 | r3
                int r1 = r1 << r6
                r3 = r3 ^ r5
                int r1 = r1 - r3
                int r3 = r1 << 13
                r4 = r1 & r3
                int r4 = ~r4
                r1 = r1 | r3
                r1 = r1 & r4
                int r3 = r1 >>> 17
                r4 = r1 & r3
                int r4 = ~r4
                r1 = r1 | r3
                r1 = r1 & r4
                r3 = 5
                int r3 = r1 << 5
                int r4 = ~r3
                r4 = r4 & r1
                int r1 = ~r1
                r1 = r1 & r3
                r1 = r1 | r4
                r4 = 2
                r3 = r2[r4]
                int[] r3 = (int[]) r3
                r6 = 0
                r3[r6] = r1
                return r2
            L_0x09c2:
                r3 = 5
                r4 = 2
                r6 = 0
                java.lang.Object[] r1 = new java.lang.Object[r3]
                r2 = 1
                int[] r3 = new int[r2]
                r1[r6] = r3
                int[] r7 = new int[r2]
                r1[r2] = r7
                int[] r2 = new int[r2]
                r1[r4] = r2
                int[] r3 = (int[]) r3
                r3[r6] = r8
                int[] r7 = (int[]) r7
                r7[r6] = r8
                r3 = 0
                r1[r31] = r3
                r1[r30] = r3
                r3 = 912748751(0x366770cf, float:3.4487346E-6)
                r4 = r9 | r3
                int r4 = ~r4
                r6 = -1056931552(0xffffffffc1008120, float:-8.031525)
                r4 = r4 | r6
                int r4 = r4 * -160
                r6 = -525671867(0xffffffffe0aae245, float:-9.850784E19)
                int r4 = r4 + r6
                r6 = -177815255(0xfffffffff566c129, float:-2.9251612E32)
                r6 = r6 | r9
                int r6 = ~r6
                r3 = r3 | r6
                r6 = 160(0xa0, float:2.24E-43)
                int r3 = android.support.v4.media.session.h.k(r3, r6, r4, r5)
                int r4 = r3 << 13
                r3 = r3 ^ r4
                int r4 = r3 >>> 17
                int r5 = ~r4
                r5 = r5 & r3
                int r3 = ~r3
                r3 = r3 & r4
                r3 = r3 | r5
                r4 = 5
                int r4 = r3 << 5
                r3 = r3 ^ r4
                int[] r2 = (int[]) r2
                r4 = 0
                r2[r4] = r3
                return r1
            L_0x0a11:
                r8 = r2
                r5 = r3
                int r2 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x2abe }
                r3 = 16
                int r2 = r2 >> r3
                byte r2 = (byte) r2     // Catch:{ all -> 0x2abe }
                int r6 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x2abe }
                int r6 = r6 >> r3
                r3 = 300619351(0x11eb1657, float:3.709023E-28)
                int r34 = r6 + r3
                r3 = 0
                int r6 = android.graphics.Color.blue(r3)     // Catch:{ all -> 0x2abe }
                short r6 = (short) r6     // Catch:{ all -> 0x2abe }
                int r9 = android.view.KeyEvent.normalizeMetaState(r3)     // Catch:{ all -> 0x2abe }
                r3 = r9 ^ -104(0xffffffffffffff98, float:NaN)
                r9 = r9 & -104(0xffffffffffffff98, float:NaN)
                r10 = 1
                int r9 = r9 << r10
                int r36 = r3 + r9
                r3 = 48
                char r9 = android.text.AndroidCharacter.getMirror(r3)     // Catch:{ all -> 0x2abe }
                int r3 = ~r9     // Catch:{ all -> 0x2abe }
                r9 = 1404425973(0x53b5d6f5, float:1.56199092E12)
                int r37 = r9 - r3
                java.lang.Object[] r3 = new java.lang.Object[r10]     // Catch:{ all -> 0x2abe }
                r33 = r2
                r35 = r6
                r38 = r3
                g(r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x2abe }
                r2 = 0
                r3 = r3[r2]     // Catch:{ all -> 0x2abe }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x2abe }
                java.lang.Class r2 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x2abe }
                int r3 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x2abe }
                r6 = 16
                int r3 = r3 >> r6
                byte r3 = (byte) r3     // Catch:{ all -> 0x2abe }
                java.lang.String r6 = ""
                int r6 = android.view.KeyEvent.keyCodeFromString(r6)     // Catch:{ all -> 0x2abe }
                int r6 = -r6
                r9 = 300619357(0x11eb165d, float:3.7090245E-28)
                r10 = r6 ^ r9
                r6 = r6 & r9
                r9 = 1
                int r6 = r6 << r9
                int r34 = r10 + r6
                int r6 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x2abe }
                r9 = 16
                int r6 = r6 >> r9
                short r6 = (short) r6     // Catch:{ all -> 0x2abe }
                int r10 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x2abe }
                int r10 = r10 >> r9
                int r9 = com.facetec.sdk.ps.e()     // Catch:{ all -> 0x2abe }
                int r12 = r10 * 302
                r13 = -62712(0xffffffffffff0b08, float:NaN)
                r14 = r12 & r13
                r12 = r12 | r13
                int r14 = r14 + r12
                int r12 = ~r10     // Catch:{ all -> 0x2abe }
                int r13 = ~r9     // Catch:{ all -> 0x2abe }
                r33 = r12 ^ r13
                r35 = r12 & r13
                r15 = r33 | r35
                int r15 = ~r15     // Catch:{ all -> 0x2abe }
                r33 = r15 ^ -104(0xffffffffffffff98, float:NaN)
                r15 = r15 & -104(0xffffffffffffff98, float:NaN)
                r15 = r33 | r15
                int r15 = r15 * -602
                int r15 = -r15
                int r15 = -r15
                r33 = r14 ^ r15
                r14 = r14 & r15
                r15 = 1
                int r14 = r14 << r15
                int r33 = r33 + r14
                r14 = 103(0x67, float:1.44E-43)
                r15 = r12 | 103(0x67, float:1.44E-43)
                int r14 = ~r15     // Catch:{ all -> 0x2abe }
                r15 = r12 ^ r9
                r12 = r12 & r9
                r12 = r12 | r15
                int r12 = ~r12     // Catch:{ all -> 0x2abe }
                r15 = r14 ^ r12
                r12 = r12 & r14
                r12 = r12 | r15
                int r9 = ~r9     // Catch:{ all -> 0x2abe }
                r9 = r9 | r10
                r10 = r9 ^ -104(0xffffffffffffff98, float:NaN)
                r9 = r9 & -104(0xffffffffffffff98, float:NaN)
                r9 = r9 | r10
                int r9 = ~r9     // Catch:{ all -> 0x2abe }
                r10 = r12 ^ r9
                r9 = r9 & r12
                r9 = r9 | r10
                int r9 = r9 * -301
                int r9 = r9 + r33
                r10 = r13 | -104(0xffffffffffffff98, float:NaN)
                int r10 = ~r10     // Catch:{ all -> 0x2abe }
                int r10 = r10 * 301
                int r10 = -r10
                int r10 = -r10
                r12 = r9 | r10
                r13 = 1
                int r12 = r12 << r13
                r9 = r9 ^ r10
                int r36 = r12 - r9
                r9 = 0
                int r10 = android.view.View.resolveSize(r9, r9)     // Catch:{ all -> 0x2abe }
                int r9 = com.facetec.sdk.C0489m.d()     // Catch:{ all -> 0x2abe }
                int r12 = r10 * -963
                int r12 = r12 + -964
                r13 = -1938532111(0xffffffff8c7458f1, float:-1.8823841E-31)
                r14 = r12 ^ r13
                r12 = r12 & r13
                r13 = 1
                int r12 = r12 << r13
                int r14 = r14 + r12
                int r12 = ~r10     // Catch:{ all -> 0x2abe }
                r13 = -1404426046(0xffffffffac4a28c2, float:-2.8728552E-12)
                r15 = r13 ^ r9
                r13 = r13 & r9
                r13 = r13 | r15
                int r13 = ~r13     // Catch:{ all -> 0x2abe }
                r15 = r12 ^ r13
                r12 = r12 & r13
                r12 = r12 | r15
                int r12 = r12 * -964
                int r12 = r12 + r14
                int r9 = ~r9     // Catch:{ all -> 0x2abe }
                r13 = -1404426046(0xffffffffac4a28c2, float:-2.8728552E-12)
                r14 = r13 ^ r9
                r9 = r9 & r13
                r9 = r9 | r14
                int r9 = ~r9     // Catch:{ all -> 0x2abe }
                r14 = r13 ^ r10
                r10 = r10 & r13
                r10 = r10 | r14
                int r10 = ~r10     // Catch:{ all -> 0x2abe }
                r13 = r9 ^ r10
                r9 = r9 & r10
                r9 = r9 | r13
                int r9 = r9 * -964
                r10 = r12 & r9
                r9 = r9 | r12
                int r37 = r10 + r9
                r9 = 1
                java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x2abe }
                r33 = r3
                r35 = r6
                r38 = r10
                g(r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x2abe }
                r3 = 0
                r6 = r10[r3]     // Catch:{ all -> 0x2abe }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x2abe }
                r3 = 0
                java.lang.reflect.Method r2 = r2.getMethod(r6, r3)     // Catch:{ all -> 0x2abe }
                java.lang.Object r2 = r2.invoke(r1, r3)     // Catch:{ all -> 0x2abe }
                java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x2abe }
                int r3 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x2abe }
                r6 = 16
                int r3 = r3 >> r6
                byte r3 = (byte) r3     // Catch:{ all -> 0x2abe }
                long r9 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x2abe }
                r6 = 300619352(0x11eb1658, float:3.7090233E-28)
                int r12 = (r9 > r23 ? 1 : (r9 == r23 ? 0 : -1))
                int r9 = -r12
                r10 = r9 ^ r6
                r6 = r6 & r9
                r9 = 1
                int r6 = r6 << r9
                int r34 = r10 + r6
                java.lang.String r6 = ""
                java.lang.String r9 = ""
                int r6 = android.text.TextUtils.indexOf(r6, r9)     // Catch:{ all -> 0x2abe }
                short r6 = (short) r6     // Catch:{ all -> 0x2abe }
                java.lang.String r9 = ""
                int r9 = android.os.Process.getGidForName(r9)     // Catch:{ all -> 0x2abe }
                int r9 = -r9
                r10 = r9 ^ -105(0xffffffffffffff97, float:NaN)
                r9 = r9 & -105(0xffffffffffffff97, float:NaN)
                r12 = 1
                int r9 = r9 << r12
                int r36 = r10 + r9
                java.lang.String r9 = ""
                r10 = 0
                r13 = 48
                int r9 = android.text.TextUtils.lastIndexOf(r9, r13, r10)     // Catch:{ all -> 0x2abe }
                int r9 = -r9
                int r9 = -r9
                r10 = 1404426023(0x53b5d727, float:1.56199748E12)
                r13 = r9 | r10
                int r13 = r13 << r12
                r9 = r9 ^ r10
                int r37 = r13 - r9
                java.lang.Object[] r9 = new java.lang.Object[r12]     // Catch:{ all -> 0x2abe }
                r33 = r3
                r35 = r6
                r38 = r9
                g(r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x2abe }
                r3 = 0
                r6 = r9[r3]     // Catch:{ all -> 0x2abe }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x2abe }
                java.lang.Class r3 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x2abe }
                int r6 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x2abe }
                r9 = 16
                int r6 = r6 >> r9
                int r6 = -r6
                int r9 = com.facetec.sdk.fh.AnonymousClass5.c()     // Catch:{ all -> 0x2abe }
                int r10 = r6 * 450
                r12 = r10 & -7616(0xffffffffffffe240, float:NaN)
                r10 = r10 | -7616(0xffffffffffffe240, float:NaN)
                int r12 = r12 + r10
                int r10 = ~r6     // Catch:{ all -> 0x2abe }
                r13 = r10 ^ 17
                r10 = r10 & 17
                r10 = r10 | r13
                int r10 = ~r10     // Catch:{ all -> 0x2abe }
                r13 = -18
                r14 = r13 ^ r6
                r13 = r13 & r6
                r13 = r13 | r14
                r14 = r13 ^ r9
                r13 = r13 & r9
                r13 = r13 | r14
                int r13 = ~r13     // Catch:{ all -> 0x2abe }
                r14 = r10 ^ r13
                r10 = r10 & r13
                r10 = r10 | r14
                int r10 = r10 * 449
                r13 = r12 & r10
                r10 = r10 | r12
                int r13 = r13 + r10
                int r10 = ~r6     // Catch:{ all -> 0x2abe }
                r12 = r10 ^ 17
                r10 = r10 & 17
                r10 = r10 | r12
                int r12 = ~r10     // Catch:{ all -> 0x2abe }
                int r12 = r12 * -1347
                r14 = r13 ^ r12
                r12 = r12 & r13
                r13 = 1
                int r12 = r12 << r13
                int r14 = r14 + r12
                int r10 = ~r10     // Catch:{ all -> 0x2abe }
                int r9 = ~r9     // Catch:{ all -> 0x2abe }
                r12 = -18
                r13 = r12 ^ r9
                r9 = r9 & r12
                r9 = r9 | r13
                r12 = r9 ^ r6
                r6 = r6 & r9
                r6 = r6 | r12
                int r6 = ~r6     // Catch:{ all -> 0x2abe }
                r9 = r10 ^ r6
                r6 = r6 & r10
                r6 = r6 | r9
                int r6 = r6 * 449
                r9 = r14 & r6
                r6 = r6 | r14
                int r33 = r9 + r6
                int r6 = android.os.Process.myTid()     // Catch:{ all -> 0x2abe }
                int r6 = r6 >> 22
                int r6 = -r6
                int r6 = ~r6     // Catch:{ all -> 0x2abe }
                int r35 = 17 - r6
                long r9 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x2abe }
                int r6 = (r9 > r23 ? 1 : (r9 == r23 ? 0 : -1))
                int r6 = -r6
                int r6 = -r6
                r9 = r6 | 168(0xa8, float:2.35E-43)
                r10 = 1
                int r9 = r9 << r10
                r6 = r6 ^ 168(0xa8, float:2.35E-43)
                int r36 = r9 - r6
                java.lang.String r37 = "￾\rￚ\t\t\u0005\u0002￼￺\r\u0002\b\u0007￢\u0007￿\b\u0000"
                java.lang.Object[] r6 = new java.lang.Object[r10]     // Catch:{ all -> 0x2abe }
                r34 = 0
                r38 = r6
                f(r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x2abe }
                r9 = 0
                r6 = r6[r9]     // Catch:{ all -> 0x2abe }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x2abe }
                r9 = 0
                java.lang.reflect.Method r3 = r3.getMethod(r6, r9)     // Catch:{ all -> 0x2abe }
                java.lang.Object r3 = r3.invoke(r1, r9)     // Catch:{ all -> 0x2abe }
                java.lang.Object r6 = android.support.v4.media.session.h.l(r3, r4, r7)
                java.lang.String r6 = (java.lang.String) r6
                int r2 = r6.indexOf(r2)
                if (r2 <= 0) goto L_0x1a49
                java.lang.Object r6 = android.support.v4.media.session.h.l(r3, r4, r7)
                java.lang.String r6 = (java.lang.String) r6
                int r9 = r6.length()
                r10 = 16
                if (r9 < r10) goto L_0x0dca
                r9 = 0
            L_0x0c28:
                int r10 = r6.length()
                r12 = -16
                r13 = r10 | -16
                r14 = 1
                int r13 = r13 << r14
                r10 = r10 ^ r12
                int r13 = r13 - r10
                if (r9 > r13) goto L_0x0dca
                int r10 = r9 + 16
                java.lang.String r10 = r6.substring(r9, r10)
                r12 = 2
                java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0198 }
                r12 = 931995(0xe389b, float:1.306003E-39)
                java.lang.Integer r12 = java.lang.Integer.valueOf(r12)     // Catch:{ all -> 0x0198 }
                r14 = 1
                r13[r14] = r12     // Catch:{ all -> 0x0198 }
                r12 = 0
                r13[r12] = r10     // Catch:{ all -> 0x0198 }
                r10 = 507135941(0x1e3a47c5, float:9.8616E-21)
                java.lang.Object r10 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x0198 }
                if (r10 != 0) goto L_0x0c9b
                int r10 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0198 }
                r14 = 16
                int r10 = r10 >> r14
                int r33 = 24 - r10
                int r10 = android.view.View.combineMeasuredStates(r12, r12)     // Catch:{ all -> 0x0198 }
                char r10 = (char) r10     // Catch:{ all -> 0x0198 }
                long r34 = android.widget.ExpandableListView.getPackedPositionForChild(r12, r12)     // Catch:{ all -> 0x0198 }
                int r14 = (r34 > r23 ? 1 : (r34 == r23 ? 0 : -1))
                int r14 = r14 + 690
                byte r15 = (byte) r12     // Catch:{ all -> 0x0198 }
                byte r12 = (byte) r15     // Catch:{ all -> 0x0198 }
                r41 = r6
                byte r6 = (byte) r12     // Catch:{ all -> 0x0198 }
                r42 = r11
                r1 = 1
                java.lang.Object[] r11 = new java.lang.Object[r1]     // Catch:{ all -> 0x0198 }
                h(r15, r12, r6, r11)     // Catch:{ all -> 0x0198 }
                r1 = 0
                r6 = r11[r1]     // Catch:{ all -> 0x0198 }
                r38 = r6
                java.lang.String r38 = (java.lang.String) r38     // Catch:{ all -> 0x0198 }
                r6 = 2
                java.lang.Class[] r11 = new java.lang.Class[r6]     // Catch:{ all -> 0x0198 }
                java.lang.Class<java.lang.String> r6 = java.lang.String.class
                r11[r1] = r6     // Catch:{ all -> 0x0198 }
                java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0198 }
                r6 = 1
                r11[r6] = r1     // Catch:{ all -> 0x0198 }
                r36 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                r37 = 0
                r34 = r10
                r35 = r14
                r39 = r11
                java.lang.Object r10 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)     // Catch:{ all -> 0x0198 }
                goto L_0x0c9f
            L_0x0c9b:
                r41 = r6
                r42 = r11
            L_0x0c9f:
                java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0198 }
                r1 = 0
                java.lang.Object r6 = r10.invoke(r1, r13)     // Catch:{ all -> 0x0198 }
                java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0198 }
                long r10 = r6.longValue()     // Catch:{ all -> 0x0198 }
                r1 = 1019321063(0x3cc19ae7, float:0.023633434)
                long r12 = (long) r1
                int r1 = android.support.v4.media.session.h.h()
                r6 = 960(0x3c0, float:1.345E-42)
                long r14 = (long) r6
                long r14 = r14 * r12
                r6 = -1917(0xfffffffffffff883, float:NaN)
                long r5 = (long) r6
                long r5 = r5 * r10
                long r5 = r5 + r14
                r14 = 959(0x3bf, float:1.344E-42)
                long r14 = (long) r14
                r33 = r2
                r35 = r3
                r34 = r4
                r2 = -1
                long r3 = (long) r2
                long r10 = r10 ^ r3
                long r1 = (long) r1
                long r36 = r1 ^ r3
                long r43 = r10 | r36
                long r43 = r43 ^ r3
                long r45 = r12 | r1
                long r45 = r45 ^ r3
                long r43 = r43 | r45
                long r43 = r43 * r14
                long r43 = r43 + r5
                r5 = -959(0xfffffffffffffc41, float:NaN)
                long r5 = (long) r5
                long r5 = r5 * r10
                long r5 = r5 + r43
                long r1 = r1 | r10
                long r1 = r1 ^ r3
                long r10 = r36 | r12
                long r3 = r3 ^ r10
                long r1 = r1 | r3
                long r14 = r14 * r1
                long r14 = r14 + r5
                r1 = 618326484(0x24dae9d4, float:9.493855E-17)
                long r1 = (long) r1
                long r14 = r14 + r1
                long r1 = r14 >> r27
                int r2 = (int) r1
                long r3 = android.os.Process.getElapsedCpuTime()
                int r1 = (int) r3
                r3 = -1212308883(0xffffffffb7bda26d, float:-2.2606191E-5)
                r1 = r1 | r3
                int r1 = ~r1
                r3 = 571539520(0x22110040, float:1.9651297E-18)
                r3 = r3 | r1
                int r3 = r3 * -196
                r4 = -763208650(0xffffffffd2825c36, float:-2.79946396E11)
                int r3 = r3 + r4
                r4 = -1783848403(0xffffffff95aca22d, float:-6.9726115E-26)
                r1 = r1 | r4
                int r1 = r1 * 196
                int r1 = r1 + r3
                r1 = r1 & r2
                int r2 = (int) r14
                int r3 = ~r8
                r4 = -2009707476(0xffffffff88364c2c, float:-5.4858172E-34)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = 572481065(0x221f5e29, float:2.1598366E-18)
                r6 = r5 | r4
                int r6 = r6 * 764
                r10 = -2128152339(0xffffffff8126f8ed, float:-3.066798E-38)
                int r6 = r6 + r10
                r3 = r3 | r5
                int r3 = ~r3
                r5 = -2011168764(0xffffffff88200004, float:-4.8148267E-34)
                r3 = r3 | r5
                int r3 = r3 * -1528
                int r3 = r3 + r6
                r5 = -1440148987(0xffffffffaa291205, float:-1.5016467E-13)
                r4 = r4 | r5
                int r4 = r4 * 764
                int r4 = r4 + r3
                r2 = r2 & r4
                r3 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r3
                r2 = -725904754(0xffffffffd4bb928e, float:-6.4449413E12)
                if (r1 != r2) goto L_0x0daa
                r1 = 5
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r1 = 1
                int[] r3 = new int[r1]
                r4 = 0
                r2[r4] = r3
                int[] r3 = new int[r1]
                r2[r1] = r3
                int[] r3 = new int[r1]
                r5 = 2
                r2[r5] = r3
                r3 = 20
                r5 = r8 ^ 20
                r3 = r34
                r6 = r35
                java.lang.Object r3 = android.support.v4.media.session.h.l(r6, r3, r7)
                java.lang.String r3 = (java.lang.String) r3
                r6 = r2[r4]
                int[] r6 = (int[]) r6
                r6[r4] = r8
                r6 = r2[r1]
                int[] r6 = (int[]) r6
                r6[r4] = r5
                r1 = 0
                r2[r31] = r1
                r2[r30] = r3
                r1 = 111028907(0x69e2aab, float:5.949569E-35)
                r3 = r8 | r1
                int r3 = ~r3
                r4 = 979535098(0x3a6284fa, float:8.641031E-4)
                r3 = r3 | r4
                int r3 = r3 * 56
                r5 = -795833683(0xffffffffd0908aad, float:-1.94000589E10)
                int r3 = r3 + r5
                int r5 = ~r8
                r4 = r4 | r5
                int r4 = ~r4
                r1 = r1 | r4
                int r1 = r1 * 56
                int r1 = r1 + r3
                r3 = -16
                int r1 = r1 - r3
                r4 = r54
                int r1 = r1 + r4
                int r3 = r1 << 13
                r1 = r1 ^ r3
                int r3 = r1 >>> 17
                int r5 = ~r3
                r5 = r5 & r1
                int r1 = ~r1
                r1 = r1 & r3
                r1 = r1 | r5
                r3 = 5
                int r5 = r1 << 5
                int r3 = ~r5
                r3 = r3 & r1
                int r1 = ~r1
                r1 = r1 & r5
                r1 = r1 | r3
                r3 = 2
                r5 = r2[r3]
                int[] r5 = (int[]) r5
                r3 = 0
                r5[r3] = r1
                r3 = r4
                r1 = 1
                r4 = r2
            L_0x0da7:
                r2 = 0
                goto L_0x1aaf
            L_0x0daa:
                r4 = r54
                r3 = r34
                r6 = r35
                r1 = r9 ^ 88
                r2 = r9 & 88
                r5 = 1
                int r2 = r2 << r5
                int r1 = r1 + r2
                r2 = r1 & -87
                r1 = r1 | -87
                int r9 = r2 + r1
                r1 = r51
                r5 = r4
                r2 = r33
                r11 = r42
                r4 = r3
                r3 = r6
                r6 = r41
                goto L_0x0c28
            L_0x0dca:
                r33 = r2
                r6 = r3
                r3 = r4
                r4 = r5
                r42 = r11
                java.lang.Object r1 = android.support.v4.media.session.h.l(r6, r3, r7)
                java.lang.String r1 = (java.lang.String) r1
                int r2 = r1.length()
                r5 = 6
                if (r2 < r5) goto L_0x0fba
                r2 = 0
            L_0x0ddf:
                int r9 = r1.length()
                int r9 = r9 - r5
                if (r2 > r9) goto L_0x0fba
                r5 = r2 ^ 6
                r9 = r2 & 6
                r10 = 1
                int r9 = r9 << r10
                int r5 = r5 + r9
                java.lang.String r5 = r1.substring(r2, r5)
                r9 = 2
                java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x0198 }
                r9 = 931995(0xe389b, float:1.306003E-39)
                java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0198 }
                r11[r10] = r9     // Catch:{ all -> 0x0198 }
                r9 = 0
                r11[r9] = r5     // Catch:{ all -> 0x0198 }
                r5 = 507135941(0x1e3a47c5, float:9.8616E-21)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0198 }
                if (r5 != 0) goto L_0x0e4d
                float r5 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x0198 }
                r9 = 0
                int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
                int r34 = 24 - r5
                java.lang.String r5 = ""
                int r5 = android.text.TextUtils.getTrimmedLength(r5)     // Catch:{ all -> 0x0198 }
                char r5 = (char) r5     // Catch:{ all -> 0x0198 }
                r9 = 0
                long r12 = android.widget.ExpandableListView.getPackedPositionForGroup(r9)     // Catch:{ all -> 0x0198 }
                int r10 = (r12 > r23 ? 1 : (r12 == r23 ? 0 : -1))
                int r10 = r10 + 689
                byte r12 = (byte) r9     // Catch:{ all -> 0x0198 }
                byte r13 = (byte) r12     // Catch:{ all -> 0x0198 }
                byte r14 = (byte) r13     // Catch:{ all -> 0x0198 }
                r15 = 1
                java.lang.Object[] r9 = new java.lang.Object[r15]     // Catch:{ all -> 0x0198 }
                h(r12, r13, r14, r9)     // Catch:{ all -> 0x0198 }
                r12 = 0
                r9 = r9[r12]     // Catch:{ all -> 0x0198 }
                r39 = r9
                java.lang.String r39 = (java.lang.String) r39     // Catch:{ all -> 0x0198 }
                r9 = 2
                java.lang.Class[] r13 = new java.lang.Class[r9]     // Catch:{ all -> 0x0198 }
                java.lang.Class<java.lang.String> r9 = java.lang.String.class
                r13[r12] = r9     // Catch:{ all -> 0x0198 }
                java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0198 }
                r12 = 1
                r13[r12] = r9     // Catch:{ all -> 0x0198 }
                r37 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                r38 = 0
                r35 = r5
                r36 = r10
                r40 = r13
                java.lang.Object r5 = com.facetec.sdk.jf.c(r34, r35, r36, r37, r38, r39, r40)     // Catch:{ all -> 0x0198 }
            L_0x0e4d:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x0198 }
                r9 = 0
                java.lang.Object r5 = r5.invoke(r9, r11)     // Catch:{ all -> 0x0198 }
                java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x0198 }
                long r9 = r5.longValue()     // Catch:{ all -> 0x0198 }
                r5 = 10189954(0x9b7c82, float:1.4279167E-38)
                long r11 = (long) r5
                r5 = -115(0xffffffffffffff8d, float:NaN)
                long r13 = (long) r5
                long r34 = r13 * r11
                long r13 = r13 * r9
                long r13 = r13 + r34
                r5 = -116(0xffffffffffffff8c, float:NaN)
                r34 = r1
                r35 = r2
                long r1 = (long) r5
                long r4 = (long) r8
                r37 = r6
                r36 = r7
                r15 = -1
                long r6 = (long) r15
                long r40 = r4 ^ r6
                long r40 = r40 | r11
                long r40 = r40 | r9
                long r40 = r40 ^ r6
                long r1 = r1 * r40
                long r1 = r1 + r13
                r13 = 116(0x74, float:1.63E-43)
                long r13 = (long) r13
                long r40 = r11 | r4
                long r40 = r40 * r13
                long r40 = r40 + r1
                long r1 = r11 ^ r6
                long r9 = r9 ^ r6
                long r1 = r1 | r9
                long r1 = r1 ^ r6
                long r4 = r4 | r9
                long r4 = r4 ^ r6
                long r1 = r1 | r4
                long r13 = r13 * r1
                long r13 = r13 + r40
                r1 = 1627457593(0x61010839, float:1.487639E20)
                long r1 = (long) r1
                long r13 = r13 + r1
                long r1 = r13 >> r27
                int r2 = (int) r1
                long r4 = android.os.SystemClock.uptimeMillis()
                int r1 = (int) r4
                r4 = -575557216(0xffffffffddb1b1a0, float:-1.60052389E18)
                r5 = r4 | r1
                int r5 = ~r5
                r6 = 2012783626(0x77f8a40a, float:1.0086068E34)
                r5 = r5 | r6
                int r5 = r5 * 191
                r6 = 985364819(0x3abb7953, float:0.0014303125)
                int r5 = r5 + r6
                int r1 = ~r1
                r1 = r1 | r4
                int r1 = ~r1
                r4 = 575144970(0x2248040a, float:2.7107193E-18)
                r1 = r1 | r4
                int r1 = r1 * 191
                int r1 = r1 + r5
                r1 = r1 & r2
                int r2 = (int) r13
                r4 = 117137822(0x6fb619e, float:9.455914E-35)
                r5 = r4 | r8
                int r5 = ~r5
                int r5 = r5 * 216
                r6 = -1170035395(0xffffffffba42ad3d, float:-7.426327E-4)
                int r5 = r5 + r6
                int r6 = ~r8
                r7 = 1593833438(0x5efff7de, float:9.2222274E18)
                r7 = r7 | r6
                int r7 = r7 * -216
                int r7 = r7 + r5
                r4 = r4 | r6
                int r4 = ~r4
                r5 = -1554364233(0xffffffffa35a48b7, float:-1.1833202E-17)
                r4 = r4 | r5
                int r4 = r4 * 216
                int r4 = r4 + r7
                r2 = r2 & r4
                r4 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r4
                r2 = -2096167706(0xffffffff830f04e6, float:-4.2029546E-37)
                if (r1 != r2) goto L_0x0fa7
                r1 = 5
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r1 = 1
                int[] r4 = new int[r1]
                r5 = 0
                r2[r5] = r4
                int[] r4 = new int[r1]
                r2[r1] = r4
                int[] r4 = new int[r1]
                r1 = 2
                r2[r1] = r4
                r1 = r8 & -21
                int r4 = ~r8
                r5 = 20
                r4 = r4 & r5
                r1 = r1 | r4
                r7 = r36
                r4 = r37
                java.lang.Object r3 = android.support.v4.media.session.h.l(r4, r3, r7)
                java.lang.String r3 = (java.lang.String) r3
                r4 = 0
                r5 = r2[r4]
                int[] r5 = (int[]) r5
                r5[r4] = r8
                r5 = 1
                r6 = r2[r5]
                int[] r6 = (int[]) r6
                r6[r4] = r1
                r1 = 0
                r2[r31] = r1
                r2[r30] = r3
                java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
                long r3 = r1.totalMemory()
                int r1 = (int) r3
                r3 = -16822731(0xfffffffffeff4e35, float:-1.6967961E38)
                r3 = r3 | r1
                int r3 = ~r3
                int r4 = ~r1
                r5 = -308477970(0xffffffffed9cffee, float:-6.0736327E27)
                r5 = r5 | r4
                int r5 = ~r5
                r3 = r3 | r5
                int r3 = r3 * 497
                r5 = 17095034(0x104d97a, float:2.4400603E-38)
                int r3 = r3 + r5
                r5 = -765263307(0xffffffffd2630235, float:-2.43748651E11)
                r4 = r4 | r5
                int r4 = ~r4
                r5 = 748440576(0x2c9c4c00, float:4.4422244E-12)
                r4 = r4 | r5
                r5 = -308477970(0xffffffffed9cffee, float:-6.0736327E27)
                r1 = r1 | r5
                int r1 = ~r1
                r1 = r1 | r4
                int r1 = r1 * 497
                int r1 = r1 + r3
                r3 = 16
                r4 = r1 | 16
                r5 = 1
                int r4 = r4 << r5
                r1 = r1 ^ r3
                int r4 = r4 - r1
                int r1 = com.facetec.sdk.fa.AnonymousClass20.e()
                int r3 = r4 * -559
                r6 = r54
                int r7 = r6 * 561
                int r7 = ~r7
                int r3 = r3 - r7
                int r3 = r3 - r5
                int r5 = ~r1
                r7 = r5 | r4
                int r7 = ~r7
                int r7 = r7 * -560
                r9 = r3 & r7
                r3 = r3 | r7
                int r9 = r9 + r3
                int r3 = ~r6
                r7 = r3 ^ r4
                r3 = r3 & r4
                r3 = r3 | r7
                r7 = r3 ^ r1
                r1 = r1 & r3
                r1 = r1 | r7
                int r1 = ~r1
                int r1 = r1 * -560
                int r1 = -r1
                int r1 = -r1
                int r1 = ~r1
                int r9 = r9 - r1
                r1 = 1
                int r9 = r9 - r1
                int r1 = ~r4
                r1 = r1 | r6
                int r1 = ~r1
                r3 = r5 ^ r6
                r4 = r5 & r6
                r3 = r3 | r4
                int r3 = ~r3
                r4 = r1 ^ r3
                r1 = r1 & r3
                r1 = r1 | r4
                int r1 = r1 * 560
                int r1 = -r1
                int r1 = -r1
                r3 = r9 | r1
                r4 = 1
                int r3 = r3 << r4
                r1 = r1 ^ r9
                int r3 = r3 - r1
                int r1 = r3 << 13
                r1 = r1 ^ r3
                int r3 = r1 >>> 17
                r1 = r1 ^ r3
                r3 = 5
                int r4 = r1 << 5
                r1 = r1 ^ r4
                r3 = 2
                r4 = r2[r3]
                int[] r4 = (int[]) r4
                r3 = 0
                r4[r3] = r1
                r4 = r2
                r3 = r6
            L_0x0fa4:
                r1 = 1
                goto L_0x0da7
            L_0x0fa7:
                r6 = r54
                r7 = r36
                r4 = r37
                r1 = 1
                int r2 = r35 + 1
                r1 = r34
                r5 = 6
                r50 = r6
                r6 = r4
                r4 = r50
                goto L_0x0ddf
            L_0x0fba:
                r50 = r6
                r6 = r4
                r4 = r50
                java.lang.Object r1 = android.support.v4.media.session.h.l(r4, r3, r7)
                java.lang.String r1 = (java.lang.String) r1
                r5 = r33
                r2 = 0
                java.lang.String r1 = r1.substring(r2, r5)
                java.lang.String r2 = ""
                int r2 = android.view.KeyEvent.keyCodeFromString(r2)
                byte r9 = (byte) r2
                long r10 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
                r2 = 300619302(0x11eb1626, float:3.7090113E-28)
                int r12 = (r10 > r23 ? 1 : (r10 == r23 ? 0 : -1))
                int r10 = -r12
                r11 = r10 ^ r2
                r2 = r2 & r10
                r10 = 1
                int r2 = r2 << r10
                int r10 = r11 + r2
                r2 = 0
                int r11 = android.os.Process.getThreadPriority(r2)
                r12 = 20
                r13 = r11 & 20
                r11 = r11 | r12
                int r13 = r13 + r11
                r11 = 6
                int r12 = r13 >> 6
                short r11 = (short) r12
                int r12 = android.view.View.resolveSize(r2, r2)
                int r2 = r12 * -317
                r13 = 33176(0x8198, float:4.649E-41)
                int r2 = r2 - r13
                int r13 = ~r12
                r14 = 103(0x67, float:1.44E-43)
                r33 = r13 | 103(0x67, float:1.44E-43)
                r14 = r33 ^ r8
                r33 = r33 & r8
                r14 = r14 | r33
                int r14 = ~r14
                int r15 = ~r8
                r33 = r15 ^ r12
                r34 = r15 & r12
                r33 = r33 | r34
                r34 = r33 ^ -104(0xffffffffffffff98, float:NaN)
                r33 = r33 & -104(0xffffffffffffff98, float:NaN)
                r5 = r34 | r33
                int r5 = ~r5
                r33 = r14 ^ r5
                r5 = r5 & r14
                r5 = r33 | r5
                int r5 = r5 * -318
                int r5 = r5 + r2
                r2 = 103(0x67, float:1.44E-43)
                r14 = r2 ^ r12
                r33 = r2 & r12
                r2 = r14 | r33
                int r2 = ~r2
                r14 = r12 ^ r8
                r12 = r12 & r8
                r12 = r12 | r14
                int r12 = ~r12
                r14 = r2 ^ r12
                r2 = r2 & r12
                r2 = r2 | r14
                int r2 = r2 * -318
                int r2 = -r2
                int r2 = -r2
                r12 = r5 & r2
                r2 = r2 | r5
                int r12 = r12 + r2
                r2 = r13 ^ r8
                r5 = r13 & r8
                r2 = r2 | r5
                int r2 = ~r2
                r5 = 103(0x67, float:1.44E-43)
                r2 = r2 | r5
                int r2 = r2 * 318
                int r2 = -r2
                int r2 = -r2
                r5 = r12 | r2
                r13 = 1
                int r5 = r5 << r13
                r2 = r2 ^ r12
                int r12 = r5 - r2
                long r33 = android.os.SystemClock.elapsedRealtimeNanos()
                int r2 = (r33 > r23 ? 1 : (r33 == r23 ? 0 : -1))
                r5 = 1404426058(0x53b5d74a, float:1.56200206E12)
                r14 = r2 & r5
                r2 = r2 | r5
                int r2 = r2 + r14
                java.lang.Object[] r5 = new java.lang.Object[r13]
                r13 = r2
                r14 = r5
                g(r9, r10, r11, r12, r13, r14)
                r2 = 0
                r5 = r5[r2]
                java.lang.String r5 = (java.lang.String) r5
                java.lang.String[] r1 = r1.split(r5)
                int r5 = r1.length
                r9 = 0
            L_0x106c:
                if (r9 >= r5) goto L_0x1a45
                r10 = r1[r9]
                int r11 = android.view.View.getDefaultSize(r2, r2)
                int r2 = -r11
                int r2 = -r2
                r11 = r2 ^ 3
                r2 = r2 & 3
                r12 = 1
                int r2 = r2 << r12
                int r33 = r11 + r2
                int r2 = android.os.Process.myTid()
                int r2 = r2 >> 22
                int r2 = -r2
                int r2 = -r2
                int r2 = ~r2
                r11 = 2
                int r35 = 2 - r2
                int r2 = android.view.ViewConfiguration.getTouchSlop()
                int r2 = r2 >> 8
                int r2 = -r2
                int r11 = com.facetec.sdk.bi.c()
                int r12 = r2 * -830
                r13 = 118144(0x1cd80, float:1.65555E-40)
                r14 = r12 | r13
                r17 = 1
                int r14 = r14 << 1
                r12 = r12 ^ r13
                int r14 = r14 - r12
                int r12 = ~r11
                r13 = -143(0xffffffffffffff71, float:NaN)
                r34 = r13 ^ r12
                r13 = r13 & r12
                r13 = r34 | r13
                int r13 = ~r13
                r40 = r1
                r1 = r2 | 142(0x8e, float:1.99E-43)
                r34 = r1 ^ r11
                r1 = r1 & r11
                r1 = r34 | r1
                int r1 = ~r1
                r34 = r13 ^ r1
                r1 = r1 & r13
                r1 = r34 | r1
                int r1 = r1 * -831
                r13 = r14 | r1
                r17 = 1
                int r13 = r13 << 1
                r1 = r1 ^ r14
                int r13 = r13 - r1
                r1 = -143(0xffffffffffffff71, float:NaN)
                r14 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r14
                r14 = r1 ^ r11
                r1 = r1 & r11
                r1 = r1 | r14
                int r1 = ~r1
                int r1 = r1 * -1662
                int r1 = r1 + r13
                int r13 = ~r2
                r14 = r13 ^ r12
                r12 = r12 & r13
                r12 = r12 | r14
                int r12 = ~r12
                r13 = r2 ^ r11
                r2 = r2 & r11
                r2 = r2 | r13
                int r2 = ~r2
                r2 = r2 | r12
                r12 = r11 ^ 142(0x8e, float:1.99E-43)
                r11 = r11 & 142(0x8e, float:1.99E-43)
                r11 = r11 | r12
                int r11 = ~r11
                r12 = r2 ^ r11
                r2 = r2 & r11
                r2 = r2 | r12
                int r2 = r2 * 831
                int r2 = -r2
                int r2 = -r2
                r11 = r1 & r2
                r1 = r1 | r2
                int r36 = r11 + r1
                java.lang.String r37 = "\u000f￢\u0011"
                r1 = 1
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r34 = 0
                r38 = r2
                f(r33, r34, r35, r36, r37, r38)
                r1 = 0
                r2 = r2[r1]
                java.lang.String r2 = (java.lang.String) r2
                java.lang.String[] r2 = r10.split(r2)
                int r2 = r2.length
                r11 = 1
                if (r2 <= r11) goto L_0x1a2b
                int r2 = android.view.View.resolveSizeAndState(r1, r1, r1)
                int r2 = r2 + 24
                int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()
                r11 = 16
                int r1 = r1 >> r11
                char r1 = (char) r1
                int r12 = android.view.ViewConfiguration.getKeyRepeatDelay()
                int r12 = r12 >> r11
                int r12 = r12 + 1202
                java.lang.Object r1 = com.facetec.sdk.jf.e(r2, r1, r12)
                java.lang.Class r1 = (java.lang.Class) r1
                monitor-enter(r1)
                int r2 = android.os.Process.myPid()     // Catch:{ IOException -> 0x1a1b }
                int r2 = r2 >> 22
                byte r2 = (byte) r2     // Catch:{ IOException -> 0x1a1b }
                int r11 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ IOException -> 0x1a1b }
                r12 = 16
                int r11 = r11 >> r12
                int r11 = -r11
                int r11 = ~r11     // Catch:{ IOException -> 0x1a1b }
                r12 = 300619365(0x11eb1665, float:3.7090264E-28)
                int r34 = r12 - r11
                r11 = 0
                int r12 = android.graphics.Color.blue(r11)     // Catch:{ IOException -> 0x1a1b }
                short r12 = (short) r12     // Catch:{ IOException -> 0x1a1b }
                int r13 = android.os.Process.myTid()     // Catch:{ IOException -> 0x1a1b }
                int r13 = r13 >> 22
                int r13 = -r13
                r14 = r13 | -104(0xffffffffffffff98, float:NaN)
                r11 = 1
                int r14 = r14 << r11
                r13 = r13 ^ -104(0xffffffffffffff98, float:NaN)
                int r36 = r14 - r13
                r13 = 0
                int r14 = android.view.View.MeasureSpec.makeMeasureSpec(r13, r13)     // Catch:{ IOException -> 0x1a1b }
                int r13 = -r14
                r14 = 1404426060(0x53b5d74c, float:1.56200233E12)
                r17 = r13 & r14
                r13 = r13 | r14
                int r37 = r17 + r13
                java.lang.Object[] r13 = new java.lang.Object[r11]     // Catch:{ IOException -> 0x1a1b }
                r33 = r2
                r35 = r12
                r38 = r13
                g(r33, r34, r35, r36, r37, r38)     // Catch:{ IOException -> 0x1a1b }
                r2 = 0
                r11 = r13[r2]     // Catch:{ IOException -> 0x1a1b }
                java.lang.String r11 = (java.lang.String) r11     // Catch:{ IOException -> 0x1a1b }
                java.lang.Runtime r12 = java.lang.Runtime.getRuntime()     // Catch:{ Exception -> 0x19d4 }
                java.lang.String r13 = ""
                int r13 = android.view.MotionEvent.axisFromString(r13)     // Catch:{ Exception -> 0x19d4 }
                int r13 = -r13
                int r14 = android.os.Process.getThreadPriority(r2)     // Catch:{ Exception -> 0x19d4 }
                int r14 = r14 + 20
                r2 = 6
                int r14 = r14 >> r2
                int r2 = -r14
                int r2 = ~r2     // Catch:{ Exception -> 0x19d4 }
                r14 = 1
                int r35 = 1 - r2
                int r2 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ Exception -> 0x19d4 }
                r17 = 16
                int r2 = r2 >> 16
                r14 = r2 & 175(0xaf, float:2.45E-43)
                r2 = r2 | 175(0xaf, float:2.45E-43)
                int r36 = r14 + r2
                java.lang.String r37 = "\u0006￻"
                r2 = 1
                java.lang.Object[] r14 = new java.lang.Object[r2]     // Catch:{ Exception -> 0x19d4 }
                r34 = 1
                r33 = r13
                r38 = r14
                f(r33, r34, r35, r36, r37, r38)     // Catch:{ Exception -> 0x19d4 }
                r2 = 0
                r13 = r14[r2]     // Catch:{ Exception -> 0x19d4 }
                java.lang.String r13 = (java.lang.String) r13     // Catch:{ Exception -> 0x19d4 }
                r14 = 0
                java.lang.Process r12 = r12.exec(r13, r14, r14)     // Catch:{ Exception -> 0x19d4 }
                java.io.InputStream r14 = r12.getInputStream()     // Catch:{ Exception -> 0x19d4 }
                r33 = r5
                r13 = 1
                java.lang.Object[] r5 = new java.lang.Object[r13]     // Catch:{ all -> 0x19bc }
                r5[r2] = r14     // Catch:{ all -> 0x19c4 }
                r13 = -509157701(0xffffffffe1a6debb, float:-3.847761E20)
                java.lang.Object r13 = com.facetec.sdk.jf.c((int) r13)     // Catch:{ all -> 0x19bc }
                if (r13 != 0) goto L_0x1204
                int r13 = android.view.Gravity.getAbsoluteGravity(r2, r2)     // Catch:{ all -> 0x1200 }
                int r43 = r13 + 23
                float r2 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x1200 }
                r13 = 0
                int r2 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
                char r2 = (char) r2     // Catch:{ all -> 0x1200 }
                int r13 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x1200 }
                r14 = 16
                int r13 = r13 >> r14
                int r13 = 1131 - r13
                r34 = r9
                r14 = 1
                java.lang.Class[] r9 = new java.lang.Class[r14]     // Catch:{ all -> 0x11fe }
                java.lang.Class<java.io.InputStream> r14 = java.io.InputStream.class
                r16 = 0
                r9[r16] = r14     // Catch:{ all -> 0x11fe }
                r46 = 826120853(0x313d9a95, float:2.759099E-9)
                r47 = 0
                r48 = 0
                r44 = r2
                r45 = r13
                r49 = r9
                java.lang.Object r13 = com.facetec.sdk.jf.c(r43, r44, r45, r46, r47, r48, r49)     // Catch:{ all -> 0x11f4 }
                goto L_0x1206
            L_0x11f4:
                r0 = move-exception
            L_0x11f5:
                r2 = r0
                r36 = r4
                r35 = r7
                r4 = r3
                r3 = r6
                goto L_0x19cc
            L_0x11fe:
                r0 = move-exception
                goto L_0x11f5
            L_0x1200:
                r0 = move-exception
                r34 = r9
                goto L_0x11f5
            L_0x1204:
                r34 = r9
            L_0x1206:
                java.lang.reflect.Constructor r13 = (java.lang.reflect.Constructor) r13     // Catch:{ all -> 0x19b3 }
                java.lang.Object r2 = r13.newInstance(r5)     // Catch:{ all -> 0x19b3 }
                java.io.InputStream r5 = r12.getErrorStream()     // Catch:{ Exception -> 0x19ac }
                r9 = 1
                java.lang.Object[] r13 = new java.lang.Object[r9]     // Catch:{ all -> 0x199c }
                r9 = 0
                r13[r9] = r5     // Catch:{ all -> 0x199c }
                r5 = -509157701(0xffffffffe1a6debb, float:-3.847761E20)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x199c }
                if (r5 != 0) goto L_0x125f
                int r5 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x1254 }
                r9 = 16
                int r5 = r5 >> r9
                int r43 = r5 + 23
                int r5 = android.os.Process.myTid()     // Catch:{ all -> 0x1254 }
                int r5 = r5 >> 22
                char r5 = (char) r5     // Catch:{ all -> 0x1254 }
                long r35 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x1254 }
                r21 = -1
                int r9 = (r35 > r21 ? 1 : (r35 == r21 ? 0 : -1))
                int r9 = 1132 - r9
                r14 = 1
                java.lang.Class[] r6 = new java.lang.Class[r14]     // Catch:{ all -> 0x1254 }
                java.lang.Class<java.io.InputStream> r14 = java.io.InputStream.class
                r16 = 0
                r6[r16] = r14     // Catch:{ all -> 0x1254 }
                r46 = 826120853(0x313d9a95, float:2.759099E-9)
                r47 = 0
                r48 = 0
                r44 = r5
                r45 = r9
                r49 = r6
                java.lang.Object r5 = com.facetec.sdk.jf.c(r43, r44, r45, r46, r47, r48, r49)     // Catch:{ all -> 0x1254 }
                goto L_0x125f
            L_0x1254:
                r0 = move-exception
                r2 = r0
                r36 = r4
                r35 = r7
                r4 = r3
                r3 = r54
                goto L_0x19a4
            L_0x125f:
                java.lang.reflect.Constructor r5 = (java.lang.reflect.Constructor) r5     // Catch:{ all -> 0x1992 }
                java.lang.Object r5 = r5.newInstance(r13)     // Catch:{ all -> 0x1992 }
                java.io.DataOutputStream r6 = new java.io.DataOutputStream     // Catch:{ Exception -> 0x1989 }
                java.io.OutputStream r9 = r12.getOutputStream()     // Catch:{ Exception -> 0x1989 }
                r6.<init>(r9)     // Catch:{ Exception -> 0x1989 }
                java.lang.Class r9 = java.lang.Class.forName(r42)     // Catch:{ all -> 0x1978 }
                int r13 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x1978 }
                r14 = 16
                int r13 = r13 >> r14
                byte r13 = (byte) r13     // Catch:{ all -> 0x1978 }
                r14 = 0
                int r16 = android.graphics.drawable.Drawable.resolveOpacity(r14, r14)     // Catch:{ all -> 0x1978 }
                r35 = 300619369(0x11eb1669, float:3.7090274E-28)
                r36 = r16 | r35
                r17 = 1
                int r36 = r36 << 1
                r16 = r16 ^ r35
                int r44 = r36 - r16
                r35 = r3
                int r3 = android.view.KeyEvent.getDeadChar(r14, r14)     // Catch:{ all -> 0x1970 }
                short r3 = (short) r3     // Catch:{ all -> 0x1970 }
                float r14 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x1970 }
                r32 = 0
                int r14 = (r14 > r32 ? 1 : (r14 == r32 ? 0 : -1))
                int r14 = -r14
                r36 = r14 | -103(0xffffffffffffff99, float:NaN)
                r17 = 1
                int r36 = r36 << 1
                r14 = r14 ^ -103(0xffffffffffffff99, float:NaN)
                int r46 = r36 - r14
                java.lang.String r14 = ""
                r37 = r4
                r4 = 0
                int r14 = android.text.TextUtils.getOffsetAfter(r14, r4)     // Catch:{ all -> 0x1965 }
                int r4 = -r14
                r14 = 1404426092(0x53b5d76c, float:1.56200652E12)
                r36 = r4 & r14
                r4 = r4 | r14
                int r47 = r36 + r4
                r4 = 1
                java.lang.Object[] r14 = new java.lang.Object[r4]     // Catch:{ all -> 0x1965 }
                r43 = r13
                r45 = r3
                r48 = r14
                g(r43, r44, r45, r46, r47, r48)     // Catch:{ all -> 0x1965 }
                r3 = 0
                r4 = r14[r3]     // Catch:{ all -> 0x1965 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x1965 }
                r3 = 0
                java.lang.reflect.Method r4 = r9.getMethod(r4, r3)     // Catch:{ all -> 0x1965 }
                r4.invoke(r2, r3)     // Catch:{ all -> 0x1965 }
                java.lang.Class r4 = java.lang.Class.forName(r42)     // Catch:{ all -> 0x1953 }
                long r13 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x1953 }
                int r9 = (r13 > r23 ? 1 : (r13 == r23 ? 0 : -1))
                r13 = 1
                int r9 = 1 - r9
                byte r9 = (byte) r9     // Catch:{ all -> 0x1953 }
                int r14 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x1953 }
                r17 = 16
                int r14 = r14 >> 16
                int r14 = -r14
                r36 = 300619369(0x11eb1669, float:3.7090274E-28)
                r17 = r14 | r36
                int r38 = r17 << 1
                r13 = r14 ^ r36
                int r44 = r38 - r13
                java.lang.String r13 = ""
                r3 = 48
                r14 = 0
                int r13 = android.text.TextUtils.lastIndexOf(r13, r3, r14)     // Catch:{ all -> 0x1953 }
                int r3 = -r13
                r13 = -1
                int r3 = r3 + r13
                short r3 = (short) r3     // Catch:{ all -> 0x1953 }
                java.lang.String r13 = ""
                int r13 = android.text.TextUtils.getTrimmedLength(r13)     // Catch:{ all -> 0x1953 }
                r14 = r13 ^ -104(0xffffffffffffff98, float:NaN)
                r13 = r13 & -104(0xffffffffffffff98, float:NaN)
                r36 = r7
                r7 = 1
                int r13 = r13 << r7
                int r46 = r14 + r13
                r13 = 0
                float r14 = android.graphics.PointF.length(r13, r13)     // Catch:{ all -> 0x1948 }
                r17 = 1404426092(0x53b5d76c, float:1.56200652E12)
                int r14 = (r14 > r13 ? 1 : (r14 == r13 ? 0 : -1))
                int r13 = -r14
                r14 = r13 & r17
                r13 = r13 | r17
                int r47 = r14 + r13
                java.lang.Object[] r13 = new java.lang.Object[r7]     // Catch:{ all -> 0x1948 }
                r43 = r9
                r45 = r3
                r48 = r13
                g(r43, r44, r45, r46, r47, r48)     // Catch:{ all -> 0x1948 }
                r3 = 0
                r7 = r13[r3]     // Catch:{ all -> 0x1948 }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x1948 }
                r3 = 0
                java.lang.reflect.Method r4 = r4.getMethod(r7, r3)     // Catch:{ all -> 0x1948 }
                r4.invoke(r5, r3)     // Catch:{ all -> 0x1948 }
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x1697 }
                r4.<init>()     // Catch:{ Exception -> 0x1697 }
                r4.append(r11)     // Catch:{ Exception -> 0x1697 }
                r7 = 0
                int r9 = android.graphics.Color.blue(r7)     // Catch:{ Exception -> 0x1697 }
                int r7 = -r9
                int r9 = r7 * 55
                int r9 = r9 + -107
                int r11 = ~r7     // Catch:{ Exception -> 0x1697 }
                r13 = 1
                r14 = r11 ^ 1
                r17 = r11 & 1
                r14 = r14 | r17
                int r14 = ~r14     // Catch:{ Exception -> 0x1697 }
                r38 = r15 ^ 1
                r39 = r15 & 1
                r13 = r38 | r39
                int r13 = ~r13     // Catch:{ Exception -> 0x1697 }
                r38 = r14 ^ r13
                r13 = r13 & r14
                r13 = r38 | r13
                int r13 = r13 * -108
                int r13 = r13 + r9
                r9 = r11 ^ r8
                r11 = r11 & r8
                r9 = r9 | r11
                int r9 = ~r9     // Catch:{ Exception -> 0x1697 }
                r11 = -2
                r14 = r11 | r7
                int r11 = ~r14     // Catch:{ Exception -> 0x1697 }
                r14 = r9 ^ r11
                r9 = r9 & r11
                r9 = r9 | r14
                r11 = r15 ^ r7
                r14 = r15 & r7
                r11 = r11 | r14
                int r11 = ~r11     // Catch:{ Exception -> 0x1697 }
                r14 = r9 ^ r11
                r9 = r9 & r11
                r9 = r9 | r14
                int r9 = r9 * 54
                int r9 = r9 + r13
                r11 = -2
                r7 = r7 | r11
                int r7 = ~r7     // Catch:{ Exception -> 0x1697 }
                r7 = r7 | r8
                int r7 = r7 * 54
                r11 = r9 & r7
                r7 = r7 | r9
                int r43 = r11 + r7
                java.lang.String r7 = ""
                int r7 = android.os.Process.getGidForName(r7)     // Catch:{ Exception -> 0x1697 }
                int r7 = -r7
                int r9 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ Exception -> 0x1697 }
                r11 = 16
                int r9 = r9 >> r11
                r11 = r9 & 76
                r9 = r9 | 76
                int r46 = r11 + r9
                java.lang.String r47 = "\u0000"
                r9 = 1
                java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x1697 }
                r44 = 1
                r45 = r7
                r48 = r11
                f(r43, r44, r45, r46, r47, r48)     // Catch:{ Exception -> 0x1697 }
                r7 = 0
                r9 = r11[r7]     // Catch:{ Exception -> 0x1697 }
                java.lang.String r9 = (java.lang.String) r9     // Catch:{ Exception -> 0x1697 }
                r4.append(r9)     // Catch:{ Exception -> 0x1697 }
                java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x1697 }
                java.lang.String r7 = ""
                java.lang.String r9 = ""
                int r7 = android.text.TextUtils.indexOf(r7, r9)     // Catch:{ Exception -> 0x1697 }
                int r7 = ~r7     // Catch:{ Exception -> 0x1697 }
                int r43 = 3 - r7
                java.lang.String r7 = ""
                r9 = 48
                int r7 = android.text.TextUtils.indexOf(r7, r9)     // Catch:{ Exception -> 0x1697 }
                int r45 = 4 - r7
                r7 = 0
                float r9 = android.util.TypedValue.complexToFloat(r7)     // Catch:{ Exception -> 0x1697 }
                r7 = 0
                int r9 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
                int r7 = -r9
                r9 = r7 & 134(0x86, float:1.88E-43)
                r7 = r7 | 134(0x86, float:1.88E-43)
                int r46 = r9 + r7
                java.lang.String r47 = "￩\u0002\u0010\u0011￴"
                r7 = 1
                java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x1697 }
                r44 = 1
                r48 = r9
                f(r43, r44, r45, r46, r47, r48)     // Catch:{ Exception -> 0x1697 }
                r7 = 0
                r9 = r9[r7]     // Catch:{ Exception -> 0x1697 }
                java.lang.String r9 = (java.lang.String) r9     // Catch:{ Exception -> 0x1697 }
                byte[] r4 = r4.getBytes(r9)     // Catch:{ Exception -> 0x1697 }
                r6.write(r4)     // Catch:{ Exception -> 0x1697 }
                r6.flush()     // Catch:{ Exception -> 0x1697 }
                java.lang.String r4 = ""
                r7 = 48
                int r4 = android.text.TextUtils.indexOf(r4, r7)     // Catch:{ Exception -> 0x1697 }
                int r4 = -r4
                int r4 = -r4
                r7 = r4 ^ 4
                r4 = r4 & 4
                r9 = 1
                int r4 = r4 << r9
                int r43 = r7 + r4
                int r4 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ Exception -> 0x1697 }
                r7 = 16
                int r4 = r4 >> r7
                r7 = 5
                int r45 = r4 + 5
                r4 = 0
                float r7 = android.graphics.PointF.length(r4, r4)     // Catch:{ Exception -> 0x1697 }
                int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
                int r4 = r7 + 156
                java.lang.String r47 = "\u000f\u001e\u000bﾰ\u001a"
                r7 = 1
                java.lang.Object[] r9 = new java.lang.Object[r7]     // Catch:{ Exception -> 0x1697 }
                r44 = 1
                r46 = r4
                r48 = r9
                f(r43, r44, r45, r46, r47, r48)     // Catch:{ Exception -> 0x1697 }
                r4 = 0
                r7 = r9[r4]     // Catch:{ Exception -> 0x1697 }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x1697 }
                long r13 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ Exception -> 0x1697 }
                r21 = -1
                int r4 = (r13 > r21 ? 1 : (r13 == r21 ? 0 : -1))
                int r4 = -r4
                int r4 = ~r4     // Catch:{ Exception -> 0x1697 }
                int r43 = 4 - r4
                java.lang.String r4 = ""
                int r4 = android.text.TextUtils.getTrimmedLength(r4)     // Catch:{ Exception -> 0x1697 }
                int r4 = -r4
                r9 = 5
                r11 = r4 | 5
                r13 = 1
                int r11 = r11 << r13
                r4 = r4 ^ r9
                int r45 = r11 - r4
                long r38 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ Exception -> 0x1697 }
                r21 = -1
                int r4 = (r38 > r21 ? 1 : (r38 == r21 ? 0 : -1))
                int r4 = 135 - r4
                java.lang.String r47 = "￩\u0002\u0010\u0011￴"
                java.lang.Object[] r9 = new java.lang.Object[r13]     // Catch:{ Exception -> 0x1697 }
                r44 = 1
                r46 = r4
                r48 = r9
                f(r43, r44, r45, r46, r47, r48)     // Catch:{ Exception -> 0x1697 }
                r4 = 0
                r9 = r9[r4]     // Catch:{ Exception -> 0x1697 }
                java.lang.String r9 = (java.lang.String) r9     // Catch:{ Exception -> 0x1697 }
                byte[] r4 = r7.getBytes(r9)     // Catch:{ Exception -> 0x1697 }
                r6.write(r4)     // Catch:{ Exception -> 0x1697 }
                r6.flush()     // Catch:{ Exception -> 0x1697 }
                long r13 = java.lang.System.nanoTime()     // Catch:{ InterruptedException -> 0x1937, all -> 0x192c }
                java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ InterruptedException -> 0x1937, all -> 0x192c }
                r7 = r10
                r9 = 2000(0x7d0, double:9.88E-321)
                long r9 = r4.toNanos(r9)     // Catch:{ InterruptedException -> 0x1937, all -> 0x192c }
            L_0x147b:
                r12.exitValue()     // Catch:{ IllegalThreadStateException -> 0x149a }
                r38 = r7
                goto L_0x156f
            L_0x1482:
                r0 = move-exception
                r3 = r54
                r2 = r0
                r4 = r35
                r35 = r36
                r36 = r37
                goto L_0x1944
            L_0x148e:
                r0 = move-exception
                r3 = r54
                r2 = r0
                r4 = r35
                r35 = r36
                r36 = r37
                goto L_0x1941
            L_0x149a:
                int r4 = (r9 > r23 ? 1 : (r9 == r23 ? 0 : -1))
                if (r4 <= 0) goto L_0x1559
                java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ InterruptedException -> 0x148e, all -> 0x1482 }
                long r9 = r4.toMillis(r9)     // Catch:{ InterruptedException -> 0x148e, all -> 0x1482 }
                r38 = 1
                long r9 = r9 + r38
                r3 = 3
                long r3 = java.lang.Math.min(r9, r3)     // Catch:{ InterruptedException -> 0x148e, all -> 0x1482 }
                java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x154f }
                r4 = 1
                java.lang.Object[] r9 = new java.lang.Object[r4]     // Catch:{ all -> 0x154f }
                r4 = 0
                r9[r4] = r3     // Catch:{ all -> 0x154f }
                java.lang.Class r3 = java.lang.Class.forName(r42)     // Catch:{ all -> 0x154f }
                long r10 = android.widget.ExpandableListView.getPackedPositionForGroup(r4)     // Catch:{ all -> 0x154f }
                int r4 = (r10 > r23 ? 1 : (r10 == r23 ? 0 : -1))
                int r4 = -r4
                int r10 = r4 * 51
                int r10 = r10 + -49
                r11 = r4 | r8
                int r11 = r11 * -50
                int r11 = -r11
                int r11 = -r11
                int r11 = ~r11     // Catch:{ all -> 0x154f }
                int r10 = r10 - r11
                r11 = 1
                int r10 = r10 - r11
                int r11 = ~r4     // Catch:{ all -> 0x154f }
                r29 = -2
                r38 = r11 ^ -2
                r11 = r11 & -2
                r11 = r38 | r11
                r38 = r11 ^ r8
                r11 = r11 & r8
                r11 = r38 | r11
                int r11 = ~r11     // Catch:{ all -> 0x154f }
                r38 = r7
                int r7 = ~r8     // Catch:{ all -> 0x154f }
                r41 = r29 ^ r7
                r7 = r29 & r7
                r7 = r41 | r7
                r41 = r7 ^ r4
                r7 = r7 & r4
                r7 = r41 | r7
                int r7 = ~r7     // Catch:{ all -> 0x154f }
                r41 = r11 ^ r7
                r7 = r7 & r11
                r7 = r41 | r7
                int r7 = r7 * 50
                int r7 = ~r7     // Catch:{ all -> 0x154f }
                int r10 = r10 - r7
                r7 = 1
                int r10 = r10 - r7
                r7 = -2
                r11 = r7 ^ r15
                r29 = r7 & r15
                r11 = r11 | r29
                int r11 = ~r11     // Catch:{ all -> 0x154f }
                r41 = r7 ^ r4
                r43 = r7 & r4
                r7 = r41 | r43
                int r7 = ~r7     // Catch:{ all -> 0x154f }
                r41 = r11 ^ r7
                r7 = r7 & r11
                r7 = r41 | r7
                r4 = r4 | r15
                int r4 = ~r4     // Catch:{ all -> 0x154f }
                r4 = r4 | r7
                int r4 = r4 * 50
                int r43 = r4 + r10
                int r4 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x154f }
                r7 = 16
                int r4 = r4 >> r7
                int r4 = -r4
                int r4 = ~r4     // Catch:{ all -> 0x154f }
                int r45 = 4 - r4
                r4 = 0
                float r7 = android.util.TypedValue.complexToFloat(r4)     // Catch:{ all -> 0x154f }
                r4 = 0
                int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
                r4 = r7 & 173(0xad, float:2.42E-43)
                r7 = r7 | 173(0xad, float:2.42E-43)
                int r46 = r4 + r7
                java.lang.String r47 = "\b\u0005￺￺\u0001"
                r4 = 1
                java.lang.Object[] r7 = new java.lang.Object[r4]     // Catch:{ all -> 0x154f }
                r44 = 1
                r48 = r7
                f(r43, r44, r45, r46, r47, r48)     // Catch:{ all -> 0x154f }
                r4 = 0
                r7 = r7[r4]     // Catch:{ all -> 0x154f }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x154f }
                r10 = 1
                java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x154f }
                java.lang.Class r10 = java.lang.Long.TYPE     // Catch:{ all -> 0x154f }
                r11[r4] = r10     // Catch:{ all -> 0x154f }
                java.lang.reflect.Method r3 = r3.getMethod(r7, r11)     // Catch:{ all -> 0x154f }
                r4 = 0
                r3.invoke(r4, r9)     // Catch:{ all -> 0x154f }
                goto L_0x155b
            L_0x154f:
                r0 = move-exception
                r2 = r0
                java.lang.Throwable r4 = r2.getCause()     // Catch:{ InterruptedException -> 0x148e, all -> 0x1482 }
                if (r4 == 0) goto L_0x1558
                throw r4     // Catch:{ InterruptedException -> 0x148e, all -> 0x1482 }
            L_0x1558:
                throw r2     // Catch:{ InterruptedException -> 0x148e, all -> 0x1482 }
            L_0x1559:
                r38 = r7
            L_0x155b:
                java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ InterruptedException -> 0x1937, all -> 0x192c }
                r9 = 2000(0x7d0, double:9.88E-321)
                long r9 = r4.toNanos(r9)     // Catch:{ InterruptedException -> 0x1937, all -> 0x192c }
                long r43 = java.lang.System.nanoTime()     // Catch:{ InterruptedException -> 0x1937, all -> 0x192c }
                long r43 = r43 - r13
                long r9 = r9 - r43
                int r4 = (r9 > r23 ? 1 : (r9 == r23 ? 0 : -1))
                if (r4 > 0) goto L_0x1924
            L_0x156f:
                r6.close()     // Catch:{ IOException -> 0x1572 }
            L_0x1572:
                r6 = 100
                java.lang.Long r4 = java.lang.Long.valueOf(r6)     // Catch:{ all -> 0x1914 }
                r6 = 1
                java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x1914 }
                r6 = 0
                r7[r6] = r4     // Catch:{ all -> 0x1914 }
                java.lang.Class r4 = java.lang.Class.forName(r42)     // Catch:{ all -> 0x1914 }
                int r9 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x1914 }
                r10 = 16
                int r9 = r9 >> r10
                int r9 = ~r9     // Catch:{ all -> 0x1914 }
                int r43 = 3 - r9
                int r9 = android.graphics.Color.alpha(r6)     // Catch:{ all -> 0x1914 }
                r6 = r9 | 4
                r10 = 1
                int r6 = r6 << r10
                r9 = r9 ^ 4
                int r45 = r6 - r9
                float r6 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x1914 }
                r9 = 0
                int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
                int r6 = r6 + 173
                java.lang.String r47 = "￾\u0003�\u0002"
                java.lang.Object[] r9 = new java.lang.Object[r10]     // Catch:{ all -> 0x1914 }
                r44 = 0
                r46 = r6
                r48 = r9
                f(r43, r44, r45, r46, r47, r48)     // Catch:{ all -> 0x1914 }
                r6 = 0
                r9 = r9[r6]     // Catch:{ all -> 0x1914 }
                java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x1914 }
                java.lang.Class r10 = java.lang.Long.TYPE     // Catch:{ all -> 0x1914 }
                r11 = 1
                java.lang.Class[] r13 = new java.lang.Class[r11]     // Catch:{ all -> 0x1914 }
                r13[r6] = r10     // Catch:{ all -> 0x1914 }
                java.lang.reflect.Method r4 = r4.getMethod(r9, r13)     // Catch:{ all -> 0x1914 }
                r4.invoke(r2, r7)     // Catch:{ all -> 0x1914 }
                r13 = 10
                java.lang.Long r4 = java.lang.Long.valueOf(r13)     // Catch:{ all -> 0x18f0 }
                java.lang.Object[] r7 = new java.lang.Object[r11]     // Catch:{ all -> 0x18f0 }
                r7[r6] = r4     // Catch:{ all -> 0x18f0 }
                java.lang.Class r4 = java.lang.Class.forName(r42)     // Catch:{ all -> 0x18f0 }
                int r6 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x18f0 }
                int r6 = r6 >> 8
                int r43 = r6 + 4
                int r6 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x18f0 }
                r9 = 16
                int r6 = r6 >> r9
                int r45 = 4 - r6
                java.lang.String r6 = ""
                r9 = 0
                r11 = 48
                int r6 = android.text.TextUtils.lastIndexOf(r6, r11, r9, r9)     // Catch:{ all -> 0x18f0 }
                int r9 = r6 * -375
                r11 = -65625(0xfffffffffffeffa7, float:NaN)
                r13 = r9 ^ r11
                r9 = r9 & r11
                r11 = 1
                int r9 = r9 << r11
                int r13 = r13 + r9
                int r9 = ~r6     // Catch:{ all -> 0x18f0 }
                r11 = r9 | -176(0xffffffffffffff50, float:NaN)
                int r11 = ~r11     // Catch:{ all -> 0x18f0 }
                r14 = r8 ^ r11
                r11 = r11 & r8
                r11 = r11 | r14
                r14 = r6 ^ 175(0xaf, float:2.45E-43)
                r3 = r6 & 175(0xaf, float:2.45E-43)
                r3 = r3 | r14
                int r14 = ~r3     // Catch:{ all -> 0x18f0 }
                r11 = r11 | r14
                int r11 = r11 * 376
                int r11 = -r11
                int r11 = -r11
                r14 = r13 & r11
                r11 = r11 | r13
                int r14 = r14 + r11
                r11 = r15 ^ r6
                r6 = r6 & r15
                r6 = r6 | r11
                int r6 = ~r6     // Catch:{ all -> 0x18f0 }
                int r3 = ~r3     // Catch:{ all -> 0x18f0 }
                r11 = r6 ^ r3
                r3 = r3 & r6
                r3 = r3 | r11
                int r3 = r3 * -376
                int r3 = r3 + r14
                r6 = r9 ^ r8
                r9 = r9 & r8
                r6 = r6 | r9
                int r6 = ~r6     // Catch:{ all -> 0x18f0 }
                r6 = r6 | 175(0xaf, float:2.45E-43)
                int r6 = r6 * 376
                r9 = r3 ^ r6
                r3 = r3 & r6
                r6 = 1
                int r3 = r3 << r6
                int r46 = r9 + r3
                java.lang.String r47 = "￾\u0003�\u0002"
                java.lang.Object[] r3 = new java.lang.Object[r6]     // Catch:{ all -> 0x18f0 }
                r44 = 0
                r48 = r3
                f(r43, r44, r45, r46, r47, r48)     // Catch:{ all -> 0x18f0 }
                r6 = 0
                r3 = r3[r6]     // Catch:{ all -> 0x18f0 }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x18f0 }
                r9 = 1
                java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x18f0 }
                r11[r6] = r10     // Catch:{ all -> 0x18f0 }
                java.lang.reflect.Method r3 = r4.getMethod(r3, r11)     // Catch:{ all -> 0x18f0 }
                r3.invoke(r5, r7)     // Catch:{ all -> 0x18f0 }
                r12.destroy()     // Catch:{ Exception -> 0x164c }
                goto L_0x164c
            L_0x1648:
                r0 = move-exception
                r2 = r0
                goto L_0x1a26
            L_0x164c:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x1697 }
                r3.<init>()     // Catch:{ Exception -> 0x1697 }
                r4 = 523640599(0x1f361f17, float:3.8565716E-20)
                java.lang.Object r4 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ Exception -> 0x1697 }
                if (r4 != 0) goto L_0x16a1
                int r4 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ Exception -> 0x1697 }
                r6 = 16
                int r4 = r4 >> r6
                int r43 = 23 - r4
                java.lang.String r4 = ""
                java.lang.String r7 = ""
                r9 = 0
                int r4 = android.text.TextUtils.indexOf(r4, r7, r9)     // Catch:{ Exception -> 0x1697 }
                char r4 = (char) r4     // Catch:{ Exception -> 0x1697 }
                int r7 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ Exception -> 0x1697 }
                int r7 = r7 >> r6
                int r6 = 1131 - r7
                byte r7 = (byte) r9     // Catch:{ Exception -> 0x1697 }
                r10 = 1
                int r11 = r7 + 1
                byte r11 = (byte) r11     // Catch:{ Exception -> 0x1697 }
                int r12 = r11 + -1
                byte r12 = (byte) r12     // Catch:{ Exception -> 0x1697 }
                java.lang.Object[] r13 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x1697 }
                h(r7, r11, r12, r13)     // Catch:{ Exception -> 0x1697 }
                r7 = r13[r9]     // Catch:{ Exception -> 0x1697 }
                r48 = r7
                java.lang.String r48 = (java.lang.String) r48     // Catch:{ Exception -> 0x1697 }
                r49 = 0
                r46 = -810722503(0xffffffffcfad5b39, float:-5.8168735E9)
                r47 = 0
                r44 = r4
                r45 = r6
                java.lang.Object r4 = com.facetec.sdk.jf.c(r43, r44, r45, r46, r47, r48, r49)     // Catch:{ Exception -> 0x1697 }
                goto L_0x16a1
            L_0x1697:
                r3 = r54
                r4 = r35
                r35 = r36
                r36 = r37
                goto L_0x19dd
            L_0x16a1:
                java.lang.reflect.Field r4 = (java.lang.reflect.Field) r4     // Catch:{ Exception -> 0x1697 }
                java.lang.Object r2 = r4.get(r2)     // Catch:{ Exception -> 0x1697 }
                java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x1697 }
                r3.append(r2)     // Catch:{ Exception -> 0x1697 }
                r2 = 523640599(0x1f361f17, float:3.8565716E-20)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ Exception -> 0x1697 }
                if (r2 != 0) goto L_0x16f5
                int r2 = android.os.Process.myTid()     // Catch:{ Exception -> 0x1697 }
                int r2 = r2 >> 22
                int r43 = 23 - r2
                int r2 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ Exception -> 0x1697 }
                byte r2 = (byte) r2     // Catch:{ Exception -> 0x1697 }
                r4 = -1
                int r6 = -1 - r2
                char r2 = (char) r6     // Catch:{ Exception -> 0x1697 }
                java.lang.String r4 = ""
                r6 = 0
                r7 = 48
                int r4 = android.text.TextUtils.indexOf(r4, r7, r6)     // Catch:{ Exception -> 0x1697 }
                int r4 = r4 + 1132
                byte r7 = (byte) r6     // Catch:{ Exception -> 0x1697 }
                r9 = 1
                int r10 = r7 + 1
                byte r10 = (byte) r10     // Catch:{ Exception -> 0x1697 }
                int r11 = r10 + -1
                byte r11 = (byte) r11     // Catch:{ Exception -> 0x1697 }
                java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ Exception -> 0x1697 }
                h(r7, r10, r11, r12)     // Catch:{ Exception -> 0x1697 }
                r7 = r12[r6]     // Catch:{ Exception -> 0x1697 }
                r48 = r7
                java.lang.String r48 = (java.lang.String) r48     // Catch:{ Exception -> 0x1697 }
                r49 = 0
                r46 = -810722503(0xffffffffcfad5b39, float:-5.8168735E9)
                r47 = 0
                r44 = r2
                r45 = r4
                java.lang.Object r2 = com.facetec.sdk.jf.c(r43, r44, r45, r46, r47, r48, r49)     // Catch:{ Exception -> 0x1697 }
            L_0x16f5:
                java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2     // Catch:{ Exception -> 0x1697 }
                java.lang.Object r2 = r2.get(r5)     // Catch:{ Exception -> 0x1697 }
                java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x1697 }
                r3.append(r2)     // Catch:{ Exception -> 0x1697 }
                java.lang.String r2 = r3.toString()     // Catch:{ Exception -> 0x1697 }
                r3 = 0
                int r4 = android.view.View.resolveSizeAndState(r3, r3, r3)     // Catch:{ IOException -> 0x18e6 }
                int r4 = -r4
                int r4 = -r4
                int r4 = ~r4     // Catch:{ IOException -> 0x18e6 }
                int r9 = 0 - r4
                float r3 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ IOException -> 0x18e6 }
                r4 = 0
                int r11 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                long r3 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ IOException -> 0x18e6 }
                int r5 = (r3 > r23 ? 1 : (r3 == r23 ? 0 : -1))
                r3 = r5 | 75
                r4 = 1
                int r3 = r3 << r4
                r5 = r5 ^ 75
                int r12 = r3 - r5
                java.lang.String r13 = "\u0000"
                java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ IOException -> 0x18e6 }
                r10 = 1
                r14 = r3
                f(r9, r10, r11, r12, r13, r14)     // Catch:{ IOException -> 0x18e6 }
                r4 = 0
                r3 = r3[r4]     // Catch:{ IOException -> 0x18e6 }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ IOException -> 0x18e6 }
                java.lang.String[] r2 = r2.split(r3)     // Catch:{ IOException -> 0x18e6 }
                int r3 = r2.length     // Catch:{ IOException -> 0x18e6 }
                r4 = 0
            L_0x1739:
                if (r4 >= r3) goto L_0x18e6
                r5 = r2[r4]     // Catch:{ IOException -> 0x18e6 }
                java.lang.String r6 = ""
                java.lang.String r7 = ""
                int r6 = android.text.TextUtils.indexOf(r6, r7)     // Catch:{ IOException -> 0x18e6 }
                byte r9 = (byte) r6     // Catch:{ IOException -> 0x18e6 }
                java.lang.String r6 = ""
                r7 = 0
                int r6 = android.text.TextUtils.getOffsetBefore(r6, r7)     // Catch:{ IOException -> 0x18e6 }
                r7 = 300619366(0x11eb1666, float:3.7090267E-28)
                int r10 = r7 - r6
                int r6 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ IOException -> 0x18e6 }
                r7 = 16
                int r6 = r6 >> r7
                short r11 = (short) r6     // Catch:{ IOException -> 0x18e6 }
                int r6 = android.widget.ExpandableListView.getPackedPositionGroup(r23)     // Catch:{ IOException -> 0x18e6 }
                int r6 = -r6
                int r6 = ~r6     // Catch:{ IOException -> 0x18e6 }
                int r12 = -105 - r6
                java.lang.String r6 = ""
                int r6 = android.view.MotionEvent.axisFromString(r6)     // Catch:{ IOException -> 0x18e6 }
                r7 = 1404426096(0x53b5d770, float:1.56200704E12)
                int r13 = r7 - r6
                r6 = 1
                java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ IOException -> 0x18e6 }
                r14 = r7
                g(r9, r10, r11, r12, r13, r14)     // Catch:{ IOException -> 0x18e6 }
                r6 = 0
                r7 = r7[r6]     // Catch:{ IOException -> 0x18e6 }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ IOException -> 0x18e6 }
                boolean r6 = r5.startsWith(r7)     // Catch:{ IOException -> 0x18e6 }
                if (r6 != 0) goto L_0x18d2
                r6 = 48
                char r7 = android.text.AndroidCharacter.getMirror(r6)     // Catch:{ IOException -> 0x18e6 }
                int r7 = -r7
                r9 = r7 & 48
                r7 = r7 | r6
                int r9 = r9 + r7
                byte r6 = (byte) r9     // Catch:{ IOException -> 0x18e6 }
                r7 = 0
                int r9 = android.graphics.drawable.Drawable.resolveOpacity(r7, r7)     // Catch:{ IOException -> 0x18e6 }
                int r7 = -r9
                int r7 = ~r7     // Catch:{ IOException -> 0x18e6 }
                r9 = 300619365(0x11eb1665, float:3.7090264E-28)
                int r44 = r9 - r7
                java.lang.String r7 = ""
                int r7 = android.view.MotionEvent.axisFromString(r7)     // Catch:{ IOException -> 0x18e6 }
                r9 = -1
                int r7 = -1 - r7
                short r7 = (short) r7     // Catch:{ IOException -> 0x18e6 }
                r9 = 0
                int r10 = android.view.View.resolveSize(r9, r9)     // Catch:{ IOException -> 0x18e6 }
                int r9 = -r10
                int r9 = -r9
                int r9 = ~r9     // Catch:{ IOException -> 0x18e6 }
                int r46 = -105 - r9
                int r9 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ IOException -> 0x18e6 }
                r10 = 16
                int r9 = r9 >> r10
                int r9 = ~r9     // Catch:{ IOException -> 0x18e6 }
                r10 = 1404426115(0x53b5d783, float:1.56200953E12)
                int r47 = r10 - r9
                r9 = 1
                java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ IOException -> 0x18e6 }
                r43 = r6
                r45 = r7
                r48 = r10
                g(r43, r44, r45, r46, r47, r48)     // Catch:{ IOException -> 0x18e6 }
                r6 = 0
                r7 = r10[r6]     // Catch:{ IOException -> 0x18e6 }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ IOException -> 0x18e6 }
                boolean r7 = r5.startsWith(r7)     // Catch:{ IOException -> 0x18e6 }
                if (r7 != 0) goto L_0x18d2
                int r7 = android.view.View.resolveSizeAndState(r6, r6, r6)     // Catch:{ IOException -> 0x18e6 }
                r9 = 2
                int r43 = 2 - r7
                int r7 = android.graphics.Color.green(r6)     // Catch:{ IOException -> 0x18e6 }
                int r6 = -r7
                int r6 = -r6
                r7 = r6 ^ 8
                r6 = r6 & 8
                r9 = 1
                int r6 = r6 << r9
                int r45 = r7 + r6
                float r6 = android.media.AudioTrack.getMaxVolume()     // Catch:{ IOException -> 0x18e6 }
                r7 = 0
                int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
                int r6 = -r6
                r7 = r6 ^ 163(0xa3, float:2.28E-43)
                r6 = r6 & 163(0xa3, float:2.28E-43)
                int r6 = r6 << r9
                int r46 = r7 + r6
                java.lang.String r47 = "\u0001\u0010ￚ\u0005\u0007\u0001\u000b\u0003"
                java.lang.Object[] r6 = new java.lang.Object[r9]     // Catch:{ IOException -> 0x18e6 }
                r44 = 1
                r48 = r6
                f(r43, r44, r45, r46, r47, r48)     // Catch:{ IOException -> 0x18e6 }
                r7 = 0
                r6 = r6[r7]     // Catch:{ IOException -> 0x18e6 }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ IOException -> 0x18e6 }
                boolean r6 = r5.startsWith(r6)     // Catch:{ IOException -> 0x18e6 }
                if (r6 == 0) goto L_0x18d2
                int r6 = android.widget.ExpandableListView.getPackedPositionChild(r23)     // Catch:{ IOException -> 0x18e6 }
                int r9 = -r6
                int r6 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ IOException -> 0x18e6 }
                r7 = 16
                int r6 = r6 >> r7
                r7 = 1
                r10 = r6 & 1
                r6 = r6 | r7
                int r11 = r10 + r6
                long r12 = android.os.Process.getElapsedCpuTime()     // Catch:{ IOException -> 0x18e6 }
                int r6 = (r12 > r23 ? 1 : (r12 == r23 ? 0 : -1))
                r10 = r6 ^ 123(0x7b, float:1.72E-43)
                r6 = r6 & 123(0x7b, float:1.72E-43)
                int r6 = r6 << r7
                int r12 = r10 + r6
                java.lang.String r13 = "\u0000"
                java.lang.Object[] r6 = new java.lang.Object[r7]     // Catch:{ IOException -> 0x18e6 }
                r10 = 0
                r14 = r6
                f(r9, r10, r11, r12, r13, r14)     // Catch:{ IOException -> 0x18e6 }
                r7 = 0
                r6 = r6[r7]     // Catch:{ IOException -> 0x18e6 }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ IOException -> 0x18e6 }
                java.lang.String[] r5 = r5.split(r6)     // Catch:{ IOException -> 0x18e6 }
                int r6 = r5.length     // Catch:{ IOException -> 0x18e6 }
                r7 = 1
                if (r6 <= r7) goto L_0x18d2
                r5 = r5[r7]     // Catch:{ IOException -> 0x18e6 }
                r11 = r38
                boolean r5 = r5.equalsIgnoreCase(r11)     // Catch:{ IOException -> 0x18e6 }
                if (r5 == 0) goto L_0x18ca
                monitor-exit(r1)     // Catch:{ all -> 0x1648 }
                r1 = 5
                java.lang.Object[] r2 = new java.lang.Object[r1]
                int[] r1 = new int[r7]
                r3 = 0
                r2[r3] = r1
                int[] r1 = new int[r7]
                r2[r7] = r1
                int[] r1 = new int[r7]
                r4 = 2
                r2[r4] = r1
                r1 = 20
                r4 = r8 & 20
                int r4 = ~r4
                r5 = r8 | 20
                r1 = r4 & r5
                r5 = r35
                r6 = r36
                r9 = r37
                java.lang.Object r4 = android.support.v4.media.session.h.l(r9, r5, r6)
                java.lang.String r4 = (java.lang.String) r4
                r5 = r2[r3]
                int[] r5 = (int[]) r5
                r5[r3] = r8
                r5 = r2[r7]
                int[] r5 = (int[]) r5
                r5[r3] = r1
                r1 = 0
                r2[r31] = r1
                r2[r30] = r4
                r1 = -608176201(0xffffffffdbbff7b7, float:-1.08068172E17)
                r1 = r1 | r8
                int r1 = ~r1
                r3 = 414746385(0x18b88711, float:4.7699267E-24)
                r3 = r3 | r1
                int r3 = r3 * -476
                r4 = -787714719(0xffffffffd10c6d61, float:-3.7695656E10)
                int r3 = r3 + r4
                int r1 = r1 * 952
                int r1 = r1 + r3
                r3 = -608176201(0xffffffffdbbff7b7, float:-1.08068172E17)
                r3 = r3 | r15
                int r3 = ~r3
                int r3 = r3 * 476
                int r3 = r3 + r1
                r1 = 16
                r4 = r3 & 16
                r3 = r3 | r1
                int r4 = r4 + r3
                int r1 = -r4
                int r1 = -r1
                r3 = r54 & r1
                r1 = r54 | r1
                int r3 = r3 + r1
                int r1 = r3 << 13
                int r4 = ~r1
                r4 = r4 & r3
                int r3 = ~r3
                r1 = r1 & r3
                r1 = r1 | r4
                int r3 = r1 >>> 17
                int r4 = ~r3
                r4 = r4 & r1
                int r1 = ~r1
                r1 = r1 & r3
                r1 = r1 | r4
                r3 = 5
                int r4 = r1 << 5
                r3 = r1 & r4
                int r3 = ~r3
                r1 = r1 | r4
                r1 = r1 & r3
                r3 = 2
                r4 = r2[r3]
                int[] r4 = (int[]) r4
                r3 = 0
                r4[r3] = r1
                r3 = r54
                r4 = r2
                goto L_0x0fa4
            L_0x18ca:
                r5 = r35
                r6 = r36
                r9 = r37
            L_0x18d0:
                r10 = 1
                goto L_0x18db
            L_0x18d2:
                r5 = r35
                r6 = r36
                r9 = r37
                r11 = r38
                goto L_0x18d0
            L_0x18db:
                int r4 = r4 + r10
                r35 = r5
                r36 = r6
                r37 = r9
                r38 = r11
                goto L_0x1739
            L_0x18e6:
                r3 = r54
                r4 = r35
                r35 = r36
                r36 = r37
                goto L_0x1a28
            L_0x18f0:
                r0 = move-exception
                r5 = r35
                r6 = r36
                r9 = r37
                r2 = r0
                java.lang.Throwable r3 = r2.getCause()     // Catch:{ InterruptedException -> 0x1909, all -> 0x18ff }
                if (r3 == 0) goto L_0x1913
                throw r3     // Catch:{ InterruptedException -> 0x1909, all -> 0x18ff }
            L_0x18ff:
                r0 = move-exception
                r3 = r54
                r2 = r0
                r4 = r5
                r35 = r6
                r36 = r9
                goto L_0x1944
            L_0x1909:
                r0 = move-exception
                r3 = r54
                r2 = r0
                r4 = r5
                r35 = r6
                r36 = r9
                goto L_0x1941
            L_0x1913:
                throw r2     // Catch:{ InterruptedException -> 0x1909, all -> 0x18ff }
            L_0x1914:
                r0 = move-exception
                r5 = r35
                r6 = r36
                r9 = r37
                r2 = r0
                java.lang.Throwable r3 = r2.getCause()     // Catch:{ InterruptedException -> 0x1909, all -> 0x18ff }
                if (r3 == 0) goto L_0x1923
                throw r3     // Catch:{ InterruptedException -> 0x1909, all -> 0x18ff }
            L_0x1923:
                throw r2     // Catch:{ InterruptedException -> 0x1909, all -> 0x18ff }
            L_0x1924:
                r3 = r54
                r4 = r35
                r7 = r38
                goto L_0x147b
            L_0x192c:
                r0 = move-exception
                r3 = r54
                r4 = r35
                r35 = r36
                r36 = r37
            L_0x1935:
                r2 = r0
                goto L_0x1944
            L_0x1937:
                r0 = move-exception
                r3 = r54
                r4 = r35
                r35 = r36
                r36 = r37
                r2 = r0
            L_0x1941:
                throw r2     // Catch:{ all -> 0x1942 }
            L_0x1942:
                r0 = move-exception
                goto L_0x1935
            L_0x1944:
                r12.destroy()     // Catch:{ Exception -> 0x1947 }
            L_0x1947:
                throw r2     // Catch:{ Exception -> 0x19dd }
            L_0x1948:
                r0 = move-exception
                r3 = r54
                r4 = r35
                r35 = r36
                r36 = r37
            L_0x1951:
                r2 = r0
                goto L_0x195d
            L_0x1953:
                r0 = move-exception
                r3 = r54
                r4 = r35
                r36 = r37
                r35 = r7
                goto L_0x1951
            L_0x195d:
                java.lang.Throwable r5 = r2.getCause()     // Catch:{ Exception -> 0x19dd }
                if (r5 == 0) goto L_0x1964
                throw r5     // Catch:{ Exception -> 0x19dd }
            L_0x1964:
                throw r2     // Catch:{ Exception -> 0x19dd }
            L_0x1965:
                r0 = move-exception
                r3 = r54
                r4 = r35
                r36 = r37
            L_0x196c:
                r35 = r7
            L_0x196e:
                r2 = r0
                goto L_0x1981
            L_0x1970:
                r0 = move-exception
                r3 = r54
                r36 = r4
                r4 = r35
                goto L_0x196c
            L_0x1978:
                r0 = move-exception
                r36 = r4
                r35 = r7
                r4 = r3
                r3 = r54
                goto L_0x196e
            L_0x1981:
                java.lang.Throwable r5 = r2.getCause()     // Catch:{ Exception -> 0x19dd }
                if (r5 == 0) goto L_0x1988
                throw r5     // Catch:{ Exception -> 0x19dd }
            L_0x1988:
                throw r2     // Catch:{ Exception -> 0x19dd }
            L_0x1989:
                r36 = r4
                r35 = r7
                r4 = r3
                r3 = r54
                goto L_0x19dd
            L_0x1992:
                r0 = move-exception
                r36 = r4
                r35 = r7
                r4 = r3
                r3 = r54
            L_0x199a:
                r2 = r0
                goto L_0x19a4
            L_0x199c:
                r0 = move-exception
                r36 = r4
                r35 = r7
                r4 = r3
                r3 = r6
                goto L_0x199a
            L_0x19a4:
                java.lang.Throwable r5 = r2.getCause()     // Catch:{ Exception -> 0x19dd }
                if (r5 == 0) goto L_0x19ab
                throw r5     // Catch:{ Exception -> 0x19dd }
            L_0x19ab:
                throw r2     // Catch:{ Exception -> 0x19dd }
            L_0x19ac:
                r36 = r4
                r35 = r7
            L_0x19b0:
                r4 = r3
                r3 = r6
                goto L_0x19dd
            L_0x19b3:
                r0 = move-exception
                r36 = r4
                r35 = r7
            L_0x19b8:
                r4 = r3
                r3 = r6
                r2 = r0
                goto L_0x19cc
            L_0x19bc:
                r0 = move-exception
                r36 = r4
                r35 = r7
                r34 = r9
                goto L_0x19b8
            L_0x19c4:
                r0 = move-exception
                r36 = r4
                r35 = r7
                r34 = r9
                goto L_0x19b8
            L_0x19cc:
                java.lang.Throwable r5 = r2.getCause()     // Catch:{ Exception -> 0x19dd }
                if (r5 == 0) goto L_0x19d3
                throw r5     // Catch:{ Exception -> 0x19dd }
            L_0x19d3:
                throw r2     // Catch:{ Exception -> 0x19dd }
            L_0x19d4:
                r36 = r4
                r33 = r5
                r35 = r7
                r34 = r9
                goto L_0x19b0
            L_0x19dd:
                java.io.IOException r2 = new java.io.IOException     // Catch:{ IOException -> 0x1a28 }
                r5 = 0
                int r6 = android.view.View.resolveSizeAndState(r5, r5, r5)     // Catch:{ IOException -> 0x1a28 }
                int r5 = -r6
                int r5 = ~r5     // Catch:{ IOException -> 0x1a28 }
                r6 = 5
                int r9 = 5 - r5
                int r5 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ IOException -> 0x1a28 }
                r6 = 16
                int r5 = r5 >> r6
                int r5 = -r5
                r6 = r5 | 27
                r10 = 1
                int r6 = r6 << r10
                r5 = r5 ^ 27
                int r11 = r6 - r5
                java.lang.String r5 = ""
                r6 = 0
                int r5 = android.text.TextUtils.getOffsetAfter(r5, r6)     // Catch:{ IOException -> 0x1a28 }
                int r5 = -r5
                r6 = r5 ^ 157(0x9d, float:2.2E-43)
                r5 = r5 & 157(0x9d, float:2.2E-43)
                r10 = 1
                int r5 = r5 << r10
                int r12 = r6 + r5
                java.lang.String r13 = "\u0014\b\n\u0018\u0018ￓ￫\u0006\u000e\u0011\n\tￅ\u0019\u0014ￅ\b\u0017\n\u0006\u0019\nￅ\u0006ￅ\u0015\u0017"
                java.lang.Object[] r5 = new java.lang.Object[r10]     // Catch:{ IOException -> 0x1a28 }
                r10 = 0
                r14 = r5
                f(r9, r10, r11, r12, r13, r14)     // Catch:{ IOException -> 0x1a28 }
                r6 = 0
                r5 = r5[r6]     // Catch:{ IOException -> 0x1a28 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ IOException -> 0x1a28 }
                r2.<init>(r5)     // Catch:{ IOException -> 0x1a28 }
                throw r2     // Catch:{ IOException -> 0x1a28 }
            L_0x1a1b:
                r36 = r4
                r33 = r5
                r35 = r7
                r34 = r9
                r4 = r3
                r3 = r6
                goto L_0x1a28
            L_0x1a26:
                monitor-exit(r1)
                throw r2
            L_0x1a28:
                monitor-exit(r1)
            L_0x1a29:
                r1 = 1
                goto L_0x1a36
            L_0x1a2b:
                r36 = r4
                r33 = r5
                r35 = r7
                r34 = r9
                r4 = r3
                r3 = r6
                goto L_0x1a29
            L_0x1a36:
                int r9 = r34 + 1
                r6 = r3
                r3 = r4
                r5 = r33
                r7 = r35
                r4 = r36
                r1 = r40
                r2 = 0
                goto L_0x106c
            L_0x1a45:
                r3 = r6
            L_0x1a46:
                r1 = 1
                r2 = 5
                goto L_0x1a4b
            L_0x1a49:
                r3 = r5
                goto L_0x1a46
            L_0x1a4b:
                java.lang.Object[] r4 = new java.lang.Object[r2]
                int[] r2 = new int[r1]
                r5 = 0
                r4[r5] = r2
                int[] r6 = new int[r1]
                r4[r1] = r6
                int[] r9 = new int[r1]
                r1 = 2
                r4[r1] = r9
                int[] r2 = (int[]) r2
                r2[r5] = r8
                int[] r6 = (int[]) r6
                r6[r5] = r8
                r1 = 0
                r4[r31] = r1
                r4[r30] = r1
                int r1 = ~r8
                r2 = 1056542456(0x3ef98ef8, float:0.4874189)
                r5 = r1 | r2
                int r5 = ~r5
                r6 = 34021549(0x20720ad, float:9.927611E-38)
                r5 = r5 | r6
                int r5 = r5 * -1042
                r6 = 933116162(0x379e3902, float:1.8861614E-5)
                int r5 = r5 + r6
                r2 = r2 | r8
                r6 = 521(0x209, float:7.3E-43)
                int r2 = r2 * 521
                int r2 = r2 + r5
                r5 = -34021550(0xfffffffffdf8df52, float:-4.135101E37)
                r5 = r5 | r8
                int r5 = ~r5
                r7 = 33620136(0x20100a8, float:9.477612E-38)
                r5 = r5 | r7
                r7 = 1056943869(0x3effaefd, float:0.49938193)
                r1 = r1 | r7
                int r1 = ~r1
                r1 = r1 | r5
                int r1 = r1 * 521
                int r1 = r1 + r2
                r2 = r3 | r1
                r5 = 1
                int r2 = r2 << r5
                r1 = r1 ^ r3
                int r2 = r2 - r1
                int r1 = r2 << 13
                r5 = r2 & r1
                int r5 = ~r5
                r1 = r1 | r2
                r1 = r1 & r5
                int r2 = r1 >>> 17
                r1 = r1 ^ r2
                r2 = 5
                int r5 = r1 << 5
                int r2 = ~r5
                r2 = r2 & r1
                int r1 = ~r1
                r1 = r1 & r5
                r1 = r1 | r2
                int[] r9 = (int[]) r9
                r2 = 0
                r9[r2] = r1
                r1 = 1
            L_0x1aaf:
                r5 = r4[r1]
                int[] r5 = (int[]) r5
                r5 = r5[r2]
                if (r5 == r8) goto L_0x1ab8
                return r4
            L_0x1ab8:
                r4 = 5
                java.lang.Object[] r5 = new java.lang.Object[r4]
                int[] r4 = new int[r1]
                r5[r2] = r4
                int[] r6 = new int[r1]
                r5[r1] = r6
                int[] r7 = new int[r1]
                r1 = 2
                r5[r1] = r7
                int[] r4 = (int[]) r4
                r4[r2] = r8
                r1 = r6
                int[] r1 = (int[]) r1
                r1[r2] = r8
                r1 = 0
                r5[r31] = r1
                r5[r30] = r1
                int r1 = ~r8
                r2 = -180288298(0xfffffffff54104d6, float:-2.4468051E32)
                r2 = r2 | r1
                r4 = -146688770(0xfffffffff741b4fe, float:-3.9288447E33)
                r4 = r4 | r1
                int r4 = ~r4
                r9 = -910275709(0xffffffffc9be4b83, float:-1558896.4)
                r9 = r9 | r1
                r10 = -876676181(0xffffffffcbbefbab, float:-2.5032534E7)
                r10 = r10 | r1
                int r10 = ~r10
                r4 = r4 | r10
                int r4 = r4 * -184
                r10 = -2004717299(0xffffffff8882710d, float:-7.8506685E-34)
                int r4 = r4 + r10
                r10 = 33599528(0x200b028, float:9.454509E-38)
                int r2 = ~r2
                r2 = r2 | r10
                int r9 = ~r9
                r2 = r2 | r9
                r9 = 184(0xb8, float:2.58E-43)
                r10 = 1207935448(0x47ffa1d8, float:130883.69)
                int r2 = android.support.v4.media.session.h.k(r2, r9, r4, r10)
                r4 = 1
                int r9 = r2 << 1
                int r9 = r9 - r2
                int r2 = -r9
                int r2 = -r2
                r9 = r3 ^ r2
                r2 = r2 & r3
                int r2 = r2 << r4
                int r9 = r9 + r2
                int r2 = r9 << 13
                r2 = r2 ^ r9
                int r4 = r2 >>> 17
                r9 = r2 & r4
                int r9 = ~r9
                r2 = r2 | r4
                r2 = r2 & r9
                r4 = 5
                int r9 = r2 << 5
                int r4 = ~r9
                r4 = r4 & r2
                int r2 = ~r2
                r2 = r2 & r9
                r2 = r2 | r4
                int[] r7 = (int[]) r7
                r4 = 0
                r7[r4] = r2
                int[] r6 = (int[]) r6
                r2 = r6[r4]
                if (r2 == r8) goto L_0x1b29
                return r5
            L_0x1b29:
                r2 = 1
                r5 = r53 & 1
                if (r5 != 0) goto L_0x20a5
                int r2 = android.view.ViewConfiguration.getLongPressTimeout()
                r5 = 16
                int r2 = r2 >> r5
                byte r9 = (byte) r2
                r2 = 300619402(0x11eb168a, float:3.7090353E-28)
                r5 = 48
                char r6 = android.text.AndroidCharacter.getMirror(r5)
                int r10 = r2 - r6
                int r2 = android.graphics.Color.alpha(r4)
                short r11 = (short) r2
                java.lang.String r2 = ""
                int r2 = android.view.KeyEvent.keyCodeFromString(r2)
                int r2 = -r2
                r4 = r2 | -104(0xffffffffffffff98, float:NaN)
                r5 = 1
                int r4 = r4 << r5
                r2 = r2 ^ -104(0xffffffffffffff98, float:NaN)
                int r12 = r4 - r2
                int r2 = android.view.ViewConfiguration.getKeyRepeatTimeout()
                r4 = 16
                int r2 = r2 >> r4
                int r2 = -r2
                int r2 = ~r2
                r4 = 1404426135(0x53b5d797, float:1.56201216E12)
                int r13 = r4 - r2
                java.lang.Object[] r2 = new java.lang.Object[r5]
                r14 = r2
                g(r9, r10, r11, r12, r13, r14)
                r4 = 0
                r2 = r2[r4]
                java.lang.String r2 = (java.lang.String) r2
                java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x2039 }
                r6[r4] = r2     // Catch:{ all -> 0x2039 }
                int r2 = android.view.View.MeasureSpec.getMode(r4)     // Catch:{ all -> 0x2039 }
                byte r9 = (byte) r2     // Catch:{ all -> 0x2039 }
                int r2 = android.os.Process.myTid()     // Catch:{ all -> 0x2039 }
                int r2 = r2 >> 22
                int r2 = -r2
                r4 = 300619351(0x11eb1657, float:3.709023E-28)
                r5 = r2 | r4
                r7 = 1
                int r5 = r5 << r7
                r2 = r2 ^ r4
                int r10 = r5 - r2
                java.lang.String r2 = ""
                r4 = 0
                r5 = 48
                int r2 = android.text.TextUtils.lastIndexOf(r2, r5, r4)     // Catch:{ all -> 0x2039 }
                int r2 = -r2
                int r2 = -r2
                r5 = r2 ^ 1
                r2 = r2 & r7
                int r2 = r2 << r7
                int r5 = r5 + r2
                short r11 = (short) r5     // Catch:{ all -> 0x2039 }
                int r2 = android.graphics.Color.alpha(r4)     // Catch:{ all -> 0x2039 }
                int r2 = -r2
                int r2 = ~r2     // Catch:{ all -> 0x2039 }
                int r12 = -105 - r2
                int r2 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x2039 }
                r4 = 16
                int r2 = r2 >> r4
                int r2 = -r2
                r4 = 1404426022(0x53b5d726, float:1.56199734E12)
                r5 = r2 | r4
                r7 = 1
                int r5 = r5 << r7
                r2 = r2 ^ r4
                int r13 = r5 - r2
                java.lang.Object[] r2 = new java.lang.Object[r7]     // Catch:{ all -> 0x2039 }
                r14 = r2
                g(r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x2039 }
                r4 = 0
                r2 = r2[r4]     // Catch:{ all -> 0x2039 }
                java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x2039 }
                java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x2039 }
                int r5 = android.graphics.Color.green(r4)     // Catch:{ all -> 0x2039 }
                byte r9 = (byte) r5     // Catch:{ all -> 0x2039 }
                int r4 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x2039 }
                int r4 = r4 >> 24
                int r4 = -r4
                int r4 = ~r4     // Catch:{ all -> 0x2039 }
                r5 = 300619356(0x11eb165c, float:3.7090243E-28)
                int r10 = r5 - r4
                int r4 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x2039 }
                r5 = 16
                int r4 = r4 >> r5
                short r11 = (short) r4     // Catch:{ all -> 0x2039 }
                int r4 = android.os.Process.myTid()     // Catch:{ all -> 0x2039 }
                int r4 = r4 >> 22
                int r4 = -r4
                int r4 = -r4
                int r4 = ~r4     // Catch:{ all -> 0x2039 }
                int r12 = -105 - r4
                r4 = 0
                int r5 = android.view.View.resolveSize(r4, r4)     // Catch:{ all -> 0x2039 }
                r4 = 1404426149(0x53b5d7a5, float:1.56201399E12)
                r7 = r5 | r4
                r13 = 1
                int r7 = r7 << r13
                r4 = r4 ^ r5
                int r4 = r7 - r4
                java.lang.Object[] r5 = new java.lang.Object[r13]     // Catch:{ all -> 0x2039 }
                r13 = r4
                r14 = r5
                g(r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x2039 }
                r4 = 0
                r5 = r5[r4]     // Catch:{ all -> 0x2039 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x2039 }
                r7 = 1
                java.lang.Class[] r9 = new java.lang.Class[r7]     // Catch:{ all -> 0x2039 }
                java.lang.Class<java.lang.String> r7 = java.lang.String.class
                r9[r4] = r7     // Catch:{ all -> 0x2039 }
                java.lang.reflect.Method r2 = r2.getMethod(r5, r9)     // Catch:{ all -> 0x2039 }
                r4 = r51
                java.lang.Object r2 = r2.invoke(r4, r6)     // Catch:{ all -> 0x2039 }
                if (r2 == 0) goto L_0x203c
                long r4 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x2039 }
                int r6 = (r4 > r23 ? 1 : (r4 == r23 ? 0 : -1))
                int r4 = -r6
                int r4 = -r4
                r5 = -1
                r6 = r4 ^ -1
                r5 = 1
                int r4 = r4 << r5
                int r6 = r6 + r4
                byte r9 = (byte) r6     // Catch:{ all -> 0x2039 }
                r4 = 0
                float r5 = android.util.TypedValue.complexToFloat(r4)     // Catch:{ all -> 0x2039 }
                r4 = 0
                int r5 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
                int r4 = -r5
                int r4 = ~r4     // Catch:{ all -> 0x2039 }
                r5 = 300619350(0x11eb1656, float:3.7090228E-28)
                int r10 = r5 - r4
                java.lang.String r4 = ""
                int r4 = android.view.KeyEvent.keyCodeFromString(r4)     // Catch:{ all -> 0x2039 }
                short r11 = (short) r4     // Catch:{ all -> 0x2039 }
                r4 = 0
                int r5 = android.graphics.Color.green(r4)     // Catch:{ all -> 0x2039 }
                int r4 = -r5
                r5 = r4 ^ -104(0xffffffffffffff98, float:NaN)
                r4 = r4 & -104(0xffffffffffffff98, float:NaN)
                r6 = 1
                int r4 = r4 << r6
                int r12 = r5 + r4
                r4 = 48
                char r5 = android.text.AndroidCharacter.getMirror(r4)     // Catch:{ all -> 0x2039 }
                int r4 = -r5
                r5 = 1404426213(0x53b5d7e5, float:1.56202238E12)
                r7 = r4 ^ r5
                r4 = r4 & r5
                int r4 = r4 << r6
                int r13 = r7 + r4
                java.lang.Object[] r4 = new java.lang.Object[r6]     // Catch:{ all -> 0x2039 }
                r14 = r4
                g(r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x2039 }
                r5 = 0
                r4 = r4[r5]     // Catch:{ all -> 0x2039 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x2039 }
                java.lang.Class r4 = java.lang.Class.forName(r4)     // Catch:{ all -> 0x2039 }
                float r6 = android.util.TypedValue.complexToFloat(r5)     // Catch:{ all -> 0x2039 }
                r5 = 0
                int r6 = (r6 > r5 ? 1 : (r6 == r5 ? 0 : -1))
                byte r9 = (byte) r6     // Catch:{ all -> 0x2039 }
                int r5 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x2039 }
                r6 = 16
                int r5 = r5 >> r6
                int r5 = -r5
                r6 = 300619357(0x11eb165d, float:3.7090245E-28)
                r7 = r5 & r6
                r5 = r5 | r6
                int r10 = r7 + r5
                java.lang.String r5 = ""
                int r5 = android.os.Process.getGidForName(r5)     // Catch:{ all -> 0x2039 }
                int r5 = -r5
                int r5 = ~r5     // Catch:{ all -> 0x2039 }
                r6 = -2
                int r5 = -2 - r5
                short r11 = (short) r5     // Catch:{ all -> 0x2039 }
                r5 = 0
                double r6 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r5)     // Catch:{ all -> 0x2039 }
                r12 = 0
                int r14 = (r6 > r12 ? 1 : (r6 == r12 ? 0 : -1))
                int r12 = r14 + -104
                java.lang.String r6 = ""
                java.lang.String r7 = ""
                int r6 = android.text.TextUtils.indexOf(r6, r7, r5, r5)     // Catch:{ all -> 0x2039 }
                int r5 = -r6
                int r5 = -r5
                r6 = 1404426202(0x53b5d7da, float:1.56202094E12)
                r7 = r5 & r6
                r5 = r5 | r6
                int r13 = r7 + r5
                r5 = 1
                java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x2039 }
                r14 = r6
                g(r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x2039 }
                r5 = 0
                r6 = r6[r5]     // Catch:{ all -> 0x2039 }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x2039 }
                r5 = 0
                java.lang.reflect.Method r4 = r4.getMethod(r6, r5)     // Catch:{ all -> 0x2039 }
                java.lang.Object r4 = r4.invoke(r2, r5)     // Catch:{ all -> 0x2039 }
                java.util.List r4 = (java.util.List) r4     // Catch:{ all -> 0x2039 }
                if (r4 == 0) goto L_0x203c
                java.util.Iterator r4 = r4.iterator()
            L_0x1cc5:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto L_0x203c
                java.lang.Object r5 = r4.next()
                r6 = 0
                int r7 = android.view.KeyEvent.getDeadChar(r6, r6)     // Catch:{ all -> 0x2039 }
                byte r9 = (byte) r7     // Catch:{ all -> 0x2039 }
                int r6 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x2039 }
                int r6 = r6 >> 8
                int r6 = -r6
                r7 = 300619351(0x11eb1657, float:3.709023E-28)
                r10 = r6 ^ r7
                r6 = r6 & r7
                r7 = 1
                int r6 = r6 << r7
                int r10 = r10 + r6
                java.lang.String r6 = ""
                r11 = 0
                r12 = 48
                int r6 = android.text.TextUtils.indexOf(r6, r12, r11)     // Catch:{ all -> 0x2039 }
                int r6 = -r6
                r11 = -1
                r12 = r6 ^ -1
                int r6 = r6 << r7
                int r12 = r12 + r6
                short r11 = (short) r12     // Catch:{ all -> 0x2039 }
                int r6 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x2039 }
                r12 = 16
                int r6 = r6 >> r12
                r12 = r6 | -104(0xffffffffffffff98, float:NaN)
                int r12 = r12 << r7
                r6 = r6 ^ -104(0xffffffffffffff98, float:NaN)
                int r12 = r12 - r6
                r6 = 0
                int r13 = android.view.View.resolveSize(r6, r6)     // Catch:{ all -> 0x2039 }
                int r6 = -r13
                int r6 = -r6
                r13 = 1404426217(0x53b5d7e9, float:1.5620229E12)
                r14 = r6 | r13
                int r14 = r14 << r7
                r6 = r6 ^ r13
                int r13 = r14 - r6
                java.lang.Object[] r6 = new java.lang.Object[r7]     // Catch:{ all -> 0x2039 }
                r14 = r6
                g(r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x2039 }
                r7 = 0
                r6 = r6[r7]     // Catch:{ all -> 0x2039 }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x2039 }
                java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x2039 }
                int r9 = android.os.Process.myTid()     // Catch:{ all -> 0x2039 }
                int r9 = r9 >> 22
                byte r9 = (byte) r9     // Catch:{ all -> 0x2039 }
                int r10 = android.os.Process.getThreadPriority(r7)     // Catch:{ all -> 0x2039 }
                r7 = 20
                r11 = r10 & 20
                r10 = r10 | r7
                int r11 = r11 + r10
                r7 = 6
                int r10 = r11 >> 6
                int r7 = -r10
                r10 = 300619357(0x11eb165d, float:3.7090245E-28)
                r11 = r7 ^ r10
                r7 = r7 & r10
                r10 = 1
                int r7 = r7 << r10
                int r34 = r11 + r7
                r7 = 0
                int r11 = android.graphics.Color.rgb(r7, r7, r7)     // Catch:{ all -> 0x2039 }
                int r11 = -r11
                r12 = -16777216(0xffffffffff000000, float:-1.7014118E38)
                r13 = r11 ^ r12
                r11 = r11 & r12
                int r11 = r11 << r10
                int r13 = r13 + r11
                short r11 = (short) r13     // Catch:{ all -> 0x2039 }
                int r12 = android.view.KeyEvent.normalizeMetaState(r7)     // Catch:{ all -> 0x2039 }
                r7 = r12 | -104(0xffffffffffffff98, float:NaN)
                int r7 = r7 << r10
                r12 = r12 ^ -104(0xffffffffffffff98, float:NaN)
                int r36 = r7 - r12
                int r7 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x2039 }
                r12 = 16
                int r7 = r7 >> r12
                int r7 = ~r7     // Catch:{ all -> 0x2039 }
                r12 = 1404426044(0x53b5d73c, float:1.56200023E12)
                int r37 = r12 - r7
                java.lang.Object[] r7 = new java.lang.Object[r10]     // Catch:{ all -> 0x2039 }
                r33 = r9
                r35 = r11
                r38 = r7
                g(r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x2039 }
                r9 = 0
                r7 = r7[r9]     // Catch:{ all -> 0x2039 }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ all -> 0x2039 }
                r9 = 0
                java.lang.reflect.Method r6 = r6.getMethod(r7, r9)     // Catch:{ all -> 0x2039 }
                java.lang.Object r5 = r6.invoke(r5, r9)     // Catch:{ all -> 0x2039 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x2039 }
                r6 = 1
                java.lang.Object[] r7 = new java.lang.Object[r6]     // Catch:{ all -> 0x2039 }
                r9 = 0
                r7[r9] = r5     // Catch:{ all -> 0x2039 }
                r9 = 48
                char r10 = android.text.AndroidCharacter.getMirror(r9)     // Catch:{ all -> 0x2039 }
                int r10 = -r10
                r11 = r10 | 48
                int r11 = r11 << r6
                r10 = r10 ^ r9
                int r11 = r11 - r10
                byte r9 = (byte) r11     // Catch:{ all -> 0x2039 }
                long r10 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x2039 }
                r12 = 300619352(0x11eb1658, float:3.7090233E-28)
                int r13 = (r10 > r23 ? 1 : (r10 == r23 ? 0 : -1))
                int r10 = -r13
                r11 = r10 ^ r12
                r10 = r10 & r12
                int r10 = r10 << r6
                int r34 = r11 + r10
                r10 = 0
                int r11 = android.graphics.ImageFormat.getBitsPerPixel(r10)     // Catch:{ all -> 0x2039 }
                r12 = r11 | 1
                int r12 = r12 << r6
                r11 = r11 ^ r6
                int r12 = r12 - r11
                short r6 = (short) r12     // Catch:{ all -> 0x2039 }
                int r11 = android.view.View.getDefaultSize(r10, r10)     // Catch:{ all -> 0x2039 }
                int r10 = com.facetec.sdk.C0473e.c.c()     // Catch:{ all -> 0x2039 }
                int r12 = r11 * 866
                r13 = 89856(0x15f00, float:1.25915E-40)
                r14 = r12 & r13
                r12 = r12 | r13
                int r14 = r14 + r12
                int r12 = ~r11     // Catch:{ all -> 0x2039 }
                int r13 = ~r10     // Catch:{ all -> 0x2039 }
                r29 = r12 ^ r13
                r12 = r12 & r13
                r12 = r29 | r12
                int r12 = ~r12     // Catch:{ all -> 0x2039 }
                r19 = 103(0x67, float:1.44E-43)
                r29 = r19 ^ r12
                r12 = r19 & r12
                r12 = r29 | r12
                int r12 = r12 * -865
                int r12 = -r12
                int r12 = -r12
                r29 = r14 | r12
                r17 = 1
                int r29 = r29 << 1
                r12 = r12 ^ r14
                int r29 = r29 - r12
                r12 = r11 ^ r10
                r14 = r11 & r10
                r12 = r12 | r14
                int r12 = ~r12     // Catch:{ all -> 0x2039 }
                int r12 = r12 * 865
                int r12 = r12 + r29
                int r10 = ~r10     // Catch:{ all -> 0x2039 }
                r14 = 103(0x67, float:1.44E-43)
                r10 = r10 | r14
                int r10 = ~r10     // Catch:{ all -> 0x2039 }
                r11 = r11 | r13
                int r11 = ~r11     // Catch:{ all -> 0x2039 }
                r13 = r10 ^ r11
                r10 = r10 & r11
                r10 = r10 | r13
                int r10 = r10 * 865
                int r36 = r10 + r12
                java.lang.String r10 = ""
                r11 = 48
                int r10 = android.text.TextUtils.indexOf(r10, r11)     // Catch:{ all -> 0x2039 }
                int r10 = -r10
                int r10 = ~r10     // Catch:{ all -> 0x2039 }
                r11 = 1404426163(0x53b5d7b3, float:1.56201583E12)
                int r37 = r11 - r10
                r10 = 1
                java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x2039 }
                r33 = r9
                r35 = r6
                r38 = r11
                g(r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x2039 }
                r6 = 0
                r9 = r11[r6]     // Catch:{ all -> 0x2039 }
                java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x2039 }
                java.lang.Class r6 = java.lang.Class.forName(r9)     // Catch:{ all -> 0x2039 }
                int r9 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x2039 }
                r10 = 16
                int r9 = r9 >> r10
                byte r9 = (byte) r9     // Catch:{ all -> 0x2039 }
                int r11 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x2039 }
                int r11 = r11 >> r10
                int r10 = -r11
                int r10 = -r10
                r11 = 300619359(0x11eb165f, float:3.709025E-28)
                r12 = r10 & r11
                r10 = r10 | r11
                int r34 = r12 + r10
                long r10 = android.os.SystemClock.currentThreadTimeMillis()     // Catch:{ all -> 0x2039 }
                r12 = -1
                int r14 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                int r10 = -r14
                int r10 = -r10
                r11 = -1
                r14 = r10 ^ -1
                r11 = 1
                int r10 = r10 << r11
                int r14 = r14 + r10
                short r10 = (short) r14     // Catch:{ all -> 0x2039 }
                r14 = 0
                int r12 = android.view.KeyEvent.normalizeMetaState(r14)     // Catch:{ all -> 0x2039 }
                int r12 = -r12
                r13 = r12 | -104(0xffffffffffffff98, float:NaN)
                int r13 = r13 << r11
                r12 = r12 ^ -104(0xffffffffffffff98, float:NaN)
                int r36 = r13 - r12
                long r12 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ all -> 0x2039 }
                r14 = 1404426247(0x53b5d807, float:1.56202684E12)
                int r15 = (r12 > r23 ? 1 : (r12 == r23 ? 0 : -1))
                int r12 = -r15
                r13 = r12 ^ r14
                r12 = r12 & r14
                int r12 = r12 << r11
                int r37 = r13 + r12
                java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x2039 }
                r33 = r9
                r35 = r10
                r38 = r12
                g(r33, r34, r35, r36, r37, r38)     // Catch:{ all -> 0x2039 }
                r9 = 0
                r10 = r12[r9]     // Catch:{ all -> 0x2039 }
                java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x2039 }
                r11 = 1
                java.lang.Class[] r12 = new java.lang.Class[r11]     // Catch:{ all -> 0x2039 }
                java.lang.Class<java.lang.String> r11 = java.lang.String.class
                r12[r9] = r11     // Catch:{ all -> 0x2039 }
                java.lang.reflect.Method r6 = r6.getMethod(r10, r12)     // Catch:{ all -> 0x2039 }
                java.lang.Object r6 = r6.invoke(r2, r7)     // Catch:{ all -> 0x2039 }
                java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ all -> 0x2039 }
                boolean r6 = r6.booleanValue()     // Catch:{ all -> 0x2039 }
                if (r6 == 0) goto L_0x202d
                int r6 = r5.length()
                r7 = 20
                if (r6 < r7) goto L_0x202d
                r6 = 0
            L_0x1e8f:
                int r9 = r5.length()
                r10 = r9 | -20
                r11 = 1
                int r10 = r10 << r11
                r9 = r9 ^ -20
                int r10 = r10 - r9
                if (r6 > r10) goto L_0x202d
                r9 = r6 | 20
                int r9 = r9 << r11
                r10 = r6 ^ 20
                int r9 = r9 - r10
                java.lang.String r7 = r5.substring(r6, r9)
                r9 = 2
                java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x0198 }
                r9 = 931995(0xe389b, float:1.306003E-39)
                java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0198 }
                r10[r11] = r9     // Catch:{ all -> 0x0198 }
                r9 = 0
                r10[r9] = r7     // Catch:{ all -> 0x0198 }
                r7 = 507135941(0x1e3a47c5, float:9.8616E-21)
                java.lang.Object r7 = com.facetec.sdk.jf.c((int) r7)     // Catch:{ all -> 0x0198 }
                if (r7 != 0) goto L_0x1f04
                int r7 = android.os.Process.getThreadPriority(r9)     // Catch:{ all -> 0x0198 }
                r9 = 20
                int r7 = r7 + r9
                r9 = 6
                int r7 = r7 >> r9
                int r33 = 24 - r7
                int r7 = android.os.Process.myTid()     // Catch:{ all -> 0x0198 }
                int r7 = r7 >> 22
                char r7 = (char) r7     // Catch:{ all -> 0x0198 }
                int r11 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x0198 }
                int r11 = r11 >> 8
                int r11 = 689 - r11
                r12 = 0
                byte r13 = (byte) r12     // Catch:{ all -> 0x0198 }
                byte r14 = (byte) r13     // Catch:{ all -> 0x0198 }
                byte r15 = (byte) r14     // Catch:{ all -> 0x0198 }
                r9 = 1
                java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0198 }
                h(r13, r14, r15, r12)     // Catch:{ all -> 0x0198 }
                r9 = 0
                r12 = r12[r9]     // Catch:{ all -> 0x0198 }
                r38 = r12
                java.lang.String r38 = (java.lang.String) r38     // Catch:{ all -> 0x0198 }
                r12 = 2
                java.lang.Class[] r13 = new java.lang.Class[r12]     // Catch:{ all -> 0x0198 }
                java.lang.Class<java.lang.String> r12 = java.lang.String.class
                r13[r9] = r12     // Catch:{ all -> 0x0198 }
                java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0198 }
                r12 = 1
                r13[r12] = r9     // Catch:{ all -> 0x0198 }
                r36 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                r37 = 0
                r34 = r7
                r35 = r11
                r39 = r13
                java.lang.Object r7 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)     // Catch:{ all -> 0x0198 }
            L_0x1f04:
                java.lang.reflect.Method r7 = (java.lang.reflect.Method) r7     // Catch:{ all -> 0x0198 }
                r9 = 0
                java.lang.Object r7 = r7.invoke(r9, r10)     // Catch:{ all -> 0x0198 }
                java.lang.Long r7 = (java.lang.Long) r7     // Catch:{ all -> 0x0198 }
                long r9 = r7.longValue()     // Catch:{ all -> 0x0198 }
                r7 = 929975117(0x376e4b4d, float:1.4203438E-5)
                long r11 = (long) r7
                r7 = 1824660045(0x6cc21a4d, float:1.8772465E27)
                int r7 = android.support.v4.media.session.h.i(r7)
                r13 = -523(0xfffffffffffffdf5, float:NaN)
                long r13 = (long) r13
                long r13 = r13 * r11
                r15 = 263(0x107, float:3.69E-43)
                r53 = r4
                r29 = r5
                long r4 = (long) r15
                long r4 = r4 * r9
                long r4 = r4 + r13
                r13 = 262(0x106, float:3.67E-43)
                long r13 = (long) r13
                r33 = r2
                r15 = -1
                long r2 = (long) r15
                long r34 = r11 ^ r2
                long r34 = r34 | r9
                long r34 = r34 ^ r2
                long r9 = r9 ^ r2
                long r11 = r11 | r9
                long r11 = r11 ^ r2
                long r36 = r34 | r11
                r38 = r6
                long r6 = (long) r7
                long r39 = r9 | r6
                long r39 = r39 ^ r2
                long r36 = r36 | r39
                long r36 = r36 * r13
                long r36 = r36 + r4
                r4 = -786(0xfffffffffffffcee, float:NaN)
                long r4 = (long) r4
                long r4 = r4 * r11
                long r4 = r4 + r36
                long r6 = r6 ^ r2
                long r6 = r6 | r9
                long r2 = r2 ^ r6
                long r2 = r2 | r34
                long r2 = r2 | r11
                long r13 = r13 * r2
                long r13 = r13 + r4
                r2 = 707672430(0x2a2e396e, float:1.547423E-13)
                long r2 = (long) r2
                long r13 = r13 + r2
                long r2 = r13 >> r27
                int r3 = (int) r2
                java.lang.Thread r2 = java.lang.Thread.currentThread()
                int r2 = r2.getPriority()
                r4 = 460427681(0x1b7191a1, float:1.9982108E-22)
                r5 = r4 | r2
                int r5 = ~r5
                r6 = 976798729(0x3a38c409, float:7.0482545E-4)
                r5 = r5 | r6
                int r5 = r5 * 56
                r7 = -1693559382(0xffffffff9b0e55aa, float:-1.1773644E-22)
                int r5 = r5 + r7
                int r2 = ~r2
                r2 = r2 | r6
                int r2 = ~r2
                r2 = r2 | r4
                int r2 = r2 * 56
                int r2 = r2 + r5
                r2 = r2 & r3
                int r3 = (int) r13
                r4 = -1380837572(0xffffffffadb2173c, float:-2.0246575E-11)
                r4 = r4 | r8
                int r4 = ~r4
                r5 = 56388838(0x35c6ce6, float:6.47772E-37)
                r5 = r5 | r4
                int r5 = r5 * -220
                r6 = -1097698977(0xffffffffbe92715f, float:-0.2860212)
                int r5 = r5 + r6
                r6 = 38561986(0x24c68c2, float:1.5017617E-37)
                r4 = r4 | r6
                r6 = 220(0xdc, float:3.08E-43)
                r7 = -712587290(0xffffffffd586c7e6, float:-1.85241394E13)
                int r4 = android.support.v4.media.session.h.k(r4, r6, r5, r7)
                r3 = r3 & r4
                r4 = r2 ^ r3
                r2 = r2 & r3
                r2 = r2 | r4
                r3 = 1245577864(0x4a3e0288, float:3113122.0)
                if (r2 != r3) goto L_0x201d
                r2 = 5
                java.lang.Object[] r3 = new java.lang.Object[r2]
                r2 = 1
                int[] r4 = new int[r2]
                r5 = 0
                r3[r5] = r4
                int[] r6 = new int[r2]
                r3[r2] = r6
                int[] r7 = new int[r2]
                r2 = 2
                r3[r2] = r7
                r2 = r8 & -71
                r9 = r1 & 70
                r2 = r2 | r9
                int[] r4 = (int[]) r4
                r4[r5] = r8
                int[] r6 = (int[]) r6
                r6[r5] = r2
                r2 = 0
                r3[r31] = r2
                r3[r30] = r2
                r2 = 1048335170(0x3e7c5342, float:0.24641135)
                r2 = r2 | r8
                int r2 = ~r2
                r4 = 8391713(0x800c21, float:1.1759295E-38)
                r2 = r2 | r4
                int r2 = r2 * -140
                r4 = -617402709(0xffffffffdb332eab, float:-5.0435333E16)
                int r2 = r2 + r4
                r4 = 1056726883(0x3efc5f63, float:0.49291524)
                r4 = r4 | r8
                int r4 = ~r4
                int r4 = r4 * 70
                int r4 = r4 + r2
                r2 = 42228835(0x2845c63, float:1.9448684E-37)
                r2 = r2 | r8
                int r2 = ~r2
                r5 = 1022889761(0x3cf80f21, float:0.030280652)
                r2 = r2 | r5
                int r2 = r2 * 70
                int r2 = r2 + r4
                r4 = 16
                r5 = r2 & 16
                r2 = r2 | r4
                int r5 = r5 + r2
                int r2 = -r5
                int r2 = -r2
                int r2 = ~r2
                r4 = r54
                int r2 = r4 - r2
                r5 = 1
                int r2 = r2 - r5
                int r5 = r2 << 13
                int r6 = ~r5
                r6 = r6 & r2
                int r2 = ~r2
                r2 = r2 & r5
                r2 = r2 | r6
                int r5 = r2 >>> 17
                r6 = r2 & r5
                int r6 = ~r6
                r2 = r2 | r5
                r2 = r2 & r6
                r5 = 5
                int r6 = r2 << 5
                int r5 = ~r6
                r5 = r5 & r2
                int r2 = ~r2
                r2 = r2 & r6
                r2 = r2 | r5
                int[] r7 = (int[]) r7
                r5 = 0
                r7[r5] = r2
            L_0x201a:
                r2 = 1
                goto L_0x2094
            L_0x201d:
                r4 = r54
                r2 = -1
                int r6 = r38 + 1
                r3 = r4
                r5 = r29
                r2 = r33
                r7 = 20
                r4 = r53
                goto L_0x1e8f
            L_0x202d:
                r33 = r2
                r53 = r4
                r4 = r3
                r3 = r4
                r2 = r33
                r4 = r53
                goto L_0x1cc5
            L_0x2039:
                r0 = move-exception
                r1 = r0
                goto L_0x209d
            L_0x203c:
                r4 = r3
                r2 = 5
                java.lang.Object[] r3 = new java.lang.Object[r2]
                r2 = 1
                int[] r5 = new int[r2]
                r6 = 0
                r3[r6] = r5
                int[] r7 = new int[r2]
                r3[r2] = r7
                int[] r9 = new int[r2]
                r2 = 2
                r3[r2] = r9
                int[] r5 = (int[]) r5
                r5[r6] = r8
                int[] r7 = (int[]) r7
                r7[r6] = r8
                r2 = 0
                r3[r31] = r2
                r3[r30] = r2
                int r2 = android.support.v4.media.session.h.h()
                r5 = 211225425(0xc970b51, float:2.3272045E-31)
                r2 = r2 | r5
                int r2 = ~r2
                r5 = 144050945(0x8960b01, float:9.030384E-34)
                r5 = r5 | r2
                int r5 = r5 * -196
                r6 = -1021518039(0xffffffffc31cdf29, float:-156.87172)
                int r5 = r5 + r6
                r6 = 67174480(0x4010050, float:1.516402E-36)
                r2 = r2 | r6
                r6 = 196(0xc4, float:2.75E-43)
                int r2 = android.support.v4.media.session.h.k(r2, r6, r5, r4)
                int r5 = r2 << 13
                int r6 = ~r5
                r6 = r6 & r2
                int r2 = ~r2
                r2 = r2 & r5
                r2 = r2 | r6
                int r5 = r2 >>> 17
                r2 = r2 ^ r5
                r5 = 5
                int r6 = r2 << 5
                r5 = r2 & r6
                int r5 = ~r5
                r2 = r2 | r6
                r2 = r2 & r5
                r5 = 2
                r6 = r3[r5]
                int[] r6 = (int[]) r6
                r5 = 0
                r6[r5] = r2
                goto L_0x201a
            L_0x2094:
                r6 = r3[r2]
                int[] r6 = (int[]) r6
                r2 = r6[r5]
                if (r2 == r8) goto L_0x20a6
                return r3
            L_0x209d:
                java.lang.Throwable r2 = r1.getCause()
                if (r2 == 0) goto L_0x20a4
                throw r2
            L_0x20a4:
                throw r1
            L_0x20a5:
                r4 = r3
            L_0x20a6:
                long r2 = android.os.Process.getElapsedCpuTime()
                int r5 = (r2 > r23 ? 1 : (r2 == r23 ? 0 : -1))
                int r2 = -r5
                int r2 = ~r2
                r3 = 0
                int r10 = 0 - r2
                byte r2 = (byte) r10
                int r5 = android.view.ViewConfiguration.getFadingEdgeLength()
                r6 = 16
                int r5 = r5 >> r6
                int r5 = -r5
                int r5 = -r5
                int r5 = ~r5
                r6 = 300619300(0x11eb1624, float:3.7090108E-28)
                int r34 = r6 - r5
                int r5 = android.graphics.Color.argb(r3, r3, r3, r3)
                short r5 = (short) r5
                int r6 = android.view.Gravity.getAbsoluteGravity(r3, r3)
                int r36 = r6 + -104
                java.lang.String r3 = ""
                int r3 = android.text.TextUtils.getTrimmedLength(r3)
                int r3 = -r3
                int r3 = ~r3
                r6 = 1404425931(0x53b5d6cb, float:1.56198542E12)
                int r37 = r6 - r3
                r3 = 1
                java.lang.Object[] r6 = new java.lang.Object[r3]
                r33 = r2
                r35 = r5
                r38 = r6
                g(r33, r34, r35, r36, r37, r38)
                r2 = 0
                r5 = r6[r2]
                java.lang.String r5 = (java.lang.String) r5
                java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch:{ all -> 0x0198 }
                r6[r2] = r5     // Catch:{ all -> 0x0198 }
                r2 = 438109553(0x1a1d0571, float:3.2471235E-23)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0198 }
                if (r2 != 0) goto L_0x213b
                int r2 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x0198 }
                r3 = 16
                int r2 = r2 >> r3
                int r33 = r2 + 23
                float r2 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0198 }
                r3 = 0
                int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
                int r2 = r2 + 24218
                char r2 = (char) r2     // Catch:{ all -> 0x0198 }
                float r5 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x0198 }
                int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                int r3 = 2020 - r5
                r5 = 0
                byte r7 = (byte) r5     // Catch:{ all -> 0x0198 }
                r9 = 1
                int r10 = r7 + 1
                byte r10 = (byte) r10     // Catch:{ all -> 0x0198 }
                int r11 = r10 + -1
                byte r11 = (byte) r11     // Catch:{ all -> 0x0198 }
                java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0198 }
                h(r7, r10, r11, r12)     // Catch:{ all -> 0x0198 }
                r7 = r12[r5]     // Catch:{ all -> 0x0198 }
                r38 = r7
                java.lang.String r38 = (java.lang.String) r38     // Catch:{ all -> 0x0198 }
                java.lang.Class[] r7 = new java.lang.Class[r9]     // Catch:{ all -> 0x0198 }
                java.lang.Class<java.lang.String> r9 = java.lang.String.class
                r7[r5] = r9     // Catch:{ all -> 0x0198 }
                r36 = -897171105(0xffffffffca86415f, float:-4399279.5)
                r37 = 0
                r34 = r2
                r35 = r3
                r39 = r7
                java.lang.Object r2 = com.facetec.sdk.jf.c(r33, r34, r35, r36, r37, r38, r39)     // Catch:{ all -> 0x0198 }
            L_0x213b:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0198 }
                r3 = 0
                java.lang.Object r2 = r2.invoke(r3, r6)     // Catch:{ all -> 0x0198 }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0198 }
                long r2 = r2.longValue()     // Catch:{ all -> 0x0198 }
                r5 = 1357128727(0x50e42417, float:3.06205635E10)
                long r5 = (long) r5
                r7 = -711(0xfffffffffffffd39, float:NaN)
                long r9 = (long) r7
                long r9 = r9 * r5
                r7 = 713(0x2c9, float:9.99E-43)
                long r11 = (long) r7
                long r11 = r11 * r2
                long r11 = r11 + r9
                r7 = -712(0xfffffffffffffd38, float:NaN)
                long r9 = (long) r7
                r7 = -1
                long r13 = (long) r7
                long r18 = r2 ^ r13
                long r21 = r18 | r5
                long r21 = r21 ^ r13
                r7 = r1
                r33 = r2
                long r1 = (long) r8
                long r35 = r1 ^ r13
                long r37 = r35 | r5
                long r37 = r37 ^ r13
                long r21 = r21 | r37
                long r21 = r21 * r9
                long r21 = r21 + r11
                long r11 = r18 | r35
                long r11 = r11 | r5
                long r11 = r11 ^ r13
                long r5 = r5 | r33
                long r5 = r5 | r1
                long r5 = r5 ^ r13
                long r5 = r5 | r11
                long r9 = r9 * r5
                long r9 = r9 + r21
                r3 = 712(0x2c8, float:9.98E-43)
                long r5 = (long) r3
                long r11 = r18 | r37
                long r5 = r5 * r11
                long r5 = r5 + r9
                r3 = -1655237355(0xffffffff9d571515, float:-2.8465912E-21)
                long r9 = (long) r3
                long r5 = r5 + r9
                long r9 = r5 >> r27
                int r3 = (int) r9
                r9 = 685386603(0x28da2b6b, float:2.4221691E-14)
                r9 = r9 | r8
                int r9 = ~r9
                r10 = 2122613014(0x7e848116, float:8.806417E37)
                r9 = r9 | r10
                int r9 = r9 * -366
                r10 = 1343844930(0x50197242, float:1.02976082E10)
                int r9 = r9 + r10
                r10 = 2128522111(0x7edeab7f, float:1.4798954E38)
                r10 = r10 | r8
                int r10 = ~r10
                r11 = 679477506(0x28800102, float:1.4211292E-14)
                r10 = r10 | r11
                int r10 = r10 * 366
                int r10 = r10 + r9
                r3 = r3 & r10
                int r6 = (int) r5
                java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
                long r9 = r5.freeMemory()
                int r5 = (int) r9
                int r9 = ~r5
                r10 = 295796993(0x11a18101, float:2.5480826E-28)
                r10 = r10 | r9
                int r10 = r10 * -192
                r11 = 1788176917(0x6a956a15, float:9.031545E25)
                int r10 = r10 + r11
                r11 = 832694605(0x31a1e94d, float:4.71224E-9)
                r11 = r11 | r9
                int r11 = ~r11
                r12 = -900328798(0xffffffffca5612a2, float:-3507368.5)
                r11 = r11 | r12
                int r11 = r11 * -384
                int r11 = r11 + r10
                r10 = 900328797(0x35a9ed5d, float:1.2660563E-6)
                r10 = r10 | r5
                int r10 = ~r10
                r12 = -67634193(0xfffffffffbf7fbef, float:-2.5752143E36)
                r9 = r9 | r12
                int r9 = ~r9
                r9 = r9 | r10
                r10 = -536897613(0xffffffffdfff97b3, float:-3.6834772E19)
                r5 = r5 | r10
                int r5 = ~r5
                r5 = r5 | r9
                int r5 = r5 * 192
                int r5 = r5 + r11
                r5 = r5 & r6
                r3 = r3 | r5
                if (r3 == 0) goto L_0x2261
                r3 = 5
                java.lang.Object[] r5 = new java.lang.Object[r3]
                r3 = 1
                int[] r6 = new int[r3]
                r9 = 0
                r5[r9] = r6
                int[] r10 = new int[r3]
                r5[r3] = r10
                int[] r11 = new int[r3]
                r3 = 2
                r5[r3] = r11
                r3 = r8 & -51
                r11 = r7 & 50
                r3 = r3 | r11
                int[] r6 = (int[]) r6
                r6[r9] = r8
                int[] r10 = (int[]) r10
                r10[r9] = r3
                r3 = 0
                r5[r31] = r3
                r5[r30] = r3
                int r3 = android.os.Process.myPid()
                r6 = -486306738(0xffffffffe3038c4e, float:-2.4266335E21)
                r9 = r6 | r3
                int r9 = ~r9
                r10 = 418922497(0x18f84001, float:6.4171125E-24)
                r9 = r9 | r10
                r10 = 604257268(0x24043bf4, float:2.867372E-17)
                r10 = r10 | r3
                int r10 = ~r10
                r9 = r9 | r10
                int r9 = r9 * -754
                r10 = -1944790449(0xffffffff8c14da4f, float:-1.14672E-31)
                int r9 = r9 + r10
                r10 = -418922498(0xffffffffe707bffe, float:-6.410611E23)
                r10 = r10 | r3
                int r10 = ~r10
                int r3 = ~r3
                r11 = 1023179765(0x3cfc7bf5, float:0.030820826)
                r11 = r11 | r3
                int r11 = ~r11
                r10 = r10 | r11
                int r10 = r10 * -754
                int r10 = r10 + r9
                r9 = 754(0x2f2, float:1.057E-42)
                r3 = r3 | r6
                r6 = -16
                int r3 = android.support.v4.media.session.h.z(r3, r9, r10, r6)
                r6 = r4 | r3
                r9 = 1
                int r6 = r6 << r9
                r3 = r3 ^ r4
                int r6 = r6 - r3
                int r3 = r6 << 13
                int r9 = ~r3
                r9 = r9 & r6
                int r6 = ~r6
                r3 = r3 & r6
                r3 = r3 | r9
                int r6 = r3 >>> 17
                r9 = r3 & r6
                int r9 = ~r9
                r3 = r3 | r6
                r3 = r3 & r9
                r6 = 5
                int r9 = r3 << 5
                r10 = r3 & r9
                int r10 = ~r10
                r3 = r3 | r9
                r3 = r3 & r10
                r9 = 2
                r10 = r5[r9]
                int[] r10 = (int[]) r10
                r11 = 0
                r10[r11] = r3
                r3 = 1
                r6 = 0
                goto L_0x22c9
            L_0x2261:
                r6 = 5
                r9 = 2
                r11 = 0
                java.lang.Object[] r5 = new java.lang.Object[r6]
                r3 = 1
                int[] r6 = new int[r3]
                r5[r11] = r6
                int[] r10 = new int[r3]
                r5[r3] = r10
                int[] r12 = new int[r3]
                r5[r9] = r12
                int[] r6 = (int[]) r6
                r6[r11] = r8
                int[] r10 = (int[]) r10
                r10[r11] = r8
                r3 = 0
                r5[r31] = r3
                r5[r30] = r3
                r3 = -386670576(0xffffffffe8f3e010, float:-9.213346E24)
                r3 = r3 | r7
                r6 = -369627210(0xffffffffe9f7efb6, float:-3.7467085E25)
                r6 = r6 | r7
                int r6 = ~r6
                r9 = -703893431(0xffffffffd60b7049, float:-3.8328594E13)
                r9 = r9 | r7
                r10 = -686850065(0xffffffffd70f7fef, float:-1.57779633E14)
                r10 = r10 | r7
                int r10 = ~r10
                r6 = r6 | r10
                int r6 = r6 * -184
                r10 = -2004717299(0xffffffff8882710d, float:-7.8506685E-34)
                int r6 = r6 + r10
                r10 = 17043366(0x1040fa6, float:2.4255798E-38)
                int r3 = ~r3
                r3 = r3 | r10
                int r9 = ~r9
                r3 = r3 | r9
                r9 = 184(0xb8, float:2.58E-43)
                r10 = -40698040(0xfffffffffd92ff48, float:-2.4424098E37)
                int r3 = android.support.v4.media.session.h.k(r3, r9, r6, r10)
                int r3 = -r3
                int r3 = -r3
                r6 = r4 ^ r3
                r3 = r3 & r4
                r9 = 1
                int r3 = r3 << r9
                int r6 = r6 + r3
                int r3 = r6 << 13
                r9 = r6 & r3
                int r9 = ~r9
                r3 = r3 | r6
                r3 = r3 & r9
                int r6 = r3 >>> 17
                r3 = r3 ^ r6
                r6 = 5
                int r9 = r3 << 5
                int r6 = ~r9
                r6 = r6 & r3
                int r3 = ~r3
                r3 = r3 & r9
                r3 = r3 | r6
                int[] r12 = (int[]) r12
                r6 = 0
                r12[r6] = r3
                r3 = 1
            L_0x22c9:
                r9 = r5[r3]
                int[] r9 = (int[]) r9
                r3 = r9[r6]
                if (r3 == r8) goto L_0x22d2
                return r5
            L_0x22d2:
                int r3 = android.view.ViewConfiguration.getKeyRepeatDelay()
                r5 = 16
                int r3 = r3 >> r5
                r5 = 20
                r6 = r3 & 20
                r3 = r3 | r5
                int r37 = r6 + r3
                int r3 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r3 = (byte) r3
                int r39 = 19 - r3
                r3 = 0
                long r5 = android.widget.ExpandableListView.getPackedPositionForChild(r3, r3)
                r38 = 0
                int r3 = (r5 > r23 ? 1 : (r5 == r23 ? 0 : -1))
                int r3 = 167 - r3
                java.lang.String r41 = "￉\r\u0013\r\u000e￿\u0007￉\u0010\n\u0002\t\b￿￹\r\n￻�￿"
                r5 = 1
                java.lang.Object[] r6 = new java.lang.Object[r5]
                r40 = r3
                r42 = r6
                f(r37, r38, r39, r40, r41, r42)
                r3 = 0
                r6 = r6[r3]
                java.lang.String r6 = (java.lang.String) r6
                java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x0198 }
                r9[r3] = r6     // Catch:{ all -> 0x0198 }
                r5 = 438109553(0x1a1d0571, float:3.2471235E-23)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0198 }
                if (r5 != 0) goto L_0x2351
                int r5 = android.graphics.drawable.Drawable.resolveOpacity(r3, r3)     // Catch:{ all -> 0x0198 }
                int r37 = 23 - r5
                int r3 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x0198 }
                r5 = 16
                int r3 = r3 >> r5
                int r3 = r3 + 24219
                char r3 = (char) r3     // Catch:{ all -> 0x0198 }
                int r6 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0198 }
                int r6 = r6 >> r5
                int r5 = 2019 - r6
                r6 = 0
                byte r10 = (byte) r6     // Catch:{ all -> 0x0198 }
                r11 = 1
                int r12 = r10 + 1
                byte r12 = (byte) r12     // Catch:{ all -> 0x0198 }
                int r15 = r12 + -1
                byte r15 = (byte) r15     // Catch:{ all -> 0x0198 }
                java.lang.Object[] r6 = new java.lang.Object[r11]     // Catch:{ all -> 0x0198 }
                h(r10, r12, r15, r6)     // Catch:{ all -> 0x0198 }
                r10 = 0
                r6 = r6[r10]     // Catch:{ all -> 0x0198 }
                r42 = r6
                java.lang.String r42 = (java.lang.String) r42     // Catch:{ all -> 0x0198 }
                java.lang.Class[] r6 = new java.lang.Class[r11]     // Catch:{ all -> 0x0198 }
                java.lang.Class<java.lang.String> r11 = java.lang.String.class
                r6[r10] = r11     // Catch:{ all -> 0x0198 }
                r40 = -897171105(0xffffffffca86415f, float:-4399279.5)
                r41 = 0
                r38 = r3
                r39 = r5
                r43 = r6
                java.lang.Object r5 = com.facetec.sdk.jf.c(r37, r38, r39, r40, r41, r42, r43)     // Catch:{ all -> 0x0198 }
            L_0x2351:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x0198 }
                r3 = 0
                java.lang.Object r5 = r5.invoke(r3, r9)     // Catch:{ all -> 0x0198 }
                java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x0198 }
                long r5 = r5.longValue()     // Catch:{ all -> 0x0198 }
                r3 = -210855882(0xfffffffff36e9836, float:-1.890341E31)
                long r9 = (long) r3
                java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
                long r11 = r3.maxMemory()
                int r3 = (int) r11
                r11 = 522(0x20a, float:7.31E-43)
                long r11 = (long) r11
                long r11 = r11 * r9
                r15 = -520(0xfffffffffffffdf8, float:NaN)
                r18 = r1
                long r1 = (long) r15
                long r1 = r1 * r5
                long r1 = r1 + r11
                r11 = -1042(0xfffffffffffffbee, float:NaN)
                long r11 = (long) r11
                long r3 = (long) r3
                long r21 = r3 ^ r13
                long r28 = r21 | r5
                long r28 = r28 ^ r13
                long r28 = r9 | r28
                long r11 = r11 * r28
                long r11 = r11 + r1
                r1 = 521(0x209, float:7.3E-43)
                long r1 = (long) r1
                long r25 = r5 | r3
                long r25 = r25 * r1
                long r25 = r25 + r11
                long r11 = r9 ^ r13
                long r28 = r5 ^ r13
                long r28 = r11 | r28
                long r28 = r28 ^ r13
                long r3 = r3 | r11
                long r3 = r3 ^ r13
                long r3 = r28 | r3
                long r9 = r21 | r9
                long r5 = r5 | r9
                long r5 = r5 ^ r13
                long r3 = r3 | r5
                long r1 = r1 * r3
                long r1 = r1 + r25
                r3 = -87252746(0xfffffffffacca0f6, float:-5.312466E35)
                long r3 = (long) r3
                long r1 = r1 + r3
                long r3 = r1 >> r27
                int r4 = (int) r3
                long r5 = android.os.SystemClock.uptimeMillis()
                int r3 = (int) r5
                int r5 = ~r3
                r6 = 599777041(0x23bfdf11, float:2.0802734E-17)
                r6 = r6 | r5
                int r6 = ~r6
                r9 = -2080374718(0xffffffff84000042, float:-1.5046446E-36)
                r6 = r6 | r9
                r9 = 2037003452(0x796a34bc, float:7.600419E34)
                r9 = r9 | r5
                int r9 = ~r9
                r6 = r6 | r9
                r9 = -556405777(0xffffffffded5ebef, float:-7.7073385E18)
                r3 = r3 | r9
                int r3 = ~r3
                r3 = r3 | r6
                int r3 = r3 * 590
                r9 = 514896102(0x1eb0b0e6, float:1.8707888E-20)
                int r3 = r3 + r9
                int r6 = r6 * -1180
                int r6 = r6 + r3
                r3 = -2037003453(0xffffffff8695cb43, float:-5.6346237E-35)
                r3 = r3 | r5
                int r3 = ~r3
                r9 = -599777042(0xffffffffdc4020ee, float:-2.16317608E17)
                r5 = r5 | r9
                int r5 = ~r5
                r3 = r3 | r5
                int r3 = r3 * 590
                int r3 = r3 + r6
                r3 = r3 & r4
                int r2 = (int) r1
                java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
                long r4 = r1.maxMemory()
                int r1 = (int) r4
                r4 = 994925288(0x3b4d5ae8, float:0.0031334702)
                r4 = r4 | r1
                int r4 = ~r4
                r5 = 1089537(0x10a001, float:1.526767E-39)
                r4 = r4 | r5
                int r4 = r4 * -566
                r5 = -820548469(0xffffffffcf176c8b, float:-2.54047309E9)
                int r4 = r4 + r5
                r5 = 996014825(0x3b5dfae9, float:0.0033871478)
                r1 = r1 | r5
                int r1 = ~r1
                int r1 = r1 * 566
                int r1 = r1 + r4
                r1 = r1 & r2
                r1 = r1 | r3
                if (r1 == 0) goto L_0x24bd
                r1 = 5
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r1 = 1
                int[] r3 = new int[r1]
                r4 = 0
                r2[r4] = r3
                int[] r4 = new int[r1]
                r2[r1] = r4
                int[] r5 = new int[r1]
                r1 = 2
                r2[r1] = r5
                r1 = r8 & 60
                int r1 = ~r1
                r5 = r8 | 60
                r1 = r1 & r5
                int[] r3 = (int[]) r3
                r5 = 0
                r3[r5] = r8
                int[] r4 = (int[]) r4
                r4[r5] = r1
                r1 = 0
                r2[r31] = r1
                r2[r30] = r1
                r1 = -472085758(0xffffffffe3dc8b02, float:-8.1366005E21)
                r3 = r1 | r7
                int r3 = ~r3
                r4 = 618478248(0x24dd3aa8, float:9.594284E-17)
                r3 = r3 | r4
                int r3 = r3 * -90
                r5 = -1373663322(0xffffffffae1f8fa6, float:-3.628E-11)
                int r3 = r3 + r5
                r5 = r1 | r8
                int r5 = ~r5
                r6 = -1023377150(0xffffffffc3008102, float:-128.50394)
                r5 = r5 | r6
                int r5 = r5 * -45
                int r5 = r5 + r3
                r3 = -618478249(0xffffffffdb22c557, float:-4.5815924E16)
                r3 = r3 | r8
                int r3 = ~r3
                r1 = r1 | r3
                r3 = r7 | r4
                int r3 = ~r3
                r1 = r1 | r3
                r3 = 45
                r4 = -16
                int r1 = android.support.v4.media.session.h.z(r1, r3, r5, r4)
                int r3 = com.facetec.sdk.ps.e()
                int r4 = r1 * -518
                r5 = r54
                int r6 = r5 * -518
                int r6 = -r6
                int r6 = -r6
                r9 = r4 ^ r6
                r4 = r4 & r6
                r6 = 1
                int r4 = r4 << r6
                int r9 = r9 + r4
                int r4 = ~r1
                int r6 = ~r3
                r10 = r4 ^ r6
                r4 = r4 & r6
                r4 = r4 | r10
                int r6 = ~r4
                r6 = r6 | r5
                int r6 = r6 * 519
                int r6 = -r6
                int r6 = -r6
                r10 = r9 | r6
                r11 = 1
                int r10 = r10 << r11
                r6 = r6 ^ r9
                int r10 = r10 - r6
                r6 = r4 ^ r5
                r4 = r4 & r5
                r4 = r4 | r6
                int r4 = ~r4
                r6 = r1 ^ r5
                r9 = r1 & r5
                r6 = r6 | r9
                r9 = r6 ^ r3
                r6 = r6 & r3
                r6 = r6 | r9
                int r6 = ~r6
                r4 = r4 | r6
                int r4 = r4 * -519
                int r4 = -r4
                int r4 = -r4
                r6 = r10 ^ r4
                r4 = r4 & r10
                r9 = 1
                int r4 = r4 << r9
                int r6 = r6 + r4
                r4 = r5 ^ r3
                r3 = r3 & r5
                r3 = r3 | r4
                int r3 = ~r3
                r4 = r1 ^ r3
                r1 = r1 & r3
                r1 = r1 | r4
                int r1 = r1 * 519
                int r1 = ~r1
                int r6 = r6 - r1
                r1 = 1
                int r6 = r6 - r1
                int r1 = r6 << 13
                int r3 = ~r1
                r3 = r3 & r6
                int r4 = ~r6
                r1 = r1 & r4
                r1 = r1 | r3
                int r3 = r1 >>> 17
                r1 = r1 ^ r3
                r3 = 5
                int r4 = r1 << 5
                r1 = r1 ^ r4
                r4 = 2
                r6 = r2[r4]
                int[] r6 = (int[]) r6
                r9 = 0
                r6[r9] = r1
                r1 = 1
                r3 = 0
                goto L_0x2514
            L_0x24bd:
                r5 = r54
                r3 = 5
                r4 = 2
                r9 = 0
                java.lang.Object[] r2 = new java.lang.Object[r3]
                r1 = 1
                int[] r3 = new int[r1]
                r2[r9] = r3
                int[] r6 = new int[r1]
                r2[r1] = r6
                int[] r10 = new int[r1]
                r2[r4] = r10
                int[] r3 = (int[]) r3
                r3[r9] = r8
                int[] r6 = (int[]) r6
                r6[r9] = r8
                r1 = 0
                r2[r31] = r1
                r2[r30] = r1
                r1 = 1023405941(0x3cffef75, float:0.031242112)
                r3 = r1 | r8
                int r3 = ~r3
                r4 = 67158064(0x400c030, float:1.5134576E-36)
                r3 = r3 | r4
                int r3 = r3 * -756
                r4 = -278325279(0xffffffffef6917e1, float:-7.2138875E28)
                int r3 = r3 + r4
                r1 = r1 | r7
                int r1 = r1 * 756
                int r1 = r1 + r3
                r3 = r5 | r1
                r4 = 1
                int r3 = r3 << r4
                r1 = r1 ^ r5
                int r3 = r3 - r1
                int r1 = r3 << 13
                int r4 = ~r1
                r4 = r4 & r3
                int r3 = ~r3
                r1 = r1 & r3
                r1 = r1 | r4
                int r3 = r1 >>> 17
                r4 = r1 & r3
                int r4 = ~r4
                r1 = r1 | r3
                r1 = r1 & r4
                r3 = 5
                int r4 = r1 << 5
                r3 = r1 & r4
                int r3 = ~r3
                r1 = r1 | r4
                r1 = r1 & r3
                int[] r10 = (int[]) r10
                r3 = 0
                r10[r3] = r1
                r1 = 1
            L_0x2514:
                r4 = r2[r1]
                int[] r4 = (int[]) r4
                r1 = r4[r3]
                if (r1 == r8) goto L_0x251d
                return r2
            L_0x251d:
                int r1 = android.view.KeyEvent.getModifierMetaStateMask()
                byte r1 = (byte) r1
                int r1 = -r1
                int r1 = -r1
                int r1 = ~r1
                int r10 = 0 - r1
                byte r1 = (byte) r10
                r2 = 300619301(0x11eb1625, float:3.709011E-28)
                int r4 = android.graphics.Color.argb(r3, r3, r3, r3)
                int r38 = r2 - r4
                int r2 = android.graphics.Color.red(r3)
                short r2 = (short) r2
                int r3 = android.widget.ExpandableListView.getPackedPositionType(r23)
                int r40 = r3 + -104
                r3 = 0
                float r4 = android.graphics.PointF.length(r3, r3)
                r6 = 1404425944(0x53b5d6d8, float:1.56198712E12)
                int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
                int r3 = -r3
                r4 = r3 ^ r6
                r3 = r3 & r6
                r6 = 1
                int r3 = r3 << r6
                int r41 = r4 + r3
                java.lang.Object[] r3 = new java.lang.Object[r6]
                r37 = r1
                r39 = r2
                r42 = r3
                g(r37, r38, r39, r40, r41, r42)
                r1 = 0
                r2 = r3[r1]
                java.lang.String r2 = (java.lang.String) r2
                java.lang.Object[] r3 = new java.lang.Object[r6]     // Catch:{ all -> 0x0198 }
                r3[r1] = r2     // Catch:{ all -> 0x0198 }
                r2 = 649460466(0x26b5faf2, float:1.2627417E-15)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0198 }
                if (r2 != 0) goto L_0x25b0
                int r2 = android.graphics.Color.rgb(r1, r1, r1)     // Catch:{ all -> 0x0198 }
                r1 = 16777239(0x1000017, float:2.3509951E-38)
                int r20 = r2 + r1
                int r1 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x0198 }
                r2 = 16
                int r1 = r1 >> r2
                int r1 = 24219 - r1
                char r1 = (char) r1     // Catch:{ all -> 0x0198 }
                java.lang.String r2 = ""
                int r2 = android.os.Process.getGidForName(r2)     // Catch:{ all -> 0x0198 }
                int r2 = 2018 - r2
                r4 = 0
                byte r6 = (byte) r4     // Catch:{ all -> 0x0198 }
                r9 = 2
                int r10 = r6 + 2
                byte r10 = (byte) r10     // Catch:{ all -> 0x0198 }
                int r11 = r10 + -2
                byte r9 = (byte) r11     // Catch:{ all -> 0x0198 }
                r11 = 1
                java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0198 }
                h(r6, r10, r9, r12)     // Catch:{ all -> 0x0198 }
                r6 = r12[r4]     // Catch:{ all -> 0x0198 }
                r25 = r6
                java.lang.String r25 = (java.lang.String) r25     // Catch:{ all -> 0x0198 }
                java.lang.Class[] r6 = new java.lang.Class[r11]     // Catch:{ all -> 0x0198 }
                java.lang.Class<java.lang.String> r9 = java.lang.String.class
                r6[r4] = r9     // Catch:{ all -> 0x0198 }
                r23 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                r24 = 0
                r21 = r1
                r22 = r2
                r26 = r6
                java.lang.Object r2 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x0198 }
            L_0x25b0:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0198 }
                r1 = 0
                java.lang.Object r2 = r2.invoke(r1, r3)     // Catch:{ all -> 0x0198 }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0198 }
                long r1 = r2.longValue()     // Catch:{ all -> 0x0198 }
                r3 = -298884222(0xffffffffee2f6382, float:-1.3570044E28)
                long r3 = (long) r3
                java.lang.Runtime r6 = java.lang.Runtime.getRuntime()
                long r9 = r6.freeMemory()
                int r6 = (int) r9
                r9 = -523(0xfffffffffffffdf5, float:NaN)
                long r9 = (long) r9
                long r9 = r9 * r3
                r11 = 263(0x107, float:3.69E-43)
                long r11 = (long) r11
                long r11 = r11 * r1
                long r11 = r11 + r9
                r9 = 262(0x106, float:3.67E-43)
                long r9 = (long) r9
                long r20 = r3 ^ r13
                long r20 = r20 | r1
                long r20 = r20 ^ r13
                long r1 = r1 ^ r13
                long r3 = r3 | r1
                long r3 = r3 ^ r13
                long r22 = r20 | r3
                long r5 = (long) r6
                long r24 = r1 | r5
                long r24 = r24 ^ r13
                long r22 = r22 | r24
                long r22 = r22 * r9
                long r22 = r22 + r11
                r11 = -786(0xfffffffffffffcee, float:NaN)
                long r11 = (long) r11
                long r11 = r11 * r3
                long r11 = r11 + r22
                long r5 = r5 ^ r13
                long r1 = r1 | r5
                long r1 = r1 ^ r13
                long r1 = r1 | r20
                long r1 = r1 | r3
                long r9 = r9 * r1
                long r9 = r9 + r11
                r1 = -567616758(0xffffffffde2adb0a, float:-3.07786125E18)
                long r1 = (long) r1
                long r9 = r9 + r1
                long r1 = r9 >> r27
                int r2 = (int) r1
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                int r1 = r1.getPriority()
                r3 = 1745459271(0x68099847, float:2.599093E24)
                r4 = r3 | r1
                int r4 = ~r4
                r5 = 308232860(0x125f429c, float:7.0448495E-28)
                r4 = r4 | r5
                int r4 = r4 * -465
                r6 = -1042865431(0xffffffffc1d722e9, float:-26.892046)
                int r4 = r4 + r6
                r5 = r5 | r1
                int r5 = ~r5
                r3 = r3 | r5
                int r3 = r3 * 930
                int r3 = r3 + r4
                r4 = 2053102303(0x7a5fdadf, float:2.9058036E35)
                r1 = r1 | r4
                int r1 = r1 * 465
                int r1 = r1 + r3
                r1 = r1 & r2
                int r2 = (int) r9
                r3 = 2081468591(0x7c10b0af, float:3.0050973E36)
                r4 = r3 | r7
                int r4 = ~r4
                int r4 = r4 * 979
                r5 = -141070460(0xfffffffff7976f84, float:-6.142958E33)
                int r4 = r4 + r5
                r5 = 644242181(0x26665b05, float:7.9920634E-16)
                r6 = r5 | r8
                int r6 = r6 * -979
                int r6 = r6 + r4
                r3 = r3 | r8
                int r3 = ~r3
                r4 = r7 | r5
                int r4 = ~r4
                r3 = r3 | r4
                int r3 = r3 * 979
                int r3 = r3 + r6
                r2 = r2 & r3
                r1 = r1 | r2
                if (r1 == 0) goto L_0x2726
                r1 = 5
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r1 = 1
                int[] r3 = new int[r1]
                r4 = 0
                r2[r4] = r3
                int[] r4 = new int[r1]
                r2[r1] = r4
                int[] r5 = new int[r1]
                r1 = 2
                r2[r1] = r5
                r1 = r8 & 80
                int r1 = ~r1
                r5 = r8 | 80
                r1 = r1 & r5
                int[] r3 = (int[]) r3
                r5 = 0
                r3[r5] = r8
                int[] r4 = (int[]) r4
                r4[r5] = r1
                r1 = 0
                r2[r31] = r1
                r2[r30] = r1
                int r1 = android.support.v4.media.session.h.h()
                r3 = -1056853914(0xffffffffc101b066, float:-8.105566)
                r3 = r3 | r1
                int r3 = r3 * 376
                r4 = -939608755(0xffffffffc7feb54d, float:-130410.6)
                int r3 = r3 + r4
                int r4 = ~r1
                r5 = 118701582(0x7133e0e, float:1.1077287E-34)
                r4 = r4 | r5
                int r4 = ~r4
                r5 = -1073708960(0xffffffffc0008060, float:-2.0078354)
                r4 = r4 | r5
                int r4 = r4 * -376
                int r4 = r4 + r3
                r3 = -118701583(0xfffffffff8ecc1f1, float:-3.8416114E34)
                r1 = r1 | r3
                int r1 = ~r1
                r3 = 971862423(0x39ed7197, float:4.5288794E-4)
                r1 = r1 | r3
                int r1 = r1 * 376
                int r1 = r1 + r4
                int r3 = r1 * 517
                int r3 = -r3
                int r3 = -r3
                int r3 = ~r3
                int r3 = -8241 - r3
                int r4 = ~r1
                r5 = r4 ^ r8
                r6 = r4 & r8
                r5 = r5 | r6
                int r5 = ~r5
                int r6 = ~r8
                r9 = 16
                r10 = r6 | 16
                int r9 = ~r10
                r5 = r5 | r9
                r9 = r7 ^ r1
                r10 = r7 & r1
                r9 = r9 | r10
                int r9 = ~r9
                r10 = r5 ^ r9
                r5 = r5 & r9
                r5 = r5 | r10
                int r5 = r5 * -516
                int r5 = -r5
                int r5 = -r5
                r9 = r3 & r5
                r3 = r3 | r5
                int r9 = r9 + r3
                r3 = -17
                r5 = r3 ^ r4
                r4 = r4 & r3
                r4 = r4 | r5
                r5 = r4 ^ r8
                r4 = r4 & r8
                r4 = r4 | r5
                int r4 = ~r4
                r5 = r3 ^ r6
                r10 = r3 & r6
                r3 = r5 | r10
                r5 = r3 ^ r1
                r3 = r3 & r1
                r3 = r3 | r5
                int r3 = ~r3
                r5 = r4 ^ r3
                r3 = r3 & r4
                r3 = r3 | r5
                int r3 = r3 * 516
                r4 = r9 ^ r3
                r3 = r3 & r9
                r5 = 1
                int r3 = r3 << r5
                int r4 = r4 + r3
                r3 = -17
                r5 = r3 ^ r1
                r9 = r3 & r1
                r3 = r5 | r9
                int r3 = ~r3
                r5 = r6 ^ r1
                r1 = r1 & r6
                r1 = r1 | r5
                int r1 = ~r1
                r5 = r3 ^ r1
                r1 = r1 & r3
                r1 = r1 | r5
                int r1 = r1 * 516
                r3 = r4 | r1
                r5 = 1
                int r3 = r3 << r5
                r1 = r1 ^ r4
                int r3 = r3 - r1
                r1 = r54
                r4 = r1 & r3
                r3 = r3 | r1
                int r4 = r4 + r3
                int r3 = r4 << 13
                int r5 = ~r3
                r5 = r5 & r4
                int r4 = ~r4
                r3 = r3 & r4
                r3 = r3 | r5
                int r4 = r3 >>> 17
                r5 = r3 & r4
                int r5 = ~r5
                r3 = r3 | r4
                r3 = r3 & r5
                r4 = 5
                int r5 = r3 << 5
                int r6 = ~r5
                r6 = r6 & r3
                int r3 = ~r3
                r3 = r3 & r5
                r3 = r3 | r6
                r5 = 2
                r6 = r2[r5]
                int[] r6 = (int[]) r6
                r9 = 0
                r6[r9] = r3
                r3 = 1
                r4 = 0
                goto L_0x2800
            L_0x2726:
                r1 = r54
                r4 = 5
                r5 = 2
                r9 = 0
                java.lang.Object[] r2 = new java.lang.Object[r4]
                r3 = 1
                int[] r4 = new int[r3]
                r2[r9] = r4
                int[] r6 = new int[r3]
                r2[r3] = r6
                int[] r10 = new int[r3]
                r2[r5] = r10
                int[] r4 = (int[]) r4
                r4[r9] = r8
                int[] r6 = (int[]) r6
                r6[r9] = r8
                r3 = 0
                r2[r31] = r3
                r2[r30] = r3
                int r3 = android.support.v4.media.session.h.h()
                int r4 = ~r3
                r5 = -79609045(0xfffffffffb41432b, float:-1.0034756E36)
                r6 = r5 | r4
                int r6 = ~r6
                r9 = -1010954962(0xffffffffc3be0d2e, float:-380.10297)
                r9 = r9 | r3
                int r9 = ~r9
                r6 = r6 | r9
                int r6 = r6 * 1150
                r10 = 1081486346(0x40762c0a, float:3.846438)
                int r6 = r6 + r10
                r10 = 1010954961(0x3c41f2d1, float:0.011837677)
                r10 = r10 | r4
                int r10 = ~r10
                r9 = r9 | r10
                int r9 = r9 * -575
                int r9 = r9 + r6
                r3 = r3 | r5
                int r3 = ~r3
                r5 = 79609044(0x4bebcd4, float:4.4842197E-36)
                r4 = r4 | r5
                int r4 = ~r4
                r3 = r3 | r4
                int r3 = r3 * 575
                int r3 = r3 + r9
                int r4 = com.facetec.sdk.am.c()
                int r5 = r3 * 868
                int r6 = r1 * 868
                r9 = r5 & r6
                r5 = r5 | r6
                int r9 = r9 + r5
                int r5 = ~r3
                int r6 = ~r4
                r10 = r5 ^ r6
                r11 = r5 & r6
                r10 = r10 | r11
                int r10 = ~r10
                int r11 = ~r1
                r12 = r11 ^ r6
                r6 = r6 & r11
                r6 = r6 | r12
                int r6 = ~r6
                r12 = r10 ^ r6
                r6 = r6 & r10
                r6 = r6 | r12
                int r6 = r6 * -867
                int r6 = ~r6
                int r9 = r9 - r6
                r6 = 1
                int r9 = r9 - r6
                int r6 = ~r3
                int r10 = ~r1
                r12 = r6 ^ r10
                r20 = r6 & r10
                r12 = r12 | r20
                int r12 = ~r12
                r15 = r6 | r4
                int r15 = ~r15
                r20 = r12 ^ r15
                r12 = r12 & r15
                r12 = r20 | r12
                r15 = r10 ^ r4
                r10 = r10 & r4
                r10 = r10 | r15
                int r10 = ~r10
                r15 = r12 ^ r10
                r10 = r10 & r12
                r10 = r10 | r15
                int r10 = r10 * -1734
                int r10 = -r10
                int r10 = -r10
                r12 = r9 & r10
                r9 = r9 | r10
                int r12 = r12 + r9
                r5 = r5 | r11
                int r9 = ~r4
                r10 = r5 ^ r9
                r5 = r5 & r9
                r5 = r5 | r10
                int r5 = ~r5
                r9 = r6 ^ r1
                r6 = r6 & r1
                r6 = r6 | r9
                r9 = r6 ^ r4
                r6 = r6 & r4
                r6 = r6 | r9
                int r6 = ~r6
                r9 = r5 ^ r6
                r5 = r5 & r6
                r5 = r5 | r9
                r6 = r11 ^ r3
                r3 = r3 & r11
                r3 = r3 | r6
                r6 = r3 ^ r4
                r3 = r3 & r4
                r3 = r3 | r6
                int r3 = ~r3
                r4 = r5 ^ r3
                r3 = r3 & r5
                r3 = r3 | r4
                int r3 = r3 * 867
                int r3 = -r3
                int r3 = -r3
                int r3 = ~r3
                int r12 = r12 - r3
                r3 = 1
                int r12 = r12 - r3
                int r3 = r12 << 13
                int r4 = ~r3
                r4 = r4 & r12
                int r5 = ~r12
                r3 = r3 & r5
                r3 = r3 | r4
                int r4 = r3 >>> 17
                int r5 = ~r4
                r5 = r5 & r3
                int r3 = ~r3
                r3 = r3 & r4
                r3 = r3 | r5
                r4 = 5
                int r5 = r3 << 5
                int r4 = ~r5
                r4 = r4 & r3
                int r3 = ~r3
                r3 = r3 & r5
                r3 = r3 | r4
                r4 = 2
                r5 = r2[r4]
                int[] r5 = (int[]) r5
                r4 = 0
                r5[r4] = r3
                r3 = 1
            L_0x2800:
                r5 = r2[r3]
                int[] r5 = (int[]) r5
                r3 = r5[r4]
                if (r3 == r8) goto L_0x2809
                return r2
            L_0x2809:
                int r2 = android.view.ViewConfiguration.getScrollDefaultDelay()
                r3 = 16
                int r2 = r2 >> r3
                byte r2 = (byte) r2
                java.lang.String r4 = ""
                int r4 = android.view.MotionEvent.axisFromString(r4)
                int r4 = -r4
                int r4 = -r4
                r5 = 300619302(0x11eb1626, float:3.7090113E-28)
                r6 = r4 & r5
                r4 = r4 | r5
                int r21 = r6 + r4
                int r4 = android.view.ViewConfiguration.getScrollBarFadeDuration()
                int r4 = r4 >> r3
                short r3 = (short) r4
                java.lang.String r4 = ""
                java.lang.String r5 = ""
                int r4 = android.text.TextUtils.indexOf(r4, r5)
                r5 = r4 ^ -104(0xffffffffffffff98, float:NaN)
                r4 = r4 & -104(0xffffffffffffff98, float:NaN)
                r6 = 1
                int r4 = r4 << r6
                int r23 = r5 + r4
                java.lang.String r4 = ""
                r5 = 0
                int r4 = android.text.TextUtils.getOffsetBefore(r4, r5)
                int r4 = -r4
                r5 = 1404425980(0x53b5d6fc, float:1.56199184E12)
                r9 = r4 ^ r5
                r4 = r4 & r5
                int r4 = r4 << r6
                int r24 = r9 + r4
                java.lang.Object[] r4 = new java.lang.Object[r6]
                r20 = r2
                r22 = r3
                r25 = r4
                g(r20, r21, r22, r23, r24, r25)
                r2 = 0
                r3 = r4[r2]
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object[] r4 = new java.lang.Object[r6]     // Catch:{ all -> 0x0198 }
                r4[r2] = r3     // Catch:{ all -> 0x0198 }
                r3 = 649460466(0x26b5faf2, float:1.2627417E-15)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0198 }
                if (r3 != 0) goto L_0x28a8
                java.lang.String r3 = ""
                r5 = 48
                int r3 = android.text.TextUtils.lastIndexOf(r3, r5, r2, r2)     // Catch:{ all -> 0x0198 }
                int r20 = r3 + 24
                int r3 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0198 }
                r5 = 16
                int r3 = r3 >> r5
                int r3 = 24219 - r3
                char r3 = (char) r3     // Catch:{ all -> 0x0198 }
                int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r2)     // Catch:{ all -> 0x0198 }
                int r5 = 2019 - r5
                byte r6 = (byte) r2     // Catch:{ all -> 0x0198 }
                r9 = 2
                int r10 = r6 + 2
                byte r10 = (byte) r10     // Catch:{ all -> 0x0198 }
                int r11 = r10 + -2
                byte r9 = (byte) r11     // Catch:{ all -> 0x0198 }
                r11 = 1
                java.lang.Object[] r12 = new java.lang.Object[r11]     // Catch:{ all -> 0x0198 }
                h(r6, r10, r9, r12)     // Catch:{ all -> 0x0198 }
                r6 = r12[r2]     // Catch:{ all -> 0x0198 }
                r25 = r6
                java.lang.String r25 = (java.lang.String) r25     // Catch:{ all -> 0x0198 }
                java.lang.Class[] r6 = new java.lang.Class[r11]     // Catch:{ all -> 0x0198 }
                java.lang.Class<java.lang.String> r9 = java.lang.String.class
                r6[r2] = r9     // Catch:{ all -> 0x0198 }
                r23 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                r24 = 0
                r21 = r3
                r22 = r5
                r26 = r6
                java.lang.Object r3 = com.facetec.sdk.jf.c(r20, r21, r22, r23, r24, r25, r26)     // Catch:{ all -> 0x0198 }
            L_0x28a8:
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x0198 }
                r2 = 0
                java.lang.Object r3 = r3.invoke(r2, r4)     // Catch:{ all -> 0x0198 }
                java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0198 }
                long r2 = r3.longValue()     // Catch:{ all -> 0x0198 }
                r4 = 273419352(0x104c0c58, float:4.0241415E-29)
                long r4 = (long) r4
                r6 = 980(0x3d4, float:1.373E-42)
                long r9 = (long) r6
                long r9 = r9 * r4
                r6 = -978(0xfffffffffffffc2e, float:NaN)
                long r11 = (long) r6
                long r11 = r11 * r2
                long r11 = r11 + r9
                r6 = 979(0x3d3, float:1.372E-42)
                long r9 = (long) r6
                long r2 = r2 ^ r13
                long r20 = r2 | r35
                long r20 = r20 ^ r13
                long r20 = r20 * r9
                long r20 = r20 + r11
                r6 = -979(0xfffffffffffffc2d, float:NaN)
                long r11 = (long) r6
                long r22 = r4 | r18
                long r11 = r11 * r22
                long r11 = r11 + r20
                long r2 = r2 | r18
                long r2 = r2 ^ r13
                long r4 = r35 | r4
                long r4 = r4 ^ r13
                long r2 = r2 | r4
                long r9 = r9 * r2
                long r9 = r9 + r11
                r2 = -1139920332(0xffffffffbc0e3234, float:-0.008678962)
                long r2 = (long) r2
                long r9 = r9 + r2
                long r2 = r9 >> r27
                int r3 = (int) r2
                int r2 = java.lang.Thread.activeCount()
                r4 = 1610543035(0x5ffeefbb, float:3.6740214E19)
                r4 = r4 | r2
                int r4 = r4 * -676
                r5 = 930099290(0x3770305a, float:1.43163725E-5)
                int r4 = r4 + r5
                int r5 = ~r2
                r6 = 1560077115(0x5cfce33b, float:5.69452293E17)
                r6 = r6 | r5
                int r6 = ~r6
                r11 = -1610543036(0xffffffffa0011044, float:-1.0932107E-19)
                r6 = r6 | r11
                int r6 = r6 * 676
                int r6 = r6 + r4
                r4 = 122850704(0x7528d90, float:1.5840246E-34)
                r4 = r4 | r5
                int r4 = ~r4
                r5 = 1487692331(0x58ac622b, float:1.51630103E15)
                r4 = r4 | r5
                r5 = -50465921(0xfffffffffcfdf37f, float:-1.05487183E37)
                r2 = r2 | r5
                int r2 = ~r2
                r2 = r2 | r4
                int r2 = r2 * 676
                int r2 = r2 + r6
                r2 = r2 & r3
                int r3 = (int) r9
                java.lang.Thread r4 = java.lang.Thread.currentThread()
                long r4 = r4.getId()
                int r5 = (int) r4
                r4 = 17321989(0x1085005, float:2.5036666E-38)
                r6 = r5 | r4
                int r6 = r6 * 988
                r9 = 834206173(0x31b8f9dd, float:5.383511E-9)
                int r6 = r6 + r9
                int r9 = ~r5
                r10 = 728661133(0x2b6e7c8d, float:8.4727434E-13)
                r10 = r10 | r9
                int r10 = ~r10
                r11 = 1417740608(0x54810140, float:4.432574E12)
                r10 = r10 | r11
                int r10 = r10 * -1976
                int r10 = r10 + r6
                r6 = -2129079753(0xffffffff8118d237, float:-2.8068813E-38)
                r5 = r5 | r6
                int r5 = ~r5
                r4 = r4 | r5
                r5 = 2129079752(0x7ee72dc8, float:1.5364469E38)
                r5 = r5 | r9
                int r5 = ~r5
                r4 = r4 | r5
                int r4 = r4 * 988
                int r4 = r4 + r10
                r3 = r3 & r4
                r4 = r2 ^ r3
                r2 = r2 & r3
                r2 = r2 | r4
                if (r2 == 0) goto L_0x2a03
                r2 = 5
                java.lang.Object[] r3 = new java.lang.Object[r2]
                r2 = 1
                int[] r4 = new int[r2]
                r5 = 0
                r3[r5] = r4
                int[] r6 = new int[r2]
                r3[r2] = r6
                int[] r9 = new int[r2]
                r2 = 2
                r3[r2] = r9
                r2 = r8 & -91
                r10 = r7 & 90
                r2 = r2 | r10
                int[] r4 = (int[]) r4
                r4[r5] = r8
                int[] r6 = (int[]) r6
                r6[r5] = r2
                r2 = 0
                r3[r31] = r2
                r3[r30] = r2
                r2 = 784289881(0x2ebf5059, float:8.699947E-11)
                r2 = r2 | r8
                int r2 = ~r2
                r4 = 272633604(0x10400f04, float:3.787689E-29)
                r2 = r2 | r4
                int r2 = r2 * -140
                r4 = 1989199383(0x7690c617, float:1.4681806E33)
                int r2 = r2 + r4
                r4 = 1056923485(0x3eff5f5d, float:0.49877444)
                r4 = r4 | r8
                int r4 = ~r4
                int r4 = r4 * 70
                int r4 = r4 + r2
                r2 = 306274124(0x12415f4c, float:6.1017524E-28)
                r2 = r2 | r8
                int r2 = ~r2
                r5 = 1023282965(0x3cfe0f15, float:0.031013051)
                r2 = r2 | r5
                int r2 = r2 * 70
                int r2 = r2 + r4
                int r4 = r2 * -445
                r5 = -7120(0xffffffffffffe430, float:NaN)
                r6 = r5 ^ r4
                r4 = r4 & r5
                r5 = 1
                int r4 = r4 << r5
                int r6 = r6 + r4
                int r4 = ~r2
                r5 = -17
                r10 = r5 ^ r4
                r11 = r5 & r4
                r5 = r10 | r11
                int r5 = ~r5
                int r10 = ~r2
                r11 = r10 ^ r7
                r7 = r7 & r10
                r7 = r7 | r11
                int r7 = ~r7
                r11 = r5 ^ r7
                r5 = r5 & r7
                r5 = r5 | r11
                int r5 = r5 * 446
                r7 = r6 & r5
                r5 = r5 | r6
                int r7 = r7 + r5
                r5 = -17
                r6 = r5 ^ r2
                r2 = r2 & r5
                r2 = r2 | r6
                int r2 = ~r2
                r5 = 16
                r6 = r4 ^ 16
                r4 = r4 & r5
                r4 = r4 | r6
                r5 = r4 ^ r8
                r4 = r4 & r8
                r4 = r4 | r5
                int r4 = ~r4
                r5 = r2 ^ r4
                r2 = r2 & r4
                r2 = r2 | r5
                int r2 = r2 * 446
                int r2 = r2 + r7
                r4 = -17
                r5 = r4 ^ r10
                r4 = r4 & r10
                r4 = r4 | r5
                int r4 = ~r4
                int r4 = r4 * 446
                int r4 = -r4
                int r4 = -r4
                r5 = r2 ^ r4
                r2 = r2 & r4
                r4 = 1
                int r2 = r2 << r4
                int r5 = r5 + r2
                r2 = r1 ^ r5
                r1 = r1 & r5
                int r1 = r1 << r4
                int r2 = r2 + r1
                int r1 = r2 << 13
                r1 = r1 ^ r2
                int r2 = r1 >>> 17
                int r4 = ~r2
                r4 = r4 & r1
                int r1 = ~r1
                r1 = r1 & r2
                r1 = r1 | r4
                r2 = 5
                int r2 = r1 << 5
                r4 = r1 & r2
                int r4 = ~r4
                r1 = r1 | r2
                r1 = r1 & r4
                int[] r9 = (int[]) r9
                r4 = 0
                r9[r4] = r1
                return r3
            L_0x2a03:
                r2 = 5
                r4 = 0
                java.lang.Object[] r3 = new java.lang.Object[r2]
                r2 = 1
                int[] r5 = new int[r2]
                r3[r4] = r5
                int[] r6 = new int[r2]
                r3[r2] = r6
                int[] r7 = new int[r2]
                r2 = 2
                r3[r2] = r7
                int[] r5 = (int[]) r5
                r5[r4] = r8
                int[] r6 = (int[]) r6
                r6[r4] = r8
                r2 = 0
                r3[r31] = r2
                r3[r30] = r2
                long r4 = android.os.SystemClock.uptimeMillis()
                int r2 = (int) r4
                r4 = -16826377(0xfffffffffeff3ff7, float:-1.6964263E38)
                r4 = r4 | r2
                int r4 = ~r4
                int r5 = ~r2
                r6 = 1073737629(0x3fffef9d, float:1.9994999)
                r5 = r5 | r6
                int r5 = ~r5
                r4 = r4 | r5
                int r4 = r4 * -318
                r5 = -1878068161(0xffffffff900ef43f, float:-2.8192722E-29)
                int r4 = r4 + r5
                r5 = 603974409(0x23ffeb09, float:2.7746697E-17)
                r5 = r5 | r2
                int r5 = ~r5
                r6 = 469763220(0x1c000494, float:4.2357564E-22)
                r5 = r5 | r6
                int r5 = r5 * -318
                int r5 = r5 + r4
                r4 = -603974410(0xffffffffdc0014f6, float:-1.44207375E17)
                r2 = r2 | r4
                int r2 = ~r2
                r4 = -486589597(0xffffffffe2ff3b63, float:-2.3540995E21)
                r2 = r2 | r4
                int r2 = r2 * 318
                int r2 = r2 + r5
                int r4 = com.facetec.sdk.C0473e.c.c()
                int r5 = r2 * -300
                int r6 = r1 * 302
                r7 = r5 & r6
                r5 = r5 | r6
                int r7 = r7 + r5
                r5 = r2 ^ r1
                r6 = r2 & r1
                r5 = r5 | r6
                r6 = r5 ^ r4
                r5 = r5 & r4
                r5 = r5 | r6
                int r5 = ~r5
                int r5 = r5 * -301
                r6 = r7 & r5
                r5 = r5 | r7
                int r6 = r6 + r5
                int r1 = ~r1
                r5 = r1 ^ r4
                r7 = r1 & r4
                r5 = r5 | r7
                int r5 = ~r5
                int r7 = ~r4
                r8 = r7 ^ r2
                r7 = r7 & r2
                r7 = r7 | r8
                int r7 = ~r7
                r8 = r5 ^ r7
                r5 = r5 & r7
                r5 = r5 | r8
                int r5 = r5 * -301
                r7 = r6 ^ r5
                r5 = r5 & r6
                r6 = 1
                int r5 = r5 << r6
                int r7 = r7 + r5
                int r2 = ~r2
                r2 = r2 | r4
                int r2 = ~r2
                r4 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r4
                int r1 = r1 * 301
                int r1 = -r1
                int r1 = -r1
                r2 = r7 | r1
                r4 = 1
                int r2 = r2 << r4
                r1 = r1 ^ r7
                int r2 = r2 - r1
                int r1 = r2 << 13
                int r4 = ~r1
                r4 = r4 & r2
                int r2 = ~r2
                r1 = r1 & r2
                r1 = r1 | r4
                int r2 = r1 >>> 17
                int r4 = ~r2
                r4 = r4 & r1
                int r1 = ~r1
                r1 = r1 & r2
                r1 = r1 | r4
                r2 = 5
                int r2 = r1 << 5
                int r4 = ~r2
                r4 = r4 & r1
                int r1 = ~r1
                r1 = r1 & r2
                r1 = r1 | r4
                r2 = 2
                r2 = r3[r2]
                int[] r2 = (int[]) r2
                r4 = 0
                r2[r4] = r1
                return r3
            L_0x2ab6:
                java.lang.Throwable r2 = r1.getCause()
                if (r2 == 0) goto L_0x2abd
                throw r2
            L_0x2abd:
                throw r1
            L_0x2abe:
                r0 = move-exception
                r1 = r0
                java.lang.Throwable r2 = r1.getCause()
                if (r2 == 0) goto L_0x2ac7
                throw r2
            L_0x2ac7:
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fs.AnonymousClass3.b(android.content.Context, int, int, int):java.lang.Object[]");
        }

        private static void f(int i6, boolean z9, int i9, int i10, String str, Object[] objArr) {
            Object obj;
            Class<Object> cls;
            int i11;
            int i12 = i6;
            int i13 = i9;
            int i14 = 5;
            int i15 = 0;
            if (str != null) {
                obj = str.toCharArray();
            } else {
                obj = str;
            }
            char[] cArr = (char[]) obj;
            ha haVar = new ha();
            char[] cArr2 = new char[i13];
            haVar.f11776d = 0;
            while (true) {
                int i16 = haVar.f11776d;
                cls = Object.class;
                if (i16 >= i13) {
                    break;
                }
                $10 = ($11 + 87) % 128;
                char c9 = cArr[i16];
                haVar.f11774a = c9;
                char c10 = (char) (i10 + c9);
                cArr2[i16] = c10;
                try {
                    Object[] objArr2 = new Object[2];
                    objArr2[1] = Integer.valueOf(f11395i);
                    objArr2[i15] = Integer.valueOf(c10);
                    Object c11 = jf.c(-46826885);
                    if (c11 == null) {
                        byte b9 = (byte) i14;
                        byte b10 = (byte) (b9 - 5);
                        String $$e = $$e(b9, b10, (byte) (b10 - 1));
                        Class cls2 = Integer.TYPE;
                        c11 = jf.c((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 24, (char) (Process.myTid() >> 22), Color.red(i15) + 593, 766393941, false, $$e, new Class[]{cls2, cls2});
                    }
                    cArr2[i16] = ((Character) ((Method) c11).invoke((Object) null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = haVar;
                    objArr3[0] = haVar;
                    Object c12 = jf.c(857350968);
                    if (c12 == null) {
                        byte b11 = (byte) 0;
                        c12 = jf.c(24 - (ViewConfiguration.getEdgeSlop() >> 16), (char) View.MeasureSpec.getSize(0), 641 - ((Process.getThreadPriority(0) + 20) >> 6), -478058730, false, $$e((byte) ($$c[3] - 1), b11, (byte) (b11 - 1)), new Class[]{cls, cls});
                    }
                    ((Method) c12).invoke((Object) null, objArr3);
                    i14 = 5;
                    i15 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
            if (i12 > 0) {
                $11 = ($10 + 109) % 128;
                haVar.f11775c = i12;
                char[] cArr3 = new char[i13];
                i11 = 0;
                System.arraycopy(cArr2, 0, cArr3, 0, i13);
                int i17 = haVar.f11775c;
                System.arraycopy(cArr3, 0, cArr2, i13 - i17, i17);
                int i18 = haVar.f11775c;
                System.arraycopy(cArr3, i18, cArr2, 0, i13 - i18);
            } else {
                i11 = 0;
            }
            if (z9) {
                char[] cArr4 = new char[i13];
                haVar.f11776d = i11;
                while (true) {
                    int i19 = haVar.f11776d;
                    if (i19 >= i13) {
                        break;
                    }
                    $11 = ($10 + 3) % 128;
                    cArr4[i19] = cArr2[(i13 - i19) - 1];
                    Object[] objArr4 = new Object[2];
                    objArr4[1] = haVar;
                    objArr4[0] = haVar;
                    Object c13 = jf.c(857350968);
                    if (c13 == null) {
                        byte b12 = (byte) 0;
                        c13 = jf.c(((byte) KeyEvent.getModifierMetaStateMask()) + 25, (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 641, -478058730, false, $$e((byte) ($$c[3] - 1), b12, (byte) (b12 - 1)), new Class[]{cls, cls});
                    }
                    ((Method) c13).invoke((Object) null, objArr4);
                    $11 = ($10 + 31) % 128;
                }
                cArr2 = cArr4;
            }
            String str2 = new String(cArr2);
            int i20 = $10 + 43;
            $11 = i20 % 128;
            if (i20 % 2 != 0) {
                objArr[0] = str2;
                return;
            }
            throw null;
        }

        private static void g(byte b9, int i6, short s3, int i9, int i10, Object[] objArr) {
            int i11;
            boolean z9;
            byte[] bArr;
            int i12;
            hh hhVar = new hh();
            StringBuilder sb = new StringBuilder();
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(f11391b);
                objArr2[0] = Integer.valueOf(i9);
                Object c9 = jf.c(-1787250879);
                if (c9 == null) {
                    int offsetBefore = 24 - TextUtils.getOffsetBefore("", 0);
                    char resolveSizeAndState = (char) (View.resolveSizeAndState(0, 0, 0) + 61914);
                    int size = View.MeasureSpec.getSize(0) + 411;
                    byte b10 = (byte) 1;
                    byte b11 = (byte) (b10 - 1);
                    String $$e = $$e(b10, b11, (byte) (b11 - 1));
                    Class cls = Integer.TYPE;
                    c9 = jf.c(offsetBefore, resolveSizeAndState, size, 1172566895, false, $$e, new Class[]{cls, cls});
                }
                int intValue = ((Integer) ((Method) c9).invoke((Object) null, objArr2)).intValue();
                if (intValue == -1) {
                    i11 = 0;
                } else {
                    i11 = 1;
                }
                if (i11 == 0) {
                    $11 = ($10 + 97) % 128;
                    byte[] bArr2 = f11394e;
                    if (bArr2 != null) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        for (int i13 = 0; i13 < length; i13++) {
                            Object[] objArr3 = {Integer.valueOf(bArr2[i13])};
                            Object c10 = jf.c(977406282);
                            if (c10 == null) {
                                byte b12 = (byte) 0;
                                byte b13 = (byte) b12;
                                c10 = jf.c((ViewConfiguration.getJumpTapTimeout() >> 16) + 23, (char) (KeyEvent.keyCodeFromString("") + 19788), (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 807, -354857628, false, $$e(b12, b13, (byte) (b13 - 1)), new Class[]{Integer.TYPE});
                            }
                            bArr3[i13] = ((Byte) ((Method) c10).invoke((Object) null, objArr3)).byteValue();
                        }
                        bArr2 = bArr3;
                    }
                    if (bArr2 != null) {
                        $11 = ($10 + 61) % 128;
                        byte[] bArr4 = f11394e;
                        Object[] objArr4 = new Object[2];
                        objArr4[1] = Integer.valueOf(f11392c);
                        objArr4[0] = Integer.valueOf(i10);
                        Object c11 = jf.c(-1787250879);
                        if (c11 == null) {
                            int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 24;
                            char touchSlop = (char) (61914 - (ViewConfiguration.getTouchSlop() >> 8));
                            byte b14 = (byte) 1;
                            byte b15 = (byte) (b14 - 1);
                            String $$e2 = $$e(b14, b15, (byte) (b15 - 1));
                            Class cls2 = Integer.TYPE;
                            c11 = jf.c(keyRepeatTimeout, touchSlop, (KeyEvent.getMaxKeyCode() >> 16) + 411, 1172566895, false, $$e2, new Class[]{cls2, cls2});
                        }
                        intValue = (byte) (((byte) ((int) (((long) bArr4[((Integer) ((Method) c11).invoke((Object) null, objArr4)).intValue()]) ^ 3910055978826547145L))) + ((int) (((long) f11391b) ^ 3910055978826547145L)));
                    } else {
                        intValue = (short) (((short) ((int) (((long) f11390a[i10 + ((int) (((long) f11392c) ^ 3910055978826547145L))]) ^ 3910055978826547145L))) + ((int) (((long) f11391b) ^ 3910055978826547145L)));
                    }
                }
                if (intValue > 0) {
                    hhVar.f11806a = ((i10 + intValue) - 2) + ((int) (((long) f11392c) ^ 3910055978826547145L)) + (i11 ^ 1);
                    int i14 = f11393d;
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = sb;
                    objArr5[2] = Integer.valueOf(i14);
                    objArr5[1] = Integer.valueOf(i6);
                    objArr5[0] = hhVar;
                    Object c12 = jf.c(737241846);
                    if (c12 == null) {
                        int alpha = 24 - Color.alpha(0);
                        char mode = (char) View.MeasureSpec.getMode(0);
                        int i15 = 1178 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                        byte b16 = (byte) ($$d & 11);
                        byte b17 = (byte) (b16 - 2);
                        String $$e3 = $$e(b16, b17, (byte) (b17 - 1));
                        Class<Object> cls3 = Object.class;
                        Class cls4 = Integer.TYPE;
                        c12 = jf.c(alpha, mode, i15, -76927272, false, $$e3, new Class[]{cls3, cls4, cls4, cls3});
                    }
                    ((StringBuilder) ((Method) c12).invoke((Object) null, objArr5)).append(hhVar.f11809e);
                    hhVar.f11808d = hhVar.f11809e;
                    byte[] bArr5 = f11394e;
                    if (bArr5 != null) {
                        int i16 = $10 + 37;
                        $11 = i16 % 128;
                        if (i16 % 2 == 0) {
                            i12 = bArr5.length;
                            bArr = new byte[i12];
                        } else {
                            i12 = bArr5.length;
                            bArr = new byte[i12];
                        }
                        for (int i17 = 0; i17 < i12; i17++) {
                            bArr[i17] = (byte) ((int) (((long) bArr5[i17]) ^ 3910055978826547145L));
                        }
                        bArr5 = bArr;
                    }
                    if (bArr5 != null) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    hhVar.f11807c = 1;
                    while (hhVar.f11807c < intValue) {
                        if (!z9) {
                            short[] sArr = f11390a;
                            int i18 = hhVar.f11806a;
                            hhVar.f11806a = i18 - 1;
                            hhVar.f11809e = (char) (hhVar.f11808d + (((short) (((short) ((int) (((long) sArr[i18]) ^ 3910055978826547145L))) + s3)) ^ b9));
                        } else {
                            $10 = ($11 + 87) % 128;
                            byte[] bArr6 = f11394e;
                            int i19 = hhVar.f11806a;
                            hhVar.f11806a = i19 - 1;
                            hhVar.f11809e = (char) (hhVar.f11808d + (((byte) (((byte) ((int) (((long) bArr6[i19]) ^ 3910055978826547145L))) + s3)) ^ b9));
                        }
                        sb.append(hhVar.f11809e);
                        hhVar.f11808d = hhVar.f11809e;
                        hhVar.f11807c++;
                    }
                }
                objArr[0] = sb.toString();
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void h(short r7, byte r8, short r9, java.lang.Object[] r10) {
            /*
                byte[] r0 = $$a
                int r8 = r8 + 97
                int r9 = r9 * 2
                int r9 = 4 - r9
                int r7 = r7 * 3
                int r7 = r7 + 1
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L_0x0015
                r3 = r0
                r5 = 0
                r0 = r9
                goto L_0x002b
            L_0x0015:
                r3 = 0
            L_0x0016:
                byte r4 = (byte) r8
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r7) goto L_0x0025
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                r10[r2] = r7
                return
            L_0x0025:
                byte r3 = r0[r9]
                r6 = r0
                r0 = r9
                r9 = r3
                r3 = r6
            L_0x002b:
                int r9 = -r9
                int r8 = r8 + r9
                int r9 = r0 + 1
                r0 = r3
                r3 = r5
                goto L_0x0016
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fs.AnonymousClass3.h(short, byte, short, java.lang.Object[]):void");
        }

        public static void init$0() {
            $$a = new byte[]{12, -6, -80, -82};
            $$b = 131;
        }

        public static void init$1() {
            $$c = new byte[]{14, 20, 43, 8};
            $$d = 102;
        }
    }

    public static abstract class a<T extends Date> {

        /* renamed from: c  reason: collision with root package name */
        public static final a<Date> f11396c = new a<Date>(Date.class) {
            public final Date a(Date date) {
                return date;
            }
        };

        /* renamed from: d  reason: collision with root package name */
        private final Class<T> f11397d;

        public a(Class<T> cls) {
            this.f11397d = cls;
        }

        private final ex e(fs<T> fsVar) {
            return gd.d(this.f11397d, fsVar);
        }

        public abstract T a(Date date);

        public final ex d(int i6, int i9) {
            return e(new fs(this, i6, i9, (byte) 0));
        }

        public final ex e(String str) {
            return e(new fs(this, str, (byte) 0));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$e(int r6, int r7, short r8) {
        /*
            int r7 = r7 * 2
            int r0 = 1 - r7
            byte[] r1 = $$c
            int r6 = r6 + 69
            int r8 = r8 * 2
            int r8 = r8 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L_0x0018
            r6 = r7
            r3 = r1
            r4 = 0
            r1 = r8
            goto L_0x002d
        L_0x0018:
            r3 = 0
        L_0x0019:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L_0x0024
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L_0x0024:
            int r3 = r3 + 1
            byte r4 = r1[r8]
            r5 = r1
            r1 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L_0x002d:
            int r6 = r6 + r8
            int r8 = r1 + 1
            r1 = r3
            r3 = r4
            goto L_0x0019
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fs.$$e(int, int, short):java.lang.String");
    }

    static {
        init$1();
        init$0();
    }

    public /* synthetic */ fs(a aVar, int i6, int i9, byte b9) {
        this(aVar, i6, i9);
    }

    private Date d(gm gmVar) {
        String f9 = gmVar.f();
        synchronized (this.f11388b) {
            for (DateFormat parse : this.f11388b) {
                try {
                    Date parse2 = parse.parse(f9);
                    return parse2;
                } catch (ParseException unused) {
                }
            }
            try {
                return gf.b(f9, new ParsePosition(0));
            } catch (ParseException e9) {
                StringBuilder s3 = h.s("Failed parsing '", f9, "' as Date; at path ");
                s3.append(gmVar.q());
                throw new ep(s3.toString(), e9);
            }
        }
    }

    private static void g(int i6, boolean z9, int i9, int i10, String str, Object[] objArr) {
        Object obj;
        Class<Object> cls;
        int i11 = i6;
        int i12 = i9;
        if (str != null) {
            obj = str.toCharArray();
            $11 = ($10 + 13) % 128;
        } else {
            obj = str;
        }
        char[] cArr = (char[]) obj;
        ha haVar = new ha();
        char[] cArr2 = new char[i12];
        haVar.f11776d = 0;
        while (true) {
            int i13 = haVar.f11776d;
            cls = Object.class;
            if (i13 >= i12) {
                break;
            }
            char c9 = cArr[i13];
            haVar.f11774a = c9;
            char c10 = (char) (i10 + c9);
            cArr2[i13] = c10;
            try {
                Object[] objArr2 = new Object[2];
                objArr2[1] = Integer.valueOf(f11386e);
                objArr2[0] = Integer.valueOf(c10);
                Object c11 = jf.c(-46826885);
                if (c11 == null) {
                    byte b9 = (byte) ($$d & 11);
                    byte b10 = (byte) (b9 - 2);
                    String $$e = $$e(b9, b10, (byte) b10);
                    Class cls2 = Integer.TYPE;
                    c11 = jf.c(Color.argb(0, 0, 0, 0) + 24, (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 593, 766393941, false, $$e, new Class[]{cls2, cls2});
                }
                cArr2[i13] = ((Character) ((Method) c11).invoke((Object) null, objArr2)).charValue();
                Object[] objArr3 = new Object[2];
                objArr3[1] = haVar;
                objArr3[0] = haVar;
                Object c12 = jf.c(857350968);
                if (c12 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = (byte) b11;
                    c12 = jf.c(24 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (ViewConfiguration.getFadingEdgeLength() >> 16), 641 - (ViewConfiguration.getTouchSlop() >> 8), -478058730, false, $$e(b11, b12, (byte) b12), new Class[]{cls, cls});
                }
                ((Method) c12).invoke((Object) null, objArr3);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        if (i11 > 0) {
            haVar.f11775c = i11;
            char[] cArr3 = new char[i12];
            System.arraycopy(cArr2, 0, cArr3, 0, i12);
            int i14 = haVar.f11775c;
            System.arraycopy(cArr3, 0, cArr2, i12 - i14, i14);
            int i15 = haVar.f11775c;
            System.arraycopy(cArr3, i15, cArr2, 0, i12 - i15);
        }
        if (z9) {
            $11 = ($10 + 65) % 128;
            char[] cArr4 = new char[i12];
            haVar.f11776d = 0;
            while (true) {
                int i16 = haVar.f11776d;
                if (i16 >= i12) {
                    break;
                }
                int i17 = $11 + 75;
                $10 = i17 % 128;
                if (i17 % 2 != 0) {
                    cArr4[i16] = cArr2[i12 + i16];
                    Object[] objArr4 = new Object[2];
                    objArr4[1] = haVar;
                    objArr4[0] = haVar;
                    Object c13 = jf.c(857350968);
                    if (c13 == null) {
                        byte b13 = (byte) 0;
                        byte b14 = (byte) b13;
                        c13 = jf.c(TextUtils.getCapsMode("", 0, 0) + 24, (char) (-1 - ExpandableListView.getPackedPositionChild(0)), 641 - View.resolveSizeAndState(0, 0, 0), -478058730, false, $$e(b13, b14, (byte) b14), new Class[]{cls, cls});
                    }
                    ((Method) c13).invoke((Object) null, objArr4);
                } else {
                    cArr4[i16] = cArr2[(i12 - i16) - 1];
                    Object[] objArr5 = new Object[2];
                    objArr5[1] = haVar;
                    objArr5[0] = haVar;
                    Object c14 = jf.c(857350968);
                    if (c14 == null) {
                        byte b15 = (byte) 0;
                        byte b16 = (byte) b15;
                        c14 = jf.c(TextUtils.indexOf("", "", 0, 0) + 24, (char) View.MeasureSpec.makeMeasureSpec(0, 0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 641, -478058730, false, $$e(b15, b16, (byte) b16), new Class[]{cls, cls});
                    }
                    ((Method) c14).invoke((Object) null, objArr5);
                }
                $11 = ($10 + 97) % 128;
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    public static void init$0() {
        $$a = new byte[]{Framer.ENTER_FRAME_PREFIX, 82, 65, -58};
        $$b = 173;
    }

    public static void init$1() {
        $$c = new byte[]{46, -70, 15, 84};
        $$d = 166;
    }

    private static void k(int[] iArr, int i6, Object[] objArr) {
        Class<Object> cls;
        int i9;
        int[] iArr2 = iArr;
        int i10 = 0;
        int i11 = 1;
        gz gzVar = new gz();
        char[] cArr = new char[4];
        char[] cArr2 = new char[(iArr2.length * 2)];
        int[] iArr3 = f11384a;
        int i12 = 31;
        long j = 0;
        int i13 = -1061859755;
        if (iArr3 != null) {
            int length = iArr3.length;
            int[] iArr4 = new int[length];
            int i14 = 0;
            while (i14 < length) {
                try {
                    Object[] objArr2 = new Object[i11];
                    objArr2[0] = Integer.valueOf(iArr3[i14]);
                    Object c9 = jf.c(i13);
                    if (c9 == null) {
                        byte b9 = (byte) 0;
                        c9 = jf.c(Color.argb(0, 0, 0, 0) + 24, (char) TextUtils.getCapsMode("", 0, 0), 1179 - (ViewConfiguration.getZoomControlsTimeout() > j ? 1 : (ViewConfiguration.getZoomControlsTimeout() == j ? 0 : -1)), 271452795, false, $$e((byte) i12, b9, (byte) b9), new Class[]{Integer.TYPE});
                    }
                    iArr4[i14] = ((Integer) ((Method) c9).invoke((Object) null, objArr2)).intValue();
                    i11 = 1;
                    i14++;
                    i12 = 31;
                    j = 0;
                    i13 = -1061859755;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            }
            iArr3 = iArr4;
        }
        int length2 = iArr3.length;
        int[] iArr5 = new int[length2];
        int[] iArr6 = f11384a;
        if (iArr6 != null) {
            int length3 = iArr6.length;
            int[] iArr7 = new int[length3];
            int i15 = 0;
            while (i15 < length3) {
                int i16 = $11 + 47;
                $10 = i16 % 128;
                if (i16 % 2 != 0) {
                    Object[] objArr3 = new Object[1];
                    objArr3[i10] = Integer.valueOf(iArr6[i15]);
                    Object c10 = jf.c(-1061859755);
                    if (c10 == null) {
                        i9 = length3;
                        byte b10 = (byte) i10;
                        c10 = jf.c(24 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) TextUtils.indexOf("", ""), 1178 - Color.argb(i10, i10, i10, i10), 271452795, false, $$e((byte) 31, b10, (byte) b10), new Class[]{Integer.TYPE});
                    } else {
                        i9 = length3;
                    }
                    iArr7[i15] = ((Integer) ((Method) c10).invoke((Object) null, objArr3)).intValue();
                } else {
                    i9 = length3;
                    Object[] objArr4 = {Integer.valueOf(iArr6[i15])};
                    Object c11 = jf.c(-1061859755);
                    if (c11 == null) {
                        byte b11 = (byte) 0;
                        c11 = jf.c(KeyEvent.keyCodeFromString("") + 24, (char) ('0' - AndroidCharacter.getMirror('0')), (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)) + 1177, 271452795, false, $$e((byte) 31, b11, (byte) b11), new Class[]{Integer.TYPE});
                    }
                    iArr7[i15] = ((Integer) ((Method) c11).invoke((Object) null, objArr4)).intValue();
                    i15++;
                }
                length3 = i9;
                i10 = 0;
            }
            iArr6 = iArr7;
        }
        System.arraycopy(iArr6, i10, iArr5, i10, length2);
        gzVar.f11767e = i10;
        while (true) {
            int i17 = gzVar.f11767e;
            if (i17 < iArr2.length) {
                $11 = ($10 + 35) % 128;
                int i18 = iArr2[i17];
                int i19 = 16;
                char c12 = (char) (i18 >> 16);
                cArr[0] = c12;
                char c13 = (char) i18;
                cArr[1] = c13;
                char c14 = (char) (iArr2[i17 + 1] >> 16);
                cArr[2] = c14;
                char c15 = (char) iArr2[i17 + 1];
                cArr[3] = c15;
                gzVar.f11765a = (c12 << 16) + c13;
                gzVar.f11766d = (c14 << 16) + c15;
                gz.c(iArr5);
                int i20 = 0;
                while (true) {
                    cls = Object.class;
                    if (i20 >= i19) {
                        break;
                    }
                    $11 = ($10 + 81) % 128;
                    int i21 = gzVar.f11765a ^ iArr5[i20];
                    gzVar.f11765a = i21;
                    int b12 = gz.b(i21);
                    Object[] objArr5 = new Object[4];
                    objArr5[3] = gzVar;
                    objArr5[2] = gzVar;
                    objArr5[1] = Integer.valueOf(b12);
                    objArr5[0] = gzVar;
                    Object c16 = jf.c(1049675146);
                    if (c16 == null) {
                        byte b13 = (byte) 0;
                        c16 = jf.c(TextUtils.indexOf("", '0', 0) + 25, (char) ExpandableListView.getPackedPositionType(0), Color.blue(0) + 546, -301235804, false, $$e((byte) ($$d >>> 2), b13, (byte) b13), new Class[]{cls, Integer.TYPE, cls, cls});
                    }
                    int intValue = ((Integer) ((Method) c16).invoke((Object) null, objArr5)).intValue();
                    gzVar.f11765a = gzVar.f11766d;
                    gzVar.f11766d = intValue;
                    i20++;
                    i19 = 16;
                }
                int i22 = gzVar.f11765a;
                int i23 = gzVar.f11766d;
                gzVar.f11765a = i23;
                gzVar.f11766d = i22;
                int i24 = i22 ^ iArr5[16];
                gzVar.f11766d = i24;
                int i25 = i23 ^ iArr5[17];
                gzVar.f11765a = i25;
                cArr[0] = (char) (i25 >>> 16);
                cArr[1] = (char) i25;
                cArr[2] = (char) (i24 >>> 16);
                cArr[3] = (char) i24;
                gz.c(iArr5);
                int i26 = gzVar.f11767e;
                cArr2[i26 * 2] = cArr[0];
                cArr2[(i26 * 2) + 1] = cArr[1];
                cArr2[(i26 * 2) + 2] = cArr[2];
                cArr2[(i26 * 2) + 3] = cArr[3];
                Object[] objArr6 = new Object[2];
                objArr6[1] = gzVar;
                objArr6[0] = gzVar;
                Object c17 = jf.c(727041434);
                if (c17 == null) {
                    byte b14 = (byte) 0;
                    c17 = jf.c((ViewConfiguration.getScrollBarSize() >> 8) + 23, (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 32492), (ViewConfiguration.getWindowTouchSlop() >> 8) + 2042, -70352460, false, $$e((byte) 39, b14, (byte) b14), new Class[]{cls, cls});
                }
                ((Method) c17).invoke((Object) null, objArr6);
                $10 = ($11 + 53) % 128;
            } else {
                objArr[0] = new String(cArr2, 0, i6);
                return;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void l(byte r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = 99 - r6
            byte[] r0 = $$a
            int r7 = r7 * 4
            int r1 = 1 - r7
            int r8 = r8 * 3
            int r8 = r8 + 4
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L_0x0017
            r3 = r0
            r4 = 0
            r0 = r8
            goto L_0x002e
        L_0x0017:
            r3 = 0
        L_0x0018:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L_0x0025
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L_0x0025:
            int r3 = r3 + 1
            byte r4 = r0[r8]
            r5 = r0
            r0 = r8
            r8 = r4
            r4 = r3
            r3 = r5
        L_0x002e:
            int r6 = r6 + r8
            int r8 = r0 + 1
            r0 = r3
            r3 = r4
            goto L_0x0018
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fs.l(byte, byte, short, java.lang.Object[]):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0016, code lost:
        if (r4.h() == com.facetec.sdk.gi.NULL) goto L_0x0021;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001f, code lost:
        if (r4.h() == com.facetec.sdk.gi.NULL) goto L_0x0021;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0026, code lost:
        r4 = r3.f11389d.a(d(r4));
        f11387i = (f11385c + 31) % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0038, code lost:
        return r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* synthetic */ java.lang.Object b(com.facetec.sdk.gm r4) {
        /*
            r3 = this;
            int r0 = f11387i
            int r0 = r0 + 39
            int r1 = r0 % 128
            f11385c = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0019
            com.facetec.sdk.gi r0 = r4.h()
            com.facetec.sdk.gi r1 = com.facetec.sdk.gi.NULL
            r2 = 36
            int r2 = r2 / 0
            if (r0 != r1) goto L_0x0026
            goto L_0x0021
        L_0x0019:
            com.facetec.sdk.gi r0 = r4.h()
            com.facetec.sdk.gi r1 = com.facetec.sdk.gi.NULL
            if (r0 != r1) goto L_0x0026
        L_0x0021:
            r4.m()
            r4 = 0
            return r4
        L_0x0026:
            java.util.Date r4 = r3.d(r4)
            com.facetec.sdk.fs$a<T> r0 = r3.f11389d
            java.util.Date r4 = r0.a(r4)
            int r0 = f11385c
            int r0 = r0 + 31
            int r0 = r0 % 128
            f11387i = r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fs.b(com.facetec.sdk.gm):java.lang.Object");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x001b, code lost:
        if ((r0 instanceof java.text.SimpleDateFormat) != false) goto L_0x002b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0029, code lost:
        if ((r0 instanceof java.text.SimpleDateFormat) != false) goto L_0x002b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0041, code lost:
        r4 = new java.lang.StringBuilder("DefaultDateTypeAdapter(");
        r4.append(r0.getClass().getSimpleName());
        r4.append(')');
        r0 = r4.toString();
        f11385c = (f11387i + 1) % 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x005f, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String toString() {
        /*
            r5 = this;
            int r0 = f11387i
            int r0 = r0 + 65
            int r1 = r0 % 128
            f11385c = r1
            int r0 = r0 % 2
            r1 = 41
            java.lang.String r2 = "DefaultDateTypeAdapter("
            r3 = 1
            if (r0 == 0) goto L_0x001e
            java.util.List<java.text.DateFormat> r0 = r5.f11388b
            java.lang.Object r0 = r0.get(r3)
            java.text.DateFormat r0 = (java.text.DateFormat) r0
            boolean r4 = r0 instanceof java.text.SimpleDateFormat
            if (r4 == 0) goto L_0x0041
            goto L_0x002b
        L_0x001e:
            java.util.List<java.text.DateFormat> r0 = r5.f11388b
            r4 = 0
            java.lang.Object r0 = r0.get(r4)
            java.text.DateFormat r0 = (java.text.DateFormat) r0
            boolean r4 = r0 instanceof java.text.SimpleDateFormat
            if (r4 == 0) goto L_0x0041
        L_0x002b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>(r2)
            java.text.SimpleDateFormat r0 = (java.text.SimpleDateFormat) r0
            java.lang.String r0 = r0.toPattern()
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = r3.toString()
            return r0
        L_0x0041:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r2)
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            r4.append(r0)
            r4.append(r1)
            java.lang.String r0 = r4.toString()
            int r1 = f11387i
            int r1 = r1 + r3
            int r1 = r1 % 128
            f11385c = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fs.toString():java.lang.String");
    }

    public /* synthetic */ fs(a aVar, String str, byte b9) {
        this(aVar, str);
    }

    private fs(a<T> aVar, String str) {
        ArrayList arrayList = new ArrayList();
        this.f11388b = arrayList;
        Objects.requireNonNull(aVar);
        this.f11389d = aVar;
        Locale locale = Locale.US;
        arrayList.add(new SimpleDateFormat(str, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(new SimpleDateFormat(str));
        }
    }

    public final /* synthetic */ void b(gr grVar, Object obj) {
        String format;
        Date date = (Date) obj;
        if (date == null) {
            grVar.f();
            return;
        }
        DateFormat dateFormat = this.f11388b.get(0);
        synchronized (this.f11388b) {
            format = dateFormat.format(date);
        }
        grVar.b(format);
    }

    private fs(a<T> aVar, int i6, int i9) {
        ArrayList arrayList = new ArrayList();
        this.f11388b = arrayList;
        Objects.requireNonNull(aVar);
        this.f11389d = aVar;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(i6, i9, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(i6, i9));
        }
        if (fi.c()) {
            arrayList.add(fj.a(i6, i9));
        }
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v21, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v17, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v26, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v38, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v34, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v35, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v62, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v17, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v35, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v43, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v37, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v38, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v23, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v43, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v45, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v45, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v46, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v46, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v43, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v45, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v46, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v98, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v24, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v25, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v26, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v99, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v47, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v100, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v101, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v48, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v27, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v28, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v29, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v30, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v31, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v32, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v45, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v75, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v46, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v101, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v107, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v153, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v154, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v139, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v142, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v8, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v9, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v10, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v114, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v21, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v27, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v145, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v103, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v67, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v63, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v64, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v47, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v29, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v30, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v31, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v32, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v34, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v35, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v36, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v37, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v38, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v105, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v40, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v41, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v42, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v43, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v44, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v45, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v151, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v94, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v152, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v179, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v155, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v166, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v165, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v167, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v206, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v52, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v81, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v197, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v117, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v63, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v65, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v240, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v147, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v82, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v83, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v167, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v84, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v85, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v297, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v298, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v299, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v79, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v276, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v94, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v111, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v31, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v113, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v32, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v182, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v190, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v330, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v33, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v34, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r45v2, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v9, resolved type: java.lang.String[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v305, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v116, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v117, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v119, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v120, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v208, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v121, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v118, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v13, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v122, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v123, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v15, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v121, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v124, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v17, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v18, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v125, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v19, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v127, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v128, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v129, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v133, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v138, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v139, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v153, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v140, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v264, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v173, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v226, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v230, resolved type: java.lang.Class[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v179, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v181, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r45v20, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v23, resolved type: java.lang.String[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v355, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v192, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v193, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v432, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v362, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v196, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v198, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v206, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v439, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v35, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v240, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v79, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v416, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v417, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v418, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v419, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v420, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v479, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v423, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v370, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v480, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v322, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v267, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v409, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r63v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v316, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v499, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v325, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v266, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v267, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v478, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v268, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v138, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v517, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v271, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v272, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v273, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v274, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v275, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v143, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v520, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v521, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v522, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v523, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v276, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v524, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v480, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v525, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v526, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v527, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v528, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v529, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v144, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v145, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v146, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v147, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v148, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v277, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v278, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v279, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v280, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v281, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v487, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v324, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v544, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v356, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v487, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v566, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v357, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v567, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v568, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v322, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v178, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v323, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v500, resolved type: int[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v341, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v384, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v343, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v344, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v345, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v346, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v347, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v348, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v349, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v350, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v36, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v37, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v351, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v352, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v353, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v358, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v367, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v368, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r45v48, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v38, resolved type: java.lang.String[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v39, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r45v49, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v40, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v41, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r45v50, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r45v51, resolved type: int} */
    /* JADX WARNING: type inference failed for: r6v211 */
    /* JADX WARNING: type inference failed for: r6v219 */
    /* JADX WARNING: type inference failed for: r6v232 */
    /* JADX WARNING: type inference failed for: r7v132 */
    /* JADX WARNING: type inference failed for: r8v370 */
    /* JADX WARNING: type inference failed for: r8v372 */
    /* JADX WARNING: type inference failed for: r8v373 */
    /* JADX WARNING: type inference failed for: r7v160 */
    /* JADX WARNING: type inference failed for: r6v515 */
    /* JADX WARNING: type inference failed for: r6v516 */
    /* JADX WARNING: type inference failed for: r6v517 */
    /* JADX WARNING: type inference failed for: r6v518 */
    /* JADX WARNING: type inference failed for: r6v519 */
    /* JADX WARNING: type inference failed for: r6v520 */
    /* JADX WARNING: type inference failed for: r7v385 */
    /* JADX WARNING: type inference failed for: r6v522 */
    /* JADX WARNING: type inference failed for: r6v523 */
    /* JADX WARNING: type inference failed for: r6v524 */
    /* JADX WARNING: type inference failed for: r7v386 */
    /* JADX WARNING: type inference failed for: r6v525 */
    /* JADX WARNING: type inference failed for: r6v534 */
    /* JADX WARNING: type inference failed for: r8v517 */
    /* JADX WARNING: type inference failed for: r8v518 */
    /* JADX WARNING: Can't wrap try/catch for region: R(6:167|168|297|298|299|300) */
    /* JADX WARNING: Code restructure failed: missing block: B:191:?, code lost:
        r15.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:212:0x13c9, code lost:
        r0 = th;
        r6 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:213:0x13ca, code lost:
        r1 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:218:?, code lost:
        r53 = (android.os.SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (android.os.SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 22;
        r11 = (byte) ($$b & 3);
        r12 = (byte) (r11 - 1);
        r14 = new java.lang.Object[1];
        l(r11, r12, (byte) r12, r14);
        r8 = com.facetec.sdk.jf.c(r53, (char) (android.view.ViewConfiguration.getKeyRepeatDelay() >> 16), 1131 - android.text.TextUtils.getOffsetBefore("", 0), -810722503, false, (java.lang.String) r14[0], (java.lang.Class[]) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:219:0x141c, code lost:
        r7 = r64;
        r17 = r38;
        r12 = r43;
        r13 = r52;
        r45 = r45;
        r6 = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:226:?, code lost:
        r53 = (android.view.KeyEvent.getMaxKeyCode() >> 16) + 23;
        r3 = (char) (1 - (android.os.Process.getElapsedCpuTime() > 0 ? 1 : (android.os.Process.getElapsedCpuTime() == 0 ? 0 : -1)));
        r11 = (byte) ($$b & 3);
        r12 = (byte) (r11 - 1);
        r14 = new java.lang.Object[1];
        l(r11, r12, (byte) r12, r14);
        r3 = com.facetec.sdk.jf.c(r53, r3, 1131 - (android.media.AudioTrack.getMinVolume() > 0.0f ? 1 : (android.media.AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), -810722503, false, (java.lang.String) r14[0], (java.lang.Class[]) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:233:0x14b6, code lost:
        r8 = r3[r7];
        r9 = -(-android.text.TextUtils.indexOf("", '0'));
        r11 = new java.lang.Object[1];
        g((r9 & 8) + (r9 | 8), true, 18 - (~(-(android.view.ViewConfiguration.getDoubleTapTimeout() >> 16))), 228 - (~(-(android.view.ViewConfiguration.getMaximumFlingVelocity() >> 16))), "\u0006\b\u0002\f\u0004\u0002\u0011ￏ\u0006\r\b\u0010\u0010\bￏ\u000e\u0010\u0004ￛ", r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:234:0x14f6, code lost:
        if (r8.startsWith((java.lang.String) r11[0]) == false) goto L_0x14f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:236:0x14fc, code lost:
        r46 = 6 - (~(-android.graphics.ImageFormat.getBitsPerPixel(0)));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:238:?, code lost:
        r9 = -android.text.TextUtils.lastIndexOf("", '0');
        r12 = r9 * -1965;
        r13 = (((r12 ^ 18696) + ((r12 & 18696) << 1)) - (~((r9 | -20) * 983))) - 1;
        r12 = ~r9;
        r14 = ~r2;
        r15 = ~(-20 | r14);
        r12 = -(-(((r12 ^ r15) | (r12 & r15)) * -983));
        r15 = (r13 ^ r12) + ((r12 & r13) << 1);
        r9 = ~r9;
        r12 = ~((r9 ^ r14) | (r9 & r14));
        r9 = ~(r9 | 19);
        r13 = r12 ^ r9;
        r4 = (android.view.ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1));
        r12 = r4 * -159;
        r9 = ~r4;
        r9 = (((r9 & 229) | (r9 ^ 229)) * 160) + ((r12 & -36411) + (-36411 | r12));
        r12 = ~r2;
        r12 = ~((r12 & r4) | (r12 ^ r4));
        r13 = ~(r4 | 229);
        r12 = -(-(((r12 ^ r13) | (r12 & r13)) * -160));
        r13 = ((r9 | r12) << 1) - (r9 ^ r12);
        r9 = ~((-230 ^ r14) | (-230 & r14));
        r4 = ((r4 & r9) | (r4 ^ r9)) * 160;
        r49 = ((r13 | r4) << 1) - (r4 ^ r13);
        r4 = new java.lang.Object[1];
        g(r46, true, (r15 - (~(-(-(((r9 & r12) | r13) * 983))))) - 1, r49, "ￚ\u0005\u0007\u0001\u000b\u0003\u0001\u0010ￎ\u0004\t\u000f\u0012\u0004\u000e\u0001ￎ\r\u000f\u0003", r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:239:0x15a1, code lost:
        if (r8.startsWith((java.lang.String) r4[0]) == false) goto L_0x15a3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:240:0x15a3, code lost:
        r4 = -(-(android.os.SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (android.os.SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)));
        r12 = (r4 ^ 7) + ((r4 & 7) << 1);
        r4 = new java.lang.Object[1];
        k(new int[]{-1256718318, 342214070, 1321625293, -121754110}, r12, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:241:0x15d2, code lost:
        if (r8.startsWith((java.lang.String) r4[0]) != false) goto L_0x15d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:242:0x15d4, code lost:
        r46 = (android.view.ViewConfiguration.getDoubleTapTimeout() >> 16) + 1;
        r48 = 0 - (~android.view.KeyEvent.keyCodeFromString(""));
        r9 = -(android.view.ViewConfiguration.getScrollBarFadeDuration() >> 16);
        r12 = com.facetec.sdk.au.AnonymousClass4.d();
        r13 = (r9 * 592) - 113280;
        r14 = ~r9;
        r4 = -(-((~((r14 & 192) | (r14 ^ 192))) * -1182));
        r15 = (r13 ^ r4) + ((r4 & r13) << 1);
        r4 = ~r9;
        r4 = (r4 & -193) | (r4 ^ -193);
        r13 = ~r12;
        r4 = ~((r4 ^ r13) | (r4 & r13));
        r9 = ~(r9 | 192);
        r4 = ((r4 & r9) | (r4 ^ r9)) * -591;
        r9 = (r15 & r4) + (r4 | r15);
        r4 = (r12 ^ r14) | (r12 & r14);
        r49 = (r9 - (~(-(-(((r4 & -193) | (r4 ^ -193)) * 591))))) - 1;
        r9 = new java.lang.Object[1];
        g(r46, false, r48, r49, "\u0000", r9);
        r8 = r8.split((java.lang.String) r9[0]);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:247:?, code lost:
        monitor-exit(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:248:0x1656, code lost:
        r3 = new java.lang.Object[5];
        r3[0] = new int[1];
        r3[1] = new int[1];
        r3[2] = new int[1];
        r1 = (r2 & -21) | ((~r2) & 20);
        ((int[]) r3[0])[0] = r2;
        ((int[]) r3[1])[0] = r1;
        r3[4] = null;
        r3[3] = (java.lang.String) android.support.v4.media.session.h.l(r38, r43, r52);
        r1 = ~(287241391 | r2);
        r1 = ((r1 | 786500176) * 658) + (((1056919129 | r1) * -658) - 1362391353);
        r6 = (r1 & 16) + (r1 | 16);
        r1 = (r64 & r6) + (r64 | r6);
        r5 = r1 << 13;
        r1 = (r1 | r5) & (~(r1 & r5));
        r5 = r1 >>> 17;
        r1 = (r1 | r5) & (~(r1 & r5));
        r6 = r1 << 5;
        ((int[]) r3[2])[0] = ((~r1) & r6) | ((~r6) & r1);
        r7 = r64;
        r5 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:249:0x16d1, code lost:
        r8 = r38;
        r12 = r43;
        r13 = r52;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:250:0x16d8, code lost:
        r12 = r43;
        r13 = r52;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:252:0x16dd, code lost:
        r8 = r38;
        r12 = r43;
        r13 = r52;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:253:0x16e4, code lost:
        r7 = (((r7 | 104) << 1) - (r7 ^ 104)) - 103;
        r38 = r8;
        r43 = r12;
        r52 = r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:301:0x1774, code lost:
        r0 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:302:0x1775, code lost:
        r6 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:303:0x1778, code lost:
        r12 = r7;
        r6 = r11;
        r17 = r38;
        r7 = r64;
        r45 = r45;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:323:0x17b5, code lost:
        r17 = r1;
        r45 = r45;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:337:0x17dd, code lost:
        r17 = r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:351:0x181f, code lost:
        r17 = r1;
        r32 = r3;
        r45 = r5;
        r12 = r7;
        r40 = r8;
        r7 = r6;
        r6 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:353:0x182c, code lost:
        monitor-exit(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:354:0x182d, code lost:
        throw r1;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:214:0x13cd */
    /* JADX WARNING: Missing exception handler attribute for start block: B:299:0x1773 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:348:0x17fb */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:217:0x13db A[SYNTHETIC, Splitter:B:217:0x13db] */
    /* JADX WARNING: Removed duplicated region for block: B:225:0x143d A[SYNTHETIC, Splitter:B:225:0x143d] */
    /* JADX WARNING: Removed duplicated region for block: B:233:0x14b6 A[Catch:{ IOException -> 0x16f5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:271:0x172d A[Catch:{ all -> 0x173d, InterruptedException -> 0x1735, all -> 0x172e }] */
    /* JADX WARNING: Removed duplicated region for block: B:276:0x173c A[Catch:{ all -> 0x173d, InterruptedException -> 0x1735, all -> 0x172e }] */
    /* JADX WARNING: Removed duplicated region for block: B:301:0x1774 A[Catch:{ Exception -> 0x17fb }, ExcHandler: all (th java.lang.Throwable), Splitter:B:102:0x0fd6] */
    /* JADX WARNING: Removed duplicated region for block: B:312:0x1797 A[Catch:{ Exception -> 0x17fb }] */
    /* JADX WARNING: Removed duplicated region for block: B:313:0x1798 A[Catch:{ Exception -> 0x17fb }] */
    /* JADX WARNING: Removed duplicated region for block: B:321:0x17b3 A[Catch:{ Exception -> 0x17fb }] */
    /* JADX WARNING: Removed duplicated region for block: B:322:0x17b4 A[Catch:{ Exception -> 0x17fb }] */
    /* JADX WARNING: Removed duplicated region for block: B:335:0x17db A[Catch:{ Exception -> 0x17fb }] */
    /* JADX WARNING: Removed duplicated region for block: B:336:0x17dc A[Catch:{ Exception -> 0x17fb }] */
    /* JADX WARNING: Removed duplicated region for block: B:344:0x17f4 A[Catch:{ Exception -> 0x17fb }] */
    /* JADX WARNING: Removed duplicated region for block: B:345:0x17f5 A[Catch:{ Exception -> 0x17fb }] */
    /* JADX WARNING: Removed duplicated region for block: B:366:0x18c8 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:367:0x18c9  */
    /* JADX WARNING: Removed duplicated region for block: B:407:0x1e46 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object[] d(android.content.Context r61, int r62, int r63, int r64) {
        /*
            r1 = r61
            r2 = r62
            r3 = r64
            r4 = 438109553(0x1a1d0571, float:3.2471235E-23)
            r8 = 0
            int r9 = android.graphics.Color.rgb(r8, r8, r8)
            int r9 = -r9
            int r9 = ~r9
            r10 = -16777183(0xffffffffff000021, float:-1.7014185E38)
            int r11 = r10 - r9
            java.lang.String r9 = ""
            java.lang.String r10 = ""
            int r9 = android.text.TextUtils.indexOf(r9, r10, r8, r8)
            int r9 = -r9
            int r10 = com.facetec.sdk.os.a()
            int r12 = r9 * 677
            r13 = r12 & -22950(0xffffffffffffa65a, float:NaN)
            r12 = r12 | -22950(0xffffffffffffa65a, float:NaN)
            int r13 = r13 + r12
            r12 = r9 ^ r10
            r14 = r9 & r10
            r12 = r12 | r14
            r14 = -35
            r12 = r12 | r14
            int r12 = r12 * -676
            int r12 = -r12
            int r12 = -r12
            r15 = r13 & r12
            r12 = r12 | r13
            int r15 = r15 + r12
            r12 = r14 | r9
            int r12 = ~r12
            int r13 = ~r10
            r6 = r13 | r9
            int r6 = ~r6
            r16 = r12 ^ r6
            r6 = r6 & r12
            r6 = r16 | r6
            int r6 = r6 * 676
            int r6 = r6 + r15
            int r12 = ~r9
            r15 = r12 ^ -35
            r12 = r12 & r14
            r12 = r12 | r15
            int r12 = ~r12
            r15 = r14 ^ r13
            r13 = r13 & r14
            r13 = r13 | r15
            int r13 = ~r13
            r14 = r12 ^ r13
            r12 = r12 & r13
            r12 = r12 | r14
            r13 = r9 ^ 34
            r9 = r9 & 34
            r9 = r9 | r13
            r9 = r9 | r10
            int r9 = ~r9
            r10 = r12 ^ r9
            r9 = r9 & r12
            r9 = r9 | r10
            int r9 = r9 * 676
            int r9 = -r9
            int r9 = -r9
            r10 = r6 ^ r9
            r6 = r6 & r9
            r9 = 1
            int r6 = r6 << r9
            int r13 = r10 + r6
            int r6 = android.view.ViewConfiguration.getScrollBarFadeDuration()
            r10 = 16
            int r6 = r6 >> r10
            int r14 = 233 - r6
            java.lang.String r15 = "\f\u0003\u000b￦\u000b\f\u0006\u0011￾\u0000\u0006\t\r\r￞ￋ\n\rￋ\u0011\u000b\u0002\u0011\u000b\f\u0000ￋ\u0001\u0006\f\u000f\u0001\u000b￾"
            java.lang.Object[] r6 = new java.lang.Object[r9]
            r12 = 1
            r16 = r6
            g(r11, r12, r13, r14, r15, r16)
            r6 = r6[r8]
            java.lang.String r6 = (java.lang.String) r6
            r11 = 0
            int r13 = android.widget.ExpandableListView.getPackedPositionGroup(r11)
            int r13 = -r13
            int r13 = ~r13
            r14 = 5
            int r18 = 5 - r13
            int r13 = android.view.ViewConfiguration.getTapTimeout()
            int r13 = r13 >> r10
            int r13 = -r13
            r15 = r13 & 7
            r13 = r13 | 7
            int r20 = r15 + r13
            int r13 = android.view.KeyEvent.getMaxKeyCode()
            int r13 = r13 >> r10
            int r13 = -r13
            r15 = r13 & 233(0xe9, float:3.27E-43)
            r13 = r13 | 233(0xe9, float:3.27E-43)
            int r21 = r15 + r13
            java.lang.String r22 = "￾\u0011￾￡\u0006\u000f\u0001"
            java.lang.Object[] r13 = new java.lang.Object[r9]
            r19 = 0
            r23 = r13
            g(r18, r19, r20, r21, r22, r23)
            r13 = r13[r8]
            java.lang.String r13 = (java.lang.String) r13
            r15 = 8
            int[] r11 = new int[r15]
            r11 = {-2111592505, -300664743, -1051508760, -341584185, -408032680, -418341647, 921893936, -1924447044} // fill-array
            java.lang.String r12 = ""
            int r12 = android.text.TextUtils.getTrimmedLength(r12)
            r16 = r12 | 16
            int r16 = r16 << 1
            r12 = r12 ^ r10
            int r12 = r16 - r12
            java.lang.Object[] r7 = new java.lang.Object[r9]
            k(r11, r12, r7)
            r7 = r7[r8]
            java.lang.String r7 = (java.lang.String) r7
            r22 = 32
            r12 = -1
            r15 = 0
            r25 = 4
            r26 = 3
            r5 = 0
            if (r1 != 0) goto L_0x0aa1
            int r1 = android.view.KeyEvent.getModifierMetaStateMask()
            byte r1 = (byte) r1
            r6 = r1 & 11
            r1 = r1 | 11
            int r28 = r6 + r1
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            int r1 = ~r1
            int r30 = 11 - r1
            int r1 = android.graphics.Color.green(r8)
            int r1 = -r1
            r6 = r1 & 230(0xe6, float:3.22E-43)
            r1 = r1 | 230(0xe6, float:3.22E-43)
            int r31 = r6 + r1
            java.lang.String r32 = "\u000e￩￳￯\u0014\u0013\u0005\u0015\u0007ￏ\u000f\u0006"
            java.lang.Object[] r1 = new java.lang.Object[r9]
            r29 = 1
            r33 = r1
            g(r28, r29, r30, r31, r32, r33)
            r1 = r1[r8]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object[] r6 = new java.lang.Object[r9]     // Catch:{ all -> 0x0158 }
            r6[r8] = r1     // Catch:{ all -> 0x0158 }
            java.lang.Object r1 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0158 }
            if (r1 != 0) goto L_0x015c
            java.lang.String r1 = ""
            java.lang.String r7 = ""
            int r1 = android.text.TextUtils.indexOf(r1, r7)     // Catch:{ all -> 0x0158 }
            int r28 = r1 + 23
            int r1 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x0158 }
            int r1 = r1 >> r10
            int r1 = r1 + 24219
            char r1 = (char) r1     // Catch:{ all -> 0x0158 }
            float r7 = android.util.TypedValue.complexToFloat(r8)     // Catch:{ all -> 0x0158 }
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            int r7 = 2019 - r7
            int r13 = $$b     // Catch:{ all -> 0x0158 }
            r13 = r13 & 3
            byte r13 = (byte) r13     // Catch:{ all -> 0x0158 }
            int r15 = r13 + -1
            byte r15 = (byte) r15     // Catch:{ all -> 0x0158 }
            byte r4 = (byte) r15     // Catch:{ all -> 0x0158 }
            java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x0158 }
            l(r13, r15, r4, r10)     // Catch:{ all -> 0x0158 }
            r4 = r10[r8]     // Catch:{ all -> 0x0158 }
            r33 = r4
            java.lang.String r33 = (java.lang.String) r33     // Catch:{ all -> 0x0158 }
            java.lang.Class[] r4 = new java.lang.Class[r9]     // Catch:{ all -> 0x0158 }
            java.lang.Class<java.lang.String> r10 = java.lang.String.class
            r4[r8] = r10     // Catch:{ all -> 0x0158 }
            r31 = -897171105(0xffffffffca86415f, float:-4399279.5)
            r32 = 0
            r29 = r1
            r30 = r7
            r34 = r4
            java.lang.Object r1 = com.facetec.sdk.jf.c(r28, r29, r30, r31, r32, r33, r34)     // Catch:{ all -> 0x0158 }
            goto L_0x015c
        L_0x0158:
            r0 = move-exception
            r1 = r0
            goto L_0x2750
        L_0x015c:
            java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x0158 }
            java.lang.Object r1 = r1.invoke(r5, r6)     // Catch:{ all -> 0x0158 }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x0158 }
            long r6 = r1.longValue()     // Catch:{ all -> 0x0158 }
            r1 = 782282474(0x2ea0aeea, float:7.3070286E-11)
            long r8 = (long) r1
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            long r4 = r1.getId()
            int r1 = (int) r4
            r4 = 595(0x253, float:8.34E-43)
            long r4 = (long) r4
            long r4 = r4 * r8
            r13 = -1187(0xfffffffffffffb5d, float:NaN)
            long r14 = (long) r13
            long r14 = r14 * r6
            long r14 = r14 + r4
            r4 = -1188(0xfffffffffffffb5c, float:NaN)
            long r4 = (long) r4
            long r10 = (long) r12
            long r31 = r8 ^ r10
            long r31 = r31 | r6
            long r31 = r31 ^ r10
            long r12 = (long) r1
            long r37 = r12 ^ r10
            long r39 = r37 | r6
            long r39 = r39 ^ r10
            long r39 = r31 | r39
            long r4 = r4 * r39
            long r4 = r4 + r14
            r1 = 594(0x252, float:8.32E-43)
            long r14 = (long) r1
            long r6 = r6 ^ r10
            long r12 = r12 | r6
            long r12 = r12 ^ r10
            long r12 = r31 | r12
            long r31 = r37 | r8
            long r31 = r31 ^ r10
            long r12 = r12 | r31
            long r12 = r12 * r14
            long r12 = r12 + r4
            long r4 = r6 | r37
            long r4 = r4 ^ r10
            long r6 = r6 | r8
            long r6 = r6 ^ r10
            long r4 = r4 | r6
            long r4 = r4 | r31
            long r14 = r14 * r4
            long r14 = r14 + r12
            r1 = -1080391102(0xffffffffbf9a8a42, float:-1.2073443)
            long r4 = (long) r1
            long r14 = r14 + r4
            long r4 = r14 >> r22
            int r1 = (int) r4
            r4 = 1447779072(0x564b5b00, float:5.5897926E13)
            int r4 = android.support.v4.media.session.h.i(r4)
            int r5 = ~r4
            r6 = -890100011(0xffffffffcaf226d5, float:-7934826.5)
            r6 = r6 | r5
            int r6 = ~r6
            r7 = 526336(0x80800, float:7.37554E-40)
            r6 = r6 | r7
            r7 = 184(0xb8, float:2.58E-43)
            int r6 = r6 * 184
            r8 = 2136249770(0x7f5495aa, float:2.8257344E38)
            int r6 = r6 + r8
            r8 = 1078067200(0x40420000, float:3.03125)
            r4 = r4 | r8
            int r4 = r4 * -184
            int r4 = r4 + r6
            r6 = 1967640874(0x7547d12a, float:2.532982E32)
            r5 = r5 | r6
            int r5 = ~r5
            int r5 = r5 * 184
            int r5 = r5 + r4
            r1 = r1 & r5
            int r4 = (int) r14
            int r5 = ~r2
            r6 = 1012456223(0x3c58db1f, float:0.013235836)
            r6 = r6 | r5
            r7 = 2113724223(0x7dfcdf3f, float:4.2015577E37)
            r7 = r7 | r5
            int r7 = ~r7
            int r7 = r7 * 52
            r8 = -1079820543(0xffffffffbfa33f01, float:-1.2753602)
            int r7 = r7 + r8
            r8 = -1845284663(0xffffffff920330c9, float:-4.1396444E-28)
            r8 = r8 | r5
            int r8 = ~r8
            r9 = 1101268000(0x41a40420, float:20.502014)
            r8 = r8 | r9
            int r6 = ~r6
            r6 = r6 | r8
            int r6 = r6 * -52
            int r6 = r6 + r7
            r7 = -1012456224(0xffffffffc3a724e0, float:-334.2881)
            r7 = r7 | r5
            int r7 = ~r7
            r8 = 268439561(0x10001009, float:2.5255902E-29)
            r7 = r7 | r8
            int r7 = r7 * 52
            int r7 = r7 + r6
            r4 = r4 & r7
            r6 = r1 ^ r4
            r1 = r1 & r4
            r1 = r1 | r6
            if (r1 == 0) goto L_0x0292
            r1 = 5
            java.lang.Object[] r6 = new java.lang.Object[r1]
            r1 = 1
            int[] r4 = new int[r1]
            r7 = 0
            r6[r7] = r4
            int[] r8 = new int[r1]
            r6[r1] = r8
            int[] r9 = new int[r1]
            r12 = 2
            r6[r12] = r9
            r12 = r2 & -51
            r13 = r5 & 50
            r12 = r12 | r13
            int[] r4 = (int[]) r4
            r4[r7] = r2
            int[] r8 = (int[]) r8
            r8[r7] = r12
            r7 = 0
            r6[r25] = r7
            r6[r26] = r7
            r7 = -33636425(0xfffffffffdfebfb7, float:-4.232742E37)
            r8 = r7 | r2
            int r8 = ~r8
            r12 = -144190465(0xfffffffff767d3ff, float:-4.7020327E33)
            r12 = r12 | r5
            int r12 = ~r12
            r8 = r8 | r12
            int r8 = r8 * 920
            r12 = -1500940627(0xffffffffa68976ad, float:-9.538452E-16)
            int r8 = r8 + r12
            r12 = -912737118(0xffffffffc998bca2, float:-1251220.2)
            r12 = r12 | r5
            int r12 = ~r12
            r13 = 33636424(0x2014048, float:9.495871E-38)
            r12 = r12 | r13
            int r12 = r12 * 920
            int r12 = r12 + r8
            r7 = r7 | r5
            int r7 = ~r7
            r8 = -879100694(0xffffffffcb99fcea, float:-2.0183508E7)
            r8 = r8 | r2
            int r8 = ~r8
            r7 = r7 | r8
            r8 = -144190465(0xfffffffff767d3ff, float:-4.7020327E33)
            r8 = r8 | r2
            int r8 = ~r8
            r7 = r7 | r8
            int r7 = r7 * 920
            int r7 = r7 + r12
            r8 = 16
            r12 = r7 & 16
            r7 = r7 | r8
            int r12 = r12 + r7
            r7 = r3 ^ r12
            r8 = r3 & r12
            r1 = 1
            int r8 = r8 << r1
            int r7 = r7 + r8
            int r8 = r7 << 13
            r12 = r7 & r8
            int r12 = ~r12
            r7 = r7 | r8
            r7 = r7 & r12
            int r8 = r7 >>> 17
            r12 = r7 & r8
            int r12 = ~r12
            r7 = r7 | r8
            r7 = r7 & r12
            r8 = 5
            int r12 = r7 << 5
            r13 = r7 & r12
            int r13 = ~r13
            r7 = r7 | r12
            r7 = r7 & r13
            int[] r9 = (int[]) r9
            r4 = 0
            r9[r4] = r7
        L_0x028f:
            r1 = 1
            goto L_0x0329
        L_0x0292:
            r4 = 0
            r8 = 5
            java.lang.Object[] r6 = new java.lang.Object[r8]
            r1 = 1
            int[] r7 = new int[r1]
            r6[r4] = r7
            int[] r8 = new int[r1]
            r6[r1] = r8
            int[] r9 = new int[r1]
            r12 = 2
            r6[r12] = r9
            int[] r7 = (int[]) r7
            r7[r4] = r2
            int[] r8 = (int[]) r8
            r8[r4] = r2
            r7 = 0
            r6[r25] = r7
            r6[r26] = r7
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            int r7 = r7.getPriority()
            int r8 = ~r7
            r9 = -666089710(0xffffffffd84c4712, float:-8.9842247E14)
            r9 = r9 | r8
            int r9 = ~r9
            r12 = 649267269(0x26b30845, float:1.2422862E-15)
            r9 = r9 | r12
            r12 = -407651857(0xffffffffe7b3b9ef, float:-1.697467E24)
            r7 = r7 | r12
            int r7 = ~r7
            r9 = r9 | r7
            int r9 = r9 * -713
            r12 = 1563661634(0x5d339542, float:8.087701E17)
            int r9 = r9 + r12
            int r7 = r7 * 1426
            int r7 = r7 + r9
            r9 = -424474297(0xffffffffe6b30947, float:-4.2273737E23)
            r8 = r8 | r9
            int r8 = ~r8
            int r8 = r8 * 713
            int r8 = r8 + r7
            int r7 = r8 * -661
            int r9 = ~r8
            r12 = -1
            r13 = r12 ^ r9
            r9 = r9 | r13
            int r9 = ~r9
            r9 = r9 | r5
            int r9 = r9 * 1324
            int r9 = -r9
            int r9 = -r9
            r12 = r7 & r9
            r7 = r7 | r9
            int r12 = r12 + r7
            int r7 = ~r2
            r9 = r8 ^ r2
            r13 = r8 & r2
            r9 = r9 | r13
            int r9 = ~r9
            r13 = r7 ^ r9
            r7 = r7 & r9
            r7 = r7 | r13
            int r7 = r7 * -1324
            int r7 = ~r7
            int r12 = r12 - r7
            r1 = 1
            int r12 = r12 - r1
            r7 = -1
            r7 = r7 ^ r8
            r7 = r7 | r8
            int r7 = ~r7
            int r8 = ~r8
            int r8 = ~r8
            r9 = r7 ^ r8
            r7 = r7 & r8
            r7 = r7 | r9
            int r7 = r7 * 662
            int r7 = r7 + r12
            r8 = r3 & r7
            r7 = r7 | r3
            int r8 = r8 + r7
            int r7 = r8 << 13
            r7 = r7 ^ r8
            int r8 = r7 >>> 17
            int r9 = ~r8
            r9 = r9 & r7
            int r7 = ~r7
            r7 = r7 & r8
            r7 = r7 | r9
            r8 = 5
            int r9 = r7 << 5
            int r8 = ~r9
            r8 = r8 & r7
            int r7 = ~r7
            r7 = r7 & r9
            r7 = r7 | r8
            r8 = 2
            r9 = r6[r8]
            int[] r9 = (int[]) r9
            r4 = 0
            r9[r4] = r7
            goto L_0x028f
        L_0x0329:
            r7 = r6[r1]
            int[] r7 = (int[]) r7
            r7 = r7[r4]
            if (r7 == r2) goto L_0x0332
            return r6
        L_0x0332:
            java.lang.String r6 = ""
            int r6 = android.view.KeyEvent.keyCodeFromString(r6)
            r7 = r6 ^ 15
            r6 = r6 & 15
            int r6 = r6 << r1
            int r37 = r7 + r6
            java.lang.String r6 = ""
            java.lang.String r7 = ""
            int r6 = android.text.TextUtils.indexOf(r6, r7)
            r7 = 20
            r8 = r6 | 20
            int r8 = r8 << r1
            r6 = r6 ^ r7
            int r39 = r8 - r6
            java.lang.String r6 = ""
            java.lang.String r7 = ""
            int r6 = android.text.TextUtils.indexOf(r6, r7)
            int r6 = -r6
            r7 = r6 ^ 236(0xec, float:3.31E-43)
            r6 = r6 & 236(0xec, float:3.31E-43)
            int r6 = r6 << r1
            int r40 = r7 + r6
            java.lang.String r41 = "￿\u0007￉\u0010\n\u0002\t\b￿￹\r\n￻�￿￉\r\u0013\r\u000e"
            java.lang.Object[] r6 = new java.lang.Object[r1]
            r38 = 0
            r42 = r6
            g(r37, r38, r39, r40, r41, r42)
            r4 = 0
            r6 = r6[r4]
            java.lang.String r6 = (java.lang.String) r6
            r1 = 1
            java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch:{ all -> 0x0158 }
            r7[r4] = r6     // Catch:{ all -> 0x0158 }
            r6 = 438109553(0x1a1d0571, float:3.2471235E-23)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x0158 }
            if (r6 != 0) goto L_0x03c4
            int r6 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0158 }
            r8 = 8
            int r6 = r6 >> r8
            int r37 = 23 - r6
            int r6 = android.graphics.Color.rgb(r4, r4, r4)     // Catch:{ all -> 0x0158 }
            r8 = -16752997(0xffffffffff005e9b, float:-1.706324E38)
            int r8 = r8 - r6
            char r6 = (char) r8     // Catch:{ all -> 0x0158 }
            java.lang.String r8 = ""
            r9 = 48
            int r8 = android.text.TextUtils.lastIndexOf(r8, r9, r4, r4)     // Catch:{ all -> 0x0158 }
            int r8 = r8 + 2020
            int r9 = $$b     // Catch:{ all -> 0x0158 }
            r9 = r9 & 3
            byte r9 = (byte) r9     // Catch:{ all -> 0x0158 }
            r1 = 1
            int r12 = r9 + -1
            byte r12 = (byte) r12     // Catch:{ all -> 0x0158 }
            byte r13 = (byte) r12     // Catch:{ all -> 0x0158 }
            java.lang.Object[] r14 = new java.lang.Object[r1]     // Catch:{ all -> 0x0158 }
            l(r9, r12, r13, r14)     // Catch:{ all -> 0x0158 }
            r4 = 0
            r9 = r14[r4]     // Catch:{ all -> 0x0158 }
            r42 = r9
            java.lang.String r42 = (java.lang.String) r42     // Catch:{ all -> 0x0158 }
            java.lang.Class[] r9 = new java.lang.Class[r1]     // Catch:{ all -> 0x0158 }
            java.lang.Class<java.lang.String> r12 = java.lang.String.class
            r9[r4] = r12     // Catch:{ all -> 0x0158 }
            r40 = -897171105(0xffffffffca86415f, float:-4399279.5)
            r41 = 0
            r38 = r6
            r39 = r8
            r43 = r9
            java.lang.Object r6 = com.facetec.sdk.jf.c(r37, r38, r39, r40, r41, r42, r43)     // Catch:{ all -> 0x0158 }
        L_0x03c4:
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0158 }
            r8 = 0
            java.lang.Object r6 = r6.invoke(r8, r7)     // Catch:{ all -> 0x0158 }
            java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x0158 }
            long r6 = r6.longValue()     // Catch:{ all -> 0x0158 }
            r8 = 301766077(0x11fc95bd, float:3.9850873E-28)
            long r8 = (long) r8
            int r12 = android.os.Process.myPid()
            r13 = 477(0x1dd, float:6.68E-43)
            long r13 = (long) r13
            long r13 = r13 * r8
            r15 = -475(0xfffffffffffffe25, float:NaN)
            long r1 = (long) r15
            long r1 = r1 * r6
            long r1 = r1 + r13
            r13 = -476(0xfffffffffffffe24, float:NaN)
            long r13 = (long) r13
            long r31 = r8 ^ r10
            long r31 = r31 | r6
            long r31 = r31 ^ r10
            long r6 = r6 ^ r10
            long r33 = r6 | r8
            r15 = r5
            long r4 = (long) r12
            long r33 = r33 | r4
            long r33 = r33 ^ r10
            long r31 = r31 | r33
            long r13 = r13 * r31
            long r13 = r13 + r1
            r1 = 952(0x3b8, float:1.334E-42)
            long r1 = (long) r1
            long r1 = r1 * r33
            long r1 = r1 + r13
            r12 = 476(0x1dc, float:6.67E-43)
            long r12 = (long) r12
            long r4 = r4 ^ r10
            long r4 = r4 | r6
            long r4 = r4 | r8
            long r4 = r4 ^ r10
            long r12 = r12 * r4
            long r12 = r12 + r1
            r1 = -599874705(0xffffffffdc3ea36f, float:-2.14639771E17)
            long r1 = (long) r1
            long r12 = r12 + r1
            long r1 = r12 >> r22
            int r2 = (int) r1
            r1 = -275106839(0xffffffffef9a33e9, float:-9.544689E28)
            r1 = r1 | r15
            int r1 = ~r1
            r4 = 1712333249(0x661021c1, float:1.7016086E23)
            r1 = r1 | r4
            int r1 = r1 * -828
            r4 = 1754752898(0x68976782, float:5.719894E24)
            int r1 = r1 + r4
            r4 = -275106839(0xffffffffef9a33e9, float:-9.544689E28)
            r4 = r4 | r15
            r5 = -828(0xfffffffffffffcc4, float:NaN)
            r6 = 155195176(0x9401728, float:2.3122047E-33)
            int r1 = android.support.v4.media.session.h.k(r4, r5, r1, r6)
            r1 = r1 & r2
            int r2 = (int) r12
            r4 = 1793537343(0x6ae7353f, float:1.3975666E26)
            r5 = r15 | r4
            int r5 = ~r5
            r6 = -2146399552(0xffffffff80108ac0, float:-1.519142E-39)
            r5 = r5 | r6
            int r5 = r5 * -160
            r6 = -466937099(0xffffffffe42b1af5, float:-1.2625343E22)
            int r5 = r5 + r6
            r6 = -1064203543(0xffffffffc0918ae9, float:-4.548207)
            r6 = r6 | r15
            int r6 = ~r6
            r4 = r4 | r6
            int r4 = r4 * 160
            int r4 = r4 + r5
            r2 = r2 & r4
            r4 = r1 ^ r2
            r1 = r1 & r2
            r1 = r1 | r4
            if (r1 == 0) goto L_0x052c
            r1 = 5
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r1 = 1
            int[] r5 = new int[r1]
            r4 = 0
            r2[r4] = r5
            int[] r6 = new int[r1]
            r2[r1] = r6
            int[] r7 = new int[r1]
            r8 = 2
            r2[r8] = r7
            r8 = r62
            r7 = r8 & 60
            int r7 = ~r7
            r9 = r8 | 60
            r7 = r7 & r9
            int[] r5 = (int[]) r5
            r4 = 0
            r5[r4] = r8
            int[] r6 = (int[]) r6
            r6[r4] = r7
            r5 = 0
            r2[r25] = r5
            r2[r26] = r5
            r5 = 840286307(0x3215c063, float:8.716685E-9)
            r5 = r5 | r15
            int r5 = ~r5
            r6 = 216674048(0xcea2f00, float:3.6081696E-31)
            r5 = r5 | r6
            r6 = 184(0xb8, float:2.58E-43)
            int r5 = r5 * 184
            r7 = -2017001635(0xffffffff87c6ff5d, float:-2.9941818E-34)
            int r5 = r5 + r7
            r7 = 806682657(0x30150021, float:5.420607E-10)
            r7 = r7 | r8
            int r7 = r7 * -184
            int r7 = r7 + r5
            r5 = -250277699(0xfffffffff11510bd, float:-7.38136E29)
            r5 = r5 | r15
            int r5 = ~r5
            int r5 = r5 * 184
            int r5 = r5 + r7
            int r6 = com.facetec.sdk.ov.AnonymousClass2.b()
            int r7 = r5 * 868
            int r7 = -r7
            int r7 = -r7
            r9 = 13888(0x3640, float:1.9461E-41)
            r12 = r9 ^ r7
            r7 = r7 & r9
            r1 = 1
            int r7 = r7 << r1
            int r12 = r12 + r7
            int r7 = ~r6
            r9 = -17
            r13 = r9 ^ r7
            r14 = r9 & r7
            r13 = r13 | r14
            int r13 = ~r13
            int r14 = ~r5
            int r1 = ~r6
            r1 = r1 | r14
            int r1 = ~r1
            r1 = r1 | r13
            int r1 = r1 * -867
            int r1 = r1 + r12
            r12 = r9 ^ r14
            r13 = r9 & r14
            r12 = r12 | r13
            int r12 = ~r12
            r13 = r9 ^ r6
            r14 = r9 & r6
            r9 = r13 | r14
            int r9 = ~r9
            r13 = r12 ^ r9
            r9 = r9 & r12
            r9 = r9 | r13
            int r12 = ~r5
            r13 = r12 ^ r6
            r14 = r12 & r6
            r13 = r13 | r14
            int r13 = ~r13
            r14 = r9 ^ r13
            r9 = r9 & r13
            r9 = r9 | r14
            int r9 = r9 * -1734
            int r9 = -r9
            int r9 = -r9
            r13 = r1 & r9
            r1 = r1 | r9
            int r13 = r13 + r1
            r1 = -17
            r9 = r1 ^ r12
            r14 = r1 & r12
            r9 = r9 | r14
            r7 = r7 | r9
            int r7 = ~r7
            r9 = r1 ^ r5
            r5 = r5 & r1
            r1 = r9 | r5
            r1 = r1 | r6
            int r1 = ~r1
            r5 = r7 ^ r1
            r1 = r1 & r7
            r1 = r1 | r5
            r5 = 16
            r7 = r12 ^ 16
            r9 = r12 & 16
            r5 = r7 | r9
            r7 = r5 ^ r6
            r5 = r5 & r6
            r5 = r5 | r7
            int r5 = ~r5
            r6 = r1 ^ r5
            r1 = r1 & r5
            r1 = r1 | r6
            int r1 = r1 * 867
            r5 = r13 ^ r1
            r1 = r1 & r13
            r6 = 1
            int r1 = r1 << r6
            int r5 = r5 + r1
            r1 = r3 ^ r5
            r5 = r5 & r3
            int r5 = r5 << r6
            int r1 = r1 + r5
            int r5 = r1 << 13
            r7 = r1 & r5
            int r7 = ~r7
            r1 = r1 | r5
            r1 = r1 & r7
            int r5 = r1 >>> 17
            r1 = r1 ^ r5
            r5 = 5
            int r7 = r1 << 5
            r9 = r1 & r7
            int r9 = ~r9
            r1 = r1 | r7
            r1 = r1 & r9
            r7 = 2
            r9 = r2[r7]
            int[] r9 = (int[]) r9
            r4 = 0
            r9[r4] = r1
        L_0x052a:
            r1 = 1
            goto L_0x05a4
        L_0x052c:
            r8 = r62
            r4 = 0
            r5 = 5
            r7 = 2
            java.lang.Object[] r2 = new java.lang.Object[r5]
            r1 = 1
            int[] r5 = new int[r1]
            r2[r4] = r5
            int[] r6 = new int[r1]
            r2[r1] = r6
            int[] r9 = new int[r1]
            r2[r7] = r9
            int[] r5 = (int[]) r5
            r5[r4] = r8
            int[] r6 = (int[]) r6
            r6[r4] = r8
            r5 = 0
            r2[r25] = r5
            r2[r26] = r5
            java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
            long r5 = r5.maxMemory()
            int r6 = (int) r5
            int r5 = ~r6
            r7 = 1056940031(0x3eff9fff, float:0.49926755)
            r7 = r7 | r5
            int r7 = ~r7
            r9 = 33623974(0x2010fa6, float:9.481914E-38)
            r7 = r7 | r9
            r9 = 220(0xdc, float:3.08E-43)
            int r7 = r7 * 220
            r9 = -730288983(0xffffffffd478aca9, float:-4.27219458E12)
            int r7 = r7 + r9
            r9 = 715362223(0x2aa38faf, float:2.9054317E-13)
            r5 = r5 | r9
            int r5 = ~r5
            r9 = 375201782(0x165d1ff6, float:1.7862323E-25)
            r5 = r5 | r9
            int r5 = r5 * -440
            int r5 = r5 + r7
            r7 = 1056940031(0x3eff9fff, float:0.49926755)
            r6 = r6 | r7
            r7 = 220(0xdc, float:3.08E-43)
            int r6 = r6 * 220
            int r6 = r6 + r5
            int r5 = -r6
            int r5 = -r5
            r6 = r3 | r5
            r1 = 1
            int r6 = r6 << r1
            r5 = r5 ^ r3
            int r6 = r6 - r5
            int r5 = r6 << 13
            int r7 = ~r5
            r7 = r7 & r6
            int r6 = ~r6
            r5 = r5 & r6
            r5 = r5 | r7
            int r6 = r5 >>> 17
            int r7 = ~r6
            r7 = r7 & r5
            int r5 = ~r5
            r5 = r5 & r6
            r5 = r5 | r7
            r6 = 5
            int r7 = r5 << 5
            int r6 = ~r7
            r6 = r6 & r5
            int r5 = ~r5
            r5 = r5 & r7
            r5 = r5 | r6
            r6 = 2
            r7 = r2[r6]
            int[] r7 = (int[]) r7
            r4 = 0
            r7[r4] = r5
            goto L_0x052a
        L_0x05a4:
            r5 = r2[r1]
            int[] r5 = (int[]) r5
            r5 = r5[r4]
            if (r5 == r8) goto L_0x05ad
            return r2
        L_0x05ad:
            r2 = 18
            int[] r2 = new int[r2]
            r2 = {-747064937, 146392356, 1786295373, 1607672168, -208921136, -34049254, 2139231208, -1898920091, -292456972, -1889915229, 858108463, 627348665, 177101105, 1656375773, -999616230, 1581927460, -294138277, 287103678} // fill-array
            r5 = 0
            int r7 = android.widget.ExpandableListView.getPackedPositionGroup(r5)
            int r5 = com.facetec.sdk.gj.b()
            int r6 = r7 * 370
            r9 = r6 | 13320(0x3408, float:1.8665E-41)
            r1 = 1
            int r9 = r9 << r1
            r6 = r6 ^ 13320(0x3408, float:1.8665E-41)
            int r9 = r9 - r6
            r6 = r7 ^ 36
            r12 = r7 & 36
            r6 = r6 | r12
            int r12 = ~r5
            r13 = r6 ^ r12
            r6 = r6 & r12
            r6 = r6 | r13
            int r6 = r6 * -369
            int r6 = r6 + r9
            int r9 = ~r7
            r13 = r9 ^ r12
            r9 = r9 & r12
            r9 = r9 | r13
            int r9 = ~r9
            r12 = r9 ^ 36
            r9 = r9 & 36
            r9 = r9 | r12
            int r9 = r9 * -369
            r12 = r6 | r9
            r1 = 1
            int r12 = r12 << r1
            r6 = r6 ^ r9
            int r12 = r12 - r6
            r6 = -37
            r9 = r6 ^ r7
            r6 = r6 & r7
            r6 = r6 | r9
            int r6 = ~r6
            r9 = r7 ^ r5
            r13 = r7 & r5
            r9 = r9 | r13
            int r9 = ~r9
            r13 = r6 ^ r9
            r6 = r6 & r9
            r6 = r6 | r13
            int r7 = ~r7
            int r5 = ~r5
            r9 = r7 ^ r5
            r5 = r5 & r7
            r5 = r5 | r9
            r5 = r5 | 36
            int r5 = ~r5
            r7 = r6 ^ r5
            r5 = r5 & r6
            r5 = r5 | r7
            int r5 = r5 * 369
            int r5 = r5 + r12
            r1 = 1
            java.lang.Object[] r6 = new java.lang.Object[r1]
            k(r2, r5, r6)
            r2 = 0
            r4 = r6[r2]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object[] r5 = new java.lang.Object[r1]     // Catch:{ all -> 0x0158 }
            r5[r2] = r4     // Catch:{ all -> 0x0158 }
            r4 = 649460466(0x26b5faf2, float:1.2627417E-15)
            java.lang.Object r6 = com.facetec.sdk.jf.c((int) r4)     // Catch:{ all -> 0x0158 }
            if (r6 != 0) goto L_0x0660
            int r4 = android.graphics.ImageFormat.getBitsPerPixel(r2)     // Catch:{ all -> 0x0158 }
            int r37 = 22 - r4
            java.lang.String r4 = ""
            r6 = 48
            int r4 = android.text.TextUtils.indexOf(r4, r6, r2)     // Catch:{ all -> 0x0158 }
            int r4 = r4 + 24220
            char r6 = (char) r4     // Catch:{ all -> 0x0158 }
            int r4 = android.os.Process.getThreadPriority(r2)     // Catch:{ all -> 0x0158 }
            r7 = 20
            int r4 = r4 + r7
            r7 = 6
            int r4 = r4 >> r7
            int r7 = r4 + 2019
            byte r4 = (byte) r2     // Catch:{ all -> 0x0158 }
            byte r9 = (byte) r4     // Catch:{ all -> 0x0158 }
            byte r12 = (byte) r9     // Catch:{ all -> 0x0158 }
            r1 = 1
            java.lang.Object[] r13 = new java.lang.Object[r1]     // Catch:{ all -> 0x0158 }
            l(r4, r9, r12, r13)     // Catch:{ all -> 0x0158 }
            r4 = r13[r2]     // Catch:{ all -> 0x0158 }
            r42 = r4
            java.lang.String r42 = (java.lang.String) r42     // Catch:{ all -> 0x0158 }
            java.lang.Class[] r9 = new java.lang.Class[r1]     // Catch:{ all -> 0x0158 }
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            r9[r2] = r4     // Catch:{ all -> 0x0158 }
            r40 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
            r41 = 0
            r38 = r6
            r39 = r7
            r43 = r9
            java.lang.Object r6 = com.facetec.sdk.jf.c(r37, r38, r39, r40, r41, r42, r43)     // Catch:{ all -> 0x0158 }
        L_0x0660:
            java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x0158 }
            r2 = 0
            java.lang.Object r5 = r6.invoke(r2, r5)     // Catch:{ all -> 0x0158 }
            java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x0158 }
            long r5 = r5.longValue()     // Catch:{ all -> 0x0158 }
            r2 = 178787140(0xaa81344, float:1.6185058E-32)
            long r12 = (long) r2
            r2 = 615(0x267, float:8.62E-43)
            long r1 = (long) r2
            long r1 = r1 * r12
            r7 = -613(0xfffffffffffffd9b, float:NaN)
            long r3 = (long) r7
            long r3 = r3 * r5
            long r3 = r3 + r1
            r1 = 614(0x266, float:8.6E-43)
            long r1 = (long) r1
            r7 = r15
            long r14 = (long) r8
            long r16 = r12 ^ r10
            long r23 = r16 | r5
            long r23 = r23 ^ r10
            long r30 = r14 | r23
            long r32 = r5 ^ r10
            long r34 = r32 | r12
            long r34 = r34 ^ r10
            long r30 = r30 | r34
            long r30 = r30 * r1
            long r30 = r30 + r3
            r3 = -1228(0xfffffffffffffb34, float:NaN)
            long r3 = (long) r3
            long r14 = r14 ^ r10
            long r34 = r16 | r14
            long r34 = r34 ^ r10
            long r23 = r34 | r23
            long r34 = r14 | r5
            long r34 = r34 ^ r10
            long r23 = r23 | r34
            long r3 = r3 * r23
            long r3 = r3 + r30
            long r16 = r16 | r32
            long r16 = r16 | r14
            long r16 = r16 ^ r10
            long r12 = r12 | r14
            long r5 = r5 | r12
            long r5 = r5 ^ r10
            long r5 = r16 | r5
            long r1 = r1 * r5
            long r1 = r1 + r3
            r3 = -1045288120(0xffffffffc1b22b48, float:-22.271133)
            long r3 = (long) r3
            long r1 = r1 + r3
            long r3 = r1 >> r22
            int r4 = (int) r3
            r3 = -1052713(0xffffffffffefefd7, float:NaN)
            r3 = r3 | r8
            int r3 = ~r3
            r5 = 1111851264(0x42458100, float:49.375977)
            r3 = r3 | r5
            int r3 = r3 * 501
            r5 = -2076884382(0xffffffff84354262, float:-2.130693E-36)
            int r3 = r3 + r5
            r5 = -1052713(0xffffffffffefefd7, float:NaN)
            r5 = r5 | r7
            int r5 = ~r5
            int r5 = r5 * 501
            int r5 = r5 + r3
            r3 = r4 & r5
            int r2 = (int) r1
            r1 = 546808538(0x2097a2da, float:2.568816E-19)
            int r1 = android.support.v4.media.session.h.i(r1)
            int r4 = ~r1
            r5 = -2126948854(0xffffffff8139560a, float:-3.4040864E-38)
            r5 = r5 | r4
            int r5 = ~r5
            r6 = 713424992(0x2a860060, float:2.3803442E-13)
            r5 = r5 | r6
            r6 = -730792033(0xffffffffd470ff9f, float:-4.14032305E12)
            r9 = r6 | r4
            int r9 = ~r9
            r5 = r5 | r9
            r9 = 2144315893(0x7fcfa9f5, float:NaN)
            r9 = r9 | r1
            int r9 = ~r9
            r5 = r5 | r9
            int r5 = r5 * -84
            r9 = -1905160647(0xffffffff8e718e39, float:-2.9774021E-30)
            int r5 = r5 + r9
            r1 = r1 | r6
            int r1 = ~r1
            r6 = 2126948853(0x7ec6a9f5, float:1.3203481E38)
            r1 = r1 | r6
            r6 = 730792032(0x2b8f0060, float:1.0160865E-12)
            r4 = r4 | r6
            int r4 = ~r4
            r1 = r1 | r4
            int r1 = r1 * -84
            int r1 = r1 + r5
            r5 = -2144315894(0xffffffff8030560a, float:-4.438969E-39)
            r4 = r4 | r5
            int r4 = r4 * 84
            int r4 = r4 + r1
            r1 = r2 & r4
            r1 = r1 | r3
            if (r1 == 0) goto L_0x0782
            r1 = 5
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r1 = 1
            int[] r3 = new int[r1]
            r4 = 0
            r2[r4] = r3
            int[] r5 = new int[r1]
            r2[r1] = r5
            int[] r6 = new int[r1]
            r9 = 2
            r2[r9] = r6
            r6 = r8 ^ 80
            int[] r3 = (int[]) r3
            r3[r4] = r8
            int[] r5 = (int[]) r5
            r5[r4] = r6
            r3 = 0
            r2[r25] = r3
            r2[r26] = r3
            long r5 = android.os.Process.getElapsedCpuTime()
            int r3 = (int) r5
            int r3 = ~r3
            r5 = 1029958094(0x3d63e9ce, float:0.055642895)
            r6 = r3 | r5
            int r6 = ~r6
            r9 = -1073737184(0xffffffffc0001220, float:-2.0011063)
            r6 = r6 | r9
            int r6 = r6 * -160
            r9 = -493231387(0xffffffffe299e2e5, float:-1.4193507E21)
            int r6 = r6 + r9
            r9 = -60605912(0xfffffffffc633a28, float:-4.7193237E36)
            r3 = r3 | r9
            int r3 = ~r3
            r3 = r3 | r5
            int r3 = r3 * 160
            int r3 = r3 + r6
            r5 = 16
            r6 = r3 & 16
            r3 = r3 | r5
            int r6 = r6 + r3
            int r3 = -r6
            int r3 = -r3
            r5 = r64
            r6 = r5 & r3
            r3 = r3 | r5
            int r6 = r6 + r3
            int r3 = r6 << 13
            r9 = r6 & r3
            int r9 = ~r9
            r3 = r3 | r6
            r3 = r3 & r9
            int r6 = r3 >>> 17
            r9 = r3 & r6
            int r9 = ~r9
            r3 = r3 | r6
            r3 = r3 & r9
            r6 = 5
            int r9 = r3 << 5
            r3 = r3 ^ r9
            r9 = 2
            r12 = r2[r9]
            int[] r12 = (int[]) r12
            r4 = 0
            r12[r4] = r3
        L_0x0780:
            r1 = 1
            goto L_0x07e6
        L_0x0782:
            r5 = r64
            r4 = 0
            r6 = 5
            r9 = 2
            java.lang.Object[] r2 = new java.lang.Object[r6]
            r1 = 1
            int[] r3 = new int[r1]
            r2[r4] = r3
            int[] r6 = new int[r1]
            r2[r1] = r6
            int[] r12 = new int[r1]
            r2[r9] = r12
            int[] r3 = (int[]) r3
            r3[r4] = r8
            int[] r6 = (int[]) r6
            r6[r4] = r8
            r3 = 0
            r2[r25] = r3
            r2[r26] = r3
            r3 = 1073737461(0x3fffeef5, float:1.9994799)
            r3 = r3 | r7
            int r3 = ~r3
            r6 = 16826544(0x100c0b0, float:2.3648134E-38)
            r3 = r3 | r6
            r6 = 220(0xdc, float:3.08E-43)
            int r3 = r3 * 220
            r6 = -342622703(0xffffffffeb93fe11, float:-3.5782378E26)
            int r3 = r3 + r6
            r6 = 421642484(0x1921c0f4, float:8.3624715E-24)
            r6 = r6 | r7
            int r6 = ~r6
            r9 = 668921521(0x27deeeb1, float:6.1876168E-15)
            r6 = r6 | r9
            int r6 = r6 * -440
            int r6 = r6 + r3
            r3 = 1073737461(0x3fffeef5, float:1.9994799)
            r3 = r3 | r8
            r9 = 220(0xdc, float:3.08E-43)
            int r3 = android.support.v4.media.session.h.k(r3, r9, r6, r5)
            int r6 = r3 << 13
            r9 = r3 & r6
            int r9 = ~r9
            r3 = r3 | r6
            r3 = r3 & r9
            int r6 = r3 >>> 17
            r9 = r3 & r6
            int r9 = ~r9
            r3 = r3 | r6
            r3 = r3 & r9
            r6 = 5
            int r9 = r3 << 5
            int r6 = ~r9
            r6 = r6 & r3
            int r3 = ~r3
            r3 = r3 & r9
            r3 = r3 | r6
            int[] r12 = (int[]) r12
            r4 = 0
            r12[r4] = r3
            goto L_0x0780
        L_0x07e6:
            r3 = r2[r1]
            int[] r3 = (int[]) r3
            r3 = r3[r4]
            if (r3 == r8) goto L_0x07ef
            return r2
        L_0x07ef:
            int r2 = android.graphics.Color.green(r4)
            int r3 = com.facetec.sdk.ea.AnonymousClass3.c()
            int r6 = r2 * -112
            int r6 = r6 + -1792
            int r9 = ~r3
            r12 = -17
            r13 = r12 | r9
            int r12 = ~r13
            r13 = r2 ^ r12
            r12 = r12 & r2
            r12 = r12 | r13
            int r12 = r12 * 226
            int r12 = -r12
            int r12 = -r12
            r13 = r6 ^ r12
            r6 = r6 & r12
            r1 = 1
            int r6 = r6 << r1
            int r13 = r13 + r6
            int r6 = ~r2
            r12 = 16
            r14 = r6 ^ 16
            r15 = r6 & 16
            r12 = r14 | r15
            int r12 = ~r12
            r14 = r6 ^ r3
            r6 = r6 & r3
            r6 = r6 | r14
            int r6 = ~r6
            r14 = r12 ^ r6
            r6 = r6 & r12
            r6 = r6 | r14
            r12 = -17
            r14 = r12 ^ r9
            r9 = r9 & r12
            r9 = r9 | r14
            r2 = r2 | r9
            int r2 = ~r2
            r9 = r6 ^ r2
            r2 = r2 & r6
            r2 = r2 | r9
            int r2 = r2 * -113
            r6 = r13 ^ r2
            r2 = r2 & r13
            r1 = 1
            int r2 = r2 << r1
            int r6 = r6 + r2
            r2 = -17
            r9 = r2 ^ r3
            r3 = r3 & r2
            r2 = r9 | r3
            int r2 = ~r2
            int r2 = r2 * 113
            r3 = r6 ^ r2
            r2 = r2 & r6
            int r2 = r2 << r1
            int r12 = r3 + r2
            int r2 = android.view.ViewConfiguration.getLongPressTimeout()
            r3 = 16
            int r2 = r2 >> r3
            r3 = r2 | 42
            int r3 = r3 << r1
            r2 = r2 ^ 42
            int r14 = r3 - r2
            java.lang.String r2 = ""
            r3 = 0
            int r2 = android.text.TextUtils.getCapsMode(r2, r3, r3)
            int r2 = -r2
            r3 = r2 & 228(0xe4, float:3.2E-43)
            r2 = r2 | 228(0xe4, float:3.2E-43)
            int r15 = r3 + r2
            java.lang.String r16 = "\u0005￐\u000f\u0011\u0005￑\u0003\u0016\u0003\u0006￑\u0003\u0016\u0003\u0006￑\u000f\u0018￑\u0007\u0005\u0003\u0012\u0015￐\u000e\u0003\u0017\u0006￐\u0006\u000b\u0011\u0014\u0006\u0010\u0003￐\u0007\u0010\u0011\u000e"
            r1 = 1
            java.lang.Object[] r2 = new java.lang.Object[r1]
            r13 = 1
            r17 = r2
            g(r12, r13, r14, r15, r16, r17)
            r3 = 0
            r2 = r2[r3]
            java.lang.String r2 = (java.lang.String) r2
            r1 = 1
            java.lang.Object[] r6 = new java.lang.Object[r1]     // Catch:{ all -> 0x0158 }
            r6[r3] = r2     // Catch:{ all -> 0x0158 }
            r2 = 649460466(0x26b5faf2, float:1.2627417E-15)
            java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0158 }
            if (r2 != 0) goto L_0x08ba
            long r12 = android.widget.ExpandableListView.getPackedPositionForChild(r3, r3)     // Catch:{ all -> 0x0158 }
            r14 = 0
            int r2 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r12 = 22 - r2
            int r2 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0158 }
            r4 = 16
            int r2 = r2 >> r4
            int r2 = r2 + 24219
            char r13 = (char) r2     // Catch:{ all -> 0x0158 }
            int r2 = android.view.Gravity.getAbsoluteGravity(r3, r3)     // Catch:{ all -> 0x0158 }
            int r14 = 2019 - r2
            byte r2 = (byte) r3     // Catch:{ all -> 0x0158 }
            byte r4 = (byte) r2     // Catch:{ all -> 0x0158 }
            byte r9 = (byte) r4     // Catch:{ all -> 0x0158 }
            r1 = 1
            java.lang.Object[] r15 = new java.lang.Object[r1]     // Catch:{ all -> 0x0158 }
            l(r2, r4, r9, r15)     // Catch:{ all -> 0x0158 }
            r2 = r15[r3]     // Catch:{ all -> 0x0158 }
            r17 = r2
            java.lang.String r17 = (java.lang.String) r17     // Catch:{ all -> 0x0158 }
            java.lang.Class[] r2 = new java.lang.Class[r1]     // Catch:{ all -> 0x0158 }
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            r2[r3] = r4     // Catch:{ all -> 0x0158 }
            r15 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
            r16 = 0
            r18 = r2
            java.lang.Object r2 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x0158 }
        L_0x08ba:
            java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0158 }
            r3 = 0
            java.lang.Object r2 = r2.invoke(r3, r6)     // Catch:{ all -> 0x0158 }
            java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x0158 }
            long r2 = r2.longValue()     // Catch:{ all -> 0x0158 }
            r6 = 891998846(0x352ad27e, float:6.363624E-7)
            long r12 = (long) r6
            int r6 = android.support.v4.media.session.h.h()
            r9 = -523(0xfffffffffffffdf5, float:NaN)
            long r14 = (long) r9
            long r14 = r14 * r12
            r9 = 263(0x107, float:3.69E-43)
            long r4 = (long) r9
            long r4 = r4 * r2
            long r4 = r4 + r14
            r9 = 262(0x106, float:3.67E-43)
            long r14 = (long) r9
            long r16 = r12 ^ r10
            long r16 = r16 | r2
            long r16 = r16 ^ r10
            long r2 = r2 ^ r10
            long r12 = r12 | r2
            long r12 = r12 ^ r10
            long r18 = r16 | r12
            r63 = r7
            long r6 = (long) r6
            long r23 = r2 | r6
            long r23 = r23 ^ r10
            long r18 = r18 | r23
            long r18 = r18 * r14
            long r18 = r18 + r4
            r4 = -786(0xfffffffffffffcee, float:NaN)
            long r4 = (long) r4
            long r4 = r4 * r12
            long r4 = r4 + r18
            long r6 = r6 ^ r10
            long r2 = r2 | r6
            long r2 = r2 ^ r10
            long r2 = r2 | r16
            long r2 = r2 | r12
            long r14 = r14 * r2
            long r14 = r14 + r4
            r2 = -1758499826(0xffffffff972f6c0e, float:-5.6681934E-25)
            long r2 = (long) r2
            long r14 = r14 + r2
            long r2 = r14 >> r22
            int r3 = (int) r2
            long r4 = android.os.SystemClock.elapsedRealtime()
            int r2 = (int) r4
            int r4 = ~r2
            r5 = -1250602278(0xffffffffb57552da, float:-9.139018E-7)
            r5 = r5 | r4
            int r5 = r5 * -369
            r6 = -802173004(0xffffffffd02fcfb4, float:-1.17984993E10)
            int r5 = r5 + r6
            r6 = 1519037733(0x5a8aad25, float:1.95169606E16)
            r6 = r6 | r4
            int r6 = ~r6
            r7 = -1338703152(0xffffffffb03502d0, float:-6.5851413E-10)
            r6 = r6 | r7
            int r6 = r6 * -369
            int r6 = r6 + r5
            r5 = -1519037734(0xffffffffa57552da, float:-2.1278434E-16)
            r2 = r2 | r5
            int r2 = ~r2
            r5 = 268435456(0x10000000, float:2.5243549E-29)
            r2 = r2 | r5
            r5 = -88100875(0xfffffffffabfaff5, float:-4.9764877E35)
            r4 = r4 | r5
            int r4 = ~r4
            r2 = r2 | r4
            int r2 = r2 * 369
            int r2 = r2 + r6
            r2 = r2 & r3
            int r3 = (int) r14
            r4 = 1460425235(0x570c5213, float:1.54284134E14)
            r4 = r4 | r8
            int r4 = ~r4
            r5 = -1466826364(0xffffffffa8920184, float:-1.6209913E-14)
            r4 = r4 | r5
            int r4 = r4 * -283
            r5 = 62740289(0x3bd5741, float:1.1128454E-36)
            int r4 = r4 + r5
            r5 = -6401129(0xffffffffff9e5397, float:NaN)
            r5 = r5 | r8
            int r5 = ~r5
            int r5 = r5 * 283
            int r5 = r5 + r4
            r3 = r3 & r5
            r2 = r2 | r3
            if (r2 == 0) goto L_0x09f9
            r2 = 5
            java.lang.Object[] r3 = new java.lang.Object[r2]
            r1 = 1
            int[] r2 = new int[r1]
            r4 = 0
            r3[r4] = r2
            int[] r5 = new int[r1]
            r3[r1] = r5
            int[] r6 = new int[r1]
            r1 = 2
            r3[r1] = r6
            r1 = r8 & 90
            int r1 = ~r1
            r6 = r8 | 90
            r1 = r1 & r6
            int[] r2 = (int[]) r2
            r4 = 0
            r2[r4] = r8
            int[] r5 = (int[]) r5
            r5[r4] = r1
            r1 = 0
            r3[r25] = r1
            r3[r26] = r1
            r1 = 318325164(0x12f941ac, float:1.5730299E-27)
            r1 = r63 | r1
            int r1 = ~r1
            r2 = 284688388(0x10f80004, float:9.7818776E-29)
            r2 = r2 | r1
            int r2 = r2 * -374
            r5 = 494586381(0x1d7aca0d, float:3.3191682E-21)
            int r2 = r2 + r5
            r5 = 33636776(0x20141a8, float:9.496266E-38)
            r1 = r1 | r5
            int r1 = r1 * 374
            int r1 = r1 + r2
            int r2 = com.facetec.sdk.gd.AnonymousClass17.b()
            int r5 = r1 * 949
            int r5 = -r5
            int r5 = -r5
            r6 = -15152(0xffffffffffffc4d0, float:NaN)
            r7 = r6 | r5
            r8 = 1
            int r7 = r7 << r8
            r5 = r5 ^ r6
            int r7 = r7 - r5
            int r1 = ~r1
            r5 = r1 ^ r2
            r6 = r1 & r2
            r5 = r5 | r6
            int r5 = ~r5
            r6 = -17
            r5 = r5 | r6
            int r5 = r5 * -948
            r8 = r7 | r5
            r9 = 1
            int r8 = r8 << r9
            r5 = r5 ^ r7
            int r8 = r8 - r5
            r5 = r6 ^ r1
            r6 = r6 & r1
            r5 = r5 | r6
            int r2 = ~r2
            r2 = r2 | r5
            int r2 = ~r2
            int r2 = r2 * -948
            r5 = r8 | r2
            r6 = 1
            int r5 = r5 << r6
            r2 = r2 ^ r8
            int r5 = r5 - r2
            r2 = 16
            r1 = r1 | r2
            int r1 = r1 * 948
            int r1 = -r1
            int r1 = -r1
            r2 = r5 & r1
            r1 = r1 | r5
            int r2 = r2 + r1
            int r1 = -r2
            int r1 = -r1
            r2 = r64
            r5 = r2 | r1
            r6 = 1
            int r5 = r5 << r6
            r1 = r1 ^ r2
            int r5 = r5 - r1
            int r1 = r5 << 13
            r2 = r5 & r1
            int r2 = ~r2
            r1 = r1 | r5
            r1 = r1 & r2
            int r2 = r1 >>> 17
            int r5 = ~r2
            r5 = r5 & r1
            int r1 = ~r1
            r1 = r1 & r2
            r1 = r1 | r5
            r5 = 5
            int r2 = r1 << 5
            r5 = r1 & r2
            int r5 = ~r5
            r1 = r1 | r2
            r1 = r1 & r5
            r6 = 2
            r2 = r3[r6]
            int[] r2 = (int[]) r2
            r4 = 0
            r2[r4] = r1
            return r3
        L_0x09f9:
            r2 = r64
            r4 = 0
            r5 = 5
            r6 = 2
            java.lang.Object[] r1 = new java.lang.Object[r5]
            r3 = 1
            int[] r5 = new int[r3]
            r1[r4] = r5
            int[] r7 = new int[r3]
            r1[r3] = r7
            int[] r9 = new int[r3]
            r1[r6] = r9
            int[] r5 = (int[]) r5
            r5[r4] = r8
            int[] r7 = (int[]) r7
            r7[r4] = r8
            r3 = 0
            r1[r25] = r3
            r1[r26] = r3
            int r3 = java.lang.Thread.activeCount()
            int r5 = ~r3
            r6 = -272187394(0xffffffffefc6bffe, float:-1.2302027E29)
            r5 = r5 | r6
            int r5 = ~r5
            int r5 = r5 * 433
            r6 = -953494600(0xffffffffc72ad3b8, float:-43731.72)
            int r5 = r5 + r6
            r6 = -751222613(0xffffffffd33940ab, float:-7.956539E11)
            r6 = r6 | r3
            int r6 = ~r6
            r7 = -339341394(0xffffffffebc60fae, float:-4.788827E26)
            r6 = r6 | r7
            int r6 = r6 * -433
            int r6 = r6 + r5
            r3 = r3 | r7
            int r3 = ~r3
            r5 = -1023410006(0xffffffffc30000aa, float:-128.0026)
            r3 = r3 | r5
            int r3 = r3 * 433
            int r3 = r3 + r6
            int r5 = com.facetec.sdk.ov.AnonymousClass2.b()
            int r6 = r3 * -494
            int r7 = r2 * -494
            r8 = r6 ^ r7
            r6 = r6 & r7
            r7 = 1
            int r6 = r6 << r7
            int r8 = r8 + r6
            r6 = r3 ^ r2
            r7 = r3 & r2
            r6 = r6 | r7
            int r6 = ~r6
            int r6 = r6 * -495
            int r6 = -r6
            int r6 = -r6
            r7 = r8 ^ r6
            r6 = r6 & r8
            r8 = 1
            int r6 = r6 << r8
            int r7 = r7 + r6
            int r5 = ~r5
            r6 = r3 ^ r5
            r8 = r3 & r5
            r6 = r6 | r8
            int r6 = r6 * 495
            int r6 = -r6
            int r6 = -r6
            r8 = r7 ^ r6
            r6 = r6 & r7
            r7 = 1
            int r6 = r6 << r7
            int r8 = r8 + r6
            int r6 = ~r3
            int r2 = ~r2
            r2 = r2 | r6
            int r2 = ~r2
            r6 = r5 ^ r3
            r3 = r3 & r5
            r3 = r3 | r6
            int r3 = ~r3
            r5 = r2 ^ r3
            r2 = r2 & r3
            r2 = r2 | r5
            int r2 = r2 * 495
            r3 = r8 | r2
            r5 = 1
            int r3 = r3 << r5
            r2 = r2 ^ r8
            int r3 = r3 - r2
            int r2 = r3 << 13
            int r5 = ~r2
            r5 = r5 & r3
            int r3 = ~r3
            r2 = r2 & r3
            r2 = r2 | r5
            int r3 = r2 >>> 17
            r5 = r2 & r3
            int r5 = ~r5
            r2 = r2 | r3
            r2 = r2 & r5
            r3 = 5
            int r3 = r2 << 5
            r5 = r2 & r3
            int r5 = ~r5
            r2 = r2 | r3
            r2 = r2 & r5
            r3 = 2
            r3 = r1[r3]
            int[] r3 = (int[]) r3
            r4 = 0
            r3[r4] = r2
            return r1
        L_0x0aa1:
            r8 = r2
            r2 = r3
            java.lang.String r3 = ""
            int r3 = android.view.MotionEvent.axisFromString(r3)     // Catch:{ all -> 0x2758 }
            int r3 = -r3
            int r3 = ~r3     // Catch:{ all -> 0x2758 }
            int r37 = 15 - r3
            r3 = 0
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)     // Catch:{ all -> 0x2758 }
            int r3 = -r5
            r5 = r3 ^ 23
            r3 = r3 & 23
            r9 = 1
            int r3 = r3 << r9
            int r39 = r5 + r3
            long r10 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x2758 }
            r18 = 0
            int r3 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            r5 = r3 | 234(0xea, float:3.28E-43)
            int r5 = r5 << r9
            r3 = r3 ^ 234(0xea, float:3.28E-43)
            int r40 = r5 - r3
            java.lang.String r41 = "￿￉￾\n\t\u000f\u0000\t\u000f￉￞\n\t\u000f\u0000\u0013\u000f￼\t￿\r\n\u0004"
            java.lang.Object[] r3 = new java.lang.Object[r9]     // Catch:{ all -> 0x2758 }
            r38 = 0
            r42 = r3
            g(r37, r38, r39, r40, r41, r42)     // Catch:{ all -> 0x2758 }
            r4 = 0
            r3 = r3[r4]     // Catch:{ all -> 0x2758 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x2758 }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x2758 }
            int r5 = android.view.KeyEvent.getDeadChar(r4, r4)     // Catch:{ all -> 0x2758 }
            r9 = 5
            int r37 = r5 + 5
            java.lang.String r5 = ""
            r9 = 48
            int r5 = android.text.TextUtils.indexOf(r5, r9, r4, r4)     // Catch:{ all -> 0x2758 }
            int r5 = -r5
            int r5 = ~r5     // Catch:{ all -> 0x2758 }
            int r39 = 12 - r5
            long r11 = android.widget.ExpandableListView.getPackedPositionForChild(r4, r4)     // Catch:{ all -> 0x2758 }
            r18 = 0
            int r5 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            int r5 = 232 - r5
            java.lang.String r41 = "\u0002￫￾\n\u0002\u0004\u0002\u0011￭￾\u0000\b￾\u0004"
            r9 = 1
            java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x2758 }
            r38 = 0
            r40 = r5
            r42 = r11
            g(r37, r38, r39, r40, r41, r42)     // Catch:{ all -> 0x2758 }
            r4 = 0
            r5 = r11[r4]     // Catch:{ all -> 0x2758 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x2758 }
            r9 = 0
            java.lang.reflect.Method r3 = r3.getMethod(r5, r9)     // Catch:{ all -> 0x2758 }
            java.lang.Object r3 = r3.invoke(r1, r9)     // Catch:{ all -> 0x2758 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x2758 }
            long r11 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x2758 }
            r18 = 0
            int r5 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            int r5 = -r5
            r9 = 18
            r11 = r5 ^ 18
            r5 = r5 & r9
            r9 = 1
            int r5 = r5 << r9
            int r37 = r11 + r5
            int r5 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x2758 }
            r9 = 8
            int r5 = r5 >> r9
            int r39 = r5 + 23
            long r11 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x2758 }
            r18 = 0
            int r5 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            int r5 = 236 - r5
            java.lang.String r41 = "￿￉￾\n\t\u000f\u0000\t\u000f￉￞\n\t\u000f\u0000\u0013\u000f￼\t￿\r\n\u0004"
            r9 = 1
            java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x2758 }
            r38 = 0
            r40 = r5
            r42 = r11
            g(r37, r38, r39, r40, r41, r42)     // Catch:{ all -> 0x2758 }
            r4 = 0
            r5 = r11[r4]     // Catch:{ all -> 0x2758 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x2758 }
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ all -> 0x2758 }
            r9 = 10
            int[] r9 = new int[r9]     // Catch:{ all -> 0x2758 }
            r9 = {-203955859, -2061128087, -807406504, 568190529, 683940521, 1075883125, -1250745483, -1258749858, -2031879941, 982497418} // fill-array     // Catch:{ all -> 0x2758 }
            int r11 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)     // Catch:{ all -> 0x2758 }
            int r11 = -r11
            r12 = 18
            r14 = r11 | 18
            r10 = 1
            int r14 = r14 << r10
            r11 = r11 ^ r12
            int r14 = r14 - r11
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x2758 }
            k(r9, r14, r11)     // Catch:{ all -> 0x2758 }
            r9 = r11[r4]     // Catch:{ all -> 0x2758 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x2758 }
            r11 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r9, r11)     // Catch:{ all -> 0x2758 }
            java.lang.Object r5 = r5.invoke(r1, r11)     // Catch:{ all -> 0x2758 }
            java.lang.Object r9 = android.support.v4.media.session.h.l(r5, r6, r13)
            java.lang.String r9 = (java.lang.String) r9
            int r3 = r9.indexOf(r3)
            if (r3 <= 0) goto L_0x1852
            java.lang.Object r9 = android.support.v4.media.session.h.l(r5, r6, r13)
            java.lang.String r9 = (java.lang.String) r9
            int r11 = r9.length()
            r12 = 16
            if (r11 < r12) goto L_0x0d81
            r11 = 0
        L_0x0b96:
            int r14 = r9.length()
            int r14 = r14 - r12
            if (r11 > r14) goto L_0x0d81
            r14 = r11 & 16
            r31 = r11 | 16
            int r14 = r14 + r31
            java.lang.String r12 = r9.substring(r11, r14)
            r14 = 2
            java.lang.Object[] r4 = new java.lang.Object[r14]     // Catch:{ all -> 0x0158 }
            r14 = 931995(0xe389b, float:1.306003E-39)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ all -> 0x0158 }
            r10 = 1
            r4[r10] = r14     // Catch:{ all -> 0x0158 }
            r14 = 0
            r4[r14] = r12     // Catch:{ all -> 0x0158 }
            r14 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r14 = com.facetec.sdk.jf.c((int) r14)     // Catch:{ all -> 0x0158 }
            if (r14 != 0) goto L_0x0c0e
            float r14 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0158 }
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            int r37 = r14 + 23
            java.lang.String r14 = ""
            int r14 = android.os.Process.getGidForName(r14)     // Catch:{ all -> 0x0158 }
            r10 = 1
            int r14 = r14 + r10
            char r14 = (char) r14     // Catch:{ all -> 0x0158 }
            int r31 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0158 }
            r32 = 16
            int r12 = r31 >> 16
            int r12 = r12 + 689
            r15 = 2
            byte r10 = (byte) r15     // Catch:{ all -> 0x0158 }
            r32 = r9
            int r9 = r10 + -2
            byte r9 = (byte) r9     // Catch:{ all -> 0x0158 }
            byte r15 = (byte) r9     // Catch:{ all -> 0x0158 }
            r44 = r7
            r1 = 1
            java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch:{ all -> 0x0158 }
            l(r10, r9, r15, r7)     // Catch:{ all -> 0x0158 }
            r9 = 0
            r7 = r7[r9]     // Catch:{ all -> 0x0158 }
            r42 = r7
            java.lang.String r42 = (java.lang.String) r42     // Catch:{ all -> 0x0158 }
            r7 = 2
            java.lang.Class[] r15 = new java.lang.Class[r7]     // Catch:{ all -> 0x0158 }
            java.lang.Class<java.lang.String> r7 = java.lang.String.class
            r15[r9] = r7     // Catch:{ all -> 0x0158 }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0158 }
            r1 = 1
            r15[r1] = r9     // Catch:{ all -> 0x0158 }
            r40 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r41 = 0
            r38 = r14
            r39 = r12
            r43 = r15
            java.lang.Object r14 = com.facetec.sdk.jf.c(r37, r38, r39, r40, r41, r42, r43)     // Catch:{ all -> 0x0158 }
            goto L_0x0c12
        L_0x0c0e:
            r44 = r7
            r32 = r9
        L_0x0c12:
            java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14     // Catch:{ all -> 0x0158 }
            r1 = 0
            java.lang.Object r4 = r14.invoke(r1, r4)     // Catch:{ all -> 0x0158 }
            java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x0158 }
            long r14 = r4.longValue()     // Catch:{ all -> 0x0158 }
            r1 = -224243899(0xfffffffff2a24f45, float:-6.4297475E30)
            r9 = r11
            long r10 = (long) r1
            r1 = r5
            long r4 = android.os.SystemClock.elapsedRealtime()
            int r5 = (int) r4
            r4 = -949(0xfffffffffffffc4b, float:NaN)
            r34 = r13
            long r12 = (long) r4
            long r38 = r12 * r10
            long r12 = r12 * r14
            long r12 = r12 + r38
            r4 = 1900(0x76c, float:2.662E-42)
            long r7 = (long) r4
            r39 = r3
            r4 = -1
            long r2 = (long) r4
            long r40 = r14 ^ r2
            long r4 = (long) r5
            long r42 = r4 ^ r2
            long r40 = r40 | r42
            long r40 = r40 ^ r2
            long r45 = r10 ^ r2
            long r45 = r45 | r4
            long r45 = r45 ^ r2
            long r40 = r40 | r45
            long r7 = r7 * r40
            long r7 = r7 + r12
            r12 = -950(0xfffffffffffffc4a, float:NaN)
            long r12 = (long) r12
            long r40 = r42 | r10
            long r40 = r40 ^ r2
            long r45 = r14 | r4
            long r45 = r45 ^ r2
            long r40 = r40 | r45
            long r12 = r12 * r40
            long r12 = r12 + r7
            r7 = 950(0x3b6, float:1.331E-42)
            long r7 = (long) r7
            long r14 = r42 | r14
            long r14 = r14 ^ r2
            long r4 = r4 | r10
            long r2 = r2 ^ r4
            long r2 = r2 | r14
            long r7 = r7 * r2
            long r7 = r7 + r12
            r2 = 1861891446(0x6efa3576, float:3.8717941E28)
            long r2 = (long) r2
            long r7 = r7 + r2
            long r2 = r7 >> r22
            int r3 = (int) r2
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
            long r4 = r2.totalMemory()
            int r2 = (int) r4
            int r4 = ~r2
            r5 = 536136504(0x1ff4cb38, float:1.0367422E-19)
            r10 = r5 | r4
            int r10 = ~r10
            r11 = 1973362915(0x759f20e3, float:4.034386E32)
            r12 = r11 | r2
            int r12 = ~r12
            r10 = r10 | r12
            int r10 = r10 * 333
            r12 = -418089117(0xffffffffe7147763, float:-7.011125E23)
            int r10 = r10 + r12
            r2 = r2 | r5
            int r2 = ~r2
            r4 = r4 | r11
            int r4 = ~r4
            r2 = r2 | r4
            int r2 = r2 * 333
            int r2 = r2 + r10
            r2 = r2 & r3
            int r3 = (int) r7
            java.lang.Runtime r4 = java.lang.Runtime.getRuntime()
            long r4 = r4.maxMemory()
            int r5 = (int) r4
            int r4 = ~r5
            r5 = -58402472(0xfffffffffc84d958, float:-5.5183315E36)
            r5 = r5 | r4
            r7 = -18949122(0xfffffffffededbfe, float:-1.4811544E38)
            r7 = r7 | r4
            int r7 = ~r7
            r8 = 1495628881(0x59257c51, float:2.91125366E15)
            r8 = r8 | r4
            r10 = 1535082231(0x5b7f7ef7, float:7.1915718E16)
            r4 = r4 | r10
            int r4 = ~r4
            r4 = r4 | r7
            int r4 = r4 * -184
            r7 = 1019428157(0x3cc33d3d, float:0.023832912)
            int r4 = r4 + r7
            r7 = 39453350(0x25a02a6, float:1.6016871E-37)
            int r5 = ~r5
            r5 = r5 | r7
            int r7 = ~r8
            r5 = r5 | r7
            r7 = -1126136376(0xffffffffbce085c8, float:-0.027407542)
            r8 = 184(0xb8, float:2.58E-43)
            int r4 = android.support.v4.media.session.h.k(r5, r8, r4, r7)
            r3 = r3 & r4
            r4 = r2 ^ r3
            r2 = r2 & r3
            r2 = r2 | r4
            r3 = -725904754(0xffffffffd4bb928e, float:-6.4449413E12)
            if (r2 != r3) goto L_0x0d63
            r2 = 5
            java.lang.Object[] r3 = new java.lang.Object[r2]
            r2 = 1
            int[] r4 = new int[r2]
            r5 = 0
            r3[r5] = r4
            int[] r5 = new int[r2]
            r3[r2] = r5
            int[] r5 = new int[r2]
            r2 = 2
            r3[r2] = r5
            r2 = r62
            r5 = r2 & -21
            int r7 = ~r2
            r8 = 20
            r7 = r7 & r8
            r5 = r5 | r7
            r13 = r34
            java.lang.Object r1 = android.support.v4.media.session.h.l(r1, r6, r13)
            java.lang.String r1 = (java.lang.String) r1
            r4 = 0
            r6 = r3[r4]
            int[] r6 = (int[]) r6
            r6[r4] = r2
            r6 = 1
            r7 = r3[r6]
            int[] r7 = (int[]) r7
            r7[r4] = r5
            r5 = 0
            r3[r25] = r5
            r3[r26] = r1
            long r5 = android.os.SystemClock.elapsedRealtime()
            int r1 = (int) r5
            r5 = 994066981(0x3b404225, float:0.00293363)
            r6 = r1 | r5
            int r6 = ~r6
            r7 = -96497025(0xfffffffffa3f927f, float:-2.48675E35)
            r6 = r6 | r7
            int r6 = r6 * -465
            r8 = -1895202885(0xffffffff8f097fbb, float:-6.7792215E-30)
            int r6 = r6 + r8
            r7 = r7 | r1
            int r7 = ~r7
            r5 = r5 | r7
            int r5 = r5 * 930
            int r5 = r5 + r6
            r6 = -75509121(0xfffffffffb7fd27f, float:-1.3283051E36)
            r1 = r1 | r6
            int r1 = r1 * 465
            int r1 = r1 + r5
            r5 = 16
            r6 = r1 | 16
            r7 = 1
            int r6 = r6 << r7
            r1 = r1 ^ r5
            int r6 = r6 - r1
            int r1 = ~r6
            r5 = r64
            int r1 = r5 - r1
            int r1 = r1 - r7
            int r6 = r1 << 13
            r7 = r1 & r6
            int r7 = ~r7
            r1 = r1 | r6
            r1 = r1 & r7
            int r6 = r1 >>> 17
            r7 = r1 & r6
            int r7 = ~r7
            r1 = r1 | r6
            r1 = r1 & r7
            r6 = 5
            int r7 = r1 << 5
            int r6 = ~r7
            r6 = r6 & r1
            int r1 = ~r1
            r1 = r1 & r7
            r1 = r1 | r6
            r6 = 2
            r7 = r3[r6]
            int[] r7 = (int[]) r7
            r4 = 0
            r7[r4] = r1
            r7 = r5
            r1 = 1
            r4 = 0
            r5 = r3
            r3 = 5
            goto L_0x18c0
        L_0x0d63:
            r2 = r62
            r5 = r64
            r13 = r34
            r3 = 1
            r7 = r9 ^ 1
            r8 = r9 & 1
            int r8 = r8 << r3
            int r11 = r7 + r8
            r8 = r2
            r2 = r5
            r9 = r32
            r3 = r39
            r7 = r44
            r12 = 16
            r15 = 0
            r5 = r1
            r1 = r61
            goto L_0x0b96
        L_0x0d81:
            r39 = r3
            r1 = r5
            r44 = r7
            r5 = r2
            r2 = r8
            java.lang.Object r3 = android.support.v4.media.session.h.l(r1, r6, r13)
            java.lang.String r3 = (java.lang.String) r3
            int r7 = r3.length()
            r8 = 6
            if (r7 < r8) goto L_0x0f43
            r7 = 0
        L_0x0d96:
            int r9 = r3.length()
            r11 = r9 ^ -6
            r9 = r9 & -6
            r10 = 1
            int r9 = r9 << r10
            int r11 = r11 + r9
            if (r7 > r11) goto L_0x0f43
            int r9 = r7 + 6
            java.lang.String r8 = r3.substring(r7, r9)
            r9 = 2
            java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x0158 }
            r9 = 931995(0xe389b, float:1.306003E-39)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0158 }
            r11[r10] = r9     // Catch:{ all -> 0x0158 }
            r4 = 0
            r11[r4] = r8     // Catch:{ all -> 0x0158 }
            r8 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r8 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0158 }
            if (r8 != 0) goto L_0x0e0c
            long r8 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0158 }
            r14 = 0
            int r12 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            int r45 = r12 + 23
            int r8 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0158 }
            r9 = 16
            int r8 = r8 >> r9
            char r8 = (char) r8     // Catch:{ all -> 0x0158 }
            java.lang.String r9 = ""
            r4 = 0
            r12 = 48
            int r9 = android.text.TextUtils.lastIndexOf(r9, r12, r4, r4)     // Catch:{ all -> 0x0158 }
            int r9 = r9 + 690
            r12 = 2
            byte r14 = (byte) r12     // Catch:{ all -> 0x0158 }
            int r15 = r14 + -2
            byte r15 = (byte) r15     // Catch:{ all -> 0x0158 }
            byte r4 = (byte) r15     // Catch:{ all -> 0x0158 }
            r10 = 1
            java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x0158 }
            l(r14, r15, r4, r12)     // Catch:{ all -> 0x0158 }
            r4 = 0
            r12 = r12[r4]     // Catch:{ all -> 0x0158 }
            r50 = r12
            java.lang.String r50 = (java.lang.String) r50     // Catch:{ all -> 0x0158 }
            r12 = 2
            java.lang.Class[] r14 = new java.lang.Class[r12]     // Catch:{ all -> 0x0158 }
            java.lang.Class<java.lang.String> r12 = java.lang.String.class
            r14[r4] = r12     // Catch:{ all -> 0x0158 }
            java.lang.Class r12 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0158 }
            r10 = 1
            r14[r10] = r12     // Catch:{ all -> 0x0158 }
            r48 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r49 = 0
            r46 = r8
            r47 = r9
            r51 = r14
            java.lang.Object r8 = com.facetec.sdk.jf.c(r45, r46, r47, r48, r49, r50, r51)     // Catch:{ all -> 0x0158 }
        L_0x0e0c:
            java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0158 }
            r9 = 0
            java.lang.Object r8 = r8.invoke(r9, r11)     // Catch:{ all -> 0x0158 }
            java.lang.Long r8 = (java.lang.Long) r8     // Catch:{ all -> 0x0158 }
            long r8 = r8.longValue()     // Catch:{ all -> 0x0158 }
            r11 = 844339513(0x32539939, float:1.2316655E-8)
            long r11 = (long) r11
            int r14 = android.os.Process.myUid()
            r15 = 714(0x2ca, float:1.0E-42)
            long r4 = (long) r15
            long r4 = r4 * r11
            r15 = -712(0xfffffffffffffd38, float:NaN)
            r40 = r11
            long r10 = (long) r15
            long r10 = r10 * r8
            long r10 = r10 + r4
            r4 = -713(0xfffffffffffffd37, float:NaN)
            long r4 = (long) r4
            r15 = r6
            r32 = r7
            r12 = -1
            long r6 = (long) r12
            long r42 = r40 ^ r6
            r12 = r15
            long r14 = (long) r14
            long r45 = r14 ^ r6
            long r47 = r42 | r45
            long r47 = r47 ^ r6
            long r42 = r42 | r8
            long r42 = r42 ^ r6
            long r42 = r47 | r42
            long r8 = r8 ^ r6
            long r40 = r8 | r40
            long r14 = r40 | r14
            long r14 = r14 ^ r6
            long r40 = r42 | r14
            long r4 = r4 * r40
            long r4 = r4 + r10
            r10 = 1426(0x592, float:1.998E-42)
            long r10 = (long) r10
            long r10 = r10 * r14
            long r10 = r10 + r4
            r4 = 713(0x2c9, float:9.99E-43)
            long r4 = (long) r4
            long r8 = r8 | r45
            long r6 = r6 ^ r8
            long r4 = r4 * r6
            long r4 = r4 + r10
            r6 = 793308034(0x2f48eb82, float:1.8273563E-10)
            long r6 = (long) r6
            long r4 = r4 + r6
            long r6 = r4 >> r22
            int r7 = (int) r6
            int r6 = android.os.Process.myTid()
            r8 = 1513117455(0x5a30570f, float:1.24088295E16)
            r9 = r8 | r6
            int r9 = ~r9
            int r9 = r9 * 216
            r10 = 1065678730(0x3f84f78a, float:1.0388043)
            int r9 = r9 + r10
            int r6 = ~r6
            r10 = 1589008239(0x5eb6576f, float:6.5695462E18)
            r10 = r10 | r6
            int r10 = r10 * -216
            int r10 = r10 + r9
            r6 = r6 | r8
            int r6 = ~r6
            r8 = -75891045(0xfffffffffb79fe9b, float:-1.2980459E36)
            r6 = r6 | r8
            int r6 = r6 * 216
            int r6 = r6 + r10
            r6 = r6 & r7
            int r5 = (int) r4
            java.lang.Thread r4 = java.lang.Thread.currentThread()
            int r4 = r4.getPriority()
            r7 = 723073129(0x2b193869, float:5.4434804E-13)
            r7 = r7 | r4
            int r7 = ~r7
            r8 = 714153280(0x2a911d40, float:2.577747E-13)
            r7 = r7 | r8
            int r7 = r7 * -948
            r8 = -1303308671(0xffffffffb2511681, float:-1.2170518E-8)
            int r7 = r7 + r8
            r8 = 731463017(0x2b993d69, float:1.0888349E-12)
            int r4 = ~r4
            r4 = r4 | r8
            int r4 = ~r4
            r8 = -948(0xfffffffffffffc4c, float:NaN)
            r9 = 636319820(0x25ed784c, float:4.1194463E-16)
            int r4 = android.support.v4.media.session.h.k(r4, r8, r7, r9)
            r4 = r4 & r5
            r4 = r4 | r6
            r5 = -2096167706(0xffffffff830f04e6, float:-4.2029546E-37)
            if (r4 != r5) goto L_0x0f35
            r4 = 5
            java.lang.Object[] r3 = new java.lang.Object[r4]
            r4 = 1
            int[] r5 = new int[r4]
            r6 = 0
            r3[r6] = r5
            int[] r5 = new int[r4]
            r3[r4] = r5
            int[] r5 = new int[r4]
            r7 = 2
            r3[r7] = r5
            r5 = 20
            r7 = r2 & 20
            int r7 = ~r7
            r8 = r2 | 20
            r5 = r7 & r8
            r7 = r12
            java.lang.Object r1 = android.support.v4.media.session.h.l(r1, r7, r13)
            java.lang.String r1 = (java.lang.String) r1
            r7 = r3[r6]
            int[] r7 = (int[]) r7
            r7[r6] = r2
            r7 = r3[r4]
            int[] r7 = (int[]) r7
            r7[r6] = r5
            r5 = 0
            r3[r25] = r5
            r3[r26] = r1
            r1 = -246926042(0xfffffffff1483526, float:-9.913801E29)
            r1 = r1 | r2
            int r1 = ~r1
            r5 = 213322257(0xcb70a11, float:2.8201673E-31)
            r1 = r1 | r5
            int r1 = r1 * -566
            r5 = 1571877179(0x5db0f13b, float:1.59375461E18)
            int r1 = r1 + r5
            r5 = -33603785(0xfffffffffdff3f37, float:-4.241017E37)
            r5 = r5 | r2
            int r5 = ~r5
            int r5 = r5 * 566
            int r5 = r5 + r1
            r1 = 16
            r6 = r5 ^ 16
            r5 = r5 & r1
            r1 = 1
            int r5 = r5 << r1
            int r6 = r6 + r5
            int r5 = ~r6
            r6 = r64
            int r5 = r6 - r5
            int r5 = r5 - r1
            int r1 = r5 << 13
            r7 = r5 & r1
            int r7 = ~r7
            r1 = r1 | r5
            r1 = r1 & r7
            int r5 = r1 >>> 17
            r7 = r1 & r5
            int r7 = ~r7
            r1 = r1 | r5
            r1 = r1 & r7
            r5 = 5
            int r7 = r1 << 5
            r5 = r1 & r7
            int r5 = ~r5
            r1 = r1 | r7
            r1 = r1 & r5
            r5 = 2
            r7 = r3[r5]
            int[] r7 = (int[]) r7
            r4 = 0
            r7[r4] = r1
            r5 = r3
            r7 = r6
        L_0x0f30:
            r1 = 1
            r3 = 5
            r4 = 0
            goto L_0x18c0
        L_0x0f35:
            r6 = r64
            r7 = r12
            int r5 = r32 + 1
            r8 = 6
            r60 = r7
            r7 = r5
            r5 = r6
            r6 = r60
            goto L_0x0d96
        L_0x0f43:
            r7 = r6
            r6 = r5
            java.lang.Object r3 = android.support.v4.media.session.h.l(r1, r7, r13)
            java.lang.String r3 = (java.lang.String) r3
            r5 = r39
            r4 = 0
            java.lang.String r3 = r3.substring(r4, r5)
            int r5 = android.graphics.Color.blue(r4)
            int r5 = -r5
            int r5 = ~r5
            int r37 = 0 - r5
            r8 = 0
            int r5 = android.widget.ExpandableListView.getPackedPositionChild(r8)
            int r5 = -r5
            int r8 = android.graphics.Color.green(r4)
            r9 = r8 | 181(0xb5, float:2.54E-43)
            r10 = 1
            int r9 = r9 << r10
            r8 = r8 ^ 181(0xb5, float:2.54E-43)
            int r40 = r9 - r8
            java.lang.String r41 = "\u0000"
            java.lang.Object[] r8 = new java.lang.Object[r10]
            r38 = 0
            r39 = r5
            r42 = r8
            g(r37, r38, r39, r40, r41, r42)
            r4 = 0
            r5 = r8[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String[] r3 = r3.split(r5)
            int r5 = r3.length
            r8 = 0
        L_0x0f85:
            if (r8 >= r5) goto L_0x184e
            r9 = r3[r8]
            r11 = 52362106(0x31efb7a, float:4.672071E-37)
            r12 = -680764013(0xffffffffd76c5d93, float:-2.59886642E14)
            int[] r11 = new int[]{r11, r12}
            int r12 = android.view.ViewConfiguration.getPressedStateDuration()
            r14 = 16
            int r12 = r12 >> r14
            r14 = r12 ^ 3
            r12 = r12 & 3
            r10 = 1
            int r12 = r12 << r10
            int r14 = r14 + r12
            java.lang.Object[] r12 = new java.lang.Object[r10]
            k(r11, r14, r12)
            r4 = 0
            r11 = r12[r4]
            java.lang.String r11 = (java.lang.String) r11
            java.lang.String[] r11 = r9.split(r11)
            int r11 = r11.length
            if (r11 <= r10) goto L_0x1831
            int r11 = android.view.ViewConfiguration.getDoubleTapTimeout()
            r12 = 16
            int r11 = r11 >> r12
            int r11 = r11 + 24
            java.lang.String r12 = ""
            int r12 = android.view.KeyEvent.keyCodeFromString(r12)
            char r12 = (char) r12
            double r14 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r4)
            r37 = 0
            int r4 = (r14 > r37 ? 1 : (r14 == r37 ? 0 : -1))
            int r4 = r4 + 1202
            java.lang.Object r4 = com.facetec.sdk.jf.e(r11, r12, r4)
            r11 = r4
            java.lang.Class r11 = (java.lang.Class) r11
            monitor-enter(r11)
            r4 = 8
            int[] r12 = new int[r4]     // Catch:{ IOException -> 0x181f, all -> 0x1774 }
            r12 = {-1000005816, 1128192613, 2097189459, 20851660, -1256718318, 342214070, 431447387, 2127311827} // fill-array     // Catch:{ IOException -> 0x181f, all -> 0x1774 }
            r4 = 0
            int r14 = android.view.KeyEvent.normalizeMetaState(r4)     // Catch:{ IOException -> 0x181f, all -> 0x1774 }
            int r14 = -r14
            int r14 = ~r14     // Catch:{ IOException -> 0x181f, all -> 0x1774 }
            int r14 = 15 - r14
            r10 = 1
            java.lang.Object[] r15 = new java.lang.Object[r10]     // Catch:{ IOException -> 0x181f, all -> 0x1774 }
            k(r12, r14, r15)     // Catch:{ IOException -> 0x181f, all -> 0x1774 }
            r12 = r15[r4]     // Catch:{ IOException -> 0x181f, all -> 0x1774 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ IOException -> 0x181f, all -> 0x1774 }
            java.lang.Runtime r14 = java.lang.Runtime.getRuntime()     // Catch:{ Exception -> 0x17f6, all -> 0x1774 }
            long r37 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ Exception -> 0x17f6, all -> 0x1774 }
            r18 = 0
            int r15 = (r37 > r18 ? 1 : (r37 == r18 ? 0 : -1))
            r10 = 1
            r32 = r15 ^ 1
            r15 = r15 & r10
            int r15 = r15 << r10
            int r37 = r32 + r15
            r4 = 0
            int r15 = android.graphics.Color.blue(r4)     // Catch:{ Exception -> 0x17f6, all -> 0x1774 }
            int r15 = -r15
            int r15 = -r15
            r27 = 2
            r32 = r15 & 2
            r15 = r15 | 2
            int r39 = r32 + r15
            java.lang.String r15 = ""
            java.lang.String r10 = ""
            int r10 = android.text.TextUtils.indexOf(r15, r10, r4)     // Catch:{ Exception -> 0x17f6, all -> 0x1774 }
            r15 = r10 | 243(0xf3, float:3.4E-43)
            r4 = 1
            int r15 = r15 << r4
            r10 = r10 ^ 243(0xf3, float:3.4E-43)
            int r40 = r15 - r10
            java.lang.String r41 = "\u0006￻"
            java.lang.Object[] r15 = new java.lang.Object[r4]     // Catch:{ Exception -> 0x17f6, all -> 0x1774 }
            r38 = 0
            r42 = r15
            g(r37, r38, r39, r40, r41, r42)     // Catch:{ Exception -> 0x17f6, all -> 0x1774 }
            r4 = 0
            r15 = r15[r4]     // Catch:{ Exception -> 0x17f6, all -> 0x1774 }
            java.lang.String r15 = (java.lang.String) r15     // Catch:{ Exception -> 0x17f6, all -> 0x1774 }
            r10 = 0
            java.lang.Process r14 = r14.exec(r15, r10, r10)     // Catch:{ Exception -> 0x17f6, all -> 0x1774 }
            java.io.InputStream r15 = r14.getInputStream()     // Catch:{ Exception -> 0x17f6, all -> 0x1774 }
            r32 = r3
            r10 = 1
            java.lang.Object[] r3 = new java.lang.Object[r10]     // Catch:{ all -> 0x17e2 }
            r3[r4] = r15     // Catch:{ all -> 0x17e2 }
            r15 = -509157701(0xffffffffe1a6debb, float:-3.847761E20)
            java.lang.Object r15 = com.facetec.sdk.jf.c((int) r15)     // Catch:{ all -> 0x17e2 }
            if (r15 != 0) goto L_0x1090
            long r37 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x1082 }
            r18 = 0
            int r15 = (r37 > r18 ? 1 : (r37 == r18 ? 0 : -1))
            int r37 = 24 - r15
            java.lang.String r15 = ""
            r4 = 0
            int r15 = android.text.TextUtils.getCapsMode(r15, r4, r4)     // Catch:{ all -> 0x1082 }
            char r15 = (char) r15     // Catch:{ all -> 0x1082 }
            int r34 = android.view.ViewConfiguration.getKeyRepeatTimeout()     // Catch:{ all -> 0x1082 }
            r36 = 16
            int r4 = r34 >> 16
            int r4 = 1131 - r4
            r34 = r4
            r10 = 1
            java.lang.Class[] r4 = new java.lang.Class[r10]     // Catch:{ all -> 0x1082 }
            java.lang.Class<java.io.InputStream> r39 = java.io.InputStream.class
            r38 = 0
            r4[r38] = r39     // Catch:{ all -> 0x1082 }
            r39 = r34
            r40 = 826120853(0x313d9a95, float:2.759099E-9)
            r41 = 0
            r42 = 0
            r38 = r15
            r43 = r4
            java.lang.Object r15 = com.facetec.sdk.jf.c(r37, r38, r39, r40, r41, r42, r43)     // Catch:{ all -> 0x1082 }
            goto L_0x1090
        L_0x1082:
            r0 = move-exception
            r3 = r0
            r17 = r1
            r45 = r5
            r12 = r7
            r40 = r8
            r7 = r6
            r6 = r11
            r11 = 6
            goto L_0x17ee
        L_0x1090:
            java.lang.reflect.Constructor r15 = (java.lang.reflect.Constructor) r15     // Catch:{ all -> 0x17e2 }
            java.lang.Object r3 = r15.newInstance(r3)     // Catch:{ all -> 0x17e2 }
            java.io.InputStream r4 = r14.getErrorStream()     // Catch:{ Exception -> 0x17dd, all -> 0x1774 }
            r10 = 1
            java.lang.Object[] r15 = new java.lang.Object[r10]     // Catch:{ all -> 0x17c9 }
            r34 = 0
            r15[r34] = r4     // Catch:{ all -> 0x17cf }
            r34 = -509157701(0xffffffffe1a6debb, float:-3.847761E20)
            java.lang.Object r34 = com.facetec.sdk.jf.c((int) r34)     // Catch:{ all -> 0x17c9 }
            if (r34 != 0) goto L_0x10f9
            long r37 = android.os.Process.getElapsedCpuTime()     // Catch:{ all -> 0x10f5 }
            r18 = 0
            int r34 = (r37 > r18 ? 1 : (r37 == r18 ? 0 : -1))
            int r37 = r34 + 22
            long r38 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x10f5 }
            int r34 = (r38 > r18 ? 1 : (r38 == r18 ? 0 : -1))
            r33 = -1
            int r4 = r34 + -1
            char r4 = (char) r4     // Catch:{ all -> 0x10f5 }
            java.lang.String r10 = ""
            r34 = r4
            r4 = 0
            int r10 = android.text.TextUtils.getOffsetBefore(r10, r4)     // Catch:{ all -> 0x10f5 }
            int r10 = 1131 - r10
            r45 = r5
            r4 = 1
            java.lang.Class[] r5 = new java.lang.Class[r4]     // Catch:{ all -> 0x10f3 }
            r39 = r10
            java.lang.Class<java.io.InputStream> r4 = java.io.InputStream.class
            r38 = 0
            r5[r38] = r4     // Catch:{ all -> 0x10f3 }
            r40 = 826120853(0x313d9a95, float:2.759099E-9)
            r41 = 0
            r42 = 0
            r38 = r34
            r43 = r5
            java.lang.Object r34 = com.facetec.sdk.jf.c(r37, r38, r39, r40, r41, r42, r43)     // Catch:{ all -> 0x10e7 }
            goto L_0x10fb
        L_0x10e7:
            r0 = move-exception
        L_0x10e8:
            r3 = r0
            r17 = r1
            r12 = r7
            r40 = r8
            r7 = r6
            r6 = r11
            r11 = 6
            goto L_0x17d5
        L_0x10f3:
            r0 = move-exception
            goto L_0x10e8
        L_0x10f5:
            r0 = move-exception
            r45 = r5
            goto L_0x10e8
        L_0x10f9:
            r45 = r5
        L_0x10fb:
            r5 = r34
            java.lang.reflect.Constructor r5 = (java.lang.reflect.Constructor) r5     // Catch:{ all -> 0x17be }
            java.lang.Object r5 = r5.newInstance(r15)     // Catch:{ all -> 0x17be }
            java.io.DataOutputStream r15 = new java.io.DataOutputStream     // Catch:{ Exception -> 0x17b5, all -> 0x1774 }
            java.io.OutputStream r4 = r14.getOutputStream()     // Catch:{ Exception -> 0x17b5, all -> 0x1774 }
            r15.<init>(r4)     // Catch:{ Exception -> 0x17b5, all -> 0x1774 }
            java.lang.Class r4 = java.lang.Class.forName(r44)     // Catch:{ all -> 0x17a3 }
            r10 = -1635241579(0xffffffff9e883195, float:-1.4420067E-20)
            r39 = r4
            r4 = 2082301483(0x7c1d662b, float:3.2690513E36)
            r40 = r8
            r8 = 304432417(0x12254521, float:5.215003E-28)
            r6 = 1138172510(0x43d7225e, float:430.2685)
            int[] r4 = new int[]{r10, r4, r8, r6}     // Catch:{ all -> 0x1799 }
            java.lang.String r6 = ""
            r8 = 0
            r10 = 48
            int r6 = android.text.TextUtils.indexOf(r6, r10, r8)     // Catch:{ all -> 0x1799 }
            r10 = 6
            r34 = r6 & 6
            r6 = r6 | r10
            int r6 = r34 + r6
            r10 = 1
            java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ all -> 0x1799 }
            k(r4, r6, r8)     // Catch:{ all -> 0x1799 }
            r4 = 0
            r6 = r8[r4]     // Catch:{ all -> 0x1799 }
            r8 = r39
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x1799 }
            r4 = 0
            java.lang.reflect.Method r6 = r8.getMethod(r6, r4)     // Catch:{ all -> 0x1799 }
            r6.invoke(r3, r4)     // Catch:{ all -> 0x1799 }
            java.lang.Class r6 = java.lang.Class.forName(r44)     // Catch:{ all -> 0x178b }
            r4 = 1138172510(0x43d7225e, float:430.2685)
            r8 = -1635241579(0xffffffff9e883195, float:-1.4420067E-20)
            r10 = 2082301483(0x7c1d662b, float:3.2690513E36)
            r38 = r1
            r1 = 304432417(0x12254521, float:5.215003E-28)
            int[] r1 = new int[]{r8, r10, r1, r4}     // Catch:{ all -> 0x1781 }
            r4 = 0
            int r8 = android.view.View.MeasureSpec.getMode(r4)     // Catch:{ all -> 0x1781 }
            int r8 = -r8
            int r8 = ~r8     // Catch:{ all -> 0x1781 }
            int r8 = 4 - r8
            r10 = 1
            java.lang.Object[] r4 = new java.lang.Object[r10]     // Catch:{ all -> 0x1781 }
            k(r1, r8, r4)     // Catch:{ all -> 0x1781 }
            r1 = 0
            r8 = r4[r1]     // Catch:{ all -> 0x1781 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x1781 }
            r1 = 0
            java.lang.reflect.Method r6 = r6.getMethod(r8, r1)     // Catch:{ all -> 0x1781 }
            r6.invoke(r5, r1)     // Catch:{ all -> 0x1781 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r1.<init>()     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r1.append(r12)     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r6 = -664650157(0xffffffffd8623e53, float:-9.9502923E14)
            r8 = 2141846746(0x7fa9fcda, float:NaN)
            int[] r6 = new int[]{r8, r6}     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            int r8 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r12 = 16
            int r8 = r8 >> r12
            int r8 = -r8
            r10 = 1
            r12 = r8 & 1
            r8 = r8 | r10
            int r12 = r12 + r8
            java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            k(r6, r12, r8)     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r4 = 0
            r6 = r8[r4]     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r1.append(r6)     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r6 = 689175570(0x2913fc12, float:3.2859193E-14)
            r8 = 1279575191(0x4c44c497, float:5.1581532E7)
            r12 = 2076689063(0x7bc7c2a7, float:2.0744302E36)
            r4 = -1964251575(0xffffffff8aebe649, float:-2.27163E-32)
            int[] r4 = new int[]{r8, r12, r4, r6}     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            int r6 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r8 = 8
            int r6 = r6 >> r8
            int r6 = -r6
            int r6 = -r6
            int r6 = ~r6     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            int r6 = 4 - r6
            r8 = 1
            java.lang.Object[] r12 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            k(r4, r6, r12)     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r4 = 0
            r6 = r12[r4]     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            byte[] r1 = r1.getBytes(r6)     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r15.write(r1)     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r15.flush()     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r1 = -664650157(0xffffffffd8623e53, float:-9.9502923E14)
            r6 = 1888157624(0x708affb8, float:3.441446E29)
            r8 = 810054062(0x304871ae, float:7.2921125E-10)
            r12 = 2141846746(0x7fa9fcda, float:NaN)
            int[] r1 = new int[]{r6, r8, r12, r1}     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            int r6 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r8 = 16
            int r6 = r6 >> r8
            int r6 = -r6
            int r6 = ~r6     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            int r6 = 4 - r6
            r8 = 1
            java.lang.Object[] r12 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            k(r1, r6, r12)     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r1 = 0
            r6 = r12[r1]     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r1 = 689175570(0x2913fc12, float:3.2859193E-14)
            r8 = 1279575191(0x4c44c497, float:5.1581532E7)
            r12 = 2076689063(0x7bc7c2a7, float:2.0744302E36)
            r4 = -1964251575(0xffffffff8aebe649, float:-2.27163E-32)
            int[] r1 = new int[]{r8, r12, r4, r1}     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            int r4 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r8 = 16
            int r4 = r4 >> r8
            int r4 = -r4
            int r4 = -r4
            r8 = 5
            r12 = r4 ^ 5
            r4 = r4 & r8
            r8 = 1
            int r4 = r4 << r8
            int r12 = r12 + r4
            java.lang.Object[] r4 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            k(r1, r12, r4)     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r1 = 0
            r8 = r4[r1]     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            byte[] r1 = r6.getBytes(r8)     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r15.write(r1)     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            r15.flush()     // Catch:{ Exception -> 0x1778, all -> 0x1774 }
            long r41 = java.lang.System.nanoTime()     // Catch:{ InterruptedException -> 0x1769, all -> 0x1765 }
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ InterruptedException -> 0x1769, all -> 0x1765 }
            r6 = r11
            r10 = 2000(0x7d0, double:9.88E-321)
            long r10 = r1.toNanos(r10)     // Catch:{ InterruptedException -> 0x175c, all -> 0x1753 }
        L_0x1242:
            r14.exitValue()     // Catch:{ IllegalThreadStateException -> 0x125c }
            r1 = r9
            goto L_0x12d4
        L_0x1248:
            r0 = move-exception
            r1 = r0
            r12 = r7
            r17 = r38
            r11 = 6
            r7 = r64
            goto L_0x1770
        L_0x1252:
            r0 = move-exception
            r1 = r0
            r12 = r7
            r17 = r38
            r11 = 6
            r7 = r64
            goto L_0x176d
        L_0x125c:
            r18 = 0
            int r1 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r1 <= 0) goto L_0x12be
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ InterruptedException -> 0x1252, all -> 0x1248 }
            long r10 = r1.toMillis(r10)     // Catch:{ InterruptedException -> 0x1252, all -> 0x1248 }
            r46 = 1
            long r10 = r10 + r46
            r1 = r9
            r8 = 3
            long r8 = java.lang.Math.min(r10, r8)     // Catch:{ InterruptedException -> 0x1252, all -> 0x1248 }
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x12b4 }
            r9 = 1
            java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x12b4 }
            r4 = 0
            r11[r4] = r8     // Catch:{ all -> 0x12b4 }
            java.lang.Class r8 = java.lang.Class.forName(r44)     // Catch:{ all -> 0x12b4 }
            r9 = -641415688(0xffffffffd9c4c5f8, float:-6.9233455E15)
            r12 = -1490739696(0xffffffffa7251e10, float:-2.2914647E-15)
            r4 = -1313105390(0xffffffffb1bb9a12, float:-5.459932E-9)
            r10 = 1027162570(0x3d3941ca, float:0.045228757)
            int[] r4 = new int[]{r12, r4, r10, r9}     // Catch:{ all -> 0x12b4 }
            float r9 = android.media.AudioTrack.getMaxVolume()     // Catch:{ all -> 0x12b4 }
            r10 = 0
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            int r9 = r9 + 4
            r10 = 1
            java.lang.Object[] r12 = new java.lang.Object[r10]     // Catch:{ all -> 0x12b4 }
            k(r4, r9, r12)     // Catch:{ all -> 0x12b4 }
            r4 = 0
            r9 = r12[r4]     // Catch:{ all -> 0x12b4 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x12b4 }
            java.lang.Class[] r12 = new java.lang.Class[r10]     // Catch:{ all -> 0x12b4 }
            java.lang.Class r34 = java.lang.Long.TYPE     // Catch:{ all -> 0x12b4 }
            r12[r4] = r34     // Catch:{ all -> 0x12b4 }
            java.lang.reflect.Method r8 = r8.getMethod(r9, r12)     // Catch:{ all -> 0x12b4 }
            r9 = 0
            r8.invoke(r9, r11)     // Catch:{ all -> 0x12b4 }
            goto L_0x12bf
        L_0x12b4:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r3 = r1.getCause()     // Catch:{ InterruptedException -> 0x1252, all -> 0x1248 }
            if (r3 == 0) goto L_0x12bd
            throw r3     // Catch:{ InterruptedException -> 0x1252, all -> 0x1248 }
        L_0x12bd:
            throw r1     // Catch:{ InterruptedException -> 0x1252, all -> 0x1248 }
        L_0x12be:
            r1 = r9
        L_0x12bf:
            java.util.concurrent.TimeUnit r8 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ InterruptedException -> 0x175c, all -> 0x1753 }
            r11 = 2000(0x7d0, double:9.88E-321)
            long r8 = r8.toNanos(r11)     // Catch:{ InterruptedException -> 0x175c, all -> 0x1753 }
            long r11 = java.lang.System.nanoTime()     // Catch:{ InterruptedException -> 0x175c, all -> 0x1753 }
            long r11 = r11 - r41
            long r8 = r8 - r11
            r11 = 0
            int r34 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r34 > 0) goto L_0x174b
        L_0x12d4:
            r15.close()     // Catch:{ IOException -> 0x12d7 }
        L_0x12d7:
            r8 = 100
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x173d }
            r9 = 1
            java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x173d }
            r4 = 0
            r11[r4] = r8     // Catch:{ all -> 0x173d }
            java.lang.Class r8 = java.lang.Class.forName(r44)     // Catch:{ all -> 0x173d }
            int r10 = android.graphics.Color.red(r4)     // Catch:{ all -> 0x173d }
            int r12 = -r10
            r15 = 2
            r10 = r12 | 2
            int r34 = r10 << 1
            r9 = r12 ^ 2
            int r46 = r34 - r9
            int r9 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x173d }
            r12 = 8
            int r9 = r9 >> r12
            int r9 = -r9
            int r9 = -r9
            int r9 = ~r9     // Catch:{ all -> 0x173d }
            int r48 = 3 - r9
            r4 = 0
            int r9 = android.graphics.Color.rgb(r4, r4, r4)     // Catch:{ all -> 0x173d }
            int r9 = -r9
            int r9 = -r9
            r12 = 16777458(0x10000f2, float:2.3510565E-38)
            r15 = r9 & r12
            r9 = r9 | r12
            int r49 = r15 + r9
            java.lang.String r50 = "\u0003￾\u0002�"
            r9 = 1
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x173d }
            r47 = 1
            r51 = r12
            g(r46, r47, r48, r49, r50, r51)     // Catch:{ all -> 0x173d }
            r4 = 0
            r9 = r12[r4]     // Catch:{ all -> 0x173d }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x173d }
            java.lang.Class r12 = java.lang.Long.TYPE     // Catch:{ all -> 0x173d }
            r10 = 1
            java.lang.Class[] r15 = new java.lang.Class[r10]     // Catch:{ all -> 0x173d }
            r15[r4] = r12     // Catch:{ all -> 0x173d }
            java.lang.reflect.Method r8 = r8.getMethod(r9, r15)     // Catch:{ all -> 0x173d }
            r8.invoke(r3, r11)     // Catch:{ all -> 0x173d }
            r8 = 10
            java.lang.Long r8 = java.lang.Long.valueOf(r8)     // Catch:{ all -> 0x171d }
            java.lang.Object[] r9 = new java.lang.Object[r10]     // Catch:{ all -> 0x171d }
            r9[r4] = r8     // Catch:{ all -> 0x1722 }
            java.lang.Class r8 = java.lang.Class.forName(r44)     // Catch:{ all -> 0x171d }
            int r11 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x171d }
            r15 = 16
            int r11 = r11 >> r15
            int r11 = -r11
            int r11 = ~r11     // Catch:{ all -> 0x171d }
            int r46 = 1 - r11
            int r11 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x171d }
            int r11 = r11 >> r15
            int r11 = -r11
            int r11 = -r11
            int r11 = ~r11     // Catch:{ all -> 0x171d }
            int r48 = 3 - r11
            int r11 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x171d }
            byte r11 = (byte) r11     // Catch:{ all -> 0x171d }
            int r15 = com.facetec.sdk.ov.AnonymousClass2.b()     // Catch:{ all -> 0x171d }
            int r4 = r11 * -495
            r37 = -120285(0xfffffffffffe2a23, float:NaN)
            r39 = r4 ^ r37
            r4 = r4 & r37
            r10 = 1
            int r4 = r4 << r10
            int r39 = r39 + r4
            int r4 = ~r11
            r10 = r4 | -244(0xffffffffffffff0c, float:NaN)
            int r10 = ~r10
            r43 = r7
            int r7 = ~r11
            r41 = r7 ^ r15
            r42 = r7 & r15
            r52 = r13
            r13 = r41 | r42
            int r13 = ~r13
            r41 = r10 ^ r13
            r10 = r10 & r13
            r10 = r41 | r10
            int r10 = r10 * 992
            int r10 = -r10
            int r10 = -r10
            int r10 = ~r10
            int r39 = r39 - r10
            r10 = 1
            int r39 = r39 + -1
            r4 = r4 | -244(0xffffffffffffff0c, float:NaN)
            int r4 = ~r4
            r7 = r7 | r15
            int r7 = ~r7
            r4 = r4 | r7
            int r7 = ~r15
            r13 = r7 ^ r11
            r7 = r7 & r11
            r7 = r7 | r13
            r7 = r7 | 243(0xf3, float:3.4E-43)
            int r7 = ~r7
            r4 = r4 | r7
            int r4 = r4 * -496
            int r4 = r4 + r39
            r7 = r15 ^ 243(0xf3, float:3.4E-43)
            r11 = r15 & 243(0xf3, float:3.4E-43)
            r7 = r7 | r11
            int r7 = r7 * 496
            int r7 = -r7
            int r7 = -r7
            int r7 = ~r7
            int r4 = r4 - r7
            r7 = 1
            int r49 = r4 + -1
            java.lang.String r50 = "\u0003￾\u0002�"
            java.lang.Object[] r4 = new java.lang.Object[r7]     // Catch:{ all -> 0x170b }
            r47 = 1
            r51 = r4
            g(r46, r47, r48, r49, r50, r51)     // Catch:{ all -> 0x170b }
            r7 = 0
            r4 = r4[r7]     // Catch:{ all -> 0x170b }
            r11 = r4
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x170b }
            r4 = 1
            java.lang.Class[] r13 = new java.lang.Class[r4]     // Catch:{ all -> 0x170b }
            r13[r7] = r12     // Catch:{ all -> 0x1715 }
            java.lang.reflect.Method r7 = r8.getMethod(r11, r13)     // Catch:{ all -> 0x170b }
            r7.invoke(r5, r9)     // Catch:{ all -> 0x170b }
            r14.destroy()     // Catch:{ Exception -> 0x13cd }
            goto L_0x13cd
        L_0x13c9:
            r0 = move-exception
        L_0x13ca:
            r1 = r0
            goto L_0x182c
        L_0x13cd:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x1700 }
            r7.<init>()     // Catch:{ Exception -> 0x1700 }
            r8 = 523640599(0x1f361f17, float:3.8565716E-20)
            java.lang.Object r8 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ Exception -> 0x1700 }
            if (r8 != 0) goto L_0x1427
            long r8 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ Exception -> 0x141c }
            r11 = 0
            int r13 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            int r53 = r13 + 22
            int r8 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ Exception -> 0x141c }
            r9 = 16
            int r8 = r8 >> r9
            char r8 = (char) r8     // Catch:{ Exception -> 0x141c }
            java.lang.String r9 = ""
            r4 = 0
            int r9 = android.text.TextUtils.getOffsetBefore(r9, r4)     // Catch:{ Exception -> 0x141c }
            int r9 = 1131 - r9
            int r11 = $$b     // Catch:{ Exception -> 0x141c }
            r11 = r11 & 3
            byte r11 = (byte) r11     // Catch:{ Exception -> 0x141c }
            r10 = 1
            int r12 = r11 + -1
            byte r12 = (byte) r12     // Catch:{ Exception -> 0x141c }
            byte r13 = (byte) r12     // Catch:{ Exception -> 0x141c }
            java.lang.Object[] r14 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x141c }
            l(r11, r12, r13, r14)     // Catch:{ Exception -> 0x141c }
            r4 = 0
            r11 = r14[r4]     // Catch:{ Exception -> 0x141c }
            r58 = r11
            java.lang.String r58 = (java.lang.String) r58     // Catch:{ Exception -> 0x141c }
            r59 = 0
            r56 = -810722503(0xffffffffcfad5b39, float:-5.8168735E9)
            r57 = 0
            r54 = r8
            r55 = r9
            java.lang.Object r8 = com.facetec.sdk.jf.c(r53, r54, r55, r56, r57, r58, r59)     // Catch:{ Exception -> 0x141c }
            goto L_0x1427
        L_0x141c:
            r7 = r64
            r17 = r38
            r12 = r43
            r13 = r52
        L_0x1424:
            r11 = 6
            goto L_0x17fb
        L_0x1427:
            java.lang.reflect.Field r8 = (java.lang.reflect.Field) r8     // Catch:{ Exception -> 0x1700 }
            java.lang.Object r3 = r8.get(r3)     // Catch:{ Exception -> 0x1700 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x1700 }
            r7.append(r3)     // Catch:{ Exception -> 0x1700 }
            r3 = 523640599(0x1f361f17, float:3.8565716E-20)
            java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ Exception -> 0x1700 }
            if (r3 != 0) goto L_0x147f
            int r3 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ Exception -> 0x141c }
            r8 = 16
            int r3 = r3 >> r8
            int r53 = r3 + 23
            long r8 = android.os.Process.getElapsedCpuTime()     // Catch:{ Exception -> 0x141c }
            r11 = 0
            int r3 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            r8 = 1
            int r9 = 1 - r3
            char r3 = (char) r9     // Catch:{ Exception -> 0x141c }
            float r9 = android.media.AudioTrack.getMinVolume()     // Catch:{ Exception -> 0x141c }
            r10 = 0
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            int r9 = 1131 - r9
            int r10 = $$b     // Catch:{ Exception -> 0x141c }
            r10 = r10 & 3
            byte r11 = (byte) r10     // Catch:{ Exception -> 0x141c }
            int r10 = r11 + -1
            byte r12 = (byte) r10     // Catch:{ Exception -> 0x141c }
            byte r13 = (byte) r12     // Catch:{ Exception -> 0x141c }
            java.lang.Object[] r14 = new java.lang.Object[r8]     // Catch:{ Exception -> 0x141c }
            l(r11, r12, r13, r14)     // Catch:{ Exception -> 0x141c }
            r4 = 0
            r8 = r14[r4]     // Catch:{ Exception -> 0x141c }
            r58 = r8
            java.lang.String r58 = (java.lang.String) r58     // Catch:{ Exception -> 0x141c }
            r59 = 0
            r56 = -810722503(0xffffffffcfad5b39, float:-5.8168735E9)
            r57 = 0
            r54 = r3
            r55 = r9
            java.lang.Object r3 = com.facetec.sdk.jf.c(r53, r54, r55, r56, r57, r58, r59)     // Catch:{ Exception -> 0x141c }
        L_0x147f:
            java.lang.reflect.Field r3 = (java.lang.reflect.Field) r3     // Catch:{ Exception -> 0x1700 }
            java.lang.Object r3 = r3.get(r5)     // Catch:{ Exception -> 0x1700 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x1700 }
            r7.append(r3)     // Catch:{ Exception -> 0x1700 }
            java.lang.String r3 = r7.toString()     // Catch:{ Exception -> 0x1700 }
            r5 = -664650157(0xffffffffd8623e53, float:-9.9502923E14)
            r7 = 2141846746(0x7fa9fcda, float:NaN)
            int[] r5 = new int[]{r7, r5}     // Catch:{ IOException -> 0x16f5 }
            int r7 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ IOException -> 0x16f5 }
            r8 = 16
            int r7 = r7 >> r8
            r8 = 1
            int r9 = 1 - r7
            java.lang.Object[] r7 = new java.lang.Object[r8]     // Catch:{ IOException -> 0x16f5 }
            k(r5, r9, r7)     // Catch:{ IOException -> 0x16f5 }
            r4 = 0
            r5 = r7[r4]     // Catch:{ IOException -> 0x16f5 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ IOException -> 0x16f5 }
            java.lang.String[] r3 = r3.split(r5)     // Catch:{ IOException -> 0x16f5 }
            int r5 = r3.length     // Catch:{ IOException -> 0x16f5 }
            r7 = 0
        L_0x14b4:
            if (r7 >= r5) goto L_0x16f5
            r8 = r3[r7]     // Catch:{ IOException -> 0x16f5 }
            java.lang.String r9 = ""
            r11 = 48
            int r9 = android.text.TextUtils.indexOf(r9, r11)     // Catch:{ IOException -> 0x16f5 }
            int r9 = -r9
            int r9 = -r9
            r11 = 8
            r12 = r9 & 8
            r9 = r9 | r11
            int r46 = r12 + r9
            int r9 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ IOException -> 0x16f5 }
            r11 = 16
            int r9 = r9 >> r11
            int r9 = -r9
            int r9 = ~r9     // Catch:{ IOException -> 0x16f5 }
            r12 = 18
            int r48 = 18 - r9
            int r9 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ IOException -> 0x16f5 }
            int r9 = r9 >> r11
            int r9 = -r9
            int r9 = ~r9     // Catch:{ IOException -> 0x16f5 }
            int r9 = 228 - r9
            java.lang.String r50 = "\u0006\b\u0002\f\u0004\u0002\u0011ￏ\u0006\r\b\u0010\u0010\bￏ\u000e\u0010\u0004ￛ"
            r10 = 1
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ IOException -> 0x16f5 }
            r47 = 1
            r49 = r9
            r51 = r11
            g(r46, r47, r48, r49, r50, r51)     // Catch:{ IOException -> 0x16f5 }
            r4 = 0
            r9 = r11[r4]     // Catch:{ IOException -> 0x16f5 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ IOException -> 0x16f5 }
            boolean r9 = r8.startsWith(r9)     // Catch:{ IOException -> 0x16f5 }
            if (r9 != 0) goto L_0x16dd
            int r9 = android.graphics.ImageFormat.getBitsPerPixel(r4)     // Catch:{ IOException -> 0x16f5 }
            int r9 = -r9
            int r9 = ~r9
            r11 = 6
            int r46 = 6 - r9
            java.lang.String r9 = ""
            r12 = 48
            int r9 = android.text.TextUtils.lastIndexOf(r9, r12)     // Catch:{ IOException -> 0x16d8 }
            int r9 = -r9
            int r12 = r9 * -1965
            r13 = r12 ^ 18696(0x4908, float:2.6199E-41)
            r12 = r12 & 18696(0x4908, float:2.6199E-41)
            r10 = 1
            int r12 = r12 << r10
            int r13 = r13 + r12
            r12 = r9 | -20
            int r12 = r12 * 983
            int r12 = ~r12     // Catch:{ IOException -> 0x16d8 }
            int r13 = r13 - r12
            int r13 = r13 - r10
            int r12 = ~r9     // Catch:{ IOException -> 0x16d8 }
            int r14 = ~r2     // Catch:{ IOException -> 0x16d8 }
            r15 = -20
            r15 = r15 | r14
            int r15 = ~r15     // Catch:{ IOException -> 0x16d8 }
            r17 = r12 ^ r15
            r12 = r12 & r15
            r12 = r17 | r12
            int r12 = r12 * -983
            int r12 = -r12
            int r12 = -r12
            r15 = r13 ^ r12
            r12 = r12 & r13
            r10 = 1
            int r12 = r12 << r10
            int r15 = r15 + r12
            int r9 = ~r9     // Catch:{ IOException -> 0x16d8 }
            r12 = r9 ^ r14
            r13 = r9 & r14
            r12 = r12 | r13
            int r12 = ~r12     // Catch:{ IOException -> 0x16d8 }
            r9 = r9 | 19
            int r9 = ~r9     // Catch:{ IOException -> 0x16d8 }
            r13 = r12 ^ r9
            r9 = r9 & r12
            r9 = r9 | r13
            int r9 = r9 * 983
            int r9 = -r9
            int r9 = -r9
            int r9 = ~r9     // Catch:{ IOException -> 0x16d8 }
            int r15 = r15 - r9
            r9 = 1
            int r48 = r15 + -1
            long r12 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ IOException -> 0x16d8 }
            r9 = -36411(0xffffffffffff71c5, float:NaN)
            r15 = -230(0xffffffffffffff1a, float:NaN)
            r17 = 0
            int r4 = (r12 > r17 ? 1 : (r12 == r17 ? 0 : -1))
            int r12 = r4 * -159
            r13 = r12 & r9
            r9 = r9 | r12
            int r13 = r13 + r9
            int r9 = ~r4     // Catch:{ IOException -> 0x16d8 }
            r12 = r9 ^ 229(0xe5, float:3.21E-43)
            r9 = r9 & 229(0xe5, float:3.21E-43)
            r9 = r9 | r12
            int r9 = r9 * 160
            int r9 = r9 + r13
            int r12 = ~r2     // Catch:{ IOException -> 0x16d8 }
            r13 = r12 ^ r4
            r12 = r12 & r4
            r12 = r12 | r13
            int r12 = ~r12     // Catch:{ IOException -> 0x16d8 }
            r13 = r4 | 229(0xe5, float:3.21E-43)
            int r13 = ~r13     // Catch:{ IOException -> 0x16d8 }
            r17 = r12 ^ r13
            r12 = r12 & r13
            r12 = r17 | r12
            int r12 = r12 * -160
            int r12 = -r12
            int r12 = -r12
            r13 = r9 | r12
            r10 = 1
            int r13 = r13 << r10
            r9 = r9 ^ r12
            int r13 = r13 - r9
            r9 = r15 ^ r14
            r12 = r15 & r14
            r9 = r9 | r12
            int r9 = ~r9     // Catch:{ IOException -> 0x16d8 }
            r12 = r4 ^ r9
            r4 = r4 & r9
            r4 = r4 | r12
            int r4 = r4 * 160
            r9 = r13 | r4
            r10 = 1
            int r9 = r9 << r10
            r4 = r4 ^ r13
            int r49 = r9 - r4
            java.lang.String r50 = "ￚ\u0005\u0007\u0001\u000b\u0003\u0001\u0010ￎ\u0004\t\u000f\u0012\u0004\u000e\u0001ￎ\r\u000f\u0003"
            java.lang.Object[] r4 = new java.lang.Object[r10]     // Catch:{ IOException -> 0x16d8 }
            r47 = 1
            r51 = r4
            g(r46, r47, r48, r49, r50, r51)     // Catch:{ IOException -> 0x16d8 }
            r9 = 0
            r12 = r4[r9]     // Catch:{ IOException -> 0x16d8 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ IOException -> 0x16d8 }
            boolean r9 = r8.startsWith(r12)     // Catch:{ IOException -> 0x16d8 }
            if (r9 != 0) goto L_0x16d1
            r9 = -121754110(0xfffffffff8be2e02, float:-3.0858424E34)
            r12 = -1256718318(0xffffffffb5180012, float:-5.6624515E-7)
            r13 = 342214070(0x1465c5b6, float:1.1600537E-26)
            r14 = 1321625293(0x4ec666cd, float:1.66431296E9)
            int[] r9 = new int[]{r12, r13, r14, r9}     // Catch:{ IOException -> 0x16d8 }
            long r12 = android.os.SystemClock.elapsedRealtimeNanos()     // Catch:{ IOException -> 0x16d8 }
            r14 = 0
            int r4 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            int r4 = -r4
            int r4 = -r4
            r12 = r4 ^ 7
            r4 = r4 & 7
            r10 = 1
            int r4 = r4 << r10
            int r12 = r12 + r4
            java.lang.Object[] r4 = new java.lang.Object[r10]     // Catch:{ IOException -> 0x16d8 }
            k(r9, r12, r4)     // Catch:{ IOException -> 0x16d8 }
            r9 = 0
            r12 = r4[r9]     // Catch:{ IOException -> 0x16d8 }
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ IOException -> 0x16d8 }
            boolean r9 = r8.startsWith(r12)     // Catch:{ IOException -> 0x16d8 }
            if (r9 == 0) goto L_0x16d1
            int r9 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ IOException -> 0x16d8 }
            r12 = 16
            int r9 = r9 >> r12
            r10 = 1
            int r46 = r9 + 1
            java.lang.String r9 = ""
            int r9 = android.view.KeyEvent.keyCodeFromString(r9)     // Catch:{ IOException -> 0x16d8 }
            int r9 = ~r9     // Catch:{ IOException -> 0x16d8 }
            r4 = 0
            int r48 = 0 - r9
            int r9 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ IOException -> 0x16d8 }
            int r9 = r9 >> r12
            int r9 = -r9
            int r12 = com.facetec.sdk.au.AnonymousClass4.d()     // Catch:{ IOException -> 0x16d8 }
            int r13 = r9 * 592
            r14 = -113280(0xfffffffffffe4580, float:NaN)
            int r13 = r13 + r14
            int r14 = ~r9     // Catch:{ IOException -> 0x16d8 }
            r15 = r14 ^ 192(0xc0, float:2.69E-43)
            r4 = r14 & 192(0xc0, float:2.69E-43)
            r4 = r4 | r15
            int r4 = ~r4     // Catch:{ IOException -> 0x16d8 }
            int r4 = r4 * -1182
            int r4 = -r4
            int r4 = -r4
            r15 = r13 ^ r4
            r4 = r4 & r13
            r10 = 1
            int r4 = r4 << r10
            int r15 = r15 + r4
            int r4 = ~r9     // Catch:{ IOException -> 0x16d8 }
            r13 = r4 ^ -193(0xffffffffffffff3f, float:NaN)
            r4 = r4 & -193(0xffffffffffffff3f, float:NaN)
            r4 = r4 | r13
            int r13 = ~r12     // Catch:{ IOException -> 0x16d8 }
            r17 = r4 ^ r13
            r4 = r4 & r13
            r4 = r17 | r4
            int r4 = ~r4     // Catch:{ IOException -> 0x16d8 }
            r9 = r9 | 192(0xc0, float:2.69E-43)
            int r9 = ~r9     // Catch:{ IOException -> 0x16d8 }
            r13 = r4 ^ r9
            r4 = r4 & r9
            r4 = r4 | r13
            int r4 = r4 * -591
            r9 = r15 & r4
            r4 = r4 | r15
            int r9 = r9 + r4
            r4 = r12 ^ r14
            r12 = r12 & r14
            r4 = r4 | r12
            r12 = r4 ^ -193(0xffffffffffffff3f, float:NaN)
            r4 = r4 & -193(0xffffffffffffff3f, float:NaN)
            r4 = r4 | r12
            int r4 = r4 * 591
            int r4 = -r4
            int r4 = -r4
            int r4 = ~r4     // Catch:{ IOException -> 0x16d8 }
            int r9 = r9 - r4
            r4 = 1
            int r49 = r9 + -1
            java.lang.String r50 = "\u0000"
            java.lang.Object[] r9 = new java.lang.Object[r4]     // Catch:{ IOException -> 0x16d8 }
            r47 = 0
            r51 = r9
            g(r46, r47, r48, r49, r50, r51)     // Catch:{ IOException -> 0x16d8 }
            r4 = 0
            r9 = r9[r4]     // Catch:{ IOException -> 0x16d8 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ IOException -> 0x16d8 }
            java.lang.String[] r8 = r8.split(r9)     // Catch:{ IOException -> 0x16d8 }
            int r9 = r8.length     // Catch:{ IOException -> 0x16d8 }
            r10 = 1
            if (r9 <= r10) goto L_0x16d1
            r8 = r8[r10]     // Catch:{ IOException -> 0x16d8 }
            boolean r8 = r8.equalsIgnoreCase(r1)     // Catch:{ IOException -> 0x16d8 }
            if (r8 == 0) goto L_0x16d1
            monitor-exit(r6)     // Catch:{ all -> 0x13c9 }
            r1 = 5
            java.lang.Object[] r3 = new java.lang.Object[r1]
            int[] r1 = new int[r10]
            r4 = 0
            r3[r4] = r1
            int[] r1 = new int[r10]
            r3[r10] = r1
            int[] r1 = new int[r10]
            r5 = 2
            r3[r5] = r1
            r1 = r2 & -21
            int r5 = ~r2
            r6 = 20
            r5 = r5 & r6
            r1 = r1 | r5
            r8 = r38
            r12 = r43
            r13 = r52
            java.lang.Object r5 = android.support.v4.media.session.h.l(r8, r12, r13)
            java.lang.String r5 = (java.lang.String) r5
            r4 = 0
            r6 = r3[r4]
            int[] r6 = (int[]) r6
            r6[r4] = r2
            r6 = 1
            r7 = r3[r6]
            int[] r7 = (int[]) r7
            r7[r4] = r1
            r1 = 0
            r3[r25] = r1
            r3[r26] = r5
            r1 = 287241391(0x111ef4af, float:1.2539401E-28)
            r1 = r1 | r2
            int r1 = ~r1
            r5 = 1056919129(0x3eff4e59, float:0.49864462)
            r5 = r5 | r1
            int r5 = r5 * -658
            r6 = -1362391353(0xffffffffaecb8ec7, float:-9.2567336E-11)
            int r5 = r5 + r6
            r6 = 786500176(0x2ee10a50, float:1.0233647E-10)
            r1 = r1 | r6
            int r1 = r1 * 658
            int r1 = r1 + r5
            r5 = 16
            r6 = r1 & 16
            r1 = r1 | r5
            int r6 = r6 + r1
            r1 = r64 & r6
            r5 = r64 | r6
            int r1 = r1 + r5
            int r5 = r1 << 13
            r6 = r1 & r5
            int r6 = ~r6
            r1 = r1 | r5
            r1 = r1 & r6
            int r5 = r1 >>> 17
            r6 = r1 & r5
            int r6 = ~r6
            r1 = r1 | r5
            r1 = r1 & r6
            r5 = 5
            int r6 = r1 << 5
            int r5 = ~r6
            r5 = r5 & r1
            int r1 = ~r1
            r1 = r1 & r6
            r1 = r1 | r5
            r5 = 2
            r6 = r3[r5]
            int[] r6 = (int[]) r6
            r4 = 0
            r6[r4] = r1
            r7 = r64
            r5 = r3
            goto L_0x0f30
        L_0x16d1:
            r8 = r38
            r12 = r43
            r13 = r52
            goto L_0x16e4
        L_0x16d8:
            r12 = r43
            r13 = r52
            goto L_0x16fa
        L_0x16dd:
            r8 = r38
            r12 = r43
            r13 = r52
            r11 = 6
        L_0x16e4:
            r9 = r7 | 104(0x68, float:1.46E-43)
            r10 = 1
            int r9 = r9 << r10
            r7 = r7 ^ 104(0x68, float:1.46E-43)
            int r9 = r9 - r7
            int r7 = r9 + -103
            r38 = r8
            r43 = r12
            r52 = r13
            goto L_0x14b4
        L_0x16f5:
            r12 = r43
            r13 = r52
            r11 = 6
        L_0x16fa:
            r7 = r64
            r17 = r38
            goto L_0x182e
        L_0x1700:
            r12 = r43
            r13 = r52
            r11 = 6
            r7 = r64
            r17 = r38
            goto L_0x17fb
        L_0x170b:
            r0 = move-exception
            r8 = r38
            r12 = r43
            r13 = r52
        L_0x1712:
            r11 = 6
            r1 = r0
            goto L_0x1727
        L_0x1715:
            r0 = move-exception
            r8 = r38
            r12 = r43
            r13 = r52
            goto L_0x1712
        L_0x171d:
            r0 = move-exception
            r12 = r7
            r8 = r38
            goto L_0x1712
        L_0x1722:
            r0 = move-exception
            r12 = r7
            r8 = r38
            goto L_0x1712
        L_0x1727:
            java.lang.Throwable r3 = r1.getCause()     // Catch:{ InterruptedException -> 0x1735, all -> 0x172e }
            if (r3 == 0) goto L_0x173c
            throw r3     // Catch:{ InterruptedException -> 0x1735, all -> 0x172e }
        L_0x172e:
            r0 = move-exception
            r7 = r64
            r1 = r0
            r17 = r8
            goto L_0x1770
        L_0x1735:
            r0 = move-exception
            r7 = r64
            r1 = r0
            r17 = r8
            goto L_0x176d
        L_0x173c:
            throw r1     // Catch:{ InterruptedException -> 0x1735, all -> 0x172e }
        L_0x173d:
            r0 = move-exception
            r12 = r7
            r8 = r38
            r11 = 6
            r1 = r0
            java.lang.Throwable r3 = r1.getCause()     // Catch:{ InterruptedException -> 0x1735, all -> 0x172e }
            if (r3 == 0) goto L_0x174a
            throw r3     // Catch:{ InterruptedException -> 0x1735, all -> 0x172e }
        L_0x174a:
            throw r1     // Catch:{ InterruptedException -> 0x1735, all -> 0x172e }
        L_0x174b:
            r12 = r7
            r7 = r64
            r10 = r8
            r7 = r12
            r9 = r1
            goto L_0x1242
        L_0x1753:
            r0 = move-exception
            r12 = r7
        L_0x1755:
            r17 = r38
            r11 = 6
            r7 = r64
        L_0x175a:
            r1 = r0
            goto L_0x1770
        L_0x175c:
            r0 = move-exception
            r12 = r7
        L_0x175e:
            r17 = r38
            r11 = 6
            r7 = r64
            r1 = r0
            goto L_0x176d
        L_0x1765:
            r0 = move-exception
            r12 = r7
            r6 = r11
            goto L_0x1755
        L_0x1769:
            r0 = move-exception
            r12 = r7
            r6 = r11
            goto L_0x175e
        L_0x176d:
            throw r1     // Catch:{ all -> 0x176e }
        L_0x176e:
            r0 = move-exception
            goto L_0x175a
        L_0x1770:
            r14.destroy()     // Catch:{ Exception -> 0x1773 }
        L_0x1773:
            throw r1     // Catch:{ Exception -> 0x17fb }
        L_0x1774:
            r0 = move-exception
            r6 = r11
            goto L_0x13ca
        L_0x1778:
            r12 = r7
            r6 = r11
            r17 = r38
            r11 = 6
            r7 = r64
            goto L_0x17fb
        L_0x1781:
            r0 = move-exception
            r12 = r7
            r6 = r11
            r17 = r38
        L_0x1786:
            r11 = 6
            r7 = r64
            r1 = r0
            goto L_0x1791
        L_0x178b:
            r0 = move-exception
            r17 = r1
            r12 = r7
            r6 = r11
            goto L_0x1786
        L_0x1791:
            java.lang.Throwable r3 = r1.getCause()     // Catch:{ Exception -> 0x17fb }
            if (r3 == 0) goto L_0x1798
            throw r3     // Catch:{ Exception -> 0x17fb }
        L_0x1798:
            throw r1     // Catch:{ Exception -> 0x17fb }
        L_0x1799:
            r0 = move-exception
            r17 = r1
            r12 = r7
            r6 = r11
            r11 = 6
            r7 = r64
        L_0x17a1:
            r1 = r0
            goto L_0x17ad
        L_0x17a3:
            r0 = move-exception
            r17 = r1
            r12 = r7
            r40 = r8
            r7 = r6
            r6 = r11
            r11 = 6
            goto L_0x17a1
        L_0x17ad:
            java.lang.Throwable r3 = r1.getCause()     // Catch:{ Exception -> 0x17fb }
            if (r3 == 0) goto L_0x17b4
            throw r3     // Catch:{ Exception -> 0x17fb }
        L_0x17b4:
            throw r1     // Catch:{ Exception -> 0x17fb }
        L_0x17b5:
            r17 = r1
        L_0x17b7:
            r12 = r7
            r40 = r8
            r7 = r6
            r6 = r11
            goto L_0x1424
        L_0x17be:
            r0 = move-exception
            r17 = r1
        L_0x17c1:
            r12 = r7
            r40 = r8
            r7 = r6
            r6 = r11
            r11 = 6
            r3 = r0
            goto L_0x17d5
        L_0x17c9:
            r0 = move-exception
            r17 = r1
            r45 = r5
            goto L_0x17c1
        L_0x17cf:
            r0 = move-exception
            r17 = r1
            r45 = r5
            goto L_0x17c1
        L_0x17d5:
            java.lang.Throwable r1 = r3.getCause()     // Catch:{ Exception -> 0x17fb }
            if (r1 == 0) goto L_0x17dc
            throw r1     // Catch:{ Exception -> 0x17fb }
        L_0x17dc:
            throw r3     // Catch:{ Exception -> 0x17fb }
        L_0x17dd:
            r17 = r1
        L_0x17df:
            r45 = r5
            goto L_0x17b7
        L_0x17e2:
            r0 = move-exception
            r17 = r1
            r45 = r5
            r12 = r7
            r40 = r8
            r7 = r6
            r6 = r11
            r11 = 6
            r3 = r0
        L_0x17ee:
            java.lang.Throwable r1 = r3.getCause()     // Catch:{ Exception -> 0x17fb }
            if (r1 == 0) goto L_0x17f5
            throw r1     // Catch:{ Exception -> 0x17fb }
        L_0x17f5:
            throw r3     // Catch:{ Exception -> 0x17fb }
        L_0x17f6:
            r17 = r1
            r32 = r3
            goto L_0x17df
        L_0x17fb:
            java.io.IOException r1 = new java.io.IOException     // Catch:{ IOException -> 0x182e }
            r3 = 14
            int[] r3 = new int[r3]     // Catch:{ IOException -> 0x182e }
            r3 = {288005614, -634798008, 790065929, -1696513699, 1443945450, 1232616636, -1032153928, 1808199070, 97947526, 232536733, 511262642, 387742035, -594186033, 256945399} // fill-array     // Catch:{ IOException -> 0x182e }
            int r5 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ IOException -> 0x182e }
            byte r5 = (byte) r5     // Catch:{ IOException -> 0x182e }
            int r5 = -r5
            int r5 = -r5
            r8 = r5 & 28
            r5 = r5 | 28
            int r8 = r8 + r5
            r5 = 1
            java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ IOException -> 0x182e }
            k(r3, r8, r9)     // Catch:{ IOException -> 0x182e }
            r3 = 0
            r5 = r9[r3]     // Catch:{ IOException -> 0x182e }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ IOException -> 0x182e }
            r1.<init>(r5)     // Catch:{ IOException -> 0x182e }
            throw r1     // Catch:{ IOException -> 0x182e }
        L_0x181f:
            r17 = r1
            r32 = r3
            r45 = r5
            r12 = r7
            r40 = r8
            r7 = r6
            r6 = r11
            r11 = 6
            goto L_0x182e
        L_0x182c:
            monitor-exit(r6)
            throw r1
        L_0x182e:
            monitor-exit(r6)
        L_0x182f:
            r1 = 1
            goto L_0x183d
        L_0x1831:
            r17 = r1
            r32 = r3
            r45 = r5
            r12 = r7
            r40 = r8
            r11 = 6
            r7 = r6
            goto L_0x182f
        L_0x183d:
            r3 = r40 ^ 1
            r5 = r40 & 1
            int r5 = r5 << r1
            int r8 = r3 + r5
            r6 = r7
            r7 = r12
            r1 = r17
            r3 = r32
            r5 = r45
            goto L_0x0f85
        L_0x184e:
            r7 = r6
        L_0x184f:
            r1 = 1
            r3 = 5
            goto L_0x1855
        L_0x1852:
            r7 = r2
            r2 = r8
            goto L_0x184f
        L_0x1855:
            java.lang.Object[] r5 = new java.lang.Object[r3]
            int[] r3 = new int[r1]
            r4 = 0
            r5[r4] = r3
            int[] r6 = new int[r1]
            r5[r1] = r6
            int[] r8 = new int[r1]
            r1 = 2
            r5[r1] = r8
            int[] r3 = (int[]) r3
            r3[r4] = r2
            int[] r6 = (int[]) r6
            r6[r4] = r2
            r1 = 0
            r5[r25] = r1
            r5[r26] = r1
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            long r8 = r1.getId()
            int r1 = (int) r8
            r3 = -509609538(0xffffffffe19ff9be, float:-3.688785E20)
            r3 = r3 | r1
            int r3 = r3 * -627
            r6 = 1974395076(0x75aee0c4, float:4.4336838E32)
            int r3 = r3 + r6
            r6 = -563648701(0xffffffffde676743, float:-4.16859245E18)
            r6 = r6 | r1
            int r6 = ~r6
            r8 = 526915305(0x1f6816e9, float:4.9146862E-20)
            r6 = r6 | r8
            int r6 = r6 * -627
            int r6 = r6 + r3
            int r3 = ~r1
            r9 = 563648700(0x219898bc, float:1.0340349E-18)
            r3 = r3 | r9
            int r3 = ~r3
            r1 = r1 | r8
            int r1 = ~r1
            r1 = r1 | r3
            int r1 = r1 * 627
            int r1 = r1 + r6
            int r1 = -r1
            int r1 = -r1
            r3 = r7 | r1
            r6 = 1
            int r3 = r3 << r6
            r1 = r1 ^ r7
            int r3 = r3 - r1
            int r1 = r3 << 13
            int r6 = ~r1
            r6 = r6 & r3
            int r3 = ~r3
            r1 = r1 & r3
            r1 = r1 | r6
            int r3 = r1 >>> 17
            int r6 = ~r3
            r6 = r6 & r1
            int r1 = ~r1
            r1 = r1 & r3
            r1 = r1 | r6
            r3 = 5
            int r6 = r1 << 5
            r1 = r1 ^ r6
            r6 = 2
            r8 = r5[r6]
            int[] r8 = (int[]) r8
            r4 = 0
            r8[r4] = r1
            r1 = 1
        L_0x18c0:
            r6 = r5[r1]
            int[] r6 = (int[]) r6
            r6 = r6[r4]
            if (r6 == r2) goto L_0x18c9
            return r5
        L_0x18c9:
            java.lang.Object[] r5 = new java.lang.Object[r3]
            int[] r3 = new int[r1]
            r5[r4] = r3
            int[] r6 = new int[r1]
            r5[r1] = r6
            int[] r8 = new int[r1]
            r1 = 2
            r5[r1] = r8
            int[] r3 = (int[]) r3
            r3[r4] = r2
            int[] r6 = (int[]) r6
            r6[r4] = r2
            r1 = 0
            r5[r25] = r1
            r5[r26] = r1
            int r1 = ~r2
            r3 = 629371836(0x258373bc, float:2.2803302E-16)
            r3 = r3 | r1
            int r3 = r3 * -757
            r6 = -446446956(0xffffffffe563c294, float:-6.722291E22)
            int r3 = r3 + r6
            r6 = -444336194(0xffffffffe583f7be, float:-7.790001E22)
            r6 = r6 | r2
            int r6 = ~r6
            int r6 = r6 * 1514
            int r6 = r6 + r3
            r3 = -461192170(0xffffffffe482c416, float:-1.929765E22)
            r3 = r3 | r1
            int r3 = ~r3
            r8 = 16855976(0x10133a8, float:2.373062E-38)
            r3 = r3 | r8
            r8 = 1073708029(0x3fff7bfd, float:1.9959713)
            r8 = r8 | r2
            int r8 = ~r8
            r3 = r3 | r8
            int r3 = r3 * 757
            int r3 = r3 + r6
            int r6 = com.facetec.sdk.au.AnonymousClass4.d()
            int r8 = r3 * 565
            r9 = r3 | r6
            int r9 = ~r9
            r11 = -1
            r12 = r11 ^ r9
            r9 = r9 | r12
            int r9 = r9 * -564
            int r9 = -r9
            int r9 = -r9
            r12 = r8 | r9
            r10 = 1
            int r12 = r12 << r10
            r8 = r8 ^ r9
            int r12 = r12 - r8
            r8 = r11 ^ r3
            r8 = r8 | r3
            r9 = r8 ^ r6
            r8 = r8 & r6
            r8 = r8 | r9
            int r8 = ~r8
            int r8 = r8 * 1128
            r9 = r12 ^ r8
            r8 = r8 & r12
            r10 = 1
            int r8 = r8 << r10
            int r9 = r9 + r8
            int r6 = ~r6
            r8 = -1
            r11 = r8 ^ r6
            r6 = r6 | r11
            int r6 = ~r6
            int r3 = ~r3
            r3 = r3 | r6
            int r3 = r3 * 564
            int r3 = -r3
            int r3 = -r3
            r6 = r9 ^ r3
            r3 = r3 & r9
            r8 = 1
            int r3 = r3 << r8
            int r6 = r6 + r3
            r3 = r7 | r6
            int r3 = r3 << r8
            r6 = r6 ^ r7
            int r3 = r3 - r6
            int r6 = r3 << 13
            r3 = r3 ^ r6
            int r6 = r3 >>> 17
            r8 = r3 & r6
            int r8 = ~r8
            r3 = r3 | r6
            r3 = r3 & r8
            r6 = 5
            int r8 = r3 << 5
            r3 = r3 ^ r8
            r6 = 2
            r8 = r5[r6]
            int[] r8 = (int[]) r8
            r4 = 0
            r8[r4] = r3
            r3 = 1
            r6 = r5[r3]
            int[] r6 = (int[]) r6
            r6 = r6[r4]
            if (r6 == r2) goto L_0x1968
            return r5
        L_0x1968:
            r5 = r63 & 1
            if (r5 != 0) goto L_0x1e51
            r5 = 8
            int[] r6 = new int[r5]
            r6 = {-894169915, 274709248, -2067230204, -1427957277, 828425146, 479770766, -635175775, 122996671} // fill-array
            int r8 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r8 = r8 >> r5
            int r5 = -r8
            int r5 = ~r5
            int r5 = 12 - r5
            java.lang.Object[] r8 = new java.lang.Object[r3]
            k(r6, r5, r8)
            r4 = 0
            r5 = r8[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch:{ all -> 0x1dd6 }
            r6[r4] = r5     // Catch:{ all -> 0x1dd6 }
            long r8 = android.widget.ExpandableListView.getPackedPositionForGroup(r4)     // Catch:{ all -> 0x1dd6 }
            r10 = 0
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            r8 = r5 | 17
            int r8 = r8 << r3
            r5 = r5 ^ 17
            int r37 = r8 - r5
            int r5 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)     // Catch:{ all -> 0x1dd6 }
            r8 = r5 ^ 23
            r5 = r5 & 23
            int r5 = r5 << r3
            int r39 = r8 + r5
            java.lang.String r3 = ""
            r5 = 48
            int r3 = android.text.TextUtils.indexOf(r3, r5, r4, r4)     // Catch:{ all -> 0x1dd6 }
            int r5 = com.facetec.sdk.ea.AnonymousClass3.c()     // Catch:{ all -> 0x1dd6 }
            int r8 = r3 * 398
            r9 = -93456(0xfffffffffffe92f0, float:NaN)
            int r8 = r8 + r9
            int r9 = ~r3     // Catch:{ all -> 0x1dd6 }
            int r11 = ~r5     // Catch:{ all -> 0x1dd6 }
            r12 = r9 ^ r11
            r11 = r11 & r9
            r11 = r11 | r12
            int r11 = ~r11     // Catch:{ all -> 0x1dd6 }
            r12 = r9 ^ 236(0xec, float:3.31E-43)
            r13 = r9 & 236(0xec, float:3.31E-43)
            r12 = r12 | r13
            int r12 = ~r12     // Catch:{ all -> 0x1dd6 }
            r13 = r11 ^ r12
            r11 = r11 & r12
            r11 = r11 | r13
            int r12 = ~r5     // Catch:{ all -> 0x1dd6 }
            r13 = r12 ^ 236(0xec, float:3.31E-43)
            r12 = r12 & 236(0xec, float:3.31E-43)
            r12 = r12 | r13
            int r12 = ~r12     // Catch:{ all -> 0x1dd6 }
            r13 = r11 ^ r12
            r11 = r11 & r12
            r11 = r11 | r13
            int r11 = r11 * -397
            r12 = r8 ^ r11
            r8 = r8 & r11
            r10 = 1
            int r8 = r8 << r10
            int r12 = r12 + r8
            int r8 = ~r3     // Catch:{ all -> 0x1dd6 }
            r11 = r8 ^ 236(0xec, float:3.31E-43)
            r8 = r8 & 236(0xec, float:3.31E-43)
            r8 = r8 | r11
            int r8 = ~r8     // Catch:{ all -> 0x1dd6 }
            int r8 = r8 * -397
            int r8 = -r8
            int r8 = -r8
            int r8 = ~r8     // Catch:{ all -> 0x1dd6 }
            int r12 = r12 - r8
            r8 = 1
            int r12 = r12 - r8
            r8 = r9 ^ 236(0xec, float:3.31E-43)
            r9 = r9 & 236(0xec, float:3.31E-43)
            r8 = r8 | r9
            int r8 = ~r8     // Catch:{ all -> 0x1dd6 }
            r5 = r5 | r8
            r8 = -237(0xffffffffffffff13, float:NaN)
            r9 = r8 ^ r3
            r3 = r3 & r8
            r3 = r3 | r9
            int r3 = ~r3     // Catch:{ all -> 0x1dd6 }
            r8 = r5 ^ r3
            r3 = r3 & r5
            r3 = r3 | r8
            int r3 = r3 * 397
            r5 = r12 | r3
            r8 = 1
            int r5 = r5 << r8
            r3 = r3 ^ r12
            int r40 = r5 - r3
            java.lang.String r41 = "￿￉￾\n\t\u000f\u0000\t\u000f￉￞\n\t\u000f\u0000\u0013\u000f￼\t￿\r\n\u0004"
            java.lang.Object[] r3 = new java.lang.Object[r8]     // Catch:{ all -> 0x1dd6 }
            r38 = 0
            r42 = r3
            g(r37, r38, r39, r40, r41, r42)     // Catch:{ all -> 0x1dd6 }
            r4 = 0
            r3 = r3[r4]     // Catch:{ all -> 0x1dd6 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x1dd6 }
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x1dd6 }
            int r5 = android.view.ViewConfiguration.getMaximumDrawingCacheSize()     // Catch:{ all -> 0x1dd6 }
            int r5 = r5 >> 24
            int r5 = -r5
            r8 = r5 ^ 7
            r5 = r5 & 7
            r9 = 1
            int r5 = r5 << r9
            int r37 = r8 + r5
            r5 = 0
            float r8 = android.graphics.PointF.length(r5, r5)     // Catch:{ all -> 0x1dd6 }
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            r5 = 16
            r9 = r8 & 16
            r8 = r8 | r5
            int r39 = r9 + r8
            long r8 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x1dd6 }
            r11 = 0
            int r5 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            int r5 = 240 - r5
            java.lang.String r41 = "\u000b\n\u0010￪\u000b￼￾￼￺\u0000\r\t￼￪\u0004￼"
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x1dd6 }
            r38 = 1
            r40 = r5
            r42 = r9
            g(r37, r38, r39, r40, r41, r42)     // Catch:{ all -> 0x1dd6 }
            r4 = 0
            r5 = r9[r4]     // Catch:{ all -> 0x1dd6 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x1dd6 }
            r8 = 1
            java.lang.Class[] r9 = new java.lang.Class[r8]     // Catch:{ all -> 0x1dd6 }
            java.lang.Class<java.lang.String> r8 = java.lang.String.class
            r9[r4] = r8     // Catch:{ all -> 0x1dd6 }
            java.lang.reflect.Method r3 = r3.getMethod(r5, r9)     // Catch:{ all -> 0x1dd6 }
            r5 = r61
            java.lang.Object r3 = r3.invoke(r5, r6)     // Catch:{ all -> 0x1dd6 }
            if (r3 == 0) goto L_0x1dd9
            java.lang.String r5 = ""
            int r5 = android.text.TextUtils.getOffsetAfter(r5, r4)     // Catch:{ all -> 0x1dd6 }
            int r5 = -r5
            r6 = r5 | 24
            r8 = 1
            int r6 = r6 << r8
            r5 = r5 ^ 24
            int r37 = r6 - r5
            int r5 = android.view.View.resolveSizeAndState(r4, r4, r4)     // Catch:{ all -> 0x1dd6 }
            int r5 = -r5
            int r5 = -r5
            r6 = r5 ^ 37
            r5 = r5 & 37
            int r5 = r5 << r8
            int r39 = r6 + r5
            float r5 = android.util.TypedValue.complexToFloat(r4)     // Catch:{ all -> 0x1dd6 }
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            int r5 = -r5
            r6 = r5 | 232(0xe8, float:3.25E-43)
            int r6 = r6 << r8
            r5 = r5 ^ 232(0xe8, float:3.25E-43)
            int r40 = r6 - r5
            java.lang.String r41 = "\u0003\u0001\u0007\u0014\u0003￢ￌ\f\u0007\u000b\u0002￿ￌ\u000e\u000e￿ￌ\u0002\u0007\r\u0010\u0002\f￿\u0010\u0003\u0005￿\f￿￫\u0017\u0001\u0007\n\r￮"
            java.lang.Object[] r5 = new java.lang.Object[r8]     // Catch:{ all -> 0x1dd6 }
            r38 = 1
            r42 = r5
            g(r37, r38, r39, r40, r41, r42)     // Catch:{ all -> 0x1dd6 }
            r4 = 0
            r5 = r5[r4]     // Catch:{ all -> 0x1dd6 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x1dd6 }
            java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ all -> 0x1dd6 }
            r6 = 8
            int[] r8 = new int[r6]     // Catch:{ all -> 0x1dd6 }
            r8 = {-203955859, -2061128087, -1686357114, -808459053, 1797679876, -2002241289, 1842735463, -1920962859} // fill-array     // Catch:{ all -> 0x1dd6 }
            int r6 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x1dd6 }
            r9 = 16
            int r6 = r6 >> r9
            int r6 = -r6
            r9 = r6 ^ 15
            r6 = r6 & 15
            r10 = 1
            int r6 = r6 << r10
            int r9 = r9 + r6
            java.lang.Object[] r6 = new java.lang.Object[r10]     // Catch:{ all -> 0x1dd6 }
            k(r8, r9, r6)     // Catch:{ all -> 0x1dd6 }
            r4 = 0
            r6 = r6[r4]     // Catch:{ all -> 0x1dd6 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x1dd6 }
            r8 = 0
            java.lang.reflect.Method r5 = r5.getMethod(r6, r8)     // Catch:{ all -> 0x1dd6 }
            java.lang.Object r5 = r5.invoke(r3, r8)     // Catch:{ all -> 0x1dd6 }
            java.util.List r5 = (java.util.List) r5     // Catch:{ all -> 0x1dd6 }
            if (r5 == 0) goto L_0x1dd9
            java.util.Iterator r5 = r5.iterator()
        L_0x1ad5:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x1dd9
            java.lang.Object r6 = r5.next()
            int r8 = android.view.ViewConfiguration.getTouchSlop()     // Catch:{ all -> 0x1dd6 }
            r9 = 8
            int r8 = r8 >> r9
            int r8 = -r8
            int r8 = -r8
            r11 = r8 ^ 8
            r8 = r8 & r9
            r9 = 1
            int r8 = r8 << r9
            int r37 = r11 + r8
            r10 = 0
            int r8 = android.widget.ExpandableListView.getPackedPositionChild(r10)     // Catch:{ all -> 0x1dd6 }
            int r8 = -r8
            r10 = r8 ^ 28
            r8 = r8 & 28
            int r8 = r8 << r9
            int r39 = r10 + r8
            r4 = 0
            int r8 = android.graphics.Color.alpha(r4)     // Catch:{ all -> 0x1dd6 }
            int r8 = r8 + 234
            java.lang.String r41 = "ￊ\u0000\u0005\u000b\u000e\u0000\n�\u0001\t�￪\u0010\n\u0001\n\u000b\f\t\u000b￟ￊ\u0010\n\u0001\u0010\n\u000b￿"
            java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x1dd6 }
            r38 = 1
            r40 = r8
            r42 = r11
            g(r37, r38, r39, r40, r41, r42)     // Catch:{ all -> 0x1dd6 }
            r4 = 0
            r8 = r11[r4]     // Catch:{ all -> 0x1dd6 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x1dd6 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x1dd6 }
            int r9 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x1dd6 }
            r11 = 16
            int r9 = r9 >> r11
            r11 = 5
            int r37 = r9 + 5
            java.lang.String r9 = ""
            int r9 = android.text.TextUtils.getTrimmedLength(r9)     // Catch:{ all -> 0x1dd6 }
            int r39 = 14 - r9
            int r9 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x1dd6 }
            r11 = 8
            int r9 = r9 >> r11
            int r9 = -r9
            int r9 = -r9
            int r9 = ~r9     // Catch:{ all -> 0x1dd6 }
            int r9 = 232 - r9
            java.lang.String r41 = "\u0002￫￾\n\u0002\u0004\u0002\u0011￭￾\u0000\b￾\u0004"
            r10 = 1
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x1dd6 }
            r38 = 0
            r40 = r9
            r42 = r11
            g(r37, r38, r39, r40, r41, r42)     // Catch:{ all -> 0x1dd6 }
            r4 = 0
            r9 = r11[r4]     // Catch:{ all -> 0x1dd6 }
            java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x1dd6 }
            r11 = 0
            java.lang.reflect.Method r8 = r8.getMethod(r9, r11)     // Catch:{ all -> 0x1dd6 }
            java.lang.Object r6 = r8.invoke(r6, r11)     // Catch:{ all -> 0x1dd6 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x1dd6 }
            r8 = 1
            java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x1dd6 }
            r4 = 0
            r9[r4] = r6     // Catch:{ all -> 0x1dd6 }
            r11 = 0
            int r8 = android.widget.ExpandableListView.getPackedPositionGroup(r11)     // Catch:{ all -> 0x1dd6 }
            int r8 = -r8
            r11 = r8 & 24
            r8 = r8 | 24
            int r37 = r11 + r8
            float r8 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x1dd6 }
            r11 = 0
            int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            int r8 = -r8
            int r8 = -r8
            r11 = r8 | 36
            r10 = 1
            int r11 = r11 << r10
            r8 = r8 ^ 36
            int r39 = r11 - r8
            r4 = 0
            double r11 = android.telephony.cdma.CdmaCellLocation.convertQuartSecToDecDegrees(r4)     // Catch:{ all -> 0x1dd6 }
            r13 = 0
            int r8 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            int r8 = -r8
            r11 = r8 ^ 232(0xe8, float:3.25E-43)
            r8 = r8 & 232(0xe8, float:3.25E-43)
            int r8 = r8 << r10
            int r40 = r11 + r8
            java.lang.String r41 = "\u0003\u0001\u0007\u0014\u0003￢ￌ\f\u0007\u000b\u0002￿ￌ\u000e\u000e￿ￌ\u0002\u0007\r\u0010\u0002\f￿\u0010\u0003\u0005￿\f￿￫\u0017\u0001\u0007\n\r￮"
            java.lang.Object[] r8 = new java.lang.Object[r10]     // Catch:{ all -> 0x1dd6 }
            r38 = 1
            r42 = r8
            g(r37, r38, r39, r40, r41, r42)     // Catch:{ all -> 0x1dd6 }
            r4 = 0
            r8 = r8[r4]     // Catch:{ all -> 0x1dd6 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x1dd6 }
            java.lang.Class r8 = java.lang.Class.forName(r8)     // Catch:{ all -> 0x1dd6 }
            java.lang.String r11 = ""
            r12 = 48
            int r11 = android.text.TextUtils.lastIndexOf(r11, r12, r4)     // Catch:{ all -> 0x1dd6 }
            int r11 = -r11
            int r11 = ~r11     // Catch:{ all -> 0x1dd6 }
            int r37 = 9 - r11
            int r11 = android.graphics.Color.blue(r4)     // Catch:{ all -> 0x1dd6 }
            int r11 = -r11
            int r13 = r11 * 503
            int r13 = r13 + 8551
            r14 = r11 | 17
            int r14 = r14 * -502
            int r14 = r14 + r13
            int r13 = ~r11     // Catch:{ all -> 0x1dd6 }
            r15 = r13 | -18
            int r15 = ~r15     // Catch:{ all -> 0x1dd6 }
            r17 = r13 ^ r1
            r13 = r13 & r1
            r13 = r17 | r13
            int r13 = ~r13     // Catch:{ all -> 0x1dd6 }
            r17 = r15 ^ r13
            r13 = r13 & r15
            r13 = r17 | r13
            r15 = r11 ^ 17
            r17 = r11 & 17
            r15 = r15 | r17
            r17 = r15 ^ r2
            r23 = r15 & r2
            r4 = r17 | r23
            int r4 = ~r4     // Catch:{ all -> 0x1dd6 }
            r17 = r13 ^ r4
            r4 = r4 & r13
            r4 = r17 | r4
            int r4 = r4 * -502
            int r4 = r4 + r14
            int r11 = ~r11     // Catch:{ all -> 0x1dd6 }
            r11 = r11 | r1
            r13 = r11 ^ 17
            r11 = r11 & 17
            r11 = r11 | r13
            int r11 = ~r11     // Catch:{ all -> 0x1dd6 }
            r13 = r15 | r2
            int r13 = ~r13     // Catch:{ all -> 0x1dd6 }
            r11 = r11 | r13
            int r11 = r11 * 502
            r13 = r4 & r11
            r4 = r4 | r11
            int r39 = r13 + r4
            r4 = 0
            int r11 = android.graphics.drawable.Drawable.resolveOpacity(r4, r4)     // Catch:{ all -> 0x1dd6 }
            int r11 = -r11
            r13 = r11 | 237(0xed, float:3.32E-43)
            r10 = 1
            int r13 = r13 << r10
            r11 = r11 ^ 237(0xed, float:3.32E-43)
            int r40 = r13 - r11
            java.lang.String r41 = "\u0010￨￾\u0005\u0002￿\b\u000b￩\f\u0002\t\tￚ\u000b￾\u0007"
            java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x1dd6 }
            r38 = 1
            r42 = r11
            g(r37, r38, r39, r40, r41, r42)     // Catch:{ all -> 0x1dd6 }
            r4 = 0
            r11 = r11[r4]     // Catch:{ all -> 0x1dd6 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ all -> 0x1dd6 }
            r10 = 1
            java.lang.Class[] r13 = new java.lang.Class[r10]     // Catch:{ all -> 0x1dd6 }
            java.lang.Class<java.lang.String> r14 = java.lang.String.class
            r13[r4] = r14     // Catch:{ all -> 0x1dd6 }
            java.lang.reflect.Method r8 = r8.getMethod(r11, r13)     // Catch:{ all -> 0x1dd6 }
            java.lang.Object r8 = r8.invoke(r3, r9)     // Catch:{ all -> 0x1dd6 }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x1dd6 }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x1dd6 }
            if (r8 == 0) goto L_0x1dce
            int r8 = r6.length()
            r9 = 20
            if (r8 < r9) goto L_0x1dce
            r8 = 0
        L_0x1c2e:
            int r11 = r6.length()
            int r11 = r11 - r9
            if (r8 > r11) goto L_0x1dce
            int r11 = r8 + 20
            java.lang.String r11 = r6.substring(r8, r11)
            r13 = 2
            java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0158 }
            r13 = 931995(0xe389b, float:1.306003E-39)
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)     // Catch:{ all -> 0x0158 }
            r10 = 1
            r14[r10] = r13     // Catch:{ all -> 0x0158 }
            r4 = 0
            r14[r4] = r11     // Catch:{ all -> 0x0158 }
            r11 = 507135941(0x1e3a47c5, float:9.8616E-21)
            java.lang.Object r11 = com.facetec.sdk.jf.c((int) r11)     // Catch:{ all -> 0x0158 }
            if (r11 != 0) goto L_0x1c96
            int r11 = android.view.Gravity.getAbsoluteGravity(r4, r4)     // Catch:{ all -> 0x0158 }
            int r37 = r11 + 24
            int r11 = android.view.View.resolveSizeAndState(r4, r4, r4)     // Catch:{ all -> 0x0158 }
            char r11 = (char) r11     // Catch:{ all -> 0x0158 }
            int r13 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0158 }
            r15 = 16
            int r13 = r13 >> r15
            int r13 = r13 + 689
            r15 = 2
            byte r4 = (byte) r15     // Catch:{ all -> 0x0158 }
            int r9 = r4 + -2
            byte r9 = (byte) r9     // Catch:{ all -> 0x0158 }
            byte r10 = (byte) r9     // Catch:{ all -> 0x0158 }
            r12 = 1
            java.lang.Object[] r15 = new java.lang.Object[r12]     // Catch:{ all -> 0x0158 }
            l(r4, r9, r10, r15)     // Catch:{ all -> 0x0158 }
            r4 = 0
            r9 = r15[r4]     // Catch:{ all -> 0x0158 }
            r42 = r9
            java.lang.String r42 = (java.lang.String) r42     // Catch:{ all -> 0x0158 }
            r9 = 2
            java.lang.Class[] r15 = new java.lang.Class[r9]     // Catch:{ all -> 0x0158 }
            java.lang.Class<java.lang.String> r9 = java.lang.String.class
            r15[r4] = r9     // Catch:{ all -> 0x0158 }
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0158 }
            r10 = 1
            r15[r10] = r9     // Catch:{ all -> 0x0158 }
            r40 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
            r41 = 0
            r38 = r11
            r39 = r13
            r43 = r15
            java.lang.Object r11 = com.facetec.sdk.jf.c(r37, r38, r39, r40, r41, r42, r43)     // Catch:{ all -> 0x0158 }
        L_0x1c96:
            java.lang.reflect.Method r11 = (java.lang.reflect.Method) r11     // Catch:{ all -> 0x0158 }
            r9 = 0
            java.lang.Object r11 = r11.invoke(r9, r14)     // Catch:{ all -> 0x0158 }
            java.lang.Long r11 = (java.lang.Long) r11     // Catch:{ all -> 0x0158 }
            long r11 = r11.longValue()     // Catch:{ all -> 0x0158 }
            r9 = -353964437(0xffffffffeae6ee6b, float:-1.3958942E26)
            long r13 = (long) r9
            r9 = 253(0xfd, float:3.55E-43)
            r61 = r5
            long r4 = (long) r9
            long r37 = r4 * r13
            long r4 = r4 * r11
            long r4 = r4 + r37
            r9 = -252(0xffffffffffffff04, float:NaN)
            r37 = r11
            long r10 = (long) r9
            r12 = r6
            r9 = -1
            long r6 = (long) r9
            long r39 = r13 ^ r6
            long r41 = r37 ^ r6
            long r39 = r39 | r41
            long r39 = r39 ^ r6
            r15 = r8
            long r8 = (long) r2
            long r43 = r8 ^ r6
            long r41 = r41 | r43
            long r43 = r41 ^ r6
            long r39 = r39 | r43
            long r37 = r13 | r37
            long r8 = r37 | r8
            long r8 = r8 ^ r6
            long r39 = r39 | r8
            long r39 = r39 * r10
            long r39 = r39 + r4
            long r10 = r10 * r37
            long r10 = r10 + r39
            r4 = 252(0xfc, float:3.53E-43)
            long r4 = (long) r4
            long r13 = r41 | r13
            long r6 = r6 ^ r13
            long r6 = r6 | r8
            long r4 = r4 * r6
            long r4 = r4 + r10
            r6 = 1991611984(0x76b59650, float:1.8415126E33)
            long r6 = (long) r6
            long r4 = r4 + r6
            long r6 = r4 >> r22
            int r7 = (int) r6
            r6 = 541434018(0x2045a0a2, float:1.6739698E-19)
            r8 = r2 | r6
            int r8 = r8 * 988
            r9 = 1545156554(0x5c1937ca, float:1.72508049E17)
            int r8 = r8 + r9
            r9 = 2029516454(0x78f7f6a6, float:4.0234373E34)
            r9 = r9 | r1
            int r9 = ~r9
            r10 = -2080372480(0xffffffff84000900, float:-1.505046E-36)
            r9 = r9 | r10
            int r9 = r9 * -1976
            int r9 = r9 + r8
            r8 = 592290043(0x234da0fb, float:1.1147161E-17)
            r8 = r8 | r2
            int r8 = ~r8
            r6 = r6 | r8
            r8 = -592290044(0xffffffffdcb25f04, float:-4.01656133E17)
            r8 = r8 | r1
            int r8 = ~r8
            r6 = r6 | r8
            int r6 = r6 * 988
            int r6 = r6 + r9
            r6 = r6 & r7
            int r5 = (int) r4
            long r7 = android.os.SystemClock.uptimeMillis()
            int r4 = (int) r7
            r7 = -1074790914(0xffffffffbfeffdfe, float:-1.8749387)
            r7 = r7 | r4
            int r7 = ~r7
            r8 = 268541956(0x1001a004, float:2.5564036E-29)
            r8 = r8 | r7
            int r8 = r8 * -476
            r9 = 1335326697(0x4f9777e9, float:5.0824361E9)
            int r8 = r8 + r9
            int r7 = r7 * 952
            int r7 = r7 + r8
            int r4 = ~r4
            r8 = -1074790914(0xffffffffbfeffdfe, float:-1.8749387)
            r4 = r4 | r8
            int r4 = ~r4
            int r4 = r4 * 476
            int r4 = r4 + r7
            r4 = r4 & r5
            r5 = r6 ^ r4
            r4 = r4 & r6
            r4 = r4 | r5
            r5 = 1245577864(0x4a3e0288, float:3113122.0)
            if (r4 != r5) goto L_0x1db4
            r4 = 5
            java.lang.Object[] r3 = new java.lang.Object[r4]
            r4 = 1
            int[] r5 = new int[r4]
            r6 = 0
            r3[r6] = r5
            int[] r7 = new int[r4]
            r3[r4] = r7
            int[] r8 = new int[r4]
            r4 = 2
            r3[r4] = r8
            r4 = r2 ^ 70
            int[] r5 = (int[]) r5
            r5[r6] = r2
            int[] r7 = (int[]) r7
            r7[r6] = r4
            r5 = 0
            r3[r25] = r5
            r3[r26] = r5
            java.lang.Runtime r5 = java.lang.Runtime.getRuntime()
            long r5 = r5.maxMemory()
            int r6 = (int) r5
            r5 = -55000184(0xfffffffffcb8c388, float:-7.674788E36)
            r7 = r5 | r6
            int r7 = ~r7
            r8 = -1035563823(0xffffffffc2468cd1, float:-49.637516)
            r7 = r7 | r8
            int r7 = r7 * -964
            r8 = 720020165(0x2aeaa2c5, float:4.1679694E-13)
            int r7 = r7 + r8
            int r6 = ~r6
            r5 = r5 | r6
            int r5 = ~r5
            r6 = 38145105(0x2460c51, float:1.4550277E-37)
            r5 = r5 | r6
            r6 = -964(0xfffffffffffffc3c, float:NaN)
            r8 = 16
            int r5 = android.support.v4.media.session.h.k(r5, r6, r7, r8)
            int r5 = -r5
            int r5 = -r5
            r6 = r64
            r7 = r6 ^ r5
            r5 = r5 & r6
            r8 = 1
            int r5 = r5 << r8
            int r7 = r7 + r5
            int r5 = r7 << 13
            r8 = r7 & r5
            int r8 = ~r8
            r5 = r5 | r7
            r5 = r5 & r8
            int r7 = r5 >>> 17
            int r8 = ~r7
            r8 = r8 & r5
            int r5 = ~r5
            r5 = r5 & r7
            r5 = r5 | r8
            r7 = 5
            int r8 = r5 << 5
            int r7 = ~r8
            r7 = r7 & r5
            int r5 = ~r5
            r5 = r5 & r8
            r5 = r5 | r7
            r7 = 2
            r8 = r3[r7]
            int[] r8 = (int[]) r8
            r4 = 0
            r8[r4] = r5
            r4 = 0
        L_0x1db1:
            r5 = 1
            goto L_0x1e3e
        L_0x1db4:
            r6 = r64
            r5 = r15 ^ 106(0x6a, float:1.49E-43)
            r7 = r15 & 106(0x6a, float:1.49E-43)
            r8 = 1
            int r7 = r7 << r8
            int r5 = r5 + r7
            r7 = r5 | -105(0xffffffffffffff97, float:NaN)
            int r7 = r7 << r8
            r5 = r5 ^ -105(0xffffffffffffff97, float:NaN)
            int r8 = r7 - r5
            r5 = r61
            r7 = r6
            r6 = r12
            r9 = 20
            r12 = 48
            goto L_0x1c2e
        L_0x1dce:
            r61 = r5
            r6 = r7
            r5 = r61
            r7 = r6
            goto L_0x1ad5
        L_0x1dd6:
            r0 = move-exception
            r1 = r0
            goto L_0x1e49
        L_0x1dd9:
            r6 = r7
            r3 = 5
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r3 = 1
            int[] r7 = new int[r3]
            r4 = 0
            r5[r4] = r7
            int[] r8 = new int[r3]
            r5[r3] = r8
            int[] r9 = new int[r3]
            r3 = 2
            r5[r3] = r9
            int[] r7 = (int[]) r7
            r7[r4] = r2
            int[] r8 = (int[]) r8
            r8[r4] = r2
            r3 = 0
            r5[r25] = r3
            r5[r26] = r3
            long r7 = android.os.SystemClock.elapsedRealtime()
            int r3 = (int) r7
            int r3 = ~r3
            r7 = -1046557680(0xffffffffc19ecc10, float:-19.84964)
            r7 = r7 | r3
            int r7 = ~r7
            r8 = -44006327(0xfffffffffd608449, float:-1.8652121E37)
            r7 = r7 | r8
            int r7 = r7 * -983
            r9 = -824840572(0xffffffffced5ee84, float:-1.79458918E9)
            int r7 = r7 + r9
            r3 = r3 | r8
            int r3 = ~r3
            r8 = 10373136(0x9e4810, float:1.453586E-38)
            r3 = r3 | r8
            int r3 = r3 * 983
            int r3 = r3 + r7
            r7 = r6 ^ r3
            r3 = r3 & r6
            r8 = 1
            int r3 = r3 << r8
            int r7 = r7 + r3
            int r3 = r7 << 13
            r8 = r7 & r3
            int r8 = ~r8
            r3 = r3 | r7
            r3 = r3 & r8
            int r7 = r3 >>> 17
            int r8 = ~r7
            r8 = r8 & r3
            int r3 = ~r3
            r3 = r3 & r7
            r3 = r3 | r8
            r7 = 5
            int r8 = r3 << 5
            r7 = r3 & r8
            int r7 = ~r7
            r3 = r3 | r8
            r3 = r3 & r7
            r7 = 2
            r8 = r5[r7]
            int[] r8 = (int[]) r8
            r4 = 0
            r8[r4] = r3
            r3 = r5
            goto L_0x1db1
        L_0x1e3e:
            r7 = r3[r5]
            int[] r7 = (int[]) r7
            r5 = r7[r4]
            if (r5 == r2) goto L_0x1e47
            return r3
        L_0x1e47:
            r3 = 0
            goto L_0x1e53
        L_0x1e49:
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x1e50
            throw r2
        L_0x1e50:
            throw r1
        L_0x1e51:
            r6 = r7
            goto L_0x1e47
        L_0x1e53:
            float r5 = android.graphics.PointF.length(r3, r3)
            r38 = 1
            r7 = -231(0xffffffffffffff19, float:NaN)
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            int r37 = 10 - r5
            int r3 = android.view.ViewConfiguration.getMaximumFlingVelocity()
            r5 = 16
            int r3 = r3 >> r5
            r8 = r3 & 12
            r3 = r3 | 12
            int r39 = r8 + r3
            int r3 = android.view.ViewConfiguration.getJumpTapTimeout()
            int r3 = r3 >> r5
            int r3 = -r3
            int r5 = com.facetec.sdk.fp.a()
            int r8 = r3 * 70
            int r8 = r8 + -15640
            int r9 = ~r3
            r11 = r9 ^ -231(0xffffffffffffff19, float:NaN)
            r12 = r9 & -231(0xffffffffffffff19, float:NaN)
            r11 = r11 | r12
            r12 = r11 ^ r5
            r11 = r11 & r5
            r11 = r11 | r12
            int r11 = ~r11
            r12 = r3 ^ 230(0xe6, float:3.22E-43)
            r13 = r3 & 230(0xe6, float:3.22E-43)
            r12 = r12 | r13
            r13 = r12 ^ r5
            r12 = r12 & r5
            r12 = r12 | r13
            int r12 = ~r12
            r13 = r11 ^ r12
            r11 = r11 & r12
            r11 = r11 | r13
            int r11 = r11 * 69
            int r11 = r11 + r8
            r8 = r9 ^ 230(0xe6, float:3.22E-43)
            r9 = r9 & 230(0xe6, float:3.22E-43)
            r8 = r8 | r9
            int r8 = ~r8
            int r9 = ~r3
            r12 = r9 ^ r5
            r9 = r9 & r5
            r9 = r9 | r12
            int r9 = ~r9
            r12 = r8 ^ r9
            r8 = r8 & r9
            r8 = r8 | r12
            r5 = r5 | 230(0xe6, float:3.22E-43)
            int r5 = ~r5
            r9 = r8 ^ r5
            r5 = r5 & r8
            r5 = r5 | r9
            int r5 = r5 * -69
            r8 = r11 & r5
            r5 = r5 | r11
            int r8 = r8 + r5
            r5 = r7 ^ r3
            r3 = r3 & r7
            r3 = r3 | r5
            int r3 = ~r3
            int r3 = r3 * 69
            int r40 = r3 + r8
            java.lang.String r41 = "\u000e￩￳￯\u0014\u0013\u0005\u0015\u0007ￏ\u000f\u0006"
            r3 = 1
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r42 = r5
            g(r37, r38, r39, r40, r41, r42)
            r4 = 0
            r5 = r5[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object[] r7 = new java.lang.Object[r3]     // Catch:{ all -> 0x0158 }
            r7[r4] = r5     // Catch:{ all -> 0x0158 }
            r3 = 438109553(0x1a1d0571, float:3.2471235E-23)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x0158 }
            if (r5 != 0) goto L_0x1f19
            int r3 = android.view.View.combineMeasuredStates(r4, r4)     // Catch:{ all -> 0x0158 }
            int r37 = 23 - r3
            int r3 = android.graphics.Color.red(r4)     // Catch:{ all -> 0x0158 }
            int r3 = r3 + 24219
            char r3 = (char) r3     // Catch:{ all -> 0x0158 }
            int r5 = android.view.ViewConfiguration.getPressedStateDuration()     // Catch:{ all -> 0x0158 }
            r8 = 16
            int r5 = r5 >> r8
            int r5 = r5 + 2019
            int r8 = $$b     // Catch:{ all -> 0x0158 }
            r8 = r8 & 3
            byte r8 = (byte) r8     // Catch:{ all -> 0x0158 }
            r9 = 1
            int r10 = r8 + -1
            byte r10 = (byte) r10     // Catch:{ all -> 0x0158 }
            byte r11 = (byte) r10     // Catch:{ all -> 0x0158 }
            java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x0158 }
            l(r8, r10, r11, r12)     // Catch:{ all -> 0x0158 }
            r4 = 0
            r8 = r12[r4]     // Catch:{ all -> 0x0158 }
            r42 = r8
            java.lang.String r42 = (java.lang.String) r42     // Catch:{ all -> 0x0158 }
            java.lang.Class[] r8 = new java.lang.Class[r9]     // Catch:{ all -> 0x0158 }
            java.lang.Class<java.lang.String> r9 = java.lang.String.class
            r8[r4] = r9     // Catch:{ all -> 0x0158 }
            r40 = -897171105(0xffffffffca86415f, float:-4399279.5)
            r41 = 0
            r38 = r3
            r39 = r5
            r43 = r8
            java.lang.Object r5 = com.facetec.sdk.jf.c(r37, r38, r39, r40, r41, r42, r43)     // Catch:{ all -> 0x0158 }
        L_0x1f19:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x0158 }
            r3 = 0
            java.lang.Object r5 = r5.invoke(r3, r7)     // Catch:{ all -> 0x0158 }
            java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x0158 }
            long r7 = r5.longValue()     // Catch:{ all -> 0x0158 }
            r3 = 395771973(0x17970045, float:9.758214E-25)
            long r11 = (long) r3
            r3 = -589(0xfffffffffffffdb3, float:NaN)
            long r13 = (long) r3
            long r13 = r13 * r11
            r3 = 591(0x24f, float:8.28E-43)
            long r4 = (long) r3
            long r4 = r4 * r7
            long r4 = r4 + r13
            r3 = 590(0x24e, float:8.27E-43)
            long r13 = (long) r3
            r32 = r11
            r3 = -1
            long r10 = (long) r3
            long r37 = r7 ^ r10
            r39 = r4
            long r3 = (long) r2
            long r41 = r3 ^ r10
            long r43 = r37 | r41
            long r43 = r43 ^ r10
            long r37 = r37 | r32
            long r37 = r37 ^ r10
            long r37 = r43 | r37
            long r43 = r41 | r32
            long r43 = r43 ^ r10
            long r37 = r37 | r43
            long r32 = r32 ^ r10
            long r43 = r32 | r7
            long r43 = r43 | r3
            long r43 = r43 ^ r10
            long r43 = r37 | r43
            long r43 = r43 * r13
            long r43 = r43 + r39
            r5 = -1180(0xfffffffffffffb64, float:NaN)
            r39 = r10
            long r9 = (long) r5
            long r9 = r9 * r37
            long r9 = r9 + r43
            long r32 = r32 | r41
            long r32 = r32 ^ r39
            long r7 = r41 | r7
            long r7 = r7 ^ r39
            long r7 = r32 | r7
            long r13 = r13 * r7
            long r13 = r13 + r9
            r5 = -693880601(0xffffffffd6a438e7, float:-9.028215E13)
            long r7 = (long) r5
            long r13 = r13 + r7
            long r7 = r13 >> r22
            int r5 = (int) r7
            r7 = -1576728054(0xffffffffa2050a0a, float:-1.8030176E-18)
            r8 = r2 | r7
            int r8 = r8 * 988
            r9 = 1944068858(0x73e022fa, float:3.5515866E31)
            int r8 = r8 + r9
            r9 = -70283318(0xfffffffffbcf8fca, float:-2.1554437E36)
            r9 = r9 | r1
            int r9 = ~r9
            r10 = 1064992(0x104020, float:1.492372E-39)
            r9 = r9 | r10
            int r9 = r9 * -1976
            int r9 = r9 + r8
            r8 = -1507509729(0xffffffffa6253a1f, float:-5.7324643E-16)
            r8 = r8 | r2
            int r8 = ~r8
            r7 = r7 | r8
            r8 = 1507509728(0x59dac5e0, float:7.6973888E15)
            r8 = r8 | r1
            int r8 = ~r8
            r7 = r7 | r8
            int r7 = r7 * 988
            int r7 = r7 + r9
            r5 = r5 & r7
            int r7 = (int) r13
            r8 = 846849509(0x3279e5e5, float:1.45459795E-8)
            r8 = r8 | r2
            int r8 = ~r8
            r9 = -2010891377(0xffffffff88243b8f, float:-4.9421966E-34)
            r9 = r9 | r8
            int r9 = r9 * -220
            r10 = -632812901(0xffffffffda480a9b, float:-1.4076664E16)
            int r9 = r9 + r10
            r10 = -2012997110(0xffffffff88041a0a, float:-3.9752914E-34)
            r8 = r8 | r10
            r10 = -341152250(0xffffffffebaa6e06, float:-4.1207392E26)
            r11 = 220(0xdc, float:3.08E-43)
            int r8 = android.support.v4.media.session.h.k(r8, r11, r9, r10)
            r7 = r7 & r8
            r5 = r5 | r7
            if (r5 == 0) goto L_0x2041
            r5 = 5
            java.lang.Object[] r7 = new java.lang.Object[r5]
            r5 = 1
            int[] r8 = new int[r5]
            r9 = 0
            r7[r9] = r8
            int[] r10 = new int[r5]
            r7[r5] = r10
            int[] r11 = new int[r5]
            r12 = 2
            r7[r12] = r11
            r11 = r2 ^ 50
            int[] r8 = (int[]) r8
            r8[r9] = r2
            int[] r10 = (int[]) r10
            r10[r9] = r11
            r9 = 0
            r7[r25] = r9
            r7[r26] = r9
            int r9 = android.os.Process.myPid()
            int r10 = ~r9
            r11 = -263505009(0xfffffffff04b3b8f, float:-2.5158984E29)
            r11 = r11 | r10
            int r11 = ~r11
            r12 = 16826416(0x100c030, float:2.3647775E-38)
            r11 = r11 | r12
            int r11 = r11 * 168
            r12 = -1735562403(0xffffffff988d6b5d, float:-3.6556055E-24)
            int r11 = r11 + r12
            r12 = -16826417(0xfffffffffeff3fcf, float:-1.6964223E38)
            r12 = r12 | r9
            int r12 = ~r12
            int r12 = r12 * 168
            int r12 = r12 + r11
            r11 = -827058998(0xffffffffceb414ca, float:-1.51063066E9)
            r10 = r10 | r11
            int r10 = ~r10
            r11 = 810232581(0x304b2b05, float:7.3912104E-10)
            r10 = r10 | r11
            r11 = -246678593(0xfffffffff14bfbbf, float:-1.0100768E30)
            r9 = r9 | r11
            int r9 = ~r9
            r9 = r9 | r10
            r10 = 168(0xa8, float:2.35E-43)
            r11 = -16
            int r9 = android.support.v4.media.session.h.z(r9, r10, r12, r11)
            r10 = r6 | r9
            r5 = 1
            int r10 = r10 << r5
            r9 = r9 ^ r6
            int r10 = r10 - r9
            int r9 = r10 << 13
            int r11 = ~r9
            r11 = r11 & r10
            int r10 = ~r10
            r9 = r9 & r10
            r9 = r9 | r11
            int r10 = r9 >>> 17
            r11 = r9 & r10
            int r11 = ~r11
            r9 = r9 | r10
            r9 = r9 & r11
            r10 = 5
            int r11 = r9 << 5
            int r12 = ~r11
            r12 = r12 & r9
            int r9 = ~r9
            r9 = r9 & r11
            r9 = r9 | r12
            r11 = 2
            r12 = r7[r11]
            int[] r12 = (int[]) r12
            r8 = 0
            r12[r8] = r9
        L_0x203f:
            r5 = 1
            goto L_0x20aa
        L_0x2041:
            r8 = 0
            r10 = 5
            r11 = 2
            java.lang.Object[] r7 = new java.lang.Object[r10]
            r5 = 1
            int[] r9 = new int[r5]
            r7[r8] = r9
            int[] r10 = new int[r5]
            r7[r5] = r10
            int[] r12 = new int[r5]
            r7[r11] = r12
            int[] r9 = (int[]) r9
            r9[r8] = r2
            int[] r10 = (int[]) r10
            r10[r8] = r2
            r9 = 0
            r7[r25] = r9
            r7[r26] = r9
            r9 = -422922284(0xffffffffe6cab7d4, float:-4.7865453E23)
            r10 = r9 | r1
            int r10 = ~r10
            r11 = -667641723(0xffffffffd8349885, float:-7.9426864E14)
            r11 = r11 | r2
            int r11 = ~r11
            r10 = r10 | r11
            int r10 = r10 * 1150
            r13 = 1081486346(0x40762c0a, float:3.846438)
            int r10 = r10 + r13
            r13 = 667641722(0x27cb677a, float:5.645601E-15)
            r13 = r13 | r1
            int r13 = ~r13
            r11 = r11 | r13
            int r11 = r11 * -575
            int r11 = r11 + r10
            r9 = r9 | r2
            int r9 = ~r9
            r10 = 422922283(0x1935482b, float:9.372055E-24)
            r10 = r10 | r1
            int r10 = ~r10
            r9 = r9 | r10
            int r9 = r9 * 575
            int r9 = r9 + r11
            int r9 = -r9
            int r9 = -r9
            r10 = r6 ^ r9
            r9 = r9 & r6
            r5 = 1
            int r9 = r9 << r5
            int r10 = r10 + r9
            int r9 = r10 << 13
            int r11 = ~r9
            r11 = r11 & r10
            int r10 = ~r10
            r9 = r9 & r10
            r9 = r9 | r11
            int r10 = r9 >>> 17
            int r11 = ~r10
            r11 = r11 & r9
            int r9 = ~r9
            r9 = r9 & r10
            r9 = r9 | r11
            r10 = 5
            int r11 = r9 << 5
            int r10 = ~r11
            r10 = r10 & r9
            int r9 = ~r9
            r9 = r9 & r11
            r9 = r9 | r10
            int[] r12 = (int[]) r12
            r8 = 0
            r12[r8] = r9
            goto L_0x203f
        L_0x20aa:
            r9 = r7[r5]
            int[] r9 = (int[]) r9
            r9 = r9[r8]
            if (r9 == r2) goto L_0x20b3
            return r7
        L_0x20b3:
            int r7 = android.view.View.combineMeasuredStates(r8, r8)
            int r7 = -r7
            int r9 = r7 * -515
            r10 = r9 | 7755(0x1e4b, float:1.0867E-41)
            int r10 = r10 << r5
            r9 = r9 ^ 7755(0x1e4b, float:1.0867E-41)
            int r10 = r10 - r9
            r9 = -16
            r9 = r9 | r2
            int r9 = ~r9
            r11 = r1 ^ r7
            r12 = r1 & r7
            r11 = r11 | r12
            int r11 = ~r11
            r9 = r9 | r11
            int r11 = ~r2
            r12 = r11 ^ 15
            r13 = r11 & 15
            r12 = r12 | r13
            int r12 = ~r12
            r13 = r9 ^ r12
            r9 = r9 & r12
            r9 = r9 | r13
            int r9 = r9 * -516
            int r9 = r9 + r10
            int r10 = ~r7
            r12 = r10 ^ -16
            r10 = r10 & -16
            r10 = r10 | r12
            r12 = r10 ^ r2
            r10 = r10 & r2
            r10 = r10 | r12
            int r10 = ~r10
            int r7 = ~r7
            r11 = r11 | r7
            r12 = r11 ^ 15
            r11 = r11 & 15
            r11 = r11 | r12
            int r11 = ~r11
            r12 = r10 ^ r11
            r10 = r10 & r11
            r10 = r10 | r12
            int r10 = r10 * 516
            int r10 = -r10
            int r10 = -r10
            r11 = r9 ^ r10
            r9 = r9 & r10
            r5 = 1
            int r9 = r9 << r5
            int r11 = r11 + r9
            r9 = r7 ^ 15
            r7 = r7 & 15
            r7 = r7 | r9
            int r7 = ~r7
            r9 = r1 ^ 15
            r10 = r1 & 15
            r9 = r9 | r10
            int r9 = ~r9
            r10 = r7 ^ r9
            r7 = r7 & r9
            r7 = r7 | r10
            int r7 = r7 * 516
            int r7 = -r7
            int r7 = -r7
            r9 = r11 & r7
            r7 = r7 | r11
            int r10 = r9 + r7
            java.lang.String r7 = ""
            int r7 = android.view.KeyEvent.keyCodeFromString(r7)
            int r7 = -r7
            int r7 = ~r7
            int r12 = 19 - r7
            float r7 = android.view.ViewConfiguration.getScrollFriction()
            r11 = 0
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            int r7 = -r7
            r9 = r7 ^ 237(0xed, float:3.32E-43)
            r7 = r7 & 237(0xed, float:3.32E-43)
            r5 = 1
            int r7 = r7 << r5
            int r13 = r9 + r7
            java.lang.String r14 = "￿\u0007￉\u0010\n\u0002\t\b￿￹\r\n￻�￿￉\r\u0013\r\u000e"
            java.lang.Object[] r7 = new java.lang.Object[r5]
            r15 = r7
            g(r10, r11, r12, r13, r14, r15)
            r8 = 0
            r7 = r7[r8]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x0158 }
            r9[r8] = r7     // Catch:{ all -> 0x0158 }
            r8 = 438109553(0x1a1d0571, float:3.2471235E-23)
            java.lang.Object r8 = com.facetec.sdk.jf.c((int) r8)     // Catch:{ all -> 0x0158 }
            if (r8 != 0) goto L_0x218c
            int r8 = android.view.ViewConfiguration.getKeyRepeatDelay()     // Catch:{ all -> 0x0158 }
            r10 = 16
            int r8 = r8 >> r10
            int r41 = r8 + 23
            int r8 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x0158 }
            byte r8 = (byte) r8     // Catch:{ all -> 0x0158 }
            int r8 = 24218 - r8
            char r8 = (char) r8     // Catch:{ all -> 0x0158 }
            r10 = 0
            int r12 = android.widget.ExpandableListView.getPackedPositionChild(r10)     // Catch:{ all -> 0x0158 }
            int r10 = 2018 - r12
            int r11 = $$b     // Catch:{ all -> 0x0158 }
            r11 = r11 & 3
            byte r11 = (byte) r11     // Catch:{ all -> 0x0158 }
            r5 = 1
            int r12 = r11 + -1
            byte r12 = (byte) r12     // Catch:{ all -> 0x0158 }
            byte r13 = (byte) r12     // Catch:{ all -> 0x0158 }
            java.lang.Object[] r14 = new java.lang.Object[r5]     // Catch:{ all -> 0x0158 }
            l(r11, r12, r13, r14)     // Catch:{ all -> 0x0158 }
            r7 = 0
            r11 = r14[r7]     // Catch:{ all -> 0x0158 }
            r46 = r11
            java.lang.String r46 = (java.lang.String) r46     // Catch:{ all -> 0x0158 }
            java.lang.Class[] r11 = new java.lang.Class[r5]     // Catch:{ all -> 0x0158 }
            java.lang.Class<java.lang.String> r12 = java.lang.String.class
            r11[r7] = r12     // Catch:{ all -> 0x0158 }
            r44 = -897171105(0xffffffffca86415f, float:-4399279.5)
            r45 = 0
            r42 = r8
            r43 = r10
            r47 = r11
            java.lang.Object r8 = com.facetec.sdk.jf.c(r41, r42, r43, r44, r45, r46, r47)     // Catch:{ all -> 0x0158 }
        L_0x218c:
            java.lang.reflect.Method r8 = (java.lang.reflect.Method) r8     // Catch:{ all -> 0x0158 }
            r10 = 0
            java.lang.Object r8 = r8.invoke(r10, r9)     // Catch:{ all -> 0x0158 }
            java.lang.Long r8 = (java.lang.Long) r8     // Catch:{ all -> 0x0158 }
            long r8 = r8.longValue()     // Catch:{ all -> 0x0158 }
            r10 = 1008952173(0x3c23636d, float:0.009972435)
            long r10 = (long) r10
            java.lang.Thread r12 = java.lang.Thread.currentThread()
            int r12 = r12.getPriority()
            r13 = 55
            long r13 = (long) r13
            long r13 = r13 * r10
            r15 = -107(0xffffffffffffff95, float:NaN)
            long r5 = (long) r15
            long r5 = r5 * r8
            long r5 = r5 + r13
            r13 = -108(0xffffffffffffff94, float:NaN)
            long r13 = (long) r13
            long r32 = r10 ^ r39
            long r34 = r32 | r8
            long r34 = r34 ^ r39
            r37 = r3
            long r3 = (long) r12
            long r41 = r3 ^ r39
            long r43 = r41 | r8
            long r43 = r43 ^ r39
            long r34 = r34 | r43
            long r13 = r13 * r34
            long r13 = r13 + r5
            r5 = 54
            long r5 = (long) r5
            long r32 = r32 | r3
            long r32 = r32 ^ r39
            long r8 = r8 ^ r39
            long r8 = r8 | r10
            long r8 = r8 ^ r39
            long r32 = r32 | r8
            long r10 = r41 | r10
            long r10 = r10 ^ r39
            long r10 = r32 | r10
            long r10 = r10 * r5
            long r10 = r10 + r13
            long r3 = r3 | r8
            long r5 = r5 * r3
            long r5 = r5 + r10
            r3 = -1307060801(0xffffffffb217d5bf, float:-8.837957E-9)
            long r3 = (long) r3
            long r5 = r5 + r3
            long r3 = r5 >> r22
            int r4 = (int) r3
            r3 = 2069710484(0x7b5d4694, float:1.1489291E36)
            r3 = r3 | r1
            int r3 = ~r3
            r8 = 788030400(0x2ef863c0, float:1.12954535E-10)
            r3 = r3 | r8
            int r3 = r3 * -983
            r9 = -1758547170(0xffffffff972eb31e, float:-5.644851E-25)
            int r3 = r3 + r9
            r8 = r8 | r1
            int r8 = ~r8
            r9 = 1359283220(0x51050414, float:3.5706192E10)
            r8 = r8 | r9
            int r8 = r8 * 983
            int r8 = r8 + r3
            r3 = r4 & r8
            int r4 = (int) r5
            long r5 = android.os.Process.getElapsedCpuTime()
            int r6 = (int) r5
            r5 = 1886051014(0x706adac6, float:2.907359E29)
            r8 = r5 | r6
            int r8 = ~r8
            r9 = 971689871(0x39eacf8f, float:4.47866E-4)
            r8 = r8 | r9
            int r8 = r8 * 56
            r10 = 318332221(0x12f95d3d, float:1.5737094E-27)
            int r8 = r8 + r10
            int r6 = ~r6
            r6 = r6 | r9
            int r6 = ~r6
            r5 = r5 | r6
            int r5 = r5 * 56
            int r5 = r5 + r8
            r4 = r4 & r5
            r5 = r3 ^ r4
            r3 = r3 & r4
            r3 = r3 | r5
            if (r3 == 0) goto L_0x22e3
            r3 = 5
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r3 = 1
            int[] r5 = new int[r3]
            r6 = 0
            r4[r6] = r5
            int[] r7 = new int[r3]
            r4[r3] = r7
            int[] r8 = new int[r3]
            r9 = 2
            r4[r9] = r8
            r8 = r2 & -61
            r9 = r1 & 60
            r8 = r8 | r9
            int[] r5 = (int[]) r5
            r5[r6] = r2
            int[] r7 = (int[]) r7
            r7[r6] = r8
            r6 = 0
            r4[r25] = r6
            r4[r26] = r6
            long r6 = android.os.SystemClock.uptimeMillis()
            int r7 = (int) r6
            int r6 = ~r7
            r8 = -720338608(0xffffffffd5108150, float:-9.9303167E12)
            r6 = r6 | r8
            int r6 = ~r6
            r9 = 370225398(0x161130f6, float:1.1728456E-25)
            r6 = r6 | r9
            int r6 = r6 * -235
            r10 = 778690030(0x2e69ddee, float:5.317518E-11)
            int r6 = r6 + r10
            r8 = r8 | r7
            int r8 = ~r8
            r8 = r8 | r9
            int r8 = r8 * -470
            int r8 = r8 + r6
            r6 = -686706186(0xffffffffd711b1f6, float:-1.60193522E14)
            r6 = r6 | r7
            int r6 = ~r6
            r7 = 336592976(0x14100050, float:7.270204E-27)
            r6 = r6 | r7
            int r6 = r6 * 235
            int r6 = r6 + r8
            int r7 = com.facetec.sdk.gd.AnonymousClass17.b()
            int r8 = r6 * -747
            r9 = 6000(0x1770, float:8.408E-42)
            r10 = r9 & r8
            r8 = r8 | r9
            int r10 = r10 + r8
            r8 = -17
            r9 = r8 ^ r6
            r11 = r8 & r6
            r8 = r9 | r11
            int r8 = ~r8
            int r9 = ~r7
            r11 = 16
            r12 = r9 ^ 16
            r9 = r9 & r11
            r9 = r9 | r12
            int r9 = ~r9
            r11 = r8 ^ r9
            r8 = r8 & r9
            r8 = r8 | r11
            int r8 = r8 * -374
            r9 = r10 & r8
            r8 = r8 | r10
            int r9 = r9 + r8
            int r6 = ~r6
            r8 = 16
            r10 = r6 ^ 16
            r11 = r6 & 16
            r10 = r10 | r11
            int r10 = ~r10
            int r10 = r10 * 748
            int r10 = r10 + r9
            r9 = -17
            r6 = r6 | r9
            int r6 = ~r6
            int r7 = ~r7
            r9 = r7 ^ 16
            r7 = r7 & r8
            r7 = r7 | r9
            int r7 = ~r7
            r8 = r6 ^ r7
            r6 = r6 & r7
            r6 = r6 | r8
            int r6 = r6 * 374
            int r6 = ~r6
            int r10 = r10 - r6
            r3 = 1
            int r10 = r10 - r3
            int r6 = -r10
            int r6 = -r6
            r7 = r64
            r8 = r7 ^ r6
            r6 = r6 & r7
            int r6 = r6 << r3
            int r8 = r8 + r6
            int r6 = r8 << 13
            r9 = r8 & r6
            int r9 = ~r9
            r6 = r6 | r8
            r6 = r6 & r9
            int r8 = r6 >>> 17
            int r9 = ~r8
            r9 = r9 & r6
            int r6 = ~r6
            r6 = r6 & r8
            r6 = r6 | r9
            r8 = 5
            int r9 = r6 << 5
            r10 = r6 & r9
            int r10 = ~r10
            r6 = r6 | r9
            r6 = r6 & r10
            r9 = 2
            r10 = r4[r9]
            int[] r10 = (int[]) r10
            r5 = 0
            r10[r5] = r6
        L_0x22e1:
            r3 = 1
            goto L_0x2353
        L_0x22e3:
            r7 = r64
            r5 = 0
            r8 = 5
            r9 = 2
            java.lang.Object[] r4 = new java.lang.Object[r8]
            r3 = 1
            int[] r6 = new int[r3]
            r4[r5] = r6
            int[] r8 = new int[r3]
            r4[r3] = r8
            int[] r10 = new int[r3]
            r4[r9] = r10
            int[] r6 = (int[]) r6
            r6[r5] = r2
            int[] r8 = (int[]) r8
            r8[r5] = r2
            r6 = 0
            r4[r25] = r6
            r4[r26] = r6
            java.lang.Runtime r6 = java.lang.Runtime.getRuntime()
            long r8 = r6.freeMemory()
            int r6 = (int) r8
            int r8 = ~r6
            r9 = 833958759(0x31b53367, float:5.273637E-9)
            r10 = r8 | r9
            int r10 = ~r10
            r11 = 256605246(0xf4b7c3e, float:1.0032601E-29)
            r10 = r10 | r11
            int r10 = r10 * -1042
            r11 = 937094452(0x37daed34, float:2.6098081E-5)
            int r10 = r10 + r11
            r9 = r9 | r6
            int r9 = r9 * 521
            int r9 = r9 + r10
            r10 = -256605247(0xfffffffff0b483c1, float:-4.4693266E29)
            r6 = r6 | r10
            int r6 = ~r6
            r10 = 16855078(0x1013026, float:2.3728103E-38)
            r6 = r6 | r10
            r10 = 1073708927(0x3fff7f7f, float:1.9960784)
            r8 = r8 | r10
            int r8 = ~r8
            r6 = r6 | r8
            int r6 = r6 * 521
            int r6 = r6 + r9
            r8 = r7 & r6
            r6 = r6 | r7
            int r8 = r8 + r6
            int r6 = r8 << 13
            r9 = r8 & r6
            int r9 = ~r9
            r6 = r6 | r8
            r6 = r6 & r9
            int r8 = r6 >>> 17
            int r9 = ~r8
            r9 = r9 & r6
            int r6 = ~r6
            r6 = r6 & r8
            r6 = r6 | r9
            r8 = 5
            int r9 = r6 << 5
            r6 = r6 ^ r9
            r8 = 2
            r9 = r4[r8]
            int[] r9 = (int[]) r9
            r5 = 0
            r9[r5] = r6
            goto L_0x22e1
        L_0x2353:
            r6 = r4[r3]
            int[] r6 = (int[]) r6
            r6 = r6[r5]
            if (r6 == r2) goto L_0x235c
            return r4
        L_0x235c:
            r4 = 18
            int[] r4 = new int[r4]
            r4 = {-747064937, 146392356, 1786295373, 1607672168, -208921136, -34049254, 2139231208, -1898920091, -292456972, -1889915229, 858108463, 627348665, 177101105, 1656375773, -999616230, 1581927460, -294138277, 287103678} // fill-array
            int r6 = android.view.ViewConfiguration.getTouchSlop()
            r8 = 8
            int r6 = r6 >> r8
            int r6 = -r6
            r8 = r6 ^ 36
            r6 = r6 & 36
            r3 = 1
            int r6 = r6 << r3
            int r8 = r8 + r6
            java.lang.Object[] r6 = new java.lang.Object[r3]
            k(r4, r8, r6)
            r4 = 0
            r5 = r6[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch:{ all -> 0x0158 }
            r6[r4] = r5     // Catch:{ all -> 0x0158 }
            r5 = 649460466(0x26b5faf2, float:1.2627417E-15)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0158 }
            if (r5 != 0) goto L_0x23c2
            java.lang.String r5 = ""
            int r5 = android.view.MotionEvent.axisFromString(r5)     // Catch:{ all -> 0x0158 }
            int r8 = 22 - r5
            float r5 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x0158 }
            r9 = 0
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            int r5 = 24220 - r5
            char r9 = (char) r5     // Catch:{ all -> 0x0158 }
            long r10 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0158 }
            r12 = 0
            int r5 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            int r10 = 2020 - r5
            r4 = 0
            byte r5 = (byte) r4     // Catch:{ all -> 0x0158 }
            byte r11 = (byte) r5     // Catch:{ all -> 0x0158 }
            byte r12 = (byte) r11     // Catch:{ all -> 0x0158 }
            r3 = 1
            java.lang.Object[] r13 = new java.lang.Object[r3]     // Catch:{ all -> 0x0158 }
            l(r5, r11, r12, r13)     // Catch:{ all -> 0x0158 }
            r5 = r13[r4]     // Catch:{ all -> 0x0158 }
            r13 = r5
            java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x0158 }
            java.lang.Class[] r14 = new java.lang.Class[r3]     // Catch:{ all -> 0x0158 }
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r14[r4] = r5     // Catch:{ all -> 0x0158 }
            r11 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
            r12 = 0
            java.lang.Object r5 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0158 }
        L_0x23c2:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x0158 }
            r8 = 0
            java.lang.Object r5 = r5.invoke(r8, r6)     // Catch:{ all -> 0x0158 }
            java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x0158 }
            long r5 = r5.longValue()     // Catch:{ all -> 0x0158 }
            r8 = 655563516(0x27131afc, float:2.0414976E-15)
            long r8 = (long) r8
            r10 = -391(0xfffffffffffffe79, float:NaN)
            long r10 = (long) r10
            long r10 = r10 * r8
            r12 = -195(0xffffffffffffff3d, float:NaN)
            long r12 = (long) r12
            long r12 = r12 * r5
            long r12 = r12 + r10
            r10 = -196(0xffffffffffffff3c, float:NaN)
            long r10 = (long) r10
            long r14 = r5 ^ r39
            long r16 = r14 | r8
            long r16 = r16 ^ r39
            long r20 = r5 | r37
            long r20 = r20 ^ r39
            long r16 = r16 | r20
            long r10 = r10 * r16
            long r10 = r10 + r12
            r12 = 392(0x188, float:5.5E-43)
            long r12 = (long) r12
            long r5 = r5 | r8
            long r12 = r12 * r5
            long r12 = r12 + r10
            r5 = 196(0xc4, float:2.75E-43)
            long r5 = (long) r5
            long r8 = r8 ^ r39
            long r8 = r8 | r14
            long r8 = r8 ^ r39
            long r8 = r8 | r20
            long r5 = r5 * r8
            long r5 = r5 + r12
            r8 = -1522064496(0xffffffffa5472390, float:-1.7272548E-16)
            long r8 = (long) r8
            long r5 = r5 + r8
            long r8 = r5 >> r22
            int r9 = (int) r8
            r8 = 679891931(0x288653db, float:1.4913355E-14)
            r10 = r8 | r2
            int r10 = r10 * -50
            r11 = 1860066306(0x6ede5c02, float:3.4408451E28)
            int r10 = r10 + r11
            r11 = -671351244(0xffffffffd7fbfe34, float:-5.54138425E14)
            r11 = r11 | r2
            int r11 = ~r11
            r12 = -757334480(0xffffffffd2dbfe30, float:-4.72431198E11)
            r12 = r12 | r1
            r13 = -85983237(0xfffffffffadffffb, float:-5.8153705E35)
            r13 = r13 | r1
            int r13 = ~r13
            r11 = r11 | r13
            int r11 = r11 * 50
            int r11 = r11 + r10
            int r10 = ~r12
            r12 = 85983236(0x5200004, float:7.523167E-36)
            r10 = r10 | r12
            r8 = r8 | r1
            int r8 = ~r8
            r8 = r8 | r10
            int r8 = r8 * 50
            int r8 = r8 + r11
            r8 = r8 & r9
            int r6 = (int) r5
            r5 = 471764058(0x1c1e8c5a, float:5.2459215E-22)
            r9 = r5 | r2
            int r9 = ~r9
            r10 = 630539541(0x25954515, float:2.5894192E-16)
            r9 = r9 | r10
            int r9 = r9 * 262
            r10 = -833064039(0xffffffffce587399, float:-9.0786362E8)
            int r9 = r9 + r10
            r5 = r5 | r1
            int r5 = ~r5
            r10 = 630539541(0x25954515, float:2.5894192E-16)
            r5 = r5 | r10
            int r5 = r5 * 262
            int r5 = r5 + r9
            r5 = r5 & r6
            r6 = r8 ^ r5
            r5 = r5 & r8
            r5 = r5 | r6
            if (r5 == 0) goto L_0x24b6
            r5 = 5
            java.lang.Object[] r6 = new java.lang.Object[r5]
            r3 = 1
            int[] r5 = new int[r3]
            r4 = 0
            r6[r4] = r5
            int[] r8 = new int[r3]
            r6[r3] = r8
            int[] r9 = new int[r3]
            r10 = 2
            r6[r10] = r9
            r9 = r2 & -81
            r10 = r1 & 80
            r9 = r9 | r10
            int[] r5 = (int[]) r5
            r5[r4] = r2
            int[] r8 = (int[]) r8
            r8[r4] = r9
            r5 = 0
            r6[r25] = r5
            r6[r26] = r5
            int r5 = java.lang.Thread.activeCount()
            r8 = -583609425(0xffffffffdd36d3af, float:-8.2337911E17)
            r8 = r8 | r5
            int r8 = r8 * -381
            r9 = 2013020410(0x77fc40fa, float:1.02326304E34)
            int r8 = r8 + r9
            int r5 = ~r5
            r9 = 490128175(0x1d36c32f, float:2.4188407E-21)
            r5 = r5 | r9
            int r5 = ~r5
            r9 = -1056911194(0xffffffffc100d0a6, float:-8.05094)
            r5 = r5 | r9
            int r5 = r5 * 381
            int r5 = r5 + r8
            r8 = -983108832(0xffffffffc566f320, float:-3695.1953)
            int r5 = r5 + r8
            int r5 = r5 + r7
            int r8 = r5 << 13
            r9 = r5 & r8
            int r9 = ~r9
            r5 = r5 | r8
            r5 = r5 & r9
            int r8 = r5 >>> 17
            r9 = r5 & r8
            int r9 = ~r9
            r5 = r5 | r8
            r5 = r5 & r9
            r8 = 5
            int r9 = r5 << 5
            r5 = r5 ^ r9
            r9 = 2
            r10 = r6[r9]
            int[] r10 = (int[]) r10
            r4 = 0
            r10[r4] = r5
        L_0x24b4:
            r3 = 1
            goto L_0x2515
        L_0x24b6:
            r4 = 0
            r8 = 5
            r9 = 2
            java.lang.Object[] r6 = new java.lang.Object[r8]
            r3 = 1
            int[] r5 = new int[r3]
            r6[r4] = r5
            int[] r8 = new int[r3]
            r6[r3] = r8
            int[] r10 = new int[r3]
            r6[r9] = r10
            int[] r5 = (int[]) r5
            r5[r4] = r2
            int[] r8 = (int[]) r8
            r8[r4] = r2
            r5 = 0
            r6[r25] = r5
            r6[r26] = r5
            r5 = -51981620(0xfffffffffce6d2cc, float:-9.58803E36)
            r5 = r5 | r2
            int r5 = ~r5
            r8 = 16842802(0x1010032, float:2.3693698E-38)
            r5 = r5 | r8
            r8 = 1073721203(0x3fffaf73, float:1.9975418)
            r8 = r8 | r1
            int r8 = ~r8
            r5 = r5 | r8
            int r5 = r5 * -470
            r9 = 416746353(0x18d70b71, float:5.558775E-24)
            int r5 = r5 + r9
            r9 = -35138818(0xfffffffffde7d2fe, float:-3.85184E37)
            r9 = r9 | r2
            int r9 = ~r9
            r8 = r8 | r9
            int r8 = r8 * 470
            int r8 = r8 + r5
            r5 = r7 | r8
            r3 = 1
            int r5 = r5 << r3
            r8 = r8 ^ r7
            int r5 = r5 - r8
            int r8 = r5 << 13
            int r9 = ~r8
            r9 = r9 & r5
            int r5 = ~r5
            r5 = r5 & r8
            r5 = r5 | r9
            int r8 = r5 >>> 17
            int r9 = ~r8
            r9 = r9 & r5
            int r5 = ~r5
            r5 = r5 & r8
            r5 = r5 | r9
            r8 = 5
            int r9 = r5 << 5
            int r8 = ~r9
            r8 = r8 & r5
            int r5 = ~r5
            r5 = r5 & r9
            r5 = r5 | r8
            int[] r10 = (int[]) r10
            r4 = 0
            r10[r4] = r5
            goto L_0x24b4
        L_0x2515:
            r5 = r6[r3]
            int[] r5 = (int[]) r5
            r5 = r5[r4]
            if (r5 == r2) goto L_0x251e
            return r6
        L_0x251e:
            long r5 = android.os.SystemClock.currentThreadTimeMillis()
            r8 = -1
            r11 = 1
            int r10 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            r5 = r10 | 15
            r3 = 1
            int r5 = r5 << r3
            r6 = r10 ^ 15
            int r10 = r5 - r6
            long r5 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()
            r8 = 0
            int r12 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            int r5 = -r12
            r6 = r5 & 43
            r5 = r5 | 43
            int r12 = r6 + r5
            java.lang.String r5 = ""
            int r5 = android.view.MotionEvent.axisFromString(r5)
            int r13 = r5 + 229
            java.lang.String r14 = "\u0005￐\u000f\u0011\u0005￑\u0003\u0016\u0003\u0006￑\u0003\u0016\u0003\u0006￑\u000f\u0018￑\u0007\u0005\u0003\u0012\u0015￐\u000e\u0003\u0017\u0006￐\u0006\u000b\u0011\u0014\u0006\u0010\u0003￐\u0007\u0010\u0011\u000e"
            r3 = 1
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r15 = r5
            g(r10, r11, r12, r13, r14, r15)
            r4 = 0
            r5 = r5[r4]
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch:{ all -> 0x0158 }
            r6[r4] = r5     // Catch:{ all -> 0x0158 }
            r5 = 649460466(0x26b5faf2, float:1.2627417E-15)
            java.lang.Object r5 = com.facetec.sdk.jf.c((int) r5)     // Catch:{ all -> 0x0158 }
            if (r5 != 0) goto L_0x2598
            int r5 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x0158 }
            r8 = 16
            int r5 = r5 >> r8
            int r9 = 23 - r5
            int r5 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x0158 }
            int r5 = r5 >> r8
            int r5 = 24219 - r5
            char r10 = (char) r5     // Catch:{ all -> 0x0158 }
            int r5 = android.view.ViewConfiguration.getScrollBarSize()     // Catch:{ all -> 0x0158 }
            r8 = 8
            int r5 = r5 >> r8
            int r11 = 2019 - r5
            r4 = 0
            byte r5 = (byte) r4     // Catch:{ all -> 0x0158 }
            byte r8 = (byte) r5     // Catch:{ all -> 0x0158 }
            byte r12 = (byte) r8     // Catch:{ all -> 0x0158 }
            r3 = 1
            java.lang.Object[] r13 = new java.lang.Object[r3]     // Catch:{ all -> 0x0158 }
            l(r5, r8, r12, r13)     // Catch:{ all -> 0x0158 }
            r5 = r13[r4]     // Catch:{ all -> 0x0158 }
            r14 = r5
            java.lang.String r14 = (java.lang.String) r14     // Catch:{ all -> 0x0158 }
            java.lang.Class[] r15 = new java.lang.Class[r3]     // Catch:{ all -> 0x0158 }
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r15[r4] = r5     // Catch:{ all -> 0x0158 }
            r12 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
            r13 = 0
            java.lang.Object r5 = com.facetec.sdk.jf.c(r9, r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0158 }
        L_0x2598:
            java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x0158 }
            r8 = 0
            java.lang.Object r5 = r5.invoke(r8, r6)     // Catch:{ all -> 0x0158 }
            java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x0158 }
            long r5 = r5.longValue()     // Catch:{ all -> 0x0158 }
            r8 = 516927061(0x1ecfae55, float:2.198908E-20)
            long r8 = (long) r8
            int r10 = java.lang.Thread.activeCount()
            r11 = 595(0x253, float:8.34E-43)
            long r11 = (long) r11
            long r11 = r11 * r8
            r13 = -1187(0xfffffffffffffb5d, float:NaN)
            long r13 = (long) r13
            long r13 = r13 * r5
            long r13 = r13 + r11
            r11 = -1188(0xfffffffffffffb5c, float:NaN)
            long r11 = (long) r11
            long r15 = r8 ^ r39
            long r15 = r15 | r5
            long r15 = r15 ^ r39
            long r3 = (long) r10
            long r17 = r3 ^ r39
            long r19 = r17 | r5
            long r19 = r19 ^ r39
            long r19 = r15 | r19
            long r11 = r11 * r19
            long r11 = r11 + r13
            r10 = 594(0x252, float:8.32E-43)
            long r13 = (long) r10
            long r5 = r5 ^ r39
            long r3 = r3 | r5
            long r3 = r3 ^ r39
            long r3 = r3 | r15
            long r15 = r17 | r8
            long r15 = r15 ^ r39
            long r3 = r3 | r15
            long r3 = r3 * r13
            long r3 = r3 + r11
            long r10 = r5 | r17
            long r10 = r10 ^ r39
            long r5 = r5 | r8
            long r5 = r5 ^ r39
            long r5 = r5 | r10
            long r5 = r5 | r15
            long r13 = r13 * r5
            long r13 = r13 + r3
            r3 = -1383428041(0xffffffffad8a9037, float:-1.5752828E-11)
            long r3 = (long) r3
            long r13 = r13 + r3
            long r3 = r13 >> r22
            int r4 = (int) r3
            r3 = -1749547356(0xffffffff97b806a4, float:-1.1892398E-24)
            r5 = r3 | r2
            int r5 = ~r5
            r6 = 1749178443(0x6842584b, float:3.6710713E24)
            r5 = r5 | r6
            int r5 = r5 * 336
            r6 = 501358106(0x1de21e1a, float:5.9852826E-21)
            int r5 = r5 + r6
            r6 = -312320945(0xffffffffed625c4f, float:-4.3784504E27)
            r8 = r6 | r2
            int r8 = ~r8
            r9 = 311952032(0x129802a0, float:9.593196E-28)
            r8 = r8 | r9
            int r8 = r8 * -168
            int r8 = r8 + r5
            r5 = r1 | r6
            int r5 = ~r5
            r3 = r3 | r5
            int r3 = r3 * 168
            int r3 = r3 + r8
            r3 = r3 & r4
            int r4 = (int) r13
            long r5 = android.os.Process.getElapsedCpuTime()
            int r6 = (int) r5
            int r5 = ~r6
            r6 = -1682181687(0xffffffff9bbbf1c9, float:-3.1092805E-22)
            r6 = r6 | r5
            r8 = -541327905(0xffffffffdfbbfddf, float:-2.7092457E19)
            r8 = r8 | r5
            int r8 = ~r8
            r9 = -1175559200(0xffffffffb9ee63e0, float:-4.546931E-4)
            r9 = r9 | r5
            r10 = -34705418(0xfffffffffdee6ff6, float:-3.96172E37)
            r5 = r5 | r10
            int r5 = ~r5
            r5 = r5 | r8
            int r5 = r5 * -184
            r8 = 1019428157(0x3cc33d3d, float:0.023832912)
            int r5 = r5 + r8
            r8 = 1140853782(0x44000c16, float:512.18884)
            int r6 = ~r6
            r6 = r6 | r8
            int r8 = ~r9
            r6 = r6 | r8
            r8 = -1920352952(0xffffffff8d89bd48, float:-8.488845E-31)
            r9 = 184(0xb8, float:2.58E-43)
            int r5 = android.support.v4.media.session.h.k(r6, r9, r5, r8)
            r4 = r4 & r5
            r5 = r3 ^ r4
            r3 = r3 & r4
            r3 = r3 | r5
            if (r3 == 0) goto L_0x26f9
            r3 = 5
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r3 = 1
            int[] r4 = new int[r3]
            r6 = 0
            r5[r6] = r4
            int[] r8 = new int[r3]
            r5[r3] = r8
            int[] r9 = new int[r3]
            r3 = 2
            r5[r3] = r9
            r3 = r2 & -91
            r1 = r1 & 90
            r1 = r1 | r3
            int[] r4 = (int[]) r4
            r4[r6] = r2
            int[] r8 = (int[]) r8
            r8[r6] = r1
            r1 = 0
            r5[r25] = r1
            r5[r26] = r1
            int r1 = android.os.Process.myPid()
            int r2 = ~r1
            r3 = -985340360(0xffffffffc544e638, float:-3150.3887)
            r3 = r3 | r2
            int r3 = ~r3
            r6 = 951715841(0x38ba0801, float:8.870662E-5)
            r3 = r3 | r6
            r6 = 105223646(0x64595de, float:3.7161687E-35)
            r2 = r2 | r6
            int r2 = ~r2
            r2 = r2 | r3
            int r2 = r2 * -397
            r3 = -1564486035(0xffffffffa2bfd66d, float:-5.1997686E-18)
            int r2 = r2 + r3
            r3 = 1023314969(0x3cfe8c19, float:0.031072663)
            r1 = r1 | r3
            int r1 = r1 * 397
            int r1 = r1 + r2
            r2 = 16
            r3 = r1 & 16
            r1 = r1 | r2
            int r3 = r3 + r1
            int r1 = com.facetec.sdk.au.AnonymousClass4.d()
            int r2 = r3 * -433
            int r6 = r7 * -216
            r8 = r2 & r6
            r2 = r2 | r6
            int r8 = r8 + r2
            int r2 = ~r3
            int r6 = ~r1
            r9 = r2 | r6
            int r9 = ~r9
            int r11 = ~r7
            r12 = r11 | r1
            int r12 = ~r12
            r9 = r9 | r12
            int r9 = r9 * 217
            r12 = r8 ^ r9
            r8 = r8 & r9
            r9 = 1
            int r8 = r8 << r9
            int r12 = r12 + r8
            int r7 = ~r7
            r2 = r2 | r7
            int r2 = ~r2
            int r7 = ~r3
            r8 = r7 ^ r1
            r1 = r1 & r7
            r1 = r1 | r8
            int r1 = ~r1
            r7 = r2 ^ r1
            r1 = r1 & r2
            r1 = r1 | r7
            int r1 = r1 * 217
            int r1 = -r1
            int r1 = -r1
            r2 = r12 ^ r1
            r1 = r1 & r12
            r7 = 1
            int r1 = r1 << r7
            int r2 = r2 + r1
            r1 = r11 ^ r6
            r6 = r6 & r11
            r1 = r1 | r6
            int r1 = ~r1
            r6 = r3 ^ r1
            r1 = r1 & r3
            r1 = r1 | r6
            int r1 = r1 * 217
            r3 = r2 | r1
            r6 = 1
            int r3 = r3 << r6
            r1 = r1 ^ r2
            int r3 = r3 - r1
            int r1 = r3 << 13
            r1 = r1 ^ r3
            int r2 = r1 >>> 17
            int r3 = ~r2
            r3 = r3 & r1
            int r1 = ~r1
            r1 = r1 & r2
            r1 = r1 | r3
            r3 = 5
            int r2 = r1 << 5
            int r3 = ~r2
            r3 = r3 & r1
            int r1 = ~r1
            r1 = r1 & r2
            r1 = r1 | r3
            r6 = 2
            r2 = r5[r6]
            int[] r2 = (int[]) r2
            r4 = 0
            r2[r4] = r1
            return r5
        L_0x26f9:
            r3 = 5
            r4 = 0
            r6 = 2
            java.lang.Object[] r5 = new java.lang.Object[r3]
            r3 = 1
            int[] r8 = new int[r3]
            r5[r4] = r8
            int[] r9 = new int[r3]
            r5[r3] = r9
            int[] r3 = new int[r3]
            r5[r6] = r3
            int[] r8 = (int[]) r8
            r8[r4] = r2
            int[] r9 = (int[]) r9
            r9[r4] = r2
            r6 = 0
            r5[r25] = r6
            r5[r26] = r6
            r6 = -515414974(0xffffffffe1476442, float:-2.298829E20)
            r6 = r6 | r1
            int r6 = ~r6
            r8 = 34083752(0x20813a8, float:9.997343E-38)
            r6 = r6 | r8
            r8 = 1056480253(0x3ef89bfd, float:0.4855651)
            r2 = r2 | r8
            int r2 = ~r2
            r6 = r6 | r2
            int r6 = r6 * -252
            r8 = 1089734917(0x40f40905, float:7.626101)
            int r6 = r6 + r8
            r8 = -481331222(0xffffffffe34f77ea, float:-3.8271167E21)
            r1 = r1 | r8
            int r1 = ~r1
            r1 = r1 | r2
            int r1 = r1 * 252
            int r1 = r1 + r6
            int r1 = -r1
            int r1 = -r1
            r2 = r7 & r1
            r1 = r1 | r7
            int r2 = r2 + r1
            int r1 = r2 << 13
            r1 = r1 ^ r2
            int r2 = r1 >>> 17
            int r6 = ~r2
            r6 = r6 & r1
            int r1 = ~r1
            r1 = r1 & r2
            r1 = r1 | r6
            r2 = 5
            int r2 = r1 << 5
            r1 = r1 ^ r2
            int[] r3 = (int[]) r3
            r2 = 0
            r3[r2] = r1
            return r5
        L_0x2750:
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x2757
            throw r2
        L_0x2757:
            throw r1
        L_0x2758:
            r0 = move-exception
            r1 = r0
            java.lang.Throwable r2 = r1.getCause()
            if (r2 == 0) goto L_0x2761
            throw r2
        L_0x2761:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fs.d(android.content.Context, int, int, int):java.lang.Object[]");
    }
}
