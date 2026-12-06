package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabDuoContextExclusionSettingsInput(List<String> exclusionRules) {
    public GitLabDuoContextExclusionSettingsInput {
        exclusionRules = ListUtils.copyOf(exclusionRules, "exclusionRules");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder().value("exclusionRules", exclusionRules).build();
    }
}
