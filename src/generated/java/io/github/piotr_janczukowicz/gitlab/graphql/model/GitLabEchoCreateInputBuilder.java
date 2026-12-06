package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabEchoCreateInputBuilder {

    private String clientMutationId;
    private List<String> errors;
    private List<String> messages;

    private GitLabEchoCreateInputBuilder() {}

    public static GitLabEchoCreateInputBuilder builder() {
        return new GitLabEchoCreateInputBuilder();
    }

    public static GitLabEchoCreateInputBuilder builder(final GitLabEchoCreateInput from) {
        return new GitLabEchoCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .errors(from.errors())
                .messages(from.messages());
    }

    public GitLabEchoCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabEchoCreateInputBuilder errors(final List<String> errors) {
        this.errors = errors;
        return this;
    }

    public GitLabEchoCreateInputBuilder messages(final List<String> messages) {
        this.messages = messages;
        return this;
    }

    public GitLabEchoCreateInput build() {
        return new GitLabEchoCreateInput(clientMutationId, errors, messages);
    }
}
