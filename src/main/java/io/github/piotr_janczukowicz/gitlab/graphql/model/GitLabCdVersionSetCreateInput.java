package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabCdVersionSetCreateInput(
        @Nullable String clientMutationId,
        String applicationId,
        String name,
        @Nullable String description,
        List<String> versionIds) {
    public GitLabCdVersionSetCreateInput {
        requireNonNull(applicationId, "applicationId");
        requireNonNull(name, "name");
        versionIds = ListUtils.copyOf(versionIds, "versionIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("applicationId", applicationId)
                .value("name", name)
                .value("description", description)
                .value("versionIds", versionIds)
                .build();
    }
}
