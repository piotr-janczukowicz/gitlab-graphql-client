package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDependencyProxyManifestStatus {
    DEFAULT("DEFAULT"),
    PENDING_DESTRUCTION("PENDING_DESTRUCTION"),
    PROCESSING("PROCESSING"),
    ERROR("ERROR"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabDependencyProxyManifestStatus> VALUE_INDEX =
            EnumUtils.index(GitLabDependencyProxyManifestStatus.class, GitLabDependencyProxyManifestStatus::value);

    private final String value;

    GitLabDependencyProxyManifestStatus(final String value) {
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
    public static GitLabDependencyProxyManifestStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
