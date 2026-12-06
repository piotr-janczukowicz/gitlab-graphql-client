package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberAccessLevelName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyApprovalGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyApproversTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabPolicyApproversTypeSelectorImpl implements GitLabPolicyApproversTypeSelector {

    private final Cursor cursor;

    GitLabPolicyApproversTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> allGroups(
            final Function<GitLabPolicyApprovalGroupSelector, R> selection) {
        return cursor.list("allGroups", child -> selection.apply(new GitLabPolicyApprovalGroupSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> customRoles(final Function<GitLabMemberRoleSelector, R> selection) {
        return cursor.list("customRoles", child -> selection.apply(new GitLabMemberRoleSelectorImpl(child)));
    }

    @Override
    public List<GitLabMemberAccessLevelName> roles() {
        return cursor.scalarList(
                "roles", LeafType.ofEnum(GitLabMemberAccessLevelName::of, GitLabMemberAccessLevelName.GUEST));
    }

    @Override
    public <R extends @Nullable Object> List<R> users(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.list("users", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
