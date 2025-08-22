package com.microsoft.clarity.models;

import android.support.v4.media.session.h;
import com.microsoft.clarity.models.SessionMetadata;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import org.json.JSONObject;

public final class PageMetadata {
    public static final Companion Companion = new Companion((e) null);
    private final int pageNum;
    private final SessionMetadata sessionMetadata;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final PageMetadata fromJson(String str) {
            k.f(str, "jsoString");
            JSONObject jSONObject = new JSONObject(str);
            SessionMetadata.Companion companion = SessionMetadata.Companion;
            String string = jSONObject.getString("sessionMetadata");
            k.e(string, "json.getString(\"sessionMetadata\")");
            return new PageMetadata(companion.fromJson(string), jSONObject.getInt("pageNum"));
        }

        private Companion() {
        }
    }

    public PageMetadata(SessionMetadata sessionMetadata2, int i6) {
        k.f(sessionMetadata2, "sessionMetadata");
        this.sessionMetadata = sessionMetadata2;
        this.pageNum = i6;
    }

    public static /* synthetic */ PageMetadata copy$default(PageMetadata pageMetadata, SessionMetadata sessionMetadata2, int i6, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            sessionMetadata2 = pageMetadata.sessionMetadata;
        }
        if ((i9 & 2) != 0) {
            i6 = pageMetadata.pageNum;
        }
        return pageMetadata.copy(sessionMetadata2, i6);
    }

    public final SessionMetadata component1() {
        return this.sessionMetadata;
    }

    public final int component2() {
        return this.pageNum;
    }

    public final PageMetadata copy(SessionMetadata sessionMetadata2, int i6) {
        k.f(sessionMetadata2, "sessionMetadata");
        return new PageMetadata(sessionMetadata2, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageMetadata)) {
            return false;
        }
        PageMetadata pageMetadata = (PageMetadata) obj;
        return k.a(this.sessionMetadata, pageMetadata.sessionMetadata) && this.pageNum == pageMetadata.pageNum;
    }

    public final int getPageNum() {
        return this.pageNum;
    }

    public final SessionMetadata getSessionMetadata() {
        return this.sessionMetadata;
    }

    public int hashCode() {
        return this.pageNum + (this.sessionMetadata.hashCode() * 31);
    }

    public final String toJson() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sessionMetadata", this.sessionMetadata.toJson());
        jSONObject.put("pageNum", this.pageNum);
        String jSONObject2 = jSONObject.toString();
        k.e(jSONObject2, "json.toString()");
        return jSONObject2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PageMetadata(sessionMetadata=");
        sb.append(this.sessionMetadata);
        sb.append(", pageNum=");
        return h.o(sb, this.pageNum, ')');
    }
}
