package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEscalationRuleInputBuilder {

    private String oncallScheduleIid;
    private String username;
    private Integer elapsedTimeSeconds;
    private GitLabEscalationRuleStatus status;

    private GitLabEscalationRuleInputBuilder() {}

    public static GitLabEscalationRuleInputBuilder builder() {
        return new GitLabEscalationRuleInputBuilder();
    }

    public static GitLabEscalationRuleInputBuilder builder(final GitLabEscalationRuleInput from) {
        return new GitLabEscalationRuleInputBuilder()
                .oncallScheduleIid(from.oncallScheduleIid())
                .username(from.username())
                .elapsedTimeSeconds(from.elapsedTimeSeconds())
                .status(from.status());
    }

    public GitLabEscalationRuleInputBuilder oncallScheduleIid(final String oncallScheduleIid) {
        this.oncallScheduleIid = oncallScheduleIid;
        return this;
    }

    public GitLabEscalationRuleInputBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabEscalationRuleInputBuilder elapsedTimeSeconds(final Integer elapsedTimeSeconds) {
        this.elapsedTimeSeconds = elapsedTimeSeconds;
        return this;
    }

    public GitLabEscalationRuleInputBuilder status(final GitLabEscalationRuleStatus status) {
        this.status = status;
        return this;
    }

    public GitLabEscalationRuleInput build() {
        return new GitLabEscalationRuleInput(oncallScheduleIid, username, elapsedTimeSeconds, status);
    }
}
