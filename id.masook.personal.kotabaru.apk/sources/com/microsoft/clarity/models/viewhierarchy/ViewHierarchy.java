package com.microsoft.clarity.models.viewhierarchy;

import I7.s;
import com.google.protobuf.C0656b0;
import com.microsoft.clarity.models.IProtoModel;
import com.microsoft.clarity.models.observers.ScreenMetadata;
import com.microsoft.clarity.protomodels.mutationpayload.MutationPayload$ViewHierarchy;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class ViewHierarchy implements IProtoModel<MutationPayload$ViewHierarchy> {
    private final transient EditTextInfo focusedEditTextInfo;
    private final transient Set<Integer> maskedViewRenderNodeIds;
    private final transient ViewNode root;
    private final transient ScreenMetadata screenMetadata;
    private final long timestamp;
    private final transient Set<Integer> unmaskedViewRenderNodeIds;
    private final Set<String> visibleFragments;
    private final transient List<WebViewData> webViewsData;

    public ViewHierarchy(long j, ViewNode viewNode, Set<String> set, ScreenMetadata screenMetadata2, List<WebViewData> list, Set<Integer> set2, Set<Integer> set3, EditTextInfo editTextInfo) {
        k.f(viewNode, "root");
        k.f(set, "visibleFragments");
        k.f(list, "webViewsData");
        k.f(set2, "maskedViewRenderNodeIds");
        k.f(set3, "unmaskedViewRenderNodeIds");
        this.timestamp = j;
        this.root = viewNode;
        this.visibleFragments = set;
        this.screenMetadata = screenMetadata2;
        this.webViewsData = list;
        this.maskedViewRenderNodeIds = set2;
        this.unmaskedViewRenderNodeIds = set3;
        this.focusedEditTextInfo = editTextInfo;
    }

    public final EditTextInfo getFocusedEditTextInfo() {
        return this.focusedEditTextInfo;
    }

    public final Set<Integer> getMaskedViewRenderNodeIds() {
        return this.maskedViewRenderNodeIds;
    }

    public final ViewNode getRoot() {
        return this.root;
    }

    public final ScreenMetadata getScreenMetadata() {
        return this.screenMetadata;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final Set<Integer> getUnmaskedViewRenderNodeIds() {
        return this.unmaskedViewRenderNodeIds;
    }

    public final Set<String> getVisibleFragments() {
        return this.visibleFragments;
    }

    public final List<WebViewData> getWebViewsData() {
        return this.webViewsData;
    }

    public MutationPayload$ViewHierarchy toProtobufInstance() {
        C0656b0 build = MutationPayload$ViewHierarchy.newBuilder().a(this.root.toProtobufInstance()).a((double) this.timestamp).a((Iterable) this.visibleFragments).build();
        k.e(build, "newBuilder()\n           …nts)\n            .build()");
        return (MutationPayload$ViewHierarchy) build;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ViewHierarchy(long j, ViewNode viewNode, Set set, ScreenMetadata screenMetadata2, List list, Set set2, Set set3, EditTextInfo editTextInfo, int i6, e eVar) {
        this(j, viewNode, set, (i6 & 8) != 0 ? null : screenMetadata2, (i6 & 16) != 0 ? s.f2836a : list, set2, set3, editTextInfo);
    }
}
