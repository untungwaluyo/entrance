package I2;

import A3.m;
import F2.d;
import J2.a;
import android.accounts.Account;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.common.api.Scope;

/* renamed from: I2.i  reason: case insensitive filesystem */
public final class C0077i extends a {
    public static final Parcelable.Creator<C0077i> CREATOR = new m(20);

    /* renamed from: o  reason: collision with root package name */
    public static final Scope[] f2511o = new Scope[0];

    /* renamed from: p  reason: collision with root package name */
    public static final d[] f2512p = new d[0];

    /* renamed from: a  reason: collision with root package name */
    public final int f2513a;

    /* renamed from: b  reason: collision with root package name */
    public final int f2514b;

    /* renamed from: c  reason: collision with root package name */
    public final int f2515c;

    /* renamed from: d  reason: collision with root package name */
    public String f2516d;

    /* renamed from: e  reason: collision with root package name */
    public IBinder f2517e;

    /* renamed from: f  reason: collision with root package name */
    public Scope[] f2518f;

    /* renamed from: g  reason: collision with root package name */
    public Bundle f2519g;

    /* renamed from: h  reason: collision with root package name */
    public Account f2520h;

    /* renamed from: i  reason: collision with root package name */
    public d[] f2521i;
    public d[] j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f2522k;

    /* renamed from: l  reason: collision with root package name */
    public final int f2523l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f2524m;

    /* renamed from: n  reason: collision with root package name */
    public final String f2525n;

    public C0077i(int i6, int i9, int i10, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, d[] dVarArr, d[] dVarArr2, boolean z9, int i11, boolean z10, String str2) {
        Scope[] scopeArr2;
        Bundle bundle2;
        d[] dVarArr3;
        Account account2;
        Object obj;
        int i12 = i6;
        String str3 = str;
        IBinder iBinder2 = iBinder;
        if (scopeArr == null) {
            scopeArr2 = f2511o;
        } else {
            scopeArr2 = scopeArr;
        }
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = bundle;
        }
        d[] dVarArr4 = f2512p;
        if (dVarArr == null) {
            dVarArr3 = dVarArr4;
        } else {
            dVarArr3 = dVarArr;
        }
        dVarArr4 = dVarArr2 != null ? dVarArr2 : dVarArr4;
        this.f2513a = i12;
        this.f2514b = i9;
        this.f2515c = i10;
        if ("com.google.android.gms".equals(str3)) {
            this.f2516d = "com.google.android.gms";
        } else {
            this.f2516d = str3;
        }
        if (i12 < 2) {
            account2 = null;
            if (iBinder2 != null) {
                int i13 = C0069a.f2474h;
                IInterface queryLocalInterface = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                if (queryLocalInterface instanceof C0079k) {
                    obj = (C0079k) queryLocalInterface;
                } else {
                    obj = new S2.a(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 1);
                }
                if (obj != null) {
                    long clearCallingIdentity = Binder.clearCallingIdentity();
                    try {
                        Q q5 = (Q) obj;
                        Parcel d9 = q5.d(q5.g(), 2);
                        Account account3 = (Account) U2.a.a(d9, Account.CREATOR);
                        d9.recycle();
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        account2 = account3;
                    } catch (RemoteException unused) {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                    } catch (Throwable th) {
                        Binder.restoreCallingIdentity(clearCallingIdentity);
                        throw th;
                    }
                }
            }
        } else {
            this.f2517e = iBinder2;
            account2 = account;
        }
        this.f2520h = account2;
        this.f2518f = scopeArr2;
        this.f2519g = bundle2;
        this.f2521i = dVarArr3;
        this.j = dVarArr4;
        this.f2522k = z9;
        this.f2523l = i11;
        this.f2524m = z10;
        this.f2525n = str2;
    }

    public final void writeToParcel(Parcel parcel, int i6) {
        m.a(this, parcel, i6);
    }
}
