package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyStoreTriggerSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPolicyStoreTriggerSelectorImpl implements GitLabPolicyStoreTriggerSelector {

    private final Cursor cursor;

    GitLabPolicyStoreTriggerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> availableRoles(
            final Function<GitLabPolicyStoreRoleSelector, R> selection) {
        return cursor.requiredList(
                "availableRoles", child -> selection.apply(new GitLabPolicyStoreRoleSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String kind() {
        return cursor.requiredScalar("kind", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }
}
