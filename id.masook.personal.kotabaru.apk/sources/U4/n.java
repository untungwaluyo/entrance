package U4;

import G.h;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Comparator;
import java.util.Set;

public final class n extends AbstractMap implements Serializable {

    /* renamed from: i  reason: collision with root package name */
    public static final h f5610i = new h(9);

    /* renamed from: a  reason: collision with root package name */
    public final Comparator f5611a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f5612b;

    /* renamed from: c  reason: collision with root package name */
    public m f5613c;

    /* renamed from: d  reason: collision with root package name */
    public int f5614d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f5615e = 0;

    /* renamed from: f  reason: collision with root package name */
    public final m f5616f;

    /* renamed from: g  reason: collision with root package name */
    public l f5617g;

    /* renamed from: h  reason: collision with root package name */
    public l f5618h;

    public n(boolean z9) {
        h hVar = f5610i;
        this.f5611a = hVar;
        this.f5612b = z9;
        this.f5616f = new m(z9);
    }

    public final m a(Object obj, boolean z9) {
        int i6;
        m mVar;
        Comparable comparable;
        m mVar2;
        m mVar3 = this.f5613c;
        h hVar = f5610i;
        Comparator comparator = this.f5611a;
        if (mVar3 != null) {
            if (comparator == hVar) {
                comparable = (Comparable) obj;
            } else {
                comparable = null;
            }
            while (true) {
                Object obj2 = mVar3.f5606f;
                if (comparable != null) {
                    i6 = comparable.compareTo(obj2);
                } else {
                    i6 = comparator.compare(obj, obj2);
                }
                if (i6 == 0) {
                    return mVar3;
                }
                if (i6 < 0) {
                    mVar2 = mVar3.f5602b;
                } else {
                    mVar2 = mVar3.f5603c;
                }
                if (mVar2 == null) {
                    break;
                }
                mVar3 = mVar2;
            }
        } else {
            i6 = 0;
        }
        if (!z9) {
            return null;
        }
        m mVar4 = this.f5616f;
        if (mVar3 != null) {
            mVar = new m(this.f5612b, mVar3, obj, mVar4, mVar4.f5605e);
            if (i6 < 0) {
                mVar3.f5602b = mVar;
            } else {
                mVar3.f5603c = mVar;
            }
            b(mVar3, true);
        } else if (comparator != hVar || (obj instanceof Comparable)) {
            mVar = new m(this.f5612b, mVar3, obj, mVar4, mVar4.f5605e);
            this.f5613c = mVar;
        } else {
            throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
        }
        this.f5614d++;
        this.f5615e++;
        return mVar;
    }

    public final void b(m mVar, boolean z9) {
        int i6;
        int i9;
        int i10;
        int i11;
        while (mVar != null) {
            m mVar2 = mVar.f5602b;
            m mVar3 = mVar.f5603c;
            int i12 = 0;
            if (mVar2 != null) {
                i6 = mVar2.f5609i;
            } else {
                i6 = 0;
            }
            if (mVar3 != null) {
                i9 = mVar3.f5609i;
            } else {
                i9 = 0;
            }
            int i13 = i6 - i9;
            if (i13 == -2) {
                m mVar4 = mVar3.f5602b;
                m mVar5 = mVar3.f5603c;
                if (mVar5 != null) {
                    i11 = mVar5.f5609i;
                } else {
                    i11 = 0;
                }
                if (mVar4 != null) {
                    i12 = mVar4.f5609i;
                }
                int i14 = i12 - i11;
                if (i14 == -1 || (i14 == 0 && !z9)) {
                    e(mVar);
                } else {
                    f(mVar3);
                    e(mVar);
                }
                if (z9) {
                    return;
                }
            } else if (i13 == 2) {
                m mVar6 = mVar2.f5602b;
                m mVar7 = mVar2.f5603c;
                if (mVar7 != null) {
                    i10 = mVar7.f5609i;
                } else {
                    i10 = 0;
                }
                if (mVar6 != null) {
                    i12 = mVar6.f5609i;
                }
                int i15 = i12 - i10;
                if (i15 == 1 || (i15 == 0 && !z9)) {
                    f(mVar);
                } else {
                    e(mVar2);
                    f(mVar);
                }
                if (z9) {
                    return;
                }
            } else if (i13 == 0) {
                mVar.f5609i = i6 + 1;
                if (z9) {
                    return;
                }
            } else {
                mVar.f5609i = Math.max(i6, i9) + 1;
                if (!z9) {
                    return;
                }
            }
            mVar = mVar.f5601a;
        }
    }

    public final void c(m mVar, boolean z9) {
        m mVar2;
        int i6;
        m mVar3;
        if (z9) {
            m mVar4 = mVar.f5605e;
            mVar4.f5604d = mVar.f5604d;
            mVar.f5604d.f5605e = mVar4;
        }
        m mVar5 = mVar.f5602b;
        m mVar6 = mVar.f5603c;
        m mVar7 = mVar.f5601a;
        int i9 = 0;
        if (mVar5 == null || mVar6 == null) {
            if (mVar5 != null) {
                d(mVar, mVar5);
                mVar.f5602b = null;
            } else if (mVar6 != null) {
                d(mVar, mVar6);
                mVar.f5603c = null;
            } else {
                d(mVar, (m) null);
            }
            b(mVar7, false);
            this.f5614d--;
            this.f5615e++;
            return;
        }
        if (mVar5.f5609i > mVar6.f5609i) {
            m mVar8 = mVar5.f5603c;
            while (true) {
                m mVar9 = mVar8;
                mVar2 = mVar5;
                mVar5 = mVar9;
                if (mVar5 == null) {
                    break;
                }
                mVar8 = mVar5.f5603c;
            }
        } else {
            m mVar10 = mVar6.f5602b;
            while (true) {
                m mVar11 = mVar6;
                mVar6 = mVar10;
                mVar3 = mVar11;
                if (mVar6 == null) {
                    break;
                }
                mVar10 = mVar6.f5602b;
            }
            mVar2 = mVar3;
        }
        c(mVar2, false);
        m mVar12 = mVar.f5602b;
        if (mVar12 != null) {
            i6 = mVar12.f5609i;
            mVar2.f5602b = mVar12;
            mVar12.f5601a = mVar2;
            mVar.f5602b = null;
        } else {
            i6 = 0;
        }
        m mVar13 = mVar.f5603c;
        if (mVar13 != null) {
            i9 = mVar13.f5609i;
            mVar2.f5603c = mVar13;
            mVar13.f5601a = mVar2;
            mVar.f5603c = null;
        }
        mVar2.f5609i = Math.max(i6, i9) + 1;
        d(mVar, mVar2);
    }

