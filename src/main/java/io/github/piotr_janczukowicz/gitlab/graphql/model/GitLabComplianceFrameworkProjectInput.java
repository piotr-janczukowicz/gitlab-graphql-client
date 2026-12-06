package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabComplianceFrameworkProjectInput(List<Integer> addProjects, List<Integer> removeProjects) {
    public GitLabComplianceFrameworkProjectInput {
        addProjects = ListUtils.copyOf(addProjects, "addProjects");
        removeProjects = ListUtils.copyOf(removeProjects, "removeProjects");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("addProjects", addProjects)
                .value("removeProjects", removeProjects)
                .build();
    }
}
