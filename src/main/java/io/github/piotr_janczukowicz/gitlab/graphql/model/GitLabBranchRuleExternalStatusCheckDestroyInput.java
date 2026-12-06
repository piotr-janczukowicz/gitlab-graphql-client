package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabBranchRuleExternalStatusCheckDestroyInput(
        @Nullable String clientMutationId, String id, String branchRuleId) {
    public GitLabBranchRuleExternalStatusCheckDestroyInput {
        requireNonNull(id, "id");
        requireNonNull(branchRuleId, "branchRuleId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("branchRuleId", branchRuleId)
                .build();
    }
}
