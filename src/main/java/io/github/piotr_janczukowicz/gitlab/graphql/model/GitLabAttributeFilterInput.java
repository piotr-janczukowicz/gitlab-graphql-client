package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabAttributeFilterInput(GitLabAttributeFilterOperator operator, List<String> attributes) {
    public GitLabAttributeFilterInput {
        requireNonNull(operator, "operator");
        attributes = ListUtils.copyOf(attributes, "attributes");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("operator", operator, GitLabAttributeFilterOperator::value)
                .value("attributes", attributes)
                .build();
    }
}
