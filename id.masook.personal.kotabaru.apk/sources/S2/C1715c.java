package s2;

import x4.C1841c;

/* renamed from: s2.c  reason: case insensitive filesystem */
public enum C1715c implements C1841c {
    REASON_UNKNOWN(0),
    MESSAGE_TOO_OLD(1),
    CACHE_FULL(2),
    PAYLOAD_TOO_BIG(3),
    MAX_RETRIES_REACHED(4),
    INVALID_PAYLOD(5),
    SERVER_ERROR(6);
    

    /* renamed from: a  reason: collision with root package name */
    public final int f23205a;

    /* access modifiers changed from: public */
    C1715c(int i6) {
        this.f23205a = i6;
    }

    public final int getNumber() {
        return this.f23205a;
    }
}
