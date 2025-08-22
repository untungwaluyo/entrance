package com.microsoft.clarity.models.repositories;

import com.microsoft.clarity.models.AssetType;
import kotlin.jvm.internal.e;
import kotlin.jvm.internal.k;

public final class WebRepositoryAsset extends RepositoryAsset {
    private final String version;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WebRepositoryAsset(String str, String str2, String str3, int i6, e eVar) {
        this(str, str2, (i6 & 4) != 0 ? "all" : str3);
    }

    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WebRepositoryAsset(String str, String str2, String str3) {
        super(AssetType.Web, str, str2);
        k.f(str, "id");
        k.f(str2, "repositoryPath");
        k.f(str3, "version");
        this.version = str3;
    }
}
