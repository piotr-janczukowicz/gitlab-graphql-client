package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabDevopsAdoptionSnapshotSelector {

    @Nullable Integer codeOwnersUsedCount();

    @Nullable Integer coverageFuzzingEnabledCount();

    @Nullable Integer dastEnabledCount();

    @Nullable Integer dependencyScanningEnabledCount();

    boolean deploySucceeded();

    Instant endTime();

    boolean issueOpened();

    boolean mergeRequestApproved();

    boolean mergeRequestOpened();

    boolean pipelineSucceeded();

    Instant recordedAt();

    boolean runnerConfigured();

    @Nullable Integer sastEnabledCount();

    Instant startTime();

    @Nullable Integer totalProjectsCount();

    @Nullable Integer vulnerabilityManagementUsedCount();
}
