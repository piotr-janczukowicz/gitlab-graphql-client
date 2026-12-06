package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabNegatedMilestoneWildcardId {
    STARTED("STARTED"),
    UPCOMING("UPCOMING");

    private static final EnumUtils.ValueIndex<GitLabNegatedMilestoneWildcardId> VALUE_INDEX =
            EnumUtils.index(GitLabNegatedMilestoneWildcardId.class, GitLabNegatedMilestoneWildcardId::value);

    private final String value;

    GitLabNegatedMilestoneWildcardId(final String value) {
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
    public static GitLabNegatedMilestoneWildcardId of(final String value) {
        return VALUE_INDEX.require(value, "negated milestone wildcard id");
    }
}
