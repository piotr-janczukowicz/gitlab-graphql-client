package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;

public interface GitLabPolicyComparisonPipelineSelector {

    GitLabApprovalReportType reportType();

    List<String> source();

    List<String> target();
}
