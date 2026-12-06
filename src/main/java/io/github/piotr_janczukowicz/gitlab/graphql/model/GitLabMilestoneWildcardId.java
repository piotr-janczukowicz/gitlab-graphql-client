package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMilestoneWildcardId {
    NONE("NONE"),
    ANY("ANY"),
    STARTED("STARTED"),
    UPCOMING("UPCOMING");

    private static final EnumUtils.ValueIndex<GitLabMilestoneWildcardId> VALUE_INDEX =
            EnumUtils.index(GitLabMilestoneWildcardId.class, GitLabMilestoneWildcardId::value);

    private final String value;

    GitLabMilestoneWildcardId(final String value) {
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
    public static GitLabMilestoneWildcardId of(final String value) {
        return VALUE_INDEX.require(value, "milestone wildcard id");
    }
}
