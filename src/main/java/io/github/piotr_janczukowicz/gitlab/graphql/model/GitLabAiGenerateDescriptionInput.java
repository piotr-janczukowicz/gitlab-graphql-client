package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiGenerateDescriptionInput(
        String resourceId, String content, @Nullable String descriptionTemplateName) {
    public GitLabAiGenerateDescriptionInput {
        requireNonNull(resourceId, "resourceId");
        requireNonNull(content, "content");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("resourceId", resourceId)
                .value("content", content)
                .value("descriptionTemplateName", descriptionTemplateName)
                .build();
    }
}
