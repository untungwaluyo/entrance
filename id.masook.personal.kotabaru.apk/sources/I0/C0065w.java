package I0;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.room.MultiInstanceInvalidationService;
import kotlin.jvm.internal.k;

/* renamed from: I0.w  reason: case insensitive filesystem */
public final class C0065w extends Binder implements C0049f {

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ int f2413h = 0;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f2414g;

    public C0065w(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f2414g = multiInstanceInvalidationService;
        attachInterface(this, C0049f.f2295b);
    }

    public final void I(int i6, String[] strArr) {
        k.f(strArr, "tables");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f2414g;
        synchronized (multiInstanceInvalidationService.f7812c) {
            try {
                String str = (String) multiInstanceInvalidationService.f7811b.get(Integer.valueOf(i6));
                if (str != null) {
                    int beginBroadcast = multiInstanceInvalidationService.f7812c.beginBroadcast();
                    for (int i9 = 0; i9 < beginBroadcast; i9++) {
                        Object broadcastCookie = multiInstanceInvalidationService.f7812c.getBroadcastCookie(i9);
                        k.d(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                        Integer num = (Integer) broadcastCookie;
                        int intValue = num.intValue();
                        String str2 = (String) multiInstanceInvalidationService.f7811b.get(num);
                        if (i6 != intValue && str.equals(str2)) {
                            try {
                                ((C0047d) multiInstanceInvalidationService.f7812c.getBroadcastItem(i9)).s(strArr);
                            } catch (RemoteException unused) {
                            }
                        }
                    }
                    multiInstanceInvalidationService.f7812c.finishBroadcast();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [java.lang.Object, I0.c] */
    /* JADX WARNING: type inference failed for: r0v8, types: [java.lang.Object, I0.c] */
    public final boolean onTransact(int i6, Parcel parcel, Parcel parcel2, int i9) {
        String str = C0049f.f2295b;
        if (i6 >= 1 && i6 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i6 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        C0047d dVar = null;
        if (i6 == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder != null) {
                Object queryLocalInterface = readStrongBinder.queryLocalInterface(C0047d.f2286a);
                if (queryLocalInterface == null || !(queryLocalInterface instanceof C0047d)) {
                    ? obj = new Object();
                    obj.f2281g = readStrongBinder;
                    dVar = obj;
                } else {
                    dVar = (C0047d) queryLocalInterface;
                }
            }
            int t2 = t(dVar, parcel.readString());
            parcel2.writeNoException();
            parcel2.writeInt(t2);
        } else if (i6 == 2) {
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            if (readStrongBinder2 != null) {
                Object queryLocalInterface2 = readStrongBinder2.queryLocalInterface(C0047d.f2286a);
                if (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof C0047d)) {
                    ? obj2 = new Object();
                    obj2.f2281g = readStrongBinder2;
                    dVar = obj2;
                } else {
                    dVar = (C0047d) queryLocalInterface2;
                }
            }
            r(dVar, parcel.readInt());
            parcel2.writeNoException();
        } else if (i6 != 3) {
            return super.onTransact(i6, parcel, parcel2, i9);
        } else {
            I(parcel.readInt(), parcel.createStringArray());
        }
        return true;
    }

    public final void r(C0047d dVar, int i6) {
        k.f(dVar, "callback");
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f2414g;
        synchronized (multiInstanceInvalidationService.f7812c) {
            multiInstanceInvalidationService.f7812c.unregister(dVar);
            String str = (String) multiInstanceInvalidationService.f7811b.remove(Integer.valueOf(i6));
        }
    }

    public final int t(C0047d dVar, String str) {
        k.f(dVar, "callback");
        int i6 = 0;
        if (str == null) {
            return 0;
        }
        MultiInstanceInvalidationService multiInstanceInvalidationService = this.f2414g;
        synchronized (multiInstanceInvalidationService.f7812c) {
            try {
                int i9 = multiInstanceInvalidationService.f7810a + 1;
                multiInstanceInvalidationService.f7810a = i9;
                if (multiInstanceInvalidationService.f7812c.register(dVar, Integer.valueOf(i9))) {
                    multiInstanceInvalidationService.f7811b.put(Integer.valueOf(i9), str);
                    i6 = i9;
                } else {
                    multiInstanceInvalidationService.f7810a--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return i6;
    }

    public final IBinder asBinder() {
        return this;
    }
}
