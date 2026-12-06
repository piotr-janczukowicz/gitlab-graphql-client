package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabVulnerabilitiesCreateIssueInput(
        @Nullable String clientMutationId, String project, List<String> vulnerabilityIds) {
    public GitLabVulnerabilitiesCreateIssueInput {
        requireNonNull(project, "project");
        vulnerabilityIds = ListUtils.copyOf(vulnerabilityIds, "vulnerabilityIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("project", project)
                .value("vulnerabilityIds", vulnerabilityIds)
                .build();
    }
}
