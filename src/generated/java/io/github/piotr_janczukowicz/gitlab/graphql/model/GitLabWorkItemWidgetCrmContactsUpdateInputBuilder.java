package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemWidgetCrmContactsUpdateInputBuilder {

    private List<String> contactIds;
    private GitLabMutationOperationMode operationMode;

    private GitLabWorkItemWidgetCrmContactsUpdateInputBuilder() {}

    public static GitLabWorkItemWidgetCrmContactsUpdateInputBuilder builder() {
        return new GitLabWorkItemWidgetCrmContactsUpdateInputBuilder();
    }

    public static GitLabWorkItemWidgetCrmContactsUpdateInputBuilder builder(final GitLabWorkItemWidgetCrmContactsUpdateInput from) {
        return new GitLabWorkItemWidgetCrmContactsUpdateInputBuilder()
                .contactIds(from.contactIds())
                .operationMode(from.operationMode());
    }

    public GitLabWorkItemWidgetCrmContactsUpdateInputBuilder contactIds(final List<String> contactIds) {
        this.contactIds = contactIds;
        return this;
    }

    public GitLabWorkItemWidgetCrmContactsUpdateInputBuilder operationMode(final GitLabMutationOperationMode operationMode) {
        this.operationMode = operationMode;
        return this;
    }

    public GitLabWorkItemWidgetCrmContactsUpdateInput build() {
        return new GitLabWorkItemWidgetCrmContactsUpdateInput(contactIds, operationMode);
    }
}
