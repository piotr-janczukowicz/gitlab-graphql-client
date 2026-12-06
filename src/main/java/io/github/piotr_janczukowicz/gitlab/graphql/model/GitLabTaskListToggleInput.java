package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabTaskListToggleInput(Boolean checked, String lineSource, String lineSourcepos) {
    public GitLabTaskListToggleInput {
        requireNonNull(checked, "checked");
        requireNonNull(lineSource, "lineSource");
        requireNonNull(lineSourcepos, "lineSourcepos");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("checked", checked)
                .value("lineSource", lineSource)
                .value("lineSourcepos", lineSourcepos)
                .build();
    }
}
