package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabArtifactCentralRoleGroupImportSkipReason {
    INVITE("INVITE"),
    BOT("BOT"),
    BLOCKED("BLOCKED"),
    NOT_IN_ORGANIZATION("NOT_IN_ORGANIZATION"),
    ORGANIZATION_OWNER("ORGANIZATION_OWNER"),
    NO_MAPPED_ROLE("NO_MAPPED_ROLE"),
    HAS_EQUAL_OR_HIGHER_ROLE("HAS_EQUAL_OR_HIGHER_ROLE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabArtifactCentralRoleGroupImportSkipReason> VALUE_INDEX =
            EnumUtils.index(
                    GitLabArtifactCentralRoleGroupImportSkipReason.class,
                    GitLabArtifactCentralRoleGroupImportSkipReason::value);

    private final String value;

    GitLabArtifactCentralRoleGroupImportSkipReason(final String value) {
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
    public static GitLabArtifactCentralRoleGroupImportSkipReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
