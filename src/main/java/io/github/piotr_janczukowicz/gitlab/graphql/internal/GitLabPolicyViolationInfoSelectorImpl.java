package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyEnforcementType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolationInfoSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolationStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabPolicyViolationInfoSelectorImpl implements GitLabPolicyViolationInfoSelector {

    private final Cursor cursor;

    GitLabPolicyViolationInfoSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean dismissed() {
        return cursor.requiredScalar("dismissed", LeafType.BOOLEAN);
    }

    @Override
    public GitLabPolicyEnforcementType enforcementType() {
        return cursor.requiredScalar(
                "enforcementType",
                LeafType.ofEnum(GitLabPolicyEnforcementType::of, GitLabPolicyEnforcementType.ENFORCE));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public GitLabApprovalReportType reportType() {
        return cursor.requiredScalar(
                "reportType", LeafType.ofEnum(GitLabApprovalReportType::of, GitLabApprovalReportType.SCAN_FINDING));
    }

    @Override
    public @Nullable String securityPolicyId() {
        return cursor.scalar("securityPolicyId", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabPolicyViolationStatus status() {
        return cursor.scalar(
                "status", LeafType.ofEnum(GitLabPolicyViolationStatus::of, GitLabPolicyViolationStatus.FAILED));
    }
}
