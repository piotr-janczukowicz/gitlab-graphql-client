package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSavedViewPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSavedViewSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMergeRequestSavedViewSelectorImpl implements GitLabMergeRequestSavedViewSelector {

    private final Cursor cursor;

    GitLabMergeRequestSavedViewSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabJson filters() {
        return cursor.requiredScalar("filters", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabMergeRequestSavedViewPermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabMergeRequestSavedViewPermissionsSelectorImpl(child)));
    }
}
