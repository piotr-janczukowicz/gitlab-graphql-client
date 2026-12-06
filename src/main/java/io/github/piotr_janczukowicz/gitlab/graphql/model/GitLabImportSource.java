package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabImportSource {
    NONE("NONE"),
    GITLAB_MIGRATION("GITLAB_MIGRATION"),
    GITLAB_PROJECT("GITLAB_PROJECT"),
    GITLAB_GROUP("GITLAB_GROUP"),
    GITHUB("GITHUB"),
    BITBUCKET("BITBUCKET"),
    BITBUCKET_SERVER("BITBUCKET_SERVER"),
    FOGBUGZ("FOGBUGZ"),
    GITEA("GITEA"),
    GIT("GIT"),
    MANIFEST("MANIFEST"),
    CUSTOM_TEMPLATE("CUSTOM_TEMPLATE"),
    JIRA("JIRA"),
    OFFLINE_TRANSFER("OFFLINE_TRANSFER"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabImportSource> VALUE_INDEX =
            EnumUtils.index(GitLabImportSource.class, GitLabImportSource::value);

    private final String value;

    GitLabImportSource(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabImportSource of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
