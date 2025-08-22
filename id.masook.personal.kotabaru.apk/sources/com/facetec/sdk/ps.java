package com.facetec.sdk;

import android.content.Context;
import android.graphics.PointF;
import android.os.Process;
import android.support.v4.media.session.h;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facebook.stetho.server.http.HttpHeaders;
import com.facetec.sdk.bu;
import com.facetec.sdk.od;
import com.facetec.sdk.oo;
import java.io.EOFException;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;

public final class ps implements pg {

    /* renamed from: h  reason: collision with root package name */
    public static int f12537h;
    public static int j;

    /* renamed from: a  reason: collision with root package name */
    final qy f12538a;

    /* renamed from: b  reason: collision with root package name */
    final pi f12539b;

    /* renamed from: c  reason: collision with root package name */
    int f12540c = 0;

    /* renamed from: d  reason: collision with root package name */
    final ra f12541d;

    /* renamed from: e  reason: collision with root package name */
    final of f12542e;

    /* renamed from: i  reason: collision with root package name */
    private long f12543i = 262144;

    /* renamed from: com.facetec.sdk.ps$3  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass3 {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10 = 0;
        private static int $11 = 1;

        /* renamed from: a  reason: collision with root package name */
        private static char[] f12544a = {25480, 25398, 25391, 25384, 25421, 25425, 25398, 25391, 25390, 25389, 25384, 25377, 25384, 25392, 25387, 25377, 25383, 25417, 25424, 25397, 25589, 25515, 25472, 25480, 25480, 25514, 25515, 25472, 25480, 25480, 25514, 25515, 25483, 25484, 25519, 25512, 25478, 25482, 25489, 25521, 25509, 25477, 25483, 25481, 25490, 25486, 25476, 25515, 25520, 25484, 25486, 25483, 25475, 25472, 25480, 25480, 25518, 25462, 25462, 25447, 25447, 25466, 25460, 25466, 25462, 25454, 25458, 25462, 25466, 25464, 25440, 25475, 25493, 25466, 25499, 25497, 25465, 25457, 25460, 25465, 25466, 25457, 25488, 25489, 25458, 25460, 25464, 25463, 25457, 25459, 25558, 25524, 25520, 25480, 25480, 25472, 25481, 25589, 25551, 25510, 25511, 25564, 25500, 25441, 25440, 25442, 25440, 25450, 25455, 25448, 25472, 25472, 25444, 25448, 25453, 25476, 25478, 25560, 25489, 25483, 25480, 25489, 25575, 25552, 25530, 25523, 25479, 25489, 25562, 25491, 25485, 25482, 25479, 25559, 25486, 25486, 25481, 25552, 25478, 25504, 25512, 25491, 25509, 25507, 25480, 25481, 25473, 25480, 25486, 25504, 25506, 25506, 25514, 25491, 25490, 25483, 25478, 25486, 25489, 25522, 25560, 25521, 25479, 25480, 25559, 25476, 25478, 25476, 25517, 25516, 25483, 25484, 25519, 25512, 25481, 25485, 25481, 25483, 25482, 25515, 25517, 25482, 25472, 25554, 25482, 25517, 25515, 25476, 25486, 25490, 25481, 25483, 25477, 25509, 25519, 25484, 25483, 25516, 25517, 25476, 25478, 25476, 25477, 25599, 25445, 25325, 25317, 25312, 25318, 25316, 25325, 25327, 25318, 25324, 25324, 25316, 25320, 25450, 25323, 25318, 25312, 25319, 25319, 25367, 25315, 25326, 25318, 25322, 25321, 25375, 25370, 25312, 25318, 25327, 25321, 25360, 25397, 25358, 25323, 25323, 25316, 25314, 25351, 25359, 25324, 25316, 25351, 25349, 25318, 25320, 25324, 25323, 25317, 25319, 25443, 25502, 25442, 25493, 25526, 25498, 25451, 25502, 25445, 25492, 25526, 25445, 25498, 25496, 25444};

