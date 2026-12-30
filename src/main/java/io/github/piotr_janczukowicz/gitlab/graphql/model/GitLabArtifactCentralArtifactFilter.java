package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabArtifactCentralArtifactFilter {
    NAME("NAME"),
    PUBLISHED("PUBLISHED"),
    LAST_DOWNLOADED("LAST_DOWNLOADED"),
    SIZE("SIZE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabArtifactCentralArtifactFilter> VALUE_INDEX =
            EnumUtils.index(GitLabArtifactCentralArtifactFilter.class, GitLabArtifactCentralArtifactFilter::value);

    private final String value;

    GitLabArtifactCentralArtifactFilter(final String value) {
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
    public static GitLabArtifactCentralArtifactFilter of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
