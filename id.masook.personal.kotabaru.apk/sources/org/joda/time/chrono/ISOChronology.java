package org.joda.time.chrono;

import N8.a;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.field.c;
import org.joda.time.field.h;

public final class ISOChronology extends AssembledChronology {

    /* renamed from: K  reason: collision with root package name */
    public static final ISOChronology f21500K;

    /* renamed from: L  reason: collision with root package name */
    public static final ConcurrentHashMap f21501L;
    private static final long serialVersionUID = -6212696554273812441L;

    public static final class Stub implements Serializable {
        private static final long serialVersionUID = -6212696554273812441L;

        /* renamed from: a  reason: collision with root package name */
        public transient DateTimeZone f21502a;

        private void readObject(ObjectInputStream objectInputStream) {
            this.f21502a = (DateTimeZone) objectInputStream.readObject();
        }

        private Object readResolve() {
            return ISOChronology.V(this.f21502a);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) {
            objectOutputStream.writeObject(this.f21502a);
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.ISOChronology, java.lang.Object] */
    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f21501L = concurrentHashMap;
        ? assembledChronology = new AssembledChronology(GregorianChronology.f21498w0, (Serializable) null);
        f21500K = assembledChronology;
        concurrentHashMap.put(DateTimeZone.f21387a, assembledChronology);
    }

    public static ISOChronology U() {
        return V(DateTimeZone.f());
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.ISOChronology, java.lang.Object] */
    public static ISOChronology V(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.f();
        }
        ConcurrentHashMap concurrentHashMap = f21501L;
        ISOChronology iSOChronology = (ISOChronology) concurrentHashMap.get(dateTimeZone);
        if (iSOChronology != null) {
            return iSOChronology;
        }
        ? assembledChronology = new AssembledChronology(ZonedChronology.W(f21500K, dateTimeZone), (Serializable) null);
        ISOChronology iSOChronology2 = (ISOChronology) concurrentHashMap.putIfAbsent(dateTimeZone, assembledChronology);
        if (iSOChronology2 != null) {
            return iSOChronology2;
        }
        return assembledChronology;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [org.joda.time.chrono.ISOChronology$Stub, java.lang.Object] */
    private Object writeReplace() {
        DateTimeZone n5 = n();
        ? obj = new Object();
        obj.f21502a = n5;
        return obj;
    }

    public final a K() {
        return f21500K;
    }

    public final a L(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.f();
        }
        if (dateTimeZone == n()) {
            return this;
        }
        return V(dateTimeZone);
    }

    public final void Q(a aVar) {
        if (R().n() == DateTimeZone.f21387a) {
            m mVar = m.f21575c;
            DateTimeFieldType dateTimeFieldType = DateTimeFieldType.f21364a;
            mVar.getClass();
            c cVar = new c(mVar, GregorianChronology.f21498w0.f21458l);
            aVar.f21513H = cVar;
            aVar.f21524k = cVar.f21594d;
            aVar.f21512G = new h(cVar, cVar.f21592b.l(), DateTimeFieldType.f21367d);
            aVar.f21508C = new h((c) aVar.f21513H, aVar.f21522h, DateTimeFieldType.f21372i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ISOChronology) {
            return n().equals(((ISOChronology) obj).n());
        }
        return false;
    }

    public final int hashCode() {
        return n().hashCode() + 800855;
    }

    public final String toString() {
        DateTimeZone n5 = n();
        if (n5 == null) {
            return "ISOChronology";
        }
        return "ISOChronology[" + n5.g() + ']';
    }
}
