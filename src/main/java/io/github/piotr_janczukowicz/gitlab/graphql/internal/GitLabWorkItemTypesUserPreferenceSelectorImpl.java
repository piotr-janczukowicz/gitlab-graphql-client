package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypesUserPreferenceSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemTypesUserPreferenceSelectorImpl implements GitLabWorkItemTypesUserPreferenceSelector {

    private final Cursor cursor;

    GitLabWorkItemTypesUserPreferenceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabJson displaySettings() {
        return cursor.scalar("displaySettings", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public <R extends @Nullable Object> R namespace(final Function<GitLabNamespaceSelector, R> selection) {
        return cursor.requiredObject("namespace", child -> selection.apply(new GitLabNamespaceSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabWorkItemSort sort() {
        return cursor.scalar("sort", LeafType.ofEnum(GitLabWorkItemSort::of, GitLabWorkItemSort.CLOSED_AT_ASC));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R workItemType(
            final Function<GitLabWorkItemTypeSelector, R> selection) {
        return cursor.object("workItemType", child -> selection.apply(new GitLabWorkItemTypeSelectorImpl(child)));
    }
}
