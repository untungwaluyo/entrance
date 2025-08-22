package com.microsoft.clarity.models.telemetry;

import java.util.NoSuchElementException;
import java.util.Objects;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import org.json.JSONObject;

public final class ErrorDetails {
    public static final Companion Companion = new Companion((e) null);
    private final ErrorType errorType;
    private final String message;
    private final String stackTrace;
    private final String timestamp;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final ErrorDetails fromJson(String str) {
            k.f(str, "jsonString");
            JSONObject jSONObject = new JSONObject(str);
            for (ErrorType errorType : ErrorType.values()) {
                if (errorType.ordinal() == jSONObject.getInt("errorType")) {
                    String string = jSONObject.getString("timestamp");
                    k.e(string, "json.getString(\"timestamp\")");
                    String optString = jSONObject.optString("message", "");
                    String optString2 = jSONObject.optString("stackTrace", "");
                    k.e(optString2, "json.optString(\"stackTrace\", \"\")");
                    return new ErrorDetails(errorType, string, optString, optString2);
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }

        private Companion() {
        }
    }

    public ErrorDetails(ErrorType errorType2, String str, String str2, String str3) {
        k.f(errorType2, "errorType");
        k.f(str, "timestamp");
        k.f(str3, "stackTrace");
        this.errorType = errorType2;
        this.timestamp = str;
        this.message = str2;
        this.stackTrace = str3;
    }

    public static /* synthetic */ ErrorDetails copy$default(ErrorDetails errorDetails, ErrorType errorType2, String str, String str2, String str3, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            errorType2 = errorDetails.errorType;
        }
        if ((i6 & 2) != 0) {
            str = errorDetails.timestamp;
        }
        if ((i6 & 4) != 0) {
            str2 = errorDetails.message;
        }
        if ((i6 & 8) != 0) {
            str3 = errorDetails.stackTrace;
        }
        return errorDetails.copy(errorType2, str, str2, str3);
    }

    public final ErrorType component1() {
        return this.errorType;
    }

    public final String component2() {
        return this.timestamp;
    }

    public final String component3() {
        return this.message;
    }

    public final String component4() {
        return this.stackTrace;
    }

    public final ErrorDetails copy(ErrorType errorType2, String str, String str2, String str3) {
        k.f(errorType2, "errorType");
        k.f(str, "timestamp");
        k.f(str3, "stackTrace");
        return new ErrorDetails(errorType2, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorDetails)) {
            return false;
        }
        ErrorDetails errorDetails = (ErrorDetails) obj;
        return this.errorType == errorDetails.errorType && k.a(this.timestamp, errorDetails.timestamp) && k.a(this.message, errorDetails.message) && k.a(this.stackTrace, errorDetails.stackTrace);
    }

    public final ErrorType getErrorType() {
        return this.errorType;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getStackTrace() {
        return this.stackTrace;
    }

    public final String getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.errorType, this.message, this.stackTrace});
    }

    public final String toJson() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorType", this.errorType.ordinal());
        jSONObject.put("timestamp", this.timestamp);
        jSONObject.put("message", this.message);
        jSONObject.put("stackTrace", this.stackTrace);
        String jSONObject2 = jSONObject.toString();
        k.e(jSONObject2, "json.toString()");
        return jSONObject2;
    }

    public String toString() {
        return "ErrorDetails(errorType=" + this.errorType + ", timestamp=" + this.timestamp + ", message=" + this.message + ", stackTrace=" + this.stackTrace + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ErrorDetails(ErrorType errorType2, String str, String str2, String str3, int i6, e eVar) {
        this(errorType2, str, (i6 & 4) != 0 ? "" : str2, (i6 & 8) != 0 ? "" : str3);
    }
}
