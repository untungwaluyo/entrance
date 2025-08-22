package com.microsoft.clarity.models.ingest;

import android.support.v4.media.session.h;
import kotlin.jvm.internal.k;
import org.json.JSONObject;

public final class AssetCheck {
    private final String hash;
    private final String path;
    private final int type;
    private final String version;

    public AssetCheck(String str, String str2, String str3, int i6) {
        this.hash = str;
        this.path = str2;
        this.version = str3;
        this.type = i6;
    }

    public static /* synthetic */ AssetCheck copy$default(AssetCheck assetCheck, String str, String str2, String str3, int i6, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = assetCheck.hash;
        }
        if ((i9 & 2) != 0) {
            str2 = assetCheck.path;
        }
        if ((i9 & 4) != 0) {
            str3 = assetCheck.version;
        }
        if ((i9 & 8) != 0) {
            i6 = assetCheck.type;
        }
        return assetCheck.copy(str, str2, str3, i6);
    }

    public final String component1() {
        return this.hash;
    }

    public final String component2() {
        return this.path;
    }

    public final String component3() {
        return this.version;
    }

    public final int component4() {
        return this.type;
    }

    public final AssetCheck copy(String str, String str2, String str3, int i6) {
        return new AssetCheck(str, str2, str3, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AssetCheck)) {
            return false;
        }
        AssetCheck assetCheck = (AssetCheck) obj;
        return k.a(this.hash, assetCheck.hash) && k.a(this.path, assetCheck.path) && k.a(this.version, assetCheck.version) && this.type == assetCheck.type;
    }

    public final String getHash() {
        return this.hash;
    }

    public final String getPath() {
        return this.path;
    }

    public final int getType() {
        return this.type;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        String str = this.hash;
        int i6 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.path;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.version;
        if (str3 != null) {
            i6 = str3.hashCode();
        }
        return this.type + ((hashCode2 + i6) * 31);
    }

    public final String toJson() {
        String jSONObject = toJsonObject().toString();
        k.e(jSONObject, "toJsonObject().toString()");
        return jSONObject;
    }

    public final JSONObject toJsonObject() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("hash", this.hash);
        jSONObject.put("path", this.path);
        jSONObject.put("version", this.version);
        jSONObject.put("type", this.type);
        return jSONObject;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AssetCheck(hash=");
        sb.append(this.hash);
        sb.append(", path=");
        sb.append(this.path);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", type=");
        return h.o(sb, this.type, ')');
    }
}
