package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemSubscribeInputTest {

    @Test
    void constructor_shouldRefuseNull_whenIdIsNull() {
        final GitLabWorkItemSubscribeInputBuilder builder = GitLabWorkItemSubscribeInputBuilder.builder(
                        ModelCatalogFixtures.workItemSubscribeInput())
                .id(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("id");
    }

    @Test
    void constructor_shouldRefuseNull_whenSubscribedIsNull() {
        final GitLabWorkItemSubscribeInputBuilder builder = GitLabWorkItemSubscribeInputBuilder.builder(
                        ModelCatalogFixtures.workItemSubscribeInput())
                .subscribed(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("subscribed");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitLabWorkItemSubscribeInput input = GitLabWorkItemSubscribeInputBuilder.builder()
                .id("x")
                .subscribed(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("id", "x"), entry("subscribed", true));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitLabWorkItemSubscribeInput input = GitLabWorkItemSubscribeInputBuilder.builder()
                .clientMutationId("x")
                .id("x")
                .subscribed(true)
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(entry("clientMutationId", "x"), entry("id", "x"), entry("subscribed", true));
    }
}
