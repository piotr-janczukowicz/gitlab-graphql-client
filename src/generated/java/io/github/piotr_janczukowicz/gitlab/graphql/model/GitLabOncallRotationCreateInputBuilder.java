package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabOncallRotationCreateInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String scheduleIid;
    private String name;
    private GitLabOncallRotationDateInputType startsAt;
    private GitLabOncallRotationDateInputType endsAt;
    private GitLabOncallRotationLengthInputType rotationLength;
    private GitLabOncallRotationActivePeriodInputType activePeriod;
    private List<GitLabOncallUserInputType> participants;

    private GitLabOncallRotationCreateInputBuilder() {}

    public static GitLabOncallRotationCreateInputBuilder builder() {
        return new GitLabOncallRotationCreateInputBuilder();
    }

    public static GitLabOncallRotationCreateInputBuilder builder(final GitLabOncallRotationCreateInput from) {
        return new GitLabOncallRotationCreateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .scheduleIid(from.scheduleIid())
                .name(from.name())
                .startsAt(from.startsAt())
                .endsAt(from.endsAt())
                .rotationLength(from.rotationLength())
                .activePeriod(from.activePeriod())
                .participants(from.participants());
    }

    public GitLabOncallRotationCreateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabOncallRotationCreateInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabOncallRotationCreateInputBuilder scheduleIid(final String scheduleIid) {
        this.scheduleIid = scheduleIid;
        return this;
    }

    public GitLabOncallRotationCreateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabOncallRotationCreateInputBuilder startsAt(final GitLabOncallRotationDateInputType startsAt) {
        this.startsAt = startsAt;
        return this;
    }

    public GitLabOncallRotationCreateInputBuilder endsAt(final GitLabOncallRotationDateInputType endsAt) {
        this.endsAt = endsAt;
        return this;
    }

    public GitLabOncallRotationCreateInputBuilder rotationLength(final GitLabOncallRotationLengthInputType rotationLength) {
        this.rotationLength = rotationLength;
        return this;
    }

    public GitLabOncallRotationCreateInputBuilder activePeriod(final GitLabOncallRotationActivePeriodInputType activePeriod) {
        this.activePeriod = activePeriod;
        return this;
    }

    public GitLabOncallRotationCreateInputBuilder participants(final List<GitLabOncallUserInputType> participants) {
        this.participants = participants;
        return this;
    }

    public GitLabOncallRotationCreateInput build() {
        return new GitLabOncallRotationCreateInput(clientMutationId, projectPath, scheduleIid, name, startsAt, endsAt, rotationLength, activePeriod, participants);
    }
}
