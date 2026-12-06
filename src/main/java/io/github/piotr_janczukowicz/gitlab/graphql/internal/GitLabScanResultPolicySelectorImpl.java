package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberAccessLevelName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyApprovalGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyApproversTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyEnforcementType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyScopeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanResultPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPolicySourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabScanResultPolicySelectorImpl implements GitLabScanResultPolicySelector {

    private final Cursor cursor;

    GitLabScanResultPolicySelectorImpl(final Cursor cursor) {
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
    public boolean csp() {
        return cursor.requiredScalar("csp", LeafType.BOOLEAN);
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
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public String editPath() {
        return cursor.requiredScalar("editPath", LeafType.STRING);
    }

    @Override
    public boolean enabled() {
        return cursor.requiredScalar("enabled", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabPolicyEnforcementType enforcementType() {
        return cursor.scalar(
                "enforcementType",
                LeafType.ofEnum(GitLabPolicyEnforcementType::of, GitLabPolicyEnforcementType.ENFORCE));
    }

    @Override
    public @Nullable String id() {
        return cursor.scalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String policyConfigurationId() {
        return cursor.scalar("policyConfigurationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R policyScope(
            final Function<GitLabPolicyScopeSelector, R> selection) {
        return cursor.object("policyScope", child -> selection.apply(new GitLabPolicyScopeSelectorImpl(child)));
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
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> List<R> userApprovers(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.list("userApprovers", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public String yaml() {
        return cursor.requiredScalar("yaml", LeafType.STRING);
    }
}
