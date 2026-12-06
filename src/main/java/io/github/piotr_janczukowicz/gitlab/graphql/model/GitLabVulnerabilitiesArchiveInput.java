package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabVulnerabilitiesArchiveInput(@Nullable String clientMutationId, String projectId, LocalDate date) {
    public GitLabVulnerabilitiesArchiveInput {
        requireNonNull(projectId, "projectId");
        requireNonNull(date, "date");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectId", projectId)
                .value("date", date, Object::toString)
                .build();
    }
}
