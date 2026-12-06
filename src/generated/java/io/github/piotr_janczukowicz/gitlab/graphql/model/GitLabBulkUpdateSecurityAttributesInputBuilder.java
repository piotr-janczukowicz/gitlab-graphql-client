package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabBulkUpdateSecurityAttributesInputBuilder {

    private String clientMutationId;
    private List<String> items;
    private List<String> attributes;
    private GitLabSecurityAttributeBulkUpdateMode mode;

    private GitLabBulkUpdateSecurityAttributesInputBuilder() {}

    public static GitLabBulkUpdateSecurityAttributesInputBuilder builder() {
        return new GitLabBulkUpdateSecurityAttributesInputBuilder();
    }

    public static GitLabBulkUpdateSecurityAttributesInputBuilder builder(final GitLabBulkUpdateSecurityAttributesInput from) {
        return new GitLabBulkUpdateSecurityAttributesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .items(from.items())
                .attributes(from.attributes())
                .mode(from.mode());
    }

    public GitLabBulkUpdateSecurityAttributesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBulkUpdateSecurityAttributesInputBuilder items(final List<String> items) {
        this.items = items;
        return this;
    }

    public GitLabBulkUpdateSecurityAttributesInputBuilder attributes(final List<String> attributes) {
        this.attributes = attributes;
        return this;
    }

    public GitLabBulkUpdateSecurityAttributesInputBuilder mode(final GitLabSecurityAttributeBulkUpdateMode mode) {
        this.mode = mode;
        return this;
    }

    public GitLabBulkUpdateSecurityAttributesInput build() {
        return new GitLabBulkUpdateSecurityAttributesInput(clientMutationId, items, attributes, mode);
    }
}
