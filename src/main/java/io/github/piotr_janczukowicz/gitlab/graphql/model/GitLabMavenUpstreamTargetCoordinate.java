package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabMavenUpstreamTargetCoordinate {
    GROUP_ID("GROUP_ID"),
    ARTIFACT_ID("ARTIFACT_ID"),
    VERSION("VERSION"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabMavenUpstreamTargetCoordinate> VALUE_INDEX =
            EnumUtils.index(GitLabMavenUpstreamTargetCoordinate.class, GitLabMavenUpstreamTargetCoordinate::value);

    private final String value;

    GitLabMavenUpstreamTargetCoordinate(final String value) {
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
    public static GitLabMavenUpstreamTargetCoordinate of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
