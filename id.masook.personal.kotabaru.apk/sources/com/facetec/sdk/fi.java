package com.facetec.sdk;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import java.lang.reflect.Method;

public final class fi {
    private static final byte[] $$a = null;
    private static final int $$b = 0;

    /* renamed from: a  reason: collision with root package name */
    private static final int f11334a;

    /* renamed from: c  reason: collision with root package name */
    private static long f11335c;

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String $$c(short r6, byte r7, int r8) {
        /*
            int r8 = r8 * 4
            int r0 = 1 - r8
            int r7 = r7 * 3
            int r7 = 118 - r7
            byte[] r1 = $$a
            int r6 = r6 + 4
            byte[] r0 = new byte[r0]
            r2 = 0
            int r8 = 0 - r8
            if (r1 != 0) goto L_0x0018
            r3 = r1
            r4 = 0
            r1 = r7
            r7 = r6
            goto L_0x002f
        L_0x0018:
            r3 = 0
        L_0x0019:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L_0x0026
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L_0x0026:
            int r6 = r6 + 1
            byte r3 = r1[r6]
            r5 = r7
            r7 = r6
            r6 = r3
            r3 = r1
            r1 = r5
        L_0x002f:
            int r6 = r6 + r1
            r1 = r3
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L_0x0019
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fi.$$c(short, byte, int):java.lang.String");
    }

    static {
        init$0();
        b();
        try {
            Object[] objArr = new Object[1];
            e("??鮸鼮絚任ޱଽﻘ酑啚珿券꜃Պ暮?팱륚", Color.blue(0) + 1, objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            e("䪮䫉苎殐ᤒ?Ềﾐꇦ拔櫗㙁厕", (SystemClock.uptimeMillis() > 0 ? 1 : (SystemClock.uptimeMillis() == 0 ? 0 : -1)), objArr2);
            String str = (String) cls.getMethod((String) objArr2[0], new Class[]{String.class}).invoke((Object) null, new Object[]{"java.version"});
            int a3 = a(str);
            if (a3 == -1) {
                a3 = d(str);
            }
            if (a3 == -1) {
                a3 = 6;
            }
            f11334a = a3;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private static int a(String str) {
        try {
            String[] split = str.split("[._]");
            int parseInt = Integer.parseInt(split[0]);
            if (parseInt != 1 || split.length <= 1) {
                return parseInt;
            }
            return Integer.parseInt(split[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public static void b() {
        f11335c = -5302867059666476706L;
    }

    public static boolean c() {
        if (f11334a >= 9) {
            return true;
        }
        return false;
    }

    private static int d(String str) {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i6 = 0; i6 < str.length(); i6++) {
                char charAt = str.charAt(i6);
                if (!Character.isDigit(charAt)) {
                    break;
                }
                sb.append(charAt);
            }
            return Integer.parseInt(sb.toString());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    private static void e(String str, int i6, Object[] objArr) {
        Object obj;
        if (str != null) {
            obj = str.toCharArray();
        } else {
            obj = str;
        }
        hg hgVar = new hg();
        char[] b9 = hg.b(f11335c ^ -2999983094288759713L, (char[]) obj, i6);
        hgVar.f11805e = 4;
        while (true) {
            int i9 = hgVar.f11805e;
            if (i9 < b9.length) {
                int i10 = i9 - 4;
                hgVar.f11804d = i10;
                long j = (long) (b9[i9] ^ b9[i9 % 4]);
                long j5 = (long) i10;
                try {
                    Object[] objArr2 = new Object[3];
                    objArr2[2] = Long.valueOf(f11335c);
                    objArr2[1] = Long.valueOf(j5);
                    objArr2[0] = Long.valueOf(j);
                    Object c9 = jf.c(-797244403);
                    if (c9 == null) {
                        int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 25;
                        char blue = (char) Color.blue(0);
                        int combineMeasuredStates = 364 - View.combineMeasuredStates(0, 0);
                        byte b10 = (byte) -1;
                        byte b11 = (byte) (b10 + 1);
                        String $$c = $$c(b10, b11, (byte) b11);
                        Class cls = Long.TYPE;
                        c9 = jf.c(modifierMetaStateMask, blue, combineMeasuredStates, 14696483, false, $$c, new Class[]{cls, cls, cls});
                    }
                    b9[i9] = ((Character) ((Method) c9).invoke((Object) null, objArr2)).charValue();
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = hgVar;
                    objArr3[0] = hgVar;
                    Object c10 = jf.c(789480839);
                    if (c10 == null) {
                        Class<Object> cls2 = Object.class;
                        c10 = jf.c(TextUtils.getOffsetBefore("", 0) + 22, (char) (61295 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), TextUtils.lastIndexOf("", '0', 0) + 192, -6962775, false, "y", new Class[]{cls2, cls2});
                    }
                    ((Method) c10).invoke((Object) null, objArr3);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th;
                }
            } else {
                objArr[0] = new String(b9, 4, b9.length - 4);
                return;
            }
        }
    }

    public static void init$0() {
        $$a = new byte[]{69, Framer.STDIN_FRAME_PREFIX, 121, 48};
        $$b = 105;
    }
}
