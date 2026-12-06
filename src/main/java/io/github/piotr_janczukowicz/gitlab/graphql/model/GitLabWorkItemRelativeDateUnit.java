package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabWorkItemRelativeDateUnit {
    DAY("DAY"),
    WEEK("WEEK"),
    MONTH("MONTH"),
    YEAR("YEAR");

    private static final EnumUtils.ValueIndex<GitLabWorkItemRelativeDateUnit> VALUE_INDEX =
            EnumUtils.index(GitLabWorkItemRelativeDateUnit.class, GitLabWorkItemRelativeDateUnit::value);

    private final String value;

    GitLabWorkItemRelativeDateUnit(final String value) {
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
    public static GitLabWorkItemRelativeDateUnit of(final String value) {
        return VALUE_INDEX.require(value, "work item relative date unit");
    }
}
