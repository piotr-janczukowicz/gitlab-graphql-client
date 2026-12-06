package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAdminSetDuoAvailabilityInputTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupIdIsNull() {
        final GitLabAdminSetDuoAvailabilityInputBuilder builder = GitLabAdminSetDuoAvailabilityInputBuilder.builder(
                        ModelCatalogFixtures.adminSetDuoAvailabilityInput())
                .groupId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupId");
    }

    @Test
    void constructor_shouldRefuseNull_whenAvailabilityIsNull() {
        final GitLabAdminSetDuoAvailabilityInputBuilder builder = GitLabAdminSetDuoAvailabilityInputBuilder.builder(
                        ModelCatalogFixtures.adminSetDuoAvailabilityInput())
                .availability(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("availability");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAdminSetDuoAvailabilityInput input = GitLabAdminSetDuoAvailabilityInputBuilder.builder()
                .groupId("x")
                .availability(GitLabDuoAvailability.ALWAYS_ON)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("groupId", "x"), entry("availability", "ALWAYS_ON"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAdminSetDuoAvailabilityInput input = GitLabAdminSetDuoAvailabilityInputBuilder.builder()
                .clientMutationId("x")
                .groupId("x")
                .availability(GitLabDuoAvailability.ALWAYS_ON)
                .clearDescendants(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("groupId", "x"),
                        entry("availability", "ALWAYS_ON"),
                        entry("clearDescendants", true));
    }
}
