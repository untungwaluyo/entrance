package l1;

import java.util.List;

/* renamed from: l1.b  reason: case insensitive filesystem */
public interface C1389b {
    List<String> getDependentWorkIds(String str);

    List<String> getPrerequisites(String str);

    boolean hasCompletedAllPrerequisites(String str);

    boolean hasDependents(String str);

    void insertDependency(C1388a aVar);
}
