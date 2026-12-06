package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabNamespaceClusterAgentFilter {
    AVAILABLE("AVAILABLE"),
    DIRECTLY_MAPPED("DIRECTLY_MAPPED"),
    UNMAPPED("UNMAPPED"),
    ALL("ALL");

    private static final EnumUtils.ValueIndex<GitLabNamespaceClusterAgentFilter> VALUE_INDEX =
            EnumUtils.index(GitLabNamespaceClusterAgentFilter.class, GitLabNamespaceClusterAgentFilter::value);

    private final String value;

    GitLabNamespaceClusterAgentFilter(final String value) {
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
    public static GitLabNamespaceClusterAgentFilter of(final String value) {
        return VALUE_INDEX.require(value, "namespace cluster agent filter");
    }
}
