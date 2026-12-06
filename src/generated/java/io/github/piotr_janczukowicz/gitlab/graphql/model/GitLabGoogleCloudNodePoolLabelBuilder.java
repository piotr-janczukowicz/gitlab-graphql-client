package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGoogleCloudNodePoolLabelBuilder {

    private String key;
    private String value;

    private GitLabGoogleCloudNodePoolLabelBuilder() {}

    public static GitLabGoogleCloudNodePoolLabelBuilder builder() {
        return new GitLabGoogleCloudNodePoolLabelBuilder();
    }

    public static GitLabGoogleCloudNodePoolLabelBuilder builder(final GitLabGoogleCloudNodePoolLabel from) {
        return new GitLabGoogleCloudNodePoolLabelBuilder()
                .key(from.key())
                .value(from.value());
    }

    public GitLabGoogleCloudNodePoolLabelBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabGoogleCloudNodePoolLabelBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabGoogleCloudNodePoolLabel build() {
        return new GitLabGoogleCloudNodePoolLabel(key, value);
    }
}
