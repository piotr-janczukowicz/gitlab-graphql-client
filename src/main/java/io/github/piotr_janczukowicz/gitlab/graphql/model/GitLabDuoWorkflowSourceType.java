package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Experimental
public enum GitLabDuoWorkflowSourceType {
    SLACK("SLACK"),
    MCP("MCP"),
    MERGE_REQUEST_CODE_CONFLICT("MERGE_REQUEST_CODE_CONFLICT"),
    MERGE_REQUEST_DEPENDENCY_BUMP("MERGE_REQUEST_DEPENDENCY_BUMP"),
    MERGE_REQUEST_FIX_PIPELINE("MERGE_REQUEST_FIX_PIPELINE"),
    MERGE_REQUEST_RESOLVE_DISCUSSION("MERGE_REQUEST_RESOLVE_DISCUSSION"),
    WORK_ITEM_TO_MERGE_REQUEST("WORK_ITEM_TO_MERGE_REQUEST"),
    FIX_PIPELINE("FIX_PIPELINE"),
    CONVERT_PLATFORM_CI_PIPELINE("CONVERT_PLATFORM_CI_PIPELINE"),
    DUO_CLI_INTERACTIVE("DUO_CLI_INTERACTIVE"),
    DUO_CLI_RUN("DUO_CLI_RUN"),
    DUO_CLI_ACP("DUO_CLI_ACP"),
    IDE_EXTENSION("IDE_EXTENSION"),
    FLOW_TRIGGER("FLOW_TRIGGER"),
    WORK_ITEM_PLAN_TO_MERGE_REQUEST("WORK_ITEM_PLAN_TO_MERGE_REQUEST"),
    WEB_CHAT("WEB_CHAT"),
    WORK_ITEM_WORKPLAN("WORK_ITEM_WORKPLAN"),
    VULNERABILITY_LEAKED_TOKEN_ROTATION("VULNERABILITY_LEAKED_TOKEN_ROTATION"),
    MOBILE_CHAT("MOBILE_CHAT"),
    VULNERABILITY_MANAGEMENT("VULNERABILITY_MANAGEMENT"),
    WORK_ITEM_UPDATE_IMPLEMENTATION("WORK_ITEM_UPDATE_IMPLEMENTATION"),
    CI_VARIABLES_MIGRATION("CI_VARIABLES_MIGRATION"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabDuoWorkflowSourceType> VALUE_INDEX =
            EnumUtils.index(GitLabDuoWorkflowSourceType.class, constant -> constant.value);

    private final String value;

    GitLabDuoWorkflowSourceType(final String value) {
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
    public static GitLabDuoWorkflowSourceType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
