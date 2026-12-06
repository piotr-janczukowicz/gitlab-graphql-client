package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSecurityScanProfileAttachInput(
        @Nullable String clientMutationId,
        String securityScanProfileId,
        @Nullable List<String> projectIds,
        @Nullable List<String> groupIds,
        @Nullable GitLabSecurityScanProfileAttachMode mode) {
    public GitLabSecurityScanProfileAttachInput {
        requireNonNull(securityScanProfileId, "securityScanProfileId");
        projectIds = ListUtils.copy(projectIds);
        groupIds = ListUtils.copy(groupIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("securityScanProfileId", securityScanProfileId)
                .value("projectIds", projectIds)
                .value("groupIds", groupIds)
                .value("mode", mode, GitLabSecurityScanProfileAttachMode::value)
                .build();
    }
}
