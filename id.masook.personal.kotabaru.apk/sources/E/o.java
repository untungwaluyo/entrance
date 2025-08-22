package E;

import A1.c;
import B.i;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.stetho.server.http.HttpStatus;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParserException;
import z.e;

public final class o {

    /* renamed from: d  reason: collision with root package name */
    public static final int[] f881d = {0, 4, 8};

    /* renamed from: e  reason: collision with root package name */
    public static final SparseIntArray f882e;

    /* renamed from: f  reason: collision with root package name */
    public static final SparseIntArray f883f;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f884a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public final boolean f885b = true;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f886c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f882e = sparseIntArray;
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        f883f = sparseIntArray2;
        sparseIntArray.append(82, 25);
        sparseIntArray.append(83, 26);
        sparseIntArray.append(85, 29);
        sparseIntArray.append(86, 30);
        sparseIntArray.append(92, 36);
        sparseIntArray.append(91, 35);
        sparseIntArray.append(63, 4);
        sparseIntArray.append(62, 3);
        sparseIntArray.append(58, 1);
        sparseIntArray.append(60, 91);
        sparseIntArray.append(59, 92);
        sparseIntArray.append(HttpStatus.HTTP_SWITCHING_PROTOCOLS, 6);
        sparseIntArray.append(102, 7);
        sparseIntArray.append(70, 17);
        sparseIntArray.append(71, 18);
        sparseIntArray.append(72, 19);
        sparseIntArray.append(54, 99);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(87, 32);
        sparseIntArray.append(88, 33);
        sparseIntArray.append(69, 10);
        sparseIntArray.append(68, 9);
        sparseIntArray.append(106, 13);
        sparseIntArray.append(109, 16);
        sparseIntArray.append(107, 14);
        sparseIntArray.append(104, 11);
        sparseIntArray.append(108, 15);
        sparseIntArray.append(105, 12);
        sparseIntArray.append(95, 40);
        sparseIntArray.append(80, 39);
        sparseIntArray.append(79, 41);
        sparseIntArray.append(94, 42);
        sparseIntArray.append(78, 20);
        sparseIntArray.append(93, 37);
        sparseIntArray.append(67, 5);
        sparseIntArray.append(81, 87);
        sparseIntArray.append(90, 87);
        sparseIntArray.append(84, 87);
        sparseIntArray.append(61, 87);
        sparseIntArray.append(57, 87);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(96, 95);
        sparseIntArray.append(73, 96);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(97, 54);
        sparseIntArray.append(74, 55);
        sparseIntArray.append(98, 56);
        sparseIntArray.append(75, 57);
        sparseIntArray.append(99, 58);
        sparseIntArray.append(76, 59);
        sparseIntArray.append(64, 61);
        sparseIntArray.append(66, 62);
        sparseIntArray.append(65, 63);
        sparseIntArray.append(28, 64);
        sparseIntArray.append(121, 65);
        sparseIntArray.append(35, 66);
        sparseIntArray.append(122, 67);
        sparseIntArray.append(113, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(112, 68);
        sparseIntArray.append(100, 69);
        sparseIntArray.append(77, 70);
        sparseIntArray.append(111, 97);
        sparseIntArray.append(32, 71);
        sparseIntArray.append(30, 72);
        sparseIntArray.append(31, 73);
        sparseIntArray.append(33, 74);
        sparseIntArray.append(29, 75);
        sparseIntArray.append(114, 76);
        sparseIntArray.append(89, 77);
        sparseIntArray.append(123, 78);
        sparseIntArray.append(56, 80);
        sparseIntArray.append(55, 81);
        sparseIntArray.append(116, 82);
        sparseIntArray.append(120, 83);
        sparseIntArray.append(119, 84);
        sparseIntArray.append(118, 85);
        sparseIntArray.append(117, 86);
        sparseIntArray2.append(85, 6);
        sparseIntArray2.append(85, 7);
        sparseIntArray2.append(0, 27);
        sparseIntArray2.append(89, 13);
        sparseIntArray2.append(92, 16);
        sparseIntArray2.append(90, 14);
        sparseIntArray2.append(87, 11);
        sparseIntArray2.append(91, 15);
        sparseIntArray2.append(88, 12);
        sparseIntArray2.append(78, 40);
        sparseIntArray2.append(71, 39);
        sparseIntArray2.append(70, 41);
        sparseIntArray2.append(77, 42);
        sparseIntArray2.append(69, 20);
        sparseIntArray2.append(76, 37);
        sparseIntArray2.append(60, 5);
        sparseIntArray2.append(72, 87);
        sparseIntArray2.append(75, 87);
        sparseIntArray2.append(73, 87);
        sparseIntArray2.append(57, 87);
        sparseIntArray2.append(56, 87);
        sparseIntArray2.append(5, 24);
        sparseIntArray2.append(7, 28);
        sparseIntArray2.append(23, 31);
        sparseIntArray2.append(24, 8);
        sparseIntArray2.append(6, 34);
        sparseIntArray2.append(8, 2);
        sparseIntArray2.append(3, 23);
        sparseIntArray2.append(4, 21);
        sparseIntArray2.append(79, 95);
        sparseIntArray2.append(64, 96);
        sparseIntArray2.append(2, 22);
        sparseIntArray2.append(13, 43);
        sparseIntArray2.append(26, 44);
        sparseIntArray2.append(21, 45);
        sparseIntArray2.append(22, 46);
        sparseIntArray2.append(20, 60);
        sparseIntArray2.append(18, 47);
        sparseIntArray2.append(19, 48);
        sparseIntArray2.append(14, 49);
        sparseIntArray2.append(15, 50);
        sparseIntArray2.append(16, 51);
        sparseIntArray2.append(17, 52);
        sparseIntArray2.append(25, 53);
        sparseIntArray2.append(80, 54);
        sparseIntArray2.append(65, 55);
        sparseIntArray2.append(81, 56);
        sparseIntArray2.append(66, 57);
        sparseIntArray2.append(82, 58);
        sparseIntArray2.append(67, 59);
        sparseIntArray2.append(59, 62);
        sparseIntArray2.append(58, 63);
        sparseIntArray2.append(28, 64);
        sparseIntArray2.append(105, 65);
        sparseIntArray2.append(34, 66);
        sparseIntArray2.append(106, 67);
        sparseIntArray2.append(96, 79);
        sparseIntArray2.append(1, 38);
        sparseIntArray2.append(97, 98);
        sparseIntArray2.append(95, 68);
        sparseIntArray2.append(83, 69);
        sparseIntArray2.append(68, 70);
        sparseIntArray2.append(32, 71);
        sparseIntArray2.append(30, 72);
        sparseIntArray2.append(31, 73);
        sparseIntArray2.append(33, 74);
        sparseIntArray2.append(29, 75);
        sparseIntArray2.append(98, 76);
        sparseIntArray2.append(74, 77);
        sparseIntArray2.append(107, 78);
        sparseIntArray2.append(55, 80);
        sparseIntArray2.append(54, 81);
        sparseIntArray2.append(100, 82);
        sparseIntArray2.append(104, 83);
        sparseIntArray2.append(103, 84);
        sparseIntArray2.append(102, 85);
        sparseIntArray2.append(HttpStatus.HTTP_SWITCHING_PROTOCOLS, 86);
        sparseIntArray2.append(94, 97);
    }

    public static int[] c(a aVar, String str) {
        int i6;
        HashMap hashMap;
        String[] split = str.split(",");
        Context context = aVar.getContext();
        int[] iArr = new int[split.length];
        int i9 = 0;
        int i10 = 0;
        while (i9 < split.length) {
            String trim = split[i9].trim();
            Object obj = null;
            try {
                i6 = r.class.getField(trim).getInt((Object) null);
            } catch (Exception unused) {
                i6 = 0;
            }
            if (i6 == 0) {
                i6 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i6 == 0 && aVar.isInEditMode() && (aVar.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) aVar.getParent();
                constraintLayout.getClass();
                if ((trim instanceof String) && (hashMap = constraintLayout.f7174m) != null && hashMap.containsKey(trim)) {
                    obj = constraintLayout.f7174m.get(trim);
                }
                if (obj != null && (obj instanceof Integer)) {
                    i6 = ((Integer) obj).intValue();
                }
            }
            iArr[i10] = i6;
            i9++;
            i10++;
        }
        if (i10 != split.length) {
            return Arrays.copyOf(iArr, i10);
        }
        return iArr;
    }

