package com.microsoft.clarity.models.repositories;

import com.microsoft.clarity.models.AssetType;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import kotlin.jvm.internal.k;

public class RepositoryAsset {

    /* renamed from: id  reason: collision with root package name */
    private final String f15229id;
    private final String repositoryPath;
    private final AssetType type;

    public RepositoryAsset(AssetType assetType, String str, String str2) {
        k.f(assetType, "type");
        k.f(str, "id");
        k.f(str2, "repositoryPath");
        this.type = assetType;
        this.f15229id = str;
        this.repositoryPath = str2;
    }

    public final String getId() {
        return this.f15229id;
    }

    public final String getRepositoryPath() {
        return this.repositoryPath;
    }

    public final AssetType getType() {
        return this.type;
    }

    public void writeContentToStream(OutputStream outputStream) {
        k.f(outputStream, "output");
        Files.copy(Paths.get(this.repositoryPath, new String[0]), outputStream);
    }
}
