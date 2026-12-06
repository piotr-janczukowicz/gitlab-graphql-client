package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabProjectComplianceRequirementStatusOrderBy {
    PROJECT("PROJECT"),
    REQUIREMENT("REQUIREMENT"),
    FRAMEWORK("FRAMEWORK");

    private static final EnumUtils.ValueIndex<GitLabProjectComplianceRequirementStatusOrderBy> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectComplianceRequirementStatusOrderBy.class,
                    GitLabProjectComplianceRequirementStatusOrderBy::value);

    private final String value;

    GitLabProjectComplianceRequirementStatusOrderBy(final String value) {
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
    public static GitLabProjectComplianceRequirementStatusOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "project compliance requirement status order by");
    }
}
