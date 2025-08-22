package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.p  reason: case insensitive filesystem */
public final class C0592p implements Iterator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13606a;

    /* renamed from: b  reason: collision with root package name */
    public int f13607b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f13608c;

    public /* synthetic */ C0592p(Object obj, int i6) {
        this.f13606a = i6;
        this.f13608c = obj;
        this.f13607b = 0;
    }

    public final boolean hasNext() {
        switch (this.f13606a) {
            case 0:
                if (this.f13607b < ((C0597q) this.f13608c).f13609a.length()) {
                    return true;
                }
                return false;
            case 1:
                if (this.f13607b < ((C0597q) this.f13608c).f13609a.length()) {
                    return true;
                }
                return false;
            default:
                if (this.f13607b < ((C0532d) this.f13608c).q()) {
                    return true;
                }
                return false;
        }
    }

    public final /* synthetic */ Object next() {
        switch (this.f13606a) {
            case 0:
                String str = ((C0597q) this.f13608c).f13609a;
                int i6 = this.f13607b;
                if (i6 < str.length()) {
                    this.f13607b = i6 + 1;
                    return new C0597q(String.valueOf(i6));
                }
                throw new NoSuchElementException();
            case 1:
                C0597q qVar = (C0597q) this.f13608c;
                String str2 = qVar.f13609a;
                int i9 = this.f13607b;
                if (i9 < str2.length()) {
                    this.f13607b = i9 + 1;
                    return new C0597q(String.valueOf(qVar.f13609a.charAt(i9)));
                }
                throw new NoSuchElementException();
            default:
                int i10 = this.f13607b;
                C0532d dVar = (C0532d) this.f13608c;
                if (i10 < dVar.q()) {
                    int i11 = this.f13607b;
                    this.f13607b = i11 + 1;
                    return dVar.r(i11);
                }
                int i12 = this.f13607b;
                StringBuilder sb = new StringBuilder(String.valueOf(i12).length() + 21);
                sb.append("Out of bounds index: ");
                sb.append(i12);
                throw new NoSuchElementException(sb.toString());
        }
    }

    public C0592p(C0597q qVar) {
        this.f13606a = 0;
        Objects.requireNonNull(qVar);
        this.f13608c = qVar;
        this.f13607b = 0;
    }
}
