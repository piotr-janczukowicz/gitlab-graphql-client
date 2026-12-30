package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetEscalationPolicyInput(
        @Nullable OptionalNull<String> escalationPolicyId) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .clearable("escalationPolicyId", escalationPolicyId)
                .build();
    }
}
