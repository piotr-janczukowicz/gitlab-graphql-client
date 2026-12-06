package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDescriptionVersionDiffFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDescriptionVersionDiffFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDescriptionVersionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabDescriptionVersionSelectorImpl implements GitLabDescriptionVersionSelector {

    private final Cursor cursor;

    GitLabDescriptionVersionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Deprecated(since = "15.7")
    @Override
    public @Nullable Boolean canDelete() {
        return cursor.scalar("canDelete", LeafType.BOOLEAN);
    }

    @Deprecated(since = "15.7")
    @Override
    public @Nullable String deletePath() {
        return cursor.scalar("deletePath", LeafType.STRING);
    }

    @Deprecated(since = "15.7")
    @Override
    public @Nullable Boolean deleted() {
        return cursor.scalar("deleted", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String diff(final GitLabDescriptionVersionDiffFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "diff", LeafType.STRING, Argument.of("versionId", "DescriptionVersionID", filter.versionId()));
    }

    @Override
    public @Nullable String diff() {
        return diff(GitLabDescriptionVersionDiffFilterBuilder.builder().build());
    }

    @Deprecated(since = "15.7")
    @Override
    public @Nullable String diffPath() {
        return cursor.scalar("diffPath", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }
}