    /* JADX WARNING: type inference failed for: r14v91, types: [E.i, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x04cb, code lost:
        r10 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x04d9, code lost:
        r0 = r0 + r10;
        r13 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x050f, code lost:
        r10 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0526, code lost:
        r10 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x007d, code lost:
        r10 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:165:0x0666, code lost:
        r10 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:231:0x096e, code lost:
        r11 = r11 + r10;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static E.j d(android.content.Context r16, android.util.AttributeSet r17, boolean r18) {
        /*
            E.j r1 = new E.j
            r1.<init>()
            if (r18 == 0) goto L_0x000e
            int[] r2 = E.s.f890c
        L_0x0009:
            r3 = r16
            r4 = r17
            goto L_0x0011
        L_0x000e:
            int[] r2 = E.s.f888a
            goto L_0x0009
        L_0x0011:
            android.content.res.TypedArray r2 = r3.obtainStyledAttributes(r4, r2)
            int[] r3 = f881d
            android.util.SparseIntArray r4 = f882e
            E.m r5 = r1.f787b
            java.lang.String[] r6 = A.a.f1a
            E.n r7 = r1.f790e
            E.l r8 = r1.f788c
            E.k r9 = r1.f789d
            java.lang.String r12 = "/"
            r13 = 3
            r10 = 0
            if (r18 == 0) goto L_0x04de
            int r11 = r2.getIndexCount()
            E.i r14 = new E.i
            r14.<init>()
            r15 = 10
            int[] r0 = new int[r15]
            r14.f775a = r0
            int[] r0 = new int[r15]
            r14.f776b = r0
            r14.f777c = r10
            int[] r0 = new int[r15]
            r14.f778d = r0
            float[] r0 = new float[r15]
            r14.f779e = r0
            r14.f780f = r10
            r0 = 5
            int[] r15 = new int[r0]
            r14.f781g = r15
            java.lang.String[] r15 = new java.lang.String[r0]
            r14.f782h = r15
            r14.f783i = r10
            r15 = 4
            int[] r0 = new int[r15]
            r14.j = r0
            boolean[] r0 = new boolean[r15]
            r14.f784k = r0
            r14.f785l = r10
            r8.getClass()
            r9.getClass()
            r7.getClass()
            r0 = 0
        L_0x0068:
            if (r0 >= r11) goto L_0x0978
            int r15 = r2.getIndex(r0)
            android.util.SparseIntArray r10 = f883f
            int r10 = r10.get(r15)
            switch(r10) {
                case 2: goto L_0x04cd;
                case 3: goto L_0x0077;
                case 4: goto L_0x0077;
                case 5: goto L_0x04c3;
                case 6: goto L_0x04b7;
                case 7: goto L_0x04ab;
                case 8: goto L_0x049e;
                case 9: goto L_0x0077;
                case 10: goto L_0x0077;
                case 11: goto L_0x0491;
                case 12: goto L_0x0484;
                case 13: goto L_0x0477;
                case 14: goto L_0x046a;
                case 15: goto L_0x045d;
                case 16: goto L_0x0450;
                case 17: goto L_0x0443;
                case 18: goto L_0x0436;
                case 19: goto L_0x0429;
                case 20: goto L_0x041c;
                case 21: goto L_0x040f;
                case 22: goto L_0x0400;
                case 23: goto L_0x03f3;
                case 24: goto L_0x03e6;
                case 25: goto L_0x0077;
                case 26: goto L_0x0077;
                case 27: goto L_0x03d9;
                case 28: goto L_0x03cc;
                case 29: goto L_0x0077;
                case 30: goto L_0x0077;
                case 31: goto L_0x03bf;
                case 32: goto L_0x0077;
                case 33: goto L_0x0077;
                case 34: goto L_0x03b2;
                case 35: goto L_0x0077;
                case 36: goto L_0x0077;
                case 37: goto L_0x03a5;
                case 38: goto L_0x0396;
                case 39: goto L_0x0389;
                case 40: goto L_0x037c;
                case 41: goto L_0x036f;
                case 42: goto L_0x0362;
                case 43: goto L_0x0355;
                case 44: goto L_0x0344;
                case 45: goto L_0x0337;
                case 46: goto L_0x032a;
                case 47: goto L_0x031d;
                case 48: goto L_0x0310;
                case 49: goto L_0x0303;
                case 50: goto L_0x02f6;
                case 51: goto L_0x02e9;
                case 52: goto L_0x02dc;
                case 53: goto L_0x02cf;
                case 54: goto L_0x02c2;
                case 55: goto L_0x02b5;
                case 56: goto L_0x02a8;
                case 57: goto L_0x029b;
                case 58: goto L_0x028e;
                case 59: goto L_0x0281;
                case 60: goto L_0x0274;
                case 61: goto L_0x0077;
                case 62: goto L_0x0267;
                case 63: goto L_0x025a;
                case 64: goto L_0x024d;
                case 65: goto L_0x022a;
                case 66: goto L_0x021e;
                case 67: goto L_0x0211;
                case 68: goto L_0x0204;
                case 69: goto L_0x01f7;
                case 70: goto L_0x01ea;
                case 71: goto L_0x007d;
                case 72: goto L_0x01dd;
                case 73: goto L_0x01d0;
                case 74: goto L_0x01c5;
                case 75: goto L_0x01b8;
                case 76: goto L_0x01ab;
                case 77: goto L_0x01a0;
                case 78: goto L_0x0193;
                case 79: goto L_0x0186;
                case 80: goto L_0x0179;
                case 81: goto L_0x016c;
                case 82: goto L_0x015f;
                case 83: goto L_0x0152;
                case 84: goto L_0x0145;
                case 85: goto L_0x0138;
                case 86: goto L_0x00d9;
                case 87: goto L_0x00d2;
                case 88: goto L_0x0077;
                case 89: goto L_0x0077;
                case 90: goto L_0x0077;
                case 91: goto L_0x0077;
                case 92: goto L_0x0077;
                case 93: goto L_0x00c6;
                case 94: goto L_0x00ba;
                case 95: goto L_0x00b5;
                case 96: goto L_0x00b0;
                case 97: goto L_0x00a4;
                case 98: goto L_0x008d;
                case 99: goto L_0x0081;
                default: goto L_0x0077;
            }
        L_0x0077:
            java.lang.Integer.toHexString(r15)
            r4.get(r15)
        L_0x007d:
            r10 = 1
        L_0x007e:
            r13 = 5
            goto L_0x04d9
        L_0x0081:
            boolean r10 = r9.f829g
            boolean r10 = r2.getBoolean(r15, r10)
            r15 = 99
            r14.d(r15, r10)
            goto L_0x007d
        L_0x008d:
            int r10 = D.a.f594q
            android.util.TypedValue r10 = r2.peekValue(r15)
            int r10 = r10.type
            if (r10 != r13) goto L_0x009b
            r2.getString(r15)
            goto L_0x007d
        L_0x009b:
            int r10 = r1.f786a
            int r10 = r2.getResourceId(r15, r10)
            r1.f786a = r10
            goto L_0x007d
        L_0x00a4:
            int r10 = r9.f844o0
            int r10 = r2.getInt(r15, r10)
            r15 = 97
            r14.b(r15, r10)
            goto L_0x007d
        L_0x00b0:
            r10 = 1
            g(r14, r2, r15, r10)
            goto L_0x007e
        L_0x00b5:
            r10 = 0
            g(r14, r2, r15, r10)
            goto L_0x007d
        L_0x00ba:
            int r10 = r9.f810S
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r15 = 94
            r14.b(r15, r10)
            goto L_0x007d
        L_0x00c6:
            int r10 = r9.f804L
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r15 = 93
            r14.b(r15, r10)
            goto L_0x007d
        L_0x00d2:
            java.lang.Integer.toHexString(r15)
            r4.get(r15)
            goto L_0x007d
        L_0x00d9:
            android.util.TypedValue r10 = r2.peekValue(r15)
            int r10 = r10.type
            r13 = 1
            if (r10 != r13) goto L_0x00f9
            r13 = -1
            int r10 = r2.getResourceId(r15, r13)
            r8.f863i = r10
            r15 = 89
            r14.b(r15, r10)
            int r10 = r8.f863i
            if (r10 == r13) goto L_0x007d
            r10 = -2
            r13 = 88
            r14.b(r13, r10)
            goto L_0x007d
        L_0x00f9:
            r13 = 3
            if (r10 != r13) goto L_0x012b
            java.lang.String r10 = r2.getString(r15)
            r8.f862h = r10
            r13 = 90
            r14.c(r13, r10)
            java.lang.String r10 = r8.f862h
            int r10 = r10.indexOf(r12)
            if (r10 <= 0) goto L_0x0123
            r10 = -1
            int r13 = r2.getResourceId(r15, r10)
            r8.f863i = r13
            r15 = 89
            r14.b(r15, r13)
            r13 = -2
            r15 = 88
            r14.b(r15, r13)
            goto L_0x007d
        L_0x0123:
            r10 = -1
            r15 = 88
            r14.b(r15, r10)
            goto L_0x007d
        L_0x012b:
            r10 = 88
            int r13 = r8.f863i
            int r13 = r2.getInteger(r15, r13)
            r14.b(r10, r13)
            goto L_0x007d
        L_0x0138:
            float r10 = r8.f860f
            float r10 = r2.getFloat(r15, r10)
            r13 = 85
            r14.a(r13, r10)
            goto L_0x007d
        L_0x0145:
            int r10 = r8.f861g
            int r10 = r2.getInteger(r15, r10)
            r13 = 84
            r14.b(r13, r10)
            goto L_0x007d
        L_0x0152:
            int r10 = r7.f876h
            int r10 = f(r2, r15, r10)
            r13 = 83
            r14.b(r13, r10)
            goto L_0x007d
        L_0x015f:
            int r10 = r8.f856b
            int r10 = r2.getInteger(r15, r10)
            r13 = 82
            r14.b(r13, r10)
            goto L_0x007d
        L_0x016c:
            boolean r10 = r9.f840m0
            boolean r10 = r2.getBoolean(r15, r10)
            r13 = 81
            r14.d(r13, r10)
            goto L_0x007d
        L_0x0179:
            boolean r10 = r9.f838l0
            boolean r10 = r2.getBoolean(r15, r10)
            r13 = 80
            r14.d(r13, r10)
            goto L_0x007d
        L_0x0186:
            float r10 = r8.f858d
            float r10 = r2.getFloat(r15, r10)
            r13 = 79
            r14.a(r13, r10)
            goto L_0x007d
        L_0x0193:
            int r10 = r5.f865b
            int r10 = r2.getInt(r15, r10)
            r13 = 78
            r14.b(r13, r10)
            goto L_0x007d
        L_0x01a0:
            r10 = 77
            java.lang.String r13 = r2.getString(r15)
            r14.c(r10, r13)
            goto L_0x007d
        L_0x01ab:
            int r10 = r8.f857c
            int r10 = r2.getInt(r15, r10)
            r13 = 76
            r14.b(r13, r10)
            goto L_0x007d
        L_0x01b8:
            boolean r10 = r9.f842n0
            boolean r10 = r2.getBoolean(r15, r10)
            r13 = 75
            r14.d(r13, r10)
            goto L_0x007d
        L_0x01c5:
            r10 = 74
            java.lang.String r13 = r2.getString(r15)
            r14.c(r10, r13)
            goto L_0x007d
        L_0x01d0:
            int r10 = r9.g0
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 73
            r14.b(r13, r10)
            goto L_0x007d
        L_0x01dd:
            int r10 = r9.f828f0
            int r10 = r2.getInt(r15, r10)
            r13 = 72
            r14.b(r13, r10)
            goto L_0x007d
        L_0x01ea:
            r10 = 70
            r13 = 1065353216(0x3f800000, float:1.0)
            float r15 = r2.getFloat(r15, r13)
            r14.a(r10, r15)
            goto L_0x007d
        L_0x01f7:
            r13 = 1065353216(0x3f800000, float:1.0)
            r10 = 69
            float r15 = r2.getFloat(r15, r13)
            r14.a(r10, r15)
            goto L_0x007d
        L_0x0204:
            float r10 = r5.f867d
            float r10 = r2.getFloat(r15, r10)
            r13 = 68
            r14.a(r13, r10)
            goto L_0x007d
        L_0x0211:
            float r10 = r8.f859e
            float r10 = r2.getFloat(r15, r10)
            r13 = 67
            r14.a(r13, r10)
            goto L_0x007d
        L_0x021e:
            r10 = 66
            r13 = 0
            int r15 = r2.getInt(r15, r13)
            r14.b(r10, r15)
            goto L_0x007d
        L_0x022a:
            r13 = 0
            android.util.TypedValue r10 = r2.peekValue(r15)
            int r10 = r10.type
            r13 = 3
            if (r10 != r13) goto L_0x023f
            java.lang.String r10 = r2.getString(r15)
            r13 = 65
            r14.c(r13, r10)
            goto L_0x007d
        L_0x023f:
            r10 = 0
            r13 = 65
            int r15 = r2.getInteger(r15, r10)
            r10 = r6[r15]
            r14.c(r13, r10)
            goto L_0x007d
        L_0x024d:
            int r10 = r8.f855a
            int r10 = f(r2, r15, r10)
            r13 = 64
            r14.b(r13, r10)
            goto L_0x007d
        L_0x025a:
            float r10 = r9.f794B
            float r10 = r2.getFloat(r15, r10)
            r13 = 63
            r14.a(r13, r10)
            goto L_0x007d
        L_0x0267:
            int r10 = r9.f793A
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 62
            r14.b(r13, r10)
            goto L_0x007d
        L_0x0274:
            float r10 = r7.f869a
            float r10 = r2.getFloat(r15, r10)
            r13 = 60
            r14.a(r13, r10)
            goto L_0x007d
        L_0x0281:
            int r10 = r9.f823c0
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 59
            r14.b(r13, r10)
            goto L_0x007d
        L_0x028e:
            int r10 = r9.f821b0
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 58
            r14.b(r13, r10)
            goto L_0x007d
        L_0x029b:
            int r10 = r9.f819a0
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 57
            r14.b(r13, r10)
            goto L_0x007d
        L_0x02a8:
            int r10 = r9.f817Z
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 56
            r14.b(r13, r10)
            goto L_0x007d
        L_0x02b5:
            int r10 = r9.f816Y
            int r10 = r2.getInt(r15, r10)
            r13 = 55
            r14.b(r13, r10)
            goto L_0x007d
        L_0x02c2:
            int r10 = r9.f815X
            int r10 = r2.getInt(r15, r10)
            r13 = 54
            r14.b(r13, r10)
            goto L_0x007d
        L_0x02cf:
            float r10 = r7.f878k
            float r10 = r2.getDimension(r15, r10)
            r13 = 53
            r14.a(r13, r10)
            goto L_0x007d
        L_0x02dc:
            float r10 = r7.j
            float r10 = r2.getDimension(r15, r10)
            r13 = 52
            r14.a(r13, r10)
            goto L_0x007d
        L_0x02e9:
            float r10 = r7.f877i
            float r10 = r2.getDimension(r15, r10)
            r13 = 51
            r14.a(r13, r10)
            goto L_0x007d
        L_0x02f6:
            float r10 = r7.f875g
            float r10 = r2.getDimension(r15, r10)
            r13 = 50
            r14.a(r13, r10)
            goto L_0x007d
        L_0x0303:
            float r10 = r7.f874f
            float r10 = r2.getDimension(r15, r10)
            r13 = 49
            r14.a(r13, r10)
            goto L_0x007d
        L_0x0310:
            float r10 = r7.f873e
            float r10 = r2.getFloat(r15, r10)
            r13 = 48
            r14.a(r13, r10)
            goto L_0x007d
        L_0x031d:
            float r10 = r7.f872d
            float r10 = r2.getFloat(r15, r10)
            r13 = 47
            r14.a(r13, r10)
            goto L_0x007d
        L_0x032a:
            float r10 = r7.f871c
            float r10 = r2.getFloat(r15, r10)
            r13 = 46
            r14.a(r13, r10)
            goto L_0x007d
        L_0x0337:
            float r10 = r7.f870b
            float r10 = r2.getFloat(r15, r10)
            r13 = 45
            r14.a(r13, r10)
            goto L_0x007d
        L_0x0344:
            r10 = 44
            r13 = 1
            r14.d(r10, r13)
            float r13 = r7.f880m
            float r13 = r2.getDimension(r15, r13)
            r14.a(r10, r13)
            goto L_0x007d
        L_0x0355:
            float r10 = r5.f866c
            float r10 = r2.getFloat(r15, r10)
            r13 = 43
            r14.a(r13, r10)
            goto L_0x007d
        L_0x0362:
            int r10 = r9.f814W
            int r10 = r2.getInt(r15, r10)
            r13 = 42
            r14.b(r13, r10)
            goto L_0x007d
        L_0x036f:
            int r10 = r9.f813V
            int r10 = r2.getInt(r15, r10)
            r13 = 41
            r14.b(r13, r10)
            goto L_0x007d
        L_0x037c:
            float r10 = r9.f811T
            float r10 = r2.getFloat(r15, r10)
            r13 = 40
            r14.a(r13, r10)
            goto L_0x007d
        L_0x0389:
            float r10 = r9.f812U
            float r10 = r2.getFloat(r15, r10)
            r13 = 39
            r14.a(r13, r10)
            goto L_0x007d
        L_0x0396:
            int r10 = r1.f786a
            int r10 = r2.getResourceId(r15, r10)
            r1.f786a = r10
            r13 = 38
            r14.b(r13, r10)
            goto L_0x007d
        L_0x03a5:
            float r10 = r9.x
            float r10 = r2.getFloat(r15, r10)
            r13 = 37
            r14.a(r13, r10)
            goto L_0x007d
        L_0x03b2:
            int r10 = r9.f800H
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 34
            r14.b(r13, r10)
            goto L_0x007d
        L_0x03bf:
            int r10 = r9.f803K
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 31
            r14.b(r13, r10)
            goto L_0x007d
        L_0x03cc:
            int r10 = r9.f799G
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 28
            r14.b(r13, r10)
            goto L_0x007d
        L_0x03d9:
            int r10 = r9.f797E
            int r10 = r2.getInt(r15, r10)
            r13 = 27
            r14.b(r13, r10)
            goto L_0x007d
        L_0x03e6:
            int r10 = r9.f798F
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 24
            r14.b(r13, r10)
            goto L_0x007d
        L_0x03f3:
            int r10 = r9.f820b
            int r10 = r2.getLayoutDimension(r15, r10)
            r13 = 23
            r14.b(r13, r10)
            goto L_0x007d
        L_0x0400:
            int r10 = r5.f864a
            int r10 = r2.getInt(r15, r10)
            r10 = r3[r10]
            r13 = 22
            r14.b(r13, r10)
            goto L_0x007d
        L_0x040f:
            int r10 = r9.f822c
            int r10 = r2.getLayoutDimension(r15, r10)
            r13 = 21
            r14.b(r13, r10)
            goto L_0x007d
        L_0x041c:
            float r10 = r9.f852w
            float r10 = r2.getFloat(r15, r10)
            r13 = 20
            r14.a(r13, r10)
            goto L_0x007d
        L_0x0429:
            float r10 = r9.f827f
            float r10 = r2.getFloat(r15, r10)
            r13 = 19
            r14.a(r13, r10)
            goto L_0x007d
        L_0x0436:
            int r10 = r9.f826e
            int r10 = r2.getDimensionPixelOffset(r15, r10)
            r13 = 18
            r14.b(r13, r10)
            goto L_0x007d
        L_0x0443:
            int r10 = r9.f824d
            int r10 = r2.getDimensionPixelOffset(r15, r10)
            r13 = 17
            r14.b(r13, r10)
            goto L_0x007d
        L_0x0450:
            int r10 = r9.f806N
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 16
            r14.b(r13, r10)
            goto L_0x007d
        L_0x045d:
            int r10 = r9.f809R
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 15
            r14.b(r13, r10)
            goto L_0x007d
        L_0x046a:
            int r10 = r9.f807O
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 14
            r14.b(r13, r10)
            goto L_0x007d
        L_0x0477:
            int r10 = r9.f805M
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 13
            r14.b(r13, r10)
            goto L_0x007d
        L_0x0484:
            int r10 = r9.Q
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 12
            r14.b(r13, r10)
            goto L_0x007d
        L_0x0491:
            int r10 = r9.f808P
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 11
            r14.b(r13, r10)
            goto L_0x007d
        L_0x049e:
            int r10 = r9.f802J
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r13 = 8
            r14.b(r13, r10)
            goto L_0x007d
        L_0x04ab:
            int r10 = r9.f796D
            int r10 = r2.getDimensionPixelOffset(r15, r10)
            r13 = 7
            r14.b(r13, r10)
            goto L_0x007d
        L_0x04b7:
            int r10 = r9.f795C
            int r10 = r2.getDimensionPixelOffset(r15, r10)
            r13 = 6
            r14.b(r13, r10)
            goto L_0x007d
        L_0x04c3:
            java.lang.String r10 = r2.getString(r15)
            r13 = 5
            r14.c(r13, r10)
        L_0x04cb:
            r10 = 1
            goto L_0x04d9
        L_0x04cd:
            r13 = 5
            int r10 = r9.f801I
            int r10 = r2.getDimensionPixelSize(r15, r10)
            r15 = 2
            r14.b(r15, r10)
            goto L_0x04cb
        L_0x04d9:
            int r0 = r0 + r10
            r10 = 0
            r13 = 3
            goto L_0x0068
        L_0x04de:
            r10 = 1
            int r0 = r2.getIndexCount()
            r11 = 0
        L_0x04e4:
            if (r11 >= r0) goto L_0x0971
            int r13 = r2.getIndex(r11)
            if (r13 == r10) goto L_0x04fe
            r10 = 23
            r14 = 24
            if (r10 == r13) goto L_0x0502
            if (r14 == r13) goto L_0x0502
            r8.getClass()
            r9.getClass()
            r7.getClass()
            goto L_0x0502
        L_0x04fe:
            r10 = 23
            r14 = 24
        L_0x0502:
            int r15 = r4.get(r13)
            switch(r15) {
                case 1: goto L_0x0962;
                case 2: goto L_0x0956;
                case 3: goto L_0x094a;
                case 4: goto L_0x093e;
                case 5: goto L_0x0934;
                case 6: goto L_0x0928;
                case 7: goto L_0x091c;
                case 8: goto L_0x0910;
                case 9: goto L_0x0904;
                case 10: goto L_0x08f8;
                case 11: goto L_0x08ec;
                case 12: goto L_0x08e0;
                case 13: goto L_0x08d4;
                case 14: goto L_0x08c8;
                case 15: goto L_0x08bc;
                case 16: goto L_0x08b0;
                case 17: goto L_0x08a4;
                case 18: goto L_0x0898;
                case 19: goto L_0x088c;
                case 20: goto L_0x0880;
                case 21: goto L_0x0874;
                case 22: goto L_0x0864;
                case 23: goto L_0x0858;
                case 24: goto L_0x084c;
                case 25: goto L_0x0840;
                case 26: goto L_0x0834;
                case 27: goto L_0x0828;
                case 28: goto L_0x081c;
                case 29: goto L_0x0810;
                case 30: goto L_0x0804;
                case 31: goto L_0x07f8;
                case 32: goto L_0x07ec;
                case 33: goto L_0x07e0;
                case 34: goto L_0x07d4;
                case 35: goto L_0x07c8;
                case 36: goto L_0x07bc;
                case 37: goto L_0x07b0;
                case 38: goto L_0x07a4;
                case 39: goto L_0x0798;
                case 40: goto L_0x078c;
                case 41: goto L_0x0780;
                case 42: goto L_0x0774;
                case 43: goto L_0x0768;
                case 44: goto L_0x0759;
                case 45: goto L_0x074d;
                case 46: goto L_0x0741;
                case 47: goto L_0x0735;
                case 48: goto L_0x0729;
                case 49: goto L_0x071d;
                case 50: goto L_0x0711;
                case 51: goto L_0x0705;
                case 52: goto L_0x06f9;
                case 53: goto L_0x06ed;
                case 54: goto L_0x06e1;
                case 55: goto L_0x06d6;
                case 56: goto L_0x06cb;
                case 57: goto L_0x06c0;
                case 58: goto L_0x06b5;
                case 59: goto L_0x06aa;
                case 60: goto L_0x069f;
                case 61: goto L_0x0694;
                case 62: goto L_0x0689;
                case 63: goto L_0x067e;
                case 64: goto L_0x0673;
                case 65: goto L_0x0654;
                case 66: goto L_0x0648;
                case 67: goto L_0x063b;
                case 68: goto L_0x062e;
                case 69: goto L_0x0623;
                case 70: goto L_0x0618;
                case 71: goto L_0x050f;
                case 72: goto L_0x060d;
                case 73: goto L_0x0602;
                case 74: goto L_0x05f9;
                case 75: goto L_0x05ee;
                case 76: goto L_0x05e3;
                case 77: goto L_0x05da;
                case 78: goto L_0x05cf;
                case 79: goto L_0x05c4;
                case 80: goto L_0x05b9;
                case 81: goto L_0x05ae;
                case 82: goto L_0x05a3;
                case 83: goto L_0x0598;
                case 84: goto L_0x058d;
                case 85: goto L_0x0583;
                case 86: goto L_0x0555;
                case 87: goto L_0x054e;
                case 88: goto L_0x0509;
                case 89: goto L_0x0509;
                case 90: goto L_0x0509;
                case 91: goto L_0x0545;
                case 92: goto L_0x053c;
                case 93: goto L_0x0533;
                case 94: goto L_0x052a;
                case 95: goto L_0x0522;
                case 96: goto L_0x051d;
                case 97: goto L_0x0514;
                default: goto L_0x0509;
            }
        L_0x0509:
            java.lang.Integer.toHexString(r13)
            r4.get(r13)
        L_0x050f:
            r10 = 1
            r14 = 3
            r15 = 0
            goto L_0x096e
        L_0x0514:
            int r15 = r9.f844o0
            int r13 = r2.getInt(r13, r15)
            r9.f844o0 = r13
            goto L_0x050f
        L_0x051d:
            r15 = 1
            g(r9, r2, r13, r15)
            goto L_0x050f
        L_0x0522:
            r15 = 0
            g(r9, r2, r13, r15)
        L_0x0526:
            r10 = 1
            r14 = 3
            goto L_0x096e
        L_0x052a:
            int r15 = r9.f810S
            int r13 = r2.getDimensionPixelSize(r13, r15)
            r9.f810S = r13
            goto L_0x050f
        L_0x0533:
            int r15 = r9.f804L
            int r13 = r2.getDimensionPixelSize(r13, r15)
            r9.f804L = r13
            goto L_0x050f
        L_0x053c:
            int r15 = r9.f847r
            int r13 = f(r2, r13, r15)
            r9.f847r = r13
            goto L_0x050f
        L_0x0545:
            int r15 = r9.f846q
            int r13 = f(r2, r13, r15)
            r9.f846q = r13
            goto L_0x050f
        L_0x054e:
            java.lang.Integer.toHexString(r13)
            r4.get(r13)
            goto L_0x050f
        L_0x0555:
            android.util.TypedValue r15 = r2.peekValue(r13)
            int r15 = r15.type
            r10 = 1
            if (r15 != r10) goto L_0x0566
            r10 = -1
            int r13 = r2.getResourceId(r13, r10)
            r8.f863i = r13
            goto L_0x050f
        L_0x0566:
            r10 = -1
            r14 = 3
            if (r15 != r14) goto L_0x057d
            java.lang.String r14 = r2.getString(r13)
            r8.f862h = r14
            int r14 = r14.indexOf(r12)
            if (r14 <= 0) goto L_0x050f
            int r13 = r2.getResourceId(r13, r10)
            r8.f863i = r13
            goto L_0x050f
        L_0x057d:
            int r14 = r8.f863i
            r2.getInteger(r13, r14)
            goto L_0x050f
        L_0x0583:
            r10 = -1
            float r14 = r8.f860f
            float r13 = r2.getFloat(r13, r14)
            r8.f860f = r13
            goto L_0x050f
        L_0x058d:
            r10 = -1
            int r14 = r8.f861g
            int r13 = r2.getInteger(r13, r14)
            r8.f861g = r13
            goto L_0x050f
        L_0x0598:
            r10 = -1
            int r14 = r7.f876h
            int r13 = f(r2, r13, r14)
            r7.f876h = r13
            goto L_0x050f
        L_0x05a3:
            r10 = -1
            int r14 = r8.f856b
            int r13 = r2.getInteger(r13, r14)
            r8.f856b = r13
            goto L_0x050f
        L_0x05ae:
            r10 = -1
            boolean r14 = r9.f840m0
            boolean r13 = r2.getBoolean(r13, r14)
            r9.f840m0 = r13
            goto L_0x050f
        L_0x05b9:
            r10 = -1
            boolean r14 = r9.f838l0
            boolean r13 = r2.getBoolean(r13, r14)
            r9.f838l0 = r13
            goto L_0x050f
        L_0x05c4:
            r10 = -1
            float r14 = r8.f858d
            float r13 = r2.getFloat(r13, r14)
            r8.f858d = r13
            goto L_0x050f
        L_0x05cf:
            r10 = -1
            int r14 = r5.f865b
            int r13 = r2.getInt(r13, r14)
            r5.f865b = r13
            goto L_0x050f
        L_0x05da:
            r10 = -1
            java.lang.String r13 = r2.getString(r13)
            r9.f836k0 = r13
            goto L_0x050f
        L_0x05e3:
            r10 = -1
            int r14 = r8.f857c
            int r13 = r2.getInt(r13, r14)
            r8.f857c = r13
            goto L_0x050f
        L_0x05ee:
            r10 = -1
            boolean r14 = r9.f842n0
            boolean r13 = r2.getBoolean(r13, r14)
            r9.f842n0 = r13
            goto L_0x050f
        L_0x05f9:
            r10 = -1
            java.lang.String r13 = r2.getString(r13)
            r9.f834j0 = r13
            goto L_0x050f
        L_0x0602:
            r10 = -1
            int r14 = r9.g0
            int r13 = r2.getDimensionPixelSize(r13, r14)
            r9.g0 = r13
            goto L_0x050f
        L_0x060d:
            r10 = -1
            int r14 = r9.f828f0
            int r13 = r2.getInt(r13, r14)
            r9.f828f0 = r13
            goto L_0x050f
        L_0x0618:
            r10 = -1
            r14 = 1065353216(0x3f800000, float:1.0)
            float r13 = r2.getFloat(r13, r14)
            r9.e0 = r13
            goto L_0x050f
        L_0x0623:
            r10 = -1
            r14 = 1065353216(0x3f800000, float:1.0)
            float r13 = r2.getFloat(r13, r14)
            r9.f825d0 = r13
            goto L_0x050f
        L_0x062e:
            r10 = -1
            r14 = 1065353216(0x3f800000, float:1.0)
            float r15 = r5.f867d
            float r13 = r2.getFloat(r13, r15)
            r5.f867d = r13
            goto L_0x050f
        L_0x063b:
            r10 = -1
            r14 = 1065353216(0x3f800000, float:1.0)
            float r15 = r8.f859e
            float r13 = r2.getFloat(r13, r15)
            r8.f859e = r13
            goto L_0x050f
        L_0x0648:
            r10 = -1
            r14 = 1065353216(0x3f800000, float:1.0)
            r15 = 0
            r2.getInt(r13, r15)
            r8.getClass()
            goto L_0x0526
        L_0x0654:
            r14 = 1065353216(0x3f800000, float:1.0)
            r15 = 0
            android.util.TypedValue r10 = r2.peekValue(r13)
            int r10 = r10.type
            r14 = 3
            if (r10 != r14) goto L_0x0669
            r2.getString(r13)
            r8.getClass()
        L_0x0666:
            r10 = 1
            goto L_0x096e
        L_0x0669:
            int r10 = r2.getInteger(r13, r15)
            r10 = r6[r10]
            r8.getClass()
            goto L_0x0666
        L_0x0673:
            r14 = 3
            r15 = 0
            int r10 = r8.f855a
            int r10 = f(r2, r13, r10)
            r8.f855a = r10
            goto L_0x0666
        L_0x067e:
            r14 = 3
            r15 = 0
            float r10 = r9.f794B
            float r10 = r2.getFloat(r13, r10)
            r9.f794B = r10
            goto L_0x0666
        L_0x0689:
            r14 = 3
            r15 = 0
            int r10 = r9.f793A
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.f793A = r10
            goto L_0x0666
        L_0x0694:
            r14 = 3
            r15 = 0
            int r10 = r9.f854z
            int r10 = f(r2, r13, r10)
            r9.f854z = r10
            goto L_0x0666
        L_0x069f:
            r14 = 3
            r15 = 0
            float r10 = r7.f869a
            float r10 = r2.getFloat(r13, r10)
            r7.f869a = r10
            goto L_0x0666
        L_0x06aa:
            r14 = 3
            r15 = 0
            int r10 = r9.f823c0
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.f823c0 = r10
            goto L_0x0666
        L_0x06b5:
            r14 = 3
            r15 = 0
            int r10 = r9.f821b0
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.f821b0 = r10
            goto L_0x0666
        L_0x06c0:
            r14 = 3
            r15 = 0
            int r10 = r9.f819a0
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.f819a0 = r10
            goto L_0x0666
        L_0x06cb:
            r14 = 3
            r15 = 0
            int r10 = r9.f817Z
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.f817Z = r10
            goto L_0x0666
        L_0x06d6:
            r14 = 3
            r15 = 0
            int r10 = r9.f816Y
            int r10 = r2.getInt(r13, r10)
            r9.f816Y = r10
            goto L_0x0666
        L_0x06e1:
            r14 = 3
            r15 = 0
            int r10 = r9.f815X
            int r10 = r2.getInt(r13, r10)
            r9.f815X = r10
            goto L_0x0666
        L_0x06ed:
            r14 = 3
            r15 = 0
            float r10 = r7.f878k
            float r10 = r2.getDimension(r13, r10)
            r7.f878k = r10
            goto L_0x0666
        L_0x06f9:
            r14 = 3
            r15 = 0
            float r10 = r7.j
            float r10 = r2.getDimension(r13, r10)
            r7.j = r10
            goto L_0x0666
        L_0x0705:
            r14 = 3
            r15 = 0
            float r10 = r7.f877i
            float r10 = r2.getDimension(r13, r10)
            r7.f877i = r10
            goto L_0x0666
        L_0x0711:
            r14 = 3
            r15 = 0
            float r10 = r7.f875g
            float r10 = r2.getDimension(r13, r10)
            r7.f875g = r10
            goto L_0x0666
        L_0x071d:
            r14 = 3
            r15 = 0
            float r10 = r7.f874f
            float r10 = r2.getDimension(r13, r10)
            r7.f874f = r10
            goto L_0x0666
        L_0x0729:
            r14 = 3
            r15 = 0
            float r10 = r7.f873e
            float r10 = r2.getFloat(r13, r10)
            r7.f873e = r10
            goto L_0x0666
        L_0x0735:
            r14 = 3
            r15 = 0
            float r10 = r7.f872d
            float r10 = r2.getFloat(r13, r10)
            r7.f872d = r10
            goto L_0x0666
        L_0x0741:
            r14 = 3
            r15 = 0
            float r10 = r7.f871c
            float r10 = r2.getFloat(r13, r10)
            r7.f871c = r10
            goto L_0x0666
        L_0x074d:
            r14 = 3
            r15 = 0
            float r10 = r7.f870b
            float r10 = r2.getFloat(r13, r10)
            r7.f870b = r10
            goto L_0x0666
        L_0x0759:
            r10 = 1
            r14 = 3
            r15 = 0
            r7.f879l = r10
            float r10 = r7.f880m
            float r10 = r2.getDimension(r13, r10)
            r7.f880m = r10
            goto L_0x0666
        L_0x0768:
            r14 = 3
            r15 = 0
            float r10 = r5.f866c
            float r10 = r2.getFloat(r13, r10)
            r5.f866c = r10
            goto L_0x0666
        L_0x0774:
            r14 = 3
            r15 = 0
            int r10 = r9.f814W
            int r10 = r2.getInt(r13, r10)
            r9.f814W = r10
            goto L_0x0666
        L_0x0780:
            r14 = 3
            r15 = 0
            int r10 = r9.f813V
            int r10 = r2.getInt(r13, r10)
            r9.f813V = r10
            goto L_0x0666
        L_0x078c:
            r14 = 3
            r15 = 0
            float r10 = r9.f811T
            float r10 = r2.getFloat(r13, r10)
            r9.f811T = r10
            goto L_0x0666
        L_0x0798:
            r14 = 3
            r15 = 0
            float r10 = r9.f812U
            float r10 = r2.getFloat(r13, r10)
            r9.f812U = r10
            goto L_0x0666
        L_0x07a4:
            r14 = 3
            r15 = 0
            int r10 = r1.f786a
            int r10 = r2.getResourceId(r13, r10)
            r1.f786a = r10
            goto L_0x0666
        L_0x07b0:
            r14 = 3
            r15 = 0
            float r10 = r9.x
            float r10 = r2.getFloat(r13, r10)
            r9.x = r10
            goto L_0x0666
        L_0x07bc:
            r14 = 3
            r15 = 0
            int r10 = r9.f837l
            int r10 = f(r2, r13, r10)
            r9.f837l = r10
            goto L_0x0666
        L_0x07c8:
            r14 = 3
            r15 = 0
            int r10 = r9.f839m
            int r10 = f(r2, r13, r10)
            r9.f839m = r10
            goto L_0x0666
        L_0x07d4:
            r14 = 3
            r15 = 0
            int r10 = r9.f800H
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.f800H = r10
            goto L_0x0666
        L_0x07e0:
            r14 = 3
            r15 = 0
            int r10 = r9.f849t
            int r10 = f(r2, r13, r10)
            r9.f849t = r10
            goto L_0x0666
        L_0x07ec:
            r14 = 3
            r15 = 0
            int r10 = r9.f848s
            int r10 = f(r2, r13, r10)
            r9.f848s = r10
            goto L_0x0666
        L_0x07f8:
            r14 = 3
            r15 = 0
            int r10 = r9.f803K
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.f803K = r10
            goto L_0x0666
        L_0x0804:
            r14 = 3
            r15 = 0
            int r10 = r9.f835k
            int r10 = f(r2, r13, r10)
            r9.f835k = r10
            goto L_0x0666
        L_0x0810:
            r14 = 3
            r15 = 0
            int r10 = r9.j
            int r10 = f(r2, r13, r10)
            r9.j = r10
            goto L_0x0666
        L_0x081c:
            r14 = 3
            r15 = 0
            int r10 = r9.f799G
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.f799G = r10
            goto L_0x0666
        L_0x0828:
            r14 = 3
            r15 = 0
            int r10 = r9.f797E
            int r10 = r2.getInt(r13, r10)
            r9.f797E = r10
            goto L_0x0666
        L_0x0834:
            r14 = 3
            r15 = 0
            int r10 = r9.f832i
            int r10 = f(r2, r13, r10)
            r9.f832i = r10
            goto L_0x0666
        L_0x0840:
            r14 = 3
            r15 = 0
            int r10 = r9.f830h
            int r10 = f(r2, r13, r10)
            r9.f830h = r10
            goto L_0x0666
        L_0x084c:
            r14 = 3
            r15 = 0
            int r10 = r9.f798F
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.f798F = r10
            goto L_0x0666
        L_0x0858:
            r14 = 3
            r15 = 0
            int r10 = r9.f820b
            int r10 = r2.getLayoutDimension(r13, r10)
            r9.f820b = r10
            goto L_0x0666
        L_0x0864:
            r14 = 3
            r15 = 0
            int r10 = r5.f864a
            int r10 = r2.getInt(r13, r10)
            r5.f864a = r10
            r10 = r3[r10]
            r5.f864a = r10
            goto L_0x0666
        L_0x0874:
            r14 = 3
            r15 = 0
            int r10 = r9.f822c
            int r10 = r2.getLayoutDimension(r13, r10)
            r9.f822c = r10
            goto L_0x0666
        L_0x0880:
            r14 = 3
            r15 = 0
            float r10 = r9.f852w
            float r10 = r2.getFloat(r13, r10)
            r9.f852w = r10
            goto L_0x0666
        L_0x088c:
            r14 = 3
            r15 = 0
            float r10 = r9.f827f
            float r10 = r2.getFloat(r13, r10)
            r9.f827f = r10
            goto L_0x0666
        L_0x0898:
            r14 = 3
            r15 = 0
            int r10 = r9.f826e
            int r10 = r2.getDimensionPixelOffset(r13, r10)
            r9.f826e = r10
            goto L_0x0666
        L_0x08a4:
            r14 = 3
            r15 = 0
            int r10 = r9.f824d
            int r10 = r2.getDimensionPixelOffset(r13, r10)
            r9.f824d = r10
            goto L_0x0666
        L_0x08b0:
            r14 = 3
            r15 = 0
            int r10 = r9.f806N
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.f806N = r10
            goto L_0x0666
        L_0x08bc:
            r14 = 3
            r15 = 0
            int r10 = r9.f809R
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.f809R = r10
            goto L_0x0666
        L_0x08c8:
            r14 = 3
            r15 = 0
            int r10 = r9.f807O
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.f807O = r10
            goto L_0x0666
        L_0x08d4:
            r14 = 3
            r15 = 0
            int r10 = r9.f805M
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.f805M = r10
            goto L_0x0666
        L_0x08e0:
            r14 = 3
            r15 = 0
            int r10 = r9.Q
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.Q = r10
            goto L_0x0666
        L_0x08ec:
            r14 = 3
            r15 = 0
            int r10 = r9.f808P
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.f808P = r10
            goto L_0x0666
        L_0x08f8:
            r14 = 3
            r15 = 0
            int r10 = r9.f850u
            int r10 = f(r2, r13, r10)
            r9.f850u = r10
            goto L_0x0666
        L_0x0904:
            r14 = 3
            r15 = 0
            int r10 = r9.f851v
            int r10 = f(r2, r13, r10)
            r9.f851v = r10
            goto L_0x0666
        L_0x0910:
            r14 = 3
            r15 = 0
            int r10 = r9.f802J
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.f802J = r10
            goto L_0x0666
        L_0x091c:
            r14 = 3
            r15 = 0
            int r10 = r9.f796D
            int r10 = r2.getDimensionPixelOffset(r13, r10)
            r9.f796D = r10
            goto L_0x0666
        L_0x0928:
            r14 = 3
            r15 = 0
            int r10 = r9.f795C
            int r10 = r2.getDimensionPixelOffset(r13, r10)
            r9.f795C = r10
            goto L_0x0666
        L_0x0934:
            r14 = 3
            r15 = 0
            java.lang.String r10 = r2.getString(r13)
            r9.f853y = r10
            goto L_0x0666
        L_0x093e:
            r14 = 3
            r15 = 0
            int r10 = r9.f841n
            int r10 = f(r2, r13, r10)
            r9.f841n = r10
            goto L_0x0666
        L_0x094a:
            r14 = 3
            r15 = 0
            int r10 = r9.f843o
            int r10 = f(r2, r13, r10)
            r9.f843o = r10
            goto L_0x0666
        L_0x0956:
            r14 = 3
            r15 = 0
            int r10 = r9.f801I
            int r10 = r2.getDimensionPixelSize(r13, r10)
            r9.f801I = r10
            goto L_0x0666
        L_0x0962:
            r14 = 3
            r15 = 0
            int r10 = r9.f845p
            int r10 = f(r2, r13, r10)
            r9.f845p = r10
            goto L_0x0666
        L_0x096e:
            int r11 = r11 + r10
            goto L_0x04e4
        L_0x0971:
            java.lang.String r0 = r9.f834j0
            if (r0 == 0) goto L_0x0978
            r0 = 0
            r9.f833i0 = r0
        L_0x0978:
            r2.recycle()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: E.o.d(android.content.Context, android.util.AttributeSet, boolean):E.j");
    }

    public static int f(TypedArray typedArray, int i6, int i9) {
        int resourceId = typedArray.getResourceId(i6, i9);
        if (resourceId == -1) {
            return typedArray.getInt(i6, -1);
        }
        return resourceId;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0023, code lost:
        if (r8 == -1) goto L_0x0027;
     */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0042  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void g(java.lang.Object r7, android.content.res.TypedArray r8, int r9, int r10) {
        /*
            if (r7 != 0) goto L_0x0003
            return
        L_0x0003:
            android.util.TypedValue r0 = r8.peekValue(r9)
            int r0 = r0.type
            r1 = 3
            r2 = 23
            r3 = 21
            r4 = 1
            r5 = 5
            r6 = 0
            if (r0 == r1) goto L_0x006e
            if (r0 == r5) goto L_0x002b
            int r8 = r8.getInt(r9, r6)
            r9 = -4
            r0 = -2
            if (r8 == r9) goto L_0x0029
            r9 = -3
            if (r8 == r9) goto L_0x0025
            if (r8 == r0) goto L_0x0027
            r9 = -1
            if (r8 == r9) goto L_0x0027
        L_0x0025:
            r4 = 0
            goto L_0x0030
        L_0x0027:
            r6 = r8
            goto L_0x0025
        L_0x0029:
            r6 = -2
            goto L_0x0030
        L_0x002b:
            int r8 = r8.getDimensionPixelSize(r9, r6)
            goto L_0x0027
        L_0x0030:
            boolean r8 = r7 instanceof E.e
            if (r8 == 0) goto L_0x0042
            E.e r7 = (E.e) r7
            if (r10 != 0) goto L_0x003d
            r7.width = r6
            r7.f717W = r4
            goto L_0x006d
        L_0x003d:
            r7.height = r6
            r7.f718X = r4
            goto L_0x006d
        L_0x0042:
            boolean r8 = r7 instanceof E.k
            if (r8 == 0) goto L_0x0054
            E.k r7 = (E.k) r7
            if (r10 != 0) goto L_0x004f
            r7.f820b = r6
            r7.f838l0 = r4
            goto L_0x006d
        L_0x004f:
            r7.f822c = r6
            r7.f840m0 = r4
            goto L_0x006d
        L_0x0054:
            boolean r8 = r7 instanceof E.i
            if (r8 == 0) goto L_0x006d
            E.i r7 = (E.i) r7
            if (r10 != 0) goto L_0x0065
            r7.b(r2, r6)
            r8 = 80
            r7.d(r8, r4)
            goto L_0x006d
        L_0x0065:
            r7.b(r3, r6)
            r8 = 81
            r7.d(r8, r4)
        L_0x006d:
            return
        L_0x006e:
            java.lang.String r8 = r8.getString(r9)
            if (r8 != 0) goto L_0x0076
            goto L_0x0176
        L_0x0076:
            r9 = 61
            int r9 = r8.indexOf(r9)
            int r0 = r8.length()
            if (r9 <= 0) goto L_0x0176
            int r0 = r0 - r4
            if (r9 >= r0) goto L_0x0176
            java.lang.String r0 = r8.substring(r6, r9)
            int r9 = r9 + r4
            java.lang.String r8 = r8.substring(r9)
            int r9 = r8.length()
            if (r9 <= 0) goto L_0x0176
            java.lang.String r9 = r0.trim()
            java.lang.String r8 = r8.trim()
            java.lang.String r0 = "ratio"
            boolean r0 = r0.equalsIgnoreCase(r9)
            if (r0 == 0) goto L_0x00cb
            boolean r9 = r7 instanceof E.e
            if (r9 == 0) goto L_0x00b6
            E.e r7 = (E.e) r7
            if (r10 != 0) goto L_0x00af
            r7.width = r6
            goto L_0x00b1
        L_0x00af:
            r7.height = r6
        L_0x00b1:
            h(r7, r8)
            goto L_0x0176
        L_0x00b6:
            boolean r9 = r7 instanceof E.k
            if (r9 == 0) goto L_0x00c0
            E.k r7 = (E.k) r7
            r7.f853y = r8
            goto L_0x0176
        L_0x00c0:
            boolean r9 = r7 instanceof E.i
            if (r9 == 0) goto L_0x0176
            E.i r7 = (E.i) r7
            r7.c(r5, r8)
            goto L_0x0176
        L_0x00cb:
            java.lang.String r0 = "weight"
            boolean r0 = r0.equalsIgnoreCase(r9)
            if (r0 == 0) goto L_0x0119
            float r8 = java.lang.Float.parseFloat(r8)     // Catch:{ NumberFormatException -> 0x0176 }
            boolean r9 = r7 instanceof E.e     // Catch:{ NumberFormatException -> 0x0176 }
            if (r9 == 0) goto L_0x00eb
            E.e r7 = (E.e) r7     // Catch:{ NumberFormatException -> 0x0176 }
            if (r10 != 0) goto L_0x00e5
            r7.width = r6     // Catch:{ NumberFormatException -> 0x0176 }
            r7.f703H = r8     // Catch:{ NumberFormatException -> 0x0176 }
            goto L_0x0176
        L_0x00e5:
            r7.height = r6     // Catch:{ NumberFormatException -> 0x0176 }
            r7.f704I = r8     // Catch:{ NumberFormatException -> 0x0176 }
            goto L_0x0176
        L_0x00eb:
            boolean r9 = r7 instanceof E.k     // Catch:{ NumberFormatException -> 0x0176 }
            if (r9 == 0) goto L_0x00ff
            E.k r7 = (E.k) r7     // Catch:{ NumberFormatException -> 0x0176 }
            if (r10 != 0) goto L_0x00f9
            r7.f820b = r6     // Catch:{ NumberFormatException -> 0x0176 }
            r7.f812U = r8     // Catch:{ NumberFormatException -> 0x0176 }
            goto L_0x0176
        L_0x00f9:
            r7.f822c = r6     // Catch:{ NumberFormatException -> 0x0176 }
            r7.f811T = r8     // Catch:{ NumberFormatException -> 0x0176 }
            goto L_0x0176
        L_0x00ff:
            boolean r9 = r7 instanceof E.i     // Catch:{ NumberFormatException -> 0x0176 }
            if (r9 == 0) goto L_0x0176
            E.i r7 = (E.i) r7     // Catch:{ NumberFormatException -> 0x0176 }
            if (r10 != 0) goto L_0x0110
            r7.b(r2, r6)     // Catch:{ NumberFormatException -> 0x0176 }
            r9 = 39
            r7.a(r9, r8)     // Catch:{ NumberFormatException -> 0x0176 }
            goto L_0x0176
        L_0x0110:
            r7.b(r3, r6)     // Catch:{ NumberFormatException -> 0x0176 }
            r9 = 40
            r7.a(r9, r8)     // Catch:{ NumberFormatException -> 0x0176 }
            goto L_0x0176
        L_0x0119:
            java.lang.String r0 = "parent"
            boolean r9 = r0.equalsIgnoreCase(r9)
            if (r9 == 0) goto L_0x0176
            float r8 = java.lang.Float.parseFloat(r8)     // Catch:{ NumberFormatException -> 0x0176 }
            r9 = 1065353216(0x3f800000, float:1.0)
            float r8 = java.lang.Math.min(r9, r8)     // Catch:{ NumberFormatException -> 0x0176 }
            r9 = 0
            float r8 = java.lang.Math.max(r9, r8)     // Catch:{ NumberFormatException -> 0x0176 }
            boolean r9 = r7 instanceof E.e     // Catch:{ NumberFormatException -> 0x0176 }
            r0 = 2
            if (r9 == 0) goto L_0x0147
            E.e r7 = (E.e) r7     // Catch:{ NumberFormatException -> 0x0176 }
            if (r10 != 0) goto L_0x0140
            r7.width = r6     // Catch:{ NumberFormatException -> 0x0176 }
            r7.f712R = r8     // Catch:{ NumberFormatException -> 0x0176 }
            r7.f707L = r0     // Catch:{ NumberFormatException -> 0x0176 }
            goto L_0x0176
        L_0x0140:
            r7.height = r6     // Catch:{ NumberFormatException -> 0x0176 }
            r7.f713S = r8     // Catch:{ NumberFormatException -> 0x0176 }
            r7.f708M = r0     // Catch:{ NumberFormatException -> 0x0176 }
            goto L_0x0176
        L_0x0147:
            boolean r9 = r7 instanceof E.k     // Catch:{ NumberFormatException -> 0x0176 }
            if (r9 == 0) goto L_0x015d
            E.k r7 = (E.k) r7     // Catch:{ NumberFormatException -> 0x0176 }
            if (r10 != 0) goto L_0x0156
            r7.f820b = r6     // Catch:{ NumberFormatException -> 0x0176 }
            r7.f825d0 = r8     // Catch:{ NumberFormatException -> 0x0176 }
            r7.f815X = r0     // Catch:{ NumberFormatException -> 0x0176 }
            goto L_0x0176
        L_0x0156:
            r7.f822c = r6     // Catch:{ NumberFormatException -> 0x0176 }
            r7.e0 = r8     // Catch:{ NumberFormatException -> 0x0176 }
            r7.f816Y = r0     // Catch:{ NumberFormatException -> 0x0176 }
            goto L_0x0176
        L_0x015d:
            boolean r8 = r7 instanceof E.i     // Catch:{ NumberFormatException -> 0x0176 }
            if (r8 == 0) goto L_0x0176
            E.i r7 = (E.i) r7     // Catch:{ NumberFormatException -> 0x0176 }
            if (r10 != 0) goto L_0x016e
            r7.b(r2, r6)     // Catch:{ NumberFormatException -> 0x0176 }
            r8 = 54
            r7.b(r8, r0)     // Catch:{ NumberFormatException -> 0x0176 }
            goto L_0x0176
        L_0x016e:
            r7.b(r3, r6)     // Catch:{ NumberFormatException -> 0x0176 }
            r8 = 55
            r7.b(r8, r0)     // Catch:{ NumberFormatException -> 0x0176 }
        L_0x0176:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: E.o.g(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    public static void h(e eVar, String str) {
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            char c9 = 65535;
            int i6 = 0;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (substring.equalsIgnoreCase("W")) {
                    c9 = 0;
                } else if (substring.equalsIgnoreCase("H")) {
                    c9 = 1;
                }
                i6 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            if (indexOf2 < 0 || indexOf2 >= length - 1) {
                String substring2 = str.substring(i6);
                if (substring2.length() > 0) {
                    Float.parseFloat(substring2);
                }
            } else {
                String substring3 = str.substring(i6, indexOf2);
                String substring4 = str.substring(indexOf2 + 1);
                if (substring3.length() > 0 && substring4.length() > 0) {
                    try {
                        float parseFloat = Float.parseFloat(substring3);
                        float parseFloat2 = Float.parseFloat(substring4);
                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                            if (c9 == 1) {
                                Math.abs(parseFloat2 / parseFloat);
                            } else {
                                Math.abs(parseFloat / parseFloat2);
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        eVar.f702G = str;
    }

    /* JADX WARNING: type inference failed for: r9v2, types: [android.view.View, E.a, E.c] */
    /* JADX WARNING: type inference failed for: r10v1, types: [B.a, B.i] */
    public final void a(ConstraintLayout constraintLayout) {
        ConstraintLayout constraintLayout2 = constraintLayout;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap = this.f886c;
        HashSet hashSet = new HashSet(hashMap.keySet());
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = constraintLayout2.getChildAt(i6);
            int id2 = childAt.getId();
            if (!hashMap.containsKey(Integer.valueOf(id2))) {
                try {
                    childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                }
            } else if (this.f885b && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else if (id2 != -1 && hashMap.containsKey(Integer.valueOf(id2))) {
                hashSet.remove(Integer.valueOf(id2));
                j jVar = (j) hashMap.get(Integer.valueOf(id2));
                if (jVar != null) {
                    if (childAt instanceof a) {
                        k kVar = jVar.f789d;
                        kVar.f831h0 = 1;
                        a aVar = (a) childAt;
                        aVar.setId(id2);
                        aVar.setType(kVar.f828f0);
                        aVar.setMargin(kVar.g0);
                        aVar.setAllowsGoneWidget(kVar.f842n0);
                        int[] iArr = kVar.f833i0;
                        if (iArr != null) {
                            aVar.setReferencedIds(iArr);
                        } else {
                            String str = kVar.f834j0;
                            if (str != null) {
                                int[] c9 = c(aVar, str);
                                kVar.f833i0 = c9;
                                aVar.setReferencedIds(c9);
                            }
                        }
                    }
                    e eVar = (e) childAt.getLayoutParams();
                    eVar.a();
                    jVar.a(eVar);
                    HashMap hashMap2 = jVar.f791f;
                    Class<?> cls = childAt.getClass();
                    for (String str2 : hashMap2.keySet()) {
                        b bVar = (b) hashMap2.get(str2);
                        if (!bVar.f681a) {
                            str2 = c.j("set", str2);
                        }
                        try {
                            switch (e.d(bVar.f682b)) {
                                case 0:
                                    cls.getMethod(str2, new Class[]{Integer.TYPE}).invoke(childAt, new Object[]{Integer.valueOf(bVar.f683c)});
                                    break;
                                case 1:
                                    cls.getMethod(str2, new Class[]{Float.TYPE}).invoke(childAt, new Object[]{Float.valueOf(bVar.f684d)});
                                    break;
                                case 2:
                                    cls.getMethod(str2, new Class[]{Integer.TYPE}).invoke(childAt, new Object[]{Integer.valueOf(bVar.f687g)});
                                    break;
                                case 3:
                                    Method method = cls.getMethod(str2, new Class[]{Drawable.class});
                                    ColorDrawable colorDrawable = new ColorDrawable();
                                    colorDrawable.setColor(bVar.f687g);
                                    method.invoke(childAt, new Object[]{colorDrawable});
                                    break;
                                case 4:
                                    cls.getMethod(str2, new Class[]{CharSequence.class}).invoke(childAt, new Object[]{bVar.f685e});
                                    break;
                                case 5:
                                    cls.getMethod(str2, new Class[]{Boolean.TYPE}).invoke(childAt, new Object[]{Boolean.valueOf(bVar.f686f)});
                                    break;
                                case 6:
                                    cls.getMethod(str2, new Class[]{Float.TYPE}).invoke(childAt, new Object[]{Float.valueOf(bVar.f684d)});
                                    break;
                                case 7:
                                    cls.getMethod(str2, new Class[]{Integer.TYPE}).invoke(childAt, new Object[]{Integer.valueOf(bVar.f683c)});
                                    break;
                            }
                        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
                        }
                    }
                    childAt.setLayoutParams(eVar);
                    m mVar = jVar.f787b;
                    if (mVar.f865b == 0) {
                        childAt.setVisibility(mVar.f864a);
                    }
                    childAt.setAlpha(mVar.f866c);
                    n nVar = jVar.f790e;
                    childAt.setRotation(nVar.f869a);
                    childAt.setRotationX(nVar.f870b);
                    childAt.setRotationY(nVar.f871c);
                    childAt.setScaleX(nVar.f872d);
                    childAt.setScaleY(nVar.f873e);
                    if (nVar.f876h != -1) {
                        View findViewById = ((View) childAt.getParent()).findViewById(nVar.f876h);
                        if (findViewById != null) {
                            float bottom = ((float) (findViewById.getBottom() + findViewById.getTop())) / 2.0f;
                            float right = ((float) (findViewById.getRight() + findViewById.getLeft())) / 2.0f;
                            if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                childAt.setPivotX(right - ((float) childAt.getLeft()));
                                childAt.setPivotY(bottom - ((float) childAt.getTop()));
                            }
                        }
                    } else {
                        if (!Float.isNaN(nVar.f874f)) {
                            childAt.setPivotX(nVar.f874f);
                        }
                        if (!Float.isNaN(nVar.f875g)) {
                            childAt.setPivotY(nVar.f875g);
                        }
                    }
                    childAt.setTranslationX(nVar.f877i);
                    childAt.setTranslationY(nVar.j);
                    childAt.setTranslationZ(nVar.f878k);
                    if (nVar.f879l) {
                        childAt.setElevation(nVar.f880m);
                    }
                }
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            j jVar2 = (j) hashMap.get(num);
            if (jVar2 != null) {
                k kVar2 = jVar2.f789d;
                if (kVar2.f831h0 == 1) {
                    Context context = constraintLayout.getContext();
                    ? view = new View(context);
                    view.f688a = new int[32];
                    view.f694g = new HashMap();
                    view.f690c = context;
                    ? iVar = new i();
                    iVar.f162s0 = 0;
                    iVar.f163t0 = true;
                    iVar.f164u0 = 0;
                    iVar.v0 = false;
                    view.j = iVar;
                    view.f691d = iVar;
                    view.i();
                    view.setVisibility(8);
                    view.setId(num.intValue());
                    int[] iArr2 = kVar2.f833i0;
                    if (iArr2 != null) {
                        view.setReferencedIds(iArr2);
                    } else {
                        String str3 = kVar2.f834j0;
                        if (str3 != null) {
                            int[] c10 = c(view, str3);
                            kVar2.f833i0 = c10;
                            view.setReferencedIds(c10);
                        }
                    }
                    view.setType(kVar2.f828f0);
                    view.setMargin(kVar2.g0);
                    e g5 = ConstraintLayout.g();
                    view.i();
                    jVar2.a(g5);
                    constraintLayout2.addView(view, g5);
                }
                if (kVar2.f818a) {
                    q qVar = new q(constraintLayout.getContext());
                    qVar.setId(num.intValue());
                    e g9 = ConstraintLayout.g();
                    jVar2.a(g9);
                    constraintLayout2.addView(qVar, g9);
                }
            }
        }
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt2 = constraintLayout2.getChildAt(i9);
            if (childAt2 instanceof c) {
                ((c) childAt2).e(constraintLayout2);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        int i6;
        int i9;
        o oVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap = oVar.f886c;
        hashMap.clear();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = constraintLayout.getChildAt(i10);
            e eVar = (e) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (!oVar.f885b || id2 != -1) {
                if (!hashMap.containsKey(Integer.valueOf(id2))) {
                    hashMap.put(Integer.valueOf(id2), new j());
                }
                j jVar = (j) hashMap.get(Integer.valueOf(id2));
                if (jVar == null) {
                    i6 = childCount;
                } else {
                    HashMap hashMap2 = oVar.f884a;
                    HashMap hashMap3 = new HashMap();
                    Class<?> cls = childAt.getClass();
                    for (String str : hashMap2.keySet()) {
                        b bVar = (b) hashMap2.get(str);
                        try {
                            if (str.equals("BackgroundColor")) {
                                try {
                                    hashMap3.put(str, new b(bVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                                }
                                i9 = childCount;
                            } else {
                                i9 = childCount;
                                try {
                                    hashMap3.put(str, new b(bVar, cls.getMethod("getMap" + str, new Class[0]).invoke(childAt, new Object[0])));
                                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
                                }
                            }
                        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused3) {
                            i9 = childCount;
                        }
                        childCount = i9;
                    }
                    i6 = childCount;
                    jVar.f791f = hashMap3;
                    jVar.f786a = id2;
                    int i11 = eVar.f729e;
                    k kVar = jVar.f789d;
                    kVar.f830h = i11;
                    kVar.f832i = eVar.f730f;
                    kVar.j = eVar.f732g;
                    kVar.f835k = eVar.f733h;
                    kVar.f837l = eVar.f735i;
                    kVar.f839m = eVar.j;
                    kVar.f841n = eVar.f738k;
                    kVar.f843o = eVar.f740l;
                    kVar.f845p = eVar.f742m;
                    kVar.f846q = eVar.f744n;
                    kVar.f847r = eVar.f746o;
                    kVar.f848s = eVar.f752s;
                    kVar.f849t = eVar.f753t;
                    kVar.f850u = eVar.f754u;
                    kVar.f851v = eVar.f755v;
                    kVar.f852w = eVar.f700E;
                    kVar.x = eVar.f701F;
                    kVar.f853y = eVar.f702G;
                    kVar.f854z = eVar.f748p;
                    kVar.f793A = eVar.f750q;
                    kVar.f794B = eVar.f751r;
                    kVar.f795C = eVar.f714T;
                    kVar.f796D = eVar.f715U;
                    kVar.f797E = eVar.f716V;
                    kVar.f827f = eVar.f725c;
                    kVar.f824d = eVar.f721a;
                    kVar.f826e = eVar.f723b;
                    kVar.f820b = eVar.width;
                    kVar.f822c = eVar.height;
                    kVar.f798F = eVar.leftMargin;
                    kVar.f799G = eVar.rightMargin;
                    kVar.f800H = eVar.topMargin;
                    kVar.f801I = eVar.bottomMargin;
                    kVar.f804L = eVar.f699D;
                    kVar.f811T = eVar.f704I;
                    kVar.f812U = eVar.f703H;
                    kVar.f814W = eVar.f706K;
                    kVar.f813V = eVar.f705J;
                    kVar.f838l0 = eVar.f717W;
                    kVar.f840m0 = eVar.f718X;
                    kVar.f815X = eVar.f707L;
                    kVar.f816Y = eVar.f708M;
                    kVar.f817Z = eVar.f711P;
                    kVar.f819a0 = eVar.Q;
                    kVar.f821b0 = eVar.f709N;
                    kVar.f823c0 = eVar.f710O;
                    kVar.f825d0 = eVar.f712R;
                    kVar.e0 = eVar.f713S;
                    kVar.f836k0 = eVar.f719Y;
                    kVar.f806N = eVar.x;
                    kVar.f808P = eVar.f758z;
                    kVar.f805M = eVar.f756w;
                    kVar.f807O = eVar.f757y;
                    kVar.f809R = eVar.f696A;
                    kVar.Q = eVar.f697B;
                    kVar.f810S = eVar.f698C;
                    kVar.f844o0 = eVar.f720Z;
                    kVar.f802J = eVar.getMarginEnd();
                    kVar.f803K = eVar.getMarginStart();
                    int visibility = childAt.getVisibility();
                    m mVar = jVar.f787b;
                    mVar.f864a = visibility;
                    mVar.f866c = childAt.getAlpha();
                    float rotation = childAt.getRotation();
                    n nVar = jVar.f790e;
                    nVar.f869a = rotation;
                    nVar.f870b = childAt.getRotationX();
                    nVar.f871c = childAt.getRotationY();
                    nVar.f872d = childAt.getScaleX();
                    nVar.f873e = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (!(((double) pivotX) == 0.0d && ((double) pivotY) == 0.0d)) {
                        nVar.f874f = pivotX;
                        nVar.f875g = pivotY;
                    }
                    nVar.f877i = childAt.getTranslationX();
                    nVar.j = childAt.getTranslationY();
                    nVar.f878k = childAt.getTranslationZ();
                    if (nVar.f879l) {
                        nVar.f880m = childAt.getElevation();
                    }
                    if (childAt instanceof a) {
                        a aVar = (a) childAt;
                        kVar.f842n0 = aVar.getAllowsGoneWidget();
                        kVar.f833i0 = aVar.getReferencedIds();
                        kVar.f828f0 = aVar.getType();
                        kVar.g0 = aVar.getMargin();
                    }
                }
                i10++;
                oVar = this;
                childCount = i6;
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    public final void e(Context context, int i6) {
        XmlResourceParser xml = context.getResources().getXml(i6);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    j d9 = d(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        d9.f789d.f818a = true;
                    }
                    this.f886c.put(Integer.valueOf(d9.f786a), d9);
                }
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }
}
