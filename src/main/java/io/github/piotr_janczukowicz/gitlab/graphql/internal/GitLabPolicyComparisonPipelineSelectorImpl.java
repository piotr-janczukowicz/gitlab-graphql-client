package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabApprovalReportType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPolicyComparisonPipelineSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitLabPolicyComparisonPipelineSelectorImpl implements GitLabPolicyComparisonPipelineSelector {

    private final Cursor cursor;

    GitLabPolicyComparisonPipelineSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabApprovalReportType reportType() {
        return cursor.requiredScalar(
                "reportType", LeafType.ofEnum(GitLabApprovalReportType::of, GitLabApprovalReportType.SCAN_FINDING));
    }

    @Override
    public List<String> source() {
        return cursor.scalarList("source", LeafType.STRING);
    }

    @Override
    public List<String> target() {
        return cursor.scalarList("target", LeafType.STRING);
    }
}
