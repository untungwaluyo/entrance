package com.microsoft.clarity.i;

import com.microsoft.clarity.models.PageMetadata;
import com.microsoft.clarity.models.SessionMetadata;

public abstract class u {
    public static String a(v vVar) {
        SessionMetadata sessionMetadata;
        PageMetadata a3 = vVar.a();
        if (a3 == null || (sessionMetadata = a3.getSessionMetadata()) == null) {
            return null;
        }
        return sessionMetadata.getSessionId();
    }
}
