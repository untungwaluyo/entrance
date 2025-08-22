package com.facetec.sdk;

import android.support.v4.media.session.h;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public final class fq extends ey<Date> {

    /* renamed from: a  reason: collision with root package name */
    public static final ex f11374a = new ex() {

        /* renamed from: c  reason: collision with root package name */
        public static int f11376c;

        /* renamed from: e  reason: collision with root package name */
        public static int f11377e;

        public static int c() {
            int i6 = f11376c;
            int i9 = i6 % 7261850;
            f11376c = i6 + 1;
            if (i9 != 0) {
                return f11377e;
            }
            int h5 = h.h();
            f11377e = h5;
            return h5;
        }

        public final <T> ey<T> a(ea eaVar, gj<T> gjVar) {
            if (gjVar.d() == Date.class) {
                return new fq();
            }
            return null;
        }
    };

    /* renamed from: d  reason: collision with root package name */
    private final List<DateFormat> f11375d;

    public fq() {
        ArrayList arrayList = new ArrayList();
        this.f11375d = arrayList;
        Locale locale = Locale.US;
        arrayList.add(DateFormat.getDateTimeInstance(2, 2, locale));
        if (!Locale.getDefault().equals(locale)) {
            arrayList.add(DateFormat.getDateTimeInstance(2, 2));
        }
        if (fi.c()) {
            arrayList.add(fj.a(2, 2));
        }
    }

    private Date d(gm gmVar) {
        String f9 = gmVar.f();
        synchronized (this.f11375d) {
            for (DateFormat parse : this.f11375d) {
                try {
                    Date parse2 = parse.parse(f9);
                    return parse2;
                } catch (ParseException unused) {
                }
            }
            try {
                return gf.b(f9, new ParsePosition(0));
            } catch (ParseException e9) {
                StringBuilder s3 = h.s("Failed parsing '", f9, "' as Date; at path ");
                s3.append(gmVar.q());
                throw new ep(s3.toString(), e9);
            }
        }
    }

    public final /* synthetic */ void b(gr grVar, Object obj) {
        String format;
        Date date = (Date) obj;
        if (date == null) {
            grVar.f();
            return;
        }
        DateFormat dateFormat = this.f11375d.get(0);
        synchronized (this.f11375d) {
            format = dateFormat.format(date);
        }
        grVar.b(format);
    }

    public final /* synthetic */ Object b(gm gmVar) {
        if (gmVar.h() != gi.NULL) {
            return d(gmVar);
        }
        gmVar.m();
        return null;
    }
}
