package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabGroupProjectComplianceStandardsAdherenceFilter(
        @Nullable GitLabComplianceStandardsAdherenceInput filters) {}
