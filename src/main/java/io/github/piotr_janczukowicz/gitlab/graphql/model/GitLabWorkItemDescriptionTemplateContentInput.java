package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.math.BigInteger;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemDescriptionTemplateContentInput(
        @Nullable String fromNamespace, String name, BigInteger projectId) {
    public GitLabWorkItemDescriptionTemplateContentInput {
        requireNonNull(name, "name");
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("fromNamespace", fromNamespace)
                .value("name", name)
                .value("projectId", projectId, Object::toString)
                .build();
    }
}
