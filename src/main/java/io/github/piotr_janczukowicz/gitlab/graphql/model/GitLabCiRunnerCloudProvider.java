package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabCiRunnerCloudProvider {
    GOOGLE_CLOUD("GOOGLE_CLOUD"),
    GKE("GKE");

    private static final EnumUtils.ValueIndex<GitLabCiRunnerCloudProvider> VALUE_INDEX =
            EnumUtils.index(GitLabCiRunnerCloudProvider.class, GitLabCiRunnerCloudProvider::value);

    private final String value;

    GitLabCiRunnerCloudProvider(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    public static GitLabCiRunnerCloudProvider of(final String value) {
        return VALUE_INDEX.require(value, "ci runner cloud provider");
    }
}
