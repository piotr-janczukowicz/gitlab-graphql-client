package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyErrorSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyViolationErrorType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabPolicyErrorSelectorImpl implements GitLabPolicyErrorSelector {

    private final Cursor cursor;

    GitLabPolicyErrorSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabJson data() {
        return cursor.scalar("data", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public GitLabPolicyViolationErrorType error() {
        return cursor.requiredScalar(
                "error",
                LeafType.ofEnum(GitLabPolicyViolationErrorType::of, GitLabPolicyViolationErrorType.SCAN_REMOVED));
    }

    @Override
    public String message() {
        return cursor.requiredScalar("message", LeafType.STRING);
    }

    @Override
    public GitLabApprovalReportType reportType() {
        return cursor.requiredScalar(
                "reportType", LeafType.ofEnum(GitLabApprovalReportType::of, GitLabApprovalReportType.SCAN_FINDING));
    }
}
