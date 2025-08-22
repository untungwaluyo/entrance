package com.microsoft.clarity.models.ingest;

import d8.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONObject;

public final class PayloadUploadResponse {
    public static final Companion Companion = new Companion((e) null);
    private final PayloadUploadResponseData data;
    private final boolean successful;

    public static final class Companion {
        public /* synthetic */ Companion(e eVar) {
            this();
        }

        public static /* synthetic */ PayloadUploadResponse create$default(Companion companion, int i6, String str, int i9, Object obj) {
            if ((i9 & 2) != 0) {
                str = null;
            }
            return companion.create(i6, str);
        }

        public final PayloadUploadResponse create(int i6, String str) {
            boolean z9;
            PayloadUploadResponseData payloadUploadResponseData;
            boolean z10 = false;
            if (i6 == 200) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (200 <= i6 && i6 < 300) {
                z10 = true;
            }
            if (z9) {
                payloadUploadResponseData = PayloadUploadResponseData.Companion.tryCreate(str);
            } else {
                payloadUploadResponseData = null;
            }
            return new PayloadUploadResponse(z10, payloadUploadResponseData, (e) null);
        }

        private Companion() {
        }
    }

    public static final class PayloadUploadResponseData {
        public static final Companion Companion = new Companion((e) null);
        private final List<PayloadUploadResponseSignal> signals;

        public static final class Companion {
            public /* synthetic */ Companion(e eVar) {
                this();
            }

            public final PayloadUploadResponseData tryCreate(String str) {
                String str2;
                if (str == null || l.N(str)) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                for (String X2 : l.X(str, new String[]{"\n"}, 6)) {
                    List X7 = l.X(X2, new String[]{" "}, 6);
                    if (X7.size() == 2) {
                        if (k.a(X7.get(0), "SIGNAL")) {
                            JSONArray jSONArray = new JSONArray((String) X7.get(1));
                            int length = jSONArray.length();
                            for (int i6 = 0; i6 < length; i6++) {
                                JSONObject optJSONObject = jSONArray.optJSONObject(i6);
                                if (optJSONObject != null && optJSONObject.has("type")) {
                                    String string = optJSONObject.getString("type");
                                    k.e(string, "signalJson.getString(\"type\")");
                                    if (optJSONObject.has("value")) {
                                        str2 = optJSONObject.getString("value");
                                    } else {
                                        str2 = null;
                                    }
                                    arrayList.add(new PayloadUploadResponseSignal(string, str2));
                                }
                            }
                        }
                    }
                }
                return new PayloadUploadResponseData(arrayList, (e) null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ PayloadUploadResponseData(List list, e eVar) {
            this(list);
        }

        public final List<PayloadUploadResponseSignal> getSignals() {
            return this.signals;
        }

        private PayloadUploadResponseData(List<PayloadUploadResponseSignal> list) {
            this.signals = list;
        }
    }

    public static final class PayloadUploadResponseSignal {
        private final String type;
        private final String value;

        public PayloadUploadResponseSignal(String str, String str2) {
            k.f(str, "type");
            this.type = str;
            this.value = str2;
        }

        public final String getType() {
            return this.type;
        }

        public final String getValue() {
            return this.value;
        }
    }

    public /* synthetic */ PayloadUploadResponse(boolean z9, PayloadUploadResponseData payloadUploadResponseData, e eVar) {
        this(z9, payloadUploadResponseData);
    }

    public final PayloadUploadResponseData getData() {
        return this.data;
    }

    public final boolean getSuccessful() {
        return this.successful;
    }

    private PayloadUploadResponse(boolean z9, PayloadUploadResponseData payloadUploadResponseData) {
        this.successful = z9;
        this.data = payloadUploadResponseData;
    }
}
