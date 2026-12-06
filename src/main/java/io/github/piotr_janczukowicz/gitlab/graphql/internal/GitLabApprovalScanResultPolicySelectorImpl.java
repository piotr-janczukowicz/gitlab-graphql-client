package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalScanResultPolicySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabApprovalScanResultPolicySelectorImpl implements GitLabApprovalScanResultPolicySelector {

    private final Cursor cursor;

    GitLabApprovalScanResultPolicySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int approvalsRequired() {
        return cursor.requiredScalar("approvalsRequired", LeafType.INT);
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
}
