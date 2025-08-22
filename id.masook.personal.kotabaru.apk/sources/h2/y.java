package H2;

import D2.a;
import G2.g;
import G2.h;
import I2.C0075g;
import I2.D;
import I2.v;
import I2.w;
import K2.b;
import S2.e;
import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import c3.C0447b;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import d3.C0841a;
import d3.C0843c;
import d3.C0844d;
import d3.f;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

public final class y extends C0843c implements g, h {

    /* renamed from: o  reason: collision with root package name */
    public static final b f1970o = C0447b.f9068a;

    /* renamed from: h  reason: collision with root package name */
    public final Context f1971h;

    /* renamed from: i  reason: collision with root package name */
    public final e f1972i;
    public final b j = f1970o;

    /* renamed from: k  reason: collision with root package name */
    public final Set f1973k;

    /* renamed from: l  reason: collision with root package name */
    public final C0075g f1974l;

    /* renamed from: m  reason: collision with root package name */
    public C0841a f1975m;

    /* renamed from: n  reason: collision with root package name */
    public q f1976n;

    public y(Context context, e eVar, C0075g gVar) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", 1);
        this.f1971h = context;
        this.f1972i = eVar;
        this.f1974l = gVar;
        this.f1973k = (Set) gVar.f2499a;
    }

    public final void d(int i6) {
        q qVar = this.f1976n;
        o oVar = (o) ((e) qVar.f1953f).j.get((C0029b) qVar.f1950c);
        if (oVar == null) {
            return;
        }
        if (oVar.f1941o) {
            oVar.p(new F2.b(17));
        } else {
            oVar.d(i6);
        }
    }

    public final void e() {
        GoogleSignInAccount googleSignInAccount;
        Parcel obtain;
        Parcel obtain2;
        ReentrantLock reentrantLock;
        C0841a aVar = this.f1975m;
        aVar.getClass();
        try {
            aVar.f15675A.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                Context context = aVar.f2477c;
                ReentrantLock reentrantLock2 = a.f612c;
                D.g(context);
                reentrantLock = a.f612c;
                reentrantLock.lock();
                if (a.f613d == null) {
                    a.f613d = new a(context.getApplicationContext());
                }
                a aVar2 = a.f613d;
                reentrantLock.unlock();
                String a3 = aVar2.a("defaultGoogleSignInAccount");
                if (!TextUtils.isEmpty(a3)) {
                    String a7 = aVar2.a("googleSignInAccount:" + a3);
                    if (a7 != null) {
                        try {
                            googleSignInAccount = GoogleSignInAccount.a(a7);
                        } catch (JSONException unused) {
                        }
                        Integer num = aVar.f15677C;
                        D.g(num);
                        v vVar = new v(2, account, num.intValue(), googleSignInAccount);
                        C0844d dVar = (C0844d) aVar.t();
                        obtain = Parcel.obtain();
                        obtain.writeInterfaceToken(dVar.f5271i);
                        int i6 = S2.b.f5272a;
                        obtain.writeInt(1);
                        int E9 = K5.e.E(obtain, 20293);
                        K5.e.G(obtain, 1, 4);
                        obtain.writeInt(1);
                        K5.e.A(obtain, 2, vVar, 0);
                        K5.e.F(obtain, E9);
                        obtain.writeStrongBinder(this);
                        obtain2 = Parcel.obtain();
                        dVar.f5270h.transact(12, obtain, obtain2, 0);
                        obtain2.readException();
                        obtain.recycle();
                        obtain2.recycle();
                    }
                }
            }
            googleSignInAccount = null;
            Integer num2 = aVar.f15677C;
            D.g(num2);
            v vVar2 = new v(2, account, num2.intValue(), googleSignInAccount);
            C0844d dVar2 = (C0844d) aVar.t();
            obtain = Parcel.obtain();
            obtain.writeInterfaceToken(dVar2.f5271i);
            int i62 = S2.b.f5272a;
            obtain.writeInt(1);
            int E92 = K5.e.E(obtain, 20293);
            K5.e.G(obtain, 1, 4);
            obtain.writeInt(1);
            K5.e.A(obtain, 2, vVar2, 0);
            K5.e.F(obtain, E92);
            obtain.writeStrongBinder(this);
            obtain2 = Parcel.obtain();
            dVar2.f5270h.transact(12, obtain, obtain2, 0);
            obtain2.readException();
            obtain.recycle();
            obtain2.recycle();
        } catch (RemoteException e9) {
            try {
                this.f1972i.post(new U3.a(7, this, new f(1, new F2.b(8, (PendingIntent) null), (w) null), false));
            } catch (RemoteException unused2) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e9);
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void g(F2.b bVar) {
        this.f1976n.c(bVar);
    }
}
