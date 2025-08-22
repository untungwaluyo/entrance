package com.microsoft.clarity.n;

import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.models.SessionMetadata;
import com.microsoft.clarity.p.d;
import com.microsoft.clarity.p.f;
import com.microsoft.clarity.q.l;
import kotlin.jvm.internal.k;

public final class c implements a {

    /* renamed from: b  reason: collision with root package name */
    public static final Object f15232b = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final com.microsoft.clarity.p.c f15233a;

    public c(com.microsoft.clarity.p.c cVar) {
        k.f(cVar, "metadataStore");
        this.f15233a = cVar;
    }

    public final void a(String str, SessionMetadata sessionMetadata) {
        k.f(str, "sessionId");
        k.f(sessionMetadata, "metadata");
        LogLevel logLevel = l.f15423a;
        l.b("Setting session " + str + " metadata.");
        String json = sessionMetadata.toJson();
        synchronized (f15232b) {
            this.f15233a.a(str, json, f.OVERWRITE);
        }
    }

    public final SessionMetadata a(String str) {
        String b9;
        k.f(str, "sessionId");
        synchronized (f15232b) {
            if (!d.a(this.f15233a, str, false, false, 6).exists()) {
                str = null;
            }
            b9 = str != null ? this.f15233a.b(str) : null;
        }
        if (b9 != null) {
            return SessionMetadata.Companion.fromJson(b9);
        }
        return null;
    }
}
