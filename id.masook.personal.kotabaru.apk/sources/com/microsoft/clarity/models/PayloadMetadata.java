package com.microsoft.clarity.models;

import com.facebook.stetho.websocket.CloseCodes;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class PayloadMetadata {
    private transient Long duration;
    private final transient Long firstNonBaselineEventTimestamp;
    private final transient boolean isFirstPayload;
    private final int maxPayloadDuration;
    private final int pageNum;
    private final long pageTimestamp;
    private final int sequence;
    private final String sessionId;
    private final long start;

    public PayloadMetadata(String str, int i6, int i9, long j, long j5, Long l5) {
        k.f(str, "sessionId");
        this.sessionId = str;
        this.pageNum = i6;
        this.sequence = i9;
        this.start = j;
        this.pageTimestamp = j5;
        this.firstNonBaselineEventTimestamp = l5;
        this.maxPayloadDuration = Math.min(i9 * CloseCodes.NORMAL_CLOSURE, 30000);
        boolean z9 = true;
        this.isFirstPayload = (i6 == 1 && i9 == 1) ? z9 : false;
    }

    public static /* synthetic */ PayloadMetadata copy$default(PayloadMetadata payloadMetadata, String str, int i6, int i9, long j, long j5, Long l5, int i10, Object obj) {
        PayloadMetadata payloadMetadata2 = payloadMetadata;
        return payloadMetadata.copy((i10 & 1) != 0 ? payloadMetadata2.sessionId : str, (i10 & 2) != 0 ? payloadMetadata2.pageNum : i6, (i10 & 4) != 0 ? payloadMetadata2.sequence : i9, (i10 & 8) != 0 ? payloadMetadata2.start : j, (i10 & 16) != 0 ? payloadMetadata2.pageTimestamp : j5, (i10 & 32) != 0 ? payloadMetadata2.firstNonBaselineEventTimestamp : l5);
    }

    public final boolean canIncludeEvent(long j) {
        Long l5 = this.firstNonBaselineEventTimestamp;
        k.c(l5);
        if (j - l5.longValue() <= ((long) this.maxPayloadDuration)) {
            return true;
        }
        return false;
    }

    public final String component1() {
        return this.sessionId;
    }

    public final int component2() {
        return this.pageNum;
    }

    public final int component3() {
        return this.sequence;
    }

    public final long component4() {
        return this.start;
    }

    public final long component5() {
        return this.pageTimestamp;
    }

    public final Long component6() {
        return this.firstNonBaselineEventTimestamp;
    }

    public final PayloadMetadata copy(String str, int i6, int i9, long j, long j5, Long l5) {
        k.f(str, "sessionId");
        return new PayloadMetadata(str, i6, i9, j, j5, l5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayloadMetadata)) {
            return false;
        }
        PayloadMetadata payloadMetadata = (PayloadMetadata) obj;
        return k.a(this.sessionId, payloadMetadata.sessionId) && this.pageNum == payloadMetadata.pageNum && this.sequence == payloadMetadata.sequence && this.start == payloadMetadata.start && this.pageTimestamp == payloadMetadata.pageTimestamp && k.a(this.firstNonBaselineEventTimestamp, payloadMetadata.firstNonBaselineEventTimestamp);
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final Long getFirstNonBaselineEventTimestamp() {
        return this.firstNonBaselineEventTimestamp;
    }

    public final int getMaxPayloadDuration() {
        return this.maxPayloadDuration;
    }

    public final int getPageNum() {
        return this.pageNum;
    }

    public final long getPageTimestamp() {
        return this.pageTimestamp;
    }

    public final int getSequence() {
        return this.sequence;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final long getStart() {
        return this.start;
    }

    public int hashCode() {
        int i6;
        int i9 = this.pageNum;
        int i10 = this.sequence;
        long j = this.start;
        int i11 = (int) (j ^ (j >>> 32));
        long j5 = this.pageTimestamp;
        int hashCode = (((int) (j5 ^ (j5 >>> 32))) + ((i11 + ((i10 + ((i9 + (this.sessionId.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        Long l5 = this.firstNonBaselineEventTimestamp;
        if (l5 == null) {
            i6 = 0;
        } else {
            i6 = l5.hashCode();
        }
        return hashCode + i6;
    }

    public final boolean isFirstPayload() {
        return this.isFirstPayload;
    }

    public final void setDuration(Long l5) {
        this.duration = l5;
    }

    public String toString() {
        return "PayloadMetadata(sessionId=" + this.sessionId + ", pageNum=" + this.pageNum + ", sequence=" + this.sequence + ", start=" + this.start + ", pageTimestamp=" + this.pageTimestamp + ", firstNonBaselineEventTimestamp=" + this.firstNonBaselineEventTimestamp + ')';
    }

    public final void updateDuration(long j) {
        long j5;
        long j9 = j - this.pageTimestamp;
        Long l5 = this.duration;
        if (l5 != null) {
            j5 = l5.longValue();
        } else {
            j5 = 0;
        }
        this.duration = Long.valueOf(Math.max(j5, j9 - this.start));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PayloadMetadata(String str, int i6, int i9, long j, long j5, Long l5, int i10, e eVar) {
        this(str, i6, i9, j, j5, (i10 & 32) != 0 ? null : l5);
    }
}
