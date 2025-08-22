package com.microsoft.clarity.models.ingest.analytics;

import V3.b;
import com.microsoft.clarity.models.ingest.EventType;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.q.c;
import d8.s;
import java.security.MessageDigest;
import kotlin.jvm.internal.k;
import v7.C1806a;

public final class ClickEvent extends AnalyticsEvent {
    private final float absX;
    private final float absY;
    private String nodeSelector;
    private boolean reaction;
    private int relativeX;
    private int relativeY;
    private final long rootViewUniqueDrawingId;
    private String text;
    private final EventType type = EventType.Click;
    private int viewId;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ClickEvent(long j, ScreenMetadata screenMetadata, float f9, float f10, long j5) {
        super(j, screenMetadata);
        k.f(screenMetadata, "screenMetadata");
        this.absX = f9;
        this.absY = f10;
        this.rootViewUniqueDrawingId = j5;
    }

    private final String getNodeHashSelector() {
        char c9;
        String str = this.nodeSelector;
        if (str == null) {
            return null;
        }
        MessageDigest messageDigest = c.f15410a;
        int i6 = 0;
        int u9 = b.u(0, str.length() - 1, 2);
        char c10 = 5381;
        if (u9 >= 0) {
            char c11 = 5381;
            while (true) {
                c10 = ((c10 << 5) + c10) ^ str.charAt(i6);
                int i9 = i6 + 1;
                if (i9 < str.length()) {
                    c11 = ((c11 << 5) + c11) ^ str.charAt(i9);
                }
                if (i6 == u9) {
                    break;
                }
                i6 += 2;
            }
            c9 = c10;
            c10 = c11;
        } else {
            c9 = 5381;
        }
        long abs = Math.abs((((long) c10) * ((long) 11579)) + ((long) c9));
        C1806a.a(36);
        String l5 = Long.toString(abs, 36);
        k.e(l5, "toString(this, checkRadix(radix))");
        return l5;
    }

    public final float getAbsX() {
        return this.absX;
    }

    public final float getAbsY() {
        return this.absY;
    }

    public final String getNodeSelector() {
        return this.nodeSelector;
    }

    public final boolean getReaction() {
        return this.reaction;
    }

    public final int getRelativeX() {
        return this.relativeX;
    }

    public final int getRelativeY() {
        return this.relativeY;
    }

    public final long getRootViewUniqueDrawingId() {
        return this.rootViewUniqueDrawingId;
    }

    public final String getText() {
        return this.text;
    }

    public EventType getType() {
        return this.type;
    }

    public final int getViewId() {
        return this.viewId;
    }

    public String serialize(long j) {
        int i6 = this.viewId;
        if (i6 == -1) {
            i6 = 0;
        }
        C1806a.a(36);
        String num = Integer.toString(i6, 36);
        k.e(num, "toString(this, checkRadix(radix))");
        StringBuilder sb = new StringBuilder("[");
        sb.append(relativeTimestamp(j));
        sb.append(',');
        sb.append(getType().getCustomOrdinal());
        sb.append(',');
        sb.append(i6);
        sb.append(',');
        sb.append(StrictMath.round(this.absX));
        sb.append(',');
        sb.append(StrictMath.round(this.absY));
        sb.append(',');
        sb.append(this.relativeX);
        sb.append(',');
        sb.append(this.relativeY);
        sb.append(",0,");
        sb.append(this.reaction ? 1 : 0);
        sb.append(",0,\"");
        String str = this.text;
        if (str == null) {
            str = "";
        }
        sb.append(s.y(s.y(s.y(s.y(str, "\\", "\\\\"), "\"", "\\\""), "\r\n", " "), "\n", " "));
        sb.append("\",null,\"");
        sb.append(num);
        sb.append('.');
        return A1.c.n(sb, getNodeHashSelector(), "\"]");
    }

    public final void setNodeSelector(String str) {
        this.nodeSelector = str;
    }

    public final void setReaction(boolean z9) {
        this.reaction = z9;
    }

    public final void setRelativeX(int i6) {
        this.relativeX = i6;
    }

    public final void setRelativeY(int i6) {
        this.relativeY = i6;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setViewId(int i6) {
        this.viewId = i6;
    }

    public String toString() {
        return serialize(0);
    }
}
