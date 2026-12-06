package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiCatalogItemVerificationLevel {
    GITLAB_MAINTAINED("GITLAB_MAINTAINED"),
    GITLAB_PARTNER_MAINTAINED("GITLAB_PARTNER_MAINTAINED"),
    VERIFIED_CREATOR_MAINTAINED("VERIFIED_CREATOR_MAINTAINED"),
    VERIFIED_CREATOR_SELF_MANAGED("VERIFIED_CREATOR_SELF_MANAGED"),
    UNVERIFIED("UNVERIFIED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabAiCatalogItemVerificationLevel> VALUE_INDEX =
            EnumUtils.index(GitLabAiCatalogItemVerificationLevel.class, GitLabAiCatalogItemVerificationLevel::value);

    private final String value;

    GitLabAiCatalogItemVerificationLevel(final String value) {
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
    public static GitLabAiCatalogItemVerificationLevel of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
