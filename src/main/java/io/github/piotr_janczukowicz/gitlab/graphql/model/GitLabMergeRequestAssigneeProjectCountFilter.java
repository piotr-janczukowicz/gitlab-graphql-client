package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestAssigneeProjectCountFilter(
        @Experimental @Nullable String organizationId) {}
