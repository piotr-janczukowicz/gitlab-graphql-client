package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabOncallRotationUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private GitLabOncallRotationDateInputType startsAt;
    private GitLabOncallRotationDateInputType endsAt;
    private GitLabOncallRotationLengthInputType rotationLength;
    private GitLabOncallRotationActivePeriodInputType activePeriod;
    private List<GitLabOncallUserInputType> participants;

    private GitLabOncallRotationUpdateInputBuilder() {}

    public static GitLabOncallRotationUpdateInputBuilder builder() {
        return new GitLabOncallRotationUpdateInputBuilder();
    }

    public static GitLabOncallRotationUpdateInputBuilder builder(final GitLabOncallRotationUpdateInput from) {
        return new GitLabOncallRotationUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .startsAt(from.startsAt())
                .endsAt(from.endsAt())
                .rotationLength(from.rotationLength())
                .activePeriod(from.activePeriod())
                .participants(from.participants());
    }

    public GitLabOncallRotationUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOncallRotationUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabOncallRotationUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabOncallRotationUpdateInputBuilder startsAt(final GitLabOncallRotationDateInputType startsAt) {
        this.startsAt = startsAt;
        return this;
    }

    public GitLabOncallRotationUpdateInputBuilder endsAt(final GitLabOncallRotationDateInputType endsAt) {
        this.endsAt = endsAt;
        return this;
    }

    public GitLabOncallRotationUpdateInputBuilder rotationLength(final GitLabOncallRotationLengthInputType rotationLength) {
        this.rotationLength = rotationLength;
        return this;
    }

    public GitLabOncallRotationUpdateInputBuilder activePeriod(final GitLabOncallRotationActivePeriodInputType activePeriod) {
        this.activePeriod = activePeriod;
        return this;
    }

    public GitLabOncallRotationUpdateInputBuilder participants(final List<GitLabOncallUserInputType> participants) {
        this.participants = participants;
        return this;
    }

    public GitLabOncallRotationUpdateInput build() {
        return new GitLabOncallRotationUpdateInput(clientMutationId, id, name, startsAt, endsAt, rotationLength, activePeriod, participants);
    }
}
