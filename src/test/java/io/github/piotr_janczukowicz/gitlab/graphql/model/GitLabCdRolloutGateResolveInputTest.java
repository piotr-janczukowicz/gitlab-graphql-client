package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCdRolloutGateResolveInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabCdRolloutGateResolveInputBuilder builder = GitLabCdRolloutGateResolveInputBuilder.builder(
                        ModelCatalogFixtures.cdRolloutGateResolveInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitLabCdRolloutGateResolveInputBuilder builder = GitLabCdRolloutGateResolveInputBuilder.builder(
                        ModelCatalogFixtures.cdRolloutGateResolveInput())
                .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabCdRolloutGateResolveInput input = GitLabCdRolloutGateResolveInputBuilder.builder()
                .id("x")
                .status(GitLabCdRolloutGateStatus.APPROVED)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("status", "APPROVED"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabCdRolloutGateResolveInput input = GitLabCdRolloutGateResolveInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .status(GitLabCdRolloutGateStatus.APPROVED)
                .resolutionReason("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("id", "x"),
                        entry("status", "APPROVED"),
                        entry("resolutionReason", "x"));
    }
}
