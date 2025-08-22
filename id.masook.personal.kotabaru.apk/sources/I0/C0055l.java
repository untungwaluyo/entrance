package I0;

import E1.c;
import H7.r;
import I7.n;
import V7.a;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.github.leandroborgesferreira.loadingbutton.customViews.CircularProgressButton;
import d.y;
import d8.l;
import f8.C0962s;
import f8.X;
import i2.C1111a;
import i4.C1119c;
import io.sentry.android.core.Z;
import j2.C1286a;
import j2.C1287b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantLock;
import k8.C1377d;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.k;

/* renamed from: I0.l  reason: case insensitive filesystem */
public final /* synthetic */ class C0055l extends i implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2327a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0055l(int i6, Object obj, Class cls, String str, String str2, int i9, int i10) {
        super(i6, obj, cls, str, str2, i9);
        this.f2327a = i10;
    }

    public final Object invoke() {
        ReentrantLock reentrantLock;
        ReentrantLock reentrantLock2;
        C1287b bVar;
        switch (this.f2327a) {
            case 0:
                C0057n nVar = (C0057n) this.receiver;
                synchronized (nVar.f2356l) {
                    try {
                        C0064v vVar = nVar.f2355k;
                        if (vVar != null) {
                            reentrantLock2 = nVar.f2350e;
                            reentrantLock2.lock();
                            List p02 = n.p0(nVar.f2349d.keySet());
                            reentrantLock2.unlock();
                            ArrayList arrayList = new ArrayList();
                            for (Object next : p02) {
                                C0051h hVar = (C0051h) next;
                                hVar.getClass();
                                if (!(hVar instanceof C0062t)) {
                                    arrayList.add(next);
                                }
                            }
                            if (arrayList.isEmpty()) {
                                vVar.a();
                            }
                        }
                        c cVar = nVar.f2348c.f2390h;
                        reentrantLock = (ReentrantLock) cVar.f908d;
                        reentrantLock.lock();
                        boolean[] zArr = (boolean[]) cVar.f906b;
                        Arrays.fill(zArr, 0, zArr.length, false);
                        cVar.f907c = true;
                        reentrantLock.unlock();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return r.f2055a;
            case 1:
                L l5 = (L) this.receiver;
                C1377d dVar = l5.f2199a;
                if (dVar != null) {
                    X x = (X) dVar.f20275a.u(C0962s.f16272b);
                    if (x != null) {
                        x.a((CancellationException) null);
                        C0064v vVar2 = l5.j().f2355k;
                        if (vVar2 != null) {
                            vVar2.a();
                        }
                        G g5 = l5.f2203e;
                        if (g5 != null) {
                            g5.f2171f.close();
                            return r.f2055a;
                        }
                        k.m("connectionManager");
                        throw null;
                    }
                    throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + dVar).toString());
                }
                k.m("coroutineScope");
                throw null;
            case 2:
                ((y) this.receiver).e();
                return r.f2055a;
            case 3:
                ((y) this.receiver).e();
                return r.f2055a;
            case 4:
                C1286a aVar = (C1286a) this.receiver;
                CircularProgressButton circularProgressButton = aVar.f19606a;
                circularProgressButton.setText((CharSequence) null);
                circularProgressButton.setClickable(false);
                circularProgressButton.setCompoundDrawables((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                aVar.f19607b = C1287b.f19610c;
                return r.f2055a;
            case 5:
                C1286a aVar2 = (C1286a) this.receiver;
                int ordinal = aVar2.f19607b.ordinal();
                if (ordinal == 6) {
                    new Handler().postDelayed(new Z(aVar2, 7), 50);
                    bVar = C1287b.f19613f;
                } else if (ordinal != 8) {
                    bVar = C1287b.f19612e;
                } else {
                    bVar = C1287b.f19614g;
                }
                aVar2.f19607b = bVar;
                return r.f2055a;
            case 6:
                C1286a aVar3 = (C1286a) this.receiver;
                aVar3.f19606a.setClickable(false);
                aVar3.f19607b = C1287b.f19610c;
                return r.f2055a;
            case 7:
                C1286a aVar4 = (C1286a) this.receiver;
                CircularProgressButton circularProgressButton2 = aVar4.f19606a;
                circularProgressButton2.setClickable(true);
                C1111a aVar5 = circularProgressButton2.f13164w;
                if (aVar5 != null) {
                    circularProgressButton2.setText(aVar5.f17424b);
                    C1111a aVar6 = circularProgressButton2.f13164w;
                    if (aVar6 != null) {
                        Drawable[] drawableArr = aVar6.f17425c;
                        circularProgressButton2.setCompoundDrawables(drawableArr[0], drawableArr[1], drawableArr[2], drawableArr[3]);
                        aVar4.f19607b = C1287b.f19609b;
                        return r.f2055a;
                    }
                    k.m("initialState");
                    throw null;
                }
                k.m("initialState");
                throw null;
            case 8:
                ((C1119c) this.receiver).getClass();
                String name = Thread.currentThread().getName();
                k.e(name, "threadName");
                return Boolean.valueOf(l.D(name, "Firebase Background Thread #", false));
            case 9:
                ((C1119c) this.receiver).getClass();
                String name2 = Thread.currentThread().getName();
                k.e(name2, "threadName");
                return Boolean.valueOf(l.D(name2, "Firebase Blocking Thread #", false));
            default:
                ((C1119c) this.receiver).getClass();
                boolean z9 = false;
                if (Build.VERSION.SDK_INT < 23 ? !k.a(Looper.getMainLooper(), Looper.myLooper()) : !Looper.getMainLooper().isCurrentThread()) {
                    z9 = true;
                }
                return Boolean.valueOf(z9);
        }
    }
}
