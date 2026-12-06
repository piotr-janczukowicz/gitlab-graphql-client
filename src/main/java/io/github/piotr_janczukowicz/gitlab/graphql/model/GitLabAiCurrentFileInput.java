package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabAiCurrentFileInput(
        String fileName,
        String selectedText,
        @Nullable String contentAboveCursor,
        @Nullable String contentBelowCursor) {
    public GitLabAiCurrentFileInput {
        requireNonNull(fileName, "fileName");
        requireNonNull(selectedText, "selectedText");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("fileName", fileName)
                .value("selectedText", selectedText)
                .value("contentAboveCursor", contentAboveCursor)
                .value("contentBelowCursor", contentBelowCursor)
                .build();
    }
}
