package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabBranchRuleUpdateInput(
        @Nullable String clientMutationId,
        String id,
        String name,
        @Nullable GitLabBranchProtectionInput branchProtection) {
    public GitLabBranchRuleUpdateInput {
        requireNonNull(id, "id");
        requireNonNull(name, "name");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("name", name)
                .value("branchProtection", branchProtection, GitLabBranchProtectionInput::toVariable)
                .build();
    }
}
