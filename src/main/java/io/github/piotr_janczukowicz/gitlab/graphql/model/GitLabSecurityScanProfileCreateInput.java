package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSecurityScanProfileCreateInput(
        @Nullable String clientMutationId,
        String namespaceId,
        GitLabSecurityScanProfileType scanType,
        String name,
        String description,
        List<GitLabSecurityScanProfileTriggerInput> triggers,
        @Nullable Boolean stripDefaults) {
    public GitLabSecurityScanProfileCreateInput {
        requireNonNull(namespaceId, "namespaceId");
        requireNonNull(scanType, "scanType");
        requireNonNull(name, "name");
        requireNonNull(description, "description");
        triggers = ListUtils.copyOf(triggers, "triggers");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespaceId", namespaceId)
                .value("scanType", scanType, GitLabSecurityScanProfileType::value)
                .value("name", name)
                .value("description", description)
                .values("triggers", triggers, GitLabSecurityScanProfileTriggerInput::toVariable)
                .value("stripDefaults", stripDefaults)
                .build();
    }
}
