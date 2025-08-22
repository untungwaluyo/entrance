package com.microsoft.clarity;

import H7.m;
import V7.a;
import V7.p;
import com.microsoft.clarity.a.C0714a;
import com.microsoft.clarity.a.C0715b;
import com.microsoft.clarity.a.C0716c;
import com.microsoft.clarity.a.C0717d;
import com.microsoft.clarity.models.ApplicationFramework;
import com.microsoft.clarity.models.LogLevel;
import com.microsoft.clarity.q.l;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import v7.C1806a;

public final class ClarityConfig {
    /* access modifiers changed from: private */
    public ApplicationFramework applicationFramework;
    /* access modifiers changed from: private */
    public p customSignalsCallback;
    private boolean frozen;
    /* access modifiers changed from: private */
    public LogLevel logLevel;
    private final String projectId;
    /* access modifiers changed from: private */
    public String userId;

    public ClarityConfig(String str, String str2, LogLevel logLevel2, ApplicationFramework applicationFramework2, p pVar) {
        k.f(str, "projectId");
        k.f(logLevel2, "logLevel");
        k.f(applicationFramework2, "applicationFramework");
        this.projectId = str;
        this.userId = str2;
        this.logLevel = logLevel2;
        this.applicationFramework = applicationFramework2;
        this.customSignalsCallback = pVar;
    }

    private final void setProperty(a aVar) {
        if (this.frozen) {
            l.c("Clarity config cannot be modified after initialization.");
        } else {
            aVar.invoke();
        }
    }

    public final void freeze$sdk_prodRelease() {
        this.frozen = true;
    }

    public final ApplicationFramework getApplicationFramework() {
        return this.applicationFramework;
    }

    public final p getCustomSignalsCallback() {
        return this.customSignalsCallback;
    }

    public final LogLevel getLogLevel() {
        return this.logLevel;
    }

    public final String getProjectId() {
        return this.projectId;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final boolean isCordova$sdk_prodRelease() {
        if (this.applicationFramework == ApplicationFramework.Cordova) {
            return true;
        }
        return false;
    }

    public final boolean isIonic$sdk_prodRelease() {
        if (this.applicationFramework == ApplicationFramework.Ionic) {
            return true;
        }
        return false;
    }

    public final boolean isReactNative$sdk_prodRelease() {
        if (this.applicationFramework == ApplicationFramework.ReactNative) {
            return true;
        }
        return false;
    }

    public final boolean isValidUserId$sdk_prodRelease() {
        String str;
        int i6;
        String str2 = this.userId;
        if (str2 != null && (!d8.l.N(str2)) && (str = this.userId) != null) {
            int i9 = 0;
            while (true) {
                if (i9 >= str.length()) {
                    String str3 = this.userId;
                    m mVar = null;
                    if (str3 != null) {
                        C1806a.a(36);
                        int length = str3.length();
                        if (length != 0) {
                            char charAt = str3.charAt(0);
                            if (k.i(charAt, 48) >= 0) {
                                i6 = 0;
                            } else if (length != 1 && charAt == '+') {
                                i6 = 1;
                            }
                            int i10 = 0;
                            int i11 = 119304647;
                            while (true) {
                                if (i6 >= length) {
                                    mVar = new m(i10);
                                    break;
                                }
                                int digit = Character.digit(str3.charAt(i6), 36);
                                if (digit < 0) {
                                    break;
                                }
                                int i12 = i10 ^ Integer.MIN_VALUE;
                                if (Integer.compare(i12, i11 ^ Integer.MIN_VALUE) > 0) {
                                    if (i11 != 119304647) {
                                        break;
                                    }
                                    i11 = (int) ((((long) -1) & 4294967295L) / (((long) 36) & 4294967295L));
                                    if (Integer.compare(i12, i11 ^ Integer.MIN_VALUE) > 0) {
                                        break;
                                    }
                                }
                                int i13 = i10 * 36;
                                int i14 = i13 + digit;
                                if (Integer.compare(i14 ^ Integer.MIN_VALUE, i13 ^ Integer.MIN_VALUE) < 0) {
                                    break;
                                }
                                i6++;
                                i10 = i14;
                            }
                        }
                    }
                    if (mVar != null) {
                        return true;
                    }
                } else if (Character.isUpperCase(str.charAt(i9))) {
                    break;
                } else {
                    i9++;
                }
            }
        }
        return false;
    }

    public final void setApplicationFramework(ApplicationFramework applicationFramework2) {
        k.f(applicationFramework2, "value");
        setProperty(new C0714a(this, applicationFramework2));
    }

    public final void setCustomSignalsCallback(p pVar) {
        setProperty(new C0715b(this, pVar));
    }

    public final void setLogLevel(LogLevel logLevel2) {
        k.f(logLevel2, "value");
        setProperty(new C0716c(this, logLevel2));
    }

    public final void setUserId(String str) {
        setProperty(new C0717d(this, str));
    }

    public String toString() {
        return "[ProjectId: " + this.projectId + ", UserId: " + this.userId + ", LogLevel: " + this.logLevel + ", ApplicationFramework: " + this.applicationFramework + ", ]";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ClarityConfig(String str, String str2, LogLevel logLevel2, ApplicationFramework applicationFramework2, p pVar, int i6, e eVar) {
        this(str, (i6 & 2) != 0 ? null : str2, (i6 & 4) != 0 ? LogLevel.None : logLevel2, (i6 & 8) != 0 ? ApplicationFramework.Native : applicationFramework2, (i6 & 16) != 0 ? null : pVar);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ClarityConfig(String str) {
        this(str, (String) null, (LogLevel) null, (ApplicationFramework) null, (p) null, 28, (e) null);
        k.f(str, "projectId");
    }
}
