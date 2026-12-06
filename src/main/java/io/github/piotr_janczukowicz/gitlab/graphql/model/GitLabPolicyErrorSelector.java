package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabPolicyErrorSelector {

    @Nullable GitLabJson data();

    GitLabPolicyViolationErrorType error();

    String message();

    GitLabApprovalReportType reportType();
}
