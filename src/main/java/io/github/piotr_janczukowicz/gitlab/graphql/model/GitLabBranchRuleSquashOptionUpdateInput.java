package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabBranchRuleSquashOptionUpdateInput(
        @Nullable String clientMutationId, String branchRuleId, GitLabSquashOptionSetting squashOption) {
    public GitLabBranchRuleSquashOptionUpdateInput {
        requireNonNull(branchRuleId, "branchRuleId");
        requireNonNull(squashOption, "squashOption");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("branchRuleId", branchRuleId)
                .value("squashOption", squashOption, GitLabSquashOptionSetting::value)
                .build();
    }
}
