package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabNamespaceCustomFieldsFilter(
        @Nullable Boolean active,
        @Nullable GitLabCustomFieldType fieldType,
        @Nullable String search,
        @Nullable String workItemTypeId) {}
