package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabQueryUsageTrendsMeasurementsFilterBuilder {

    private Instant recordedAfter;
    private Instant recordedBefore;

    private GitLabQueryUsageTrendsMeasurementsFilterBuilder() {}

    public static GitLabQueryUsageTrendsMeasurementsFilterBuilder builder() {
        return new GitLabQueryUsageTrendsMeasurementsFilterBuilder();
    }

    public static GitLabQueryUsageTrendsMeasurementsFilterBuilder builder(final GitLabQueryUsageTrendsMeasurementsFilter from) {
        return new GitLabQueryUsageTrendsMeasurementsFilterBuilder()
                .recordedAfter(from.recordedAfter())
                .recordedBefore(from.recordedBefore());
    }

    public GitLabQueryUsageTrendsMeasurementsFilterBuilder recordedAfter(final Instant recordedAfter) {
        this.recordedAfter = recordedAfter;
        return this;
    }

    public GitLabQueryUsageTrendsMeasurementsFilterBuilder recordedBefore(final Instant recordedBefore) {
        this.recordedBefore = recordedBefore;
        return this;
    }

    public GitLabQueryUsageTrendsMeasurementsFilter build() {
        return new GitLabQueryUsageTrendsMeasurementsFilter(recordedAfter, recordedBefore);
    }
}
