package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabBranchRuleExternalStatusCheckUpdateInput(
        @Nullable String clientMutationId,
        String id,
        String branchRuleId,
        String name,
        String externalUrl,
        @Nullable String sharedSecret) {
    public GitLabBranchRuleExternalStatusCheckUpdateInput {
        requireNonNull(id, "id");
        requireNonNull(branchRuleId, "branchRuleId");
        requireNonNull(name, "name");
        requireNonNull(externalUrl, "externalUrl");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code sharedSecret} redacted
     */
    @Override
    public String toString() {
        return "GitLabBranchRuleExternalStatusCheckUpdateInput[clientMutationId=" + clientMutationId + ", id=" + id
                + ", branchRuleId=" + branchRuleId + ", name=" + name + ", externalUrl=" + externalUrl
                + ", sharedSecret=<redacted>]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("branchRuleId", branchRuleId)
                .value("name", name)
                .value("externalUrl", externalUrl)
                .value("sharedSecret", sharedSecret)
                .build();
    }
}