        /* renamed from: e  reason: collision with root package name */
        private static int[] f12545e = {-2051781677, 846921877, 1935583361, 1932868761, 949844139, -1150997585, -980982582, 1816652454, 169800306, 1092356317, -661653994, -432032082, 617566246, -2134234557, -479013708, 273881753, 1935955739, 1609308214};

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static java.lang.String $$e(short r6, byte r7, int r8) {
            /*
                int r8 = r8 * 4
                int r8 = r8 + 4
                int r6 = r6 * 2
                int r0 = r6 + 1
                byte[] r1 = $$c
                int r7 = 119 - r7
                byte[] r0 = new byte[r0]
                r2 = 0
                if (r1 != 0) goto L_0x0015
                r3 = r1
                r4 = 0
                r1 = r8
                goto L_0x002d
            L_0x0015:
                r3 = 0
                r5 = r8
                r8 = r7
                r7 = r5
            L_0x0019:
                byte r4 = (byte) r8
                r0[r3] = r4
                if (r3 != r6) goto L_0x0024
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                return r6
            L_0x0024:
                int r3 = r3 + 1
                byte r4 = r1[r7]
                r5 = r1
                r1 = r7
                r7 = r4
                r4 = r3
                r3 = r5
            L_0x002d:
                int r8 = r8 + r7
                int r7 = r1 + 1
                r1 = r3
                r3 = r4
                goto L_0x0019
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ps.AnonymousClass3.$$e(short, byte, int):java.lang.String");
        }

        static {
            init$1();
            init$0();
        }

        /* JADX INFO: finally extract failed */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v3, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v14, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v0, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v1, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v1, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v6, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v10, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v11, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v2, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v2, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v39, resolved type: java.lang.Object[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v59, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v61, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v106, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v189, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v190, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v125, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v54, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v231, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v143, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v58, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v159, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v67, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v163, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v164, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v165, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v287, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v65, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v288, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v183, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v76, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v91, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v131, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v205, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v96, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v207, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v208, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v210, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v114, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v115, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v211, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v143, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v117, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v118, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v212, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v213, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v119, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v144, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v215, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v216, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v120, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v121, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v145, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v122, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v147, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v135, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v125, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v224, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v225, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v226, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v139, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v228, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v140, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v141, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v142, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v143, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v144, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v145, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v230, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v103, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v231, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v232, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v233, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v234, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v104, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v146, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v147, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v105, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v148, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v236, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v84, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v149, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v150, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v151, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v237, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v85, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v238, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v239, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v240, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v86, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v152, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v153, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v241, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v157, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v242, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v243, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v244, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v158, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v154, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v155, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v156, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v157, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v159, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v246, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v247, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v158, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v159, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v160, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v160, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v249, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v250, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v161, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v162, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v161, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v106, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v107, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v163, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v164, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v109, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v180, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v169, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v185, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v186, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v187, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v188, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v162, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v189, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v265, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v164, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v165, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v190, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v166, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v266, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v192, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v193, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v167, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v168, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v267, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v195, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v196, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v169, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v170, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v94, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v196, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v82, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v197, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v228, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v211, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v215, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v216, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v235, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v236, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v237, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v238, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v307, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v239, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v240, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v308, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v209, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v210, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v241, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v211, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v242, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v309, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v213, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v214, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v243, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v215, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v310, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v245, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v246, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v216, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v217, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v311, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v248, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v249, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v218, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v219, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v220, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v112, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v3, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v4, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v16, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v8, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v15, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v254, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v3, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v9, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v28, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v110, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v112, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v113, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v114, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v115, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v117, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v55, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v16, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v17, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v18, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v119, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v56, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v21, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v31, resolved type: java.lang.Object[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v57, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v126, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v77, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v127, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v78, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v79, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v80, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v130, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v81, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v82, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v132, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v83, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v85, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v86, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v135, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v88, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v89, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v97, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v145, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v147, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v125, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v74, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v129, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v130, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v81, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v142, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v144, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v275, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v25, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v91, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v311, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v276, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v257, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v205, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v258, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v259, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v142, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v260, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v261, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v262, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v379, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v380, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v381, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v382, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v383, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v209, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v268, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v210, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v269, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v270, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v211, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v384, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v385, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v386, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v387, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v59, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v4, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r43v6, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v403, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v404, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v285, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v409, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v287, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v289, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v282, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v425, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v283, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v426, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v284, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v285, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v94, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v63, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v222, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r25v5, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v440, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v441, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v442, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v443, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v436, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v303, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v305, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v261, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v183, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r37v12, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v245, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v490, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v73, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v82, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r55v1, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v72, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v514, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v515, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v516, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v517, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v518, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v420, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v421, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v527, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v528, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v529, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v530, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v531, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v548, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v549, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v567, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v324, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v570, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v360, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v330, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v361, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v587, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v470, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v615, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v266, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v396, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v298, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v397, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v398, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v399, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v400, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v401, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v402, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v403, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v404, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v405, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v406, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v418, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v419, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v273, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v420, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v639, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v510, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v306, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v225, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v529, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v307, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v648, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v649, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v321, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v307, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v308, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v309, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v310, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v311, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v556, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v468, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v469, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v557, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v320, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v471, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v472, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v558, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v473, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v321, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v560, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v561, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v474, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v475, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v476, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v322, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v563, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v564, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v477, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v478, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v479, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v324, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v233, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v329, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v330, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v576, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v577, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v494, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v495, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v496, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v497, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v498, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v499, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v594, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v335, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v338, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v339, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v336, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v235, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v125, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v337, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v338, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v339, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v126, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v236, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v237, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v238, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v127, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v340, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v341, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v342, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v343, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v340, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v239, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v341, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v342, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v240, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v128, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v241, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v242, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v129, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v343, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v344, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v345, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v346, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v344, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v595, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v243, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v500, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v501, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v502, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v596, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v503, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v504, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v505, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v506, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v347, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v348, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v597, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v509, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v510, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v598, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v511, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v345, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v600, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v601, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v512, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v513, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v514, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v346, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v515, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v350, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v142, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v378, resolved type: int[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v33, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v584, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v588, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v589, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v590, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v591, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v592, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v593, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v594, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v396, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v597, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v104, resolved type: java.lang.Object[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v40, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v41, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v42, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v43, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v44, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v45, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v46, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v47, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v48, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v49, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v50, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v51, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v598, resolved type: java.lang.reflect.Method} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v599, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v601, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v602, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v407, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v123, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v408, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v604, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v409, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v605, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v126, resolved type: java.lang.Class} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v54, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v55, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v56, resolved type: int} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r38v57, resolved type: int} */
        /* JADX WARNING: type inference failed for: r5v181 */
        /* JADX WARNING: type inference failed for: r5v199 */
        /* JADX WARNING: type inference failed for: r5v219 */
        /* JADX WARNING: type inference failed for: r5v252 */
        /* JADX WARNING: type inference failed for: r3v360 */
        /* JADX WARNING: type inference failed for: r3v364 */
        /* JADX WARNING: type inference failed for: r15v21 */
        /* JADX WARNING: type inference failed for: r15v33 */
        /* JADX WARNING: type inference failed for: r7v136 */
        /* JADX WARNING: type inference failed for: r7v138 */
        /* JADX WARNING: type inference failed for: r7v139 */
        /* JADX WARNING: type inference failed for: r7v142 */
        /* JADX WARNING: type inference failed for: r15v65 */
        /* JADX WARNING: type inference failed for: r7v144 */
        /* JADX WARNING: type inference failed for: r4v566 */
        /* JADX WARNING: type inference failed for: r4v603 */
        /* JADX WARNING: type inference failed for: r7v376 */
        /* JADX WARNING: type inference failed for: r7v393 */
        /* JADX WARNING: type inference failed for: r15v98 */
        /* JADX WARNING: type inference failed for: r7v397 */
        /* JADX WARNING: type inference failed for: r15v99 */
        /* JADX WARNING: type inference failed for: r15v100 */
        /* JADX WARNING: type inference failed for: r15v101 */
        /* JADX WARNING: type inference failed for: r15v102 */
        /* JADX WARNING: type inference failed for: r15v103 */
        /* JADX WARNING: type inference failed for: r15v105 */
        /* JADX WARNING: type inference failed for: r15v106 */
        /* JADX WARNING: type inference failed for: r15v107 */
        /* JADX WARNING: type inference failed for: r15v108 */
        /* JADX WARNING: type inference failed for: r7v398 */
        /* JADX WARNING: type inference failed for: r7v405 */
        /* JADX WARNING: type inference failed for: r7v406 */
        /* JADX WARNING: Can't wrap try/catch for region: R(9:222|223|218|212|186|324|325|326|327) */
        /* JADX WARNING: Code restructure failed: missing block: B:232:?, code lost:
            r11.close();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:242:0x13b8, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:249:?, code lost:
            r48 = 22 - android.text.TextUtils.lastIndexOf("", '0', 0);
            r8 = 1130 - android.text.TextUtils.indexOf("", '0');
            r9 = (byte) 0;
            r10 = (byte) r9;
            r13 = new java.lang.Object[1];
            f(r9, r10, (byte) (r10 + 1), r13);
            r2 = com.facetec.sdk.jf.c(r48, (char) (android.util.TypedValue.complexToFloat(0) > 0.0f ? 1 : (android.util.TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), r8, -810722503, false, (java.lang.String) r13[0], (java.lang.Class[]) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:250:0x1408, code lost:
            r7 = r56;
            r1 = r58;
            r16 = r40;
            r8 = r41;
            r15 = r42;
            r38 = r38;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:257:?, code lost:
            r4 = (byte) 0;
            r10 = (byte) r4;
            r13 = new java.lang.Object[1];
            f(r4, r10, (byte) (r10 + 1), r13);
            r2 = com.facetec.sdk.jf.c(22 - ((byte) android.view.KeyEvent.getModifierMetaStateMask()), (char) android.view.KeyEvent.keyCodeFromString(""), (android.view.ViewConfiguration.getEdgeSlop() >> 16) + 1131, -810722503, false, (java.lang.String) r13[0], (java.lang.Class[]) null);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:264:0x148b, code lost:
            r6 = r1[r4];
         */
        /* JADX WARNING: Code restructure failed: missing block: B:267:?, code lost:
            r11 = new java.lang.Object[1];
            b(false, "\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000", new int[]{164, 19, 0, 16}, r11);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:268:0x14a8, code lost:
            if (r6.startsWith((java.lang.String) r11[0]) == false) goto L_0x14aa;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:269:0x14aa, code lost:
            r11 = new java.lang.Object[1];
            b(true, "\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000", new int[]{183, 20, 0, 2}, r11);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:270:0x14c3, code lost:
            if (r6.startsWith((java.lang.String) r11[0]) == false) goto L_0x14c5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:271:0x14c5, code lost:
            r8 = -android.widget.ExpandableListView.getPackedPositionGroup(0);
            r9 = new java.lang.Object[1];
            c(new int[]{-162957524, 1106927007, 942667087, 1254788031}, (r8 & 8) + (r8 | 8), r9);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:272:0x14ef, code lost:
            if (r6.startsWith((java.lang.String) r9[0]) != false) goto L_0x14f1;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:273:0x14f1, code lost:
            r11 = new java.lang.Object[1];
            b(true, "\u0000", new int[]{203, 1, 0, 1}, r11);
            r6 = r6.split((java.lang.String) r11[0]);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:279:0x1513, code lost:
            r2 = new java.lang.Object[5];
            r2[0] = new int[1];
            r2[1] = new int[1];
            r2[2] = new int[1];
            r7 = r56;
            r1 = (~(r7 & 20)) & (r7 | 20);
            ((int[]) r2[0])[0] = r7;
            ((int[]) r2[1])[0] = r1;
            r2[4] = null;
            r2[3] = (java.lang.String) android.support.v4.media.session.h.l(r40, r41, r42);
            r1 = (int) java.lang.Thread.currentThread().getId();
            r3 = ~r1;
            r1 = android.support.v4.media.session.h.k((~(r1 | -41320961)) | (~(r3 | -1015549274)), 210, (((~(-58167847 | r3)) | (~(-1032396160 | r1))) * 210) - 1051731593, 16);
            r3 = (r58 & r1) + (r58 | r1);
            r4 = r3 << 13;
            r1 = ((~r4) & r3) | ((~r3) & r4);
            r4 = r1 >>> 17;
            r1 = ((~r1) & r4) | ((~r4) & r1);
            r3 = 0;
            ((int[]) r2[2])[0] = r1 ^ (r1 << 5);
            r1 = r58;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:280:0x15a3, code lost:
            r7 = r56;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:281:0x15ac, code lost:
            r7 = r56;
            r8 = r41;
            r15 = r42;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:283:0x15b3, code lost:
            r4 = r4 + 1;
            r40 = r40;
            r41 = r41;
            r42 = r42;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:380:0x1714, code lost:
            throw r0;
         */
        /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
        /* JADX WARNING: Failed to insert additional move for type inference */
        /* JADX WARNING: Incorrect type for immutable var: ssa=int, code=?, for r3v361, types: [int, boolean] */
        /* JADX WARNING: Incorrect type for immutable var: ssa=int, code=?, for r4v415, types: [int, boolean] */
        /* JADX WARNING: Incorrect type for immutable var: ssa=int, code=?, for r5v57, types: [int, boolean] */
        /* JADX WARNING: Incorrect type for immutable var: ssa=int, code=?, for r5v74, types: [int, boolean] */
        /* JADX WARNING: Incorrect type for immutable var: ssa=int, code=?, for r7v200, types: [int, boolean] */
        /* JADX WARNING: Missing exception handler attribute for start block: B:244:0x13bc */
        /* JADX WARNING: Missing exception handler attribute for start block: B:326:0x1664 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:374:0x16e8 */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Removed duplicated region for block: B:247:0x13ca  */
        /* JADX WARNING: Removed duplicated region for block: B:256:0x142c A[SYNTHETIC, Splitter:B:256:0x142c] */
        /* JADX WARNING: Removed duplicated region for block: B:264:0x148b A[Catch:{ IOException -> 0x15bd }] */
        /* JADX WARNING: Removed duplicated region for block: B:342:0x169a A[Catch:{ all -> 0x166e, Exception -> 0x16e8 }] */
        /* JADX WARNING: Removed duplicated region for block: B:343:0x169b A[Catch:{ all -> 0x166e, Exception -> 0x16e8 }] */
        /* JADX WARNING: Removed duplicated region for block: B:356:0x16bf A[Catch:{ all -> 0x166e, Exception -> 0x16e8 }] */
        /* JADX WARNING: Removed duplicated region for block: B:357:0x16c0 A[Catch:{ all -> 0x166e, Exception -> 0x16e8 }] */
        /* JADX WARNING: Removed duplicated region for block: B:368:0x16e0 A[Catch:{ all -> 0x166e, Exception -> 0x16e8 }] */
        /* JADX WARNING: Removed duplicated region for block: B:369:0x16e1 A[Catch:{ all -> 0x166e, Exception -> 0x16e8 }] */
        /* JADX WARNING: Removed duplicated region for block: B:433:0x1c20 A[RETURN] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static java.lang.Object[] a(android.content.Context r55, int r56, int r57, int r58) {
            /*
                r1 = r55
                r2 = r56
                r3 = r58
                r6 = 438109553(0x1a1d0571, float:3.2471235E-23)
                java.lang.String r13 = "\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001"
                r14 = 56
                r15 = 34
                r7 = 42
                r8 = 0
                int[] r14 = new int[]{r14, r15, r7, r8}
                r15 = 1
                java.lang.Object[] r10 = new java.lang.Object[r15]
                b(r15, r13, r14, r10)
                r10 = r10[r8]
                java.lang.String r10 = (java.lang.String) r10
                java.lang.String r13 = "\u0001\u0001\u0001\u0001\u0001\u0001\u0000"
                r14 = 7
                r9 = 6
                r7 = 90
                int[] r7 = new int[]{r7, r14, r8, r9}
                java.lang.Object[] r14 = new java.lang.Object[r15]
                b(r15, r13, r7, r14)
                r7 = r14[r8]
                java.lang.String r7 = (java.lang.String) r7
                r13 = 8
                int[] r14 = new int[r13]
                r14 = {325885456, -905976200, -287694447, -755646548, -496690026, -2032326491, 707029225, 1786403344} // fill-array
                java.lang.String r21 = ""
                int r13 = android.os.Process.getGidForName(r21)
                int r13 = -r13
                int r13 = -r13
                r11 = 17
                r22 = r13 ^ 17
                r13 = r13 & r11
                int r13 = r13 << r15
                int r13 = r22 + r13
                java.lang.Object[] r4 = new java.lang.Object[r15]
                c(r14, r13, r4)
                r4 = r4[r8]
                java.lang.String r4 = (java.lang.String) r4
                r14 = 48
                r26 = 0
                r5 = 23
                r28 = 32
                r11 = 0
                r12 = 16
                r13 = 0
                if (r1 != 0) goto L_0x0a68
                int[] r1 = new int[r9]
                r1 = {-1572289223, 528285509, -1413875048, 1997980291, 1762974366, 1447376074} // fill-array
                float r4 = android.view.ViewConfiguration.getScrollFriction()
                int r4 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
                r7 = r4 ^ 11
                r4 = r4 & 11
                int r4 = r4 << r15
                int r7 = r7 + r4
                java.lang.Object[] r4 = new java.lang.Object[r15]
                c(r1, r7, r4)
                r1 = r4[r8]
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object[] r4 = new java.lang.Object[r15]     // Catch:{ all -> 0x00c3 }
                r4[r8] = r1     // Catch:{ all -> 0x00c3 }
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x00c3 }
                if (r1 != 0) goto L_0x00c7
                int r1 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x00c3 }
                int r1 = r1 >> r12
                int r30 = 23 - r1
                java.lang.String r1 = ""
                int r1 = android.text.TextUtils.indexOf(r1, r14, r8, r8)     // Catch:{ all -> 0x00c3 }
                int r1 = r1 + 24220
                char r1 = (char) r1     // Catch:{ all -> 0x00c3 }
                long r9 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x00c3 }
                int r7 = (r9 > r26 ? 1 : (r9 == r26 ? 0 : -1))
                int r7 = 2020 - r7
                byte r9 = (byte) r8     // Catch:{ all -> 0x00c3 }
                byte r10 = (byte) r9     // Catch:{ all -> 0x00c3 }
                int r14 = r10 + 1
                byte r14 = (byte) r14     // Catch:{ all -> 0x00c3 }
                java.lang.Object[] r5 = new java.lang.Object[r15]     // Catch:{ all -> 0x00c3 }
                f(r9, r10, r14, r5)     // Catch:{ all -> 0x00c3 }
                r5 = r5[r8]     // Catch:{ all -> 0x00c3 }
                r35 = r5
                java.lang.String r35 = (java.lang.String) r35     // Catch:{ all -> 0x00c3 }
                java.lang.Class[] r5 = new java.lang.Class[r15]     // Catch:{ all -> 0x00c3 }
                java.lang.Class<java.lang.String> r9 = java.lang.String.class
                r5[r8] = r9     // Catch:{ all -> 0x00c3 }
                r33 = -897171105(0xffffffffca86415f, float:-4399279.5)
                r34 = 0
                r31 = r1
                r32 = r7
                r36 = r5
                java.lang.Object r1 = com.facetec.sdk.jf.c(r30, r31, r32, r33, r34, r35, r36)     // Catch:{ all -> 0x00c3 }
                goto L_0x00c7
            L_0x00c3:
                r0 = move-exception
                r1 = r0
                goto L_0x24e1
            L_0x00c7:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x00c3 }
                java.lang.Object r1 = r1.invoke(r13, r4)     // Catch:{ all -> 0x00c3 }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x00c3 }
                long r4 = r1.longValue()     // Catch:{ all -> 0x00c3 }
                r1 = 506711899(0x1e33cf5b, float:9.519061E-21)
                long r9 = (long) r1
                int r1 = android.os.Process.myUid()
                r7 = 495(0x1ef, float:6.94E-43)
                long r6 = (long) r7
                long r6 = r6 * r9
                r14 = -493(0xfffffffffffffe13, float:NaN)
                long r11 = (long) r14
                long r11 = r11 * r4
                long r11 = r11 + r6
                r6 = -988(0xfffffffffffffc24, float:NaN)
                long r6 = (long) r6
                r14 = -1
                long r2 = (long) r14
                long r16 = r4 ^ r2
                long r18 = r9 | r16
                long r6 = r6 * r18
                long r6 = r6 + r11
                r11 = 494(0x1ee, float:6.92E-43)
                long r11 = (long) r11
                long r18 = r9 ^ r2
                long r33 = r4 | r18
                long r13 = (long) r1
                long r13 = r13 ^ r2
                long r33 = r33 | r13
                long r33 = r33 * r11
                long r33 = r33 + r6
                long r6 = r18 | r16
                long r6 = r6 ^ r2
                long r13 = r13 | r4
                long r13 = r13 ^ r2
                long r6 = r6 | r13
                long r4 = r4 | r9
                long r4 = r4 ^ r2
                long r4 = r4 | r6
                long r11 = r11 * r4
                long r11 = r11 + r33
                r1 = -804820527(0xffffffffd00769d1, float:-9.0874358E9)
                long r4 = (long) r1
                long r11 = r11 + r4
                long r4 = r11 >> r28
                int r1 = (int) r4
                long r4 = android.os.SystemClock.uptimeMillis()
                int r5 = (int) r4
                r4 = 1953662306(0x74728562, float:7.685798E31)
                r4 = r4 | r5
                int r4 = ~r4
                r6 = -2130358264(0xffffffff81055008, float:-2.4485662E-38)
                r4 = r4 | r6
                int r4 = r4 * -140
                r6 = 329044110(0x139cd08e, float:3.9585587E-27)
                int r4 = r4 + r6
                r6 = -176695958(0xfffffffff577d56a, float:-3.1416647E32)
                r6 = r6 | r5
                int r6 = ~r6
                int r6 = r6 * 70
                int r6 = r6 + r4
                r4 = -516435896(0xffffffffe137d048, float:-2.1192265E20)
                r4 = r4 | r5
                int r4 = ~r4
                r5 = -1790618326(0xffffffff9545552a, float:-3.9851016E-26)
                r4 = r4 | r5
                int r4 = r4 * 70
                int r4 = r4 + r6
                r1 = r1 & r4
                int r4 = (int) r11
                r5 = r2
                r2 = r56
                int r3 = ~r2
                r7 = 1608515311(0x5fdffeef, float:3.2281202E19)
                r7 = r7 | r3
                int r7 = ~r7
                r9 = -1514178635(0xffffffffa5bf77b5, float:-3.3214335E-16)
                r9 = r9 | r2
                int r9 = ~r9
                r7 = r7 | r9
                int r7 = r7 * -302
                r9 = 1462283599(0x5728ad4f, float:1.85462308E14)
                int r7 = r7 + r9
                r9 = 1608515311(0x5fdffeef, float:3.2281202E19)
                r9 = r9 | r2
                int r9 = ~r9
                int r9 = r9 * -604
                int r9 = r9 + r7
                r7 = 94336677(0x59f76a5, float:1.4995871E-35)
                r7 = r7 | r2
                int r7 = ~r7
                r10 = 17384453(0x1094405, float:2.5211728E-38)
                r7 = r7 | r10
                int r7 = r7 * 302
                int r7 = r7 + r9
                r4 = r4 & r7
                r7 = r1 ^ r4
                r1 = r1 & r4
                r1 = r1 | r7
                if (r1 == 0) goto L_0x01e7
                r1 = 5
                java.lang.Object[] r4 = new java.lang.Object[r1]
                int[] r1 = new int[r15]
                r4[r8] = r1
                int[] r7 = new int[r15]
                r4[r15] = r7
                int[] r9 = new int[r15]
                r10 = 2
                r4[r10] = r9
                r10 = r2 ^ 50
                int[] r1 = (int[]) r1
                r1[r8] = r2
                int[] r7 = (int[]) r7
                r7[r8] = r10
                r1 = 4
                r7 = 0
                r4[r1] = r7
                r1 = 3
                r4[r1] = r7
                r1 = -757027733(0xffffffffd2e0ac6b, float:-4.82482684E11)
                r1 = r1 | r2
                int r1 = ~r1
                r7 = 333536273(0x13e15c11, float:5.688877E-27)
                r7 = r7 | r3
                int r7 = ~r7
                r1 = r1 | r7
                r7 = 757027732(0x2d1f5394, float:9.056662E-12)
                r7 = r7 | r3
                int r7 = ~r7
                r1 = r1 | r7
                int r1 = r1 * -516
                r10 = 568824753(0x21e793b1, float:1.5692262E-18)
                int r1 = r1 + r10
                r10 = -16863249(0xfffffffffefeafef, float:-1.6926871E38)
                r10 = r10 | r2
                int r10 = ~r10
                r11 = -316673026(0xffffffffed1ff3fe, float:-3.0939428E27)
                r11 = r11 | r3
                int r11 = ~r11
                r10 = r10 | r11
                int r10 = r10 * 516
                int r10 = r10 + r1
                r1 = 316673025(0x12e00c01, float:1.4139347E-27)
                r1 = r1 | r7
                int r1 = r1 * 516
                int r1 = r1 + r10
                r7 = 16
                r10 = r1 & 16
                r1 = r1 | r7
                int r10 = r10 + r1
                r11 = r58
                int r10 = r10 + r11
                r1 = 13
                int r7 = r10 << 13
                int r1 = ~r7
                r1 = r1 & r10
                int r10 = ~r10
                r7 = r7 & r10
                r1 = r1 | r7
                r7 = 17
                int r10 = r1 >>> 17
                int r7 = ~r10
                r7 = r7 & r1
                int r1 = ~r1
                r1 = r1 & r10
                r1 = r1 | r7
                r7 = 5
                int r10 = r1 << 5
                int r12 = ~r10
                r12 = r12 & r1
                int r1 = ~r1
                r1 = r1 & r10
                r1 = r1 | r12
                int[] r9 = (int[]) r9
                r9[r8] = r1
                r7 = 0
                goto L_0x0294
            L_0x01e7:
                r11 = r58
                r7 = 5
                java.lang.Object[] r4 = new java.lang.Object[r7]
                int[] r1 = new int[r15]
                r4[r8] = r1
                int[] r7 = new int[r15]
                r4[r15] = r7
                int[] r9 = new int[r15]
                r10 = 2
                r4[r10] = r9
                int[] r1 = (int[]) r1
                r1[r8] = r2
                int[] r7 = (int[]) r7
                r7[r8] = r2
                r1 = 4
                r7 = 0
                r4[r1] = r7
                r1 = 3
                r4[r1] = r7
                r1 = -949225505(0xffffffffc76bf7df, float:-60407.87)
                r1 = r1 | r3
                int r1 = ~r1
                int r1 = r1 * 433
                r7 = 1701531898(0x656b50fa, float:6.9453117E22)
                int r1 = r1 + r7
                r7 = -124426054(0xfffffffff89568ba, float:-2.424301E34)
                r7 = r7 | r2
                int r7 = ~r7
                r10 = -966137953(0xffffffffc669e79f, float:-14969.905)
                r7 = r7 | r10
                int r7 = r7 * -433
                int r7 = r7 + r1
                r1 = r10 | r2
                int r1 = ~r1
                r10 = -1073651558(0xffffffffc001609a, float:-2.021521)
                r1 = r1 | r10
                int r1 = r1 * 433
                int r1 = r1 + r7
                int r7 = r1 * 69
                int r10 = r11 * -67
                int r10 = -r10
                int r10 = -r10
                r12 = r7 & r10
                r7 = r7 | r10
                int r12 = r12 + r7
                int r7 = ~r1
                int r10 = ~r11
                r13 = r7 ^ r10
                r14 = r7 & r10
                r13 = r13 | r14
                int r14 = ~r2
                r16 = r13 ^ r14
                r13 = r13 & r14
                r13 = r16 | r13
                int r13 = ~r13
                r16 = r1 ^ r11
                r17 = r1 & r11
                r8 = r16 | r17
                int r8 = ~r8
                r16 = r13 ^ r8
                r8 = r8 & r13
                r8 = r16 | r8
                r13 = r11 ^ r2
                r16 = r11 & r2
                r13 = r13 | r16
                int r13 = ~r13
                r16 = r8 ^ r13
                r8 = r8 & r13
                r8 = r16 | r8
                int r8 = r8 * -68
                int r8 = -r8
                int r8 = -r8
                r13 = r12 | r8
                int r13 = r13 << r15
                r8 = r8 ^ r12
                int r13 = r13 - r8
                r8 = r7 ^ r14
                r7 = r7 & r14
                r7 = r7 | r8
                r7 = r7 | r11
                int r7 = ~r7
                int r7 = r7 * -68
                int r7 = r7 + r13
                int r1 = ~r1
                r8 = r10 ^ r3
                r10 = r10 & r3
                r8 = r8 | r10
                int r8 = ~r8
                r1 = r1 | r8
                int r1 = r1 * 68
                int r1 = -r1
                int r1 = -r1
                int r1 = ~r1
                int r7 = r7 - r1
                int r7 = r7 - r15
                r1 = 13
                int r8 = r7 << 13
                int r1 = ~r8
                r1 = r1 & r7
                int r7 = ~r7
                r7 = r7 & r8
                r1 = r1 | r7
                r7 = 17
                int r8 = r1 >>> 17
                r1 = r1 ^ r8
                r7 = 5
                int r8 = r1 << 5
                r7 = r1 & r8
                int r7 = ~r7
                r1 = r1 | r8
                r1 = r1 & r7
                int[] r9 = (int[]) r9
                r7 = 0
                r9[r7] = r1
            L_0x0294:
                r1 = r4[r15]
                int[] r1 = (int[]) r1
                r1 = r1[r7]
                if (r1 == r2) goto L_0x029d
                return r4
            L_0x029d:
                java.lang.String r1 = "\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000"
                r4 = 97
                r8 = 17
                r9 = 20
                int[] r4 = new int[]{r7, r9, r4, r8}
                java.lang.Object[] r8 = new java.lang.Object[r15]
                b(r7, r1, r4, r8)
                r1 = r8[r7]
                java.lang.String r1 = (java.lang.String) r1
                java.lang.Object[] r4 = new java.lang.Object[r15]     // Catch:{ all -> 0x00c3 }
                r4[r7] = r1     // Catch:{ all -> 0x00c3 }
                r1 = 438109553(0x1a1d0571, float:3.2471235E-23)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x00c3 }
                if (r1 != 0) goto L_0x02fe
                r8 = 0
                float r1 = android.graphics.PointF.length(r8, r8)     // Catch:{ all -> 0x00c3 }
                int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
                r8 = 23
                int r37 = r1 + 23
                int r1 = android.graphics.drawable.Drawable.resolveOpacity(r7, r7)     // Catch:{ all -> 0x00c3 }
                int r1 = r1 + 24219
                char r1 = (char) r1     // Catch:{ all -> 0x00c3 }
                long r8 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x00c3 }
                int r10 = (r8 > r26 ? 1 : (r8 == r26 ? 0 : -1))
                int r8 = 2020 - r10
                byte r9 = (byte) r7     // Catch:{ all -> 0x00c3 }
                byte r10 = (byte) r9     // Catch:{ all -> 0x00c3 }
                int r12 = r10 + 1
                byte r12 = (byte) r12     // Catch:{ all -> 0x00c3 }
                java.lang.Object[] r13 = new java.lang.Object[r15]     // Catch:{ all -> 0x00c3 }
                f(r9, r10, r12, r13)     // Catch:{ all -> 0x00c3 }
                r9 = r13[r7]     // Catch:{ all -> 0x00c3 }
                r42 = r9
                java.lang.String r42 = (java.lang.String) r42     // Catch:{ all -> 0x00c3 }
                java.lang.Class[] r9 = new java.lang.Class[r15]     // Catch:{ all -> 0x00c3 }
                java.lang.Class<java.lang.String> r10 = java.lang.String.class
                r9[r7] = r10     // Catch:{ all -> 0x00c3 }
                r40 = -897171105(0xffffffffca86415f, float:-4399279.5)
                r41 = 0
                r38 = r1
                r39 = r8
                r43 = r9
                java.lang.Object r1 = com.facetec.sdk.jf.c(r37, r38, r39, r40, r41, r42, r43)     // Catch:{ all -> 0x00c3 }
            L_0x02fe:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x00c3 }
                r7 = 0
                java.lang.Object r1 = r1.invoke(r7, r4)     // Catch:{ all -> 0x00c3 }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x00c3 }
                long r7 = r1.longValue()     // Catch:{ all -> 0x00c3 }
                r1 = 1701371626(0x6568deea, float:6.8731316E22)
                long r9 = (long) r1
                r1 = 370(0x172, float:5.18E-43)
                long r12 = (long) r1
                long r16 = r12 * r9
                long r12 = r12 * r7
                long r12 = r12 + r16
                r14 = r3
                r1 = -369(0xfffffffffffffe8f, float:NaN)
                long r3 = (long) r1
                long r16 = r9 | r7
                r55 = r14
                long r14 = (long) r2
                long r18 = r14 ^ r5
                long r16 = r16 | r18
                long r16 = r16 * r3
                long r16 = r16 + r12
                long r12 = r9 ^ r5
                long r12 = r12 | r18
                long r30 = r12 ^ r5
                long r30 = r7 | r30
                long r3 = r3 * r30
                long r3 = r3 + r16
                r1 = 369(0x171, float:5.17E-43)
                long r1 = (long) r1
                long r16 = r7 ^ r5
                long r16 = r16 | r9
                long r16 = r16 ^ r5
                long r9 = r9 | r14
                long r9 = r9 ^ r5
                long r9 = r16 | r9
                long r7 = r7 | r12
                long r7 = r7 ^ r5
                long r7 = r7 | r9
                long r1 = r1 * r7
                long r1 = r1 + r3
                r3 = -1999480254(0xffffffff88d25a42, float:-1.2660135E-33)
                long r3 = (long) r3
                long r1 = r1 + r3
                long r3 = r1 >> r28
                int r4 = (int) r3
                java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
                long r7 = r3.freeMemory()
                int r3 = (int) r7
                int r7 = ~r3
                r8 = 636615778(0x25f1fc62, float:4.1977857E-16)
                r8 = r8 | r7
                int r8 = r8 * -757
                r9 = 1847173516(0x6e19a18c, float:1.1886626E28)
                int r8 = r8 + r9
                r9 = -168296713(0xfffffffff5f7fef7, float:-6.2874445E32)
                r9 = r9 | r3
                int r9 = ~r9
                int r9 = r9 * 1514
                int r9 = r9 + r8
                r8 = -800610633(0xffffffffd047a6b7, float:-1.33983672E10)
                r7 = r7 | r8
                int r7 = ~r7
                r8 = 632313920(0x25b05840, float:3.0590934E-16)
                r7 = r7 | r8
                r8 = 804912490(0x2ff9fd6a, float:4.5472898E-10)
                r3 = r3 | r8
                int r3 = ~r3
                r3 = r3 | r7
                int r3 = r3 * 757
                int r3 = r3 + r9
                r3 = r3 & r4
                int r2 = (int) r1
                long r7 = android.os.SystemClock.uptimeMillis()
                int r1 = (int) r7
                int r4 = ~r1
                r7 = 1982465609(0x762a0649, float:8.621269E32)
                r8 = r7 | r4
                int r8 = ~r8
                r9 = -545239200(0xffffffffdf804f60, float:-1.8491428E19)
                r10 = r9 | r1
                int r10 = ~r10
                r8 = r8 | r10
                r10 = 545239199(0x207fb09f, float:2.1657779E-19)
                r12 = r4 | r10
                int r12 = ~r12
                r8 = r8 | r12
                int r8 = r8 * 959
                r12 = 1767189546(0x69552c2a, float:1.610686E25)
                int r8 = r8 + r12
                r4 = r4 | r9
                int r4 = ~r4
                r7 = r7 | r1
                int r7 = ~r7
                r4 = r4 | r7
                r1 = r1 | r10
                int r1 = ~r1
                r1 = r1 | r4
                int r1 = r1 * 959
                int r1 = r1 + r8
                r1 = r1 & r2
                r2 = r3 ^ r1
                r1 = r1 & r3
                r1 = r1 | r2
                r2 = -17
                if (r1 == 0) goto L_0x0493
                r1 = 5
                java.lang.Object[] r3 = new java.lang.Object[r1]
                r1 = 1
                int[] r4 = new int[r1]
                r7 = 0
                r3[r7] = r4
                int[] r8 = new int[r1]
                r3[r1] = r8
                int[] r9 = new int[r1]
                r1 = 2
                r3[r1] = r9
                r12 = r56
                r1 = r12 & -61
                r9 = r55 & 60
                r1 = r1 | r9
                int[] r4 = (int[]) r4
                r4[r7] = r12
                int[] r8 = (int[]) r8
                r8[r7] = r1
                r1 = 4
                r4 = 0
                r3[r1] = r4
                r1 = 3
                r3[r1] = r4
                r1 = -584680030(0xffffffffdd267da2, float:-7.4980769E17)
                r4 = r1 | r55
                int r4 = ~r4
                r7 = -505883977(0xffffffffe1d8d2b7, float:-4.9996004E20)
                r7 = r7 | r12
                int r7 = ~r7
                r4 = r4 | r7
                int r4 = r4 * 1150
                r8 = 1081486346(0x40762c0a, float:3.846438)
                int r4 = r4 + r8
                r8 = 505883976(0x1e272d48, float:8.85027E-21)
                r8 = r55 | r8
                int r8 = ~r8
                r7 = r7 | r8
                int r7 = r7 * -575
                int r7 = r7 + r4
                r1 = r1 | r12
                int r1 = ~r1
                r4 = 584680029(0x22d9825d, float:5.8955995E-18)
                r4 = r55 | r4
                int r4 = ~r4
                r1 = r1 | r4
                int r1 = r1 * 575
                int r1 = r1 + r7
                int r4 = r1 * -782
                r7 = 12544(0x3100, float:1.7578E-41)
                r8 = r7 & r4
                r4 = r4 | r7
                int r8 = r8 + r4
                int r4 = ~r1
                int r4 = r4 * -783
                int r4 = -r4
                int r4 = -r4
                r7 = r8 & r4
                r4 = r4 | r8
                int r7 = r7 + r4
                int r4 = ~r12
                r8 = r2 ^ r4
                r4 = r4 & r2
                r4 = r4 | r8
                r8 = r4 ^ r1
                r4 = r4 & r1
                r4 = r4 | r8
                int r4 = ~r4
                int r4 = r4 * -783
                r8 = r7 | r4
                r9 = 1
                int r8 = r8 << r9
                r4 = r4 ^ r7
                int r8 = r8 - r4
                r1 = r55 | r1
                int r1 = ~r1
                r4 = r2 ^ r1
                r1 = r1 & r2
                r1 = r1 | r4
                int r1 = r1 * 783
                int r1 = r1 + r8
                int r4 = com.facetec.sdk.C0491n.AnonymousClass5.a()
                int r7 = r1 * -167
                int r8 = r11 * -167
                int r8 = r8 + r7
                int r7 = ~r1
                int r9 = ~r11
                r10 = r7 ^ r9
                r7 = r7 & r9
                r7 = r7 | r10
                int r7 = ~r7
                r10 = r9 ^ r4
                r9 = r9 & r4
                r9 = r9 | r10
                int r9 = ~r9
                r10 = r7 ^ r9
                r7 = r7 & r9
                r7 = r7 | r10
                int r7 = r7 * 336
                int r7 = r7 + r8
                r8 = r1 ^ r11
                r9 = r1 & r11
                r8 = r8 | r9
                int r8 = ~r8
                r9 = r1 ^ r4
                r10 = r1 & r4
                r9 = r9 | r10
                int r9 = ~r9
                r10 = r8 ^ r9
                r8 = r8 & r9
                r8 = r8 | r10
                int r8 = r8 * -168
                int r8 = r8 + r7
                int r7 = ~r11
                int r4 = ~r4
                r9 = r4 ^ r1
                r1 = r1 & r4
                r1 = r1 | r9
                int r1 = ~r1
                r4 = r7 ^ r1
                r1 = r1 & r7
                r1 = r1 | r4
                int r1 = r1 * 168
                int r1 = ~r1
                int r8 = r8 - r1
                r1 = 1
                int r8 = r8 - r1
                r1 = 13
                int r4 = r8 << 13
                r1 = r8 & r4
                int r1 = ~r1
                r4 = r4 | r8
                r1 = r1 & r4
                r4 = 17
                int r7 = r1 >>> 17
                int r4 = ~r7
                r4 = r4 & r1
                int r1 = ~r1
                r1 = r1 & r7
                r1 = r1 | r4
                r4 = 5
                int r7 = r1 << 5
                r1 = r1 ^ r7
                r7 = 2
                r8 = r3[r7]
                int[] r8 = (int[]) r8
                r9 = 0
                r8[r9] = r1
                r1 = 1
                r4 = 0
                goto L_0x0545
            L_0x0493:
                r12 = r56
                r4 = 5
                r7 = 2
                r9 = 0
                java.lang.Object[] r3 = new java.lang.Object[r4]
                r1 = 1
                int[] r4 = new int[r1]
                r3[r9] = r4
                int[] r8 = new int[r1]
                r3[r1] = r8
                int[] r10 = new int[r1]
                r3[r7] = r10
                int[] r4 = (int[]) r4
                r4[r9] = r12
                int[] r8 = (int[]) r8
                r8[r9] = r12
                r1 = 4
                r4 = 0
                r3[r1] = r4
                r1 = 3
                r3[r1] = r4
                java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
                long r7 = r1.freeMemory()
                int r1 = (int) r7
                r4 = -232985248(0xfffffffff21ced60, float:-3.1082643E30)
                r4 = r4 | r1
                int r4 = ~r4
                r7 = 216138393(0xce20299, float:3.4822377E-31)
                r7 = r7 | r4
                int r7 = r7 * -280
                r8 = -453181615(0xffffffffe4fcff51, float:-3.7335816E22)
                int r7 = r7 + r8
                r8 = -857578759(0xffffffffcce262f9, float:-1.18691784E8)
                r8 = r8 | r1
                int r8 = ~r8
                r4 = r4 | r8
                int r4 = r4 * 140
                int r4 = r4 + r7
                r7 = -16846855(0xfffffffffefeeff9, float:-1.6943496E38)
                r7 = r7 | r1
                int r7 = ~r7
                int r1 = ~r1
                r8 = -216138394(0xfffffffff31dfd66, float:-1.2517245E31)
                r8 = r8 | r1
                int r8 = ~r8
                r7 = r7 | r8
                r8 = -840731905(0xffffffffcde372ff, float:-4.76995552E8)
                r1 = r1 | r8
                int r1 = ~r1
                r1 = r1 | r7
                int r1 = r1 * 140
                int r1 = r1 + r4
                int r4 = r1 * -721
                int r4 = -r4
                int r4 = -r4
                int r7 = ~r1
                r8 = r55 ^ r7
                r7 = r55 & r7
                r7 = r7 | r8
                int r7 = r7 * 1444
                int r7 = -r7
                int r7 = -r7
                r8 = r4 | r7
                r9 = 1
                int r8 = r8 << r9
                r4 = r4 ^ r7
                int r8 = r8 - r4
                int r4 = ~r1
                int r7 = ~r12
                r9 = r4 ^ r7
                r4 = r4 & r7
                r4 = r4 | r9
                r7 = r1 ^ r12
                r9 = r1 & r12
                r7 = r7 | r9
                int r7 = ~r7
                r4 = r4 | r7
                int r4 = r4 * -1444
                r7 = r8 | r4
                r9 = 1
                int r7 = r7 << r9
                r4 = r4 ^ r8
                int r7 = r7 - r4
                int r1 = ~r1
                int r1 = ~r1
                int r1 = r1 * 722
                int r1 = r1 + r7
                int r1 = -r1
                int r1 = -r1
                r4 = r11 ^ r1
                r1 = r1 & r11
                r7 = 1
                int r1 = r1 << r7
                int r4 = r4 + r1
                r1 = 13
                int r7 = r4 << 13
                r1 = r4 & r7
                int r1 = ~r1
                r4 = r4 | r7
                r1 = r1 & r4
                r4 = 17
                int r7 = r1 >>> 17
                int r4 = ~r7
                r4 = r4 & r1
                int r1 = ~r1
                r1 = r1 & r7
                r1 = r1 | r4
                r4 = 5
                int r7 = r1 << 5
                int r4 = ~r7
                r4 = r4 & r1
                int r1 = ~r1
                r1 = r1 & r7
                r1 = r1 | r4
                r4 = 2
                r7 = r3[r4]
                int[] r7 = (int[]) r7
                r4 = 0
                r7[r4] = r1
                r1 = 1
            L_0x0545:
                r7 = r3[r1]
                int[] r7 = (int[]) r7
                r7 = r7[r4]
                if (r7 == r12) goto L_0x054e
                return r3
            L_0x054e:
                java.lang.String r3 = "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001"
                r7 = 36
                r8 = 20
                int[] r7 = new int[]{r8, r7, r4, r4}
                java.lang.Object[] r8 = new java.lang.Object[r1]
                b(r4, r3, r7, r8)
                r3 = r8[r4]
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object[] r7 = new java.lang.Object[r1]     // Catch:{ all -> 0x00c3 }
                r7[r4] = r3     // Catch:{ all -> 0x00c3 }
                r1 = 649460466(0x26b5faf2, float:1.2627417E-15)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x00c3 }
                if (r3 != 0) goto L_0x05b1
                java.lang.String r1 = ""
                int r1 = android.os.Process.getGidForName(r1)     // Catch:{ all -> 0x00c3 }
                r3 = 22
                int r37 = 22 - r1
                java.lang.String r1 = ""
                java.lang.String r3 = ""
                r4 = 0
                int r1 = android.text.TextUtils.indexOf(r1, r3, r4)     // Catch:{ all -> 0x00c3 }
                int r1 = r1 + 24219
                char r1 = (char) r1     // Catch:{ all -> 0x00c3 }
                int r3 = android.graphics.Color.green(r4)     // Catch:{ all -> 0x00c3 }
                int r3 = r3 + 2019
                byte r8 = (byte) r4     // Catch:{ all -> 0x00c3 }
                byte r9 = (byte) r8     // Catch:{ all -> 0x00c3 }
                r10 = 2
                int r13 = r9 + 2
                byte r10 = (byte) r13     // Catch:{ all -> 0x00c3 }
                r13 = 1
                java.lang.Object[] r2 = new java.lang.Object[r13]     // Catch:{ all -> 0x00c3 }
                f(r8, r9, r10, r2)     // Catch:{ all -> 0x00c3 }
                r2 = r2[r4]     // Catch:{ all -> 0x00c3 }
                r42 = r2
                java.lang.String r42 = (java.lang.String) r42     // Catch:{ all -> 0x00c3 }
                java.lang.Class[] r2 = new java.lang.Class[r13]     // Catch:{ all -> 0x00c3 }
                java.lang.Class<java.lang.String> r8 = java.lang.String.class
                r2[r4] = r8     // Catch:{ all -> 0x00c3 }
                r40 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                r41 = 0
                r38 = r1
                r39 = r3
                r43 = r2
                java.lang.Object r3 = com.facetec.sdk.jf.c(r37, r38, r39, r40, r41, r42, r43)     // Catch:{ all -> 0x00c3 }
            L_0x05b1:
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x00c3 }
                r1 = 0
                java.lang.Object r2 = r3.invoke(r1, r7)     // Catch:{ all -> 0x00c3 }
                java.lang.Long r2 = (java.lang.Long) r2     // Catch:{ all -> 0x00c3 }
                long r1 = r2.longValue()     // Catch:{ all -> 0x00c3 }
                r3 = 342672925(0x146cc61d, float:1.1954026E-26)
                long r3 = (long) r3
                r7 = -947(0xfffffffffffffc4d, float:NaN)
                long r7 = (long) r7
                long r7 = r7 * r3
                r9 = 949(0x3b5, float:1.33E-42)
                long r9 = (long) r9
                long r9 = r9 * r1
                long r9 = r9 + r7
                r7 = -948(0xfffffffffffffc4c, float:NaN)
                long r7 = (long) r7
                long r16 = r3 ^ r5
                long r1 = r1 ^ r5
                long r13 = r1 | r14
                long r13 = r13 ^ r5
                long r13 = r16 | r13
                long r13 = r13 * r7
                long r13 = r13 + r9
                long r9 = r16 | r1
                long r9 = r9 | r18
                long r9 = r9 ^ r5
                long r7 = r7 * r9
                long r7 = r7 + r13
                r9 = 948(0x3b4, float:1.328E-42)
                long r9 = (long) r9
                long r1 = r1 | r3
                long r9 = r9 * r1
                long r9 = r9 + r7
                r1 = -1209173905(0xffffffffb7ed786f, float:-2.8308683E-5)
                long r1 = (long) r1
                long r9 = r9 + r1
                long r1 = r9 >> r28
                int r2 = (int) r1
                r1 = 305108667(0x122f96bb, float:5.5406053E-28)
                r3 = r55 | r1
                int r3 = ~r3
                r4 = 1132117743(0x437abeef, float:250.74583)
                r3 = r3 | r4
                int r3 = r3 * -1042
                r4 = -1482741890(0xffffffffa79f277e, float:-4.4174183E-15)
                int r3 = r3 + r4
                r1 = r1 | r12
                int r1 = r1 * 521
                int r1 = r1 + r3
                r3 = -1132117744(0xffffffffbc854110, float:-0.016266376)
                r3 = r3 | r12
                int r3 = ~r3
                r4 = 36345515(0x22a96ab, float:1.2532867E-37)
                r3 = r3 | r4
                r4 = 1400880895(0x537fbeff, float:1.09842104E12)
                r4 = r55 | r4
                int r4 = ~r4
                r3 = r3 | r4
                int r3 = r3 * 521
                int r3 = r3 + r1
                r1 = r2 & r3
                int r2 = (int) r9
                r3 = 1823717773(0x6cb3b98d, float:1.7381917E27)
                r4 = r3 | r12
                int r4 = ~r4
                r7 = -2108946894(0xffffffff824c0632, float:-1.4989331E-37)
                r4 = r4 | r7
                int r4 = r4 * 305
                r7 = -1704616964(0xffffffff9a659bfc, float:-4.7482093E-23)
                int r4 = r4 + r7
                r3 = r55 | r3
                int r3 = ~r3
                r7 = -1034023113(0xffffffffc25e0f37, float:-55.51486)
                r3 = r3 | r7
                int r3 = r3 * 305
                int r3 = r3 + r4
                r2 = r2 & r3
                r1 = r1 | r2
                if (r1 == 0) goto L_0x071b
                r1 = 5
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r1 = 1
                int[] r3 = new int[r1]
                r4 = 0
                r2[r4] = r3
                int[] r4 = new int[r1]
                r2[r1] = r4
                int[] r7 = new int[r1]
                r1 = 2
                r2[r1] = r7
                r1 = r12 & 80
                int r1 = ~r1
                r7 = r12 | 80
                r1 = r1 & r7
                int[] r3 = (int[]) r3
                r7 = 0
                r3[r7] = r12
                int[] r4 = (int[]) r4
                r4[r7] = r1
                r1 = 4
                r3 = 0
                r2[r1] = r3
                r1 = 3
                r2[r1] = r3
                java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
                long r3 = r1.totalMemory()
                int r1 = (int) r3
                int r3 = ~r1
                r4 = -449853595(0xffffffffe52fc765, float:-5.188077E22)
                r7 = r4 | r3
                int r7 = ~r7
                r8 = -640710412(0xffffffffd9cf88f4, float:-7.3019877E15)
                r9 = r8 | r1
                int r9 = ~r9
                r7 = r7 | r9
                int r7 = r7 * -370
                r9 = 872320031(0x33fe8c1f, float:1.18532846E-7)
                int r7 = r7 + r9
                r3 = r3 | r8
                int r3 = ~r3
                r1 = r1 | r4
                int r1 = ~r1
                r1 = r1 | r3
                r3 = -1055948700(0xffffffffc10f8064, float:-8.968845)
                r1 = r1 | r3
                r3 = -370(0xfffffffffffffe8e, float:NaN)
                r4 = 141004936(0x8679088, float:6.968393E-34)
                int r1 = android.support.v4.media.session.h.k(r1, r3, r7, r4)
                int r3 = com.facetec.sdk.on.c.e()
                int r4 = r1 * 868
                r7 = 13888(0x3640, float:1.9461E-41)
                r8 = r7 & r4
                r4 = r4 | r7
                int r8 = r8 + r4
                int r4 = ~r3
                r7 = -17
                r9 = r7 ^ r4
                r10 = r7 & r4
                r7 = r9 | r10
                int r7 = ~r7
                int r9 = ~r1
                r4 = r4 | r9
                int r4 = ~r4
                r10 = r7 ^ r4
                r4 = r4 & r7
                r4 = r4 | r10
                int r4 = r4 * -867
                int r4 = ~r4
                int r8 = r8 - r4
                r4 = 1
                int r8 = r8 - r4
                int r4 = ~r1
                r7 = -17
                r10 = r7 ^ r4
                r13 = r7 & r4
                r10 = r10 | r13
                int r10 = ~r10
                r13 = r7 ^ r3
                r14 = r7 & r3
                r7 = r13 | r14
                int r7 = ~r7
                r13 = r10 ^ r7
                r7 = r7 & r10
                r7 = r7 | r13
                r10 = r4 ^ r3
                r13 = r4 & r3
                r10 = r10 | r13
                int r10 = ~r10
                r7 = r7 | r10
                int r7 = r7 * -1734
                int r7 = r7 + r8
                r8 = -17
                r4 = r4 | r8
                int r10 = ~r3
                r13 = r4 ^ r10
                r4 = r4 & r10
                r4 = r4 | r13
                int r4 = ~r4
                r1 = r1 | r8
                r1 = r1 | r3
                int r1 = ~r1
                r8 = r4 ^ r1
                r1 = r1 & r4
                r1 = r1 | r8
                r4 = 16
                r8 = r9 ^ 16
                r9 = r9 & r4
                r4 = r8 | r9
                r8 = r4 ^ r3
                r3 = r3 & r4
                r3 = r3 | r8
                int r3 = ~r3
                r1 = r1 | r3
                int r1 = r1 * 867
                r3 = r7 | r1
                r4 = 1
                int r3 = r3 << r4
                r1 = r1 ^ r7
                int r3 = r3 - r1
                int r3 = r3 + r11
                r1 = 13
                int r4 = r3 << 13
                r1 = r3 ^ r4
                r3 = 17
                int r4 = r1 >>> 17
                r3 = r1 & r4
                int r3 = ~r3
                r1 = r1 | r4
                r1 = r1 & r3
                r3 = 5
                int r4 = r1 << 5
                r7 = r1 & r4
                int r7 = ~r7
                r1 = r1 | r4
                r1 = r1 & r7
                r4 = 2
                r7 = r2[r4]
                int[] r7 = (int[]) r7
                r8 = 0
                r7[r8] = r1
                r1 = 1
                r3 = 0
                goto L_0x07c2
            L_0x071b:
                r3 = 5
                r4 = 2
                r8 = 0
                java.lang.Object[] r2 = new java.lang.Object[r3]
                r1 = 1
                int[] r3 = new int[r1]
                r2[r8] = r3
                int[] r7 = new int[r1]
                r2[r1] = r7
                int[] r9 = new int[r1]
                r2[r4] = r9
                int[] r3 = (int[]) r3
                r3[r8] = r12
                int[] r7 = (int[]) r7
                r7[r8] = r12
                r1 = 4
                r3 = 0
                r2[r1] = r3
                r1 = 3
                r2[r1] = r3
                int r1 = android.os.Process.myUid()
                int r3 = ~r1
                r4 = -772032258(0xffffffffd1fbb8fe, float:-1.35142556E11)
                r3 = r3 | r4
                int r3 = ~r3
                int r3 = r3 * 130
                r4 = 1155567387(0x44e08f1b, float:1796.472)
                int r3 = r3 + r4
                r4 = -772032258(0xffffffffd1fbb8fe, float:-1.35142556E11)
                r1 = r1 | r4
                int r1 = ~r1
                r4 = 284690436(0x10f80804, float:9.78311E-29)
                r1 = r1 | r4
                int r1 = r1 * 130
                int r1 = r1 + r3
                int r3 = com.facetec.sdk.qc.AnonymousClass6.a()
                r4 = 370(0x172, float:5.18E-43)
                int r7 = r1 * 370
                int r8 = r11 * 370
                int r4 = -r8
                int r4 = -r4
                r8 = r7 & r4
                r4 = r4 | r7
                int r8 = r8 + r4
                r4 = r1 ^ r11
                r7 = r1 & r11
                r4 = r4 | r7
                int r7 = ~r3
                r4 = r4 | r7
                r9 = -369(0xfffffffffffffe8f, float:NaN)
                int r4 = r4 * -369
                int r4 = r4 + r8
                int r8 = ~r1
                int r10 = ~r3
                r8 = r8 | r10
                int r8 = ~r8
                r10 = r11 ^ r8
                r8 = r8 & r11
                r8 = r8 | r10
                int r8 = r8 * -369
                int r8 = ~r8
                int r4 = r4 - r8
                r8 = 1
                int r4 = r4 - r8
                int r8 = ~r11
                r9 = r8 ^ r1
                r8 = r8 & r1
                r8 = r8 | r9
                int r8 = ~r8
                r9 = r1 ^ r3
                r3 = r3 & r1
                r3 = r3 | r9
                int r3 = ~r3
                r3 = r3 | r8
                int r1 = ~r1
                r8 = r1 ^ r7
                r1 = r1 & r7
                r1 = r1 | r8
                r1 = r1 | r11
                int r1 = ~r1
                r7 = r3 ^ r1
                r1 = r1 & r3
                r1 = r1 | r7
                int r1 = r1 * 369
                int r1 = -r1
                int r1 = -r1
                r3 = r4 | r1
                r7 = 1
                int r3 = r3 << r7
                r1 = r1 ^ r4
                int r3 = r3 - r1
                r1 = 13
                int r4 = r3 << 13
                int r1 = ~r4
                r1 = r1 & r3
                int r3 = ~r3
                r3 = r3 & r4
                r1 = r1 | r3
                r3 = 17
                int r4 = r1 >>> 17
                r1 = r1 ^ r4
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
                r1 = 1
            L_0x07c2:
                r4 = r2[r1]
                int[] r4 = (int[]) r4
                r1 = r4[r3]
                if (r1 == r12) goto L_0x07cb
                return r2
            L_0x07cb:
                r1 = 22
                int[] r1 = new int[r1]
                r1 = {-465313110, -233640087, -139959224, 1804120469, -1048333358, 1789898564, -1108321722, -1236556773, 198690117, -413409493, 1513784313, 1429474625, -311984542, 1142512954, 342771145, 1896833318, 539500972, 705764203, -1516581216, -1946674967, -307037096, -929186025} // fill-array
                int r2 = android.view.ViewConfiguration.getScrollBarFadeDuration()
                r3 = 16
                int r2 = r2 >> r3
                int r2 = -r2
                int r3 = com.facetec.sdk.qc.AnonymousClass6.a()
                int r4 = r2 * 483
                int r4 = r4 + 10164
                int r7 = ~r2
                r8 = r7 ^ -43
                r9 = r7 & -43
                r8 = r8 | r9
                int r8 = ~r8
                int r3 = ~r3
                r9 = r7 ^ r3
                r7 = r7 & r3
                r7 = r7 | r9
                int r7 = ~r7
                r9 = r8 ^ r7
                r7 = r7 & r8
                r7 = r7 | r9
                int r7 = r7 * -241
                int r7 = r7 + r4
                r4 = 42
                r8 = r2 | 42
                int r8 = r8 * -482
                int r8 = r8 + r7
                r4 = -43
                r7 = r4 ^ r2
                r4 = r4 & r2
                r4 = r4 | r7
                int r4 = ~r4
                int r2 = ~r2
                r7 = r2 ^ r3
                r2 = r2 & r3
                r2 = r2 | r7
                r3 = 42
                r7 = r2 ^ 42
                r2 = r2 & r3
                r2 = r2 | r7
                int r2 = ~r2
                r3 = r4 ^ r2
                r2 = r2 & r4
                r2 = r2 | r3
                int r2 = r2 * 241
                r3 = r8 | r2
                r4 = 1
                int r3 = r3 << r4
                r2 = r2 ^ r8
                int r3 = r3 - r2
                java.lang.Object[] r2 = new java.lang.Object[r4]
                c(r1, r3, r2)
                r1 = 0
                r2 = r2[r1]
                java.lang.String r2 = (java.lang.String) r2
                java.lang.Object[] r3 = new java.lang.Object[r4]     // Catch:{ all -> 0x00c3 }
                r3[r1] = r2     // Catch:{ all -> 0x00c3 }
                r1 = 649460466(0x26b5faf2, float:1.2627417E-15)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x00c3 }
                if (r1 != 0) goto L_0x0873
                int r1 = android.view.ViewConfiguration.getWindowTouchSlop()     // Catch:{ all -> 0x00c3 }
                r2 = 8
                int r1 = r1 >> r2
                r2 = 23
                int r13 = r1 + 23
                java.lang.String r1 = ""
                int r1 = android.view.MotionEvent.axisFromString(r1)     // Catch:{ all -> 0x00c3 }
                int r1 = r1 + 24220
                char r14 = (char) r1     // Catch:{ all -> 0x00c3 }
                long r1 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x00c3 }
                int r4 = (r1 > r26 ? 1 : (r1 == r26 ? 0 : -1))
                int r15 = r4 + 2018
                r1 = 0
                byte r2 = (byte) r1     // Catch:{ all -> 0x00c3 }
                byte r4 = (byte) r2     // Catch:{ all -> 0x00c3 }
                r7 = 2
                int r8 = r4 + 2
                byte r7 = (byte) r8     // Catch:{ all -> 0x00c3 }
                r8 = 1
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x00c3 }
                f(r2, r4, r7, r9)     // Catch:{ all -> 0x00c3 }
                r2 = r9[r1]     // Catch:{ all -> 0x00c3 }
                r18 = r2
                java.lang.String r18 = (java.lang.String) r18     // Catch:{ all -> 0x00c3 }
                java.lang.Class[] r2 = new java.lang.Class[r8]     // Catch:{ all -> 0x00c3 }
                java.lang.Class<java.lang.String> r4 = java.lang.String.class
                r2[r1] = r4     // Catch:{ all -> 0x00c3 }
                r16 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                r17 = 0
                r19 = r2
                java.lang.Object r1 = com.facetec.sdk.jf.c(r13, r14, r15, r16, r17, r18, r19)     // Catch:{ all -> 0x00c3 }
            L_0x0873:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x00c3 }
                r2 = 0
                java.lang.Object r1 = r1.invoke(r2, r3)     // Catch:{ all -> 0x00c3 }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x00c3 }
                long r1 = r1.longValue()     // Catch:{ all -> 0x00c3 }
                r3 = -101817050(0xfffffffff9ee6526, float:-1.5472727E35)
                long r3 = (long) r3
                long r7 = android.os.SystemClock.uptimeMillis()
                int r8 = (int) r7
                r7 = -381(0xfffffffffffffe83, float:NaN)
                long r9 = (long) r7
                long r9 = r9 * r3
                r7 = 192(0xc0, float:2.69E-43)
                long r13 = (long) r7
                long r13 = r13 * r1
                long r13 = r13 + r9
                r7 = -191(0xffffffffffffff41, float:NaN)
                long r9 = (long) r7
                long r15 = r3 ^ r5
                long r9 = r9 * r15
                long r9 = r9 + r13
                r7 = 191(0xbf, float:2.68E-43)
                long r13 = (long) r7
                long r7 = (long) r8
                long r17 = r1 | r7
                long r17 = r17 ^ r5
                long r3 = r3 | r17
                long r3 = r3 * r13
                long r3 = r3 + r9
                long r9 = r15 | r1
                long r9 = r9 ^ r5
                long r7 = r7 ^ r5
                long r1 = r1 | r7
                long r1 = r1 ^ r5
                long r1 = r1 | r9
                long r13 = r13 * r1
                long r13 = r13 + r3
                r1 = -764683930(0xffffffffd26bd966, float:-2.53241164E11)
                long r1 = (long) r1
                long r13 = r13 + r1
                long r1 = r13 >> r28
                int r2 = (int) r1
                r1 = -1481790926(0xffffffffa7adaa32, float:-4.820167E-15)
                r1 = r1 | r12
                int r1 = ~r1
                r3 = 2130378735(0x7efaffef, float:1.6681794E38)
                r3 = r55 | r3
                int r3 = ~r3
                r1 = r1 | r3
                r3 = 497(0x1f1, float:6.96E-43)
                int r1 = r1 * 497
                r3 = 2110953885(0x7dd2999d, float:3.4991936E37)
                int r1 = r1 + r3
                r3 = -2085814222(0xffffffff83ad0032, float:-1.0168071E-36)
                r3 = r3 | r55
                int r3 = ~r3
                r4 = 604023296(0x2400aa00, float:2.789957E-17)
                r3 = r3 | r4
                r4 = 2130378735(0x7efaffef, float:1.6681794E38)
                r4 = r4 | r12
                int r4 = ~r4
                r3 = r3 | r4
                r4 = 497(0x1f1, float:6.96E-43)
                int r3 = r3 * 497
                int r3 = r3 + r1
                r1 = r2 & r3
                int r2 = (int) r13
                r3 = 292712331(0x11726f8b, float:1.9124806E-28)
                r4 = r3 | r12
                int r4 = ~r4
                r5 = -1433923488(0xffffffffaa881060, float:-2.4169815E-13)
                r4 = r4 | r5
                int r4 = r4 * 345
                r5 = 484646344(0x1ce31dc8, float:1.5029298E-21)
                int r4 = r4 + r5
                r3 = r3 | r55
                int r3 = ~r3
                r5 = 289409409(0x11400981, float:1.5149058E-28)
                r3 = r3 | r5
                int r3 = r3 * 345
                int r3 = r3 + r4
                r4 = 1433923487(0x5577ef9f, float:1.70380336E13)
                r4 = r4 | r12
                int r4 = ~r4
                int r4 = r4 * 345
                int r4 = r4 + r3
                r2 = r2 & r4
                r1 = r1 | r2
                if (r1 == 0) goto L_0x09b7
                r1 = 5
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r1 = 1
                int[] r3 = new int[r1]
                r4 = 0
                r2[r4] = r3
                int[] r5 = new int[r1]
                r2[r1] = r5
                int[] r6 = new int[r1]
                r1 = 2
                r2[r1] = r6
                r1 = r12 & -91
                r6 = r55 & 90
                r1 = r1 | r6
                int[] r3 = (int[]) r3
                r3[r4] = r12
                int[] r5 = (int[]) r5
                r5[r4] = r1
                r1 = 4
                r3 = 0
                r2[r1] = r3
                r1 = 3
                r2[r1] = r3
                int r1 = android.os.Process.myUid()
                int r1 = ~r1
                r3 = -406339649(0xffffffffe7c7bfbf, float:-1.886576E24)
                r3 = r3 | r1
                int r3 = r3 * 494
                r4 = -206549185(0xfffffffff3b04f3f, float:-2.7937364E31)
                int r3 = r3 + r4
                r4 = 650591167(0x26c73bbf, float:1.3824593E-15)
                r1 = r1 | r4
                int r1 = ~r1
                r4 = -1023297626(0xffffffffc301b7a6, float:-129.71738)
                r1 = r1 | r4
                int r1 = r1 * 494
                int r1 = r1 + r3
                int r3 = com.facetec.sdk.gd.a.AnonymousClass5.b()
                int r4 = r1 * 371
                r5 = 5936(0x1730, float:8.318E-42)
                r6 = r5 & r4
                r4 = r4 | r5
                int r6 = r6 + r4
                int r4 = ~r1
                int r5 = ~r3
                r7 = r4 ^ r5
                r8 = r4 & r5
                r7 = r7 | r8
                int r7 = ~r7
                r8 = -17
                r9 = r8 ^ r3
                r10 = r8 & r3
                r8 = r9 | r10
                int r8 = ~r8
                r9 = r7 ^ r8
                r7 = r7 & r8
                r7 = r7 | r9
                int r7 = r7 * -370
                int r7 = -r7
                int r7 = -r7
                r8 = r6 | r7
                r9 = 1
                int r8 = r8 << r9
                r6 = r6 ^ r7
                int r8 = r8 - r6
                r6 = -17
                r5 = r5 | r6
                int r5 = ~r5
                r6 = r4 ^ r3
                r3 = r3 & r4
                r3 = r3 | r6
                int r3 = ~r3
                r4 = r5 ^ r3
                r3 = r3 & r5
                r3 = r3 | r4
                r4 = 16
                r1 = r1 | r4
                int r4 = ~r1
                r3 = r3 | r4
                int r3 = r3 * -370
                int r3 = -r3
                int r3 = -r3
                r4 = r8 | r3
                r5 = 1
                int r4 = r4 << r5
                r3 = r3 ^ r8
                int r4 = r4 - r3
                int r1 = ~r1
                r3 = 370(0x172, float:5.18E-43)
                int r1 = android.support.v4.media.session.h.k(r1, r3, r4, r11)
                r3 = 13
                int r3 = r1 << 13
                int r4 = ~r3
                r4 = r4 & r1
                int r1 = ~r1
                r1 = r1 & r3
                r1 = r1 | r4
                r3 = 17
                int r3 = r1 >>> 17
                r1 = r1 ^ r3
                r3 = 5
                int r3 = r1 << 5
                r1 = r1 ^ r3
                r4 = 2
                r3 = r2[r4]
                int[] r3 = (int[]) r3
                r5 = 0
                r3[r5] = r1
                return r2
            L_0x09b7:
                r3 = 5
                r4 = 2
                r5 = 0
                java.lang.Object[] r1 = new java.lang.Object[r3]
                r2 = 1
                int[] r3 = new int[r2]
                r1[r5] = r3
                int[] r6 = new int[r2]
                r1[r2] = r6
                int[] r7 = new int[r2]
                r1[r4] = r7
                int[] r3 = (int[]) r3
                r3[r5] = r12
                int[] r6 = (int[]) r6
                r6[r5] = r12
                r2 = 4
                r3 = 0
                r1[r2] = r3
                r2 = 3
                r1[r2] = r3
                java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
                long r2 = r2.totalMemory()
                int r3 = (int) r2
                r2 = -207194499(0xfffffffff3a6767d, float:-2.637709E31)
                r2 = r2 | r3
                int r2 = ~r2
                r4 = -883369508(0xffffffffcb58d9dc, float:-1.4211548E7)
                r2 = r2 | r4
                int r2 = r2 * -318
                r5 = 815275943(0x30981fa7, float:1.1068452E-9)
                int r2 = r2 + r5
                r4 = r4 | r3
                int r4 = ~r4
                int r5 = ~r3
                r6 = 1023389603(0x3cffafa3, float:0.03121168)
                r6 = r6 | r5
                int r6 = ~r6
                r4 = r4 | r6
                int r4 = r4 * 318
                int r4 = r4 + r2
                r2 = -816195106(0xffffffffcf59d9de, float:-3.65493402E9)
                r2 = r2 | r5
                int r2 = ~r2
                r5 = 1023389603(0x3cffafa3, float:0.03121168)
                r3 = r3 | r5
                int r3 = ~r3
                r2 = r2 | r3
                int r2 = r2 * 318
                int r2 = r2 + r4
                int r3 = com.facetec.sdk.rk.a()
                int r4 = r2 * -721
                int r5 = ~r3
                int r6 = ~r2
                r7 = -1
                r7 = r7 ^ r6
                r7 = r7 | r6
                int r7 = ~r7
                r8 = r5 ^ r7
                r5 = r5 & r7
                r5 = r5 | r8
                int r7 = ~r2
                r8 = r5 ^ r7
                r5 = r5 & r7
                r5 = r5 | r8
                int r5 = r5 * 1444
                int r5 = -r5
                int r5 = -r5
                int r5 = ~r5
                int r4 = r4 - r5
                r5 = 1
                int r4 = r4 - r5
                int r5 = ~r3
                r8 = r7 ^ r5
                r5 = r5 & r7
                r5 = r5 | r8
                r2 = r2 | r3
                int r2 = ~r2
                r3 = r5 ^ r2
                r2 = r2 & r5
                r2 = r2 | r3
                int r2 = r2 * -1444
                r3 = r4 ^ r2
                r2 = r2 & r4
                r4 = 1
                int r2 = r2 << r4
                int r3 = r3 + r2
                int r2 = ~r6
                int r2 = r2 * 722
                r5 = r3 ^ r2
                r2 = r2 & r3
                int r2 = r2 << r4
                int r5 = r5 + r2
                int r2 = -r5
                int r2 = -r2
                r3 = r11 ^ r2
                r2 = r2 & r11
                int r2 = r2 << r4
                int r3 = r3 + r2
                r2 = 13
                int r2 = r3 << 13
                int r4 = ~r2
                r4 = r4 & r3
                int r3 = ~r3
                r2 = r2 & r3
                r2 = r2 | r4
                r3 = 17
                int r3 = r2 >>> 17
                r2 = r2 ^ r3
                r3 = 5
                int r3 = r2 << 5
                int r4 = ~r3
                r4 = r4 & r2
                int r2 = ~r2
                r2 = r2 & r3
                r2 = r2 | r4
                r3 = 2
                r3 = r1[r3]
                int[] r3 = (int[]) r3
                r4 = 0
                r3[r4] = r2
                return r1
            L_0x0a68:
                r12 = r2
                r11 = r3
                r2 = 12
                int[] r3 = new int[r2]     // Catch:{ all -> 0x24e9 }
                r3 = {-102484248, -591729598, 524633732, 2071545422, -571334878, -1442894886, -1221172133, -556326666, 792878218, 1527909320, 1939830225, -1074507712} // fill-array     // Catch:{ all -> 0x24e9 }
                java.lang.String r2 = ""
                java.lang.String r5 = ""
                int r2 = android.text.TextUtils.indexOf(r2, r5)     // Catch:{ all -> 0x24e9 }
                r5 = 23
                int r2 = r2 + r5
                r5 = 1
                java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x24e9 }
                c(r3, r2, r6)     // Catch:{ all -> 0x24e9 }
                r2 = 0
                r3 = r6[r2]     // Catch:{ all -> 0x24e9 }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x24e9 }
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x24e9 }
                r5 = 8
                int[] r6 = new int[r5]     // Catch:{ all -> 0x24e9 }
                r6 = {1473631255, -2129876317, -534639510, 494766488, -1454453410, -887000300, 1854468731, -885148083} // fill-array     // Catch:{ all -> 0x24e9 }
                int r5 = android.graphics.Color.blue(r2)     // Catch:{ all -> 0x24e9 }
                int r2 = -r5
                r5 = 370(0x172, float:5.18E-43)
                int r5 = r2 * 370
                r8 = r5 | 5180(0x143c, float:7.259E-42)
                r13 = 1
                int r8 = r8 << r13
                r5 = r5 ^ 5180(0x143c, float:7.259E-42)
                int r8 = r8 - r5
                r5 = 14
                r13 = r2 ^ 14
                r15 = r2 & 14
                r13 = r13 | r15
                int r15 = ~r12     // Catch:{ all -> 0x24e9 }
                r13 = r13 | r15
                r14 = -369(0xfffffffffffffe8f, float:NaN)
                int r13 = r13 * -369
                int r13 = r13 + r8
                int r8 = ~r2     // Catch:{ all -> 0x24e9 }
                r18 = r8 ^ r15
                r8 = r8 & r15
                r8 = r18 | r8
                int r8 = ~r8     // Catch:{ all -> 0x24e9 }
                r8 = r8 | r5
                int r8 = r8 * -369
                int r5 = ~r8     // Catch:{ all -> 0x24e9 }
                int r13 = r13 - r5
                r5 = 1
                int r13 = r13 - r5
                r5 = -15
                r8 = r5 ^ r2
                r5 = r5 & r2
                r5 = r5 | r8
                int r5 = ~r5     // Catch:{ all -> 0x24e9 }
                r8 = r2 ^ r12
                r14 = r2 & r12
                r8 = r8 | r14
                int r8 = ~r8     // Catch:{ all -> 0x24e9 }
                r14 = r5 ^ r8
                r5 = r5 & r8
                r5 = r5 | r14
                int r2 = ~r2     // Catch:{ all -> 0x24e9 }
                int r8 = ~r12     // Catch:{ all -> 0x24e9 }
                r2 = r2 | r8
                r14 = 14
                r23 = r2 ^ 14
                r2 = r2 & r14
                r2 = r23 | r2
                int r2 = ~r2     // Catch:{ all -> 0x24e9 }
                r14 = r5 ^ r2
                r2 = r2 & r5
                r2 = r2 | r14
                int r2 = r2 * 369
                int r2 = -r2
                int r2 = -r2
                int r2 = ~r2     // Catch:{ all -> 0x24e9 }
                int r13 = r13 - r2
                r2 = 1
                int r13 = r13 - r2
                java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ all -> 0x24e9 }
                c(r6, r13, r5)     // Catch:{ all -> 0x24e9 }
                r2 = 0
                r5 = r5[r2]     // Catch:{ all -> 0x24e9 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x24e9 }
                r2 = 0
                java.lang.reflect.Method r3 = r3.getMethod(r5, r2)     // Catch:{ all -> 0x24e9 }
                java.lang.Object r3 = r3.invoke(r1, r2)     // Catch:{ all -> 0x24e9 }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x24e9 }
                r2 = 12
                int[] r5 = new int[r2]     // Catch:{ all -> 0x24e9 }
                r5 = {-102484248, -591729598, 524633732, 2071545422, -571334878, -1442894886, -1221172133, -556326666, 792878218, 1527909320, 1939830225, -1074507712} // fill-array     // Catch:{ all -> 0x24e9 }
                int r2 = android.view.ViewConfiguration.getMaximumFlingVelocity()     // Catch:{ all -> 0x24e9 }
                r6 = 16
                int r2 = r2 >> r6
                int r2 = -r2
                r6 = r2 & 23
                r13 = 23
                r2 = r2 | r13
                int r6 = r6 + r2
                r2 = 1
                java.lang.Object[] r13 = new java.lang.Object[r2]     // Catch:{ all -> 0x24e9 }
                c(r5, r6, r13)     // Catch:{ all -> 0x24e9 }
                r2 = 0
                r5 = r13[r2]     // Catch:{ all -> 0x24e9 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x24e9 }
                java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ all -> 0x24e9 }
                r6 = 10
                int[] r6 = new int[r6]     // Catch:{ all -> 0x24e9 }
                r6 = {2087914044, 748928810, -1972958467, 1252561034, -825992175, -2127033304, 1579397783, -1725322746, 1242949961, 1280351639} // fill-array     // Catch:{ all -> 0x24e9 }
                int r13 = android.graphics.Color.green(r2)     // Catch:{ all -> 0x24e9 }
                int r2 = -r13
                int r2 = -r2
                r13 = r2 & 18
                r2 = r2 | 18
                int r13 = r13 + r2
                r2 = 1
                java.lang.Object[] r14 = new java.lang.Object[r2]     // Catch:{ all -> 0x24e9 }
                c(r6, r13, r14)     // Catch:{ all -> 0x24e9 }
                r2 = 0
                r6 = r14[r2]     // Catch:{ all -> 0x24e9 }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x24e9 }
                r2 = 0
                java.lang.reflect.Method r5 = r5.getMethod(r6, r2)     // Catch:{ all -> 0x24e9 }
                java.lang.Object r5 = r5.invoke(r1, r2)     // Catch:{ all -> 0x24e9 }
                java.lang.Object r2 = android.support.v4.media.session.h.l(r5, r10, r7)
                java.lang.String r2 = (java.lang.String) r2
                int r2 = r2.indexOf(r3)
                if (r2 <= 0) goto L_0x1738
                java.lang.Object r3 = android.support.v4.media.session.h.l(r5, r10, r7)
                java.lang.String r3 = (java.lang.String) r3
                int r6 = r3.length()
                r13 = 16
                if (r6 < r13) goto L_0x0db6
                r6 = 0
            L_0x0b60:
                int r13 = r3.length()
                int r14 = com.facetec.sdk.qc.AnonymousClass6.a()
                int r9 = r13 * -496
                int r9 = r9 + 7936
                r25 = r8
                int r8 = ~r13
                r36 = 15
                r37 = r36 ^ r8
                r36 = r36 & r8
                r1 = r37 | r36
                int r1 = ~r1
                r36 = r4
                r4 = 497(0x1f1, float:6.96E-43)
                int r1 = r1 * 497
                int r1 = ~r1
                int r9 = r9 - r1
                r1 = 1
                int r9 = r9 - r1
                r1 = 15
                r4 = r1 ^ r8
                r1 = r1 & r8
                r1 = r1 | r4
                r1 = r1 | r14
                int r1 = ~r1
                int r4 = ~r13
                int r8 = ~r14
                r37 = r4 ^ r8
                r8 = r8 & r4
                r8 = r37 | r8
                r37 = r8 ^ -16
                r8 = r8 & -16
                r8 = r37 | r8
                int r8 = ~r8
                r1 = r1 | r8
                r8 = 497(0x1f1, float:6.96E-43)
                int r1 = r1 * 497
                r8 = r9 | r1
                r34 = 1
                int r8 = r8 << 1
                r1 = r1 ^ r9
                int r8 = r8 - r1
                int r1 = ~r14
                r9 = 15
                r37 = r9 ^ r1
                r1 = r1 & r9
                r1 = r37 | r1
                int r1 = ~r1
                r37 = r9 ^ r13
                r9 = r9 & r13
                r9 = r37 | r9
                int r9 = ~r9
                r13 = r1 ^ r9
                r1 = r1 & r9
                r1 = r1 | r13
                r9 = r4 ^ -16
                r4 = r4 & -16
                r4 = r4 | r9
                r4 = r4 | r14
                int r4 = ~r4
                r9 = r1 ^ r4
                r1 = r1 & r4
                r1 = r1 | r9
                r4 = 497(0x1f1, float:6.96E-43)
                int r1 = r1 * 497
                r4 = r8 | r1
                r9 = 1
                int r4 = r4 << r9
                r1 = r1 ^ r8
                int r4 = r4 - r1
                if (r6 > r4) goto L_0x0db1
                r1 = 16
                r4 = r6 ^ 16
                r8 = r6 & 16
                int r1 = r8 << 1
                int r4 = r4 + r1
                java.lang.String r1 = r3.substring(r6, r4)
                r4 = 2
                java.lang.Object[] r8 = new java.lang.Object[r4]     // Catch:{ all -> 0x00c3 }
                r4 = 931995(0xe389b, float:1.306003E-39)
                java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch:{ all -> 0x00c3 }
                r8[r9] = r4     // Catch:{ all -> 0x00c3 }
                r4 = 0
                r8[r4] = r1     // Catch:{ all -> 0x00c3 }
                r1 = 507135941(0x1e3a47c5, float:9.8616E-21)
                java.lang.Object r1 = com.facetec.sdk.jf.c((int) r1)     // Catch:{ all -> 0x00c3 }
                if (r1 != 0) goto L_0x0c3c
                java.lang.String r1 = ""
                int r1 = android.os.Process.getGidForName(r1)     // Catch:{ all -> 0x00c3 }
                int r37 = r1 + 25
                java.lang.String r1 = ""
                r4 = 0
                int r1 = android.text.TextUtils.getOffsetBefore(r1, r4)     // Catch:{ all -> 0x00c3 }
                char r1 = (char) r1     // Catch:{ all -> 0x00c3 }
                long r13 = android.widget.ExpandableListView.getPackedPositionForChild(r4, r4)     // Catch:{ all -> 0x00c3 }
                int r9 = (r13 > r26 ? 1 : (r13 == r26 ? 0 : -1))
                int r9 = 688 - r9
                byte r13 = (byte) r4     // Catch:{ all -> 0x00c3 }
                byte r14 = (byte) r13     // Catch:{ all -> 0x00c3 }
                byte r4 = (byte) r14     // Catch:{ all -> 0x00c3 }
                r45 = r2
                r44 = r3
                r3 = 1
                java.lang.Object[] r2 = new java.lang.Object[r3]     // Catch:{ all -> 0x00c3 }
                f(r13, r14, r4, r2)     // Catch:{ all -> 0x00c3 }
                r3 = 0
                r2 = r2[r3]     // Catch:{ all -> 0x00c3 }
                r42 = r2
                java.lang.String r42 = (java.lang.String) r42     // Catch:{ all -> 0x00c3 }
                r2 = 2
                java.lang.Class[] r4 = new java.lang.Class[r2]     // Catch:{ all -> 0x00c3 }
                java.lang.Class<java.lang.String> r2 = java.lang.String.class
                r4[r3] = r2     // Catch:{ all -> 0x00c3 }
                java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00c3 }
                r3 = 1
                r4[r3] = r2     // Catch:{ all -> 0x00c3 }
                r40 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                r41 = 0
                r38 = r1
                r39 = r9
                r43 = r4
                java.lang.Object r1 = com.facetec.sdk.jf.c(r37, r38, r39, r40, r41, r42, r43)     // Catch:{ all -> 0x00c3 }
                goto L_0x0c40
            L_0x0c3c:
                r45 = r2
                r44 = r3
            L_0x0c40:
                java.lang.reflect.Method r1 = (java.lang.reflect.Method) r1     // Catch:{ all -> 0x00c3 }
                r2 = 0
                java.lang.Object r1 = r1.invoke(r2, r8)     // Catch:{ all -> 0x00c3 }
                java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x00c3 }
                long r1 = r1.longValue()     // Catch:{ all -> 0x00c3 }
                r3 = 1260330197(0x4b1f1cd5, float:1.0427605E7)
                long r3 = (long) r3
                r8 = 1147648765(0x4467bafd, float:926.9217)
                int r8 = android.support.v4.media.session.h.i(r8)
                r9 = -589(0xfffffffffffffdb3, float:NaN)
                long r13 = (long) r9
                long r13 = r13 * r3
                r9 = 591(0x24f, float:8.28E-43)
                r37 = r5
                r38 = r6
                long r5 = (long) r9
                long r5 = r5 * r1
                long r5 = r5 + r13
                r9 = 590(0x24e, float:8.27E-43)
                long r13 = (long) r9
                r39 = r10
                r9 = -1
                long r10 = (long) r9
                long r40 = r1 ^ r10
                long r8 = (long) r8
                long r42 = r8 ^ r10
                long r46 = r40 | r42
                long r46 = r46 ^ r10
                long r40 = r40 | r3
                long r40 = r40 ^ r10
                long r40 = r46 | r40
                long r46 = r42 | r3
                long r46 = r46 ^ r10
                long r40 = r40 | r46
                long r3 = r3 ^ r10
                long r46 = r3 | r1
                long r8 = r46 | r8
                long r8 = r8 ^ r10
                long r8 = r40 | r8
                long r8 = r8 * r13
                long r8 = r8 + r5
                r5 = -1180(0xfffffffffffffb64, float:NaN)
                long r5 = (long) r5
                long r5 = r5 * r40
                long r5 = r5 + r8
                long r3 = r3 | r42
                long r3 = r3 ^ r10
                long r1 = r42 | r1
                long r1 = r1 ^ r10
                long r1 = r1 | r3
                long r13 = r13 * r1
                long r13 = r13 + r5
                r1 = 377317350(0x167d67e6, float:2.0469962E-25)
                long r1 = (long) r1
                long r13 = r13 + r1
                long r1 = r13 >> r28
                int r2 = (int) r1
                r1 = 1064534586(0x3f73823a, float:0.95120585)
                r3 = r1 | r15
                int r3 = ~r3
                r4 = -1793206299(0xffffffff951dd7e5, float:-3.1876208E-26)
                r3 = r3 | r4
                int r3 = r3 * -602
                r5 = 1661462221(0x6307e6cd, float:2.5069414E21)
                int r3 = r3 + r5
                r1 = r1 | r12
                int r1 = ~r1
                r5 = -2146675259(0xffffffff800c55c5, float:-1.132794E-39)
                r1 = r1 | r5
                r5 = -711065627(0xffffffffd59dffe5, float:-2.1715298E13)
                r5 = r5 | r15
                int r5 = ~r5
                r1 = r1 | r5
                int r1 = r1 * -301
                int r1 = r1 + r3
                r3 = r15 | r4
                int r3 = ~r3
                int r3 = r3 * 301
                int r3 = r3 + r1
                r1 = r2 & r3
                int r2 = (int) r13
                java.lang.Runtime r3 = java.lang.Runtime.getRuntime()
                long r3 = r3.maxMemory()
                int r4 = (int) r3
                int r3 = ~r4
                r4 = -1309091416(0xffffffffb1f8d9a8, float:-7.2424946E-9)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = -128134995(0xfffffffff85cd0ad, float:-1.7914652E34)
                r6 = r5 | r4
                int r6 = r6 * 764
                r8 = 1661055773(0x6301b31d, float:2.3925365E21)
                int r6 = r6 + r8
                r3 = r3 | r5
                int r3 = ~r3
                r5 = 27265280(0x1a00900, float:5.878763E-38)
                r3 = r3 | r5
                int r3 = r3 * -1528
                int r3 = r3 + r6
                r5 = 1235486981(0x49a40905, float:1343776.6)
                r4 = r4 | r5
                int r4 = r4 * 764
                int r4 = r4 + r3
                r2 = r2 & r4
                r3 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r3
                r2 = -725904754(0xffffffffd4bb928e, float:-6.4449413E12)
                if (r1 != r2) goto L_0x0d99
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
                r5 = r12 ^ 20
                r3 = r37
                r10 = r39
                java.lang.Object r3 = android.support.v4.media.session.h.l(r3, r10, r7)
                java.lang.String r3 = (java.lang.String) r3
                r6 = r2[r4]
                int[] r6 = (int[]) r6
                r6[r4] = r12
                r6 = r2[r1]
                int[] r6 = (int[]) r6
                r6[r4] = r5
                r1 = 4
                r4 = 0
                r2[r1] = r4
                r1 = 3
                r2[r1] = r3
                r1 = -1086693604(0xffffffffbf3a5f1c, float:-0.72801375)
                r1 = r1 | r15
                int r1 = ~r1
                r3 = 1086627873(0x40c4a021, float:6.144547)
                r1 = r1 | r3
                r3 = 3870402(0x3b0ec2, float:5.423588E-39)
                r3 = r3 | r15
                int r3 = ~r3
                r1 = r1 | r3
                r3 = -3804673(0xffffffffffc5f1ff, float:NaN)
                r3 = r3 | r12
                int r3 = ~r3
                r3 = r3 | r1
                r4 = 590(0x24e, float:8.27E-43)
                int r3 = r3 * 590
                r4 = 6125491(0x5d77b3, float:8.583641E-39)
                int r3 = r3 + r4
                int r1 = r1 * -1180
                int r1 = r1 + r3
                r3 = -3870403(0xffffffffffc4f13d, float:NaN)
                r3 = r3 | r15
                int r3 = ~r3
                r4 = 1086693603(0x40c5a0e3, float:6.1758895)
                r4 = r4 | r15
                int r4 = ~r4
                r3 = r3 | r4
                r4 = 16
                r5 = 590(0x24e, float:8.27E-43)
                int r1 = android.support.v4.media.session.h.k(r3, r5, r1, r4)
                int r1 = -r1
                int r1 = -r1
                r4 = r58
                r3 = r4 & r1
                r1 = r1 | r4
                int r3 = r3 + r1
                r1 = 13
                int r5 = r3 << 13
                r1 = r3 & r5
                int r1 = ~r1
                r3 = r3 | r5
                r1 = r1 & r3
                r3 = 17
                int r5 = r1 >>> 17
                r3 = r1 & r5
                int r3 = ~r3
                r1 = r1 | r5
                r1 = r1 & r3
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
                r1 = r4
                r7 = r12
                r37 = r15
            L_0x0d96:
                r4 = 1
                goto L_0x17a6
            L_0x0d99:
                r4 = r58
                r3 = r37
                r10 = r39
                r1 = 1
                int r6 = r38 + 1
                r1 = r55
                r5 = r3
                r11 = r4
                r8 = r25
                r4 = r36
                r3 = r44
                r2 = r45
                r9 = 6
                goto L_0x0b60
            L_0x0db1:
                r45 = r2
                r3 = r5
            L_0x0db4:
                r4 = r11
                goto L_0x0dbe
            L_0x0db6:
                r45 = r2
                r36 = r4
                r3 = r5
                r25 = r8
                goto L_0x0db4
            L_0x0dbe:
                java.lang.Object r1 = android.support.v4.media.session.h.l(r3, r10, r7)
                java.lang.String r1 = (java.lang.String) r1
                int r2 = r1.length()
                r5 = 6
                if (r2 < r5) goto L_0x1004
                r2 = 0
            L_0x0dcc:
                int r5 = r1.length()
                int r6 = r5 * -932
                int r6 = -r6
                int r6 = -r6
                r8 = -5604(0xffffffffffffea1c, float:NaN)
                r9 = r8 ^ r6
                r6 = r6 & r8
                r8 = 1
                int r6 = r6 << r8
                int r9 = r9 + r6
                int r6 = ~r5
                r8 = 5
                r11 = r8 ^ r15
                r13 = r8 & r15
                r8 = r11 | r13
                int r8 = ~r8
                r8 = r8 | r6
                int r8 = r8 * -933
                r11 = r9 ^ r8
                r8 = r8 & r9
                r9 = 1
                int r8 = r8 << r9
                int r11 = r11 + r8
                int r8 = ~r5
                r9 = r8 ^ r15
                r8 = r8 & r15
                r8 = r8 | r9
                int r8 = ~r8
                r9 = r6 ^ -6
                r13 = -6
                r6 = r6 & r13
                r6 = r6 | r9
                int r6 = ~r6
                r6 = r6 | r8
                int r6 = r6 * 933
                int r6 = r6 + r11
                r8 = r13 ^ r5
                r5 = r5 & r13
                r5 = r5 | r8
                int r5 = ~r5
                int r5 = r5 * 933
                int r5 = r5 + r6
                if (r2 > r5) goto L_0x1004
                int r5 = r2 * -163
                int r5 = ~r5
                int r5 = 989 - r5
                r6 = r15 ^ r2
                r8 = r15 & r2
                r6 = r6 | r8
                int r6 = ~r6
                r8 = 6
                r9 = r6 ^ 6
                r6 = r6 & r8
                r6 = r6 | r9
                int r6 = r6 * -328
                r9 = r5 ^ r6
                r5 = r5 & r6
                r6 = 1
                int r5 = r5 << r6
                int r9 = r9 + r5
                r5 = r12 | 6
                r8 = 164(0xa4, float:2.3E-43)
                int r5 = r5 * 164
                int r5 = ~r5
                int r9 = r9 - r5
                int r9 = r9 - r6
                int r5 = ~r2
                r6 = -7
                r6 = r6 | r5
                int r6 = ~r6
                r5 = r5 | r12
                int r5 = ~r5
                r8 = r6 ^ r5
                r5 = r5 & r6
                r5 = r5 | r8
                r6 = 6
                r8 = r15 | 6
                r6 = r8 ^ r2
                r8 = r8 & r2
                r6 = r6 | r8
                int r6 = ~r6
                r8 = r5 ^ r6
                r5 = r5 & r6
                r5 = r5 | r8
                r6 = 164(0xa4, float:2.3E-43)
                int r5 = r5 * 164
                int r5 = ~r5
                int r9 = r9 - r5
                r5 = 1
                int r9 = r9 - r5
                java.lang.String r6 = r1.substring(r2, r9)
                r8 = 2
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x00c3 }
                r8 = 931995(0xe389b, float:1.306003E-39)
                java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch:{ all -> 0x00c3 }
                r9[r5] = r8     // Catch:{ all -> 0x00c3 }
                r5 = 0
                r9[r5] = r6     // Catch:{ all -> 0x00c3 }
                r6 = 507135941(0x1e3a47c5, float:9.8616E-21)
                java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x00c3 }
                if (r6 != 0) goto L_0x0ea8
                int r6 = android.view.ViewConfiguration.getFadingEdgeLength()     // Catch:{ all -> 0x00c3 }
                r8 = 16
                int r6 = r6 >> r8
                int r37 = 24 - r6
                int r6 = android.view.Gravity.getAbsoluteGravity(r5, r5)     // Catch:{ all -> 0x00c3 }
                char r6 = (char) r6     // Catch:{ all -> 0x00c3 }
                float r8 = android.media.AudioTrack.getMinVolume()     // Catch:{ all -> 0x00c3 }
                r11 = 0
                int r8 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
                int r8 = 689 - r8
                byte r11 = (byte) r5     // Catch:{ all -> 0x00c3 }
                byte r13 = (byte) r11     // Catch:{ all -> 0x00c3 }
                byte r14 = (byte) r13     // Catch:{ all -> 0x00c3 }
                r44 = r1
                r5 = 1
                java.lang.Object[] r1 = new java.lang.Object[r5]     // Catch:{ all -> 0x00c3 }
                f(r11, r13, r14, r1)     // Catch:{ all -> 0x00c3 }
                r5 = 0
                r1 = r1[r5]     // Catch:{ all -> 0x00c3 }
                r42 = r1
                java.lang.String r42 = (java.lang.String) r42     // Catch:{ all -> 0x00c3 }
                r1 = 2
                java.lang.Class[] r11 = new java.lang.Class[r1]     // Catch:{ all -> 0x00c3 }
                java.lang.Class<java.lang.String> r1 = java.lang.String.class
                r11[r5] = r1     // Catch:{ all -> 0x00c3 }
                java.lang.Class r1 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00c3 }
                r5 = 1
                r11[r5] = r1     // Catch:{ all -> 0x00c3 }
                r40 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                r41 = 0
                r38 = r6
                r39 = r8
                r43 = r11
                java.lang.Object r6 = com.facetec.sdk.jf.c(r37, r38, r39, r40, r41, r42, r43)     // Catch:{ all -> 0x00c3 }
                goto L_0x0eaa
            L_0x0ea8:
                r44 = r1
            L_0x0eaa:
                java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x00c3 }
                r1 = 0
                java.lang.Object r5 = r6.invoke(r1, r9)     // Catch:{ all -> 0x00c3 }
                java.lang.Long r5 = (java.lang.Long) r5     // Catch:{ all -> 0x00c3 }
                long r5 = r5.longValue()     // Catch:{ all -> 0x00c3 }
                r1 = -330714079(0xffffffffec49b421, float:-9.753789E26)
                long r8 = (long) r1
                r1 = -563(0xfffffffffffffdcd, float:NaN)
                long r13 = (long) r1
                long r13 = r13 * r8
                r1 = 565(0x235, float:7.92E-43)
                r11 = r2
                long r1 = (long) r1
                long r1 = r1 * r5
                long r1 = r1 + r13
                r13 = -564(0xfffffffffffffdcc, float:NaN)
                long r13 = (long) r13
                r38 = r3
                r37 = r15
                r15 = -1
                long r3 = (long) r15
                long r39 = r8 ^ r3
                long r41 = r5 ^ r3
                r15 = r10
                r43 = r11
                long r10 = (long) r12
                long r46 = r10 ^ r3
                long r41 = r41 | r46
                long r41 = r41 ^ r3
                long r41 = r39 | r41
                long r48 = r5 | r10
                long r48 = r48 ^ r3
                long r41 = r41 | r48
                long r13 = r13 * r41
                long r13 = r13 + r1
                r1 = 1128(0x468, float:1.58E-42)
                long r1 = (long) r1
                long r41 = r39 | r5
                long r10 = r41 | r10
                long r10 = r10 ^ r3
                long r1 = r1 * r10
                long r1 = r1 + r13
                r10 = 564(0x234, float:7.9E-43)
                long r10 = (long) r10
                long r13 = r39 | r46
                long r13 = r13 ^ r3
                long r5 = r5 | r8
                long r3 = r3 ^ r5
                long r3 = r3 | r13
                long r10 = r10 * r3
                long r10 = r10 + r1
                r1 = 1968361626(0x7552d09a, float:2.6723957E32)
                long r1 = (long) r1
                long r10 = r10 + r1
                long r1 = r10 >> r28
                int r2 = (int) r1
                java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
                long r3 = r1.totalMemory()
                int r1 = (int) r3
                int r3 = ~r1
                r4 = -1392328894(0xffffffffad02bf42, float:-7.432112E-12)
                r5 = r4 | r3
                int r5 = ~r5
                r6 = 44897517(0x2ad14ed, float:2.5432076E-37)
                r5 = r5 | r6
                int r5 = r5 * 226
                r6 = -2055567968(0xffffffff857a85a0, float:-1.17794865E-35)
                int r5 = r5 + r6
                r6 = -44897518(0xfffffffffd52eb12, float:-1.7522402E37)
                r6 = r6 | r1
                int r6 = ~r6
                r8 = 5184(0x1440, float:7.264E-42)
                r6 = r6 | r8
                r8 = -1347436561(0xffffffffafafbfef, float:-3.1968692E-10)
                r3 = r3 | r8
                int r3 = ~r3
                r3 = r3 | r6
                int r3 = r3 * -113
                int r3 = r3 + r5
                r1 = r1 | r4
                int r1 = ~r1
                int r1 = r1 * 113
                int r1 = r1 + r3
                r1 = r1 & r2
                int r2 = (int) r10
                long r3 = android.os.SystemClock.uptimeMillis()
                int r4 = (int) r3
                int r3 = ~r4
                r4 = 555208651(0x2117cfcb, float:5.14358E-19)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = 882017758(0x349285de, float:2.729202E-7)
                r4 = r4 | r5
                int r4 = r4 * -933
                r6 = -1467007596(0xffffffffa88f3d94, float:-1.5902895E-14)
                int r4 = r4 + r6
                r3 = r3 | r5
                int r3 = ~r3
                r5 = 17123841(0x1054a01, float:2.4481337E-38)
                r3 = r3 | r5
                r5 = 933(0x3a5, float:1.307E-42)
                r6 = -478045902(0xffffffffe3819932, float:-4.781338E21)
                int r3 = android.support.v4.media.session.h.k(r3, r5, r4, r6)
                r2 = r2 & r3
                r3 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r3
                r2 = -2096167706(0xffffffff830f04e6, float:-4.2029546E-37)
                if (r1 != r2) goto L_0x0fed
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
                r5 = r12 & 20
                int r5 = ~r5
                r6 = r12 | 20
                r3 = r5 & r6
                r10 = r15
                r5 = r38
                java.lang.Object r5 = android.support.v4.media.session.h.l(r5, r10, r7)
                java.lang.String r5 = (java.lang.String) r5
                r6 = r2[r4]
                int[] r6 = (int[]) r6
                r6[r4] = r12
                r6 = r2[r1]
                int[] r6 = (int[]) r6
                r6[r4] = r3
                r1 = 4
                r3 = 0
                r2[r1] = r3
                r1 = 3
                r2[r1] = r5
                int r1 = java.lang.Thread.activeCount()
                int r3 = ~r1
                r4 = -814292693(0xffffffffcf76e12b, float:-4.14195174E9)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = -276271314(0xffffffffef886f2e, float:-8.444874E28)
                r4 = r4 | r5
                int r4 = r4 * -865
                r6 = -1672378424(0xffffffff9c5187c8, float:-6.932779E-22)
                int r4 = r4 + r6
                r6 = 814292692(0x30891ed4, float:9.976824E-10)
                r1 = r1 | r6
                int r1 = ~r1
                int r1 = r1 * 865
                int r1 = r1 + r4
                r4 = r5 | r3
                int r4 = ~r4
                r3 = r3 | r6
                int r3 = ~r3
                r3 = r3 | r4
                int r3 = r3 * 865
                int r3 = r3 + r1
                r1 = 16
                r4 = r3 | 16
                r5 = 1
                int r4 = r4 << r5
                r3 = r3 ^ r1
                int r4 = r4 - r3
                r1 = r58
                int r4 = r4 + r1
                r3 = 13
                int r5 = r4 << 13
                r3 = r4 & r5
                int r3 = ~r3
                r4 = r4 | r5
                r3 = r3 & r4
                r4 = 17
                int r5 = r3 >>> 17
                r3 = r3 ^ r5
                r4 = 5
                int r5 = r3 << 5
                r3 = r3 ^ r5
                r4 = 2
                r5 = r2[r4]
                int[] r5 = (int[]) r5
                r4 = 0
                r5[r4] = r3
                r7 = r12
                r3 = 0
                goto L_0x0d96
            L_0x0fed:
                r1 = r58
                r10 = r15
                r5 = r38
                r2 = r43 & -110(0xffffffffffffff92, float:NaN)
                r3 = r43 | -110(0xffffffffffffff92, float:NaN)
                int r2 = r2 + r3
                r3 = r2 & 111(0x6f, float:1.56E-43)
                r2 = r2 | 111(0x6f, float:1.56E-43)
                int r2 = r2 + r3
                r4 = r1
                r3 = r5
                r15 = r37
                r1 = r44
                goto L_0x0dcc
            L_0x1004:
                r5 = r3
                r1 = r4
                r37 = r15
                java.lang.Object r2 = android.support.v4.media.session.h.l(r5, r10, r7)
                java.lang.String r2 = (java.lang.String) r2
                r4 = r45
                r3 = 0
                java.lang.String r2 = r2.substring(r3, r4)
                java.lang.String r4 = "\u0001"
                r6 = 97
                r8 = 1
                int[] r6 = new int[]{r6, r8, r3, r3}
                java.lang.Object[] r9 = new java.lang.Object[r8]
                b(r3, r4, r6, r9)
                r4 = r9[r3]
                java.lang.String r4 = (java.lang.String) r4
                java.lang.String[] r2 = r2.split(r4)
                int r4 = r2.length
                r6 = 0
            L_0x102d:
                if (r6 >= r4) goto L_0x1734
                r8 = r2[r6]
                java.lang.String r9 = "\u0001\u0001\u0001"
                r11 = 98
                r13 = 3
                int[] r11 = new int[]{r11, r13, r3, r3}
                r13 = 1
                java.lang.Object[] r14 = new java.lang.Object[r13]
                b(r3, r9, r11, r14)
                r9 = r14[r3]
                java.lang.String r9 = (java.lang.String) r9
                java.lang.String[] r3 = r8.split(r9)
                int r3 = r3.length
                if (r3 <= r13) goto L_0x1718
                int r3 = android.view.ViewConfiguration.getTouchSlop()
                r9 = 8
                int r3 = r3 >> r9
                int r3 = 24 - r3
                int r11 = android.view.ViewConfiguration.getScrollBarSize()
                int r11 = r11 >> r9
                char r9 = (char) r11
                r11 = 0
                int r13 = android.view.View.MeasureSpec.getMode(r11)
                int r13 = r13 + 1202
                java.lang.Object r3 = com.facetec.sdk.jf.e(r3, r9, r13)
                java.lang.Class r3 = (java.lang.Class) r3
                monitor-enter(r3)
                java.lang.String r9 = "\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000"
                r11 = 7
                r13 = 101(0x65, float:1.42E-43)
                r14 = 28
                r15 = 16
                int[] r11 = new int[]{r13, r15, r14, r11}     // Catch:{ IOException -> 0x1705 }
                r13 = 1
                java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ IOException -> 0x1705 }
                r13 = 0
                b(r13, r9, r11, r14)     // Catch:{ IOException -> 0x1705 }
                r9 = r14[r13]     // Catch:{ IOException -> 0x1705 }
                java.lang.String r9 = (java.lang.String) r9     // Catch:{ IOException -> 0x1705 }
                java.lang.Runtime r11 = java.lang.Runtime.getRuntime()     // Catch:{ Exception -> 0x16e5 }
                r14 = 1665511420(0x6345affc, float:3.6466896E21)
                r15 = 1213193359(0x484fdc8f, float:212850.23)
                int[] r14 = new int[]{r15, r14}     // Catch:{ Exception -> 0x16e5 }
                int r15 = android.graphics.Color.red(r13)     // Catch:{ Exception -> 0x16e5 }
                r29 = 2
                r33 = r15 | 2
                r13 = 1
                int r33 = r33 << 1
                r15 = r15 ^ 2
                int r15 = r33 - r15
                r39 = r2
                java.lang.Object[] r2 = new java.lang.Object[r13]     // Catch:{ Exception -> 0x16e2 }
                c(r14, r15, r2)     // Catch:{ Exception -> 0x16e2 }
                r13 = 0
                r2 = r2[r13]     // Catch:{ Exception -> 0x16e2 }
                java.lang.String r2 = (java.lang.String) r2     // Catch:{ Exception -> 0x16e2 }
                r14 = 0
                java.lang.Process r2 = r11.exec(r2, r14, r14)     // Catch:{ Exception -> 0x16e2 }
                java.io.InputStream r11 = r2.getInputStream()     // Catch:{ Exception -> 0x16e2 }
                r14 = 1
                java.lang.Object[] r15 = new java.lang.Object[r14]     // Catch:{ all -> 0x16d2 }
                r15[r13] = r11     // Catch:{ all -> 0x16d6 }
                r11 = -509157701(0xffffffffe1a6debb, float:-3.847761E20)
                java.lang.Object r11 = com.facetec.sdk.jf.c((int) r11)     // Catch:{ all -> 0x16d2 }
                if (r11 != 0) goto L_0x1105
                java.lang.String r11 = ""
                int r11 = android.text.TextUtils.getOffsetBefore(r11, r13)     // Catch:{ all -> 0x1101 }
                r14 = 23
                int r40 = r11 + 23
                int r11 = android.view.Gravity.getAbsoluteGravity(r13, r13)     // Catch:{ all -> 0x1101 }
                char r11 = (char) r11     // Catch:{ all -> 0x1101 }
                int r14 = android.view.KeyEvent.getDeadChar(r13, r13)     // Catch:{ all -> 0x1101 }
                int r14 = 1131 - r14
                r38 = r4
                r13 = 1
                java.lang.Class[] r4 = new java.lang.Class[r13]     // Catch:{ all -> 0x10ff }
                java.lang.Class<java.io.InputStream> r13 = java.io.InputStream.class
                r33 = 0
                r4[r33] = r13     // Catch:{ all -> 0x10ff }
                r43 = 826120853(0x313d9a95, float:2.759099E-9)
                r44 = 0
                r45 = 0
                r41 = r11
                r42 = r14
                r46 = r4
                java.lang.Object r11 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x10f2 }
                goto L_0x1107
            L_0x10f2:
                r0 = move-exception
            L_0x10f3:
                r2 = r0
                r16 = r5
                r47 = r6
                r15 = r7
                r8 = r10
                r7 = r12
                r12 = 164(0xa4, float:2.3E-43)
                goto L_0x16da
            L_0x10ff:
                r0 = move-exception
                goto L_0x10f3
            L_0x1101:
                r0 = move-exception
                r38 = r4
                goto L_0x10f3
            L_0x1105:
                r38 = r4
            L_0x1107:
                java.lang.reflect.Constructor r11 = (java.lang.reflect.Constructor) r11     // Catch:{ all -> 0x16c6 }
                java.lang.Object r4 = r11.newInstance(r15)     // Catch:{ all -> 0x16c6 }
                java.io.InputStream r11 = r2.getErrorStream()     // Catch:{ Exception -> 0x16c1 }
                r13 = 1
                java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x16ad }
                r13 = 0
                r14[r13] = r11     // Catch:{ all -> 0x16b3 }
                r11 = -509157701(0xffffffffe1a6debb, float:-3.847761E20)
                java.lang.Object r11 = com.facetec.sdk.jf.c((int) r11)     // Catch:{ all -> 0x16ad }
                if (r11 != 0) goto L_0x1164
                java.lang.String r11 = ""
                int r11 = android.os.Process.getGidForName(r11)     // Catch:{ all -> 0x1160 }
                int r40 = r11 + 24
                int r11 = android.view.View.MeasureSpec.makeMeasureSpec(r13, r13)     // Catch:{ all -> 0x1160 }
                char r11 = (char) r11     // Catch:{ all -> 0x1160 }
                int r13 = android.view.ViewConfiguration.getScrollDefaultDelay()     // Catch:{ all -> 0x1160 }
                r15 = 16
                int r13 = r13 >> r15
                int r13 = 1131 - r13
                r47 = r6
                r15 = 1
                java.lang.Class[] r6 = new java.lang.Class[r15]     // Catch:{ all -> 0x115e }
                java.lang.Class<java.io.InputStream> r15 = java.io.InputStream.class
                r33 = 0
                r6[r33] = r15     // Catch:{ all -> 0x115e }
                r43 = 826120853(0x313d9a95, float:2.759099E-9)
                r44 = 0
                r45 = 0
                r41 = r11
                r42 = r13
                r46 = r6
                java.lang.Object r11 = com.facetec.sdk.jf.c(r40, r41, r42, r43, r44, r45, r46)     // Catch:{ all -> 0x1153 }
                goto L_0x1166
            L_0x1153:
                r0 = move-exception
            L_0x1154:
                r2 = r0
                r16 = r5
                r15 = r7
                r8 = r10
                r7 = r12
                r12 = 164(0xa4, float:2.3E-43)
                goto L_0x16b9
            L_0x115e:
                r0 = move-exception
                goto L_0x1154
            L_0x1160:
                r0 = move-exception
                r47 = r6
                goto L_0x1154
            L_0x1164:
                r47 = r6
            L_0x1166:
                java.lang.reflect.Constructor r11 = (java.lang.reflect.Constructor) r11     // Catch:{ all -> 0x16a3 }
                java.lang.Object r6 = r11.newInstance(r14)     // Catch:{ all -> 0x16a3 }
                java.io.DataOutputStream r11 = new java.io.DataOutputStream     // Catch:{ Exception -> 0x169c }
                java.io.OutputStream r13 = r2.getOutputStream()     // Catch:{ Exception -> 0x169c }
                r11.<init>(r13)     // Catch:{ Exception -> 0x169c }
                java.lang.Class r13 = java.lang.Class.forName(r36)     // Catch:{ all -> 0x168d }
                java.lang.String r14 = "\u0000\u0000\u0001\u0001\u0001"
                r15 = 117(0x75, float:1.64E-43)
                r40 = r5
                r1 = 0
                r5 = 5
                int[] r15 = new int[]{r15, r5, r1, r1}     // Catch:{ all -> 0x1681 }
                r5 = 1
                java.lang.Object[] r1 = new java.lang.Object[r5]     // Catch:{ all -> 0x1681 }
                b(r5, r14, r15, r1)     // Catch:{ all -> 0x1681 }
                r5 = 0
                r1 = r1[r5]     // Catch:{ all -> 0x1681 }
                java.lang.String r1 = (java.lang.String) r1     // Catch:{ all -> 0x1681 }
                r5 = 0
                java.lang.reflect.Method r1 = r13.getMethod(r1, r5)     // Catch:{ all -> 0x1681 }
                r1.invoke(r4, r5)     // Catch:{ all -> 0x1681 }
                java.lang.Class r1 = java.lang.Class.forName(r36)     // Catch:{ all -> 0x166e }
                java.lang.String r5 = "\u0000\u0000\u0001\u0001\u0001"
                r13 = 117(0x75, float:1.64E-43)
                r14 = 0
                r15 = 5
                int[] r13 = new int[]{r13, r15, r14, r14}     // Catch:{ all -> 0x166e }
                r15 = 1
                java.lang.Object[] r14 = new java.lang.Object[r15]     // Catch:{ all -> 0x166e }
                b(r15, r5, r13, r14)     // Catch:{ all -> 0x166e }
                r5 = 0
                r13 = r14[r5]     // Catch:{ all -> 0x166e }
                java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x166e }
                r5 = 0
                java.lang.reflect.Method r1 = r1.getMethod(r13, r5)     // Catch:{ all -> 0x166e }
                r1.invoke(r6, r5)     // Catch:{ all -> 0x166e }
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x1665 }
                r1.<init>()     // Catch:{ Exception -> 0x1665 }
                r1.append(r9)     // Catch:{ Exception -> 0x1665 }
                java.lang.String r5 = "\u0000"
                r9 = 122(0x7a, float:1.71E-43)
                r13 = 0
                r14 = 1
                int[] r9 = new int[]{r9, r14, r13, r14}     // Catch:{ Exception -> 0x1665 }
                java.lang.Object[] r15 = new java.lang.Object[r14]     // Catch:{ Exception -> 0x1665 }
                b(r13, r5, r9, r15)     // Catch:{ Exception -> 0x1665 }
                r5 = r15[r13]     // Catch:{ Exception -> 0x1665 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x1665 }
                r1.append(r5)     // Catch:{ Exception -> 0x1665 }
                java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x1665 }
                java.lang.String r5 = "\u0001\u0001\u0001\u0001\u0001"
                r9 = 123(0x7b, float:1.72E-43)
                r13 = 31
                r14 = 3
                r15 = 5
                int[] r9 = new int[]{r9, r15, r13, r14}     // Catch:{ Exception -> 0x1665 }
                r13 = 1
                java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ Exception -> 0x1665 }
                r13 = 0
                b(r13, r5, r9, r14)     // Catch:{ Exception -> 0x1665 }
                r5 = r14[r13]     // Catch:{ Exception -> 0x1665 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x1665 }
                byte[] r1 = r1.getBytes(r5)     // Catch:{ Exception -> 0x1665 }
                r11.write(r1)     // Catch:{ Exception -> 0x1665 }
                r11.flush()     // Catch:{ Exception -> 0x1665 }
                r1 = -1251716365(0xffffffffb56452f3, float:-8.5057326E-7)
                r5 = 119228314(0x71b479a, float:1.1681946E-34)
                r9 = -1486748947(0xffffffffa76202ed, float:-3.1365387E-15)
                r13 = -454610206(0xffffffffe4e732e2, float:-3.4118915E22)
                int[] r1 = new int[]{r5, r9, r13, r1}     // Catch:{ Exception -> 0x1665 }
                r5 = 0
                int r9 = android.graphics.Color.red(r5)     // Catch:{ Exception -> 0x1665 }
                int r5 = -r9
                int r9 = com.facetec.sdk.gd.AnonymousClass31.c()     // Catch:{ Exception -> 0x1665 }
                int r13 = r5 * 165
                r14 = r13 & -815(0xfffffffffffffcd1, float:NaN)
                r13 = r13 | -815(0xfffffffffffffcd1, float:NaN)
                int r14 = r14 + r13
                int r13 = ~r9     // Catch:{ Exception -> 0x1665 }
                r15 = 5
                r41 = r13 ^ 5
                r13 = r13 & r15
                r13 = r41 | r13
                int r13 = ~r13     // Catch:{ Exception -> 0x1665 }
                r15 = r5 ^ r13
                r13 = r13 & r5
                r13 = r13 | r15
                int r13 = r13 * -328
                int r13 = r13 + r14
                r14 = r5 ^ r9
                r15 = r5 & r9
                r14 = r14 | r15
                r15 = 164(0xa4, float:2.3E-43)
                int r14 = r14 * 164
                int r14 = -r14
                int r14 = -r14
                r15 = r13 & r14
                r13 = r13 | r14
                int r15 = r15 + r13
                int r13 = ~r5     // Catch:{ Exception -> 0x1665 }
                r13 = r13 | -6
                int r13 = ~r13     // Catch:{ Exception -> 0x1665 }
                r14 = -6
                r14 = r14 | r9
                int r14 = ~r14     // Catch:{ Exception -> 0x1665 }
                r13 = r13 | r14
                int r9 = ~r9     // Catch:{ Exception -> 0x1665 }
                r5 = r5 | r9
                r9 = 5
                r14 = r5 ^ 5
                r5 = r5 & r9
                r5 = r5 | r14
                int r5 = ~r5     // Catch:{ Exception -> 0x1665 }
                r9 = r13 ^ r5
                r5 = r5 & r13
                r5 = r5 | r9
                r9 = 164(0xa4, float:2.3E-43)
                int r5 = r5 * 164
                int r5 = -r5
                int r5 = -r5
                r9 = r15 & r5
                r5 = r5 | r15
                int r9 = r9 + r5
                r5 = 1
                java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ Exception -> 0x1665 }
                c(r1, r9, r13)     // Catch:{ Exception -> 0x1665 }
                r1 = 0
                r5 = r13[r1]     // Catch:{ Exception -> 0x1665 }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x1665 }
                java.lang.String r1 = "\u0001\u0001\u0001\u0001\u0001"
                r9 = 123(0x7b, float:1.72E-43)
                r13 = 31
                r14 = 3
                r15 = 5
                int[] r9 = new int[]{r9, r15, r13, r14}     // Catch:{ Exception -> 0x1665 }
                r13 = 1
                java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ Exception -> 0x1665 }
                r13 = 0
                b(r13, r1, r9, r14)     // Catch:{ Exception -> 0x1665 }
                r1 = r14[r13]     // Catch:{ Exception -> 0x1665 }
                java.lang.String r1 = (java.lang.String) r1     // Catch:{ Exception -> 0x1665 }
                byte[] r1 = r5.getBytes(r1)     // Catch:{ Exception -> 0x1665 }
                r11.write(r1)     // Catch:{ Exception -> 0x1665 }
                r11.flush()     // Catch:{ Exception -> 0x1665 }
                long r13 = java.lang.System.nanoTime()     // Catch:{ InterruptedException -> 0x1655, all -> 0x164c }
                java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ InterruptedException -> 0x1655, all -> 0x164c }
                r15 = r10
                r9 = 2000(0x7d0, double:9.88E-321)
                long r9 = r1.toNanos(r9)     // Catch:{ InterruptedException -> 0x1643, all -> 0x163a }
            L_0x1292:
                r2.exitValue()     // Catch:{ IllegalThreadStateException -> 0x12b6, InterruptedException -> 0x12a9, all -> 0x129c }
                r42 = r7
                r5 = r8
                r41 = r15
                goto L_0x1357
            L_0x129c:
                r0 = move-exception
                r1 = r58
                r4 = r0
                r8 = r15
                r16 = r40
                r15 = r7
                r7 = r12
            L_0x12a5:
                r12 = 164(0xa4, float:2.3E-43)
                goto L_0x1661
            L_0x12a9:
                r0 = move-exception
                r1 = r58
                r4 = r0
                r8 = r15
                r16 = r40
                r15 = r7
                r7 = r12
            L_0x12b2:
                r12 = 164(0xa4, float:2.3E-43)
                goto L_0x165e
            L_0x12b6:
                int r1 = (r9 > r26 ? 1 : (r9 == r26 ? 0 : -1))
                if (r1 <= 0) goto L_0x133f
                java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.NANOSECONDS     // Catch:{ InterruptedException -> 0x133b, all -> 0x1337 }
                long r9 = r1.toMillis(r9)     // Catch:{ InterruptedException -> 0x133b, all -> 0x1337 }
                r41 = 1
                long r9 = r9 + r41
                r1 = r7
                r5 = r8
                r7 = 3
                long r7 = java.lang.Math.min(r9, r7)     // Catch:{ InterruptedException -> 0x1331, all -> 0x132b }
                java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x1303 }
                r8 = 1
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x1303 }
                r10 = 0
                r9[r10] = r7     // Catch:{ all -> 0x1303 }
                java.lang.Class r7 = java.lang.Class.forName(r36)     // Catch:{ all -> 0x1303 }
                java.lang.String r8 = "\u0000\u0001\u0001\u0001\u0000"
                r41 = r15
                r15 = 128(0x80, float:1.794E-43)
                r42 = r1
                r1 = 1
                r12 = 5
                int[] r15 = new int[]{r15, r12, r10, r1}     // Catch:{ all -> 0x1300 }
                java.lang.Object[] r12 = new java.lang.Object[r1]     // Catch:{ all -> 0x1300 }
                b(r10, r8, r15, r12)     // Catch:{ all -> 0x1300 }
                r8 = r12[r10]     // Catch:{ all -> 0x1300 }
                java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x1300 }
                java.lang.Class[] r12 = new java.lang.Class[r1]     // Catch:{ all -> 0x1300 }
                java.lang.Class r1 = java.lang.Long.TYPE     // Catch:{ all -> 0x1300 }
                r12[r10] = r1     // Catch:{ all -> 0x1300 }
                java.lang.reflect.Method r1 = r7.getMethod(r8, r12)     // Catch:{ all -> 0x1300 }
                r7 = 0
                r1.invoke(r7, r9)     // Catch:{ all -> 0x1300 }
                goto L_0x1344
            L_0x1300:
                r0 = move-exception
            L_0x1301:
                r1 = r0
                goto L_0x1309
            L_0x1303:
                r0 = move-exception
                r42 = r1
                r41 = r15
                goto L_0x1301
            L_0x1309:
                java.lang.Throwable r4 = r1.getCause()     // Catch:{ InterruptedException -> 0x131d, all -> 0x1310 }
                if (r4 == 0) goto L_0x132a
                throw r4     // Catch:{ InterruptedException -> 0x131d, all -> 0x1310 }
            L_0x1310:
                r0 = move-exception
            L_0x1311:
                r7 = r56
                r1 = r58
                r4 = r0
                r16 = r40
                r8 = r41
                r15 = r42
                goto L_0x12a5
            L_0x131d:
                r0 = move-exception
            L_0x131e:
                r7 = r56
                r1 = r58
                r4 = r0
                r16 = r40
                r8 = r41
                r15 = r42
                goto L_0x12b2
            L_0x132a:
                throw r1     // Catch:{ InterruptedException -> 0x131d, all -> 0x1310 }
            L_0x132b:
                r0 = move-exception
                r42 = r1
            L_0x132e:
                r41 = r15
                goto L_0x1311
            L_0x1331:
                r0 = move-exception
                r42 = r1
            L_0x1334:
                r41 = r15
                goto L_0x131e
            L_0x1337:
                r0 = move-exception
                r42 = r7
                goto L_0x132e
            L_0x133b:
                r0 = move-exception
                r42 = r7
                goto L_0x1334
            L_0x133f:
                r42 = r7
                r5 = r8
                r41 = r15
            L_0x1344:
                java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ InterruptedException -> 0x162b, all -> 0x161c }
                r7 = 2000(0x7d0, double:9.88E-321)
                long r7 = r1.toNanos(r7)     // Catch:{ InterruptedException -> 0x162b, all -> 0x161c }
                long r9 = java.lang.System.nanoTime()     // Catch:{ InterruptedException -> 0x162b, all -> 0x161c }
                long r9 = r9 - r13
                long r9 = r7 - r9
                int r1 = (r9 > r26 ? 1 : (r9 == r26 ? 0 : -1))
                if (r1 > 0) goto L_0x1611
            L_0x1357:
                r11.close()     // Catch:{ IOException -> 0x135a }
            L_0x135a:
                r7 = 100
                java.lang.Long r1 = java.lang.Long.valueOf(r7)     // Catch:{ all -> 0x15fd }
                r7 = 1
                java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x15fd }
                r9 = 0
                r8[r9] = r1     // Catch:{ all -> 0x15fd }
                java.lang.Class r1 = java.lang.Class.forName(r36)     // Catch:{ all -> 0x15fd }
                java.lang.String r10 = "\u0000\u0001\u0000\u0001"
                r11 = 133(0x85, float:1.86E-43)
                r12 = 4
                int[] r11 = new int[]{r11, r12, r9, r9}     // Catch:{ all -> 0x15fd }
                java.lang.Object[] r12 = new java.lang.Object[r7]     // Catch:{ all -> 0x15fd }
                b(r9, r10, r11, r12)     // Catch:{ all -> 0x15fd }
                r10 = r12[r9]     // Catch:{ all -> 0x15fd }
                java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x15fd }
                java.lang.Class r11 = java.lang.Long.TYPE     // Catch:{ all -> 0x15fd }
                java.lang.Class[] r12 = new java.lang.Class[r7]     // Catch:{ all -> 0x15fd }
                r12[r9] = r11     // Catch:{ all -> 0x15fd }
                java.lang.reflect.Method r1 = r1.getMethod(r10, r12)     // Catch:{ all -> 0x15fd }
                r1.invoke(r4, r8)     // Catch:{ all -> 0x15fd }
                r12 = 10
                java.lang.Long r1 = java.lang.Long.valueOf(r12)     // Catch:{ all -> 0x15d9 }
                java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ all -> 0x15d9 }
                r8[r9] = r1     // Catch:{ all -> 0x15d9 }
                java.lang.Class r1 = java.lang.Class.forName(r36)     // Catch:{ all -> 0x15d9 }
                java.lang.String r10 = "\u0000\u0001\u0000\u0001"
                r12 = 133(0x85, float:1.86E-43)
                r13 = 4
                int[] r12 = new int[]{r12, r13, r9, r9}     // Catch:{ all -> 0x15d9 }
                java.lang.Object[] r13 = new java.lang.Object[r7]     // Catch:{ all -> 0x15d9 }
                b(r9, r10, r12, r13)     // Catch:{ all -> 0x15d9 }
                r10 = r13[r9]     // Catch:{ all -> 0x15d9 }
                java.lang.String r10 = (java.lang.String) r10     // Catch:{ all -> 0x15d9 }
                java.lang.Class[] r12 = new java.lang.Class[r7]     // Catch:{ all -> 0x15d9 }
                r12[r9] = r11     // Catch:{ all -> 0x15d9 }
                java.lang.reflect.Method r1 = r1.getMethod(r10, r12)     // Catch:{ all -> 0x15d9 }
                r1.invoke(r6, r8)     // Catch:{ all -> 0x15d9 }
                r2.destroy()     // Catch:{ Exception -> 0x13bc }
                goto L_0x13bc
            L_0x13b8:
                r0 = move-exception
                r1 = r0
                goto L_0x1713
            L_0x13bc:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x15cb }
                r1.<init>()     // Catch:{ Exception -> 0x15cb }
                r2 = 523640599(0x1f361f17, float:3.8565716E-20)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ Exception -> 0x15cb }
                if (r2 != 0) goto L_0x1416
                java.lang.String r2 = ""
                r7 = 0
                r8 = 48
                int r2 = android.text.TextUtils.lastIndexOf(r2, r8, r7)     // Catch:{ Exception -> 0x1408 }
                r9 = 22
                int r48 = 22 - r2
                float r2 = android.util.TypedValue.complexToFloat(r7)     // Catch:{ Exception -> 0x1408 }
                r9 = 0
                int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
                char r2 = (char) r2     // Catch:{ Exception -> 0x1408 }
                java.lang.String r9 = ""
                int r9 = android.text.TextUtils.indexOf(r9, r8)     // Catch:{ Exception -> 0x1408 }
                int r8 = 1130 - r9
                byte r9 = (byte) r7     // Catch:{ Exception -> 0x1408 }
                byte r10 = (byte) r9     // Catch:{ Exception -> 0x1408 }
                r11 = 1
                int r15 = r10 + 1
                byte r12 = (byte) r15     // Catch:{ Exception -> 0x1408 }
                java.lang.Object[] r13 = new java.lang.Object[r11]     // Catch:{ Exception -> 0x1408 }
                f(r9, r10, r12, r13)     // Catch:{ Exception -> 0x1408 }
                r9 = r13[r7]     // Catch:{ Exception -> 0x1408 }
                r53 = r9
                java.lang.String r53 = (java.lang.String) r53     // Catch:{ Exception -> 0x1408 }
                r54 = 0
                r51 = -810722503(0xffffffffcfad5b39, float:-5.8168735E9)
                r52 = 0
                r49 = r2
                r50 = r8
                java.lang.Object r2 = com.facetec.sdk.jf.c(r48, r49, r50, r51, r52, r53, r54)     // Catch:{ Exception -> 0x1408 }
                goto L_0x1416
            L_0x1408:
                r7 = r56
                r1 = r58
                r16 = r40
                r8 = r41
                r15 = r42
            L_0x1412:
                r12 = 164(0xa4, float:2.3E-43)
                goto L_0x16e8
            L_0x1416:
                java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2     // Catch:{ Exception -> 0x15cb }
                java.lang.Object r2 = r2.get(r4)     // Catch:{ Exception -> 0x15cb }
                java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x15cb }
                r1.append(r2)     // Catch:{ Exception -> 0x15cb }
                r2 = 523640599(0x1f361f17, float:3.8565716E-20)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ Exception -> 0x15cb }
                if (r2 != 0) goto L_0x145f
                int r2 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ Exception -> 0x1408 }
                byte r2 = (byte) r2     // Catch:{ Exception -> 0x1408 }
                r4 = 22
                int r7 = 22 - r2
                java.lang.String r2 = ""
                int r2 = android.view.KeyEvent.keyCodeFromString(r2)     // Catch:{ Exception -> 0x1408 }
                char r8 = (char) r2     // Catch:{ Exception -> 0x1408 }
                int r2 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ Exception -> 0x1408 }
                r4 = 16
                int r2 = r2 >> r4
                int r9 = r2 + 1131
                r2 = 0
                byte r4 = (byte) r2     // Catch:{ Exception -> 0x1408 }
                byte r10 = (byte) r4     // Catch:{ Exception -> 0x1408 }
                r11 = 1
                int r15 = r10 + 1
                byte r12 = (byte) r15     // Catch:{ Exception -> 0x1408 }
                java.lang.Object[] r13 = new java.lang.Object[r11]     // Catch:{ Exception -> 0x1408 }
                f(r4, r10, r12, r13)     // Catch:{ Exception -> 0x1408 }
                r4 = r13[r2]     // Catch:{ Exception -> 0x1408 }
                r12 = r4
                java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x1408 }
                r13 = 0
                r10 = -810722503(0xffffffffcfad5b39, float:-5.8168735E9)
                r11 = 0
                java.lang.Object r2 = com.facetec.sdk.jf.c(r7, r8, r9, r10, r11, r12, r13)     // Catch:{ Exception -> 0x1408 }
            L_0x145f:
                java.lang.reflect.Field r2 = (java.lang.reflect.Field) r2     // Catch:{ Exception -> 0x15cb }
                java.lang.Object r2 = r2.get(r6)     // Catch:{ Exception -> 0x15cb }
                java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x15cb }
                r1.append(r2)     // Catch:{ Exception -> 0x15cb }
                java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x15cb }
                java.lang.String r2 = "\u0000"
                r4 = 122(0x7a, float:1.71E-43)
                r6 = 0
                r7 = 1
                int[] r4 = new int[]{r4, r7, r6, r7}     // Catch:{ IOException -> 0x15bd }
                java.lang.Object[] r8 = new java.lang.Object[r7]     // Catch:{ IOException -> 0x15bd }
                b(r6, r2, r4, r8)     // Catch:{ IOException -> 0x15bd }
                r2 = r8[r6]     // Catch:{ IOException -> 0x15bd }
                java.lang.String r2 = (java.lang.String) r2     // Catch:{ IOException -> 0x15bd }
                java.lang.String[] r1 = r1.split(r2)     // Catch:{ IOException -> 0x15bd }
                int r2 = r1.length     // Catch:{ IOException -> 0x15bd }
                r4 = 0
            L_0x1489:
                if (r4 >= r2) goto L_0x15bd
                r6 = r1[r4]     // Catch:{ IOException -> 0x15bd }
                java.lang.String r7 = "\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000"
                r8 = 19
                r9 = 0
                r10 = 16
                r12 = 164(0xa4, float:2.3E-43)
                int[] r8 = new int[]{r12, r8, r9, r10}     // Catch:{ IOException -> 0x15ac }
                r10 = 1
                java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ IOException -> 0x15ac }
                b(r9, r7, r8, r11)     // Catch:{ IOException -> 0x15ac }
                r7 = r11[r9]     // Catch:{ IOException -> 0x15ac }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ IOException -> 0x15ac }
                boolean r7 = r6.startsWith(r7)     // Catch:{ IOException -> 0x15ac }
                if (r7 != 0) goto L_0x15a3
                java.lang.String r7 = "\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000"
                r8 = 183(0xb7, float:2.56E-43)
                r10 = 20
                r11 = 2
                int[] r8 = new int[]{r8, r10, r9, r11}     // Catch:{ IOException -> 0x15ac }
                r10 = 1
                java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ IOException -> 0x15ac }
                b(r10, r7, r8, r11)     // Catch:{ IOException -> 0x15ac }
                r7 = r11[r9]     // Catch:{ IOException -> 0x15ac }
                java.lang.String r7 = (java.lang.String) r7     // Catch:{ IOException -> 0x15ac }
                boolean r7 = r6.startsWith(r7)     // Catch:{ IOException -> 0x15ac }
                if (r7 != 0) goto L_0x15a3
                r7 = 1254788031(0x4aca8bbf, float:6637023.5)
                r8 = -162957524(0xfffffffff649772c, float:-1.0215515E33)
                r9 = 1106927007(0x41fa5d9f, float:31.295713)
                r10 = 942667087(0x382ff54f, float:4.1951713E-5)
                int[] r7 = new int[]{r8, r9, r10, r7}     // Catch:{ IOException -> 0x15ac }
                int r8 = android.widget.ExpandableListView.getPackedPositionGroup(r26)     // Catch:{ IOException -> 0x15ac }
                int r8 = -r8
                r9 = 8
                r10 = r8 & 8
                r8 = r8 | r9
                int r10 = r10 + r8
                r8 = 1
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ IOException -> 0x15ac }
                c(r7, r10, r9)     // Catch:{ IOException -> 0x15ac }
                r7 = 0
                r8 = r9[r7]     // Catch:{ IOException -> 0x15ac }
                java.lang.String r8 = (java.lang.String) r8     // Catch:{ IOException -> 0x15ac }
                boolean r8 = r6.startsWith(r8)     // Catch:{ IOException -> 0x15ac }
                if (r8 == 0) goto L_0x15a3
                java.lang.String r8 = "\u0000"
                r9 = 203(0xcb, float:2.84E-43)
                r10 = 1
                int[] r9 = new int[]{r9, r10, r7, r10}     // Catch:{ IOException -> 0x15ac }
                java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ IOException -> 0x15ac }
                b(r10, r8, r9, r11)     // Catch:{ IOException -> 0x15ac }
                r8 = r11[r7]     // Catch:{ IOException -> 0x15ac }
                java.lang.String r8 = (java.lang.String) r8     // Catch:{ IOException -> 0x15ac }
                java.lang.String[] r6 = r6.split(r8)     // Catch:{ IOException -> 0x15ac }
                int r7 = r6.length     // Catch:{ IOException -> 0x15ac }
                if (r7 <= r10) goto L_0x15a3
                r6 = r6[r10]     // Catch:{ IOException -> 0x15ac }
                boolean r6 = r6.equalsIgnoreCase(r5)     // Catch:{ IOException -> 0x15ac }
                if (r6 == 0) goto L_0x15a3
                monitor-exit(r3)     // Catch:{ all -> 0x13b8 }
                r1 = 5
                java.lang.Object[] r2 = new java.lang.Object[r1]
                int[] r1 = new int[r10]
                r3 = 0
                r2[r3] = r1
                int[] r1 = new int[r10]
                r2[r10] = r1
                int[] r1 = new int[r10]
                r4 = 2
                r2[r4] = r1
                r7 = r56
                r1 = 20
                r4 = r7 & 20
                int r4 = ~r4
                r5 = r7 | 20
                r1 = r4 & r5
                r6 = r40
                r8 = r41
                r15 = r42
                java.lang.Object r4 = android.support.v4.media.session.h.l(r6, r8, r15)
                java.lang.String r4 = (java.lang.String) r4
                r5 = r2[r3]
                int[] r5 = (int[]) r5
                r5[r3] = r7
                r5 = r2[r10]
                int[] r5 = (int[]) r5
                r5[r3] = r1
                r1 = 4
                r3 = 0
                r2[r1] = r3
                r1 = 3
                r2[r1] = r4
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                long r3 = r1.getId()
                int r1 = (int) r3
                int r3 = ~r1
                r4 = -58167847(0xfffffffffc886dd9, float:-5.667043E36)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = -1032396160(0xffffffffc276e280, float:-61.72119)
                r5 = r5 | r1
                int r5 = ~r5
                r4 = r4 | r5
                int r4 = r4 * 210
                r5 = -1051731593(0xffffffffc14fd977, float:-12.990592)
                int r4 = r4 + r5
                r5 = -1015549274(0xffffffffc377f2a6, float:-247.94785)
                r3 = r3 | r5
                int r3 = ~r3
                r5 = -41320961(0xfffffffffd897dff, float:-2.2844806E37)
                r1 = r1 | r5
                int r1 = ~r1
                r1 = r1 | r3
                r3 = 210(0xd2, float:2.94E-43)
                r5 = 16
                int r1 = android.support.v4.media.session.h.k(r1, r3, r4, r5)
                r3 = r58 & r1
                r1 = r58 | r1
                int r3 = r3 + r1
                r1 = 13
                int r4 = r3 << 13
                int r1 = ~r4
                r1 = r1 & r3
                int r3 = ~r3
                r3 = r3 & r4
                r1 = r1 | r3
                r3 = 17
                int r4 = r1 >>> 17
                int r3 = ~r4
                r3 = r3 & r1
                int r1 = ~r1
                r1 = r1 & r4
                r1 = r1 | r3
                r3 = 5
                int r4 = r1 << 5
                r1 = r1 ^ r4
                r3 = 2
                r4 = r2[r3]
                int[] r4 = (int[]) r4
                r3 = 0
                r4[r3] = r1
                r1 = r58
                goto L_0x0d96
            L_0x15a3:
                r7 = r56
                r6 = r40
                r8 = r41
                r15 = r42
                goto L_0x15b3
            L_0x15ac:
                r7 = r56
                r8 = r41
                r15 = r42
                goto L_0x15c5
            L_0x15b3:
                int r4 = r4 + 1
                r40 = r6
                r41 = r8
                r42 = r15
                goto L_0x1489
            L_0x15bd:
                r7 = r56
                r8 = r41
                r15 = r42
                r12 = 164(0xa4, float:2.3E-43)
            L_0x15c5:
                r1 = r58
                r16 = r40
                goto L_0x1715
            L_0x15cb:
                r7 = r56
                r8 = r41
                r15 = r42
                r12 = 164(0xa4, float:2.3E-43)
                r1 = r58
                r16 = r40
                goto L_0x16e8
            L_0x15d9:
                r0 = move-exception
                r7 = r56
                r6 = r40
                r8 = r41
                r15 = r42
                r12 = 164(0xa4, float:2.3E-43)
                r1 = r0
                java.lang.Throwable r4 = r1.getCause()     // Catch:{ InterruptedException -> 0x15f4, all -> 0x15ec }
                if (r4 == 0) goto L_0x15fc
                throw r4     // Catch:{ InterruptedException -> 0x15f4, all -> 0x15ec }
            L_0x15ec:
                r0 = move-exception
                r1 = r58
                r4 = r0
                r16 = r6
                goto L_0x1661
            L_0x15f4:
                r0 = move-exception
                r1 = r58
                r4 = r0
                r16 = r6
                goto L_0x165e
            L_0x15fc:
                throw r1     // Catch:{ InterruptedException -> 0x15f4, all -> 0x15ec }
            L_0x15fd:
                r0 = move-exception
                r7 = r56
                r6 = r40
                r8 = r41
                r15 = r42
                r12 = 164(0xa4, float:2.3E-43)
                r1 = r0
                java.lang.Throwable r4 = r1.getCause()     // Catch:{ InterruptedException -> 0x15f4, all -> 0x15ec }
                if (r4 == 0) goto L_0x1610
                throw r4     // Catch:{ InterruptedException -> 0x15f4, all -> 0x15ec }
            L_0x1610:
                throw r1     // Catch:{ InterruptedException -> 0x15f4, all -> 0x15ec }
            L_0x1611:
                r1 = r58
                r12 = r56
                r8 = r5
                r15 = r41
                r7 = r42
                goto L_0x1292
            L_0x161c:
                r0 = move-exception
                r7 = r56
                r1 = r58
                r16 = r40
                r8 = r41
                r15 = r42
            L_0x1627:
                r12 = 164(0xa4, float:2.3E-43)
            L_0x1629:
                r4 = r0
                goto L_0x1661
            L_0x162b:
                r0 = move-exception
                r7 = r56
                r1 = r58
                r16 = r40
                r8 = r41
                r15 = r42
            L_0x1636:
                r12 = 164(0xa4, float:2.3E-43)
                r4 = r0
                goto L_0x165e
            L_0x163a:
                r0 = move-exception
                r1 = r58
                r8 = r15
                r16 = r40
                r15 = r7
                r7 = r12
                goto L_0x1627
            L_0x1643:
                r0 = move-exception
                r1 = r58
                r8 = r15
                r16 = r40
                r15 = r7
                r7 = r12
                goto L_0x1636
            L_0x164c:
                r0 = move-exception
                r1 = r58
                r15 = r7
                r8 = r10
                r7 = r12
                r16 = r40
                goto L_0x1627
            L_0x1655:
                r0 = move-exception
                r1 = r58
                r15 = r7
                r8 = r10
                r7 = r12
                r16 = r40
                goto L_0x1636
            L_0x165e:
                throw r4     // Catch:{ all -> 0x165f }
            L_0x165f:
                r0 = move-exception
                goto L_0x1629
            L_0x1661:
                r2.destroy()     // Catch:{ Exception -> 0x1664 }
            L_0x1664:
                throw r4     // Catch:{ Exception -> 0x16e8 }
            L_0x1665:
                r1 = r58
                r15 = r7
                r8 = r10
                r7 = r12
                r16 = r40
                goto L_0x1412
            L_0x166e:
                r0 = move-exception
                r1 = r58
                r15 = r7
                r8 = r10
                r7 = r12
                r16 = r40
                r12 = 164(0xa4, float:2.3E-43)
                r2 = r0
                java.lang.Throwable r4 = r2.getCause()     // Catch:{ Exception -> 0x16e8 }
                if (r4 == 0) goto L_0x1680
                throw r4     // Catch:{ Exception -> 0x16e8 }
            L_0x1680:
                throw r2     // Catch:{ Exception -> 0x16e8 }
            L_0x1681:
                r0 = move-exception
                r1 = r58
                r15 = r7
                r8 = r10
                r7 = r12
                r16 = r40
            L_0x1689:
                r12 = 164(0xa4, float:2.3E-43)
                r2 = r0
                goto L_0x1694
            L_0x168d:
                r0 = move-exception
                r16 = r5
                r15 = r7
                r8 = r10
                r7 = r12
                goto L_0x1689
            L_0x1694:
                java.lang.Throwable r4 = r2.getCause()     // Catch:{ Exception -> 0x16e8 }
                if (r4 == 0) goto L_0x169b
                throw r4     // Catch:{ Exception -> 0x16e8 }
            L_0x169b:
                throw r2     // Catch:{ Exception -> 0x16e8 }
            L_0x169c:
                r16 = r5
            L_0x169e:
                r15 = r7
                r8 = r10
                r7 = r12
                goto L_0x1412
            L_0x16a3:
                r0 = move-exception
                r16 = r5
            L_0x16a6:
                r15 = r7
                r8 = r10
                r7 = r12
                r12 = 164(0xa4, float:2.3E-43)
                r2 = r0
                goto L_0x16b9
            L_0x16ad:
                r0 = move-exception
                r16 = r5
                r47 = r6
                goto L_0x16a6
            L_0x16b3:
                r0 = move-exception
                r16 = r5
                r47 = r6
                goto L_0x16a6
            L_0x16b9:
                java.lang.Throwable r4 = r2.getCause()     // Catch:{ Exception -> 0x16e8 }
                if (r4 == 0) goto L_0x16c0
                throw r4     // Catch:{ Exception -> 0x16e8 }
            L_0x16c0:
                throw r2     // Catch:{ Exception -> 0x16e8 }
            L_0x16c1:
                r16 = r5
                r47 = r6
                goto L_0x169e
            L_0x16c6:
                r0 = move-exception
            L_0x16c7:
                r16 = r5
                r47 = r6
                r15 = r7
                r8 = r10
                r7 = r12
                r12 = 164(0xa4, float:2.3E-43)
                r2 = r0
                goto L_0x16da
            L_0x16d2:
                r0 = move-exception
                r38 = r4
                goto L_0x16c7
            L_0x16d6:
                r0 = move-exception
                r38 = r4
                goto L_0x16c7
            L_0x16da:
                java.lang.Throwable r4 = r2.getCause()     // Catch:{ Exception -> 0x16e8 }
                if (r4 == 0) goto L_0x16e1
                throw r4     // Catch:{ Exception -> 0x16e8 }
            L_0x16e1:
                throw r2     // Catch:{ Exception -> 0x16e8 }
            L_0x16e2:
                r38 = r4
                goto L_0x16c1
            L_0x16e5:
                r39 = r2
                goto L_0x16e2
            L_0x16e8:
                java.io.IOException r2 = new java.io.IOException     // Catch:{ IOException -> 0x1715 }
                java.lang.String r4 = "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001"
                r5 = 137(0x89, float:1.92E-43)
                r6 = 27
                r9 = 0
                r10 = 23
                int[] r5 = new int[]{r5, r6, r9, r10}     // Catch:{ IOException -> 0x1715 }
                r6 = 1
                java.lang.Object[] r10 = new java.lang.Object[r6]     // Catch:{ IOException -> 0x1715 }
                b(r9, r4, r5, r10)     // Catch:{ IOException -> 0x1715 }
                r4 = r10[r9]     // Catch:{ IOException -> 0x1715 }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ IOException -> 0x1715 }
                r2.<init>(r4)     // Catch:{ IOException -> 0x1715 }
                throw r2     // Catch:{ IOException -> 0x1715 }
            L_0x1705:
                r39 = r2
                r38 = r4
                r16 = r5
                r47 = r6
                r15 = r7
                r8 = r10
                r7 = r12
                r12 = 164(0xa4, float:2.3E-43)
                goto L_0x1715
            L_0x1713:
                monitor-exit(r3)
                throw r1
            L_0x1715:
                monitor-exit(r3)
            L_0x1716:
                r2 = 1
                goto L_0x1726
            L_0x1718:
                r39 = r2
                r38 = r4
                r16 = r5
                r47 = r6
                r15 = r7
                r8 = r10
                r7 = r12
                r12 = 164(0xa4, float:2.3E-43)
                goto L_0x1716
            L_0x1726:
                int r6 = r47 + 1
                r12 = r7
                r10 = r8
                r7 = r15
                r5 = r16
                r4 = r38
                r2 = r39
                r3 = 0
                goto L_0x102d
            L_0x1734:
                r7 = r12
            L_0x1735:
                r2 = 1
                r3 = 5
                goto L_0x173f
            L_0x1738:
                r25 = r8
                r1 = r11
                r7 = r12
                r37 = r15
                goto L_0x1735
            L_0x173f:
                java.lang.Object[] r4 = new java.lang.Object[r3]
                int[] r3 = new int[r2]
                r5 = 0
                r4[r5] = r3
                int[] r6 = new int[r2]
                r4[r2] = r6
                int[] r8 = new int[r2]
                r2 = 2
                r4[r2] = r8
                int[] r3 = (int[]) r3
                r3[r5] = r7
                int[] r6 = (int[]) r6
                r6[r5] = r7
                r2 = 4
                r3 = 0
                r4[r2] = r3
                r2 = 3
                r4[r2] = r3
                r2 = -33828929(0xfffffffffdfbcfbf, float:-4.1839363E37)
                r2 = r2 | r7
                int r2 = ~r2
                r3 = -738740001(0xffffffffd3f7b8df, float:-2.12791709E12)
                r3 = r37 | r3
                int r3 = ~r3
                r2 = r2 | r3
                r3 = 497(0x1f1, float:6.96E-43)
                int r2 = r2 * 497
                r3 = -120759152(0xfffffffff8cd5c90, float:-3.332182E34)
                int r2 = r2 + r3
                r3 = -317995078(0xffffffffed0bc7ba, float:-2.703742E27)
                r3 = r3 | r37
                int r3 = ~r3
                r5 = 284166149(0x10f00805, float:9.4675665E-29)
                r3 = r3 | r5
                r5 = -738740001(0xffffffffd3f7b8df, float:-2.12791709E12)
                r5 = r5 | r7
                int r5 = ~r5
                r3 = r3 | r5
                r5 = 497(0x1f1, float:6.96E-43)
                int r2 = android.support.v4.media.session.h.k(r3, r5, r2, r1)
                r3 = 13
                int r5 = r2 << 13
                r2 = r2 ^ r5
                r3 = 17
                int r5 = r2 >>> 17
                int r3 = ~r5
                r3 = r3 & r2
                int r2 = ~r2
                r2 = r2 & r5
                r2 = r2 | r3
                r3 = 5
                int r5 = r2 << 5
                r3 = r2 & r5
                int r3 = ~r3
                r2 = r2 | r5
                r2 = r2 & r3
                int[] r8 = (int[]) r8
                r3 = 0
                r8[r3] = r2
                r2 = r4
                goto L_0x0d96
            L_0x17a6:
                r5 = r2[r4]
                int[] r5 = (int[]) r5
                r5 = r5[r3]
                if (r5 == r7) goto L_0x17af
                return r2
            L_0x17af:
                r2 = 5
                java.lang.Object[] r5 = new java.lang.Object[r2]
                int[] r2 = new int[r4]
                r5[r3] = r2
                int[] r6 = new int[r4]
                r5[r4] = r6
                int[] r8 = new int[r4]
                r4 = 2
                r5[r4] = r8
                int[] r2 = (int[]) r2
                r2[r3] = r7
                r2 = r6
                int[] r2 = (int[]) r2
                r2[r3] = r7
                r2 = 4
                r3 = 0
                r5[r2] = r3
                r2 = 3
                r5[r2] = r3
                r2 = -741111721(0xffffffffd3d38857, float:-1.817051E12)
                r2 = r2 | r37
                int r2 = ~r2
                r3 = 673726464(0x28284000, float:9.339751E-15)
                r2 = r2 | r3
                r3 = 349452285(0x14d437fd, float:2.1428613E-26)
                r3 = r37 | r3
                int r3 = ~r3
                r2 = r2 | r3
                r3 = -282067030(0xffffffffef2fffaa, float:-5.4468956E28)
                r3 = r3 | r7
                int r3 = ~r3
                r3 = r3 | r2
                r4 = 590(0x24e, float:8.27E-43)
                int r3 = r3 * 590
                r4 = 241396671(0xe636bbf, float:2.8031788E-30)
                int r3 = r3 + r4
                int r2 = r2 * -1180
                int r2 = r2 + r3
                r3 = -349452286(0xffffffffeb2bc802, float:-2.0767083E26)
                r3 = r3 | r37
                int r3 = ~r3
                r4 = 741111720(0x2c2c77a8, float:2.4509093E-12)
                r4 = r37 | r4
                int r4 = ~r4
                r3 = r3 | r4
                r4 = 590(0x24e, float:8.27E-43)
                int r3 = r3 * 590
                int r3 = r3 + r2
                r2 = r1 & r3
                r3 = r3 | r1
                int r2 = r2 + r3
                r3 = 13
                int r4 = r2 << 13
                r3 = r2 & r4
                int r3 = ~r3
                r2 = r2 | r4
                r2 = r2 & r3
                r3 = 17
                int r4 = r2 >>> 17
                r3 = r2 & r4
                int r3 = ~r3
                r2 = r2 | r4
                r2 = r2 & r3
                r3 = 5
                int r4 = r2 << 5
                int r3 = ~r4
                r3 = r3 & r2
                int r2 = ~r2
                r2 = r2 & r4
                r2 = r2 | r3
                int[] r8 = (int[]) r8
                r3 = 0
                r8[r3] = r2
                int[] r6 = (int[]) r6
                r2 = r6[r3]
                if (r2 == r7) goto L_0x182d
                return r5
            L_0x182d:
                r2 = 1
                r3 = r57 & 1
                if (r3 != 0) goto L_0x1c21
                java.lang.String r3 = "\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001"
                r4 = 160(0xa0, float:2.24E-43)
                r5 = 9
                r6 = 204(0xcc, float:2.86E-43)
                r8 = 13
                int[] r4 = new int[]{r6, r8, r4, r5}
                java.lang.Object[] r5 = new java.lang.Object[r2]
                b(r2, r3, r4, r5)
                r3 = 0
                r4 = r5[r3]
                java.lang.String r4 = (java.lang.String) r4
                java.lang.Object[] r5 = new java.lang.Object[r2]     // Catch:{ all -> 0x1bab }
                r5[r3] = r4     // Catch:{ all -> 0x1bab }
                r2 = 12
                int[] r3 = new int[r2]     // Catch:{ all -> 0x1bab }
                r3 = {-102484248, -591729598, 524633732, 2071545422, -571334878, -1442894886, -1221172133, -556326666, 792878218, 1527909320, 1939830225, -1074507712} // fill-array     // Catch:{ all -> 0x1bab }
                float r2 = android.view.ViewConfiguration.getScrollFriction()     // Catch:{ all -> 0x1bab }
                r4 = 0
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                int r2 = -r2
                r4 = r2 | 24
                r6 = 1
                int r4 = r4 << r6
                r2 = r2 ^ 24
                int r4 = r4 - r2
                java.lang.Object[] r2 = new java.lang.Object[r6]     // Catch:{ all -> 0x1bab }
                c(r3, r4, r2)     // Catch:{ all -> 0x1bab }
                r3 = 0
                r2 = r2[r3]     // Catch:{ all -> 0x1bab }
                java.lang.String r2 = (java.lang.String) r2     // Catch:{ all -> 0x1bab }
                java.lang.Class r2 = java.lang.Class.forName(r2)     // Catch:{ all -> 0x1bab }
                r4 = 8
                int[] r6 = new int[r4]     // Catch:{ all -> 0x1bab }
                r6 = {-2026875705, -420403641, 655699194, 1548581714, -1588572302, 2128914108, 340946366, 1651555785} // fill-array     // Catch:{ all -> 0x1bab }
                int r4 = android.view.KeyEvent.normalizeMetaState(r3)     // Catch:{ all -> 0x1bab }
                r8 = 16
                int r4 = r4 + r8
                r8 = 1
                java.lang.Object[] r9 = new java.lang.Object[r8]     // Catch:{ all -> 0x1bab }
                c(r6, r4, r9)     // Catch:{ all -> 0x1bab }
                r4 = r9[r3]     // Catch:{ all -> 0x1bab }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x1bab }
                java.lang.Class[] r6 = new java.lang.Class[r8]     // Catch:{ all -> 0x1bab }
                java.lang.Class<java.lang.String> r8 = java.lang.String.class
                r6[r3] = r8     // Catch:{ all -> 0x1bab }
                java.lang.reflect.Method r2 = r2.getMethod(r4, r6)     // Catch:{ all -> 0x1bab }
                r3 = r55
                java.lang.Object r2 = r2.invoke(r3, r5)     // Catch:{ all -> 0x1bab }
                if (r2 == 0) goto L_0x1bae
                java.lang.String r3 = "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001"
                r4 = 217(0xd9, float:3.04E-43)
                r5 = 37
                r6 = 158(0x9e, float:2.21E-43)
                r8 = 0
                int[] r4 = new int[]{r4, r5, r6, r8}     // Catch:{ all -> 0x1bab }
                r5 = 1
                java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x1bab }
                b(r5, r3, r4, r6)     // Catch:{ all -> 0x1bab }
                r3 = r6[r8]     // Catch:{ all -> 0x1bab }
                java.lang.String r3 = (java.lang.String) r3     // Catch:{ all -> 0x1bab }
                java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch:{ all -> 0x1bab }
                r4 = 254(0xfe, float:3.56E-43)
                r5 = 15
                r6 = 19
                r8 = 14
                int[] r4 = new int[]{r4, r5, r6, r8}     // Catch:{ all -> 0x1bab }
                r5 = 1
                java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x1bab }
                r8 = 0
                b(r5, r8, r4, r6)     // Catch:{ all -> 0x1bab }
                r4 = 0
                r5 = r6[r4]     // Catch:{ all -> 0x1bab }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x1bab }
                java.lang.reflect.Method r3 = r3.getMethod(r5, r8)     // Catch:{ all -> 0x1bab }
                java.lang.Object r3 = r3.invoke(r2, r8)     // Catch:{ all -> 0x1bab }
                java.util.List r3 = (java.util.List) r3     // Catch:{ all -> 0x1bab }
                if (r3 == 0) goto L_0x1bae
                java.util.Iterator r3 = r3.iterator()
            L_0x18df:
                boolean r4 = r3.hasNext()
                if (r4 == 0) goto L_0x1bae
                java.lang.Object r4 = r3.next()
                r5 = 16
                int[] r6 = new int[r5]     // Catch:{ all -> 0x1bab }
                r6 = {-102484248, -591729598, 524633732, 2071545422, -571334878, -1442894886, -1221172133, -556326666, -309137371, 766112042, -750591595, 46800382, -1689409794, 1971343706, 190374185, -960519396} // fill-array     // Catch:{ all -> 0x1bab }
                java.lang.String r5 = ""
                int r5 = android.text.TextUtils.getTrimmedLength(r5)     // Catch:{ all -> 0x1bab }
                int r5 = -r5
                r8 = r5 & 29
                r5 = r5 | 29
                int r8 = r8 + r5
                r5 = 1
                java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x1bab }
                c(r6, r8, r9)     // Catch:{ all -> 0x1bab }
                r5 = 0
                r6 = r9[r5]     // Catch:{ all -> 0x1bab }
                java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x1bab }
                java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch:{ all -> 0x1bab }
                r8 = 8
                int[] r9 = new int[r8]     // Catch:{ all -> 0x1bab }
                r9 = {1473631255, -2129876317, -534639510, 494766488, -1454453410, -887000300, 1854468731, -885148083} // fill-array     // Catch:{ all -> 0x1bab }
                int r10 = android.view.View.resolveSize(r5, r5)     // Catch:{ all -> 0x1bab }
                r11 = 14
                int r10 = r10 + r11
                r12 = 1
                java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x1bab }
                c(r9, r10, r13)     // Catch:{ all -> 0x1bab }
                r9 = r13[r5]     // Catch:{ all -> 0x1bab }
                java.lang.String r9 = (java.lang.String) r9     // Catch:{ all -> 0x1bab }
                r5 = 0
                java.lang.reflect.Method r6 = r6.getMethod(r9, r5)     // Catch:{ all -> 0x1bab }
                java.lang.Object r4 = r6.invoke(r4, r5)     // Catch:{ all -> 0x1bab }
                java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x1bab }
                r5 = 1
                java.lang.Object[] r6 = new java.lang.Object[r5]     // Catch:{ all -> 0x1bab }
                r9 = 0
                r6[r9] = r4     // Catch:{ all -> 0x1bab }
                java.lang.String r10 = "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001"
                r12 = 217(0xd9, float:3.04E-43)
                r13 = 37
                r14 = 158(0x9e, float:2.21E-43)
                int[] r12 = new int[]{r12, r13, r14, r9}     // Catch:{ all -> 0x1bab }
                java.lang.Object[] r13 = new java.lang.Object[r5]     // Catch:{ all -> 0x1bab }
                b(r5, r10, r12, r13)     // Catch:{ all -> 0x1bab }
                r5 = r13[r9]     // Catch:{ all -> 0x1bab }
                java.lang.String r5 = (java.lang.String) r5     // Catch:{ all -> 0x1bab }
                java.lang.Class r5 = java.lang.Class.forName(r5)     // Catch:{ all -> 0x1bab }
                r10 = 10
                int[] r10 = new int[r10]     // Catch:{ all -> 0x1bab }
                r10 = {1750167502, -1488203671, -68833829, 853474703, 809459639, 1397681599, -521929788, 231790763, 1796275461, 395938871} // fill-array     // Catch:{ all -> 0x1bab }
                int r12 = android.os.Process.getThreadPriority(r9)     // Catch:{ all -> 0x1bab }
                int r12 = r12 + 20
                r9 = 6
                int r12 = r12 >> r9
                int r9 = -r12
                int r9 = -r9
                r12 = 17
                r13 = r9 & 17
                r9 = r9 | r12
                int r13 = r13 + r9
                r9 = 1
                java.lang.Object[] r12 = new java.lang.Object[r9]     // Catch:{ all -> 0x1bab }
                c(r10, r13, r12)     // Catch:{ all -> 0x1bab }
                r10 = 0
                r12 = r12[r10]     // Catch:{ all -> 0x1bab }
                java.lang.String r12 = (java.lang.String) r12     // Catch:{ all -> 0x1bab }
                java.lang.Class[] r13 = new java.lang.Class[r9]     // Catch:{ all -> 0x1bab }
                java.lang.Class<java.lang.String> r9 = java.lang.String.class
                r13[r10] = r9     // Catch:{ all -> 0x1bab }
                java.lang.reflect.Method r5 = r5.getMethod(r12, r13)     // Catch:{ all -> 0x1bab }
                java.lang.Object r5 = r5.invoke(r2, r6)     // Catch:{ all -> 0x1bab }
                java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch:{ all -> 0x1bab }
                boolean r5 = r5.booleanValue()     // Catch:{ all -> 0x1bab }
                if (r5 == 0) goto L_0x1ba1
                int r5 = r4.length()
                r6 = 20
                if (r5 < r6) goto L_0x1ba1
                r5 = 0
            L_0x198e:
                int r6 = r4.length()
                int r9 = r6 * -183
                int r9 = -r9
                int r9 = -r9
                r10 = 3660(0xe4c, float:5.129E-42)
                r12 = r10 & r9
                r9 = r9 | r10
                int r12 = r12 + r9
                r9 = 19
                r10 = r9 ^ r37
                r13 = r9 & r37
                r10 = r10 | r13
                r13 = r10 ^ r6
                r10 = r10 & r6
                r10 = r10 | r13
                int r10 = ~r10
                int r13 = ~r6
                r14 = r13 ^ r25
                r15 = r13 & r25
                r14 = r14 | r15
                r15 = r14 ^ -20
                r16 = -20
                r14 = r14 & -20
                r14 = r14 | r15
                int r14 = ~r14
                r15 = r10 ^ r14
                r10 = r10 & r14
                r10 = r10 | r15
                int r10 = r10 * -184
                r14 = r12 & r10
                r10 = r10 | r12
                int r14 = r14 + r10
                r10 = r9 ^ r13
                r9 = r9 & r13
                r9 = r9 | r10
                int r9 = ~r9
                r10 = 19
                r12 = r10 ^ r37
                r10 = r10 & r37
                r10 = r10 | r12
                int r10 = ~r10
                r9 = r9 | r10
                int r10 = ~r6
                r10 = r10 | r37
                int r10 = ~r10
                r12 = r9 ^ r10
                r9 = r9 & r10
                r9 = r9 | r12
                int r9 = r9 * 184
                int r9 = ~r9
                int r14 = r14 - r9
                r9 = 1
                int r14 = r14 - r9
                r9 = r16 ^ r6
                r6 = r16 & r6
                r6 = r6 | r9
                int r6 = r6 * 184
                int r6 = r6 + r14
                if (r5 > r6) goto L_0x1ba1
                r6 = 20
                int r9 = r5 + 20
                java.lang.String r6 = r4.substring(r5, r9)
                r9 = 2
                java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x00c3 }
                r9 = 931995(0xe389b, float:1.306003E-39)
                java.lang.Integer r9 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x00c3 }
                r12 = 1
                r10[r12] = r9     // Catch:{ all -> 0x00c3 }
                r9 = 0
                r10[r9] = r6     // Catch:{ all -> 0x00c3 }
                r6 = 507135941(0x1e3a47c5, float:9.8616E-21)
                java.lang.Object r6 = com.facetec.sdk.jf.c((int) r6)     // Catch:{ all -> 0x00c3 }
                if (r6 != 0) goto L_0x1a4a
                java.lang.String r6 = ""
                int r6 = android.text.TextUtils.getTrimmedLength(r6)     // Catch:{ all -> 0x00c3 }
                int r12 = r6 + 24
                java.lang.String r6 = ""
                r9 = 0
                r13 = 48
                int r6 = android.text.TextUtils.indexOf(r6, r13, r9, r9)     // Catch:{ all -> 0x00c3 }
                r13 = 1
                int r6 = r6 + r13
                char r6 = (char) r6     // Catch:{ all -> 0x00c3 }
                java.lang.String r14 = ""
                int r14 = android.text.TextUtils.getOffsetBefore(r14, r9)     // Catch:{ all -> 0x00c3 }
                int r14 = r14 + 689
                byte r15 = (byte) r9     // Catch:{ all -> 0x00c3 }
                byte r8 = (byte) r15     // Catch:{ all -> 0x00c3 }
                byte r11 = (byte) r8     // Catch:{ all -> 0x00c3 }
                java.lang.Object[] r9 = new java.lang.Object[r13]     // Catch:{ all -> 0x00c3 }
                f(r15, r8, r11, r9)     // Catch:{ all -> 0x00c3 }
                r8 = 0
                r9 = r9[r8]     // Catch:{ all -> 0x00c3 }
                r17 = r9
                java.lang.String r17 = (java.lang.String) r17     // Catch:{ all -> 0x00c3 }
                r9 = 2
                java.lang.Class[] r11 = new java.lang.Class[r9]     // Catch:{ all -> 0x00c3 }
                java.lang.Class<java.lang.String> r9 = java.lang.String.class
                r11[r8] = r9     // Catch:{ all -> 0x00c3 }
                java.lang.Class r8 = java.lang.Integer.TYPE     // Catch:{ all -> 0x00c3 }
                r9 = 1
                r11[r9] = r8     // Catch:{ all -> 0x00c3 }
                r15 = -828308501(0xffffffffcea103eb, float:-1.35069427E9)
                r16 = 0
                r13 = r6
                r18 = r11
                java.lang.Object r6 = com.facetec.sdk.jf.c(r12, r13, r14, r15, r16, r17, r18)     // Catch:{ all -> 0x00c3 }
            L_0x1a4a:
                java.lang.reflect.Method r6 = (java.lang.reflect.Method) r6     // Catch:{ all -> 0x00c3 }
                r8 = 0
                java.lang.Object r6 = r6.invoke(r8, r10)     // Catch:{ all -> 0x00c3 }
                java.lang.Long r6 = (java.lang.Long) r6     // Catch:{ all -> 0x00c3 }
                long r8 = r6.longValue()     // Catch:{ all -> 0x00c3 }
                r6 = 453747315(0x1b0ba273, float:1.1550301E-22)
                long r10 = (long) r6
                int r6 = java.lang.Thread.activeCount()
                r12 = 471(0x1d7, float:6.6E-43)
                long r12 = (long) r12
                long r14 = r12 * r10
                long r12 = r12 * r8
                long r12 = r12 + r14
                r14 = -470(0xfffffffffffffe2a, float:NaN)
                long r14 = (long) r14
                long r16 = r10 | r8
                long r16 = r16 * r14
                long r16 = r16 + r12
                r57 = r2
                r13 = r3
                r12 = -1
                long r2 = (long) r12
                long r38 = r10 ^ r2
                long r40 = r8 ^ r2
                long r38 = r38 | r40
                long r38 = r38 ^ r2
                r18 = r13
                long r12 = (long) r6
                long r42 = r40 | r12
                long r42 = r42 ^ r2
                long r38 = r38 | r42
                long r42 = r12 ^ r2
                long r42 = r42 | r10
                long r8 = r42 | r8
                long r8 = r8 ^ r2
                long r38 = r38 | r8
                long r14 = r14 * r38
                long r14 = r14 + r16
                r6 = 470(0x1d6, float:6.59E-43)
                r16 = r4
                r17 = r5
                long r4 = (long) r6
                long r10 = r40 | r10
                long r10 = r10 | r12
                long r2 = r2 ^ r10
                long r2 = r2 | r8
                long r4 = r4 * r2
                long r4 = r4 + r14
                r2 = 1183900232(0x4690e248, float:18545.14)
                long r2 = (long) r2
                long r4 = r4 + r2
                long r2 = r4 >> r28
                int r3 = (int) r2
                java.lang.Runtime r2 = java.lang.Runtime.getRuntime()
                long r8 = r2.totalMemory()
                int r2 = (int) r8
                r6 = 791128537(0x2f27a9d9, float:1.5248904E-10)
                r8 = r6 | r2
                int r8 = r8 * -859
                r9 = 1464515202(0x574aba82, float:2.22902394E14)
                int r8 = r8 + r9
                int r9 = ~r2
                r6 = r6 | r9
                int r6 = ~r6
                r10 = -637708754(0xffffffffd9fd562e, float:-8.9134906E15)
                r2 = r2 | r10
                int r2 = ~r2
                r2 = r2 | r6
                int r2 = r2 * 859
                int r2 = r2 + r8
                r6 = -646097874(0xffffffffd97d542e, float:-4.45660785E15)
                r6 = r6 | r9
                int r6 = ~r6
                r8 = 8389120(0x800200, float:1.1755661E-38)
                r6 = r6 | r8
                int r6 = r6 * 859
                int r6 = r6 + r2
                r2 = r3 & r6
                int r3 = (int) r4
                r4 = -269865569(0xffffffffefea2d9f, float:-1.4494929E29)
                r4 = r4 | r37
                int r4 = ~r4
                r5 = 440391537(0x1a3fd771, float:3.9671906E-23)
                r5 = r5 | r7
                int r5 = ~r5
                r4 = r4 | r5
                int r4 = r4 * 520
                r5 = 1336862909(0x4faee8bd, float:5.8689766E9)
                int r4 = r4 + r5
                r5 = -440391538(0xffffffffe5c0288e, float:-1.1343031E23)
                r5 = r5 | r37
                int r5 = ~r5
                r6 = -1877617948(0xffffffff9015d2e4, float:-2.9547533E-29)
                r6 = r6 | r7
                int r6 = ~r6
                r5 = r5 | r6
                int r5 = r5 * -1040
                int r5 = r5 + r4
                r4 = 1877617947(0x6fea2d1b, float:1.4494804E29)
                r4 = r4 | r37
                int r4 = ~r4
                r8 = 170525969(0xa2a0511, float:8.186155E-33)
                r4 = r4 | r8
                r4 = r4 | r6
                int r4 = r4 * 520
                int r4 = r4 + r5
                r3 = r3 & r4
                r4 = r2 ^ r3
                r2 = r2 & r3
                r2 = r2 | r4
                r3 = 1245577864(0x4a3e0288, float:3113122.0)
                if (r2 != r3) goto L_0x1b8e
                r2 = 5
                java.lang.Object[] r3 = new java.lang.Object[r2]
                r2 = 1
                int[] r4 = new int[r2]
                r5 = 0
                r3[r5] = r4
                int[] r6 = new int[r2]
                r3[r2] = r6
                int[] r8 = new int[r2]
                r2 = 2
                r3[r2] = r8
                r2 = r7 & -71
                r9 = r37 & 70
                r2 = r2 | r9
                int[] r4 = (int[]) r4
                r4[r5] = r7
                int[] r6 = (int[]) r6
                r6[r5] = r2
                r2 = 4
                r4 = 0
                r3[r2] = r4
                r2 = 3
                r3[r2] = r4
                r2 = -709005813(0xffffffffd5bd6e0b, float:-2.60350411E13)
                r4 = r2 | r37
                int r4 = ~r4
                r5 = 381558193(0x16be1db1, float:3.0714893E-25)
                r4 = r4 | r5
                int r4 = r4 * -602
                r6 = 1817714115(0x6c581dc3, float:1.0450741E27)
                int r4 = r4 + r6
                r2 = r2 | r7
                int r2 = ~r2
                r6 = 33690032(0x20211b0, float:9.555968E-38)
                r2 = r2 | r6
                r6 = 1056873973(0x3efe9df5, float:0.49729887)
                r6 = r37 | r6
                int r6 = ~r6
                r2 = r2 | r6
                int r2 = r2 * -301
                int r2 = r2 + r4
                r4 = r37 | r5
                int r4 = ~r4
                int r4 = r4 * 301
                int r4 = r4 + r2
                r2 = 16
                r5 = r4 ^ 16
                r4 = r4 & r2
                r2 = 1
                int r4 = r4 << r2
                int r5 = r5 + r4
                int r2 = -r5
                int r2 = -r2
                r4 = r1 & r2
                r2 = r2 | r1
                int r4 = r4 + r2
                r2 = 13
                int r5 = r4 << 13
                r2 = r4 & r5
                int r2 = ~r2
                r4 = r4 | r5
                r2 = r2 & r4
                r4 = 17
                int r5 = r2 >>> 17
                r4 = r2 & r5
                int r4 = ~r4
                r2 = r2 | r5
                r2 = r2 & r4
                r4 = 5
                int r5 = r2 << 5
                int r4 = ~r5
                r4 = r4 & r2
                int r2 = ~r2
                r2 = r2 & r5
                r2 = r2 | r4
                int[] r8 = (int[]) r8
                r4 = 0
                r8[r4] = r2
            L_0x1b8b:
                r2 = 1
                goto L_0x1c18
            L_0x1b8e:
                r2 = 1
                r3 = r17 & 1
                r4 = r17 | 1
                int r5 = r3 + r4
                r2 = r57
                r4 = r16
                r3 = r18
                r8 = 8
                r11 = 14
                goto L_0x198e
            L_0x1ba1:
                r57 = r2
                r18 = r3
                r2 = r57
                r3 = r18
                goto L_0x18df
            L_0x1bab:
                r0 = move-exception
                r1 = r0
                goto L_0x1c23
            L_0x1bae:
                r2 = 5
                java.lang.Object[] r3 = new java.lang.Object[r2]
                r2 = 1
                int[] r4 = new int[r2]
                r5 = 0
                r3[r5] = r4
                int[] r6 = new int[r2]
                r3[r2] = r6
                int[] r8 = new int[r2]
                r2 = 2
                r3[r2] = r8
                int[] r4 = (int[]) r4
                r4[r5] = r7
                int[] r6 = (int[]) r6
                r6[r5] = r7
                r2 = 4
                r4 = 0
                r3[r2] = r4
                r2 = 3
                r3[r2] = r4
                r2 = -923169662(0xffffffffc8f98c82, float:-511076.06)
                r2 = r2 | r7
                int r2 = ~r2
                r4 = 16920616(0x1023028, float:2.391178E-38)
                r2 = r2 | r4
                int r2 = r2 * 576
                r4 = -9077659(0xffffffffff757c65, float:-3.2630675E38)
                int r2 = r2 + r4
                r4 = -906249046(0xffffffffc9fbbcaa, float:-2062229.2)
                r4 = r37 | r4
                int r4 = ~r4
                r5 = 150473728(0x8f80c00, float:1.4928778E-33)
                r4 = r4 | r5
                r5 = 576(0x240, float:8.07E-43)
                r6 = 1156340224(0x44ec5a00, float:1890.8125)
                int r2 = android.support.v4.media.session.h.k(r4, r5, r2, r6)
                int r2 = -r2
                int r2 = -r2
                r4 = r1 & r2
                r2 = r2 | r1
                int r4 = r4 + r2
                r2 = 13
                int r5 = r4 << 13
                r2 = r4 & r5
                int r2 = ~r2
                r4 = r4 | r5
                r2 = r2 & r4
                r4 = 17
                int r5 = r2 >>> 17
                r4 = r2 & r5
                int r4 = ~r4
                r2 = r2 | r5
                r2 = r2 & r4
                r4 = 5
                int r5 = r2 << 5
                r4 = r2 & r5
                int r4 = ~r4
                r2 = r2 | r5
                r2 = r2 & r4
                int[] r8 = (int[]) r8
                r4 = 0
                r8[r4] = r2
                goto L_0x1b8b
            L_0x1c18:
                r5 = r3[r2]
                int[] r5 = (int[]) r5
                r2 = r5[r4]
                if (r2 == r7) goto L_0x1c21
                return r3
            L_0x1c21:
                r2 = 6
                goto L_0x1c2b
            L_0x1c23:
                java.lang.Throwable r2 = r1.getCause()
                if (r2 == 0) goto L_0x1c2a
                throw r2
            L_0x1c2a:
                throw r1
            L_0x1c2b:
                int[] r2 = new int[r2]
                r2 = {-1572289223, 528285509, -1413875048, 1997980291, 1762974366, 1447376074} // fill-array
                r3 = 0
                float r4 = android.graphics.PointF.length(r3, r3)
                int r4 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
                int r3 = -r4
                r4 = 12
                r5 = r3 | 12
                r6 = 1
                int r5 = r5 << r6
                r3 = r3 ^ r4
                int r5 = r5 - r3
                java.lang.Object[] r3 = new java.lang.Object[r6]
                c(r2, r5, r3)
                r2 = 0
                r3 = r3[r2]
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object[] r4 = new java.lang.Object[r6]     // Catch:{ all -> 0x00c3 }
                r4[r2] = r3     // Catch:{ all -> 0x00c3 }
                r3 = 438109553(0x1a1d0571, float:3.2471235E-23)
                java.lang.Object r5 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x00c3 }
                if (r5 != 0) goto L_0x1c94
                r3 = 0
                float r5 = android.util.TypedValue.complexToFraction(r2, r3, r3)     // Catch:{ all -> 0x00c3 }
                int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                r5 = 23
                int r8 = r3 + 23
                int r3 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x00c3 }
                r5 = 16
                int r3 = r3 >> r5
                int r3 = r3 + 24219
                char r9 = (char) r3     // Catch:{ all -> 0x00c3 }
                java.lang.String r3 = ""
                r5 = 48
                int r3 = android.text.TextUtils.indexOf(r3, r5, r2)     // Catch:{ all -> 0x00c3 }
                int r10 = r3 + 2020
                byte r3 = (byte) r2     // Catch:{ all -> 0x00c3 }
                byte r5 = (byte) r3     // Catch:{ all -> 0x00c3 }
                r6 = 1
                int r15 = r5 + 1
                byte r11 = (byte) r15     // Catch:{ all -> 0x00c3 }
                java.lang.Object[] r12 = new java.lang.Object[r6]     // Catch:{ all -> 0x00c3 }
                f(r3, r5, r11, r12)     // Catch:{ all -> 0x00c3 }
                r3 = r12[r2]     // Catch:{ all -> 0x00c3 }
                r13 = r3
                java.lang.String r13 = (java.lang.String) r13     // Catch:{ all -> 0x00c3 }
                java.lang.Class[] r14 = new java.lang.Class[r6]     // Catch:{ all -> 0x00c3 }
                java.lang.Class<java.lang.String> r3 = java.lang.String.class
                r14[r2] = r3     // Catch:{ all -> 0x00c3 }
                r11 = -897171105(0xffffffffca86415f, float:-4399279.5)
                r12 = 0
                java.lang.Object r5 = com.facetec.sdk.jf.c(r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x00c3 }
            L_0x1c94:
                java.lang.reflect.Method r5 = (java.lang.reflect.Method) r5     // Catch:{ all -> 0x00c3 }
                r2 = 0
                java.lang.Object r3 = r5.invoke(r2, r4)     // Catch:{ all -> 0x00c3 }
                java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x00c3 }
                long r2 = r3.longValue()     // Catch:{ all -> 0x00c3 }
                r4 = 1305448399(0x4dcf8fcf, float:4.35288544E8)
                long r4 = (long) r4
                int r6 = android.os.Process.myUid()
                r8 = 491(0x1eb, float:6.88E-43)
                long r8 = (long) r8
                long r8 = r8 * r4
                r10 = -489(0xfffffffffffffe17, float:NaN)
                long r10 = (long) r10
                long r10 = r10 * r2
                long r10 = r10 + r8
                r8 = -490(0xfffffffffffffe16, float:NaN)
                long r8 = (long) r8
                r12 = -1
                long r12 = (long) r12
                long r14 = r4 ^ r12
                long r2 = r2 ^ r12
                long r16 = r14 | r2
                long r6 = (long) r6
                long r18 = r6 ^ r12
                long r16 = r16 | r18
                long r8 = r8 * r16
                long r8 = r8 + r10
                r10 = 490(0x1ea, float:6.87E-43)
                long r10 = (long) r10
                long r4 = r4 | r2
                long r4 = r4 ^ r12
                long r2 = r2 | r6
                long r2 = r2 ^ r12
                long r2 = r2 | r4
                long r2 = r2 * r10
                long r2 = r2 + r8
                long r10 = r10 * r14
                long r10 = r10 + r2
                r2 = -1603557027(0xffffffffa06ba95d, float:-1.9961312E-19)
                long r2 = (long) r2
                long r10 = r10 + r2
                long r2 = r10 >> r28
                int r3 = (int) r2
                int r2 = java.lang.Thread.activeCount()
                r4 = 1570177081(0x5d970039, float:1.36009492E18)
                r5 = r4 | r2
                int r5 = ~r5
                r6 = -1572842044(0xffffffffa24055c4, float:-2.6066256E-18)
                r5 = r5 | r6
                int r5 = r5 * 336
                r6 = 501358106(0x1de21e1a, float:5.9852826E-21)
                int r5 = r5 + r6
                r6 = -1287563804(0xffffffffb34155e4, float:-4.501443E-8)
                r7 = r6 | r2
                int r7 = ~r7
                r8 = 1284898841(0x4c960019, float:7.86434E7)
                r7 = r7 | r8
                int r7 = r7 * -168
                int r7 = r7 + r5
                int r2 = ~r2
                r2 = r2 | r6
                int r2 = ~r2
                r2 = r2 | r4
                int r2 = r2 * 168
                int r2 = r2 + r7
                r2 = r2 & r3
                int r3 = (int) r10
                int r4 = android.support.v4.media.session.h.h()
                int r5 = ~r4
                r6 = -1123501568(0xffffffffbd08ba00, float:-0.03338051)
                r6 = r6 | r5
                int r6 = ~r6
                r7 = 10551721(0xa101a9, float:1.478611E-38)
                r6 = r6 | r7
                r8 = 1734239318(0x675e6456, float:1.0502162E24)
                r5 = r5 | r8
                int r5 = ~r5
                r5 = r5 | r6
                int r5 = r5 * 464
                r6 = -1522751483(0xffffffffa53ca805, float:-1.6363328E-16)
                int r5 = r5 + r6
                r6 = -1112949847(0xffffffffbda9bba9, float:-0.082877465)
                r6 = r6 | r4
                int r6 = r6 * -464
                int r6 = r6 + r5
                r4 = r4 | r8
                int r4 = ~r4
                r4 = r4 | r7
                int r4 = r4 * 464
                int r4 = r4 + r6
                r3 = r3 & r4
                r4 = r2 ^ r3
                r2 = r2 & r3
                r2 = r2 | r4
                if (r2 == 0) goto L_0x1de7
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
                r2 = r56
                r7 = r2 ^ 50
                int[] r4 = (int[]) r4
                r4[r5] = r2
                int[] r6 = (int[]) r6
                r6[r5] = r7
                r4 = 4
                r5 = 0
                r3[r4] = r5
                r4 = 3
                r3[r4] = r5
                int r4 = android.os.Process.myTid()
                r5 = 221069257(0xd2d3fc9, float:5.338652E-31)
                r6 = r4 | r5
                int r6 = ~r6
                r7 = 869494748(0x33d36fdc, float:9.8458E-8)
                r6 = r6 | r7
                int r6 = r6 * 56
                r8 = 146684957(0x8be3c1d, float:1.1449342E-33)
                int r6 = r6 + r8
                int r4 = ~r4
                r4 = r4 | r7
                int r4 = ~r4
                r4 = r4 | r5
                int r4 = r4 * 56
                int r4 = r4 + r6
                r5 = 16
                r6 = r4 & 16
                r4 = r4 | r5
                int r6 = r6 + r4
                int r4 = r6 * 522
                int r5 = r1 * -520
                int r5 = -r5
                int r5 = -r5
                r7 = r4 ^ r5
                r4 = r4 & r5
                r5 = 1
                int r4 = r4 << r5
                int r7 = r7 + r4
                r4 = r37 ^ r1
                r5 = r37 & r1
                r4 = r4 | r5
                int r4 = ~r4
                r5 = r6 ^ r4
                r4 = r4 & r6
                r4 = r4 | r5
                int r4 = r4 * -1042
                int r4 = r4 + r7
                r5 = r1 ^ r2
                r7 = r1 & r2
                r5 = r5 | r7
                int r5 = r5 * 521
                int r5 = -r5
                int r5 = -r5
                r7 = r4 ^ r5
                r4 = r4 & r5
                r5 = 1
                int r4 = r4 << r5
                int r7 = r7 + r4
                int r4 = ~r6
                int r5 = ~r1
                r8 = r4 ^ r5
                r4 = r4 & r5
                r4 = r4 | r8
                int r4 = ~r4
                int r5 = ~r6
                r8 = r5 ^ r2
                r5 = r5 & r2
                r5 = r5 | r8
                int r5 = ~r5
                r8 = r4 ^ r5
                r4 = r4 & r5
                r4 = r4 | r8
                r5 = r37 | r6
                r6 = r5 ^ r1
                r5 = r5 & r1
                r5 = r5 | r6
                int r5 = ~r5
                r6 = r4 ^ r5
                r4 = r4 & r5
                r4 = r4 | r6
                int r4 = r4 * 521
                int r4 = r4 + r7
                r5 = 13
                int r6 = r4 << 13
                int r5 = ~r6
                r5 = r5 & r4
                int r4 = ~r4
                r4 = r4 & r6
                r4 = r4 | r5
                r5 = 17
                int r6 = r4 >>> 17
                r5 = r4 & r6
                int r5 = ~r5
                r4 = r4 | r6
                r4 = r4 & r5
                r5 = 5
                int r6 = r4 << 5
                r7 = r4 & r6
                int r7 = ~r7
                r4 = r4 | r6
                r4 = r4 & r7
                r6 = 2
                r7 = r3[r6]
                int[] r7 = (int[]) r7
                r8 = 0
                r7[r8] = r4
                r4 = 1
                r5 = 0
                goto L_0x1e6a
            L_0x1de7:
                r2 = r56
                r5 = 5
                r6 = 2
                r8 = 0
                java.lang.Object[] r3 = new java.lang.Object[r5]
                r4 = 1
                int[] r5 = new int[r4]
                r3[r8] = r5
                int[] r7 = new int[r4]
                r3[r4] = r7
                int[] r9 = new int[r4]
                r3[r6] = r9
                int[] r5 = (int[]) r5
                r5[r8] = r2
                int[] r7 = (int[]) r7
                r7[r8] = r2
                r4 = 4
                r5 = 0
                r3[r4] = r5
                r4 = 3
                r3[r4] = r5
                java.lang.Thread r4 = java.lang.Thread.currentThread()
                long r4 = r4.getId()
                int r5 = (int) r4
                r4 = -33607687(0xfffffffffdff2ff9, float:-4.2400278E37)
                r6 = r4 | r5
                int r6 = ~r6
                int r7 = ~r5
                r8 = -149819162(0xfffffffff711f0e6, float:-2.9600353E33)
                r8 = r8 | r7
                int r8 = ~r8
                r6 = r6 | r8
                int r6 = r6 * 920
                r8 = -1500940627(0xffffffffa68976ad, float:-9.538452E-16)
                int r6 = r6 + r8
                r8 = -907137159(0xffffffffc9ee2f79, float:-1951215.1)
                r8 = r8 | r7
                int r8 = ~r8
                r9 = 33607686(0x200d006, float:9.463655E-38)
                r8 = r8 | r9
                int r8 = r8 * 920
                int r8 = r8 + r6
                r4 = r4 | r7
                int r4 = ~r4
                r6 = -873529473(0xffffffffcbeeff7f, float:-3.132595E7)
                r6 = r6 | r5
                int r6 = ~r6
                r4 = r4 | r6
                r6 = -149819162(0xfffffffff711f0e6, float:-2.9600353E33)
                r5 = r5 | r6
                int r5 = ~r5
                r4 = r4 | r5
                int r4 = r4 * 920
                int r4 = r4 + r8
                int r4 = -r4
                int r4 = -r4
                r5 = r1 ^ r4
                r4 = r4 & r1
                r6 = 1
                int r4 = r4 << r6
                int r5 = r5 + r4
                r4 = 13
                int r6 = r5 << 13
                int r4 = ~r6
                r4 = r4 & r5
                int r5 = ~r5
                r5 = r5 & r6
                r4 = r4 | r5
                r5 = 17
                int r6 = r4 >>> 17
                r5 = r4 & r6
                int r5 = ~r5
                r4 = r4 | r6
                r4 = r4 & r5
                r5 = 5
                int r6 = r4 << 5
                r4 = r4 ^ r6
                r5 = 2
                r6 = r3[r5]
                int[] r6 = (int[]) r6
                r5 = 0
                r6[r5] = r4
                r4 = 1
            L_0x1e6a:
                r6 = r3[r4]
                int[] r6 = (int[]) r6
                r6 = r6[r5]
                if (r6 == r2) goto L_0x1e73
                return r3
            L_0x1e73:
                java.lang.String r3 = "\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000"
                r6 = 97
                r7 = 17
                r8 = 20
                int[] r6 = new int[]{r5, r8, r6, r7}
                java.lang.Object[] r7 = new java.lang.Object[r4]
                b(r5, r3, r6, r7)
                r3 = r7[r5]
                java.lang.String r3 = (java.lang.String) r3
                java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x00c3 }
                r6[r5] = r3     // Catch:{ all -> 0x00c3 }
                r3 = 438109553(0x1a1d0571, float:3.2471235E-23)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x00c3 }
                if (r3 != 0) goto L_0x1ed5
                int r3 = android.view.ViewConfiguration.getScrollBarFadeDuration()     // Catch:{ all -> 0x00c3 }
                r4 = 16
                int r3 = r3 >> r4
                r5 = 23
                int r38 = 23 - r3
                int r3 = android.view.ViewConfiguration.getEdgeSlop()     // Catch:{ all -> 0x00c3 }
                int r3 = r3 >> r4
                int r3 = 24219 - r3
                char r3 = (char) r3     // Catch:{ all -> 0x00c3 }
                r4 = 0
                int r5 = android.graphics.Color.argb(r4, r4, r4, r4)     // Catch:{ all -> 0x00c3 }
                int r5 = 2019 - r5
                byte r7 = (byte) r4     // Catch:{ all -> 0x00c3 }
                byte r8 = (byte) r7     // Catch:{ all -> 0x00c3 }
                r9 = 1
                int r15 = r8 + 1
                byte r10 = (byte) r15     // Catch:{ all -> 0x00c3 }
                java.lang.Object[] r11 = new java.lang.Object[r9]     // Catch:{ all -> 0x00c3 }
                f(r7, r8, r10, r11)     // Catch:{ all -> 0x00c3 }
                r7 = r11[r4]     // Catch:{ all -> 0x00c3 }
                r43 = r7
                java.lang.String r43 = (java.lang.String) r43     // Catch:{ all -> 0x00c3 }
                java.lang.Class[] r7 = new java.lang.Class[r9]     // Catch:{ all -> 0x00c3 }
                java.lang.Class<java.lang.String> r8 = java.lang.String.class
                r7[r4] = r8     // Catch:{ all -> 0x00c3 }
                r41 = -897171105(0xffffffffca86415f, float:-4399279.5)
                r42 = 0
                r39 = r3
                r40 = r5
                r44 = r7
                java.lang.Object r3 = com.facetec.sdk.jf.c(r38, r39, r40, r41, r42, r43, r44)     // Catch:{ all -> 0x00c3 }
            L_0x1ed5:
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x00c3 }
                r4 = 0
                java.lang.Object r3 = r3.invoke(r4, r6)     // Catch:{ all -> 0x00c3 }
                java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x00c3 }
                long r3 = r3.longValue()     // Catch:{ all -> 0x00c3 }
                r5 = 651767777(0x26d92fe1, float:1.5070377E-15)
                long r5 = (long) r5
                long r7 = android.os.SystemClock.uptimeMillis()
                int r8 = (int) r7
                r7 = -523(0xfffffffffffffdf5, float:NaN)
                long r9 = (long) r7
                long r9 = r9 * r5
                r7 = 263(0x107, float:3.69E-43)
                long r14 = (long) r7
                long r14 = r14 * r3
                long r14 = r14 + r9
                r7 = 262(0x106, float:3.67E-43)
                long r9 = (long) r7
                long r16 = r5 ^ r12
                long r16 = r16 | r3
                long r16 = r16 ^ r12
                long r3 = r3 ^ r12
                long r5 = r5 | r3
                long r5 = r5 ^ r12
                long r18 = r16 | r5
                long r7 = (long) r8
                long r23 = r3 | r7
                long r23 = r23 ^ r12
                long r18 = r18 | r23
                long r18 = r18 * r9
                long r18 = r18 + r14
                r11 = -786(0xfffffffffffffcee, float:NaN)
                long r14 = (long) r11
                long r14 = r14 * r5
                long r14 = r14 + r18
                long r7 = r7 ^ r12
                long r3 = r3 | r7
                long r3 = r3 ^ r12
                long r3 = r3 | r16
                long r3 = r3 | r5
                long r9 = r9 * r3
                long r9 = r9 + r14
                r3 = -949876405(0xffffffffc762094b, float:-57865.293)
                long r3 = (long) r3
                long r9 = r9 + r3
                long r3 = r9 >> r28
                int r4 = (int) r3
                r3 = -112533683(0xfffffffff94adf4d, float:-6.5835815E34)
                r5 = r3 | r2
                int r5 = ~r5
                r6 = -1324692731(0xffffffffb10acb05, float:-2.0197046E-9)
                r5 = r5 | r6
                int r5 = r5 * -502
                r6 = -1476225946(0xffffffffa8029466, float:-7.2486284E-15)
                int r5 = r5 + r6
                r6 = r37 | -3
                int r6 = ~r6
                int r6 = r6 * -502
                int r6 = r6 + r5
                r5 = -1324692729(0xffffffffb10acb07, float:-2.019705E-9)
                r5 = r5 | r2
                int r5 = ~r5
                r3 = r3 | r5
                int r3 = r3 * 502
                int r3 = r3 + r6
                r3 = r3 & r4
                int r4 = (int) r9
                int r5 = android.os.Process.myTid()
                int r6 = ~r5
                r7 = -168068609(0xfffffffff5fb79ff, float:-6.375688E32)
                r7 = r7 | r6
                int r7 = ~r7
                r8 = -1269157802(0xffffffffb45a3056, float:-2.0320417E-7)
                r7 = r7 | r8
                int r7 = r7 * 220
                r8 = 247150873(0xebb3919, float:4.6154042E-30)
                int r7 = r7 + r8
                r8 = -1269073537(0xffffffffb45b797f, float:-2.0440164E-7)
                r6 = r6 | r8
                int r6 = ~r6
                r8 = -168152874(0xfffffffff5fa30d6, float:-6.3430895E32)
                r6 = r6 | r8
                int r6 = r6 * -440
                int r6 = r6 + r7
                r7 = -168068609(0xfffffffff5fb79ff, float:-6.375688E32)
                r5 = r5 | r7
                int r5 = r5 * 220
                int r5 = r5 + r6
                r4 = r4 & r5
                r3 = r3 | r4
                if (r3 == 0) goto L_0x2005
                r3 = 5
                java.lang.Object[] r4 = new java.lang.Object[r3]
                r3 = 1
                int[] r5 = new int[r3]
                r6 = 0
                r4[r6] = r5
                int[] r7 = new int[r3]
                r4[r3] = r7
                int[] r8 = new int[r3]
                r3 = 2
                r4[r3] = r8
                r3 = r2 & -61
                r8 = r37 & 60
                r3 = r3 | r8
                int[] r5 = (int[]) r5
                r5[r6] = r2
                int[] r7 = (int[]) r7
                r7[r6] = r3
                r3 = 4
                r5 = 0
                r4[r3] = r5
                r3 = 3
                r4[r3] = r5
                long r5 = android.os.SystemClock.elapsedRealtime()
                int r3 = (int) r5
                int r5 = ~r3
                r6 = -457924093(0xffffffffe4b4a203, float:-2.6656705E22)
                r7 = r6 | r5
                int r7 = ~r7
                r8 = -632639914(0xffffffffda4aae56, float:-1.42624074E16)
                r9 = r8 | r5
                int r9 = ~r9
                r7 = r7 | r9
                int r7 = r7 * -867
                r9 = 1716751220(0x66538b74, float:2.4974795E23)
                int r7 = r7 + r9
                r6 = r6 | r3
                int r6 = ~r6
                r9 = 16863656(0x10151a8, float:2.3752143E-38)
                r6 = r6 | r9
                r8 = r8 | r3
                int r8 = ~r8
                r6 = r6 | r8
                int r6 = r6 * -1734
                int r6 = r6 + r7
                r7 = -16863657(0xfffffffffefeae57, float:-1.6926457E38)
                r5 = r5 | r7
                int r5 = ~r5
                r7 = -441060437(0xffffffffe5b5f3ab, float:-1.074054E23)
                r7 = r7 | r3
                int r7 = ~r7
                r5 = r5 | r7
                r7 = -615776258(0xffffffffdb4bfffe, float:-5.7420887E16)
                r3 = r3 | r7
                int r3 = ~r3
                r3 = r3 | r5
                r5 = 867(0x363, float:1.215E-42)
                r7 = 16
                int r3 = android.support.v4.media.session.h.k(r3, r5, r6, r7)
                int r3 = -r3
                int r3 = -r3
                r5 = r1 ^ r3
                r3 = r3 & r1
                r6 = 1
                int r3 = r3 << r6
                int r5 = r5 + r3
                r3 = 13
                int r6 = r5 << 13
                int r3 = ~r6
                r3 = r3 & r5
                int r5 = ~r5
                r5 = r5 & r6
                r3 = r3 | r5
                r5 = 17
                int r6 = r3 >>> 17
                int r5 = ~r6
                r5 = r5 & r3
                int r3 = ~r3
                r3 = r3 & r6
                r3 = r3 | r5
                r5 = 5
                int r6 = r3 << 5
                r7 = r3 & r6
                int r7 = ~r7
                r3 = r3 | r6
                r3 = r3 & r7
                r6 = 2
                r7 = r4[r6]
                int[] r7 = (int[]) r7
                r8 = 0
                r7[r8] = r3
                r3 = 1
                r5 = 0
                goto L_0x20a2
            L_0x2005:
                r5 = 5
                r6 = 2
                r8 = 0
                java.lang.Object[] r4 = new java.lang.Object[r5]
                r3 = 1
                int[] r5 = new int[r3]
                r4[r8] = r5
                int[] r7 = new int[r3]
                r4[r3] = r7
                int[] r9 = new int[r3]
                r4[r6] = r9
                int[] r5 = (int[]) r5
                r5[r8] = r2
                int[] r7 = (int[]) r7
                r7[r8] = r2
                r3 = 4
                r5 = 0
                r4[r3] = r5
                r3 = 3
                r4[r3] = r5
                r3 = -478028042(0xffffffffe381def6, float:-4.791392E21)
                r3 = r3 | r2
                int r3 = r3 * -381
                r5 = 949809936(0x389cf310, float:7.4839336E-5)
                int r3 = r3 + r5
                r5 = 578915926(0x22818e56, float:3.5116224E-18)
                r5 = r37 | r5
                int r5 = ~r5
                r6 = -1023323930(0xffffffffc30150e6, float:-129.31601)
                r5 = r5 | r6
                r6 = 381(0x17d, float:5.34E-43)
                r7 = 1740057189(0x67b72a65, float:1.7299502E24)
                int r3 = android.support.v4.media.session.h.k(r5, r6, r3, r7)
                int r5 = com.facetec.sdk.gd.AnonymousClass31.c()
                int r6 = r3 * 491
                int r7 = r1 * -489
                int r7 = -r7
                int r7 = -r7
                r8 = r6 & r7
                r6 = r6 | r7
                int r8 = r8 + r6
                int r6 = ~r3
                int r7 = ~r1
                r9 = r6 ^ r7
                r10 = r6 & r7
                r9 = r9 | r10
                int r10 = ~r5
                r11 = r9 ^ r10
                r9 = r9 & r10
                r9 = r9 | r11
                int r9 = r9 * -490
                r10 = r8 | r9
                r11 = 1
                int r10 = r10 << r11
                r8 = r8 ^ r9
                int r10 = r10 - r8
                int r8 = ~r1
                r3 = r3 | r8
                int r3 = ~r3
                r5 = r5 | r7
                int r5 = ~r5
                r7 = r3 ^ r5
                r3 = r3 & r5
                r3 = r3 | r7
                int r3 = r3 * 490
                r5 = r10 | r3
                r7 = 1
                int r5 = r5 << r7
                r3 = r3 ^ r10
                int r5 = r5 - r3
                int r6 = r6 * 490
                int r3 = -r6
                int r3 = -r3
                r6 = r5 | r3
                int r6 = r6 << r7
                r3 = r3 ^ r5
                int r6 = r6 - r3
                r3 = 13
                int r5 = r6 << 13
                int r3 = ~r5
                r3 = r3 & r6
                int r6 = ~r6
                r5 = r5 & r6
                r3 = r3 | r5
                r5 = 17
                int r6 = r3 >>> 17
                r5 = r3 & r6
                int r5 = ~r5
                r3 = r3 | r6
                r3 = r3 & r5
                r5 = 5
                int r6 = r3 << 5
                int r5 = ~r6
                r5 = r5 & r3
                int r3 = ~r3
                r3 = r3 & r6
                r3 = r3 | r5
                r5 = 2
                r6 = r4[r5]
                int[] r6 = (int[]) r6
                r5 = 0
                r6[r5] = r3
                r3 = 1
            L_0x20a2:
                r6 = r4[r3]
                int[] r6 = (int[]) r6
                r6 = r6[r5]
                if (r6 == r2) goto L_0x20ab
                return r4
            L_0x20ab:
                java.lang.String r4 = "\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001"
                r6 = 36
                r7 = 20
                int[] r6 = new int[]{r7, r6, r5, r5}
                java.lang.Object[] r7 = new java.lang.Object[r3]
                b(r5, r4, r6, r7)
                r4 = r7[r5]
                java.lang.String r4 = (java.lang.String) r4
                java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch:{ all -> 0x00c3 }
                r6[r5] = r4     // Catch:{ all -> 0x00c3 }
                r3 = 649460466(0x26b5faf2, float:1.2627417E-15)
                java.lang.Object r4 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x00c3 }
                if (r4 != 0) goto L_0x210c
                int r3 = android.graphics.Color.alpha(r5)     // Catch:{ all -> 0x00c3 }
                r4 = 23
                int r38 = r3 + 23
                long r3 = android.widget.ExpandableListView.getPackedPositionForChild(r5, r5)     // Catch:{ all -> 0x00c3 }
                int r7 = (r3 > r26 ? 1 : (r3 == r26 ? 0 : -1))
                int r3 = 24218 - r7
                char r3 = (char) r3     // Catch:{ all -> 0x00c3 }
                int r4 = android.view.KeyEvent.getMaxKeyCode()     // Catch:{ all -> 0x00c3 }
                r7 = 16
                int r4 = r4 >> r7
                int r4 = 2019 - r4
                byte r7 = (byte) r5     // Catch:{ all -> 0x00c3 }
                byte r8 = (byte) r7     // Catch:{ all -> 0x00c3 }
                r9 = 2
                int r10 = r8 + 2
                byte r9 = (byte) r10     // Catch:{ all -> 0x00c3 }
                r10 = 1
                java.lang.Object[] r11 = new java.lang.Object[r10]     // Catch:{ all -> 0x00c3 }
                f(r7, r8, r9, r11)     // Catch:{ all -> 0x00c3 }
                r7 = r11[r5]     // Catch:{ all -> 0x00c3 }
                r43 = r7
                java.lang.String r43 = (java.lang.String) r43     // Catch:{ all -> 0x00c3 }
                java.lang.Class[] r7 = new java.lang.Class[r10]     // Catch:{ all -> 0x00c3 }
                java.lang.Class<java.lang.String> r8 = java.lang.String.class
                r7[r5] = r8     // Catch:{ all -> 0x00c3 }
                r41 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                r42 = 0
                r39 = r3
                r40 = r4
                r44 = r7
                java.lang.Object r4 = com.facetec.sdk.jf.c(r38, r39, r40, r41, r42, r43, r44)     // Catch:{ all -> 0x00c3 }
            L_0x210c:
                java.lang.reflect.Method r4 = (java.lang.reflect.Method) r4     // Catch:{ all -> 0x00c3 }
                r3 = 0
                java.lang.Object r4 = r4.invoke(r3, r6)     // Catch:{ all -> 0x00c3 }
                java.lang.Long r4 = (java.lang.Long) r4     // Catch:{ all -> 0x00c3 }
                long r3 = r4.longValue()     // Catch:{ all -> 0x00c3 }
                r5 = -588333273(0xffffffffdceebf27, float:-5.37609749E17)
                long r5 = (long) r5
                r7 = 193(0xc1, float:2.7E-43)
                long r7 = (long) r7
                long r9 = r7 * r5
                long r7 = r7 * r3
                long r7 = r7 + r9
                r9 = -192(0xffffffffffffff40, float:NaN)
                long r9 = (long) r9
                long r14 = (long) r2
                long r16 = r14 ^ r12
                long r18 = r5 ^ r12
                long r23 = r18 | r3
                long r23 = r23 ^ r12
                long r23 = r16 | r23
                long r9 = r9 * r23
                long r9 = r9 + r7
                r7 = -384(0xfffffffffffffe80, float:NaN)
                long r7 = (long) r7
                long r23 = r3 ^ r12
                long r18 = r18 | r23
                long r30 = r18 ^ r12
                long r16 = r23 | r16
                long r23 = r16 ^ r12
                long r23 = r30 | r23
                long r7 = r7 * r23
                long r7 = r7 + r9
                r9 = 192(0xc0, float:2.69E-43)
                long r9 = (long) r9
                long r18 = r18 | r14
                long r18 = r18 ^ r12
                long r16 = r16 | r5
                long r16 = r16 ^ r12
                long r16 = r18 | r16
                long r3 = r3 | r5
                long r3 = r3 | r14
                long r3 = r3 ^ r12
                long r3 = r16 | r3
                long r9 = r9 * r3
                long r9 = r9 + r7
                r3 = -278167707(0xffffffffef6b7f65, float:-7.288299E28)
                long r3 = (long) r3
                long r9 = r9 + r3
                long r3 = r9 >> r28
                int r4 = (int) r3
                r3 = -1397329602(0xffffffffacb6713e, float:-5.1853235E-12)
                r3 = r3 | r2
                int r3 = ~r3
                r5 = 37783233(0x24086c1, float:1.4144605E-37)
                r3 = r3 | r5
                int r3 = r3 * 104
                r5 = -2005432166(0xffffffff8877889a, float:-7.4489433E-34)
                int r3 = r3 + r5
                r5 = 1399443177(0x5369cee9, float:1.00419876E12)
                r5 = r37 | r5
                int r5 = ~r5
                int r5 = r5 * -104
                int r5 = r5 + r3
                r3 = 39896809(0x260c6e9, float:1.6514005E-37)
                r3 = r3 | r2
                int r3 = r3 * 104
                int r3 = r3 + r5
                r3 = r3 & r4
                int r4 = (int) r9
                r5 = -2138546098(0xffffffff8088604e, float:-1.2524175E-38)
                r6 = r5 | r37
                int r6 = ~r6
                r7 = 719194788(0x2ade0aa4, float:3.9442505E-13)
                r6 = r6 | r7
                int r6 = r6 * -235
                r8 = 1624034024(0x60cccae8, float:1.180549E20)
                int r6 = r6 + r8
                r5 = r5 | r2
                int r5 = ~r5
                r5 = r5 | r7
                int r5 = r5 * -470
                int r5 = r5 + r6
                r6 = -1428264210(0xffffffffaade6aee, float:-3.950932E-13)
                r6 = r6 | r2
                int r6 = ~r6
                r7 = 8912900(0x880004, float:1.2489633E-38)
                r6 = r6 | r7
                int r6 = r6 * 235
                int r6 = r6 + r5
                r4 = r4 & r6
                r3 = r3 | r4
                if (r3 == 0) goto L_0x2213
                r3 = 5
                java.lang.Object[] r4 = new java.lang.Object[r3]
                r3 = 1
                int[] r5 = new int[r3]
                r6 = 0
                r4[r6] = r5
                int[] r7 = new int[r3]
                r4[r3] = r7
                int[] r8 = new int[r3]
                r3 = 2
                r4[r3] = r8
                r3 = r2 ^ 80
                int[] r5 = (int[]) r5
                r5[r6] = r2
                int[] r7 = (int[]) r7
                r7[r6] = r3
                r3 = 4
                r5 = 0
                r4[r3] = r5
                r3 = 3
                r4[r3] = r5
                r3 = 786503765(0x2ee11855, float:1.02361376E-10)
                r3 = r37 | r3
                int r3 = ~r3
                r5 = 752879621(0x2ce00805, float:6.3673533E-12)
                r5 = r5 | r3
                int r5 = r5 * -374
                r6 = -490827245(0xffffffffe2be9213, float:-1.7577036E21)
                int r5 = r5 + r6
                r6 = 33624144(0x2011050, float:9.482105E-38)
                r3 = r3 | r6
                int r3 = r3 * 374
                int r3 = r3 + r5
                r5 = 16
                r6 = r3 & 16
                r3 = r3 | r5
                int r6 = r6 + r3
                int r3 = -r6
                int r3 = -r3
                r5 = r1 ^ r3
                r3 = r3 & r1
                r6 = 1
                int r3 = r3 << r6
                int r5 = r5 + r3
                r3 = 13
                int r6 = r5 << 13
                r3 = r5 ^ r6
                r5 = 17
                int r6 = r3 >>> 17
                int r5 = ~r6
                r5 = r5 & r3
                int r3 = ~r3
                r3 = r3 & r6
                r3 = r3 | r5
                r5 = 5
                int r6 = r3 << 5
                r7 = r3 & r6
                int r7 = ~r7
                r3 = r3 | r6
                r3 = r3 & r7
                int[] r8 = (int[]) r8
                r6 = 0
                r8[r6] = r3
                r3 = 1
                r5 = 0
                goto L_0x2286
            L_0x2213:
                r5 = 5
                r6 = 0
                java.lang.Object[] r4 = new java.lang.Object[r5]
                r3 = 1
                int[] r5 = new int[r3]
                r4[r6] = r5
                int[] r7 = new int[r3]
                r4[r3] = r7
                int[] r8 = new int[r3]
                r3 = 2
                r4[r3] = r8
                int[] r5 = (int[]) r5
                r5[r6] = r2
                int[] r7 = (int[]) r7
                r7[r6] = r2
                r3 = 4
                r5 = 0
                r4[r3] = r5
                r3 = 3
                r4[r3] = r5
                long r5 = android.os.SystemClock.uptimeMillis()
                int r3 = (int) r5
                r5 = 943730336(0x38402ea0, float:4.581979E-5)
                r6 = r3 | r5
                int r6 = r6 * 988
                r7 = -1527333903(0xffffffffa4f6bbf1, float:-1.0700388E-16)
                int r6 = r6 + r7
                int r7 = ~r3
                r8 = 977350304(0x3a412ea0, float:7.3693134E-4)
                r8 = r8 | r7
                int r8 = ~r8
                r9 = 79593733(0x4be8105, float:4.478727E-36)
                r8 = r8 | r9
                int r8 = r8 * -1976
                int r8 = r8 + r6
                r6 = -113213702(0xfffffffff9407efa, float:-6.2468524E34)
                r3 = r3 | r6
                int r3 = ~r3
                r3 = r3 | r5
                r5 = 113213701(0x6bf8105, float:7.203579E-35)
                r5 = r5 | r7
                int r5 = ~r5
                r3 = r3 | r5
                int r3 = r3 * 988
                int r3 = r3 + r8
                int r3 = -r3
                int r3 = -r3
                r5 = r1 & r3
                r3 = r3 | r1
                int r5 = r5 + r3
                r3 = 13
                int r6 = r5 << 13
                r3 = r5 ^ r6
                r5 = 17
                int r6 = r3 >>> 17
                r5 = r3 & r6
                int r5 = ~r5
                r3 = r3 | r6
                r3 = r3 & r5
                r5 = 5
                int r6 = r3 << 5
                r5 = r3 & r6
                int r5 = ~r5
                r3 = r3 | r6
                r3 = r3 & r5
                r5 = 2
                r6 = r4[r5]
                int[] r6 = (int[]) r6
                r5 = 0
                r6[r5] = r3
                r3 = 1
            L_0x2286:
                r6 = r4[r3]
                int[] r6 = (int[]) r6
                r3 = r6[r5]
                if (r3 == r2) goto L_0x228f
                return r4
            L_0x228f:
                r3 = 22
                int[] r4 = new int[r3]
                r4 = {-465313110, -233640087, -139959224, 1804120469, -1048333358, 1789898564, -1108321722, -1236556773, 198690117, -413409493, 1513784313, 1429474625, -311984542, 1142512954, 342771145, 1896833318, 539500972, 705764203, -1516581216, -1946674967, -307037096, -929186025} // fill-array
                long r5 = android.os.Process.getElapsedCpuTime()
                r3 = -42
                r7 = -42
                int r8 = (r5 > r26 ? 1 : (r5 == r26 ? 0 : -1))
                int r5 = com.facetec.sdk.ps.c.c()
                int r6 = r8 * 141
                int r6 = r6 + -5699
                int r9 = ~r8
                r10 = r9 ^ 41
                r11 = r9 & 41
                r10 = r10 | r11
                int r10 = ~r10
                int r11 = ~r8
                r14 = r11 ^ r5
                r15 = r11 & r5
                r14 = r14 | r15
                int r14 = ~r14
                r15 = r10 ^ r14
                r10 = r10 & r14
                r10 = r10 | r15
                int r10 = r10 * -280
                r14 = r6 | r10
                r15 = 1
                int r14 = r14 << r15
                r6 = r6 ^ r10
                int r14 = r14 - r6
                r6 = r9 ^ r5
                r9 = r9 & r5
                r6 = r6 | r9
                int r6 = ~r6
                r9 = r3 ^ r5
                r3 = r3 & r5
                r3 = r3 | r9
                int r3 = ~r3
                r3 = r3 | r6
                int r3 = r3 * 140
                r6 = r14 & r3
                r3 = r3 | r14
                int r6 = r6 + r3
                r3 = r11 ^ -42
                r9 = r11 & -42
                r3 = r3 | r9
                r9 = r3 ^ r5
                r3 = r3 & r5
                r3 = r3 | r9
                int r3 = ~r3
                int r9 = ~r5
                r10 = r11 ^ r9
                r9 = r9 & r11
                r9 = r9 | r10
                r10 = r9 ^ 41
                r9 = r9 & 41
                r9 = r9 | r10
                int r9 = ~r9
                r10 = r3 ^ r9
                r3 = r3 & r9
                r3 = r3 | r10
                int r5 = ~r5
                r9 = r7 ^ r5
                r5 = r5 & r7
                r5 = r5 | r9
                r7 = r5 ^ r8
                r5 = r5 & r8
                r5 = r5 | r7
                int r5 = ~r5
                r3 = r3 | r5
                int r3 = r3 * 140
                int r3 = -r3
                int r3 = -r3
                r5 = r6 & r3
                r3 = r3 | r6
                int r5 = r5 + r3
                r3 = 1
                java.lang.Object[] r6 = new java.lang.Object[r3]
                c(r4, r5, r6)
                r4 = 0
                r5 = r6[r4]
                java.lang.String r5 = (java.lang.String) r5
                java.lang.Object[] r6 = new java.lang.Object[r3]     // Catch:{ all -> 0x00c3 }
                r6[r4] = r5     // Catch:{ all -> 0x00c3 }
                r3 = 649460466(0x26b5faf2, float:1.2627417E-15)
                java.lang.Object r3 = com.facetec.sdk.jf.c((int) r3)     // Catch:{ all -> 0x00c3 }
                if (r3 != 0) goto L_0x235b
                java.lang.String r3 = ""
                r5 = 48
                int r3 = android.text.TextUtils.lastIndexOf(r3, r5, r4, r4)     // Catch:{ all -> 0x00c3 }
                r4 = 22
                int r14 = 22 - r3
                long r3 = android.view.ViewConfiguration.getGlobalActionKeyTimeout()     // Catch:{ all -> 0x00c3 }
                int r5 = (r3 > r26 ? 1 : (r3 == r26 ? 0 : -1))
                int r3 = 24220 - r5
                char r15 = (char) r3     // Catch:{ all -> 0x00c3 }
                int r3 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x00c3 }
                r4 = 16
                int r3 = r3 >> r4
                int r3 = r3 + 2019
                r4 = 0
                byte r5 = (byte) r4     // Catch:{ all -> 0x00c3 }
                byte r7 = (byte) r5     // Catch:{ all -> 0x00c3 }
                r8 = 2
                int r9 = r7 + 2
                byte r8 = (byte) r9     // Catch:{ all -> 0x00c3 }
                r9 = 1
                java.lang.Object[] r10 = new java.lang.Object[r9]     // Catch:{ all -> 0x00c3 }
                f(r5, r7, r8, r10)     // Catch:{ all -> 0x00c3 }
                r5 = r10[r4]     // Catch:{ all -> 0x00c3 }
                r19 = r5
                java.lang.String r19 = (java.lang.String) r19     // Catch:{ all -> 0x00c3 }
                java.lang.Class[] r5 = new java.lang.Class[r9]     // Catch:{ all -> 0x00c3 }
                java.lang.Class<java.lang.String> r7 = java.lang.String.class
                r5[r4] = r7     // Catch:{ all -> 0x00c3 }
                r17 = -164708644(0xfffffffff62ebedc, float:-8.860652E32)
                r18 = 0
                r16 = r3
                r20 = r5
                java.lang.Object r3 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x00c3 }
            L_0x235b:
                java.lang.reflect.Method r3 = (java.lang.reflect.Method) r3     // Catch:{ all -> 0x00c3 }
                r4 = 0
                java.lang.Object r3 = r3.invoke(r4, r6)     // Catch:{ all -> 0x00c3 }
                java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x00c3 }
                long r3 = r3.longValue()     // Catch:{ all -> 0x00c3 }
                r5 = 274335628(0x105a078c, float:4.2998733E-29)
                long r5 = (long) r5
                int r7 = android.os.Process.myPid()
                r8 = -183(0xffffffffffffff49, float:NaN)
                long r8 = (long) r8
                long r8 = r8 * r5
                r10 = 185(0xb9, float:2.59E-43)
                long r10 = (long) r10
                long r10 = r10 * r3
                long r10 = r10 + r8
                r8 = 184(0xb8, float:2.58E-43)
                long r8 = (long) r8
                long r14 = r5 ^ r12
                long r16 = r14 | r3
                long r16 = r16 ^ r12
                long r1 = (long) r7
                long r18 = r1 ^ r12
                long r20 = r18 | r3
                long r20 = r20 ^ r12
                long r16 = r16 | r20
                long r16 = r16 * r8
                long r16 = r16 + r10
                r7 = -184(0xffffffffffffff48, float:NaN)
                long r10 = (long) r7
                long r3 = r3 ^ r12
                long r3 = r3 | r5
                long r3 = r3 ^ r12
                long r1 = r1 | r3
                long r10 = r10 * r1
                long r10 = r10 + r16
                long r1 = r14 | r18
                long r1 = r1 ^ r12
                long r8 = r8 * r1
                long r8 = r8 + r10
                r1 = -1140836608(0xffffffffbc003700, float:-0.007825613)
                long r1 = (long) r1
                long r8 = r8 + r1
                long r1 = r8 >> r28
                int r2 = (int) r1
                java.lang.Thread r1 = java.lang.Thread.currentThread()
                int r1 = r1.getPriority()
                int r3 = ~r1
                r4 = -310758147(0xffffffffed7a34fd, float:-4.839707E27)
                r4 = r4 | r3
                int r4 = ~r4
                r5 = 1747984557(0x683020ad, float:3.326957E24)
                r4 = r4 | r5
                int r4 = r4 * 220
                r5 = 20008682(0x1314eea, float:3.2566384E-38)
                int r4 = r4 + r5
                r5 = -332385091(0xffffffffec3034bd, float:-8.5208E26)
                r3 = r3 | r5
                int r3 = ~r3
                r5 = 1769611501(0x697a20ed, float:1.8899184E25)
                r3 = r3 | r5
                int r3 = r3 * -440
                int r3 = r3 + r4
                r4 = -310758147(0xffffffffed7a34fd, float:-4.839707E27)
                r1 = r1 | r4
                int r1 = r1 * 220
                int r1 = r1 + r3
                r1 = r1 & r2
                int r2 = (int) r8
                java.lang.Thread r3 = java.lang.Thread.currentThread()
                int r3 = r3.getPriority()
                int r4 = ~r3
                r5 = 1786287876(0x6a789704, float:7.513169E25)
                r6 = r5 | r4
                int r6 = ~r6
                r7 = 349061466(0x14ce415a, float:2.0826461E-26)
                r6 = r6 | r7
                int r6 = r6 * 226
                r7 = 2055568080(0x7a857ad0, float:3.465332E35)
                int r6 = r6 + r7
                r7 = -349061467(0xffffffffeb31bea5, float:-2.1488016E26)
                r7 = r7 | r3
                int r7 = ~r7
                r8 = 4718848(0x480100, float:6.612514E-39)
                r7 = r7 | r8
                r8 = 2130630494(0x7efed75e, float:1.6937108E38)
                r4 = r4 | r8
                int r4 = ~r4
                r4 = r4 | r7
                int r4 = r4 * -113
                int r4 = r4 + r6
                r3 = r3 | r5
                int r3 = ~r3
                int r3 = r3 * 113
                int r3 = r3 + r4
                r2 = r2 & r3
                r3 = r1 ^ r2
                r1 = r1 & r2
                r1 = r1 | r3
                if (r1 == 0) goto L_0x247e
                r1 = 5
                java.lang.Object[] r2 = new java.lang.Object[r1]
                r1 = 1
                int[] r3 = new int[r1]
                r4 = 0
                r2[r4] = r3
                int[] r5 = new int[r1]
                r2[r1] = r5
                int[] r6 = new int[r1]
                r1 = 2
                r2[r1] = r6
                r1 = r56 ^ 90
                int[] r3 = (int[]) r3
                r3[r4] = r56
                int[] r5 = (int[]) r5
                r5[r4] = r1
                r1 = 4
                r3 = 0
                r2[r1] = r3
                r1 = 3
                r2[r1] = r3
                r1 = -805375290(0xffffffffcffef2c6, float:-8.5546465E9)
                r1 = r1 | r37
                int r1 = ~r1
                r3 = -285188717(0xffffffffef005d93, float:-3.9727206E28)
                r1 = r1 | r3
                int r1 = r1 * -865
                r4 = 80383570(0x4ca8e52, float:4.7620672E-36)
                int r1 = r1 + r4
                r4 = 805375289(0x30010d39, float:4.6948717E-10)
                r5 = r56 | r4
                int r5 = ~r5
                int r5 = r5 * 865
                int r5 = r5 + r1
                r1 = r3 | r37
                int r1 = ~r1
                r3 = r37 | r4
                int r3 = ~r3
                r1 = r1 | r3
                r3 = 865(0x361, float:1.212E-42)
                r4 = -16
                int r1 = android.support.v4.media.session.h.z(r1, r3, r5, r4)
                int r1 = ~r1
                int r1 = r58 - r1
                r3 = 1
                int r1 = r1 - r3
                r3 = 13
                int r3 = r1 << 13
                int r4 = ~r3
                r4 = r4 & r1
                int r1 = ~r1
                r1 = r1 & r3
                r1 = r1 | r4
                r3 = 17
                int r3 = r1 >>> 17
                int r4 = ~r3
                r4 = r4 & r1
                int r1 = ~r1
                r1 = r1 & r3
                r1 = r1 | r4
                r3 = 5
                int r3 = r1 << 5
                r4 = r1 & r3
                int r4 = ~r4
                r1 = r1 | r3
                r1 = r1 & r4
                int[] r6 = (int[]) r6
                r4 = 0
                r6[r4] = r1
                return r2
            L_0x247e:
                r3 = 5
                r4 = 0
                java.lang.Object[] r1 = new java.lang.Object[r3]
                r2 = 1
                int[] r3 = new int[r2]
                r1[r4] = r3
                int[] r5 = new int[r2]
                r1[r2] = r5
                int[] r6 = new int[r2]
                r2 = 2
                r1[r2] = r6
                int[] r3 = (int[]) r3
                r3[r4] = r56
                int[] r5 = (int[]) r5
                r5[r4] = r56
                r2 = 4
                r3 = 0
                r1[r2] = r3
                r2 = 3
                r1[r2] = r3
                int r2 = android.os.Process.myUid()
                r3 = -888620098(0xffffffffcb08bbbe, float:-8960958.0)
                r3 = r3 | r2
                int r3 = ~r3
                int r3 = r3 * 521
                r4 = 191780520(0xb6e56a8, float:4.5902326E-32)
                int r3 = r3 + r4
                int r2 = ~r2
                r4 = -888620098(0xffffffffcb08bbbe, float:-8960958.0)
                r2 = r2 | r4
                int r2 = ~r2
                r4 = 168298516(0xa080814, float:6.549681E-33)
                r2 = r2 | r4
                int r2 = r2 * 521
                int r2 = r2 + r3
                r3 = r58 ^ r2
                r2 = r58 & r2
                r4 = 1
                int r2 = r2 << r4
                int r3 = r3 + r2
                r2 = 13
                int r2 = r3 << 13
                int r4 = ~r2
                r4 = r4 & r3
                int r3 = ~r3
                r2 = r2 & r3
                r2 = r2 | r4
                r3 = 17
                int r3 = r2 >>> 17
                r2 = r2 ^ r3
                r3 = 5
                int r3 = r2 << 5
                r4 = r2 & r3
                int r4 = ~r4
                r2 = r2 | r3
                r2 = r2 & r4
                r3 = 2
                r3 = r1[r3]
                int[] r3 = (int[]) r3
                r4 = 0
                r3[r4] = r2
                return r1
            L_0x24e1:
                java.lang.Throwable r2 = r1.getCause()
                if (r2 == 0) goto L_0x24e8
                throw r2
            L_0x24e8:
                throw r1
            L_0x24e9:
                r0 = move-exception
                r1 = r0
                java.lang.Throwable r2 = r1.getCause()
                if (r2 == 0) goto L_0x24f2
                throw r2
            L_0x24f2:
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ps.AnonymousClass3.a(android.content.Context, int, int, int):java.lang.Object[]");
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v18, resolved type: byte[]} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v19, resolved type: java.lang.String} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v20, resolved type: java.lang.String} */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void b(boolean r23, java.lang.String r24, int[] r25, java.lang.Object[] r26) {
            /*
                r0 = r24
                r1 = 2
                r2 = 0
                r3 = 1
                if (r0 == 0) goto L_0x000d
                java.lang.String r4 = "ISO-8859-1"
                byte[] r0 = r0.getBytes(r4)
            L_0x000d:
                byte[] r0 = (byte[]) r0
                com.facetec.sdk.hd r4 = new com.facetec.sdk.hd
                r4.<init>()
                r5 = r25[r2]
                r6 = r25[r3]
                r7 = r25[r1]
                r8 = 3
                r8 = r25[r8]
                char[] r9 = f12544a
                if (r9 == 0) goto L_0x008d
                int r11 = r9.length
                char[] r12 = new char[r11]
                r13 = 0
            L_0x0025:
                if (r13 >= r11) goto L_0x008c
                char r14 = r9[r13]
                java.lang.Integer r14 = java.lang.Integer.valueOf(r14)     // Catch:{ all -> 0x0074 }
                java.lang.Object[] r15 = new java.lang.Object[r3]     // Catch:{ all -> 0x0074 }
                r15[r2] = r14     // Catch:{ all -> 0x0074 }
                r14 = 127723732(0x79ce8d4, float:2.3609115E-34)
                java.lang.Object r14 = com.facetec.sdk.jf.c((int) r14)     // Catch:{ all -> 0x0074 }
                if (r14 != 0) goto L_0x0077
                int r14 = android.graphics.Color.blue(r2)     // Catch:{ all -> 0x0074 }
                int r16 = 31 - r14
                int r14 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0074 }
                int r14 = r14 >> 16
                int r14 = r14 + 16304
                char r14 = (char) r14     // Catch:{ all -> 0x0074 }
                int r17 = android.view.ViewConfiguration.getDoubleTapTimeout()     // Catch:{ all -> 0x0074 }
                int r1 = r17 >> 16
                int r1 = 1100 - r1
                byte r10 = (byte) r2     // Catch:{ all -> 0x0074 }
                int r2 = r10 + 5
                byte r2 = (byte) r2     // Catch:{ all -> 0x0074 }
                int r3 = r2 + -5
                byte r3 = (byte) r3     // Catch:{ all -> 0x0074 }
                java.lang.String r21 = $$e(r10, r2, r3)     // Catch:{ all -> 0x0074 }
                r2 = 1
                java.lang.Class[] r3 = new java.lang.Class[r2]     // Catch:{ all -> 0x0074 }
                java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0074 }
                r10 = 0
                r3[r10] = r2     // Catch:{ all -> 0x0074 }
                r19 = -687362822(0xffffffffd707acfa, float:-1.49176998E14)
                r20 = 0
                r17 = r14
                r18 = r1
                r22 = r3
                java.lang.Object r14 = com.facetec.sdk.jf.c(r16, r17, r18, r19, r20, r21, r22)     // Catch:{ all -> 0x0074 }
                goto L_0x0077
            L_0x0074:
                r0 = move-exception
                goto L_0x01b8
            L_0x0077:
                java.lang.reflect.Method r14 = (java.lang.reflect.Method) r14     // Catch:{ all -> 0x0074 }
                r1 = 0
                java.lang.Object r2 = r14.invoke(r1, r15)     // Catch:{ all -> 0x0074 }
                java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0074 }
                char r1 = r2.charValue()     // Catch:{ all -> 0x0074 }
                r12[r13] = r1
                r1 = 1
                int r13 = r13 + r1
                r1 = 2
                r2 = 0
                r3 = 1
                goto L_0x0025
            L_0x008c:
                r9 = r12
            L_0x008d:
                char[] r1 = new char[r6]
                r2 = 0
                java.lang.System.arraycopy(r9, r5, r1, r2, r6)
                if (r0 == 0) goto L_0x01c1
                char[] r3 = new char[r6]
                r4.f11799a = r2
                r2 = 0
            L_0x009a:
                int r5 = r4.f11799a
                if (r5 >= r6) goto L_0x01c0
                int r9 = $10
                int r9 = r9 + 41
                int r9 = r9 % 128
                $11 = r9
                byte r9 = r0[r5]
                r10 = 48
                java.lang.String r11 = ""
                r12 = 1
                if (r9 != r12) goto L_0x0106
                char r9 = r1[r5]
                r13 = 2
                java.lang.Object[] r14 = new java.lang.Object[r13]     // Catch:{ all -> 0x0074 }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0074 }
                r14[r12] = r2     // Catch:{ all -> 0x0074 }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0074 }
                r9 = 0
                r14[r9] = r2     // Catch:{ all -> 0x0074 }
                r2 = 1156791717(0x44f33da5, float:1945.9264)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0074 }
                if (r2 != 0) goto L_0x00f6
                int r2 = android.view.ViewConfiguration.getJumpTapTimeout()     // Catch:{ all -> 0x0074 }
                int r2 = r2 >> 16
                int r15 = r2 + 24
                int r2 = android.text.TextUtils.indexOf(r11, r11, r9, r9)     // Catch:{ all -> 0x0074 }
                char r2 = (char) r2     // Catch:{ all -> 0x0074 }
                int r11 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r9)     // Catch:{ all -> 0x0074 }
                int r17 = 48 - r11
                java.lang.String r20 = "s"
                r10 = 2
                java.lang.Class[] r11 = new java.lang.Class[r10]     // Catch:{ all -> 0x0074 }
                java.lang.Class r10 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0074 }
                r11[r9] = r10     // Catch:{ all -> 0x0074 }
                r9 = 1
                r11[r9] = r10     // Catch:{ all -> 0x0074 }
                r18 = -1805092469(0xffffffff9468798b, float:-1.1736977E-26)
                r19 = 0
                r16 = r2
                r21 = r11
                java.lang.Object r2 = com.facetec.sdk.jf.c(r15, r16, r17, r18, r19, r20, r21)     // Catch:{ all -> 0x0074 }
            L_0x00f6:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0074 }
                r9 = 0
                java.lang.Object r2 = r2.invoke(r9, r14)     // Catch:{ all -> 0x0074 }
                java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0074 }
                char r2 = r2.charValue()     // Catch:{ all -> 0x0074 }
                r3[r5] = r2
                goto L_0x0166
            L_0x0106:
                char r9 = r1[r5]
                r12 = 2
                java.lang.Object[] r13 = new java.lang.Object[r12]     // Catch:{ all -> 0x0074 }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0074 }
                r12 = 1
                r13[r12] = r2     // Catch:{ all -> 0x0074 }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r9)     // Catch:{ all -> 0x0074 }
                r9 = 0
                r13[r9] = r2     // Catch:{ all -> 0x0074 }
                r2 = -618215645(0xffffffffdb26c723, float:-4.6943799E16)
                java.lang.Object r2 = com.facetec.sdk.jf.c((int) r2)     // Catch:{ all -> 0x0074 }
                if (r2 != 0) goto L_0x014f
                int r2 = android.view.KeyEvent.keyCodeFromString(r11)     // Catch:{ all -> 0x0074 }
                int r14 = 24 - r2
                int r2 = android.text.TextUtils.lastIndexOf(r11, r10)     // Catch:{ all -> 0x0074 }
                int r2 = -1 - r2
                char r15 = (char) r2     // Catch:{ all -> 0x0074 }
                int r2 = android.os.Process.myTid()     // Catch:{ all -> 0x0074 }
                int r2 = r2 >> 22
                int r16 = r2 + 48
                java.lang.String r19 = "q"
                r2 = 2
                java.lang.Class[] r9 = new java.lang.Class[r2]     // Catch:{ all -> 0x0074 }
                java.lang.Class r2 = java.lang.Integer.TYPE     // Catch:{ all -> 0x0074 }
                r10 = 0
                r9[r10] = r2     // Catch:{ all -> 0x0074 }
                r10 = 1
                r9[r10] = r2     // Catch:{ all -> 0x0074 }
                r17 = 196969229(0xbbd830d, float:7.2997335E-32)
                r18 = 0
                r20 = r9
                java.lang.Object r2 = com.facetec.sdk.jf.c(r14, r15, r16, r17, r18, r19, r20)     // Catch:{ all -> 0x0074 }
            L_0x014f:
                java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch:{ all -> 0x0074 }
                r9 = 0
                java.lang.Object r2 = r2.invoke(r9, r13)     // Catch:{ all -> 0x0074 }
                java.lang.Character r2 = (java.lang.Character) r2     // Catch:{ all -> 0x0074 }
                char r2 = r2.charValue()     // Catch:{ all -> 0x0074 }
                r3[r5] = r2
                int r2 = $10
                int r2 = r2 + 107
                int r2 = r2 % 128
                $11 = r2
            L_0x0166:
                int r2 = r4.f11799a
                char r2 = r3[r2]
                r5 = 2
                java.lang.Object[] r9 = new java.lang.Object[r5]     // Catch:{ all -> 0x0074 }
                r5 = 1
                r9[r5] = r4     // Catch:{ all -> 0x0074 }
                r5 = 0
                r9[r5] = r4     // Catch:{ all -> 0x0074 }
                r10 = -1772808291(0xffffffff9655179d, float:-1.7213454E-25)
                java.lang.Object r10 = com.facetec.sdk.jf.c((int) r10)     // Catch:{ all -> 0x0074 }
                if (r10 != 0) goto L_0x01b0
                int r10 = android.view.ViewConfiguration.getMinimumFlingVelocity()     // Catch:{ all -> 0x0074 }
                int r10 = r10 >> 16
                int r11 = r10 + 24
                int r10 = android.graphics.Color.blue(r5)     // Catch:{ all -> 0x0074 }
                char r12 = (char) r10     // Catch:{ all -> 0x0074 }
                long r13 = android.widget.ExpandableListView.getPackedPositionForGroup(r5)     // Catch:{ all -> 0x0074 }
                r15 = 0
                int r10 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                int r13 = r10 + 617
                byte r10 = (byte) r5     // Catch:{ all -> 0x0074 }
                byte r14 = (byte) r10     // Catch:{ all -> 0x0074 }
                byte r15 = (byte) r14     // Catch:{ all -> 0x0074 }
                java.lang.String r16 = $$e(r10, r14, r15)     // Catch:{ all -> 0x0074 }
                r10 = 2
                java.lang.Class[] r15 = new java.lang.Class[r10]     // Catch:{ all -> 0x0074 }
                java.lang.Class<java.lang.Object> r10 = java.lang.Object.class
                r15[r5] = r10     // Catch:{ all -> 0x0074 }
                r5 = 1
                r15[r5] = r10     // Catch:{ all -> 0x0074 }
                r14 = 1187926963(0x46ce53b3, float:26409.85)
                r5 = 0
                r10 = r15
                r15 = r5
                r17 = r10
                java.lang.Object r10 = com.facetec.sdk.jf.c(r11, r12, r13, r14, r15, r16, r17)     // Catch:{ all -> 0x0074 }
            L_0x01b0:
                java.lang.reflect.Method r10 = (java.lang.reflect.Method) r10     // Catch:{ all -> 0x0074 }
                r5 = 0
                r10.invoke(r5, r9)     // Catch:{ all -> 0x0074 }
                goto L_0x009a
            L_0x01b8:
                java.lang.Throwable r1 = r0.getCause()
                if (r1 == 0) goto L_0x01bf
                throw r1
            L_0x01bf:
                throw r0
            L_0x01c0:
                r1 = r3
            L_0x01c1:
                if (r8 <= 0) goto L_0x01d1
                char[] r0 = new char[r6]
                r2 = 0
                java.lang.System.arraycopy(r1, r2, r0, r2, r6)
                int r3 = r6 - r8
                java.lang.System.arraycopy(r0, r2, r1, r3, r8)
                java.lang.System.arraycopy(r0, r8, r1, r2, r3)
            L_0x01d1:
                if (r23 == 0) goto L_0x01f8
                int r0 = $10
                int r0 = r0 + 121
                int r2 = r0 % 128
                $11 = r2
                r2 = 2
                int r0 = r0 % r2
                if (r0 != 0) goto L_0x01e5
                char[] r0 = new char[r6]
                r2 = 0
            L_0x01e2:
                r4.f11799a = r2
                goto L_0x01e9
            L_0x01e5:
                r2 = 0
                char[] r0 = new char[r6]
                goto L_0x01e2
            L_0x01e9:
                int r2 = r4.f11799a
                if (r2 >= r6) goto L_0x01f7
                int r3 = r6 - r2
                r5 = 1
                int r3 = r3 - r5
                char r3 = r1[r3]
                r0[r2] = r3
                int r2 = r2 + r5
                goto L_0x01e2
            L_0x01f7:
                r1 = r0
            L_0x01f8:
                if (r7 <= 0) goto L_0x0217
                r0 = 0
                r4.f11799a = r0
            L_0x01fd:
                int r0 = r4.f11799a
                if (r0 >= r6) goto L_0x0217
                char r2 = r1[r0]
                r3 = 2
                r5 = r25[r3]
                int r2 = r2 - r5
                char r2 = (char) r2
                r1[r0] = r2
                r2 = 1
                int r0 = r0 + r2
                r4.f11799a = r0
                int r0 = $10
                int r0 = r0 + 103
                int r0 = r0 % 128
                $11 = r0
                goto L_0x01fd
            L_0x0217:
                java.lang.String r0 = new java.lang.String
                r0.<init>(r1)
                r1 = 0
                r26[r1] = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ps.AnonymousClass3.b(boolean, java.lang.String, int[], java.lang.Object[]):void");
        }

        private static void c(int[] iArr, int i6, Object[] objArr) {
            Class<Object> cls;
            int[] iArr2 = iArr;
            int i9 = 16;
            int i10 = 0;
            gz gzVar = new gz();
            char[] cArr = new char[4];
            char[] cArr2 = new char[(iArr2.length * 2)];
            int[] iArr3 = f12545e;
            char c9 = '0';
            int i11 = -1061859755;
            if (iArr3 != null) {
                $11 = ($10 + 77) % 128;
                int length = iArr3.length;
                int[] iArr4 = new int[length];
                int i12 = 0;
                while (i12 < length) {
                    $11 = ($10 + 41) % 128;
                    try {
                        Object[] objArr2 = {Integer.valueOf(iArr3[i12])};
                        Object c10 = jf.c(i11);
                        if (c10 == null) {
                            byte b9 = (byte) 0;
                            c10 = jf.c(24 - (ViewConfiguration.getJumpTapTimeout() >> i9), (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > 0.0d ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == 0.0d ? 0 : -1)), 1226 - AndroidCharacter.getMirror(c9), 271452795, false, $$e(b9, (byte) (b9 | 19), b9), new Class[]{Integer.TYPE});
                        }
                        iArr4[i12] = ((Integer) ((Method) c10).invoke((Object) null, objArr2)).intValue();
                        i12++;
                        i9 = 16;
                        c9 = '0';
                        i11 = -1061859755;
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
            int[] iArr6 = f12545e;
            if (iArr6 != null) {
                int length3 = iArr6.length;
                int[] iArr7 = new int[length3];
                int i13 = 0;
                while (i13 < length3) {
                    Object[] objArr3 = new Object[1];
                    objArr3[i10] = Integer.valueOf(iArr6[i13]);
                    Object c11 = jf.c(-1061859755);
                    if (c11 == null) {
                        byte b10 = (byte) i10;
                        c11 = jf.c(View.MeasureSpec.makeMeasureSpec(i10, i10) + 24, (char) ExpandableListView.getPackedPositionType(0), 1178 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 271452795, false, $$e(b10, (byte) (b10 | 19), b10), new Class[]{Integer.TYPE});
                    }
                    iArr7[i13] = ((Integer) ((Method) c11).invoke((Object) null, objArr3)).intValue();
                    i13++;
                    $10 = ($11 + 117) % 128;
                    i10 = 0;
                }
                iArr6 = iArr7;
            }
            char c12 = 0;
            System.arraycopy(iArr6, 0, iArr5, 0, length2);
            gzVar.f11767e = 0;
            while (true) {
                int i14 = gzVar.f11767e;
                if (i14 < iArr2.length) {
                    int i15 = iArr2[i14];
                    int i16 = 16;
                    char c13 = (char) (i15 >> 16);
                    cArr[c12] = c13;
                    char c14 = (char) i15;
                    cArr[1] = c14;
                    char c15 = (char) (iArr2[i14 + 1] >> 16);
                    cArr[2] = c15;
                    char c16 = (char) iArr2[i14 + 1];
                    cArr[3] = c16;
                    gzVar.f11765a = (c13 << 16) + c14;
                    gzVar.f11766d = (c15 << 16) + c16;
                    gz.c(iArr5);
                    int i17 = 0;
                    while (true) {
                        cls = Object.class;
                        if (i17 >= i16) {
                            break;
                        }
                        int i18 = $10 + 97;
                        $11 = i18 % 128;
                        if (i18 % 2 == 0) {
                            int i19 = gzVar.f11765a ^ iArr5[i17];
                            gzVar.f11765a = i19;
                            int b11 = gz.b(i19);
                            Object[] objArr4 = new Object[4];
                            objArr4[3] = gzVar;
                            objArr4[2] = gzVar;
                            objArr4[1] = Integer.valueOf(b11);
                            objArr4[0] = gzVar;
                            Object c17 = jf.c(1049675146);
                            if (c17 == null) {
                                byte b12 = (byte) 0;
                                c17 = jf.c(24 - TextUtils.getCapsMode("", 0, 0), (char) TextUtils.indexOf("", "", 0), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 546, -301235804, false, $$e(b12, (byte) (b12 | 9), b12), new Class[]{cls, Integer.TYPE, cls, cls});
                            }
                            int intValue = ((Integer) ((Method) c17).invoke((Object) null, objArr4)).intValue();
                            gzVar.f11765a = gzVar.f11766d;
                            gzVar.f11766d = intValue;
                            i17 += 53;
                        } else {
                            int i20 = gzVar.f11765a ^ iArr5[i17];
                            gzVar.f11765a = i20;
                            int b13 = gz.b(i20);
                            Object[] objArr5 = new Object[4];
                            objArr5[3] = gzVar;
                            objArr5[2] = gzVar;
                            objArr5[1] = Integer.valueOf(b13);
                            objArr5[0] = gzVar;
                            Object c18 = jf.c(1049675146);
                            if (c18 == null) {
                                byte b14 = (byte) 0;
                                c18 = jf.c((ViewConfiguration.getEdgeSlop() >> 16) + 24, (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 546 - TextUtils.getOffsetBefore("", 0), -301235804, false, $$e(b14, (byte) (b14 | 9), b14), new Class[]{cls, Integer.TYPE, cls, cls});
                            }
                            int intValue2 = ((Integer) ((Method) c18).invoke((Object) null, objArr5)).intValue();
                            gzVar.f11765a = gzVar.f11766d;
                            gzVar.f11766d = intValue2;
                            i17++;
                        }
                        i16 = 16;
                    }
                    int i21 = gzVar.f11765a;
                    int i22 = gzVar.f11766d;
                    gzVar.f11765a = i22;
                    gzVar.f11766d = i21;
                    int i23 = i21 ^ iArr5[16];
                    gzVar.f11766d = i23;
                    int i24 = i22 ^ iArr5[17];
                    gzVar.f11765a = i24;
                    cArr[0] = (char) (i24 >>> 16);
                    cArr[1] = (char) i24;
                    cArr[2] = (char) (i23 >>> 16);
                    cArr[3] = (char) i23;
                    gz.c(iArr5);
                    int i25 = gzVar.f11767e;
                    cArr2[i25 * 2] = cArr[0];
                    cArr2[(i25 * 2) + 1] = cArr[1];
                    cArr2[(i25 * 2) + 2] = cArr[2];
                    cArr2[(i25 * 2) + 3] = cArr[3];
                    Object[] objArr6 = new Object[2];
                    objArr6[1] = gzVar;
                    objArr6[0] = gzVar;
                    Object c19 = jf.c(727041434);
                    if (c19 == null) {
                        byte b15 = (byte) 0;
                        c19 = jf.c((ViewConfiguration.getScrollDefaultDelay() >> 16) + 23, (char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 32492), 2090 - AndroidCharacter.getMirror('0'), -70352460, false, $$e(b15, (byte) (b15 | 11), b15), new Class[]{cls, cls});
                    }
                    ((Method) c19).invoke((Object) null, objArr6);
                    $11 = ($10 + 97) % 128;
                    c12 = 0;
                } else {
                    objArr[0] = new String(cArr2, 0, i6);
                    return;
                }
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void f(short r5, short r6, byte r7, java.lang.Object[] r8) {
            /*
                byte[] r0 = $$a
                int r6 = r6 * 2
                int r6 = 3 - r6
                int r7 = r7 + 97
                int r5 = r5 * 3
                int r1 = r5 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L_0x0015
                r4 = 0
                r3 = r7
                r7 = r5
                goto L_0x0029
            L_0x0015:
                r3 = 0
            L_0x0016:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r4 = r3 + 1
                int r6 = r6 + 1
                if (r3 != r5) goto L_0x0027
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                r8[r2] = r5
                return
            L_0x0027:
                byte r3 = r0[r6]
            L_0x0029:
                int r7 = r7 + r3
                r3 = r4
                goto L_0x0016
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ps.AnonymousClass3.f(short, short, byte, java.lang.Object[]):void");
        }

        public static void init$0() {
            $$a = new byte[]{100, 42, 77, 91};
            $$b = 88;
        }

        public static void init$1() {
            $$c = new byte[]{Framer.STDIN_REQUEST_FRAME_PREFIX, 39, -57, 67};
            $$d = 170;
        }
    }

    public class a extends c {

        /* renamed from: a  reason: collision with root package name */
        public static int f12546a;

        /* renamed from: d  reason: collision with root package name */
        public static int f12547d;

        /* renamed from: i  reason: collision with root package name */
        private long f12549i;

        public a(long j) {
            super(ps.this, (byte) 0);
            this.f12549i = j;
            if (j == 0) {
                a(true, (IOException) null);
            }
        }

        public static int b() {
            int i6 = f12547d;
            int i9 = i6 % 7748560;
            f12547d = i6 + 1;
            if (i9 != 0) {
                return f12546a;
            }
            int myUid = Process.myUid();
            f12546a = myUid;
            return myUid;
        }

        public final long a(qx qxVar, long j) {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            } else if (!this.f12558b) {
                long j5 = this.f12549i;
                if (j5 == 0) {
                    return -1;
                }
                long a3 = super.a(qxVar, Math.min(j5, j));
                if (a3 != -1) {
                    long j9 = this.f12549i - a3;
                    this.f12549i = j9;
                    if (j9 == 0) {
                        a(true, (IOException) null);
                    }
                    return a3;
                }
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, (IOException) protocolException);
                throw protocolException;
            } else {
                throw new IllegalStateException("closed");
            }
        }

