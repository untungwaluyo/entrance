package com.microsoft.clarity.models.telemetry;

import A1.c;
import android.support.v4.media.session.h;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import org.json.JSONObject;

public final class ErrorReport {
    private final String errorType;
    private final String message;
    private final int pageNum;
    private final String projectId;
    private final String sessionId;
    private final int sourcePlatform;
    private final String stack;
    private final String timestamp;
    private final String userId;
    private final String version;

    public ErrorReport(String str, String str2, String str3, String str4, int i6, String str5, String str6, String str7, String str8, int i9) {
        k.f(str, "version");
        k.f(str2, "projectId");
        k.f(str3, "userId");
        k.f(str4, "sessionId");
        k.f(str5, "errorType");
        k.f(str7, "stack");
        k.f(str8, "timestamp");
        this.version = str;
        this.projectId = str2;
        this.userId = str3;
        this.sessionId = str4;
        this.pageNum = i6;
        this.errorType = str5;
        this.message = str6;
        this.stack = str7;
        this.timestamp = str8;
        this.sourcePlatform = i9;
    }

    public static /* synthetic */ ErrorReport copy$default(ErrorReport errorReport, String str, String str2, String str3, String str4, int i6, String str5, String str6, String str7, String str8, int i9, int i10, Object obj) {
        ErrorReport errorReport2 = errorReport;
        int i11 = i10;
        return errorReport.copy((i11 & 1) != 0 ? errorReport2.version : str, (i11 & 2) != 0 ? errorReport2.projectId : str2, (i11 & 4) != 0 ? errorReport2.userId : str3, (i11 & 8) != 0 ? errorReport2.sessionId : str4, (i11 & 16) != 0 ? errorReport2.pageNum : i6, (i11 & 32) != 0 ? errorReport2.errorType : str5, (i11 & 64) != 0 ? errorReport2.message : str6, (i11 & 128) != 0 ? errorReport2.stack : str7, (i11 & 256) != 0 ? errorReport2.timestamp : str8, (i11 & 512) != 0 ? errorReport2.sourcePlatform : i9);
    }

    public final String component1() {
        return this.version;
    }

    public final int component10() {
        return this.sourcePlatform;
    }

    public final String component2() {
        return this.projectId;
    }

    public final String component3() {
        return this.userId;
    }

    public final String component4() {
        return this.sessionId;
    }

    public final int component5() {
        return this.pageNum;
    }

    public final String component6() {
        return this.errorType;
    }

    public final String component7() {
        return this.message;
    }

    public final String component8() {
        return this.stack;
    }

    public final String component9() {
        return this.timestamp;
    }

    public final ErrorReport copy(String str, String str2, String str3, String str4, int i6, String str5, String str6, String str7, String str8, int i9) {
        k.f(str, "version");
        k.f(str2, "projectId");
        k.f(str3, "userId");
        String str9 = str4;
        k.f(str9, "sessionId");
        String str10 = str5;
        k.f(str10, "errorType");
        String str11 = str7;
        k.f(str11, "stack");
        String str12 = str8;
        k.f(str12, "timestamp");
        return new ErrorReport(str, str2, str3, str9, i6, str10, str6, str11, str12, i9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorReport)) {
            return false;
        }
        ErrorReport errorReport = (ErrorReport) obj;
        return k.a(this.version, errorReport.version) && k.a(this.projectId, errorReport.projectId) && k.a(this.userId, errorReport.userId) && k.a(this.sessionId, errorReport.sessionId) && this.pageNum == errorReport.pageNum && k.a(this.errorType, errorReport.errorType) && k.a(this.message, errorReport.message) && k.a(this.stack, errorReport.stack) && k.a(this.timestamp, errorReport.timestamp) && this.sourcePlatform == errorReport.sourcePlatform;
    }

    public final String getErrorType() {
        return this.errorType;
    }

    public final String getMessage() {
        return this.message;
    }

    public final int getPageNum() {
        return this.pageNum;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final int getSourcePlatform() {
        return this.sourcePlatform;
    }

    public final String getStack() {
        return this.stack;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int i6;
        int d9 = c.d(this.sessionId, c.d(this.userId, c.d(this.projectId, this.version.hashCode() * 31, 31), 31), 31);
        int d10 = c.d(this.errorType, (this.pageNum + d9) * 31, 31);
        String str = this.message;
        if (str == null) {
            i6 = 0;
        } else {
            i6 = str.hashCode();
        }
        return this.sourcePlatform + c.d(this.timestamp, c.d(this.stack, (d10 + i6) * 31, 31), 31);
    }

    public final String toJson() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("v", this.version);
        jSONObject.put("p", this.projectId);
        jSONObject.put("u", this.userId);
        jSONObject.put("s", this.sessionId);
        jSONObject.put("n", this.pageNum);
        jSONObject.put("t", this.errorType);
        jSONObject.put("m", this.message);
        jSONObject.put("e", this.stack);
        jSONObject.put("i", this.timestamp);
        jSONObject.put("f", this.sourcePlatform);
        String jSONObject2 = jSONObject.toString();
        k.e(jSONObject2, "json.toString()");
        return jSONObject2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ErrorReport(version=");
        sb.append(this.version);
        sb.append(", projectId=");
        sb.append(this.projectId);
        sb.append(", userId=");
        sb.append(this.userId);
        sb.append(", sessionId=");
        sb.append(this.sessionId);
        sb.append(", pageNum=");
        sb.append(this.pageNum);
        sb.append(", errorType=");
        sb.append(this.errorType);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", stack=");
        sb.append(this.stack);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", sourcePlatform=");
        return h.o(sb, this.sourcePlatform, ')');
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ErrorReport(String str, String str2, String str3, String str4, int i6, String str5, String str6, String str7, String str8, int i9, int i10, e eVar) {
        this(str, str2, str3, str4, i6, str5, str6, str7, str8, (i10 & 512) != 0 ? 1 : i9);
    }
}
