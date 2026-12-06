package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyLinkMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageDependencyLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageDependencySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackageDependencyType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPackageDependencyLinkSelectorImpl implements GitLabPackageDependencyLinkSelector {

    private final Cursor cursor;

    GitLabPackageDependencyLinkSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dependency(
            final Function<GitLabPackageDependencySelector, R> selection) {
        return cursor.object("dependency", child -> selection.apply(new GitLabPackageDependencySelectorImpl(child)));
    }

    @Override
    public GitLabPackageDependencyType dependencyType() {
        return cursor.requiredScalar(
                "dependencyType",
                LeafType.ofEnum(GitLabPackageDependencyType::of, GitLabPackageDependencyType.DEPENDENCIES));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R metadata(
            final Function<GitLabDependencyLinkMetadataSelector, R> selection) {
        return cursor.object("metadata", child -> selection.apply(new GitLabDependencyLinkMetadataSelectorImpl(child)));
    }
}
