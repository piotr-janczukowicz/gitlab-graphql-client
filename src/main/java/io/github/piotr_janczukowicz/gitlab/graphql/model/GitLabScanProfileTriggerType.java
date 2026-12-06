package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabScanProfileTriggerType {
    DEFAULT_BRANCH_PIPELINE("DEFAULT_BRANCH_PIPELINE"),
    MERGE_REQUEST_PIPELINE("MERGE_REQUEST_PIPELINE"),
    GIT_PUSH_EVENT("GIT_PUSH_EVENT"),
    @Experimental
    SBOM_INGESTED("SBOM_INGESTED"),
    @Experimental
    SAST_FALSE_POSITIVE("SAST_FALSE_POSITIVE"),
    @Experimental
    SAST_VULNERABILITY_RESOLUTION("SAST_VULNERABILITY_RESOLUTION"),
    @Experimental
    SECRET_DETECTION_FALSE_POSITIVE("SECRET_DETECTION_FALSE_POSITIVE"),
    @Experimental
    VULNERABILITY_ENRICHMENT("VULNERABILITY_ENRICHMENT"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabScanProfileTriggerType> VALUE_INDEX =
            EnumUtils.index(GitLabScanProfileTriggerType.class, constant -> constant.value);

    private final String value;

    GitLabScanProfileTriggerType(final String value) {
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
    public static GitLabScanProfileTriggerType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