        public final void close() {
            if (!this.f12558b) {
                if (this.f12549i != 0 && !or.e((rq) this, TimeUnit.MILLISECONDS)) {
                    a(false, (IOException) null);
                }
                this.f12558b = true;
            }
        }
    }

    public final class e implements ro {

        /* renamed from: a  reason: collision with root package name */
        public static int f12566a;

        /* renamed from: b  reason: collision with root package name */
        public static int f12567b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f12568c;

        /* renamed from: d  reason: collision with root package name */
        private final rd f12569d = new rd(ps.this.f12541d.d());

        /* renamed from: e  reason: collision with root package name */
        private long f12570e;

        public e(long j) {
            this.f12570e = j;
        }

        public static int c() {
            int i6 = f12566a;
            int i9 = i6 % 7709232;
            f12566a = i6 + 1;
            if (i9 != 0) {
                return f12567b;
            }
            int myUid = Process.myUid();
            f12567b = myUid;
            return myUid;
        }

        public final void close() {
            if (!this.f12568c) {
                this.f12568c = true;
                if (this.f12570e <= 0) {
                    ps.e(this.f12569d);
                    ps.this.f12540c = 3;
                    return;
                }
                throw new ProtocolException("unexpected end of stream");
            }
        }

        public final rn d() {
            return this.f12569d;
        }

        public final void flush() {
            if (!this.f12568c) {
                ps.this.f12541d.flush();
            }
        }

        public final void d(qx qxVar, long j) {
            if (!this.f12568c) {
                or.a(qxVar.e(), j);
                if (j <= this.f12570e) {
                    ps.this.f12541d.d(qxVar, j);
                    this.f12570e -= j;
                    return;
                }
                StringBuilder sb = new StringBuilder("expected ");
                sb.append(this.f12570e);
                sb.append(" bytes but received ");
                sb.append(j);
                throw new ProtocolException(sb.toString());
            }
            throw new IllegalStateException("closed");
        }
    }

    public ps(of ofVar, pi piVar, qy qyVar, ra raVar) {
        this.f12542e = ofVar;
        this.f12539b = piVar;
        this.f12538a = qyVar;
        this.f12541d = raVar;
    }

    private String h() {
        String a3 = this.f12538a.a(this.f12543i);
        this.f12543i -= (long) a3.length();
        return a3;
    }

    public final ok a(oo ooVar) {
        pi piVar = this.f12539b;
        nz nzVar = piVar.f12485d;
        no noVar = piVar.f12483b;
        String e9 = ooVar.e(HttpHeaders.CONTENT_TYPE);
        if (!pm.a(ooVar)) {
            return new pl(e9, 0, rl.c(d(0)));
        }
        if ("chunked".equalsIgnoreCase(ooVar.e("Transfer-Encoding"))) {
            oc e10 = ooVar.d().e();
            if (this.f12540c == 4) {
                this.f12540c = 5;
                return new pl(e9, -1, rl.c((rq) new b(e10)));
            }
            StringBuilder sb = new StringBuilder("state: ");
            sb.append(this.f12540c);
            throw new IllegalStateException(sb.toString());
        }
        long d9 = pm.d(ooVar);
        if (d9 != -1) {
            return new pl(e9, d9, rl.c(d(d9)));
        }
        if (this.f12540c == 4) {
            pi piVar2 = this.f12539b;
            if (piVar2 != null) {
                this.f12540c = 5;
                piVar2.d();
                return new pl(e9, -1, rl.c((rq) new f()));
            }
            throw new IllegalStateException("streamAllocation == null");
        }
        StringBuilder sb2 = new StringBuilder("state: ");
        sb2.append(this.f12540c);
        throw new IllegalStateException(sb2.toString());
    }

    public final void b() {
        pc b9 = this.f12539b.b();
        if (b9 != null) {
            b9.a();
        }
    }

    public final ro c(on onVar, long j5) {
        if ("chunked".equalsIgnoreCase(onVar.e("Transfer-Encoding"))) {
            if (this.f12540c == 1) {
                this.f12540c = 2;
                return new d();
            }
            StringBuilder sb = new StringBuilder("state: ");
            sb.append(this.f12540c);
            throw new IllegalStateException(sb.toString());
        } else if (j5 == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        } else if (this.f12540c == 1) {
            this.f12540c = 2;
            return new e(j5);
        } else {
            StringBuilder sb2 = new StringBuilder("state: ");
            sb2.append(this.f12540c);
            throw new IllegalStateException(sb2.toString());
        }
    }

    public final od d() {
        od.d dVar = new od.d();
        while (true) {
            String h5 = h();
            if (h5.length() == 0) {
                return dVar.c();
            }
            op.f12332d.e(dVar, h5);
        }
    }

    public final void e(on onVar) {
        Proxy.Type type = this.f12539b.b().b().c().type();
        StringBuilder sb = new StringBuilder();
        sb.append(onVar.d());
        sb.append(' ');
        if (onVar.j() || type != Proxy.Type.HTTP) {
            sb.append(pp.e(onVar.e()));
        } else {
            sb.append(onVar.e());
        }
        sb.append(" HTTP/1.1");
        e(onVar.a(), sb.toString());
    }

    public abstract class c implements rq {

        /* renamed from: c  reason: collision with root package name */
        public static int f12555c;

        /* renamed from: e  reason: collision with root package name */
        public static int f12556e;

        /* renamed from: a  reason: collision with root package name */
        private long f12557a;

        /* renamed from: b  reason: collision with root package name */
        protected boolean f12558b;

        /* renamed from: d  reason: collision with root package name */
        private rd f12559d;

        private c() {
            this.f12559d = new rd(ps.this.f12538a.d());
            this.f12557a = 0;
        }

        public static int c() {
            int i6 = f12555c;
            int i9 = i6 % 7261350;
            f12555c = i6 + 1;
            if (i9 != 0) {
                return f12556e;
            }
            int maxMemory = (int) Runtime.getRuntime().maxMemory();
            f12556e = maxMemory;
            return maxMemory;
        }

        public long a(qx qxVar, long j5) {
            try {
                long a3 = ps.this.f12538a.a(qxVar, j5);
                if (a3 > 0) {
                    this.f12557a += a3;
                }
                return a3;
            } catch (IOException e9) {
                a(false, e9);
                throw e9;
            }
        }

        public final rn d() {
            return this.f12559d;
        }

        public /* synthetic */ c(ps psVar, byte b9) {
            this();
        }

        public final void a(boolean z9, IOException iOException) {
            int i6 = ps.this.f12540c;
            if (i6 != 6) {
                if (i6 == 5) {
                    ps.e(this.f12559d);
                    ps psVar = ps.this;
                    psVar.f12540c = 6;
                    pi piVar = psVar.f12539b;
                    if (piVar != null) {
                        piVar.b(!z9, (pg) psVar, iOException);
                        return;
                    }
                    return;
                }
                StringBuilder sb = new StringBuilder("state: ");
                sb.append(ps.this.f12540c);
                throw new IllegalStateException(sb.toString());
            }
        }
    }

    public final rq d(long j5) {
        if (this.f12540c == 4) {
            this.f12540c = 5;
            return new a(j5);
        }
        StringBuilder sb = new StringBuilder("state: ");
        sb.append(this.f12540c);
        throw new IllegalStateException(sb.toString());
    }

    public final class d implements ro {
        private static final byte[] $$a = null;
        private static final int $$b = 0;

        /* renamed from: b  reason: collision with root package name */
        public static int f12560b;

        /* renamed from: e  reason: collision with root package name */
        public static int f12561e;

        /* renamed from: h  reason: collision with root package name */
        private static int f12562h = 0;
        private static int j = 1;

        /* renamed from: a  reason: collision with root package name */
        private boolean f12563a;

        /* renamed from: d  reason: collision with root package name */
        private final rd f12565d = new rd(ps.this.f12541d.d());

        static {
            init$0();
        }

        public d() {
        }

        public static int b() {
            int i6 = f12561e;
            int i9 = i6 % 5814336;
            f12561e = i6 + 1;
            if (i9 != 0) {
                return f12560b;
            }
            int i10 = h.i(816170734);
            f12560b = i10;
            return i10;
        }

        public static void d(long j5, long j9) {
            j = (f12562h + 9) % 128;
            Class<bu.a> cls = bu.a.class;
            Object obj = cls.getField("a").get((Object) null);
            int i6 = (f12562h + 27) % 128;
            j = i6;
            int i9 = (i6 ^ 122) + ((i6 & 122) << 1);
            f12562h = ((i9 ^ -1) + (i9 << 1)) % 128;
            try {
                Object[] objArr = new Object[2];
                objArr[1] = obj;
                objArr[0] = null;
                byte[] bArr = $$a;
                byte b9 = bArr[9];
                byte b10 = (byte) b9;
                Object[] objArr2 = new Object[1];
                f((byte) (b9 - 1), b10, (byte) b10, objArr2);
                Class<?> cls2 = Class.forName((String) objArr2[0]);
                byte b11 = (byte) bArr[9];
                byte b12 = (byte) (b11 - 1);
                Object[] objArr3 = new Object[1];
                f(b11, b12, (byte) b12, objArr3);
                Method method = cls2.getMethod((String) objArr3[0], new Class[]{Context.class, cls});
                method.setAccessible(true);
                method.invoke((Object) null, objArr);
                int i10 = f12562h;
                int i11 = i10 & 11;
                int i12 = (i10 | 11) & (~i11);
                int i13 = -(-(i11 << 1));
                int i14 = ((i12 | i13) << 1) - (i12 ^ i13);
                j = i14 % 128;
                if (i14 % 2 == 0) {
                    throw null;
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private static void f(byte r6, int r7, short r8, java.lang.Object[] r9) {
            /*
                byte[] r0 = $$a
                int r6 = r6 * 17
                int r1 = 18 - r6
                int r7 = r7 * 2
                int r7 = r7 + 97
                int r8 = r8 * 17
                int r8 = 20 - r8
                byte[] r1 = new byte[r1]
                int r6 = 17 - r6
                r2 = 0
                if (r0 != 0) goto L_0x0019
                r3 = r0
                r4 = 0
                r0 = r8
                goto L_0x0033
            L_0x0019:
                r3 = 0
            L_0x001a:
                int r8 = r8 + 1
                byte r4 = (byte) r7
                r1[r3] = r4
                if (r3 != r6) goto L_0x0029
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L_0x0029:
                int r3 = r3 + 1
                byte r4 = r0[r8]
                r5 = r8
                r8 = r7
                r7 = r4
                r4 = r3
                r3 = r0
                r0 = r5
            L_0x0033:
                int r7 = -r7
                int r8 = r8 + r7
                int r7 = r8 + 3
                r8 = r0
                r0 = r3
                r3 = r4
                goto L_0x001a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ps.d.f(byte, int, short, java.lang.Object[]):void");
        }

        public static void init$0() {
            $$a = new byte[]{58, -68, -98, -33, -9, 5, 66, -53, 8, 1, 1, -12, 18, 5, 56, -66, 18, -4, 64, -49, -16};
            $$b = 133;
        }

        public final synchronized void close() {
            if (!this.f12563a) {
                this.f12563a = true;
                ps.this.f12541d.c("0\r\n\r\n");
                ps.e(this.f12565d);
                ps.this.f12540c = 3;
            }
        }

        public final synchronized void flush() {
            if (!this.f12563a) {
                ps.this.f12541d.flush();
            }
        }

        public final rn d() {
            return this.f12565d;
        }

        public final void d(qx qxVar, long j5) {
            if (this.f12563a) {
                throw new IllegalStateException("closed");
            } else if (j5 != 0) {
                ps.this.f12541d.h(j5);
                ps.this.f12541d.c("\r\n");
                ps.this.f12541d.d(qxVar, j5);
                ps.this.f12541d.c("\r\n");
            }
        }
    }

    public class f extends c {

        /* renamed from: a  reason: collision with root package name */
        public static int f12572a;

        /* renamed from: d  reason: collision with root package name */
        public static int f12573d;

        /* renamed from: h  reason: collision with root package name */
        private boolean f12574h;

        public f() {
            super(ps.this, (byte) 0);
        }

        public final long a(qx qxVar, long j5) {
            if (j5 < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j5)));
            } else if (this.f12558b) {
                throw new IllegalStateException("closed");
            } else if (this.f12574h) {
                return -1;
            } else {
                long a3 = super.a(qxVar, j5);
                if (a3 != -1) {
                    return a3;
                }
                this.f12574h = true;
                a(true, (IOException) null);
                return -1;
            }
        }

        public final void close() {
            if (!this.f12558b) {
                if (!this.f12574h) {
                    a(false, (IOException) null);
                }
                this.f12558b = true;
            }
        }

        public static int a() {
            int i6 = f12572a;
            int i9 = i6 % 5074123;
            f12572a = i6 + 1;
            if (i9 != 0) {
                return f12573d;
            }
            int maxMemory = (int) Runtime.getRuntime().maxMemory();
            f12573d = maxMemory;
            return maxMemory;
        }
    }

    public final void c() {
        this.f12541d.flush();
    }

    public final void e(od odVar, String str) {
        if (this.f12540c == 0) {
            this.f12541d.c(str).c("\r\n");
            int a3 = odVar.a();
            for (int i6 = 0; i6 < a3; i6++) {
                this.f12541d.c(odVar.d(i6)).c(": ").c(odVar.c(i6)).c("\r\n");
            }
            this.f12541d.c("\r\n");
            this.f12540c = 1;
            return;
        }
        StringBuilder sb = new StringBuilder("state: ");
        sb.append(this.f12540c);
        throw new IllegalStateException(sb.toString());
    }

    public class b extends c {

        /* renamed from: a  reason: collision with root package name */
        public static int f12550a;

        /* renamed from: d  reason: collision with root package name */
        public static int f12551d;

        /* renamed from: g  reason: collision with root package name */
        private boolean f12553g = true;

        /* renamed from: i  reason: collision with root package name */
        private final oc f12554i;
        private long j = -1;

        public b(oc ocVar) {
            super(ps.this, (byte) 0);
            this.f12554i = ocVar;
        }

        public final long a(qx qxVar, long j5) {
            if (j5 < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j5)));
            } else if (this.f12558b) {
                throw new IllegalStateException("closed");
            } else if (!this.f12553g) {
                return -1;
            } else {
                long j9 = this.j;
                if (j9 == 0 || j9 == -1) {
                    if (j9 != -1) {
                        ps.this.f12538a.k();
                    }
                    try {
                        this.j = ps.this.f12538a.o();
                        String trim = ps.this.f12538a.k().trim();
                        if (this.j < 0 || (!trim.isEmpty() && !trim.startsWith(";"))) {
                            StringBuilder sb = new StringBuilder("expected chunk size and optional extensions but was \"");
                            sb.append(this.j);
                            sb.append(trim);
                            sb.append("\"");
                            throw new ProtocolException(sb.toString());
                        }
                        if (this.j == 0) {
                            this.f12553g = false;
                            pm.c(ps.this.f12542e.b(), this.f12554i, ps.this.d());
                            a(true, (IOException) null);
                        }
                        if (!this.f12553g) {
                            return -1;
                        }
                    } catch (NumberFormatException e9) {
                        throw new ProtocolException(e9.getMessage());
                    }
                }
                long a3 = super.a(qxVar, Math.min(j5, this.j));
                if (a3 != -1) {
                    this.j -= a3;
                    return a3;
                }
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, (IOException) protocolException);
                throw protocolException;
            }
        }

        public final void close() {
            if (!this.f12558b) {
                if (this.f12553g && !or.e((rq) this, TimeUnit.MILLISECONDS)) {
                    a(false, (IOException) null);
                }
                this.f12558b = true;
            }
        }

        public static int a() {
            int i6 = f12551d;
            int i9 = i6 % 5003942;
            f12551d = i6 + 1;
            if (i9 != 0) {
                return f12550a;
            }
            int i10 = h.i(821539961);
            f12550a = i10;
            return i10;
        }
    }

    public static void e(rd rdVar) {
        rn rnVar = rdVar.f12988e;
        rn rnVar2 = rn.f13044a;
        if (rnVar2 != null) {
            rdVar.f12988e = rnVar2;
            rnVar.d_();
            rnVar.e_();
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public final void a() {
        this.f12541d.flush();
    }

    public final oo.e a(boolean z9) {
        int i6 = this.f12540c;
        if (i6 == 1 || i6 == 3) {
            try {
                pq c9 = pq.c(h());
                oo.e d9 = new oo.e().e(c9.f12535b).c(c9.f12534a).c(c9.f12536e).d(d());
                if (z9 && c9.f12534a == 100) {
                    return null;
                }
                if (c9.f12534a == 100) {
                    this.f12540c = 3;
                    return d9;
                }
                this.f12540c = 4;
                return d9;
            } catch (EOFException e9) {
                StringBuilder sb = new StringBuilder("unexpected end of stream on ");
                sb.append(this.f12539b);
                IOException iOException = new IOException(sb.toString());
                iOException.initCause(e9);
                throw iOException;
            }
        } else {
            StringBuilder sb2 = new StringBuilder("state: ");
            sb2.append(this.f12540c);
            throw new IllegalStateException(sb2.toString());
        }
    }

    public static int e() {
        int i6 = j;
        int i9 = i6 % 5243676;
        j = i6 + 1;
        if (i9 != 0) {
            return f12537h;
        }
        int myTid = Process.myTid();
        f12537h = myTid;
        return myTid;
    }
}
