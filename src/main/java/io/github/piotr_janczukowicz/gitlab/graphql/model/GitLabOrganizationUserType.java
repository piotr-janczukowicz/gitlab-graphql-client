package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabOrganizationUserType {
    @Experimental
    USER("USER"),
    @Experimental
    ADMIN("ADMIN");

    private static final EnumUtils.ValueIndex<GitLabOrganizationUserType> VALUE_INDEX =
            EnumUtils.index(GitLabOrganizationUserType.class, GitLabOrganizationUserType::value);

    private final String value;

    GitLabOrganizationUserType(final String value) {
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
    public static GitLabOrganizationUserType of(final String value) {
        return VALUE_INDEX.require(value, "organization user type");
    }
}
