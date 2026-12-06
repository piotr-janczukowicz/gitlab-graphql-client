package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabDastProfileScheduleInputBuilder {

    private Boolean active;
    private Instant startsAt;
    private String timezone;
    private GitLabDastProfileCadenceInput cadence;

    private GitLabDastProfileScheduleInputBuilder() {}

    public static GitLabDastProfileScheduleInputBuilder builder() {
        return new GitLabDastProfileScheduleInputBuilder();
    }

    public static GitLabDastProfileScheduleInputBuilder builder(final GitLabDastProfileScheduleInput from) {
        return new GitLabDastProfileScheduleInputBuilder()
                .active(from.active())
                .startsAt(from.startsAt())
                .timezone(from.timezone())
                .cadence(from.cadence());
    }

    public GitLabDastProfileScheduleInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabDastProfileScheduleInputBuilder startsAt(final Instant startsAt) {
        this.startsAt = startsAt;
        return this;
    }

    public GitLabDastProfileScheduleInputBuilder timezone(final String timezone) {
        this.timezone = timezone;
        return this;
    }

    public GitLabDastProfileScheduleInputBuilder cadence(final GitLabDastProfileCadenceInput cadence) {
        this.cadence = cadence;
        return this;
    }

    public GitLabDastProfileScheduleInput build() {
        return new GitLabDastProfileScheduleInput(active, startsAt, timezone, cadence);
    }
}
