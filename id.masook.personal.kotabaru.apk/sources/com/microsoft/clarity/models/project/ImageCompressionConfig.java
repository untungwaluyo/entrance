package com.microsoft.clarity.models.project;

import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import org.json.JSONObject;

public final class ImageCompressionConfig {
    public static final Companion Companion = new Companion((e) null);
    private final ImageCompressionFormat format;
    private final int quality;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public final ImageCompressionConfig fromJson(String str) {
            k.f(str, "jsonString");
            JSONObject jSONObject = new JSONObject(str);
            return new ImageCompressionConfig(ImageCompressionFormat.Companion.fromInt(jSONObject.getInt("format")), jSONObject.getInt("quality"));
        }

        private Companion() {
        }
    }

    public ImageCompressionConfig(ImageCompressionFormat imageCompressionFormat, int i6) {
        k.f(imageCompressionFormat, "format");
        this.format = imageCompressionFormat;
        this.quality = i6;
    }

    public final ImageCompressionFormat getFormat() {
        return this.format;
    }

    public final int getQuality() {
        return this.quality;
    }
}
