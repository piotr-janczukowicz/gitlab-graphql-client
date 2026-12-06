package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProtectedEnvironmentApprovalRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProtectedEnvironmentApprovalRuleSelectorImpl
        implements GitLabProtectedEnvironmentApprovalRuleSelector {

    private final Cursor cursor;

    GitLabProtectedEnvironmentApprovalRuleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R accessLevel(
            final Function<GitLabAccessLevelSelector, R> selection) {
        return cursor.object("accessLevel", child -> selection.apply(new GitLabAccessLevelSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.object("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer requiredApprovals() {
        return cursor.scalar("requiredApprovals", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
