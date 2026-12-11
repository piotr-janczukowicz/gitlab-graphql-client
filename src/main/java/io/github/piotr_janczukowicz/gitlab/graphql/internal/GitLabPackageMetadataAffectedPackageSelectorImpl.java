package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageMetadataAffectedPackageSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabPackageMetadataAffectedPackageSelectorImpl implements GitLabPackageMetadataAffectedPackageSelector {

    private final Cursor cursor;

    GitLabPackageMetadataAffectedPackageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String affectedRange() {
        return cursor.requiredScalar("affectedRange", LeafType.STRING);
    }

    @Override
    public @Nullable String distroVersion() {
        return cursor.scalar("distroVersion", LeafType.STRING);
    }

    @Override
    public List<String> fixedVersions() {
        return cursor.scalarList("fixedVersions", LeafType.STRING);
    }

    @Override
    public String packageName() {
        return cursor.requiredScalar("packageName", LeafType.STRING);
    }

    @Override
    public String purlType() {
        return cursor.requiredScalar("purlType", LeafType.STRING);
    }

    @Override
    public @Nullable String solution() {
        return cursor.scalar("solution", LeafType.STRING);
    }
}
