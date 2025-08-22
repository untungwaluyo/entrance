package d0;

import android.os.SystemClock;
import android.view.Choreographer;
import g6.V;
import h0.C1015a;
import java.util.ArrayList;
import m0.C1401a;
import m0.c;
import m0.d;
import u.i;

public final class e implements Choreographer.FrameCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f15536a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f15537b;

    public /* synthetic */ e(Object obj, int i6) {
        this.f15536a = i6;
        this.f15537b = obj;
    }

    public final void doFrame(long j) {
        int i6;
        boolean z9;
        switch (this.f15536a) {
            case 0:
                ((g) this.f15537b).f15542f.run();
                return;
            default:
                C1015a aVar = (C1015a) ((V) this.f15537b).f16482b;
                aVar.getClass();
                long uptimeMillis = SystemClock.uptimeMillis();
                C1401a aVar2 = (C1401a) aVar.f16829a;
                aVar2.getClass();
                long uptimeMillis2 = SystemClock.uptimeMillis();
                int i9 = 0;
                while (true) {
                    ArrayList arrayList = aVar2.f20474b;
                    if (i9 < arrayList.size()) {
                        d dVar = (d) arrayList.get(i9);
                        if (dVar != null) {
                            i iVar = aVar2.f20473a;
                            Long l5 = (Long) iVar.get(dVar);
                            if (l5 != null) {
                                if (l5.longValue() < uptimeMillis2) {
                                    iVar.remove(dVar);
                                }
                            }
                            long j5 = dVar.f20493f;
                            if (j5 == 0) {
                                dVar.f20493f = uptimeMillis;
                                dVar.b(dVar.f20489b);
                            } else {
                                long j9 = uptimeMillis - j5;
                                dVar.f20493f = uptimeMillis;
                                if (dVar.f20497k != Float.MAX_VALUE) {
                                    m0.e eVar = dVar.j;
                                    double d9 = eVar.f20506i;
                                    long j10 = j9 / 2;
                                    c a3 = eVar.a((double) dVar.f20489b, (double) dVar.f20488a, j10);
                                    m0.e eVar2 = dVar.j;
                                    eVar2.f20506i = (double) dVar.f20497k;
                                    dVar.f20497k = Float.MAX_VALUE;
                                    i6 = i9;
                                    c a7 = eVar2.a((double) a3.f20479a, (double) a3.f20480b, j10);
                                    dVar.f20489b = a7.f20479a;
                                    dVar.f20488a = a7.f20480b;
                                } else {
                                    i6 = i9;
                                    c a9 = dVar.j.a((double) dVar.f20489b, (double) dVar.f20488a, j9);
                                    dVar.f20489b = a9.f20479a;
                                    dVar.f20488a = a9.f20480b;
                                }
                                float max = Math.max(dVar.f20489b, -3.4028235E38f);
                                dVar.f20489b = max;
                                float min = Math.min(max, Float.MAX_VALUE);
                                dVar.f20489b = min;
                                float f9 = dVar.f20488a;
                                m0.e eVar3 = dVar.j;
                                eVar3.getClass();
                                if (((double) Math.abs(f9)) >= eVar3.f20502e || ((double) Math.abs(min - ((float) eVar3.f20506i))) >= eVar3.f20501d) {
                                    z9 = false;
                                } else {
                                    dVar.f20489b = (float) dVar.j.f20506i;
                                    dVar.f20488a = 0.0f;
                                    z9 = true;
                                }
                                float min2 = Math.min(dVar.f20489b, Float.MAX_VALUE);
                                dVar.f20489b = min2;
                                float max2 = Math.max(min2, -3.4028235E38f);
                                dVar.f20489b = max2;
                                dVar.b(max2);
                                if (z9) {
                                    dVar.f20492e = false;
                                    ThreadLocal threadLocal = C1401a.f20472f;
                                    if (threadLocal.get() == null) {
                                        threadLocal.set(new C1401a());
                                    }
                                    C1401a aVar3 = (C1401a) threadLocal.get();
                                    aVar3.f20473a.remove(dVar);
                                    ArrayList arrayList2 = aVar3.f20474b;
                                    int indexOf = arrayList2.indexOf(dVar);
                                    if (indexOf >= 0) {
                                        arrayList2.set(indexOf, (Object) null);
                                        aVar3.f20477e = true;
                                    }
                                    dVar.f20493f = 0;
                                    int i10 = 0;
                                    while (true) {
                                        ArrayList arrayList3 = dVar.f20495h;
                                        if (i10 >= arrayList3.size()) {
                                            for (int size = arrayList3.size() - 1; size >= 0; size--) {
                                                if (arrayList3.get(size) == null) {
                                                    arrayList3.remove(size);
                                                }
                                            }
                                        } else if (arrayList3.get(i10) == null) {
                                            i10++;
                                        } else {
                                            arrayList3.get(i10).getClass();
                                            throw new ClassCastException();
                                        }
                                    }
                                } else {
                                    continue;
                                }
                                i9 = i6 + 1;
                            }
                        }
                        i6 = i9;
                        i9 = i6 + 1;
                    } else {
                        if (aVar2.f20477e) {
                            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                if (arrayList.get(size2) == null) {
                                    arrayList.remove(size2);
                                }
                            }
                            aVar2.f20477e = false;
                        }
                        if (arrayList.size() > 0) {
                            if (aVar2.f20476d == null) {
                                aVar2.f20476d = new V(aVar2.f20475c);
                            }
                            V v9 = aVar2.f20476d;
                            ((Choreographer) v9.f16483c).postFrameCallback((e) v9.f16484d);
                            return;
                        }
                        return;
                    }
                }
                break;
        }
    }
}
