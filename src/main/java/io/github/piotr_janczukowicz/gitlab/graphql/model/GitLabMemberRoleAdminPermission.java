package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabMemberRoleAdminPermission {
    READ_ADMIN_CICD("READ_ADMIN_CICD"),
    READ_ADMIN_GROUPS("READ_ADMIN_GROUPS"),
    READ_ADMIN_PROJECTS("READ_ADMIN_PROJECTS"),
    READ_ADMIN_SUBSCRIPTION("READ_ADMIN_SUBSCRIPTION"),
    READ_ADMIN_MONITORING("READ_ADMIN_MONITORING"),
    READ_ADMIN_USERS("READ_ADMIN_USERS"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabMemberRoleAdminPermission> VALUE_INDEX =
            EnumUtils.index(GitLabMemberRoleAdminPermission.class, constant -> constant.value);

    private final String value;

    GitLabMemberRoleAdminPermission(final String value) {
        this.value = value;
    }

    /**
     * Returns the value sent and expected in JSON.
     *
     * @return the value
     * @throws IllegalArgumentException if this is {@link #UNRECOGNIZED}
     */
    public String value() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("UNRECOGNIZED cannot be sent");
        }
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitLabMemberRoleAdminPermission of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
