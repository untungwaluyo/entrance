package com.microsoft.clarity.models.observers;

import V7.a;
import kotlin.jvm.internal.l;
import org.json.JSONArray;

public final class SerializedWebViewEvent$json$2 extends l implements a {
    final /* synthetic */ SerializedWebViewEvent this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SerializedWebViewEvent$json$2(SerializedWebViewEvent serializedWebViewEvent) {
        super(0);
        this.this$0 = serializedWebViewEvent;
    }

    public final JSONArray invoke() {
        return new JSONArray(this.this$0.getData());
    }
}
