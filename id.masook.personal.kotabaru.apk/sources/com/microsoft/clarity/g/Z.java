package com.microsoft.clarity.g;

import H7.r;
import V7.a;
import com.microsoft.clarity.models.PageMetadata;
import com.microsoft.clarity.models.SessionMetadata;
import com.microsoft.clarity.models.telemetry.ErrorDetails;
import com.microsoft.clarity.models.telemetry.ErrorReport;
import com.microsoft.clarity.o.f;
import com.microsoft.clarity.o.h;
import com.microsoft.clarity.q.s;
import com.microsoft.clarity.q.v;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.l;

public final class Z extends l implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b0 f14799a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ErrorDetails f14800b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PageMetadata f14801c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Z(b0 b0Var, ErrorDetails errorDetails, PageMetadata pageMetadata) {
        super(0);
        this.f14799a = b0Var;
        this.f14800b = errorDetails;
        this.f14801c = pageMetadata;
    }

    public final Object invoke() {
        ErrorDetails errorDetails;
        b0 b0Var = this.f14799a;
        h hVar = b0Var.f14814c;
        String str = b0Var.f14812a;
        ErrorDetails errorDetails2 = this.f14800b;
        PageMetadata pageMetadata = this.f14801c;
        if (pageMetadata == null) {
            SessionMetadata sessionMetadata = r3;
            errorDetails = errorDetails2;
            SessionMetadata sessionMetadata2 = new SessionMetadata("3.4.1", str, "DUMMY", "DUMMY", System.currentTimeMillis(), 1, false, "https://www.clarity.ms/eus2/", (Long) null, 256, (e) null);
            pageMetadata = new PageMetadata(sessionMetadata, 0);
        } else {
            errorDetails = errorDetails2;
        }
        hVar.getClass();
        k.f(str, "projectId");
        k.f(errorDetails, "errorDetails");
        if (hVar.f15257a != null) {
            boolean z9 = v.a(new f(hVar, new ErrorReport(pageMetadata.getSessionMetadata().getVersion(), pageMetadata.getSessionMetadata().getProjectId(), pageMetadata.getSessionMetadata().getUserId(), pageMetadata.getSessionMetadata().getSessionId(), pageMetadata.getPageNum(), errorDetails.getErrorType().name(), errorDetails.getMessage(), errorDetails.getStackTrace(), errorDetails.getTimestamp(), 0, 512, (e) null))) instanceof s;
        }
        return r.f2055a;
    }
}
