package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabSecurityScanProfileType {
    SAST("SAST"),
    SECRET_DETECTION("SECRET_DETECTION"),
    CONTAINER_SCANNING("CONTAINER_SCANNING"),
    DEPENDENCY_SCANNING("DEPENDENCY_SCANNING"),
    @Experimental
    DEPENDENCY_SCANNING_POST_PROCESSING("DEPENDENCY_SCANNING_POST_PROCESSING"),
    @Experimental
    TRIAGE_AND_REMEDIATION("TRIAGE_AND_REMEDIATION"),
    BUSINESS_LOGIC("BUSINESS_LOGIC"),
    @Experimental
    SKILL_ANALYZER("SKILL_ANALYZER"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabSecurityScanProfileType> VALUE_INDEX =
            EnumUtils.index(GitLabSecurityScanProfileType.class, constant -> constant.value);

    private final String value;

    GitLabSecurityScanProfileType(final String value) {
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
    public static GitLabSecurityScanProfileType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
