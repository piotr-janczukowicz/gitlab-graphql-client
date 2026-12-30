package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGovernPolicyDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabGovernPolicyDeleteInputBuilder builder = GitLabGovernPolicyDeleteInputBuilder.builder(
                        ModelCatalogFixtures.governPolicyDeleteInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabGovernPolicyDeleteInput input =
                GitLabGovernPolicyDeleteInputBuilder.builder().id("x").build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabGovernPolicyDeleteInput input = GitLabGovernPolicyDeleteInputBuilder.builder()
                .clientMutationId("x")
                .organizationId("x")
                .groupPath("x")
                .id("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("clientMutationId", "x"),
                        entry("organizationId", "x"),
                        entry("groupPath", "x"),
                        entry("id", "x"));
    }
}
