package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDoraProjectFilterInputBuilder {

    private List<String> topic;

    private GitLabDoraProjectFilterInputBuilder() {}

    public static GitLabDoraProjectFilterInputBuilder builder() {
        return new GitLabDoraProjectFilterInputBuilder();
    }

    public static GitLabDoraProjectFilterInputBuilder builder(final GitLabDoraProjectFilterInput from) {
        return new GitLabDoraProjectFilterInputBuilder()
                .topic(from.topic());
    }

    public GitLabDoraProjectFilterInputBuilder topic(final List<String> topic) {
        this.topic = topic;
        return this;
    }

    public GitLabDoraProjectFilterInput build() {
        return new GitLabDoraProjectFilterInput(topic);
    }
}
