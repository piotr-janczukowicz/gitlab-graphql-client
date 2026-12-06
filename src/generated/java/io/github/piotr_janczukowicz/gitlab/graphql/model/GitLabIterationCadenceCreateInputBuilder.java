package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabIterationCadenceCreateInputBuilder {

    private String clientMutationId;
    private String groupPath;
    private String title;
    private Integer durationInWeeks;
    private Integer iterationsInAdvance;
    private Instant startDate;
    private Boolean automatic;
    private Boolean active;
    private Boolean rollOver;
    private String description;

    private GitLabIterationCadenceCreateInputBuilder() {}

    public static GitLabIterationCadenceCreateInputBuilder builder() {
        return new GitLabIterationCadenceCreateInputBuilder();
    }

    public static GitLabIterationCadenceCreateInputBuilder builder(final GitLabIterationCadenceCreateInput from) {
        return new GitLabIterationCadenceCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .groupPath(from.groupPath())
                .title(from.title())
                .durationInWeeks(from.durationInWeeks())
                .iterationsInAdvance(from.iterationsInAdvance())
                .startDate(from.startDate())
                .automatic(from.automatic())
                .active(from.active())
                .rollOver(from.rollOver())
                .description(from.description());
    }

    public GitLabIterationCadenceCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIterationCadenceCreateInputBuilder groupPath(final String groupPath) {
        this.groupPath = groupPath;
        return this;
    }

    public GitLabIterationCadenceCreateInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabIterationCadenceCreateInputBuilder durationInWeeks(final Integer durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
        return this;
    }

    public GitLabIterationCadenceCreateInputBuilder iterationsInAdvance(final Integer iterationsInAdvance) {
        this.iterationsInAdvance = iterationsInAdvance;
        return this;
    }

    public GitLabIterationCadenceCreateInputBuilder startDate(final Instant startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabIterationCadenceCreateInputBuilder automatic(final Boolean automatic) {
        this.automatic = automatic;
        return this;
    }

    public GitLabIterationCadenceCreateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabIterationCadenceCreateInputBuilder rollOver(final Boolean rollOver) {
        this.rollOver = rollOver;
        return this;
    }

    public GitLabIterationCadenceCreateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabIterationCadenceCreateInput build() {
        return new GitLabIterationCadenceCreateInput(clientMutationId, groupPath, title, durationInWeeks, iterationsInAdvance, startDate, automatic, active, rollOver, description);
    }
}
