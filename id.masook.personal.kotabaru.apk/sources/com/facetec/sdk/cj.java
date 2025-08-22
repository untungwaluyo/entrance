package com.facetec.sdk;

import android.os.Parcel;
import java.util.HashMap;
import java.util.Timer;

final class cj {

    /* renamed from: b  reason: collision with root package name */
    private static Timer f10551b = null;

    /* renamed from: d  reason: collision with root package name */
    private static final HashMap<Integer, Object> f10552d = new HashMap<>();

    public static <T> T c(Parcel parcel) {
        int readInt = parcel.readInt();
        if (readInt != 0) {
            return e(readInt);
        }
        return null;
    }

    private static synchronized int d(Object obj) {
        int hashCode;
        synchronized (cj.class) {
            try {
                hashCode = obj.hashCode();
                if (f10551b == null) {
                    f10551b = new Timer();
                }
                f10551b.schedule(new dk(new Z0(hashCode)), 300000);
                f10552d.put(Integer.valueOf(hashCode), obj);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return hashCode;
    }

    /* access modifiers changed from: private */
    public static synchronized Object e(int i6) {
        Object remove;
        synchronized (cj.class) {
            HashMap<Integer, Object> hashMap = f10552d;
            remove = hashMap.remove(Integer.valueOf(i6));
            if (f10551b != null && hashMap.isEmpty()) {
                f10551b.cancel();
                f10551b = null;
            }
        }
        return remove;
    }

    public static <T> void a(T t2, Parcel parcel) {
        if (t2 != null) {
            parcel.writeInt(d(t2));
        } else {
            parcel.writeInt(0);
        }
    }
}
