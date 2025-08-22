package io.sentry.protocol;

import V2.n;
import io.sentry.C1269y0;
import io.sentry.ILogger;
import io.sentry.V0;
import java.util.Map;

public final class DebugImage implements C1269y0 {
    public static final String JVM = "jvm";
    public static final String PROGUARD = "proguard";
    /* access modifiers changed from: private */
    public String arch;
    /* access modifiers changed from: private */
    public String codeFile;
    /* access modifiers changed from: private */
    public String codeId;
    /* access modifiers changed from: private */
    public String debugFile;
    /* access modifiers changed from: private */
    public String debugId;
    /* access modifiers changed from: private */
    public String imageAddr;
    /* access modifiers changed from: private */
    public Long imageSize;
    /* access modifiers changed from: private */
    public String type;
    private Map<String, Object> unknown;
    /* access modifiers changed from: private */
    public String uuid;

    public String getArch() {
        return this.arch;
    }

    public String getCodeFile() {
        return this.codeFile;
    }

    public String getCodeId() {
        return this.codeId;
    }

    public String getDebugFile() {
        return this.debugFile;
    }

    public String getDebugId() {
        return this.debugId;
    }

    public String getImageAddr() {
        return this.imageAddr;
    }

    public Long getImageSize() {
        return this.imageSize;
    }

    public String getType() {
        return this.type;
    }

    public Map<String, Object> getUnknown() {
        return this.unknown;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void serialize(V0 v0, ILogger iLogger) {
        n nVar = (n) v0;
        nVar.a();
        if (this.uuid != null) {
            nVar.p("uuid");
            nVar.H(this.uuid);
        }
        if (this.type != null) {
            nVar.p("type");
            nVar.H(this.type);
        }
        if (this.debugId != null) {
            nVar.p("debug_id");
            nVar.H(this.debugId);
        }
        if (this.debugFile != null) {
            nVar.p("debug_file");
            nVar.H(this.debugFile);
        }
        if (this.codeId != null) {
            nVar.p("code_id");
            nVar.H(this.codeId);
        }
        if (this.codeFile != null) {
            nVar.p("code_file");
            nVar.H(this.codeFile);
        }
        if (this.imageAddr != null) {
            nVar.p("image_addr");
            nVar.H(this.imageAddr);
        }
        if (this.imageSize != null) {
            nVar.p("image_size");
            nVar.G(this.imageSize);
        }
        if (this.arch != null) {
            nVar.p("arch");
            nVar.H(this.arch);
        }
        Map<String, Object> map = this.unknown;
        if (map != null) {
            for (String next : map.keySet()) {
                Object obj = this.unknown.get(next);
                nVar.p(next);
                nVar.E(iLogger, obj);
            }
        }
        nVar.f();
    }

    public void setArch(String str) {
        this.arch = str;
    }

    public void setCodeFile(String str) {
        this.codeFile = str;
    }

    public void setCodeId(String str) {
        this.codeId = str;
    }

    public void setDebugFile(String str) {
        this.debugFile = str;
    }

    public void setDebugId(String str) {
        this.debugId = str;
    }

    public void setImageAddr(String str) {
        this.imageAddr = str;
    }

    public void setImageSize(Long l5) {
        this.imageSize = l5;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUnknown(Map<String, Object> map) {
        this.unknown = map;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public void setImageSize(long j) {
        this.imageSize = Long.valueOf(j);
    }
}
