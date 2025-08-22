package org.joda.time;

import N8.a;
import N8.b;
import N8.c;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.base.BaseDateTime;
import org.joda.time.field.AbstractReadableInstantFieldProperty;

public class MutableDateTime extends BaseDateTime implements Cloneable, Serializable {
    private static final long serialVersionUID = 2852608688135209575L;
    private b iRoundingField;
    private int iRoundingMode;

    public static final class Property extends AbstractReadableInstantFieldProperty {
        private static final long serialVersionUID = -4481126543819298617L;
        private b iField;
        private MutableDateTime iInstant;

        public Property(MutableDateTime mutableDateTime, b bVar) {
            this.iInstant = mutableDateTime;
            this.iField = bVar;
        }

        private void readObject(ObjectInputStream objectInputStream) {
            this.iInstant = (MutableDateTime) objectInputStream.readObject();
            this.iField = ((DateTimeFieldType) objectInputStream.readObject()).b(this.iInstant.a());
        }

        private void writeObject(ObjectOutputStream objectOutputStream) {
            objectOutputStream.writeObject(this.iInstant);
            objectOutputStream.writeObject(this.iField.y());
        }

        public final a a() {
            return this.iInstant.a();
        }

        public final b b() {
            return this.iField;
        }

        public final long c() {
            return this.iInstant.b();
        }

        public final void d(int i6) {
            MutableDateTime mutableDateTime = this.iInstant;
            mutableDateTime.j(this.iField.I(i6, mutableDateTime.b()));
        }
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError("Clone error");
        }
    }

    public final void j(long j) {
        int i6 = this.iRoundingMode;
        if (i6 == 1) {
            j = this.iRoundingField.E(j);
        } else if (i6 == 2) {
            j = this.iRoundingField.D(j);
        } else if (i6 == 3) {
            j = this.iRoundingField.H(j);
        } else if (i6 == 4) {
            j = this.iRoundingField.F(j);
        } else if (i6 == 5) {
            j = this.iRoundingField.G(j);
        }
        super.j(j);
    }

    public final void k(DateTimeZone dateTimeZone) {
        AtomicReference atomicReference = c.f4379a;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.f();
        }
        DateTimeZone n5 = a().n();
        if (n5 == null) {
            n5 = DateTimeZone.f();
        }
        if (dateTimeZone != n5) {
            long h5 = n5.h(b(), dateTimeZone);
            super.i(a().L(dateTimeZone));
            j(h5);
        }
    }
}
