package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabPolicyViolationInfoSelector {

    boolean dismissed();

    GitLabPolicyEnforcementType enforcementType();

    String name();

    GitLabApprovalReportType reportType();

    @Nullable String securityPolicyId();

    @Nullable GitLabPolicyViolationStatus status();
}
