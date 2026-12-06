package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabIterationCadenceUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String title;
    private Integer durationInWeeks;
    private Integer iterationsInAdvance;
    private Instant startDate;
    private Boolean automatic;
    private Boolean active;
    private Boolean rollOver;
    private String description;

    private GitLabIterationCadenceUpdateInputBuilder() {}

    public static GitLabIterationCadenceUpdateInputBuilder builder() {
        return new GitLabIterationCadenceUpdateInputBuilder();
    }

    public static GitLabIterationCadenceUpdateInputBuilder builder(final GitLabIterationCadenceUpdateInput from) {
        return new GitLabIterationCadenceUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .title(from.title())
                .durationInWeeks(from.durationInWeeks())
                .iterationsInAdvance(from.iterationsInAdvance())
                .startDate(from.startDate())
                .automatic(from.automatic())
                .active(from.active())
                .rollOver(from.rollOver())
                .description(from.description());
    }

    public GitLabIterationCadenceUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabIterationCadenceUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabIterationCadenceUpdateInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabIterationCadenceUpdateInputBuilder durationInWeeks(final Integer durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
        return this;
    }

    public GitLabIterationCadenceUpdateInputBuilder iterationsInAdvance(final Integer iterationsInAdvance) {
        this.iterationsInAdvance = iterationsInAdvance;
        return this;
    }

    public GitLabIterationCadenceUpdateInputBuilder startDate(final Instant startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabIterationCadenceUpdateInputBuilder automatic(final Boolean automatic) {
        this.automatic = automatic;
        return this;
    }

    public GitLabIterationCadenceUpdateInputBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabIterationCadenceUpdateInputBuilder rollOver(final Boolean rollOver) {
        this.rollOver = rollOver;
        return this;
    }

    public GitLabIterationCadenceUpdateInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabIterationCadenceUpdateInput build() {
        return new GitLabIterationCadenceUpdateInput(clientMutationId, id, title, durationInWeeks, iterationsInAdvance, startDate, automatic, active, rollOver, description);
    }
}
