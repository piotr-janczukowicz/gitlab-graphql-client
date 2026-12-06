package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemConvertTaskInput(
        Integer lineNumberEnd, Integer lineNumberStart, Integer lockVersion, String title, String workItemTypeId) {
    public GitLabWorkItemConvertTaskInput {
        requireNonNull(lineNumberEnd, "lineNumberEnd");
        requireNonNull(lineNumberStart, "lineNumberStart");
        requireNonNull(lockVersion, "lockVersion");
        requireNonNull(title, "title");
        requireNonNull(workItemTypeId, "workItemTypeId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("lineNumberEnd", lineNumberEnd)
                .value("lineNumberStart", lineNumberStart)
                .value("lockVersion", lockVersion)
                .value("title", title)
                .value("workItemTypeId", workItemTypeId)
                .build();
    }
}
