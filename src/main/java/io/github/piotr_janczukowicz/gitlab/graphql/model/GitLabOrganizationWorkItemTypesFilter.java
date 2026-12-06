package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabOrganizationWorkItemTypesFilter(
        @Deprecated(since = "19.0") @Nullable GitLabIssueType name,
        @Experimental @Nullable Boolean onlyAvailable) {}
