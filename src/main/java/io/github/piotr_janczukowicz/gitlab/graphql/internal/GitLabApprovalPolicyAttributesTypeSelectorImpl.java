package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalPolicyAttributesTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberAccessLevelName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyApprovalGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyApproversTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyEnforcementType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabApprovalPolicyAttributesTypeSelectorImpl implements GitLabApprovalPolicyAttributesTypeSelector {

    private final Cursor cursor;

    GitLabApprovalPolicyAttributesTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> actionApprovers(
            final Function<GitLabPolicyApproversTypeSelector, R> selection) {
        return cursor.list(
                "actionApprovers", child -> selection.apply(new GitLabPolicyApproversTypeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> allGroupApprovers(
            final Function<GitLabPolicyApprovalGroupSelector, R> selection) {
        return cursor.list(
                "allGroupApprovers", child -> selection.apply(new GitLabPolicyApprovalGroupSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> customRoles(final Function<GitLabMemberRoleSelector, R> selection) {
        return cursor.list("customRoles", child -> selection.apply(new GitLabMemberRoleSelectorImpl(child)));
    }

    @Override
    public List<String> deprecatedProperties() {
        return cursor.scalarList("deprecatedProperties", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabPolicyEnforcementType enforcementType() {
        return cursor.scalar(
                "enforcementType",
                LeafType.ofEnum(GitLabPolicyEnforcementType::of, GitLabPolicyEnforcementType.ENFORCE));
    }

    @Override
    public List<GitLabMemberAccessLevelName> roleApprovers() {
        return cursor.scalarList(
                "roleApprovers", LeafType.ofEnum(GitLabMemberAccessLevelName::of, GitLabMemberAccessLevelName.GUEST));
    }

    @Override
    public <R extends @Nullable Object> R source(final Function<GitLabSecurityPolicySourceSelector, R> selection) {
        return cursor.requiredObject(
                "source", child -> selection.apply(new GitLabSecurityPolicySourceSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> List<R> userApprovers(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.list("userApprovers", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
