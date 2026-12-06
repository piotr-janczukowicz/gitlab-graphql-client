package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSubscriptionDeleteInputTest {

    @Test
    void constructor_shouldRefuseNull_whenSubscriptionIdIsNull() {
        final GitLabProjectSubscriptionDeleteInputBuilder builder = GitLabProjectSubscriptionDeleteInputBuilder.builder(
                        ModelCatalogFixtures.projectSubscriptionDeleteInput())
                .subscriptionId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("subscriptionId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabProjectSubscriptionDeleteInput input = GitLabProjectSubscriptionDeleteInputBuilder.builder()
                .subscriptionId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("subscriptionId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabProjectSubscriptionDeleteInput input = GitLabProjectSubscriptionDeleteInputBuilder.builder()
                .clientMutationId("x")
                .subscriptionId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("clientMutationId", "x"), entry("subscriptionId", "x"));
    }
}
