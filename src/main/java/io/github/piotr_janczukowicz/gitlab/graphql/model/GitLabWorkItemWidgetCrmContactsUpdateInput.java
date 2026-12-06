package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabWorkItemWidgetCrmContactsUpdateInput(
        List<String> contactIds, @Nullable GitLabMutationOperationMode operationMode) {
    public GitLabWorkItemWidgetCrmContactsUpdateInput {
        contactIds = ListUtils.copyOf(contactIds, "contactIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("contactIds", contactIds)
                .value("operationMode", operationMode, GitLabMutationOperationMode::value)
                .build();
    }
}
