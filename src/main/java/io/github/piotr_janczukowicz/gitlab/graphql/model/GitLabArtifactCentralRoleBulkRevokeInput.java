package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabArtifactCentralRoleBulkRevokeInput(
        @Nullable String clientMutationId, List<GitLabArtifactCentralRoleRevocationInput> revocations) {
    public GitLabArtifactCentralRoleBulkRevokeInput {
        revocations = ListUtils.copyOf(revocations, "revocations");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .values("revocations", revocations, GitLabArtifactCentralRoleRevocationInput::toVariable)
                .build();
    }
}
