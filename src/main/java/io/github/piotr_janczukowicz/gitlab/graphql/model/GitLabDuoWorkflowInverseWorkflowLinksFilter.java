package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public record GitLabDuoWorkflowInverseWorkflowLinksFilter(
        @Nullable GitLabDuoWorkflowWorkflowLinkType linkType) {}
