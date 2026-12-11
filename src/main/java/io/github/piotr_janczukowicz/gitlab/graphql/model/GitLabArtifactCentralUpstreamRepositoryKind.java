package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabArtifactCentralUpstreamRepositoryKind {
    HOSTED("HOSTED"),
    REMOTE("REMOTE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabArtifactCentralUpstreamRepositoryKind> VALUE_INDEX =
            EnumUtils.index(
                    GitLabArtifactCentralUpstreamRepositoryKind.class,
                    GitLabArtifactCentralUpstreamRepositoryKind::value);

    private final String value;

    GitLabArtifactCentralUpstreamRepositoryKind(final String value) {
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
    public static GitLabArtifactCentralUpstreamRepositoryKind of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
