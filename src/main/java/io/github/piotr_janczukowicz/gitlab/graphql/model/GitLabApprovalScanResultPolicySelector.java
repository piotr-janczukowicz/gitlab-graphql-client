package io.github.piotr_janczukowicz.gitlab.graphql.model;

public interface GitLabApprovalScanResultPolicySelector {

    int approvalsRequired();

    String name();

    GitLabApprovalReportType reportType();
}
