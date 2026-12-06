package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiDomainSettingType {
    ALLOWED("ALLOWED"),
    DENIED("DENIED"),
    @Experimental
    WEB_SEARCH_DENIED("WEB_SEARCH_DENIED");

    private static final EnumUtils.ValueIndex<GitLabAiDomainSettingType> VALUE_INDEX =
            EnumUtils.index(GitLabAiDomainSettingType.class, GitLabAiDomainSettingType::value);

    private final String value;

    GitLabAiDomainSettingType(final String value) {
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
    public static GitLabAiDomainSettingType of(final String value) {
        return VALUE_INDEX.require(value, "ai domain setting type");
    }
}
