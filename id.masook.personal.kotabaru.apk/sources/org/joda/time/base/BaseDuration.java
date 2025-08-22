package org.joda.time.base;

import O8.b;
import java.io.Serializable;

public abstract class BaseDuration extends b implements Serializable {
    private static final long serialVersionUID = 2581698638990L;
    private volatile long iMillis = 0;

    public final long a() {
        return this.iMillis;
    }
}
