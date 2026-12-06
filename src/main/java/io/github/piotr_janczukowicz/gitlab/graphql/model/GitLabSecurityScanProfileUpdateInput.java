package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSecurityScanProfileUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String name,
        @Nullable String description,
        @Nullable List<GitLabSecurityScanProfileTriggerInput> triggers,
        @Nullable Boolean stripDefaults) {
    public GitLabSecurityScanProfileUpdateInput {
        requireNonNull(id, "id");
        triggers = ListUtils.copy(triggers);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("name", name)
                .value("description", description)
                .values("triggers", triggers, GitLabSecurityScanProfileTriggerInput::toVariable)
                .value("stripDefaults", stripDefaults)
                .build();
    }
}
