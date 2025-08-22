package h4;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.SensorManager;
import android.os.Environment;
import android.os.StatFs;
import android.support.v4.media.session.h;
import com.google.android.material.datepicker.C0648c;
import g6.C1000p;
import io.sentry.C1219j1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import k4.C1330c0;
import k4.T;
import k4.U;
import k4.V;
import q4.C1613b;

public final class s {

    /* renamed from: f  reason: collision with root package name */
    public static final HashMap f17004f;

    /* renamed from: g  reason: collision with root package name */
    public static final String f17005g = "Crashlytics Android SDK/19.4.4";

    /* renamed from: a  reason: collision with root package name */
    public final Context f17006a;

    /* renamed from: b  reason: collision with root package name */
    public final y f17007b;

    /* renamed from: c  reason: collision with root package name */
    public final C0648c f17008c;

    /* renamed from: d  reason: collision with root package name */
    public final C1219j1 f17009d;

    /* renamed from: e  reason: collision with root package name */
    public final C1000p f17010e;

    static {
        HashMap hashMap = new HashMap();
        f17004f = hashMap;
        h.t(5, hashMap, "armeabi", 6, "armeabi-v7a");
        h.t(9, hashMap, "arm64-v8a", 0, "x86");
        hashMap.put("x86_64", 1);
        Locale locale = Locale.US;
    }

    public s(Context context, y yVar, C0648c cVar, C1219j1 j1Var, C1000p pVar) {
        this.f17006a = context;
        this.f17007b = yVar;
        this.f17008c = cVar;
        this.f17009d = j1Var;
        this.f17010e = pVar;
    }

    public static U c(C1613b bVar, int i6) {
        int i9;
        String str = (String) bVar.f22362b;
        int i10 = 0;
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) bVar.f22363c;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        C1613b bVar2 = (C1613b) bVar.f22364d;
        if (i6 >= 8) {
            for (C1613b bVar3 = bVar2; bVar3 != null; bVar3 = (C1613b) bVar3.f22364d) {
                i10++;
            }
            i9 = i10;
        } else {
            i9 = 0;
        }
        List d9 = d(stackTraceElementArr, 4);
        if (d9 != null) {
            byte b9 = (byte) (0 | 1);
            U u9 = null;
            if (bVar2 != null && i9 == 0) {
                u9 = c(bVar2, i6 + 1);
            }
            if (b9 == 1) {
                return new U(str, (String) bVar.f22361a, d9, u9, i9);
            }
            StringBuilder sb = new StringBuilder();
            if ((b9 & 1) == 0) {
                sb.append(" overflowCount");
            }
            throw new IllegalStateException(h.q(sb, "Missing required properties:"));
        }
        throw new NullPointerException("Null frames");
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [k4.X, java.lang.Object] */
    public static List d(StackTraceElement[] stackTraceElementArr, int i6) {
        long j;
        ArrayList arrayList = new ArrayList();
        int length = stackTraceElementArr.length;
        int i9 = 0;
        while (i9 < length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i9];
            ? obj = new Object();
            obj.f20020e = i6;
            obj.f20021f = (byte) (obj.f20021f | 4);
            long j5 = 0;
            if (stackTraceElement.isNativeMethod()) {
                j = Math.max((long) stackTraceElement.getLineNumber(), 0);
            } else {
                j = 0;
            }
            String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
            String fileName = stackTraceElement.getFileName();
            if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
                j5 = (long) stackTraceElement.getLineNumber();
            }
            obj.f20016a = j;
            byte b9 = (byte) (obj.f20021f | 1);
            obj.f20021f = b9;
            if (str != null) {
                obj.f20017b = str;
                obj.f20018c = fileName;
                obj.f20019d = j5;
                obj.f20021f = (byte) (b9 | 2);
                arrayList.add(obj.a());
                i9++;
            } else {
                throw new NullPointerException("Null symbol");
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static V e() {
        byte b9 = (byte) 1;
        if (b9 == 1) {
            return new V(0, "0", "0");
        }
        StringBuilder sb = new StringBuilder();
        if (b9 == 0) {
            sb.append(" address");
        }
        throw new IllegalStateException(h.q(sb, "Missing required properties:"));
    }

    public final List a() {
        byte b9 = (byte) (((byte) (0 | 1)) | 2);
        C0648c cVar = this.f17008c;
        String str = (String) cVar.f13947e;
        if (str == null) {
            throw new NullPointerException("Null name");
        } else if (b9 == 3) {
            return Collections.singletonList(new T(0, 0, str, (String) cVar.f13944b));
        } else {
            StringBuilder sb = new StringBuilder();
            if ((b9 & 1) == 0) {
                sb.append(" baseAddress");
            }
            if ((b9 & 2) == 0) {
                sb.append(" size");
            }
            throw new IllegalStateException(h.q(sb, "Missing required properties:"));
        }
    }

    /* JADX WARNING: type inference failed for: r1v9, types: [java.lang.Object, k4.b0] */
    public final C1330c0 b(int i6) {
        boolean z9;
        Float f9;
        int i9;
        Context context = this.f17006a;
        Double d9 = null;
        boolean z10 = false;
        try {
            Intent registerReceiver = context.registerReceiver((BroadcastReceiver) null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (registerReceiver != null) {
                int intExtra = registerReceiver.getIntExtra("status", -1);
                if (intExtra != -1 && (intExtra == 2 || intExtra == 5)) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                try {
                    int intExtra2 = registerReceiver.getIntExtra("level", -1);
                    int intExtra3 = registerReceiver.getIntExtra("scale", -1);
                    if (intExtra2 != -1) {
                        if (intExtra3 != -1) {
                            f9 = Float.valueOf(((float) intExtra2) / ((float) intExtra3));
                        }
                    }
                } catch (IllegalStateException unused) {
                }
                f9 = null;
            } else {
                f9 = null;
                z9 = false;
            }
        } catch (IllegalStateException unused2) {
            z9 = false;
        }
        if (f9 != null) {
            d9 = Double.valueOf(f9.doubleValue());
        }
        if (!z9 || f9 == null) {
            i9 = 1;
        } else if (((double) f9.floatValue()) < 0.99d) {
            i9 = 2;
        } else {
            i9 = 3;
        }
        if (!g.f() && ((SensorManager) context.getSystemService("sensor")).getDefaultSensor(8) != null) {
            z10 = true;
        }
        long a3 = g.a(context);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
        long j = a3 - memoryInfo.availMem;
        if (j <= 0) {
            j = 0;
        }
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockSize = (long) statFs.getBlockSize();
        ? obj = new Object();
        obj.f20049a = d9;
        obj.f20050b = i9;
        obj.f20051c = z10;
        obj.f20052d = i6;
        obj.f20053e = j;
        obj.f20054f = (((long) statFs.getBlockCount()) * blockSize) - (blockSize * ((long) statFs.getAvailableBlocks()));
        obj.f20055g = (byte) (((byte) (((byte) (((byte) (((byte) (1 | obj.f20055g)) | 2)) | 4)) | 8)) | 16);
        return obj.a();
    }
}
