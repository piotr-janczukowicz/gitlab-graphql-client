package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCdApplicationCreateInput(
        @Nullable String clientMutationId,
        String organizationId,
        String name,
        @Nullable String description,
        @Nullable List<GitLabCdServiceInput> services) {
    public GitLabCdApplicationCreateInput {
        requireNonNull(organizationId, "organizationId");
        requireNonNull(name, "name");
        services = ListUtils.copy(services);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("organizationId", organizationId)
                .value("name", name)
                .value("description", description)
                .values("services", services, GitLabCdServiceInput::toVariable)
                .build();
    }
}
