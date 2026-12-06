package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabBranchRuleSquashOptionDeleteInput(
        @Nullable String clientMutationId, String branchRuleId) {
    public GitLabBranchRuleSquashOptionDeleteInput {
        requireNonNull(branchRuleId, "branchRuleId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("branchRuleId", branchRuleId)
                .build();
    }
}
