package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerGkeProvisioningProvisioningStepsFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerGkeProvisioningProvisioningStepsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerGkeProvisioningSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerGkeProvisioningStepSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGoogleCloudNodePool;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiRunnerGkeProvisioningSelectorImpl implements GitLabCiRunnerGkeProvisioningSelector {

    private final Cursor cursor;

    GitLabCiRunnerGkeProvisioningSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String projectSetupShellScript() {
        return cursor.scalar("projectSetupShellScript", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> provisioningSteps(
            final String region,
            final String runnerToken,
            final String zone,
            final GitLabCiRunnerGkeProvisioningProvisioningStepsFilter filter,
            final Function<GitLabCiRunnerGkeProvisioningStepSelector, R> selection) {
        requireNonNull(region, "region");
        requireNonNull(runnerToken, "runnerToken");
        requireNonNull(zone, "zone");
        requireNonNull(filter, "filter");
        return cursor.list(
                "provisioningSteps",
                child -> selection.apply(new GitLabCiRunnerGkeProvisioningStepSelectorImpl(child)),
                Argument.of(
                        "nodePools",
                        "[GoogleCloudNodePool!]",
                        filter.nodePools(),
                        GitLabGoogleCloudNodePool::toVariable),
                Argument.of("region", "GoogleCloudRegion!", region),
                Argument.of("runnerToken", "String!", runnerToken),
                Argument.of("zone", "GoogleCloudZone!", zone));
    }

    @Override
    public <R extends @Nullable Object> List<R> provisioningSteps(
            final String region,
            final String runnerToken,
            final String zone,
            final Function<GitLabCiRunnerGkeProvisioningStepSelector, R> selection) {
        return provisioningSteps(
                region,
                runnerToken,
                zone,
                GitLabCiRunnerGkeProvisioningProvisioningStepsFilterBuilder.builder()
                        .build(),
                selection);
    }
}
