package com.microsoft.clarity.models.repositories;

import com.microsoft.clarity.models.AssetType;
import kotlin.jvm.internal.k;

public final class TypefaceRepositoryAsset extends RepositoryAsset {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TypefaceRepositoryAsset(String str, String str2) {
        super(AssetType.Typeface, str, str2);
        k.f(str, "id");
        k.f(str2, "repositoryPath");
    }
}
