package com.microsoft.clarity.models.ingest;

import A1.c;
import android.support.v4.media.session.h;
import com.microsoft.clarity.models.SessionMetadata;
import com.microsoft.clarity.q.q;
import kotlin.jvm.internal.k;

public final class Envelope {
    private final long duration;
    private final int end;
    private final int pageNum;
    private final int platform = 1;
    private final int sequence;
    private final SessionMetadata sessionMetadata;
    private final long start;
    private final int upload;

    public Envelope(SessionMetadata sessionMetadata2, int i6, int i9, long j, long j5) {
        k.f(sessionMetadata2, "sessionMetadata");
        this.sessionMetadata = sessionMetadata2;
        this.pageNum = i6;
        this.sequence = i9;
        this.start = j;
        this.duration = j5;
    }

    public final String serialize() {
        String a3 = q.a(this.sessionMetadata.getVersion());
        String a7 = q.a(this.sessionMetadata.getProjectId());
        String a9 = q.a(this.sessionMetadata.getUserId());
        String a10 = q.a(this.sessionMetadata.getSessionId());
        StringBuilder s3 = h.s("[\"", a3, "\",");
        s3.append(this.sequence);
        s3.append(',');
        s3.append(this.start);
        s3.append(',');
        s3.append(this.duration);
        s3.append(",\"");
        s3.append(a7);
        c.p(s3, "\",\"", a9, "\",\"", a10);
        s3.append("\",");
        s3.append(this.pageNum);
        s3.append(',');
        s3.append(this.upload);
        s3.append(',');
        s3.append(this.end);
        s3.append(',');
        return h.o(s3, this.platform, ']');
    }
}
