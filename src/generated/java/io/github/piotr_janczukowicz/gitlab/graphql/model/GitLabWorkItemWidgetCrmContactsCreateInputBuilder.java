package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemWidgetCrmContactsCreateInputBuilder {

    private List<String> contactIds;

    private GitLabWorkItemWidgetCrmContactsCreateInputBuilder() {}

    public static GitLabWorkItemWidgetCrmContactsCreateInputBuilder builder() {
        return new GitLabWorkItemWidgetCrmContactsCreateInputBuilder();
    }

    public static GitLabWorkItemWidgetCrmContactsCreateInputBuilder builder(final GitLabWorkItemWidgetCrmContactsCreateInput from) {
        return new GitLabWorkItemWidgetCrmContactsCreateInputBuilder()
                .contactIds(from.contactIds());
    }

    public GitLabWorkItemWidgetCrmContactsCreateInputBuilder contactIds(final List<String> contactIds) {
        this.contactIds = contactIds;
        return this;
    }

    public GitLabWorkItemWidgetCrmContactsCreateInput build() {
        return new GitLabWorkItemWidgetCrmContactsCreateInput(contactIds);
    }
}
