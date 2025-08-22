package io.sentry.android.replay.capture;

import B8.g;
import G3.h;
import V7.a;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import c0.d;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.mikhaellopez.circularprogressbar.CircularProgressBar;
import i.C1096w;
import io.sentry.C1245q;
import io.sentry.logger.b;
import java.util.logging.Level;
import java.util.logging.Logger;
import k.C1316e;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;
import l0.C1385d;
import l0.C1387f;
import p.C1536l0;
import r5.C1673b;
import s0.C1689E;
import s0.C1697e;
import s0.C1705m;
import t8.C1743a;
import t8.C1744b;
import t8.C1745c;

public final class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18676a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f18677b;

    public c(a aVar) {
        this.f18676a = 6;
        this.f18677b = (l) aVar;
    }

    /* JADX WARNING: type inference failed for: r0v22, types: [V7.a, kotlin.jvm.internal.l] */
    public final void run() {
        Throwable th;
        boolean z9;
        int i6;
        View view;
        int i9;
        C1673b bVar;
        C1743a b9;
        Logger logger;
        C1744b bVar2;
        boolean isLoggable;
        long j;
        switch (this.f18676a) {
            case 0:
                ((e7.c) this.f18677b).invoke();
                return;
            case 1:
                ((e7.c) this.f18677b).invoke();
                return;
            case 2:
                b bVar3 = (b) this.f18677b;
                do {
                    bVar3.a();
                } while (bVar3.f19026c.size() >= 100);
                C1245q a3 = b.f19023f.a();
                try {
                    if (!bVar3.f19026c.isEmpty()) {
                        bVar3.b(false);
                    }
                    a3.close();
                    return;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    break;
                }
            case 3:
                C1316e eVar = (C1316e) this.f18677b;
                eVar.a(true);
                eVar.invalidateSelf();
                return;
            case 4:
                C1387f fVar = (C1387f) this.f18677b;
                int i10 = fVar.f20347d.f8941o;
                int i11 = 3;
                int i12 = fVar.f20346c;
                if (i12 == 3) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                DrawerLayout drawerLayout = fVar.f20349f;
                if (z9) {
                    view = drawerLayout.e(3);
                    if (view != null) {
                        i9 = -view.getWidth();
                    } else {
                        i9 = 0;
                    }
                    i6 = i9 + i10;
                } else {
                    view = drawerLayout.e(5);
                    i6 = drawerLayout.getWidth() - i10;
                }
                if (view == null) {
                    return;
                }
                if (((z9 && view.getLeft() < i6) || (!z9 && view.getLeft() > i6)) && drawerLayout.i(view) == 0) {
                    fVar.f20347d.r(view, i6, view.getTop());
                    ((C1385d) view.getLayoutParams()).f20339c = true;
                    drawerLayout.invalidate();
                    if (i12 == 3) {
                        i11 = 5;
                    }
                    View e9 = drawerLayout.e(i11);
                    if (e9 != null) {
                        drawerLayout.c(e9, true);
                    }
                    if (!drawerLayout.f7532r) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        int childCount = drawerLayout.getChildCount();
                        for (int i13 = 0; i13 < childCount; i13++) {
                            drawerLayout.getChildAt(i13).dispatchTouchEvent(obtain);
                        }
                        obtain.recycle();
                        drawerLayout.f7532r = true;
                        return;
                    }
                    return;
                }
                return;
            case 5:
                h hVar = (h) this.f18677b;
                hVar.f1424b = false;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) hVar.f1427e;
                d dVar = bottomSheetBehavior.f13827M;
                if (dVar != null && dVar.g()) {
                    hVar.b(hVar.f1425c);
                    return;
                } else if (bottomSheetBehavior.f13826L == 2) {
                    bottomSheetBehavior.I(hVar.f1425c);
                    return;
                } else {
                    return;
                }
            case 6:
                ((l) this.f18677b).invoke();
                return;
            case 7:
                C1536l0 l0Var = (C1536l0) this.f18677b;
                l0Var.f21857l = null;
                l0Var.drawableStateChanged();
                return;
            case 8:
                ((Toolbar) this.f18677b).v();
                return;
            case 9:
                CircularProgressBar circularProgressBar = (CircularProgressBar) this.f18677b;
                if (circularProgressBar.getIndeterminateMode()) {
                    Handler handler = circularProgressBar.f15436b;
                    if (handler != null) {
                        handler.postDelayed(circularProgressBar.f15434A, 1500);
                    }
                    if (CircularProgressBar.e(circularProgressBar.f15457y)) {
                        bVar = C1673b.TO_LEFT;
                    } else {
                        bVar = C1673b.TO_RIGHT;
                    }
                    circularProgressBar.setProgressDirectionIndeterminateMode(bVar);
                    if (CircularProgressBar.e(circularProgressBar.f15457y)) {
                        CircularProgressBar.h(circularProgressBar, 0.0f, 1500L, 12);
                        return;
                    } else {
                        CircularProgressBar.h(circularProgressBar, circularProgressBar.getProgressMax(), 1500L, 12);
                        return;
                    }
                } else {
                    return;
                }
            case 10:
                C1697e eVar2 = (C1697e) this.f18677b;
                eVar2.f23027b.endViewTransition(eVar2.f23028c);
                eVar2.f23029d.d();
                return;
            case 11:
                C1705m mVar = (C1705m) this.f18677b;
                mVar.f23046Y.onDismiss(mVar.v0);
                return;
            case 12:
                ((C1689E) this.f18677b).y(true);
                return;
            default:
                C1745c cVar = (C1745c) this.f18677b;
                synchronized (cVar) {
                    cVar.f23380g++;
                    b9 = cVar.b();
                }
                if (b9 != null) {
                    Thread currentThread = Thread.currentThread();
                    String name = currentThread.getName();
                    do {
                        C1743a aVar = b9;
                        try {
                            currentThread.setName(aVar.f23362a);
                            logger = ((C1745c) this.f18677b).f23375b;
                            bVar2 = aVar.f23364c;
                            k.c(bVar2);
                            isLoggable = logger.isLoggable(Level.FINE);
                            if (isLoggable) {
                                C1096w wVar = bVar2.f23366a.f23374a;
                                j = System.nanoTime();
                                g.a(logger, aVar, bVar2, "starting");
                            } else {
                                j = -1;
                            }
                            long a7 = aVar.a();
                            if (isLoggable) {
                                C1096w wVar2 = bVar2.f23366a.f23374a;
                                g.a(logger, aVar, bVar2, "finished run in " + g.g(System.nanoTime() - j));
                            }
                            C1745c cVar2 = (C1745c) this.f18677b;
                            synchronized (cVar2) {
                                C1745c.a(cVar2, aVar, a7, true);
                                b9 = cVar2.b();
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    } while (b9 != null);
                    currentThread.setName(name);
                    return;
                }
                return;
        }
        throw th;
    }

    public /* synthetic */ c(Object obj, int i6) {
        this.f18676a = i6;
        this.f18677b = obj;
    }
}
