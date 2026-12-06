package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabSecurityScanProfileAttachMode {
    SET("SET"),
    REPLACE("REPLACE"),
    APPEND("APPEND"),
    FILL_PROFILE_GAPS("FILL_PROFILE_GAPS"),
    FILL_SCAN_GAPS("FILL_SCAN_GAPS");

    private static final EnumUtils.ValueIndex<GitLabSecurityScanProfileAttachMode> VALUE_INDEX =
            EnumUtils.index(GitLabSecurityScanProfileAttachMode.class, GitLabSecurityScanProfileAttachMode::value);

    private final String value;

    GitLabSecurityScanProfileAttachMode(final String value) {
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
    public static GitLabSecurityScanProfileAttachMode of(final String value) {
        return VALUE_INDEX.require(value, "security scan profile attach mode");
    }
}
