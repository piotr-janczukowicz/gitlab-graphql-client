package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiDomainSettingAction {
    ADD("ADD"),
    REMOVE("REMOVE");

    private static final EnumUtils.ValueIndex<GitLabAiDomainSettingAction> VALUE_INDEX =
            EnumUtils.index(GitLabAiDomainSettingAction.class, GitLabAiDomainSettingAction::value);

    private final String value;

    GitLabAiDomainSettingAction(final String value) {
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
    public static GitLabAiDomainSettingAction of(final String value) {
        return VALUE_INDEX.require(value, "ai domain setting action");
    }
}
