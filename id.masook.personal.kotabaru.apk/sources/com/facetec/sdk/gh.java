package com.facetec.sdk;

import android.os.SystemClock;
import android.support.v4.media.session.h;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

final class gh extends ey<Time> {

    /* renamed from: c  reason: collision with root package name */
    static final ex f11682c = new ex() {

        /* renamed from: a  reason: collision with root package name */
        public static int f11684a;

        /* renamed from: c  reason: collision with root package name */
        public static int f11685c;

        public static int d() {
            int i6 = f11684a;
            int i9 = i6 % 6313932;
            f11684a = i6 + 1;
            if (i9 != 0) {
                return f11685c;
            }
            int elapsedRealtime = (int) SystemClock.elapsedRealtime();
            f11685c = elapsedRealtime;
            return elapsedRealtime;
        }

        public final <T> ey<T> a(ea eaVar, gj<T> gjVar) {
            if (gjVar.d() == Time.class) {
                return new gh((byte) 0);
            }
            return null;
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private final DateFormat f11683a;

    public /* synthetic */ gh(byte b9) {
        this();
    }

    /* access modifiers changed from: private */
    /* renamed from: e */
    public Time b(gm gmVar) {
        Time time;
        if (gmVar.h() == gi.NULL) {
            gmVar.m();
            return null;
        }
        String f9 = gmVar.f();
        try {
            synchronized (this) {
                time = new Time(this.f11683a.parse(f9).getTime());
            }
            return time;
        } catch (ParseException e9) {
            StringBuilder s3 = h.s("Failed parsing '", f9, "' as SQL Time; at path ");
            s3.append(gmVar.q());
            throw new ep(s3.toString(), e9);
        }
    }

    private gh() {
        this.f11683a = new SimpleDateFormat("hh:mm:ss a");
    }

    public final /* synthetic */ void b(gr grVar, Object obj) {
        String format;
        Time time = (Time) obj;
        if (time == null) {
            grVar.f();
            return;
        }
        synchronized (this) {
            format = this.f11683a.format(time);
        }
        grVar.b(format);
    }
}
