package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabSpendProfileMembersAddInput(
        @Nullable String clientMutationId,
        @Nullable String namespacePath,
        @Nullable String organizationId,
        String id,
        List<String> userIds,
        @Nullable Boolean moveFromOtherProfiles) {
    public GitLabSpendProfileMembersAddInput {
        requireNonNull(id, "id");
        userIds = ListUtils.copyOf(userIds, "userIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("namespacePath", namespacePath)
                .value("organizationId", organizationId)
                .value("id", id)
                .value("userIds", userIds)
                .value("moveFromOtherProfiles", moveFromOtherProfiles)
                .build();
    }
}
