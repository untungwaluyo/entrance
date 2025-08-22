package com.google.android.gms.internal.measurement;

import android.support.v4.media.session.h;
import androidx.datastore.preferences.protobuf.i0;

/* renamed from: com.google.android.gms.internal.measurement.t0  reason: case insensitive filesystem */
public final class C0612t0 implements C0570k2 {

    /* renamed from: b  reason: collision with root package name */
    public static final C0612t0 f13629b = new C0612t0(0);

    /* renamed from: c  reason: collision with root package name */
    public static final C0612t0 f13630c = new C0612t0(1);

    /* renamed from: d  reason: collision with root package name */
    public static final C0612t0 f13631d = new C0612t0(2);

    /* renamed from: e  reason: collision with root package name */
    public static final C0612t0 f13632e = new C0612t0(3);

    /* renamed from: f  reason: collision with root package name */
    public static final C0612t0 f13633f = new C0612t0(4);

    /* renamed from: g  reason: collision with root package name */
    public static final C0612t0 f13634g = new C0612t0(5);

    /* renamed from: h  reason: collision with root package name */
    public static final C0612t0 f13635h = new C0612t0(6);

    /* renamed from: i  reason: collision with root package name */
    public static final C0612t0 f13636i = new C0612t0(7);
    public static final C0612t0 j = new C0612t0(8);

    /* renamed from: k  reason: collision with root package name */
    public static final C0612t0 f13637k = new C0612t0(9);

    /* renamed from: l  reason: collision with root package name */
    public static final C0612t0 f13638l = new C0612t0(10);

    /* renamed from: m  reason: collision with root package name */
    public static final C0612t0 f13639m = new C0612t0(11);

    /* renamed from: n  reason: collision with root package name */
    public static final C0612t0 f13640n = new C0612t0(12);

    /* renamed from: o  reason: collision with root package name */
    public static final C0612t0 f13641o = new C0612t0(13);

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f13642a;

    public /* synthetic */ C0612t0(int i6) {
        this.f13642a = i6;
    }

    public final boolean a(int i6) {
        switch (this.f13642a) {
            case 0:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3 || i6 == 4) {
                    return true;
                }
                return false;
            case 1:
                switch (i6) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        return true;
                    default:
                        return false;
                }
            case 2:
                if (i6 == 0 || i6 == 1 || i6 == 2) {
                    return true;
                }
                return false;
            case 3:
                if (i0.A(i6) != 0) {
                    return true;
                }
                return false;
            case 4:
                if (i6 == 0 || i6 == 1 || i6 == 2) {
                    return true;
                }
                return false;
            case 5:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3 || i6 == 4 || i6 == 5) {
                    return true;
                }
                return false;
            case 6:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3 || i6 == 4) {
                    return true;
                }
                return false;
            case 7:
                if (i6 == 0 || i6 == 1 || i6 == 2) {
                    return true;
                }
                return false;
            case 8:
                if (i6 == 0 || i6 == 1) {
                    return true;
                }
                return false;
            case 9:
                if (i6 == 1 || i6 == 2) {
                    return true;
                }
                return false;
            case 10:
                if (h.d(i6) != 0) {
                    return true;
                }
                return false;
            case 11:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3 || i6 == 4 || i6 == 5) {
                    return true;
                }
                return false;
            case 12:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3 || i6 == 4) {
                    return true;
                }
                return false;
            default:
                if (i6 == 0 || i6 == 1 || i6 == 2 || i6 == 3 || i6 == 4) {
                    return true;
                }
                return false;
        }
    }
}
