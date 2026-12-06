package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAdminClearDuoAvailabilityInputTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupIdIsNull() {
        final GitLabAdminClearDuoAvailabilityInputBuilder builder = GitLabAdminClearDuoAvailabilityInputBuilder.builder(
                        ModelCatalogFixtures.adminClearDuoAvailabilityInput())
                .groupId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabAdminClearDuoAvailabilityInput input = GitLabAdminClearDuoAvailabilityInputBuilder.builder()
                .groupId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("groupId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabAdminClearDuoAvailabilityInput input = GitLabAdminClearDuoAvailabilityInputBuilder.builder()
                .clientMutationId("x")
                .groupId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("groupId", "x"));
    }
}
