package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabOrganizationClusterAgentFilter {
    DIRECTLY_MAPPED("DIRECTLY_MAPPED"),
    ALL("ALL");

    private static final EnumUtils.ValueIndex<GitLabOrganizationClusterAgentFilter> VALUE_INDEX =
            EnumUtils.index(GitLabOrganizationClusterAgentFilter.class, GitLabOrganizationClusterAgentFilter::value);

    private final String value;

    GitLabOrganizationClusterAgentFilter(final String value) {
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
    public static GitLabOrganizationClusterAgentFilter of(final String value) {
        return VALUE_INDEX.require(value, "organization cluster agent filter");
    }
}