    public final void clear() {
        this.f5613c = null;
        this.f5614d = 0;
        this.f5615e++;
        m mVar = this.f5616f;
        mVar.f5605e = mVar;
        mVar.f5604d = mVar;
    }

    public final boolean containsKey(Object obj) {
        m mVar = null;
        if (obj != null) {
            try {
                mVar = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        if (mVar != null) {
            return true;
        }
        return false;
    }

    public final void d(m mVar, m mVar2) {
        m mVar3 = mVar.f5601a;
        mVar.f5601a = null;
        if (mVar2 != null) {
            mVar2.f5601a = mVar3;
        }
        if (mVar3 == null) {
            this.f5613c = mVar2;
        } else if (mVar3.f5602b == mVar) {
            mVar3.f5602b = mVar2;
        } else {
            mVar3.f5603c = mVar2;
        }
    }

    public final void e(m mVar) {
        int i6;
        int i9;
        m mVar2 = mVar.f5602b;
        m mVar3 = mVar.f5603c;
        m mVar4 = mVar3.f5602b;
        m mVar5 = mVar3.f5603c;
        mVar.f5603c = mVar4;
        if (mVar4 != null) {
            mVar4.f5601a = mVar;
        }
        d(mVar, mVar3);
        mVar3.f5602b = mVar;
        mVar.f5601a = mVar3;
        int i10 = 0;
        if (mVar2 != null) {
            i6 = mVar2.f5609i;
        } else {
            i6 = 0;
        }
        if (mVar4 != null) {
            i9 = mVar4.f5609i;
        } else {
            i9 = 0;
        }
        int max = Math.max(i6, i9) + 1;
        mVar.f5609i = max;
        if (mVar5 != null) {
            i10 = mVar5.f5609i;
        }
        mVar3.f5609i = Math.max(max, i10) + 1;
    }

    public final Set entrySet() {
        l lVar = this.f5617g;
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = new l(this, 0);
        this.f5617g = lVar2;
        return lVar2;
    }

    public final void f(m mVar) {
        int i6;
        int i9;
        m mVar2 = mVar.f5602b;
        m mVar3 = mVar.f5603c;
        m mVar4 = mVar2.f5602b;
        m mVar5 = mVar2.f5603c;
        mVar.f5602b = mVar5;
        if (mVar5 != null) {
            mVar5.f5601a = mVar;
        }
        d(mVar, mVar2);
        mVar2.f5603c = mVar;
        mVar.f5601a = mVar2;
        int i10 = 0;
        if (mVar3 != null) {
            i6 = mVar3.f5609i;
        } else {
            i6 = 0;
        }
        if (mVar5 != null) {
            i9 = mVar5.f5609i;
        } else {
            i9 = 0;
        }
        int max = Math.max(i6, i9) + 1;
        mVar.f5609i = max;
        if (mVar4 != null) {
            i10 = mVar4.f5609i;
        }
        mVar2.f5609i = Math.max(max, i10) + 1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x000d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object get(java.lang.Object r3) {
        /*
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L_0x000a
            r1 = 0
            U4.m r3 = r2.a(r3, r1)     // Catch:{ ClassCastException -> 0x0009 }
            goto L_0x000b
        L_0x0009:
        L_0x000a:
            r3 = r0
        L_0x000b:
            if (r3 == 0) goto L_0x000f
            java.lang.Object r0 = r3.f5608h
        L_0x000f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: U4.n.get(java.lang.Object):java.lang.Object");
    }

    public final Set keySet() {
        l lVar = this.f5618h;
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = new l(this, 1);
        this.f5618h = lVar2;
        return lVar2;
    }

    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        } else if (obj2 != null || this.f5612b) {
            m a3 = a(obj, true);
            Object obj3 = a3.f5608h;
            a3.f5608h = obj2;
            return obj3;
        } else {
            throw new NullPointerException("value == null");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0013  */
    /* JADX WARNING: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x000d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object remove(java.lang.Object r3) {
        /*
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L_0x000a
            r1 = 0
            U4.m r3 = r2.a(r3, r1)     // Catch:{ ClassCastException -> 0x0009 }
            goto L_0x000b
        L_0x0009:
        L_0x000a:
            r3 = r0
        L_0x000b:
            if (r3 == 0) goto L_0x0011
            r1 = 1
            r2.c(r3, r1)
        L_0x0011:
            if (r3 == 0) goto L_0x0015
            java.lang.Object r0 = r3.f5608h
        L_0x0015:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: U4.n.remove(java.lang.Object):java.lang.Object");
    }

    public final int size() {
        return this.f5614d;
    }
}
