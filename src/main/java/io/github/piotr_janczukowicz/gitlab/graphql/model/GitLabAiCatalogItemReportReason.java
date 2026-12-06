package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabAiCatalogItemReportReason {
    IMMEDIATE_SECURITY_THREAT("IMMEDIATE_SECURITY_THREAT"),
    POTENTIAL_SECURITY_THREAT("POTENTIAL_SECURITY_THREAT"),
    EXCESSIVE_RESOURCE_USAGE("EXCESSIVE_RESOURCE_USAGE"),
    SPAM_OR_LOW_QUALITY("SPAM_OR_LOW_QUALITY"),
    OTHER("OTHER");

    private static final EnumUtils.ValueIndex<GitLabAiCatalogItemReportReason> VALUE_INDEX =
            EnumUtils.index(GitLabAiCatalogItemReportReason.class, GitLabAiCatalogItemReportReason::value);

    private final String value;

    GitLabAiCatalogItemReportReason(final String value) {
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
    public static GitLabAiCatalogItemReportReason of(final String value) {
        return VALUE_INDEX.require(value, "ai catalog item report reason");
    }
}
